package com.google.gson;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.gson.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C5652d {

    /* JADX INFO: renamed from: d */
    public static final C5652d f24513d = new C5652d("", "", false);

    /* JADX INFO: renamed from: e */
    public static final C5652d f24514e = new C5652d("\n", "  ", true);

    /* JADX INFO: renamed from: a */
    private final String f24515a;

    /* JADX INFO: renamed from: b */
    private final String f24516b;

    /* JADX INFO: renamed from: c */
    private final boolean f24517c;

    private C5652d(String str, String str2, boolean z8) {
        Objects.requireNonNull(str, "newline == null");
        Objects.requireNonNull(str2, "indent == null");
        if (!str.matches("[\r\n]*")) {
            throw new IllegalArgumentException("Only combinations of \\n and \\r are allowed in newline.");
        }
        if (!str2.matches("[ \t]*")) {
            throw new IllegalArgumentException("Only combinations of spaces and tabs are allowed in indent.");
        }
        this.f24515a = str;
        this.f24516b = str2;
        this.f24517c = z8;
    }

    /* JADX INFO: renamed from: a */
    public String m28139a() {
        return this.f24516b;
    }

    /* JADX INFO: renamed from: b */
    public String m28140b() {
        return this.f24515a;
    }

    /* JADX INFO: renamed from: c */
    public boolean m28141c() {
        return this.f24517c;
    }
}
