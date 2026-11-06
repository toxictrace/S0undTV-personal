package p131O4;

import java.io.Serializable;
import java.util.Arrays;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: O4.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1797g implements Serializable {

    /* JADX INFO: renamed from: q */
    private static final C1797g f7920q = new C1797g(new long[0]);

    /* JADX INFO: renamed from: n */
    private final long[] f7921n;

    /* JADX INFO: renamed from: o */
    private final transient int f7922o;

    /* JADX INFO: renamed from: p */
    private final int f7923p;

    /* JADX INFO: renamed from: O4.g$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private long[] f7924a;

        /* JADX INFO: renamed from: b */
        private int f7925b = 0;

        b(int i8) {
            this.f7924a = new long[i8];
        }

        /* JADX INFO: renamed from: c */
        private void m8554c(int i8) {
            int i9 = this.f7925b + i8;
            long[] jArr = this.f7924a;
            if (i9 > jArr.length) {
                this.f7924a = Arrays.copyOf(jArr, m8555d(jArr.length, i9));
            }
        }

        /* JADX INFO: renamed from: d */
        private static int m8555d(int i8, int i9) {
            if (i9 < 0) {
                throw new AssertionError("cannot store more than MAX_VALUE elements");
            }
            int iHighestOneBit = i8 + (i8 >> 1) + 1;
            if (iHighestOneBit < i9) {
                iHighestOneBit = Integer.highestOneBit(i9 - 1) << 1;
            }
            if (iHighestOneBit < 0) {
                return Integer.MAX_VALUE;
            }
            return iHighestOneBit;
        }

        /* JADX INFO: renamed from: a */
        public b m8556a(long j8) {
            m8554c(1);
            long[] jArr = this.f7924a;
            int i8 = this.f7925b;
            jArr[i8] = j8;
            this.f7925b = i8 + 1;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public C1797g m8557b() {
            if (this.f7925b == 0) {
                return C1797g.f7920q;
            }
            return new C1797g(this.f7924a, 0, this.f7925b);
        }
    }

    /* JADX INFO: renamed from: b */
    public static b m8550b(int i8) {
        AbstractC1315o.m5653g(i8 >= 0, "Invalid initialCapacity: %s", i8);
        return new b(i8);
    }

    /* JADX INFO: renamed from: c */
    public long m8551c(int i8) {
        AbstractC1315o.m5660n(i8, m8553e());
        return this.f7921n[this.f7922o + i8];
    }

    /* JADX INFO: renamed from: d */
    public boolean m8552d() {
        return this.f7923p == this.f7922o;
    }

    /* JADX INFO: renamed from: e */
    public int m8553e() {
        return this.f7923p - this.f7922o;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1797g)) {
            return false;
        }
        C1797g c1797g = (C1797g) obj;
        if (m8553e() != c1797g.m8553e()) {
            return false;
        }
        for (int i8 = 0; i8 < m8553e(); i8++) {
            if (m8551c(i8) != c1797g.m8551c(i8)) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        int iM8581c = 1;
        for (int i8 = this.f7922o; i8 < this.f7923p; i8++) {
            iM8581c = (iM8581c * 31) + AbstractC1800j.m8581c(this.f7921n[i8]);
        }
        return iM8581c;
    }

    public String toString() {
        if (m8552d()) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder(m8553e() * 5);
        sb.append('[');
        sb.append(this.f7921n[this.f7922o]);
        int i8 = this.f7922o;
        while (true) {
            i8++;
            if (i8 >= this.f7923p) {
                sb.append(']');
                return sb.toString();
            }
            sb.append(", ");
            sb.append(this.f7921n[i8]);
        }
    }

    private C1797g(long[] jArr) {
        this(jArr, 0, jArr.length);
    }

    private C1797g(long[] jArr, int i8, int i9) {
        this.f7921n = jArr;
        this.f7922o = i8;
        this.f7923p = i9;
    }
}
