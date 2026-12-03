/*
 * ASN Unit — ASN Suite
 * Copyright 2026 Alpi Sukrian Nasution, ASN Studio
 *
 * Dibuat oleh Alpi Sukrian Nasution (ASN Studio).
 * Licensed under the Apache License, Version 2.0 (lihat LICENSE dan NOTICE).
 * SPDX-License-Identifier: Apache-2.0
 */

package com.asnstudio.asnunit.ui;

import android.annotation.SuppressLint;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.Gravity;
import android.view.HapticFeedbackConstants;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.DecelerateInterpolator;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.ListPopupWindow;
import androidx.core.content.ContextCompat;

import com.asnstudio.asnunit.R;
import com.asnstudio.asnunit.data.Catalog;
import com.asnstudio.asnunit.data.Category;
import com.asnstudio.asnunit.data.NumberFormatter;
import com.asnstudio.asnunit.data.Unit;
import com.asnstudio.asnunit.util.AsnSnack;
import com.asnstudio.asnunit.util.Prefs;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class ConverterActivity extends AppCompatActivity {
    private static final int MAX_LENGTH = 15;
    private static final Pattern RAW = Pattern.compile("-?\\d*(,\\d*)?");

    private Prefs mPrefs;
    private Category mCategory;

    private Field mInput;
    private Field mOutput;
    private Field mActive;

    private HorizontalScrollView mChipScroll;
    private LinearLayout mChipRow;
    private final List<TextView> mChips = new ArrayList<>();
    private View mNegateKey;
    private boolean mUiReady;

    private final class Field {
        final boolean isInput;
        final View root;
        final KeypadEditText edit;
        final TextView symbol;
        final TextView name;
        final View unitButton;
        Unit unit;
        /** Nilai mentah: koma desimal, tanpa pemisah ribuan. Yang tampil di layar adalah versi berpemisah. */
        String raw = "";

        @SuppressLint("ClickableViewAccessibility")
        Field(boolean isInput, View root, int descriptionRes) {
            this.isInput = isInput;
            this.root = root;
            this.edit = root.findViewById(R.id.field_value);
            this.symbol = root.findViewById(R.id.field_unit_symbol);
            this.name = root.findViewById(R.id.field_unit_name);
            this.unitButton = root.findViewById(R.id.field_unit_button);
            this.edit.setContentDescription(getString(descriptionRes));

            final GestureDetector detector = new GestureDetector(ConverterActivity.this,
                    new GestureDetector.SimpleOnGestureListener() {
                        @Override
                        public boolean onDown(MotionEvent e) {
                            return true;
                        }

                        @Override
                        public boolean onSingleTapUp(MotionEvent e) {
                            setActive(Field.this);
                            return true;
                        }

                        @Override
                        public void onLongPress(MotionEvent e) {
                            copy(edit.getText().toString());
                        }
                    });
            edit.setOnTouchListener(new View.OnTouchListener() {
                @Override
                public boolean onTouch(View v, MotionEvent event) {
                    detector.onTouchEvent(event);
                    return true;
                }
            });

            View.OnClickListener activate = new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    setActive(Field.this);
                }
            };
            edit.setOnClickListener(activate);
            root.setOnClickListener(activate);
            unitButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    showUnitMenu(Field.this);
                }
            });
        }

        String text() {
            return raw;
        }

        void setText(String value) {
            raw = value;
            edit.setText(NumberFormatter.group(value));
            edit.setSelection(edit.getText().length());
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_converter);

        mPrefs = new Prefs(this);
        mChipScroll = findViewById(R.id.chip_scroll);
        mChipRow = findViewById(R.id.chip_row);

        mInput = new Field(true, findViewById(R.id.field_input), R.string.label_input);
        mOutput = new Field(false, findViewById(R.id.field_output), R.string.label_output);

        setUpKeypad(findViewById(R.id.keypad));
        buildChips();

        mActive = mPrefs.sourceIsInput() ? mInput : mOutput;
        String saved = mPrefs.value();
        mActive.setText(isClean(saved) ? saved : "");
        selectCategory(Catalog.find(mPrefs.category()));
        updateActiveUi();
        mUiReady = true;
    }

    @Override
    protected void onPause() {
        super.onPause();
        saveState();
    }

    private void saveState() {
        if (mCategory == null) return;
        mPrefs.save(mCategory.id, mActive.text(), mActive.isInput, mInput.unit.id, mOutput.unit.id);
    }

    private void setUpKeypad(View keypad) {
        if (keypad instanceof ViewGroup) {
            ViewGroup g = (ViewGroup) keypad;
            for (int i = 0; i < g.getChildCount(); i++) setUpKeypad(g.getChildAt(i));
        }
        final Object tag = keypad.getTag();
        if (!(tag instanceof String)) return;
        if ("neg".equals(tag)) mNegateKey = keypad;
        keypad.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                v.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP);
                onKey((String) tag);
            }
        });
        if ("back".equals(tag)) {
            keypad.setOnLongClickListener(new View.OnLongClickListener() {
                @Override
                public boolean onLongClick(View v) {
                    onKey("clear");
                    return true;
                }
            });
        }
    }

    private void onKey(String key) {
        String s = isClean(mActive.text()) ? mActive.text() : "";
        switch (key) {
            case "clear":
                s = "";
                break;
            case "back":
                s = s.isEmpty() ? "" : s.substring(0, s.length() - 1);
                if (s.equals("-")) s = "";
                break;
            case "neg":
                s = s.startsWith("-") ? s.substring(1) : "-" + s;
                break;
            case ",":
                if (s.contains(",") || s.length() >= MAX_LENGTH) return;
                s = (s.isEmpty() || s.equals("-")) ? s + "0," : s + ",";
                break;
            default:
                if (s.length() >= MAX_LENGTH) return;
                if (s.equals("0")) s = key;
                else if (s.equals("-0")) s = "-" + key;
                else s = s + key;
                break;
        }
        mActive.setText(s);
        convertFromActive();
    }

    private static boolean isClean(String s) {
        return RAW.matcher(s).matches();
    }

    private void setActive(Field f) {
        if (f != mActive) {
            String t = f.text();
            if (!t.isEmpty() && !isClean(t)) {
                mInput.setText("");
                mOutput.setText("");
            }
            mActive = f;
        }
        updateActiveUi();
    }

    private void updateActiveUi() {
        applyActivated(mInput, mActive == mInput);
        applyActivated(mOutput, mActive == mOutput);
        mActive.edit.requestFocus();
        mActive.edit.setSelection(mActive.edit.getText().length());
    }

    private void applyActivated(Field f, boolean activated) {
        boolean changed = f.root.isActivated() != activated;
        f.root.setActivated(activated);
        if (changed && activated && mUiReady) {
            f.root.animate().cancel();
            f.root.setScaleX(0.985f);
            f.root.setScaleY(0.985f);
            f.root.animate().scaleX(1f).scaleY(1f).setDuration(260)
                    .setInterpolator(new DecelerateInterpolator(1.6f)).start();
        }
    }

    private Field other(Field f) {
        return f == mInput ? mOutput : mInput;
    }

    private void buildChips() {
        final int chipHeight = getResources().getDimensionPixelSize(R.dimen.asn_touch_min);
        final int chipGap = getResources().getDimensionPixelSize(R.dimen.asn_space_s);
        final List<Category> all = Catalog.all();
        for (int i = 0; i < all.size(); i++) {
            final Category c = all.get(i);
            TextView chip = new TextView(this, null, 0, R.style.ASN_Chip);
            chip.setText(c.name);
            chip.setTag(c);
            chip.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (c != mCategory) {
                        saveState();
                        selectCategory(c);
                        updateActiveUi();
                    }
                }
            });
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.WRAP_CONTENT, chipHeight);
            lp.rightMargin = (i == all.size() - 1) ? 0 : chipGap;
            mChipRow.addView(chip, lp);
            mChips.add(chip);
        }
    }

    private void selectCategory(Category c) {
        mCategory = c;
        mInput.unit = c.find(mPrefs.from(c.id), c.defaultFrom());
        mOutput.unit = c.find(mPrefs.to(c.id), c.defaultTo());

        for (final TextView chip : mChips) {
            boolean selected = chip.getTag() == c;
            chip.setSelected(selected);
            applyChipIcon(chip, selected);
            if (selected) {
                mChipScroll.post(new Runnable() {
                    @Override
                    public void run() {
                        mChipScroll.smoothScrollTo(Math.max(0, chip.getLeft() - chip.getWidth()), 0);
                    }
                });
            }
        }

        mNegateKey.setEnabled(c.allowNegative);
        mNegateKey.setAlpha(c.allowNegative ? 1f : 0.38f);
        if (!c.allowNegative && mActive.text().startsWith("-")) {
            mActive.setText(mActive.text().replace("-", ""));
        }
        applyLabels();
        convertFromActive();
    }

    private void applyChipIcon(TextView chip, boolean selected) {
        if (!selected) {
            chip.setCompoundDrawablesRelative(null, null, null, null);
            return;
        }
        Drawable check = ContextCompat.getDrawable(this, R.drawable.asn_ic_check);
        if (check == null) return;
        check = check.mutate();
        int size = getResources().getDimensionPixelSize(R.dimen.asn_icon_xs);
        check.setBounds(0, 0, size, size);
        check.setTint(ContextCompat.getColor(this, R.color.asn_text_primary));
        chip.setCompoundDrawablesRelative(check, null, null, null);
    }

    private void applyLabels() {
        for (Field f : new Field[]{mInput, mOutput}) {
            f.symbol.setText(f.unit.symbol);
            f.name.setText(f.unit.name);
            f.unitButton.setContentDescription(getString(R.string.pick_unit_current, f.unit.name));
        }
    }

    private void showUnitMenu(final Field field) {
        final List<Unit> units = mCategory.units;
        float d = getResources().getDisplayMetrics().density;

        final ListPopupWindow popup = new ListPopupWindow(this);
        popup.setAnchorView(field.unitButton);
        popup.setModal(true);
        popup.setAnimationStyle(R.style.ASN_PopupAnimation);
        popup.setAdapter(new UnitAdapter(units, field.unit));
        popup.setContentWidth((int) (240 * d));
        popup.setDropDownGravity(Gravity.END);
        popup.setVerticalOffset((int) (8 * d));
        popup.setBackgroundDrawable(ContextCompat.getDrawable(this, R.drawable.asn_menu_bg));
        popup.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                field.unit = units.get(position);
                popup.dismiss();
                applyLabels();
                convertFromActive();
            }
        });
        popup.show();

        ListView list = popup.getListView();
        if (list != null) {
            list.setDivider(null);
            list.setVerticalScrollBarEnabled(false);
            list.setPadding(0, (int) (8 * d), 0, (int) (8 * d));
            list.setClipToPadding(false);
            final float radius = getResources().getDimension(R.dimen.asn_radius_m);
            list.setOutlineProvider(new ViewOutlineProvider() {
                @Override
                public void getOutline(View v, Outline outline) {
                    outline.setRoundRect(0, 0, v.getWidth(), v.getHeight(), radius);
                }
            });
            list.setClipToOutline(true);
            list.setSelection(Math.max(0, mCategory.indexOf(field.unit) - 2));
        }
    }

    private final class UnitAdapter extends BaseAdapter {
        private final List<Unit> units;
        private final Unit selected;

        UnitAdapter(List<Unit> units, Unit selected) {
            this.units = units;
            this.selected = selected;
        }

        @Override public int getCount() { return units.size(); }
        @Override public Object getItem(int position) { return units.get(position); }
        @Override public long getItemId(int position) { return position; }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            TextView tv = (TextView) convertView;
            if (tv == null) {
                tv = (TextView) LayoutInflater.from(ConverterActivity.this)
                        .inflate(R.layout.item_dropdown, parent, false);
            }
            Unit u = units.get(position);
            tv.setText(u.label());
            if (u == selected) {
                tv.setBackgroundColor(ContextCompat.getColor(ConverterActivity.this,
                        R.color.asn_accent_container));
                Drawable check = ContextCompat.getDrawable(ConverterActivity.this,
                        R.drawable.asn_ic_check);
                if (check != null) {
                    check = check.mutate();
                    int size = getResources().getDimensionPixelSize(R.dimen.asn_icon_s);
                    check.setBounds(0, 0, size, size);
                    check.setTint(ContextCompat.getColor(ConverterActivity.this,
                            R.color.asn_text_primary));
                    tv.setCompoundDrawablesRelative(null, null, check, null);
                }
            } else {
                tv.setBackgroundResource(R.drawable.asn_item_ripple);
                tv.setCompoundDrawablesRelative(null, null, null, null);
            }
            return tv;
        }
    }

    private void convertFromActive() {
        Field src = mActive;
        Field dst = other(src);
        String s = src.text();
        if (s.isEmpty() || s.equals("-") || !isClean(s)) {
            dst.setText("");
            return;
        }
        double v;
        try {
            v = Double.parseDouble(s.replace(',', '.'));
        } catch (NumberFormatException e) {
            dst.setText("");
            return;
        }
        dst.setText(NumberFormatter.format(Category.convert(v, src.unit, dst.unit)));
    }

    private void copy(String text) {
        if (text.isEmpty()) return;
        ClipboardManager cm = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        if (cm == null) return;
        cm.setPrimaryClip(ClipData.newPlainText(getString(R.string.app_name), text));
        if (Build.VERSION.SDK_INT < 33) AsnSnack.show(this, R.string.copied);
    }
}
