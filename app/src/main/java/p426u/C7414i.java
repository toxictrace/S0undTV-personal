package p426u;

import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: renamed from: u.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7414i implements Comparable {

    /* JADX INFO: renamed from: E */
    private static int f32119E = 1;

    /* JADX INFO: renamed from: n */
    public boolean f32124n;

    /* JADX INFO: renamed from: o */
    private String f32125o;

    /* JADX INFO: renamed from: s */
    public float f32129s;

    /* JADX INFO: renamed from: w */
    a f32133w;

    /* JADX INFO: renamed from: p */
    public int f32126p = -1;

    /* JADX INFO: renamed from: q */
    int f32127q = -1;

    /* JADX INFO: renamed from: r */
    public int f32128r = 0;

    /* JADX INFO: renamed from: t */
    public boolean f32130t = false;

    /* JADX INFO: renamed from: u */
    float[] f32131u = new float[9];

    /* JADX INFO: renamed from: v */
    float[] f32132v = new float[9];

    /* JADX INFO: renamed from: x */
    C7407b[] f32134x = new C7407b[16];

    /* JADX INFO: renamed from: y */
    int f32135y = 0;

    /* JADX INFO: renamed from: z */
    public int f32136z = 0;

    /* JADX INFO: renamed from: A */
    boolean f32120A = false;

    /* JADX INFO: renamed from: B */
    int f32121B = -1;

    /* JADX INFO: renamed from: C */
    float f32122C = 0.0f;

    /* JADX INFO: renamed from: D */
    HashSet f32123D = null;

    /* JADX INFO: renamed from: u.i$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum a {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    public C7414i(a aVar, String str) {
        this.f32133w = aVar;
    }

    /* JADX INFO: renamed from: i */
    static void m34918i() {
        f32119E++;
    }

    /* JADX INFO: renamed from: b */
    public final void m34919b(C7407b c7407b) {
        int i8 = 0;
        while (true) {
            int i9 = this.f32135y;
            if (i8 >= i9) {
                C7407b[] c7407bArr = this.f32134x;
                if (i9 >= c7407bArr.length) {
                    this.f32134x = (C7407b[]) Arrays.copyOf(c7407bArr, c7407bArr.length * 2);
                }
                C7407b[] c7407bArr2 = this.f32134x;
                int i10 = this.f32135y;
                c7407bArr2[i10] = c7407b;
                this.f32135y = i10 + 1;
                return;
            }
            if (this.f32134x[i8] == c7407b) {
                return;
            } else {
                i8++;
            }
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public int compareTo(C7414i c7414i) {
        return this.f32126p - c7414i.f32126p;
    }

    /* JADX INFO: renamed from: j */
    public final void m34921j(C7407b c7407b) {
        int i8 = this.f32135y;
        int i9 = 0;
        while (i9 < i8) {
            if (this.f32134x[i9] == c7407b) {
                while (i9 < i8 - 1) {
                    C7407b[] c7407bArr = this.f32134x;
                    int i10 = i9 + 1;
                    c7407bArr[i9] = c7407bArr[i10];
                    i9 = i10;
                }
                this.f32135y--;
                return;
            }
            i9++;
        }
    }

    /* JADX INFO: renamed from: k */
    public void m34922k() {
        this.f32125o = null;
        this.f32133w = a.UNKNOWN;
        this.f32128r = 0;
        this.f32126p = -1;
        this.f32127q = -1;
        this.f32129s = 0.0f;
        this.f32130t = false;
        this.f32120A = false;
        this.f32121B = -1;
        this.f32122C = 0.0f;
        int i8 = this.f32135y;
        for (int i9 = 0; i9 < i8; i9++) {
            this.f32134x[i9] = null;
        }
        this.f32135y = 0;
        this.f32136z = 0;
        this.f32124n = false;
        Arrays.fill(this.f32132v, 0.0f);
    }

    /* JADX INFO: renamed from: m */
    public void m34923m(C7409d c7409d, float f9) {
        this.f32129s = f9;
        this.f32130t = true;
        this.f32120A = false;
        this.f32121B = -1;
        this.f32122C = 0.0f;
        int i8 = this.f32135y;
        this.f32127q = -1;
        for (int i9 = 0; i9 < i8; i9++) {
            this.f32134x[i9].m34847A(c7409d, this, false);
        }
        this.f32135y = 0;
    }

    /* JADX INFO: renamed from: n */
    public void m34924n(a aVar, String str) {
        this.f32133w = aVar;
    }

    /* JADX INFO: renamed from: o */
    public final void m34925o(C7409d c7409d, C7407b c7407b) {
        int i8 = this.f32135y;
        for (int i9 = 0; i9 < i8; i9++) {
            this.f32134x[i9].mo34848B(c7409d, c7407b, false);
        }
        this.f32135y = 0;
    }

    public String toString() {
        if (this.f32125o != null) {
            return "" + this.f32125o;
        }
        return "" + this.f32126p;
    }
}
