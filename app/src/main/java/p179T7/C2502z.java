package p179T7;

import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: T7.z */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2502z {

    /* JADX INFO: renamed from: c */
    public static final a f10677c = new a(null);

    /* JADX INFO: renamed from: a */
    private int f10678a;

    /* JADX INFO: renamed from: b */
    private final int[] f10679b = new int[10];

    /* JADX INFO: renamed from: T7.z$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m11946a(int i8) {
        return this.f10679b[i8];
    }

    /* JADX INFO: renamed from: b */
    public final int m11947b() {
        if ((this.f10678a & 2) != 0) {
            return this.f10679b[1];
        }
        return -1;
    }

    /* JADX INFO: renamed from: c */
    public final int m11948c() {
        if ((this.f10678a & 16) != 0) {
            return this.f10679b[4];
        }
        return 65535;
    }

    /* JADX INFO: renamed from: d */
    public final int m11949d() {
        if ((this.f10678a & 8) != 0) {
            return this.f10679b[3];
        }
        return Integer.MAX_VALUE;
    }

    /* JADX INFO: renamed from: e */
    public final int m11950e(int i8) {
        return (this.f10678a & 32) != 0 ? this.f10679b[5] : i8;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m11951f(int i8) {
        return ((1 << i8) & this.f10678a) != 0;
    }

    /* JADX INFO: renamed from: g */
    public final void m11952g(C2502z c2502z) {
        AbstractC6232n.m31003e(c2502z, "other");
        for (int i8 = 0; i8 < 10; i8++) {
            if (c2502z.m11951f(i8)) {
                m11953h(i8, c2502z.m11946a(i8));
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final C2502z m11953h(int i8, int i9) {
        if (i8 >= 0) {
            int[] iArr = this.f10679b;
            if (i8 < iArr.length) {
                this.f10678a = (1 << i8) | this.f10678a;
                iArr[i8] = i9;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: i */
    public final int m11954i() {
        return Integer.bitCount(this.f10678a);
    }
}
