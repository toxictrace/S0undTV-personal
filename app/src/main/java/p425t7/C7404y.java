package p425t7;

import java.util.Arrays;
import kotlin.coroutines.jvm.internal.AbstractC6553d;
import kotlin.coroutines.jvm.internal.AbstractC6557h;
import p160R6.C2267A;
import p160R6.C2280l;
import p160R6.C2283o;
import p205W6.InterfaceC2717e;
import p205W6.InterfaceC2721i;
import p214X6.AbstractC2870b;
import p305g7.AbstractC6232n;
import p398q7.AbstractC7066r;
import p398q7.C7062p;
import p398q7.InterfaceC7046h0;
import p416s7.EnumC7269a;
import p434u7.AbstractC7457b;
import p434u7.AbstractC7458c;
import p434u7.AbstractC7459d;
import p434u7.InterfaceC7470o;
import p443v7.C7615E;

/* JADX INFO: renamed from: t7.y */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C7404y extends AbstractC7457b implements InterfaceC7400u, InterfaceC7384e, InterfaceC7470o {

    /* JADX INFO: renamed from: q */
    private final int f32039q;

    /* JADX INFO: renamed from: r */
    private final int f32040r;

    /* JADX INFO: renamed from: s */
    private final EnumC7269a f32041s;

    /* JADX INFO: renamed from: t */
    private Object[] f32042t;

    /* JADX INFO: renamed from: u */
    private long f32043u;

    /* JADX INFO: renamed from: v */
    private long f32044v;

    /* JADX INFO: renamed from: w */
    private int f32045w;

    /* JADX INFO: renamed from: x */
    private int f32046x;

    /* JADX INFO: renamed from: t7.y$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a implements InterfaceC7046h0 {

        /* JADX INFO: renamed from: n */
        public final C7404y f32047n;

        /* JADX INFO: renamed from: o */
        public long f32048o;

        /* JADX INFO: renamed from: p */
        public final Object f32049p;

        /* JADX INFO: renamed from: q */
        public final InterfaceC2717e f32050q;

        public a(C7404y c7404y, long j8, Object obj, InterfaceC2717e interfaceC2717e) {
            this.f32047n = c7404y;
            this.f32048o = j8;
            this.f32049p = obj;
            this.f32050q = interfaceC2717e;
        }

        @Override // p398q7.InterfaceC7046h0
        /* JADX INFO: renamed from: j */
        public void mo13619j() {
            this.f32047n.m34820x(this);
        }
    }

    /* JADX INFO: renamed from: t7.y$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f32051a;

        static {
            int[] iArr = new int[EnumC7269a.values().length];
            try {
                iArr[EnumC7269a.SUSPEND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC7269a.DROP_LATEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC7269a.DROP_OLDEST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f32051a = iArr;
        }
    }

    /* JADX INFO: renamed from: t7.y$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class c extends AbstractC6553d {

        /* JADX INFO: renamed from: n */
        Object f32052n;

        /* JADX INFO: renamed from: o */
        Object f32053o;

        /* JADX INFO: renamed from: p */
        Object f32054p;

        /* JADX INFO: renamed from: q */
        Object f32055q;

        /* JADX INFO: renamed from: r */
        /* synthetic */ Object f32056r;

        /* JADX INFO: renamed from: t */
        int f32058t;

        c(InterfaceC2717e interfaceC2717e) {
            super(interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            this.f32056r = obj;
            this.f32058t |= Integer.MIN_VALUE;
            return C7404y.m34822z(C7404y.this, null, this);
        }
    }

    public C7404y(int i8, int i9, EnumC7269a enumC7269a) {
        this.f32039q = i8;
        this.f32040r = i9;
        this.f32041s = enumC7269a;
    }

    /* JADX INFO: renamed from: A */
    private final void m34791A(long j8) {
        AbstractC7459d[] abstractC7459dArr;
        if (((AbstractC7457b) this).f32470o != 0 && (abstractC7459dArr = ((AbstractC7457b) this).f32469n) != null) {
            for (AbstractC7459d abstractC7459d : abstractC7459dArr) {
                if (abstractC7459d != null) {
                    C7374A c7374a = (C7374A) abstractC7459d;
                    long j9 = c7374a.f31906a;
                    if (j9 >= 0 && j9 < j8) {
                        c7374a.f31906a = j8;
                    }
                }
            }
        }
        this.f32044v = j8;
    }

    /* JADX INFO: renamed from: D */
    private final void m34792D() {
        Object[] objArr = this.f32042t;
        AbstractC6232n.m31000b(objArr);
        AbstractC7405z.m34833f(objArr, m34798J(), null);
        this.f32045w--;
        long jM34798J = m34798J() + 1;
        if (this.f32043u < jM34798J) {
            this.f32043u = jM34798J;
        }
        if (this.f32044v < jM34798J) {
            m34791A(jM34798J);
        }
    }

    /* JADX INFO: renamed from: E */
    static /* synthetic */ Object m34793E(C7404y c7404y, Object obj, InterfaceC2717e interfaceC2717e) throws Throwable {
        if (c7404y.m34825P(obj)) {
            return C2267A.f9604a;
        }
        Object objM34794F = c7404y.m34794F(obj, interfaceC2717e);
        return objM34794F == AbstractC2870b.m13422e() ? objM34794F : C2267A.f9604a;
    }

    /* JADX INFO: renamed from: F */
    private final Object m34794F(Object obj, InterfaceC2717e interfaceC2717e) throws Throwable {
        Throwable th;
        InterfaceC2717e[] interfaceC2717eArrM34796H;
        a aVar;
        C7062p c7062p = new C7062p(AbstractC2870b.m13420c(interfaceC2717e), 1);
        c7062p.m33365G();
        InterfaceC2717e[] interfaceC2717eArrM34796H2 = AbstractC7458c.f32472a;
        synchronized (this) {
            try {
                if (m34804Q(obj)) {
                    try {
                        C2283o.a aVar2 = C2283o.f9622o;
                        c7062p.resumeWith(C2283o.m10694b(C2267A.f9604a));
                        interfaceC2717eArrM34796H = m34796H(interfaceC2717eArrM34796H2);
                        aVar = null;
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                } else {
                    try {
                        aVar = new a(this, m34798J() + ((long) m34802N()), obj, c7062p);
                        m34795G(aVar);
                        this.f32046x++;
                        if (this.f32040r == 0) {
                            interfaceC2717eArrM34796H2 = m34796H(interfaceC2717eArrM34796H2);
                        }
                        interfaceC2717eArrM34796H = interfaceC2717eArrM34796H2;
                    } catch (Throwable th3) {
                        th = th3;
                        th = th;
                        throw th;
                    }
                }
                if (aVar != null) {
                    AbstractC7066r.m33379a(c7062p, aVar);
                }
                for (InterfaceC2717e interfaceC2717e2 : interfaceC2717eArrM34796H) {
                    if (interfaceC2717e2 != null) {
                        C2283o.a aVar3 = C2283o.f9622o;
                        interfaceC2717e2.resumeWith(C2283o.m10694b(C2267A.f9604a));
                    }
                }
                Object objM33363A = c7062p.m33363A();
                if (objM33363A == AbstractC2870b.m13422e()) {
                    AbstractC6557h.m32030c(interfaceC2717e);
                }
                return objM33363A == AbstractC2870b.m13422e() ? objM33363A : C2267A.f9604a;
            } catch (Throwable th4) {
                th = th4;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public final void m34795G(Object obj) {
        int iM34802N = m34802N();
        Object[] objArrM34803O = this.f32042t;
        if (objArrM34803O == null) {
            objArrM34803O = m34803O(null, 0, 2);
        } else if (iM34802N >= objArrM34803O.length) {
            objArrM34803O = m34803O(objArrM34803O, iM34802N, objArrM34803O.length * 2);
        }
        AbstractC7405z.m34833f(objArrM34803O, m34798J() + ((long) iM34802N), obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [W6.e[]] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX INFO: renamed from: H */
    public final InterfaceC2717e[] m34796H(InterfaceC2717e[] interfaceC2717eArr) {
        AbstractC7459d[] abstractC7459dArr;
        C7374A c7374a;
        InterfaceC2717e interfaceC2717e;
        int length = interfaceC2717eArr.length;
        if (((AbstractC7457b) this).f32470o != 0 && (abstractC7459dArr = ((AbstractC7457b) this).f32469n) != null) {
            int length2 = abstractC7459dArr.length;
            int i8 = 0;
            while (i8 < length2) {
                AbstractC7459d abstractC7459d = abstractC7459dArr[i8];
                if (abstractC7459d == null || (interfaceC2717e = (c7374a = (C7374A) abstractC7459d).f31907b) == null || m34806S(c7374a) < 0) {
                    interfaceC2717eArr = interfaceC2717eArr;
                } else {
                    if (length >= interfaceC2717eArr.length) {
                        interfaceC2717eArr = interfaceC2717eArr;
                        interfaceC2717eArr = interfaceC2717eArr;
                        Object[] objArrCopyOf = Arrays.copyOf((Object[]) interfaceC2717eArr, Math.max(2, interfaceC2717eArr.length * 2));
                        AbstractC6232n.m31002d(objArrCopyOf, "copyOf(...)");
                        interfaceC2717eArr = objArrCopyOf;
                    }
                    interfaceC2717eArr = interfaceC2717eArr;
                    interfaceC2717eArr = interfaceC2717eArr;
                    ((InterfaceC2717e[]) interfaceC2717eArr)[length] = interfaceC2717e;
                    c7374a.f31907b = null;
                    length++;
                }
                i8++;
                interfaceC2717eArr = interfaceC2717eArr;
            }
            interfaceC2717eArr = interfaceC2717eArr;
        }
        return (InterfaceC2717e[]) interfaceC2717eArr;
    }

    /* JADX INFO: renamed from: I */
    private final long m34797I() {
        return m34798J() + ((long) this.f32045w);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public final long m34798J() {
        return Math.min(this.f32044v, this.f32043u);
    }

    /* JADX INFO: renamed from: K */
    private final Object m34799K(long j8) {
        Object[] objArr = this.f32042t;
        AbstractC6232n.m31000b(objArr);
        Object objM34832e = AbstractC7405z.m34832e(objArr, j8);
        return objM34832e instanceof a ? ((a) objM34832e).f32049p : objM34832e;
    }

    /* JADX INFO: renamed from: L */
    private final long m34800L() {
        return m34798J() + ((long) this.f32045w) + ((long) this.f32046x);
    }

    /* JADX INFO: renamed from: M */
    private final int m34801M() {
        return (int) ((m34798J() + ((long) this.f32045w)) - this.f32043u);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N */
    public final int m34802N() {
        return this.f32045w + this.f32046x;
    }

    /* JADX INFO: renamed from: O */
    private final Object[] m34803O(Object[] objArr, int i8, int i9) {
        if (i9 <= 0) {
            throw new IllegalStateException("Buffer size overflow");
        }
        Object[] objArr2 = new Object[i9];
        this.f32042t = objArr2;
        if (objArr != null) {
            long jM34798J = m34798J();
            for (int i10 = 0; i10 < i8; i10++) {
                long j8 = ((long) i10) + jM34798J;
                AbstractC7405z.m34833f(objArr2, j8, AbstractC7405z.m34832e(objArr, j8));
            }
        }
        return objArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q */
    public final boolean m34804Q(Object obj) {
        if (m35117k() == 0) {
            return m34805R(obj);
        }
        if (this.f32045w >= this.f32040r && this.f32044v <= this.f32043u) {
            int i8 = b.f32051a[this.f32041s.ordinal()];
            if (i8 == 1) {
                return false;
            }
            if (i8 == 2) {
                return true;
            }
            if (i8 != 3) {
                throw new C2280l();
            }
        }
        m34795G(obj);
        int i9 = this.f32045w + 1;
        this.f32045w = i9;
        if (i9 > this.f32040r) {
            m34792D();
        }
        if (m34801M() > this.f32039q) {
            m34808U(this.f32043u + 1, this.f32044v, m34797I(), m34800L());
        }
        return true;
    }

    /* JADX INFO: renamed from: R */
    private final boolean m34805R(Object obj) {
        if (this.f32039q == 0) {
            return true;
        }
        m34795G(obj);
        int i8 = this.f32045w + 1;
        this.f32045w = i8;
        if (i8 > this.f32039q) {
            m34792D();
        }
        this.f32044v = m34798J() + ((long) this.f32045w);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S */
    public final long m34806S(C7374A c7374a) {
        long j8 = c7374a.f31906a;
        if (j8 >= m34797I() && (this.f32040r > 0 || j8 > m34798J() || this.f32046x == 0)) {
            return -1L;
        }
        return j8;
    }

    /* JADX INFO: renamed from: T */
    private final Object m34807T(C7374A c7374a) {
        Object obj;
        InterfaceC2717e[] interfaceC2717eArrM34826V = AbstractC7458c.f32472a;
        synchronized (this) {
            try {
                long jM34806S = m34806S(c7374a);
                if (jM34806S < 0) {
                    obj = AbstractC7405z.f32059a;
                } else {
                    long j8 = c7374a.f31906a;
                    Object objM34799K = m34799K(jM34806S);
                    c7374a.f31906a = jM34806S + 1;
                    interfaceC2717eArrM34826V = m34826V(j8);
                    obj = objM34799K;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (InterfaceC2717e interfaceC2717e : interfaceC2717eArrM34826V) {
            if (interfaceC2717e != null) {
                C2283o.a aVar = C2283o.f9622o;
                interfaceC2717e.resumeWith(C2283o.m10694b(C2267A.f9604a));
            }
        }
        return obj;
    }

    /* JADX INFO: renamed from: U */
    private final void m34808U(long j8, long j9, long j10, long j11) {
        long jMin = Math.min(j9, j8);
        for (long jM34798J = m34798J(); jM34798J < jMin; jM34798J++) {
            Object[] objArr = this.f32042t;
            AbstractC6232n.m31000b(objArr);
            AbstractC7405z.m34833f(objArr, jM34798J, null);
        }
        this.f32043u = j8;
        this.f32044v = j9;
        this.f32045w = (int) (j10 - jMin);
        this.f32046x = (int) (j11 - j10);
    }

    /* JADX INFO: renamed from: w */
    private final Object m34819w(C7374A c7374a, InterfaceC2717e interfaceC2717e) {
        C7062p c7062p = new C7062p(AbstractC2870b.m13420c(interfaceC2717e), 1);
        c7062p.m33365G();
        synchronized (this) {
            try {
                if (m34806S(c7374a) < 0) {
                    c7374a.f31907b = c7062p;
                } else {
                    C2283o.a aVar = C2283o.f9622o;
                    c7062p.resumeWith(C2283o.m10694b(C2267A.f9604a));
                }
                C2267A c2267a = C2267A.f9604a;
            } catch (Throwable th) {
                throw th;
            }
        }
        Object objM33363A = c7062p.m33363A();
        if (objM33363A == AbstractC2870b.m13422e()) {
            AbstractC6557h.m32030c(interfaceC2717e);
        }
        return objM33363A == AbstractC2870b.m13422e() ? objM33363A : C2267A.f9604a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public final void m34820x(a aVar) {
        synchronized (this) {
            if (aVar.f32048o < m34798J()) {
                return;
            }
            Object[] objArr = this.f32042t;
            AbstractC6232n.m31000b(objArr);
            if (AbstractC7405z.m34832e(objArr, aVar.f32048o) != aVar) {
                return;
            }
            AbstractC7405z.m34833f(objArr, aVar.f32048o, AbstractC7405z.f32059a);
            m34821y();
            C2267A c2267a = C2267A.f9604a;
        }
    }

    /* JADX INFO: renamed from: y */
    private final void m34821y() {
        if (this.f32040r != 0 || this.f32046x > 1) {
            Object[] objArr = this.f32042t;
            AbstractC6232n.m31000b(objArr);
            while (this.f32046x > 0 && AbstractC7405z.m34832e(objArr, (m34798J() + ((long) m34802N())) - 1) == AbstractC7405z.f32059a) {
                this.f32046x--;
                AbstractC7405z.m34833f(objArr, m34798J() + ((long) m34802N()), null);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x009a A[Catch: all -> 0x0042, TryCatch #1 {all -> 0x0042, blocks: (B:15:0x003b, B:32:0x0092, B:34:0x009a, B:38:0x00ad, B:39:0x00b0, B:22:0x005d), top: B:48:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00ad A[Catch: all -> 0x0042, TryCatch #1 {all -> 0x0042, blocks: (B:15:0x003b, B:32:0x0092, B:34:0x009a, B:38:0x00ad, B:39:0x00b0, B:22:0x005d), top: B:48:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00be, code lost:
    
        if (r10 == r1) goto L41;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object, t7.f] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r5v1, types: [u7.b] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.Object, t7.y] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [t7.f] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v2, types: [u7.d] */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.Object, t7.A] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v9, types: [t7.A] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00be -> B:16:0x003e). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static /* synthetic */ java.lang.Object m34822z(p425t7.C7404y r8, p425t7.InterfaceC7385f r9, p205W6.InterfaceC2717e r10) throws java.lang.Throwable {
        /*
            boolean r0 = r10 instanceof p425t7.C7404y.c
            if (r0 == 0) goto L13
            r0 = r10
            t7.y$c r0 = (p425t7.C7404y.c) r0
            int r1 = r0.f32058t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f32058t = r1
            goto L18
        L13:
            t7.y$c r0 = new t7.y$c
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f32056r
            java.lang.Object r1 = p214X6.AbstractC2870b.m13422e()
            int r2 = r0.f32058t
            r3 = 3
            r4 = 2
            if (r2 == 0) goto L77
            r8 = 1
            if (r2 == r8) goto L61
            if (r2 == r4) goto L4d
            if (r2 != r3) goto L45
            java.lang.Object r8 = r0.f32055q
            q7.B0 r8 = (p398q7.InterfaceC6976B0) r8
            java.lang.Object r9 = r0.f32054p
            t7.A r9 = (p425t7.C7374A) r9
            java.lang.Object r2 = r0.f32053o
            t7.f r2 = (p425t7.InterfaceC7385f) r2
            java.lang.Object r5 = r0.f32052n
            t7.y r5 = (p425t7.C7404y) r5
            p160R6.AbstractC2284p.m10703b(r10)     // Catch: java.lang.Throwable -> L42
        L3e:
            r10 = r2
            r2 = r8
            r8 = r5
            goto L8f
        L42:
            r8 = move-exception
            goto Lc4
        L45:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L4d:
            java.lang.Object r8 = r0.f32055q
            q7.B0 r8 = (p398q7.InterfaceC6976B0) r8
            java.lang.Object r9 = r0.f32054p
            t7.A r9 = (p425t7.C7374A) r9
            java.lang.Object r2 = r0.f32053o
            t7.f r2 = (p425t7.InterfaceC7385f) r2
            java.lang.Object r5 = r0.f32052n
            t7.y r5 = (p425t7.C7404y) r5
            p160R6.AbstractC2284p.m10703b(r10)     // Catch: java.lang.Throwable -> L42
            goto L92
        L61:
            java.lang.Object r8 = r0.f32054p
            r9 = r8
            t7.A r9 = (p425t7.C7374A) r9
            java.lang.Object r8 = r0.f32053o
            t7.f r8 = (p425t7.InterfaceC7385f) r8
            java.lang.Object r2 = r0.f32052n
            t7.y r2 = (p425t7.C7404y) r2
            p160R6.AbstractC2284p.m10703b(r10)     // Catch: java.lang.Throwable -> L74
            r10 = r8
            r8 = r2
            goto L83
        L74:
            r8 = move-exception
            r5 = r2
            goto Lc4
        L77:
            p160R6.AbstractC2284p.m10703b(r10)
            u7.d r10 = r8.m35115g()
            t7.A r10 = (p425t7.C7374A) r10
            r7 = r10
            r10 = r9
            r9 = r7
        L83:
            W6.i r2 = r0.getContext()     // Catch: java.lang.Throwable -> Lc1
            q7.B0$b r5 = p398q7.InterfaceC6976B0.f30661l     // Catch: java.lang.Throwable -> Lc1
            W6.i$b r2 = r2.mo10367c(r5)     // Catch: java.lang.Throwable -> Lc1
            q7.B0 r2 = (p398q7.InterfaceC6976B0) r2     // Catch: java.lang.Throwable -> Lc1
        L8f:
            r5 = r8
            r8 = r2
            r2 = r10
        L92:
            java.lang.Object r10 = r5.m34807T(r9)     // Catch: java.lang.Throwable -> L42
            v7.E r6 = p425t7.AbstractC7405z.f32059a     // Catch: java.lang.Throwable -> L42
            if (r10 != r6) goto Lab
            r0.f32052n = r5     // Catch: java.lang.Throwable -> L42
            r0.f32053o = r2     // Catch: java.lang.Throwable -> L42
            r0.f32054p = r9     // Catch: java.lang.Throwable -> L42
            r0.f32055q = r8     // Catch: java.lang.Throwable -> L42
            r0.f32058t = r4     // Catch: java.lang.Throwable -> L42
            java.lang.Object r10 = r5.m34819w(r9, r0)     // Catch: java.lang.Throwable -> L42
            if (r10 != r1) goto L92
            goto Lc0
        Lab:
            if (r8 == 0) goto Lb0
            p398q7.AbstractC6982E0.m33072f(r8)     // Catch: java.lang.Throwable -> L42
        Lb0:
            r0.f32052n = r5     // Catch: java.lang.Throwable -> L42
            r0.f32053o = r2     // Catch: java.lang.Throwable -> L42
            r0.f32054p = r9     // Catch: java.lang.Throwable -> L42
            r0.f32055q = r8     // Catch: java.lang.Throwable -> L42
            r0.f32058t = r3     // Catch: java.lang.Throwable -> L42
            java.lang.Object r10 = r2.mo2556b(r10, r0)     // Catch: java.lang.Throwable -> L42
            if (r10 != r1) goto L3e
        Lc0:
            return r1
        Lc1:
            r10 = move-exception
            r5 = r8
            r8 = r10
        Lc4:
            r5.m35116j(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p425t7.C7404y.m34822z(t7.y, t7.f, W6.e):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p434u7.AbstractC7457b
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public C7374A mo34714h() {
        return new C7374A();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p434u7.AbstractC7457b
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public C7374A[] mo34715i(int i8) {
        return new C7374A[i8];
    }

    /* JADX INFO: renamed from: P */
    public boolean m34825P(Object obj) {
        int i8;
        boolean z8;
        InterfaceC2717e[] interfaceC2717eArrM34796H = AbstractC7458c.f32472a;
        synchronized (this) {
            if (m34804Q(obj)) {
                interfaceC2717eArrM34796H = m34796H(interfaceC2717eArrM34796H);
                z8 = true;
            } else {
                z8 = false;
            }
        }
        for (InterfaceC2717e interfaceC2717e : interfaceC2717eArrM34796H) {
            if (interfaceC2717e != null) {
                C2283o.a aVar = C2283o.f9622o;
                interfaceC2717e.resumeWith(C2283o.m10694b(C2267A.f9604a));
            }
        }
        return z8;
    }

    /* JADX INFO: renamed from: V */
    public final InterfaceC2717e[] m34826V(long j8) {
        long j9;
        long j10;
        long j11;
        AbstractC7459d[] abstractC7459dArr;
        if (j8 > this.f32044v) {
            return AbstractC7458c.f32472a;
        }
        long jM34798J = m34798J();
        long j12 = ((long) this.f32045w) + jM34798J;
        if (this.f32040r == 0 && this.f32046x > 0) {
            j12++;
        }
        if (((AbstractC7457b) this).f32470o != 0 && (abstractC7459dArr = ((AbstractC7457b) this).f32469n) != null) {
            for (AbstractC7459d abstractC7459d : abstractC7459dArr) {
                if (abstractC7459d != null) {
                    long j13 = ((C7374A) abstractC7459d).f31906a;
                    if (j13 >= 0 && j13 < j12) {
                        j12 = j13;
                    }
                }
            }
        }
        if (j12 <= this.f32044v) {
            return AbstractC7458c.f32472a;
        }
        long jM34797I = m34797I();
        int iMin = m35117k() > 0 ? Math.min(this.f32046x, this.f32040r - ((int) (jM34797I - j12))) : this.f32046x;
        InterfaceC2717e[] interfaceC2717eArr = AbstractC7458c.f32472a;
        long j14 = ((long) this.f32046x) + jM34797I;
        if (iMin > 0) {
            interfaceC2717eArr = new InterfaceC2717e[iMin];
            Object[] objArr = this.f32042t;
            AbstractC6232n.m31000b(objArr);
            j11 = 1;
            long j15 = jM34797I;
            int i8 = 0;
            while (true) {
                if (jM34797I >= j14) {
                    j9 = jM34798J;
                    j10 = j12;
                    jM34797I = j15;
                    break;
                }
                Object objM34832e = AbstractC7405z.m34832e(objArr, jM34797I);
                j9 = jM34798J;
                C7615E c7615e = AbstractC7405z.f32059a;
                if (objM34832e != c7615e) {
                    AbstractC6232n.m31001c(objM34832e, "null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter");
                    a aVar = (a) objM34832e;
                    int i9 = i8 + 1;
                    j10 = j12;
                    interfaceC2717eArr[i8] = aVar.f32050q;
                    AbstractC7405z.m34833f(objArr, jM34797I, c7615e);
                    AbstractC7405z.m34833f(objArr, j15, aVar.f32049p);
                    long j16 = j15 + 1;
                    if (i9 >= iMin) {
                        jM34797I = j16;
                        break;
                    }
                    i8 = i9;
                    j15 = j16;
                } else {
                    j10 = j12;
                }
                jM34797I++;
                jM34798J = j9;
                j12 = j10;
            }
        } else {
            j9 = jM34798J;
            j10 = j12;
            j11 = 1;
        }
        InterfaceC2717e[] interfaceC2717eArr2 = interfaceC2717eArr;
        int i10 = (int) (jM34797I - j9);
        long j17 = m35117k() == 0 ? jM34797I : j10;
        long jMax = Math.max(this.f32043u, jM34797I - ((long) Math.min(this.f32039q, i10)));
        if (this.f32040r == 0 && jMax < j14) {
            Object[] objArr2 = this.f32042t;
            AbstractC6232n.m31000b(objArr2);
            if (AbstractC6232n.m30999a(AbstractC7405z.m34832e(objArr2, jMax), AbstractC7405z.f32059a)) {
                jM34797I += j11;
                jMax += j11;
            }
        }
        m34808U(jMax, j17, jM34797I, j14);
        m34821y();
        return !(interfaceC2717eArr2.length == 0) ? m34796H(interfaceC2717eArr2) : interfaceC2717eArr2;
    }

    /* JADX INFO: renamed from: W */
    public final long m34827W() {
        long j8 = this.f32043u;
        if (j8 < this.f32044v) {
            this.f32044v = j8;
        }
        return j8;
    }

    @Override // p425t7.InterfaceC7403x, p425t7.InterfaceC7384e
    /* JADX INFO: renamed from: a */
    public Object mo11351a(InterfaceC7385f interfaceC7385f, InterfaceC2717e interfaceC2717e) {
        return m34822z(this, interfaceC7385f, interfaceC2717e);
    }

    @Override // p425t7.InterfaceC7400u, p425t7.InterfaceC7385f
    /* JADX INFO: renamed from: b */
    public Object mo2556b(Object obj, InterfaceC2717e interfaceC2717e) {
        return m34793E(this, obj, interfaceC2717e);
    }

    @Override // p434u7.InterfaceC7470o
    /* JADX INFO: renamed from: c */
    public InterfaceC7384e mo34712c(InterfaceC2721i interfaceC2721i, int i8, EnumC7269a enumC7269a) {
        return AbstractC7405z.m34831d(this, interfaceC2721i, i8, enumC7269a);
    }
}
