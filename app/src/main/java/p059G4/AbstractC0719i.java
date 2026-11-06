package p059G4;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.internal.AbstractC5483n;

/* JADX INFO: renamed from: G4.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0719i {
    /* JADX INFO: renamed from: a */
    static AbstractC0715e m3265a(int i8) {
        if (i8 != 0) {
            return i8 != 1 ? m3266b() : new C0716f();
        }
        return new C0721k();
    }

    /* JADX INFO: renamed from: b */
    static AbstractC0715e m3266b() {
        return new C0721k();
    }

    /* JADX INFO: renamed from: c */
    static C0717g m3267c() {
        return new C0717g();
    }

    /* JADX INFO: renamed from: d */
    public static void m3268d(View view, float f9) {
        Drawable background = view.getBackground();
        if (background instanceof C0718h) {
            ((C0718h) background).m3240c0(f9);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m3269e(View view) {
        Drawable background = view.getBackground();
        if (background instanceof C0718h) {
            m3270f(view, (C0718h) background);
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m3270f(View view, C0718h c0718h) {
        if (c0718h.m3235U()) {
            c0718h.m3245h0(AbstractC5483n.m27246f(view));
        }
    }
}
