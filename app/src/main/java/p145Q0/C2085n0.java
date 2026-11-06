package p145Q0;

import android.util.SparseArray;
import p010B0.InterfaceC0157l;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: Q0.n0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C2085n0 {

    /* JADX INFO: renamed from: c */
    private final InterfaceC0157l f8961c;

    /* JADX INFO: renamed from: b */
    private final SparseArray f8960b = new SparseArray();

    /* JADX INFO: renamed from: a */
    private int f8959a = -1;

    public C2085n0(InterfaceC0157l interfaceC0157l) {
        this.f8961c = interfaceC0157l;
    }

    /* JADX INFO: renamed from: a */
    public void m9975a(int i8, Object obj) {
        if (this.f8959a == -1) {
            AbstractC1315o.m5667u(this.f8960b.size() == 0);
            this.f8959a = 0;
        }
        if (this.f8960b.size() > 0) {
            SparseArray sparseArray = this.f8960b;
            int iKeyAt = sparseArray.keyAt(sparseArray.size() - 1);
            AbstractC1315o.m5650d(i8 >= iKeyAt);
            if (iKeyAt == i8) {
                InterfaceC0157l interfaceC0157l = this.f8961c;
                SparseArray sparseArray2 = this.f8960b;
                interfaceC0157l.accept(sparseArray2.valueAt(sparseArray2.size() - 1));
            }
        }
        this.f8960b.append(i8, obj);
    }

    /* JADX INFO: renamed from: b */
    public void m9976b() {
        for (int i8 = 0; i8 < this.f8960b.size(); i8++) {
            this.f8961c.accept(this.f8960b.valueAt(i8));
        }
        this.f8959a = -1;
        this.f8960b.clear();
    }

    /* JADX INFO: renamed from: c */
    public void m9977c(int i8) {
        for (int size = this.f8960b.size() - 1; size >= 0 && i8 < this.f8960b.keyAt(size); size--) {
            this.f8961c.accept(this.f8960b.valueAt(size));
            this.f8960b.removeAt(size);
        }
        this.f8959a = this.f8960b.size() > 0 ? Math.min(this.f8959a, this.f8960b.size() - 1) : -1;
    }

    /* JADX INFO: renamed from: d */
    public void m9978d(int i8) {
        int i9 = 0;
        while (i9 < this.f8960b.size() - 1) {
            int i10 = i9 + 1;
            if (i8 < this.f8960b.keyAt(i10)) {
                return;
            }
            this.f8961c.accept(this.f8960b.valueAt(i9));
            this.f8960b.removeAt(i9);
            int i11 = this.f8959a;
            if (i11 > 0) {
                this.f8959a = i11 - 1;
            }
            i9 = i10;
        }
    }

    /* JADX INFO: renamed from: e */
    public Object m9979e(int i8) {
        if (this.f8959a == -1) {
            this.f8959a = 0;
        }
        while (true) {
            int i9 = this.f8959a;
            if (i9 <= 0 || i8 >= this.f8960b.keyAt(i9)) {
                break;
            }
            this.f8959a--;
        }
        while (this.f8959a < this.f8960b.size() - 1 && i8 >= this.f8960b.keyAt(this.f8959a + 1)) {
            this.f8959a++;
        }
        return this.f8960b.valueAt(this.f8959a);
    }

    /* JADX INFO: renamed from: f */
    public Object m9980f() {
        SparseArray sparseArray = this.f8960b;
        return sparseArray.valueAt(sparseArray.size() - 1);
    }

    /* JADX INFO: renamed from: g */
    public boolean m9981g() {
        return this.f8960b.size() == 0;
    }
}
