package com.github.mikephil.charting.charts;

import android.graphics.Paint;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: com.github.mikephil.charting.charts.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4456d {

    /* JADX INFO: renamed from: a */
    private final float f20821a;

    /* JADX INFO: renamed from: b */
    private final float f20822b;

    /* JADX INFO: renamed from: c */
    private final float f20823c;

    /* JADX INFO: renamed from: d */
    private final float f20824d;

    /* JADX INFO: renamed from: e */
    private final float f20825e;

    /* JADX INFO: renamed from: com.github.mikephil.charting.charts.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f20826a;

        static {
            int[] iArr = new int[Paint.Align.values().length];
            try {
                iArr[Paint.Align.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Paint.Align.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f20826a = iArr;
        }
    }

    public C4456d(float f9, float f10, float f11, float f12, float f13, float f14, float f15, Paint.Align align) {
        AbstractC6232n.m31003e(align, "align");
        float fMax = Math.max(f11, f14);
        this.f20821a = fMax;
        int[] iArr = a.f20826a;
        int i8 = iArr[align.ordinal()];
        float f16 = i8 != 1 ? i8 != 2 ? f9 / 2.0f : f9 - (fMax / 2.0f) : fMax / 2.0f;
        this.f20822b = f16;
        float f17 = (((f10 - f12) - f13) - f15) / 2.0f;
        this.f20823c = f17;
        this.f20824d = f17 + f12 + f13;
        int i9 = iArr[align.ordinal()];
        if (i9 == 1) {
            f16 -= fMax / 2.0f;
        } else if (i9 == 2) {
            f16 += fMax / 2.0f;
        }
        this.f20825e = f16;
    }

    /* JADX INFO: renamed from: a */
    public final float m23393a() {
        return this.f20822b;
    }

    /* JADX INFO: renamed from: b */
    public final float m23394b() {
        return this.f20824d;
    }

    /* JADX INFO: renamed from: c */
    public final float m23395c() {
        return this.f20825e;
    }

    /* JADX INFO: renamed from: d */
    public final float m23396d() {
        return this.f20823c;
    }
}
