package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.appcompat.widget.C3393Y;
import p297g.AbstractC6152a;
import p395q4.AbstractC6951a;
import p395q4.AbstractC6960j;

/* JADX INFO: renamed from: com.google.android.material.internal.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5480k {

    /* JADX INFO: renamed from: a */
    private static final int[] f23755a = {AbstractC6152a.f27386m};

    /* JADX INFO: renamed from: b */
    private static final int[] f23756b = {AbstractC6951a.f30073d};

    /* JADX INFO: renamed from: a */
    public static void m27226a(Context context) {
        m27230e(context, f23755a, "Theme.AppCompat");
    }

    /* JADX INFO: renamed from: b */
    private static void m27227b(Context context, AttributeSet attributeSet, int i8, int i9) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC6960j.f30308F5, i8, i9);
        boolean z8 = typedArrayObtainStyledAttributes.getBoolean(AbstractC6960j.f30322H5, false);
        typedArrayObtainStyledAttributes.recycle();
        if (z8) {
            TypedValue typedValue = new TypedValue();
            if (!context.getTheme().resolveAttribute(AbstractC6951a.f30081l, typedValue, true) || (typedValue.type == 18 && typedValue.data == 0)) {
                m27228c(context);
            }
        }
        m27226a(context);
    }

    /* JADX INFO: renamed from: c */
    public static void m27228c(Context context) {
        m27230e(context, f23756b, "Theme.MaterialComponents");
    }

    /* JADX INFO: renamed from: d */
    private static void m27229d(Context context, AttributeSet attributeSet, int[] iArr, int i8, int i9, int... iArr2) {
        boolean zM27231f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC6960j.f30308F5, i8, i9);
        if (!typedArrayObtainStyledAttributes.getBoolean(AbstractC6960j.f30329I5, false)) {
            typedArrayObtainStyledAttributes.recycle();
            return;
        }
        if (iArr2 == null || iArr2.length == 0) {
            zM27231f = typedArrayObtainStyledAttributes.getResourceId(AbstractC6960j.f30315G5, -1) != -1;
        } else {
            zM27231f = m27231f(context, attributeSet, iArr, i8, i9, iArr2);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!zM27231f) {
            throw new IllegalArgumentException("This component requires that you specify a valid TextAppearance attribute. Update your app theme to inherit from Theme.MaterialComponents (or a descendant).");
        }
    }

    /* JADX INFO: renamed from: e */
    private static void m27230e(Context context, int[] iArr, String str) {
        if (m27232g(context, iArr)) {
            return;
        }
        throw new IllegalArgumentException("The style on this component requires your app theme to be " + str + " (or a descendant).");
    }

    /* JADX INFO: renamed from: f */
    private static boolean m27231f(Context context, AttributeSet attributeSet, int[] iArr, int i8, int i9, int... iArr2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i8, i9);
        for (int i10 : iArr2) {
            if (typedArrayObtainStyledAttributes.getResourceId(i10, -1) == -1) {
                typedArrayObtainStyledAttributes.recycle();
                return false;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        return true;
    }

    /* JADX INFO: renamed from: g */
    private static boolean m27232g(Context context, int[] iArr) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        for (int i8 = 0; i8 < iArr.length; i8++) {
            if (!typedArrayObtainStyledAttributes.hasValue(i8)) {
                typedArrayObtainStyledAttributes.recycle();
                return false;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        return true;
    }

    /* JADX INFO: renamed from: h */
    public static TypedArray m27233h(Context context, AttributeSet attributeSet, int[] iArr, int i8, int i9, int... iArr2) {
        m27227b(context, attributeSet, i8, i9);
        m27229d(context, attributeSet, iArr, i8, i9, iArr2);
        return context.obtainStyledAttributes(attributeSet, iArr, i8, i9);
    }

    /* JADX INFO: renamed from: i */
    public static C3393Y m27234i(Context context, AttributeSet attributeSet, int[] iArr, int i8, int i9, int... iArr2) {
        m27227b(context, attributeSet, i8, i9);
        m27229d(context, attributeSet, iArr, i8, i9, iArr2);
        return C3393Y.m15340u(context, attributeSet, iArr, i8, i9);
    }
}
