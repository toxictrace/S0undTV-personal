package com.google.android.material.carousel;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import p081J.AbstractC1182a;
import p440v4.InterfaceC7490a;

/* JADX INFO: renamed from: com.google.android.material.carousel.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5419g extends AbstractC5415c {

    /* JADX INFO: renamed from: d */
    private static final int[] f23323d = {1};

    /* JADX INFO: renamed from: e */
    private static final int[] f23324e = {1, 0};

    /* JADX INFO: renamed from: c */
    private int f23325c = 0;

    @Override // com.google.android.material.carousel.AbstractC5415c
    /* JADX INFO: renamed from: g */
    public C5417e mo26592g(InterfaceC7490a interfaceC7490a, View view) {
        boolean z8;
        int iMo26560b = interfaceC7490a.mo26560b();
        if (interfaceC7490a.mo26562f()) {
            iMo26560b = interfaceC7490a.mo26559a();
        }
        RecyclerView.C4093r c4093r = (RecyclerView.C4093r) view.getLayoutParams();
        float f9 = ((ViewGroup.MarginLayoutParams) c4093r).topMargin + ((ViewGroup.MarginLayoutParams) c4093r).bottomMargin;
        float measuredHeight = view.getMeasuredHeight();
        if (interfaceC7490a.mo26562f()) {
            f9 = ((ViewGroup.MarginLayoutParams) c4093r).leftMargin + ((ViewGroup.MarginLayoutParams) c4093r).rightMargin;
            measuredHeight = view.getMeasuredWidth();
        }
        float fM26589d = m26589d() + f9;
        float fMax = Math.max(m26588c() + f9, fM26589d);
        float f10 = iMo26560b;
        float fMin = Math.min(measuredHeight + f9, f10);
        float fM5228a = AbstractC1182a.m5228a((measuredHeight / 3.0f) + f9, fM26589d + f9, fMax + f9);
        float f11 = (fMin + fM5228a) / 2.0f;
        int[] iArrM26586a = f23323d;
        float f12 = 2.0f * fM26589d;
        if (f10 <= f12) {
            iArrM26586a = new int[]{0};
        }
        int[] iArrM26586a2 = f23324e;
        if (interfaceC7490a.mo26561d() == 1) {
            iArrM26586a = AbstractC5415c.m26586a(iArrM26586a);
            iArrM26586a2 = AbstractC5415c.m26586a(iArrM26586a2);
        }
        int[] iArr = iArrM26586a2;
        int[] iArr2 = iArrM26586a;
        float f13 = f9;
        int iMax = (int) Math.max(1.0d, Math.floor(((f10 - (AbstractC5416d.m26603i(iArr) * f11)) - (AbstractC5416d.m26603i(iArr2) * fMax)) / fMin));
        int iCeil = (int) Math.ceil(f10 / fMin);
        int i8 = (iCeil - iMax) + 1;
        int[] iArr3 = new int[i8];
        for (int i9 = 0; i9 < i8; i9++) {
            iArr3[i9] = iCeil - i9;
        }
        C5413a c5413aM26569c = C5413a.m26569c(f10, fM5228a, fM26589d, fMax, iArr2, f11, iArr, fMin, iArr3);
        this.f23325c = c5413aM26569c.m26573e();
        boolean zM26656i = m26656i(c5413aM26569c, interfaceC7490a.m35169e());
        int i10 = c5413aM26569c.f23279d;
        if (i10 == 0 && c5413aM26569c.f23278c == 0 && f10 > f12) {
            c5413aM26569c.f23278c = 1;
            z8 = true;
        } else {
            z8 = zM26656i;
        }
        if (z8) {
            c5413aM26569c = C5413a.m26569c(f10, fM5228a, fM26589d, fMax, new int[]{c5413aM26569c.f23278c}, f11, new int[]{i10}, fMin, new int[]{c5413aM26569c.f23282g});
        }
        return AbstractC5416d.m26598d(view.getContext(), f13, iMo26560b, c5413aM26569c, interfaceC7490a.mo26561d());
    }

    @Override // com.google.android.material.carousel.AbstractC5415c
    /* JADX INFO: renamed from: h */
    public boolean mo26593h(InterfaceC7490a interfaceC7490a, int i8) {
        if (i8 >= this.f23325c || interfaceC7490a.m35169e() < this.f23325c) {
            return i8 >= this.f23325c && interfaceC7490a.m35169e() < this.f23325c;
        }
        return true;
    }

    /* JADX INFO: renamed from: i */
    boolean m26656i(C5413a c5413a, int i8) {
        int iM26573e = c5413a.m26573e() - i8;
        boolean z8 = iM26573e > 0 && (c5413a.f23278c > 0 || c5413a.f23279d > 1);
        while (iM26573e > 0) {
            int i9 = c5413a.f23278c;
            if (i9 > 0) {
                c5413a.f23278c = i9 - 1;
            } else {
                int i10 = c5413a.f23279d;
                if (i10 > 1) {
                    c5413a.f23279d = i10 - 1;
                }
            }
            iM26573e--;
        }
        return z8;
    }
}
