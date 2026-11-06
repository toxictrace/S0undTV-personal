package p155R1;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import p160R6.C2267A;
import p237a2.InterfaceC3147f;
import p237a2.InterfaceC3148g;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: R1.H */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2209H implements InterfaceC3148g, InterfaceC3147f {

    /* JADX INFO: renamed from: v */
    public static final a f9321v = new a(null);

    /* JADX INFO: renamed from: w */
    public static final TreeMap f9322w = new TreeMap();

    /* JADX INFO: renamed from: n */
    private final int f9323n;

    /* JADX INFO: renamed from: o */
    private volatile String f9324o;

    /* JADX INFO: renamed from: p */
    public final long[] f9325p;

    /* JADX INFO: renamed from: q */
    public final double[] f9326q;

    /* JADX INFO: renamed from: r */
    public final String[] f9327r;

    /* JADX INFO: renamed from: s */
    public final byte[][] f9328s;

    /* JADX INFO: renamed from: t */
    private final int[] f9329t;

    /* JADX INFO: renamed from: u */
    private int f9330u;

    /* JADX INFO: renamed from: R1.H$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C2209H m10408a(String str, int i8) {
            AbstractC6232n.m31003e(str, "query");
            TreeMap treeMap = C2209H.f9322w;
            synchronized (treeMap) {
                Map.Entry entryCeilingEntry = treeMap.ceilingEntry(Integer.valueOf(i8));
                if (entryCeilingEntry == null) {
                    C2267A c2267a = C2267A.f9604a;
                    C2209H c2209h = new C2209H(i8, null);
                    c2209h.m10406m(str, i8);
                    return c2209h;
                }
                treeMap.remove(entryCeilingEntry.getKey());
                C2209H c2209h2 = (C2209H) entryCeilingEntry.getValue();
                c2209h2.m10406m(str, i8);
                AbstractC6232n.m31000b(c2209h2);
                return c2209h2;
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m10409b() {
            TreeMap treeMap = C2209H.f9322w;
            if (treeMap.size() <= 15) {
                return;
            }
            int size = treeMap.size() - 10;
            Iterator it = treeMap.descendingKeySet().iterator();
            AbstractC6232n.m31002d(it, "iterator(...)");
            while (true) {
                int i8 = size - 1;
                if (size <= 0) {
                    return;
                }
                it.next();
                it.remove();
                size = i8;
            }
        }

        private a() {
        }
    }

    public /* synthetic */ C2209H(int i8, AbstractC6226h abstractC6226h) {
        this(i8);
    }

    /* JADX INFO: renamed from: c */
    public static final C2209H m10397c(String str, int i8) {
        return f9321v.m10408a(str, i8);
    }

    @Override // p237a2.InterfaceC3147f
    /* JADX INFO: renamed from: C */
    public void mo10398C(int i8, String str) {
        AbstractC6232n.m31003e(str, "value");
        this.f9329t[i8] = 4;
        this.f9327r[i8] = str;
    }

    @Override // p237a2.InterfaceC3147f
    /* JADX INFO: renamed from: K */
    public void mo10399K(int i8, double d9) {
        this.f9329t[i8] = 3;
        this.f9326q[i8] = d9;
    }

    @Override // p237a2.InterfaceC3148g
    /* JADX INFO: renamed from: a */
    public void mo10400a(InterfaceC3147f interfaceC3147f) {
        AbstractC6232n.m31003e(interfaceC3147f, "statement");
        int iM10405k = m10405k();
        if (1 > iM10405k) {
            return;
        }
        int i8 = 1;
        while (true) {
            int i9 = this.f9329t[i8];
            if (i9 == 1) {
                interfaceC3147f.mo10403h(i8);
            } else if (i9 == 2) {
                interfaceC3147f.mo10402g(i8, this.f9325p[i8]);
            } else if (i9 == 3) {
                interfaceC3147f.mo10399K(i8, this.f9326q[i8]);
            } else if (i9 == 4) {
                String str = this.f9327r[i8];
                if (str == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                interfaceC3147f.mo10398C(i8, str);
            } else if (i9 == 5) {
                byte[] bArr = this.f9328s[i8];
                if (bArr == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                interfaceC3147f.mo10404j0(i8, bArr);
            }
            if (i8 == iM10405k) {
                return;
            } else {
                i8++;
            }
        }
    }

    @Override // p237a2.InterfaceC3148g
    /* JADX INFO: renamed from: b */
    public String mo10401b() {
        String str = this.f9324o;
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("Required value was null.");
    }

    @Override // p237a2.InterfaceC3147f
    /* JADX INFO: renamed from: g */
    public void mo10402g(int i8, long j8) {
        this.f9329t[i8] = 2;
        this.f9325p[i8] = j8;
    }

    @Override // p237a2.InterfaceC3147f
    /* JADX INFO: renamed from: h */
    public void mo10403h(int i8) {
        this.f9329t[i8] = 1;
    }

    @Override // p237a2.InterfaceC3147f
    /* JADX INFO: renamed from: j0 */
    public void mo10404j0(int i8, byte[] bArr) {
        AbstractC6232n.m31003e(bArr, "value");
        this.f9329t[i8] = 5;
        this.f9328s[i8] = bArr;
    }

    /* JADX INFO: renamed from: k */
    public int m10405k() {
        return this.f9330u;
    }

    /* JADX INFO: renamed from: m */
    public final void m10406m(String str, int i8) {
        AbstractC6232n.m31003e(str, "query");
        this.f9324o = str;
        this.f9330u = i8;
    }

    /* JADX INFO: renamed from: n */
    public final void m10407n() {
        TreeMap treeMap = f9322w;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.f9323n), this);
            f9321v.m10409b();
            C2267A c2267a = C2267A.f9604a;
        }
    }

    private C2209H(int i8) {
        this.f9323n = i8;
        int i9 = i8 + 1;
        this.f9329t = new int[i9];
        this.f9325p = new long[i9];
        this.f9326q = new double[i9];
        this.f9327r = new String[i9];
        this.f9328s = new byte[i9][];
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
