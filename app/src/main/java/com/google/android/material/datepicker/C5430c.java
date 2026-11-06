package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import p032D4.AbstractC0341b;
import p032D4.AbstractC0342c;
import p395q4.AbstractC6951a;
import p395q4.AbstractC6960j;

/* JADX INFO: renamed from: com.google.android.material.datepicker.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C5430c {

    /* JADX INFO: renamed from: a */
    final C5429b f23442a;

    /* JADX INFO: renamed from: b */
    final C5429b f23443b;

    /* JADX INFO: renamed from: c */
    final C5429b f23444c;

    /* JADX INFO: renamed from: d */
    final C5429b f23445d;

    /* JADX INFO: renamed from: e */
    final C5429b f23446e;

    /* JADX INFO: renamed from: f */
    final C5429b f23447f;

    /* JADX INFO: renamed from: g */
    final C5429b f23448g;

    /* JADX INFO: renamed from: h */
    final Paint f23449h;

    C5430c(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(AbstractC0341b.m1395j(context, AbstractC6951a.f30085p, C5437j.class.getCanonicalName()), AbstractC6960j.f30520m2);
        this.f23442a = C5429b.m26874a(context, typedArrayObtainStyledAttributes.getResourceId(AbstractC6960j.f30548q2, 0));
        this.f23448g = C5429b.m26874a(context, typedArrayObtainStyledAttributes.getResourceId(AbstractC6960j.f30534o2, 0));
        this.f23443b = C5429b.m26874a(context, typedArrayObtainStyledAttributes.getResourceId(AbstractC6960j.f30541p2, 0));
        this.f23444c = C5429b.m26874a(context, typedArrayObtainStyledAttributes.getResourceId(AbstractC6960j.f30555r2, 0));
        ColorStateList colorStateListM1399a = AbstractC0342c.m1399a(context, typedArrayObtainStyledAttributes, AbstractC6960j.f30562s2);
        this.f23445d = C5429b.m26874a(context, typedArrayObtainStyledAttributes.getResourceId(AbstractC6960j.f30576u2, 0));
        this.f23446e = C5429b.m26874a(context, typedArrayObtainStyledAttributes.getResourceId(AbstractC6960j.f30569t2, 0));
        this.f23447f = C5429b.m26874a(context, typedArrayObtainStyledAttributes.getResourceId(AbstractC6960j.f30583v2, 0));
        Paint paint = new Paint();
        this.f23449h = paint;
        paint.setColor(colorStateListM1399a.getDefaultColor());
        typedArrayObtainStyledAttributes.recycle();
    }
}
