package com.google.android.material.carousel;

import android.content.Context;
import android.view.View;
import p440v4.InterfaceC7490a;

/* JADX INFO: renamed from: com.google.android.material.carousel.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5415c {

    /* JADX INFO: renamed from: a */
    private float f23287a;

    /* JADX INFO: renamed from: b */
    private float f23288b;

    /* JADX INFO: renamed from: com.google.android.material.carousel.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    enum a {
        CONTAINED,
        UNCONTAINED
    }

    /* JADX INFO: renamed from: a */
    static int[] m26586a(int[] iArr) {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i8 = 0; i8 < length; i8++) {
            iArr2[i8] = iArr[i8] * 2;
        }
        return iArr2;
    }

    /* JADX INFO: renamed from: b */
    public static float m26587b(float f9, float f10, float f11) {
        return 1.0f - ((f9 - f11) / (f10 - f11));
    }

    /* JADX INFO: renamed from: c */
    public float m26588c() {
        return this.f23288b;
    }

    /* JADX INFO: renamed from: d */
    public float m26589d() {
        return this.f23287a;
    }

    /* JADX INFO: renamed from: e */
    a m26590e() {
        return a.CONTAINED;
    }

    /* JADX INFO: renamed from: f */
    void m26591f(Context context) {
        float fM26602h = this.f23287a;
        if (fM26602h <= 0.0f) {
            fM26602h = AbstractC5416d.m26602h(context);
        }
        this.f23287a = fM26602h;
        float fM26601g = this.f23288b;
        if (fM26601g <= 0.0f) {
            fM26601g = AbstractC5416d.m26601g(context);
        }
        this.f23288b = fM26601g;
    }

    /* JADX INFO: renamed from: g */
    public abstract C5417e mo26592g(InterfaceC7490a interfaceC7490a, View view);

    /* JADX INFO: renamed from: h */
    public abstract boolean mo26593h(InterfaceC7490a interfaceC7490a, int i8);
}
