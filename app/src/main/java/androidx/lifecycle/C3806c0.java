package androidx.lifecycle;

import java.lang.ref.WeakReference;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: androidx.lifecycle.c0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3806c0 {

    /* JADX INFO: renamed from: a */
    private final WeakReference f17276a;

    public C3806c0(Object obj) {
        AbstractC6232n.m31003e(obj, "reference");
        this.f17276a = new WeakReference(obj);
    }

    /* JADX INFO: renamed from: a */
    public final Object m18991a() {
        return this.f17276a.get();
    }
}
