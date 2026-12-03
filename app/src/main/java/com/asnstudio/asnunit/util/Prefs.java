/*
 * ASN Unit — ASN Suite
 * Copyright 2026 Alpi Sukrian Nasution, ASN Studio
 *
 * Dibuat oleh Alpi Sukrian Nasution (ASN Studio).
 * Licensed under the Apache License, Version 2.0 (lihat LICENSE dan NOTICE).
 * SPDX-License-Identifier: Apache-2.0
 */

package com.asnstudio.asnunit.util;

import android.content.Context;
import android.content.SharedPreferences;

public final class Prefs {
    private final SharedPreferences p;

    public Prefs(Context c) {
        p = c.getApplicationContext().getSharedPreferences("asn_unit", Context.MODE_PRIVATE);
    }

    public String category() { return p.getString("category", "length"); }
    public String value() { return p.getString("value", ""); }
    public boolean sourceIsInput() { return p.getBoolean("source_input", true); }
    public String from(String cat) { return p.getString("from_" + cat, null); }
    public String to(String cat) { return p.getString("to_" + cat, null); }

    public void save(String category, String value, boolean sourceIsInput, String from, String to) {
        p.edit().putString("category", category).putString("value", value)
                .putBoolean("source_input", sourceIsInput)
                .putString("from_" + category, from).putString("to_" + category, to).apply();
    }
}
