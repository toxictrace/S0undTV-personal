package p463y0;

import android.os.Build;
import android.util.SparseBooleanArray;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: y0.v */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7887v {

    /* JADX INFO: renamed from: a */
    private final SparseBooleanArray f34809a;

    /* JADX INFO: renamed from: y0.v$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private final SparseBooleanArray f34810a = new SparseBooleanArray();

        /* JADX INFO: renamed from: b */
        private boolean f34811b;

        /* JADX INFO: renamed from: a */
        public b m37029a(int i8) {
            AbstractC1315o.m5667u(!this.f34811b);
            this.f34810a.append(i8, true);
            return this;
        }

        /* JADX INFO: renamed from: b */
        public b m37030b(C7887v c7887v) {
            for (int i8 = 0; i8 < c7887v.m37028d(); i8++) {
                m37029a(c7887v.m37027c(i8));
            }
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m37031c(int... iArr) {
            for (int i8 : iArr) {
                m37029a(i8);
            }
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m37032d(int i8, boolean z8) {
            return z8 ? m37029a(i8) : this;
        }

        /* JADX INFO: renamed from: e */
        public C7887v m37033e() {
            AbstractC1315o.m5667u(!this.f34811b);
            this.f34811b = true;
            return new C7887v(this.f34810a);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m37025a(int i8) {
        return this.f34809a.get(i8);
    }

    /* JADX INFO: renamed from: b */
    public boolean m37026b(int... iArr) {
        for (int i8 : iArr) {
            if (m37025a(i8)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public int m37027c(int i8) {
        AbstractC1315o.m5660n(i8, m37028d());
        return this.f34809a.keyAt(i8);
    }

    /* JADX INFO: renamed from: d */
    public int m37028d() {
        return this.f34809a.size();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7887v)) {
            return false;
        }
        C7887v c7887v = (C7887v) obj;
        if (Build.VERSION.SDK_INT >= 24) {
            return this.f34809a.equals(c7887v.f34809a);
        }
        if (m37028d() != c7887v.m37028d()) {
            return false;
        }
        for (int i8 = 0; i8 < m37028d(); i8++) {
            if (m37027c(i8) != c7887v.m37027c(i8)) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        if (Build.VERSION.SDK_INT >= 24) {
            return this.f34809a.hashCode();
        }
        int iM37028d = m37028d();
        for (int i8 = 0; i8 < m37028d(); i8++) {
            iM37028d = (iM37028d * 31) + m37027c(i8);
        }
        return iM37028d;
    }

    private C7887v(SparseBooleanArray sparseBooleanArray) {
        this.f34809a = sparseBooleanArray;
    }
}
