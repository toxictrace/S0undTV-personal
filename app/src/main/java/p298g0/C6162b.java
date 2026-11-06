package p298g0;

import android.text.Editable;
import androidx.emoji2.text.C3570o;

/* JADX INFO: renamed from: g0.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6162b extends Editable.Factory {

    /* JADX INFO: renamed from: a */
    private static final Object f27714a = new Object();

    /* JADX INFO: renamed from: b */
    private static volatile Editable.Factory f27715b;

    /* JADX INFO: renamed from: c */
    private static Class f27716c;

    private C6162b() {
        try {
            f27716c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, C6162b.class.getClassLoader());
        } catch (Throwable unused) {
        }
    }

    public static Editable.Factory getInstance() {
        if (f27715b == null) {
            synchronized (f27714a) {
                try {
                    if (f27715b == null) {
                        f27715b = new C6162b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f27715b;
    }

    @Override // android.text.Editable.Factory
    public Editable newEditable(CharSequence charSequence) {
        Class cls = f27716c;
        return cls != null ? C3570o.m16939c(cls, charSequence) : super.newEditable(charSequence);
    }
}
