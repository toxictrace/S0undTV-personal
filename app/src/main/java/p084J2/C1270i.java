package p084J2;

import p099L.AbstractC1512t;

/* JADX INFO: renamed from: J2.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C1270i {

    /* JADX INFO: renamed from: a */
    private final String[] f5064a = new String[5];

    /* JADX INFO: renamed from: b */
    private final long[] f5065b = new long[5];

    /* JADX INFO: renamed from: c */
    private int f5066c = 0;

    /* JADX INFO: renamed from: d */
    private int f5067d = 0;

    /* JADX INFO: renamed from: a */
    public void m5463a(String str) {
        int i8 = this.f5066c;
        if (i8 == 5) {
            this.f5067d++;
            return;
        }
        this.f5064a[i8] = str;
        this.f5065b[i8] = System.nanoTime();
        AbstractC1512t.m6998a(str);
        this.f5066c++;
    }

    /* JADX INFO: renamed from: b */
    public float m5464b(String str) {
        int i8 = this.f5067d;
        if (i8 > 0) {
            this.f5067d = i8 - 1;
            return 0.0f;
        }
        int i9 = this.f5066c - 1;
        this.f5066c = i9;
        if (i9 == -1) {
            throw new IllegalStateException("Can't end trace section. There are none.");
        }
        if (str.equals(this.f5064a[i9])) {
            AbstractC1512t.m6999b();
            return (System.nanoTime() - this.f5065b[this.f5066c]) / 1000000.0f;
        }
        throw new IllegalStateException("Unbalanced trace call " + str + ". Expected " + this.f5064a[this.f5066c] + ".");
    }
}
