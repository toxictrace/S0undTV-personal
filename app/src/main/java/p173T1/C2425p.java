package p173T1;

import kotlin.coroutines.jvm.internal.AbstractC6551b;
import kotlin.coroutines.jvm.internal.AbstractC6553d;
import p155R1.InterfaceC2215N;
import p155R1.InterfaceC2216O;
import p160R6.AbstractC2284p;
import p160R6.C2267A;
import p160R6.C2272d;
import p160R6.C2280l;
import p164S1.AbstractC2324d;
import p169S6.AbstractC2370p;
import p169S6.C2363i;
import p205W6.InterfaceC2717e;
import p214X6.AbstractC2870b;
import p227Z1.AbstractC3040a;
import p227Z1.AbstractC3043d;
import p227Z1.InterfaceC3041b;
import p227Z1.InterfaceC3044e;
import p275d7.AbstractC5886a;
import p295f7.InterfaceC6123l;
import p295f7.InterfaceC6127p;
import p305g7.AbstractC6232n;
import p479z7.InterfaceC8012a;

/* JADX INFO: renamed from: T1.p */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C2425p implements InterfaceC2216O, InterfaceC2426q {

    /* JADX INFO: renamed from: a */
    private final C2411b f10105a;

    /* JADX INFO: renamed from: b */
    private final C2419j f10106b;

    /* JADX INFO: renamed from: c */
    private final boolean f10107c;

    /* JADX INFO: renamed from: d */
    private final C2363i f10108d;

    /* JADX INFO: renamed from: e */
    private volatile boolean f10109e;

    /* JADX INFO: renamed from: T1.p$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private final class a implements InterfaceC3044e {

        /* JADX INFO: renamed from: n */
        private final InterfaceC3044e f10110n;

        /* JADX INFO: renamed from: o */
        private final long f10111o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ C2425p f10112p;

        public a(C2425p c2425p, InterfaceC3044e interfaceC3044e) {
            AbstractC6232n.m31003e(interfaceC3044e, "delegate");
            this.f10112p = c2425p;
            this.f10110n = interfaceC3044e;
            this.f10111o = AbstractC2324d.m10838b();
        }

        @Override // p227Z1.InterfaceC3044e
        /* JADX INFO: renamed from: Q */
        public /* synthetic */ boolean mo11339Q(int i8) {
            return AbstractC3043d.m14029a(this, i8);
        }

        @Override // p227Z1.InterfaceC3044e
        /* JADX INFO: renamed from: U0 */
        public boolean mo11340U0() {
            if (this.f10112p.f10109e) {
                AbstractC3040a.m14028b(21, "Statement is recycled");
                throw new C2272d();
            }
            if (this.f10111o == AbstractC2324d.m10838b()) {
                return this.f10110n.mo11340U0();
            }
            AbstractC3040a.m14028b(21, "Attempted to use statement on a different thread");
            throw new C2272d();
        }

        @Override // p227Z1.InterfaceC3044e
        /* JADX INFO: renamed from: W */
        public void mo11341W(int i8, String str) {
            AbstractC6232n.m31003e(str, "value");
            if (this.f10112p.f10109e) {
                AbstractC3040a.m14028b(21, "Statement is recycled");
                throw new C2272d();
            }
            if (this.f10111o == AbstractC2324d.m10838b()) {
                this.f10110n.mo11341W(i8, str);
            } else {
                AbstractC3040a.m14028b(21, "Attempted to use statement on a different thread");
                throw new C2272d();
            }
        }

        @Override // p227Z1.InterfaceC3044e, java.lang.AutoCloseable
        public void close() {
            if (this.f10112p.f10109e) {
                AbstractC3040a.m14028b(21, "Statement is recycled");
                throw new C2272d();
            }
            if (this.f10111o == AbstractC2324d.m10838b()) {
                this.f10110n.close();
            } else {
                AbstractC3040a.m14028b(21, "Attempted to use statement on a different thread");
                throw new C2272d();
            }
        }

        @Override // p227Z1.InterfaceC3044e
        /* JADX INFO: renamed from: g */
        public void mo11342g(int i8, long j8) {
            if (this.f10112p.f10109e) {
                AbstractC3040a.m14028b(21, "Statement is recycled");
                throw new C2272d();
            }
            if (this.f10111o == AbstractC2324d.m10838b()) {
                this.f10110n.mo11342g(i8, j8);
            } else {
                AbstractC3040a.m14028b(21, "Attempted to use statement on a different thread");
                throw new C2272d();
            }
        }

        @Override // p227Z1.InterfaceC3044e
        public int getColumnCount() {
            if (this.f10112p.f10109e) {
                AbstractC3040a.m14028b(21, "Statement is recycled");
                throw new C2272d();
            }
            if (this.f10111o == AbstractC2324d.m10838b()) {
                return this.f10110n.getColumnCount();
            }
            AbstractC3040a.m14028b(21, "Attempted to use statement on a different thread");
            throw new C2272d();
        }

        @Override // p227Z1.InterfaceC3044e
        public String getColumnName(int i8) {
            if (this.f10112p.f10109e) {
                AbstractC3040a.m14028b(21, "Statement is recycled");
                throw new C2272d();
            }
            if (this.f10111o == AbstractC2324d.m10838b()) {
                return this.f10110n.getColumnName(i8);
            }
            AbstractC3040a.m14028b(21, "Attempted to use statement on a different thread");
            throw new C2272d();
        }

        @Override // p227Z1.InterfaceC3044e
        public long getLong(int i8) {
            if (this.f10112p.f10109e) {
                AbstractC3040a.m14028b(21, "Statement is recycled");
                throw new C2272d();
            }
            if (this.f10111o == AbstractC2324d.m10838b()) {
                return this.f10110n.getLong(i8);
            }
            AbstractC3040a.m14028b(21, "Attempted to use statement on a different thread");
            throw new C2272d();
        }

        @Override // p227Z1.InterfaceC3044e
        /* JADX INFO: renamed from: h */
        public void mo11343h(int i8) {
            if (this.f10112p.f10109e) {
                AbstractC3040a.m14028b(21, "Statement is recycled");
                throw new C2272d();
            }
            if (this.f10111o == AbstractC2324d.m10838b()) {
                this.f10110n.mo11343h(i8);
            } else {
                AbstractC3040a.m14028b(21, "Attempted to use statement on a different thread");
                throw new C2272d();
            }
        }

        @Override // p227Z1.InterfaceC3044e
        public boolean isNull(int i8) {
            if (this.f10112p.f10109e) {
                AbstractC3040a.m14028b(21, "Statement is recycled");
                throw new C2272d();
            }
            if (this.f10111o == AbstractC2324d.m10838b()) {
                return this.f10110n.isNull(i8);
            }
            AbstractC3040a.m14028b(21, "Attempted to use statement on a different thread");
            throw new C2272d();
        }

        @Override // p227Z1.InterfaceC3044e
        /* JADX INFO: renamed from: l */
        public void mo11344l() {
            if (this.f10112p.f10109e) {
                AbstractC3040a.m14028b(21, "Statement is recycled");
                throw new C2272d();
            }
            if (this.f10111o == AbstractC2324d.m10838b()) {
                this.f10110n.mo11344l();
            } else {
                AbstractC3040a.m14028b(21, "Attempted to use statement on a different thread");
                throw new C2272d();
            }
        }

        @Override // p227Z1.InterfaceC3044e
        public void reset() {
            if (this.f10112p.f10109e) {
                AbstractC3040a.m14028b(21, "Statement is recycled");
                throw new C2272d();
            }
            if (this.f10111o == AbstractC2324d.m10838b()) {
                this.f10110n.reset();
            } else {
                AbstractC3040a.m14028b(21, "Attempted to use statement on a different thread");
                throw new C2272d();
            }
        }

        @Override // p227Z1.InterfaceC3044e
        /* JADX INFO: renamed from: x0 */
        public String mo11345x0(int i8) {
            if (this.f10112p.f10109e) {
                AbstractC3040a.m14028b(21, "Statement is recycled");
                throw new C2272d();
            }
            if (this.f10111o == AbstractC2324d.m10838b()) {
                return this.f10110n.mo11345x0(i8);
            }
            AbstractC3040a.m14028b(21, "Attempted to use statement on a different thread");
            throw new C2272d();
        }
    }

    /* JADX INFO: renamed from: T1.p$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private final class b implements InterfaceC2215N, InterfaceC2426q {
        public b() {
        }

        @Override // p155R1.InterfaceC2238q
        /* JADX INFO: renamed from: b */
        public Object mo10533b(String str, InterfaceC6123l interfaceC6123l, InterfaceC2717e interfaceC2717e) {
            return C2425p.this.mo10533b(str, interfaceC6123l, interfaceC2717e);
        }

        @Override // p173T1.InterfaceC2426q
        /* JADX INFO: renamed from: c */
        public InterfaceC3041b mo11354c() {
            return C2425p.this.mo11354c();
        }
    }

    /* JADX INFO: renamed from: T1.p$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class c {

        /* JADX INFO: renamed from: a */
        private final int f10114a;

        /* JADX INFO: renamed from: b */
        private boolean f10115b;

        public c(int i8, boolean z8) {
            this.f10114a = i8;
            this.f10115b = z8;
        }

        /* JADX INFO: renamed from: a */
        public final int m11378a() {
            return this.f10114a;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m11379b() {
            return this.f10115b;
        }
    }

    /* JADX INFO: renamed from: T1.p$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final /* synthetic */ class d {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f10116a;

        static {
            int[] iArr = new int[InterfaceC2216O.a.values().length];
            try {
                iArr[InterfaceC2216O.a.DEFERRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InterfaceC2216O.a.IMMEDIATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InterfaceC2216O.a.EXCLUSIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f10116a = iArr;
        }
    }

    /* JADX INFO: renamed from: T1.p$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class e extends AbstractC6553d {

        /* JADX INFO: renamed from: n */
        Object f10117n;

        /* JADX INFO: renamed from: o */
        Object f10118o;

        /* JADX INFO: renamed from: p */
        /* synthetic */ Object f10119p;

        /* JADX INFO: renamed from: r */
        int f10121r;

        e(InterfaceC2717e interfaceC2717e) {
            super(interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            this.f10119p = obj;
            this.f10121r |= Integer.MIN_VALUE;
            return C2425p.this.m11371i(null, this);
        }
    }

    /* JADX INFO: renamed from: T1.p$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class f extends AbstractC6553d {

        /* JADX INFO: renamed from: n */
        boolean f10122n;

        /* JADX INFO: renamed from: o */
        Object f10123o;

        /* JADX INFO: renamed from: p */
        /* synthetic */ Object f10124p;

        /* JADX INFO: renamed from: r */
        int f10126r;

        f(InterfaceC2717e interfaceC2717e) {
            super(interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            this.f10124p = obj;
            this.f10126r |= Integer.MIN_VALUE;
            return C2425p.this.m11372j(false, this);
        }
    }

    /* JADX INFO: renamed from: T1.p$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class g extends AbstractC6553d {

        /* JADX INFO: renamed from: n */
        Object f10127n;

        /* JADX INFO: renamed from: o */
        Object f10128o;

        /* JADX INFO: renamed from: p */
        int f10129p;

        /* JADX INFO: renamed from: q */
        /* synthetic */ Object f10130q;

        /* JADX INFO: renamed from: s */
        int f10132s;

        g(InterfaceC2717e interfaceC2717e) {
            super(interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            this.f10130q = obj;
            this.f10132s |= Integer.MIN_VALUE;
            return C2425p.this.m11373o(null, null, this);
        }
    }

    /* JADX INFO: renamed from: T1.p$h */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class h extends AbstractC6553d {

        /* JADX INFO: renamed from: n */
        Object f10133n;

        /* JADX INFO: renamed from: o */
        Object f10134o;

        /* JADX INFO: renamed from: p */
        Object f10135p;

        /* JADX INFO: renamed from: q */
        /* synthetic */ Object f10136q;

        /* JADX INFO: renamed from: s */
        int f10138s;

        h(InterfaceC2717e interfaceC2717e) {
            super(interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            this.f10136q = obj;
            this.f10138s |= Integer.MIN_VALUE;
            return C2425p.this.mo10533b(null, null, this);
        }
    }

    public C2425p(C2411b c2411b, C2419j c2419j, boolean z8) {
        AbstractC6232n.m31003e(c2411b, "connectionElementKey");
        AbstractC6232n.m31003e(c2419j, "delegate");
        this.f10105a = c2411b;
        this.f10106b = c2419j;
        this.f10107c = z8;
        this.f10108d = new C2363i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: i */
    public final Object m11371i(InterfaceC2216O.a aVar, InterfaceC2717e interfaceC2717e) {
        e eVar;
        InterfaceC8012a interfaceC8012a;
        if (interfaceC2717e instanceof e) {
            eVar = (e) interfaceC2717e;
            int i8 = eVar.f10121r;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                eVar.f10121r = i8 - Integer.MIN_VALUE;
            } else {
                eVar = new e(interfaceC2717e);
            }
        } else {
            eVar = new e(interfaceC2717e);
        }
        Object obj = eVar.f10119p;
        Object objE = AbstractC2870b.m13422e();
        int i9 = eVar.f10121r;
        if (i9 == 0) {
            AbstractC2284p.m10703b(obj);
            interfaceC8012a = this.f10106b;
            eVar.f10117n = aVar;
            eVar.f10118o = interfaceC8012a;
            eVar.f10121r = 1;
            if (interfaceC8012a.mo11336n(null, eVar) == objE) {
                return objE;
            }
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            InterfaceC8012a interfaceC8012a2 = (InterfaceC8012a) eVar.f10118o;
            InterfaceC2216O.a aVar2 = (InterfaceC2216O.a) eVar.f10117n;
            AbstractC2284p.m10703b(obj);
            interfaceC8012a = interfaceC8012a2;
            aVar = aVar2;
        }
        try {
            int size = this.f10108d.size();
            if (this.f10108d.isEmpty()) {
                int i10 = d.f10116a[aVar.ordinal()];
                if (i10 == 1) {
                    AbstractC3040a.m14027a(this.f10106b, "BEGIN DEFERRED TRANSACTION");
                } else if (i10 == 2) {
                    AbstractC3040a.m14027a(this.f10106b, "BEGIN IMMEDIATE TRANSACTION");
                } else {
                    if (i10 != 3) {
                        throw new C2280l();
                    }
                    AbstractC3040a.m14027a(this.f10106b, "BEGIN EXCLUSIVE TRANSACTION");
                }
            } else {
                AbstractC3040a.m14027a(this.f10106b, "SAVEPOINT '" + size + '\'');
            }
            this.f10108d.addLast(new c(size, false));
            C2267A c2267a = C2267A.f9604a;
            interfaceC8012a.mo11335m(null);
            return c2267a;
        } catch (Throwable th) {
            interfaceC8012a.mo11335m(null);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: j */
    public final Object m11372j(boolean z8, InterfaceC2717e interfaceC2717e) {
        f fVar;
        InterfaceC8012a interfaceC8012a;
        if (interfaceC2717e instanceof f) {
            fVar = (f) interfaceC2717e;
            int i8 = fVar.f10126r;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                fVar.f10126r = i8 - Integer.MIN_VALUE;
            } else {
                fVar = new f(interfaceC2717e);
            }
        } else {
            fVar = new f(interfaceC2717e);
        }
        Object obj = fVar.f10124p;
        Object objE = AbstractC2870b.m13422e();
        int i9 = fVar.f10126r;
        if (i9 == 0) {
            AbstractC2284p.m10703b(obj);
            C2419j c2419j = this.f10106b;
            fVar.f10123o = c2419j;
            fVar.f10122n = z8;
            fVar.f10126r = 1;
            if (c2419j.mo11336n(null, fVar) == objE) {
                return objE;
            }
            interfaceC8012a = c2419j;
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z8 = fVar.f10122n;
            interfaceC8012a = (InterfaceC8012a) fVar.f10123o;
            AbstractC2284p.m10703b(obj);
        }
        try {
            if (this.f10108d.isEmpty()) {
                throw new IllegalStateException("Not in a transaction");
            }
            c cVar = (c) AbstractC2370p.m11053C(this.f10108d);
            if (!z8 || cVar.m11379b()) {
                if (this.f10108d.isEmpty()) {
                    AbstractC3040a.m14027a(this.f10106b, "ROLLBACK TRANSACTION");
                } else {
                    AbstractC3040a.m14027a(this.f10106b, "ROLLBACK TRANSACTION TO SAVEPOINT '" + cVar.m11378a() + '\'');
                }
            } else if (this.f10108d.isEmpty()) {
                AbstractC3040a.m14027a(this.f10106b, "END TRANSACTION");
            } else {
                AbstractC3040a.m14027a(this.f10106b, "RELEASE SAVEPOINT '" + cVar.m11378a() + '\'');
            }
            C2267A c2267a = C2267A.f9604a;
            interfaceC8012a.mo11335m(null);
            return c2267a;
        } catch (Throwable th) {
            interfaceC8012a.mo11335m(null);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:42:0x0089  */
    /* JADX WARN: Code duplicated, block: B:46:0x0095 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00a2, code lost:
    
        if (m11372j(false, r0) == r1) goto L51;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [f7.p, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.Object, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r10v4, types: [f7.p] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r8v0, types: [T1.p] */
    /* JADX WARN: Type inference failed for: r9v0, types: [R1.O$a] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r9v5, types: [R1.O$a] */
    /* JADX WARN: Type inference failed for: r9v9 */
    /* JADX INFO: renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m11373o(p155R1.InterfaceC2216O.a r9, p295f7.InterfaceC6127p r10, p205W6.InterfaceC2717e r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof p173T1.C2425p.g
            if (r0 == 0) goto L13
            r0 = r11
            T1.p$g r0 = (p173T1.C2425p.g) r0
            int r1 = r0.f10132s
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f10132s = r1
            goto L18
        L13:
            T1.p$g r0 = new T1.p$g
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.f10130q
            java.lang.Object r1 = p214X6.AbstractC2870b.m13422e()
            int r2 = r0.f10132s
            r3 = 0
            r4 = 5
            r5 = 3
            r6 = 2
            r7 = 1
            if (r2 == 0) goto L61
            if (r2 == r7) goto L58
            if (r2 == r6) goto L4f
            if (r2 == r5) goto L49
            r9 = 4
            if (r2 == r9) goto L49
            if (r2 == r4) goto L3a
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3a:
            java.lang.Object r9 = r0.f10128o
            java.lang.Throwable r9 = (java.lang.Throwable) r9
            java.lang.Object r10 = r0.f10127n
            java.lang.Throwable r10 = (java.lang.Throwable) r10
            p160R6.AbstractC2284p.m10703b(r11)     // Catch: android.database.SQLException -> L47
            goto Laa
        L47:
            r11 = move-exception
            goto La5
        L49:
            java.lang.Object r9 = r0.f10127n
            p160R6.AbstractC2284p.m10703b(r11)
            return r9
        L4f:
            int r9 = r0.f10129p
            p160R6.AbstractC2284p.m10703b(r11)     // Catch: java.lang.Throwable -> L55
            goto L87
        L55:
            r9 = move-exception
            r10 = r9
            goto L96
        L58:
            java.lang.Object r9 = r0.f10127n
            r10 = r9
            f7.p r10 = (p295f7.InterfaceC6127p) r10
            p160R6.AbstractC2284p.m10703b(r11)
            goto L73
        L61:
            p160R6.AbstractC2284p.m10703b(r11)
            if (r9 != 0) goto L68
            R1.O$a r9 = p155R1.InterfaceC2216O.a.DEFERRED
        L68:
            r0.f10127n = r10
            r0.f10132s = r7
            java.lang.Object r9 = r8.m11371i(r9, r0)
            if (r9 != r1) goto L73
            goto La4
        L73:
            T1.p$b r9 = new T1.p$b     // Catch: java.lang.Throwable -> L55
            r9.<init>()     // Catch: java.lang.Throwable -> L55
            r11 = 0
            r0.f10127n = r11     // Catch: java.lang.Throwable -> L55
            r0.f10129p = r7     // Catch: java.lang.Throwable -> L55
            r0.f10132s = r6     // Catch: java.lang.Throwable -> L55
            java.lang.Object r11 = r10.invoke(r9, r0)     // Catch: java.lang.Throwable -> L55
            if (r11 != r1) goto L86
            goto La4
        L86:
            r9 = r7
        L87:
            if (r9 == 0) goto L8a
            r3 = r7
        L8a:
            r0.f10127n = r11
            r0.f10132s = r5
            java.lang.Object r9 = r8.m11372j(r3, r0)
            if (r9 != r1) goto L95
            goto La4
        L95:
            return r11
        L96:
            throw r10     // Catch: java.lang.Throwable -> L97
        L97:
            r9 = move-exception
            r0.f10127n = r10     // Catch: android.database.SQLException -> L47
            r0.f10128o = r9     // Catch: android.database.SQLException -> L47
            r0.f10132s = r4     // Catch: android.database.SQLException -> L47
            java.lang.Object r10 = r8.m11372j(r3, r0)     // Catch: android.database.SQLException -> L47
            if (r10 != r1) goto Laa
        La4:
            return r1
        La5:
            if (r10 == 0) goto Lab
            p160R6.AbstractC2269a.m10681a(r10, r11)
        Laa:
            throw r9
        Lab:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: p173T1.C2425p.m11373o(R1.O$a, f7.p, W6.e):java.lang.Object");
    }

    @Override // p155R1.InterfaceC2216O
    /* JADX INFO: renamed from: a */
    public Object mo10423a(InterfaceC2216O.a aVar, InterfaceC6127p interfaceC6127p, InterfaceC2717e interfaceC2717e) {
        if (this.f10109e) {
            AbstractC3040a.m14028b(21, "Connection is recycled");
            throw new C2272d();
        }
        C2410a c2410a = (C2410a) interfaceC2717e.getContext().mo10367c(m11374k());
        if (c2410a != null && c2410a.m11315b() == this) {
            return m11373o(aVar, interfaceC6127p, interfaceC2717e);
        }
        AbstractC3040a.m14028b(21, "Attempted to use connection on a different coroutine");
        throw new C2272d();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p155R1.InterfaceC2238q
    /* JADX INFO: renamed from: b */
    public Object mo10533b(String str, InterfaceC6123l interfaceC6123l, InterfaceC2717e interfaceC2717e) {
        h hVar;
        InterfaceC8012a interfaceC8012a;
        if (interfaceC2717e instanceof h) {
            hVar = (h) interfaceC2717e;
            int i8 = hVar.f10138s;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                hVar.f10138s = i8 - Integer.MIN_VALUE;
            } else {
                hVar = new h(interfaceC2717e);
            }
        } else {
            hVar = new h(interfaceC2717e);
        }
        Object obj = hVar.f10136q;
        Object objE = AbstractC2870b.m13422e();
        int i9 = hVar.f10138s;
        if (i9 == 0) {
            AbstractC2284p.m10703b(obj);
            if (this.f10109e) {
                AbstractC3040a.m14028b(21, "Connection is recycled");
                throw new C2272d();
            }
            C2410a c2410a = (C2410a) hVar.getContext().mo10367c(m11374k());
            if (c2410a == null || c2410a.m11315b() != this) {
                AbstractC3040a.m14028b(21, "Attempted to use connection on a different coroutine");
                throw new C2272d();
            }
            interfaceC8012a = this.f10106b;
            hVar.f10133n = str;
            hVar.f10134o = interfaceC6123l;
            hVar.f10135p = interfaceC8012a;
            hVar.f10138s = 1;
            if (interfaceC8012a.mo11336n(null, hVar) == objE) {
                return objE;
            }
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            InterfaceC8012a interfaceC8012a2 = (InterfaceC8012a) hVar.f10135p;
            interfaceC6123l = (InterfaceC6123l) hVar.f10134o;
            String str2 = (String) hVar.f10133n;
            AbstractC2284p.m10703b(obj);
            interfaceC8012a = interfaceC8012a2;
            str = str2;
        }
        try {
            a aVar = new a(this, this.f10106b.mo11331b1(str));
            try {
                Object objMo103a = interfaceC6123l.mo103a(aVar);
                AbstractC5886a.m29544a(aVar, null);
                interfaceC8012a.mo11335m(null);
                return objMo103a;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC5886a.m29544a(aVar, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            interfaceC8012a.mo11335m(null);
            throw th3;
        }
    }

    @Override // p173T1.InterfaceC2426q
    /* JADX INFO: renamed from: c */
    public InterfaceC3041b mo11354c() {
        return this.f10106b;
    }

    @Override // p155R1.InterfaceC2216O
    /* JADX INFO: renamed from: d */
    public Object mo10424d(InterfaceC2717e interfaceC2717e) {
        if (this.f10109e) {
            AbstractC3040a.m14028b(21, "Connection is recycled");
            throw new C2272d();
        }
        C2410a c2410a = (C2410a) interfaceC2717e.getContext().mo10367c(m11374k());
        if (c2410a != null && c2410a.m11315b() == this) {
            return AbstractC6551b.m32017a(!this.f10108d.isEmpty() || this.f10106b.mo11333j());
        }
        AbstractC3040a.m14028b(21, "Attempted to use connection on a different coroutine");
        throw new C2272d();
    }

    /* JADX INFO: renamed from: k */
    public final C2411b m11374k() {
        return this.f10105a;
    }

    /* JADX INFO: renamed from: l */
    public final C2419j m11375l() {
        return this.f10106b;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m11376m() {
        return this.f10107c;
    }

    /* JADX INFO: renamed from: n */
    public final void m11377n() throws Exception {
        if (this.f10109e) {
            return;
        }
        this.f10109e = true;
        if (this.f10106b.mo11333j()) {
            AbstractC3040a.m14027a(this.f10106b, "ROLLBACK TRANSACTION");
        }
    }
}
