package com.google.firebase.installations;

import p149Q4.AbstractC2185m;

/* JADX INFO: renamed from: com.google.firebase.installations.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C5610d extends AbstractC2185m {

    /* JADX INFO: renamed from: n */
    private final a f24273n;

    /* JADX INFO: renamed from: com.google.firebase.installations.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum a {
        BAD_CONFIG,
        UNAVAILABLE,
        TOO_MANY_REQUESTS
    }

    public C5610d(a aVar) {
        this.f24273n = aVar;
    }

    public C5610d(String str, a aVar) {
        super(str);
        this.f24273n = aVar;
    }
}
