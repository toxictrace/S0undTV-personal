package p091K0;

import android.util.SparseArray;
import p010B0.C0128T;

/* JADX INFO: renamed from: K0.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1382m {

    /* JADX INFO: renamed from: a */
    private final SparseArray f5717a = new SparseArray();

    /* JADX INFO: renamed from: a */
    public C0128T m6241a(int i8) {
        C0128T c0128t = (C0128T) this.f5717a.get(i8);
        if (c0128t != null) {
            return c0128t;
        }
        C0128T c0128t2 = new C0128T(9223372036854775806L);
        this.f5717a.put(i8, c0128t2);
        return c0128t2;
    }

    /* JADX INFO: renamed from: b */
    public void m6242b() {
        this.f5717a.clear();
    }
}
