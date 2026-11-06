package p235a0;

import java.io.IOException;
import kotlin.coroutines.jvm.internal.AbstractC6551b;
import kotlin.coroutines.jvm.internal.AbstractC6553d;
import p160R6.AbstractC2269a;
import p160R6.AbstractC2284p;
import p160R6.C2267A;
import p205W6.InterfaceC2717e;
import p214X6.AbstractC2870b;
import p216Y.InterfaceC2899K;
import p216Y.InterfaceC2907c;
import p216Y.InterfaceC2924t;
import p276d8.AbstractC5932l;
import p276d8.C5906U;
import p295f7.InterfaceC6112a;
import p295f7.InterfaceC6127p;
import p295f7.InterfaceC6128q;
import p305g7.AbstractC6232n;
import p479z7.AbstractC8018g;
import p479z7.InterfaceC8012a;

/* JADX INFO: renamed from: a0.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3136e implements InterfaceC2899K {

    /* JADX INFO: renamed from: a */
    private final AbstractC5932l f12896a;

    /* JADX INFO: renamed from: b */
    private final C5906U f12897b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC3134c f12898c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC2924t f12899d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC6112a f12900e;

    /* JADX INFO: renamed from: f */
    private final C3132a f12901f;

    /* JADX INFO: renamed from: g */
    private final InterfaceC8012a f12902g;

    /* JADX INFO: renamed from: a0.e$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a extends AbstractC6553d {

        /* JADX INFO: renamed from: n */
        Object f12903n;

        /* JADX INFO: renamed from: o */
        Object f12904o;

        /* JADX INFO: renamed from: p */
        boolean f12905p;

        /* JADX INFO: renamed from: q */
        /* synthetic */ Object f12906q;

        /* JADX INFO: renamed from: s */
        int f12908s;

        a(InterfaceC2717e interfaceC2717e) {
            super(interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            this.f12906q = obj;
            this.f12908s |= Integer.MIN_VALUE;
            return C3136e.this.mo13501b(null, this);
        }
    }

    /* JADX INFO: renamed from: a0.e$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC6553d {

        /* JADX INFO: renamed from: n */
        Object f12909n;

        /* JADX INFO: renamed from: o */
        Object f12910o;

        /* JADX INFO: renamed from: p */
        Object f12911p;

        /* JADX INFO: renamed from: q */
        Object f12912q;

        /* JADX INFO: renamed from: r */
        /* synthetic */ Object f12913r;

        /* JADX INFO: renamed from: t */
        int f12915t;

        b(InterfaceC2717e interfaceC2717e) {
            super(interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            this.f12913r = obj;
            this.f12915t |= Integer.MIN_VALUE;
            return C3136e.this.mo13500a(null, this);
        }
    }

    public C3136e(AbstractC5932l abstractC5932l, C5906U c5906u, InterfaceC3134c interfaceC3134c, InterfaceC2924t interfaceC2924t, InterfaceC6112a interfaceC6112a) {
        AbstractC6232n.m31003e(abstractC5932l, "fileSystem");
        AbstractC6232n.m31003e(c5906u, "path");
        AbstractC6232n.m31003e(interfaceC3134c, "serializer");
        AbstractC6232n.m31003e(interfaceC2924t, "coordinator");
        AbstractC6232n.m31003e(interfaceC6112a, "onClose");
        this.f12896a = abstractC5932l;
        this.f12897b = c5906u;
        this.f12898c = interfaceC3134c;
        this.f12899d = interfaceC2924t;
        this.f12900e = interfaceC6112a;
        this.f12901f = new C3132a(false);
        this.f12902g = AbstractC8018g.m37586b(false, 1, null);
    }

    /* JADX INFO: renamed from: f */
    private final void m14271f() {
        if (this.f12901f.m14251a()) {
            throw new IllegalStateException("StorageConnection has already been disposed.");
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00cf A[Catch: all -> 0x00df, IOException -> 0x00e2, TRY_ENTER, TryCatch #2 {IOException -> 0x00e2, blocks: (B:37:0x00cf, B:39:0x00d7, B:48:0x00ef, B:55:0x00fe, B:54:0x00fb), top: B:72:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00d7 A[Catch: all -> 0x00df, IOException -> 0x00e2, TRY_LEAVE, TryCatch #2 {IOException -> 0x00e2, blocks: (B:37:0x00cf, B:39:0x00d7, B:48:0x00ef, B:55:0x00fe, B:54:0x00fb), top: B:72:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00ef A[Catch: all -> 0x00df, IOException -> 0x00e2, TRY_ENTER, TRY_LEAVE, TryCatch #2 {IOException -> 0x00e2, blocks: (B:37:0x00cf, B:39:0x00d7, B:48:0x00ef, B:55:0x00fe, B:54:0x00fb), top: B:72:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v3, types: [d8.l] */
    /* JADX WARN: Type inference failed for: r0v5, types: [d8.l] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [a0.e] */
    /* JADX WARN: Type inference failed for: r10v19, types: [d8.l] */
    /* JADX WARN: Type inference failed for: r10v23, types: [d8.l] */
    /* JADX WARN: Type inference failed for: r11v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4, types: [z7.a] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [d8.U] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v2, types: [d8.U] */
    /* JADX WARN: Type inference failed for: r2v5, types: [d8.U, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [z7.a] */
    /* JADX WARN: Type inference failed for: r5v4, types: [d8.l] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [a0.e] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [a0.e, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p216Y.InterfaceC2899K
    /* JADX INFO: renamed from: a */
    public Object mo13500a(InterfaceC6127p interfaceC6127p, InterfaceC2717e interfaceC2717e) throws Throwable {
        b bVar;
        ?? r11;
        ?? r8;
        ?? M29608r;
        C5906U c5906uM29605o;
        C3138g c3138g;
        Throwable th;
        InterfaceC2907c interfaceC2907c;
        ?? r9;
        ?? r10;
        ?? r12;
        if (interfaceC2717e instanceof b) {
            bVar = (b) interfaceC2717e;
            int i8 = bVar.f12915t;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                bVar.f12915t = i8 - Integer.MIN_VALUE;
            } else {
                bVar = new b(interfaceC2717e);
            }
        } else {
            bVar = new b(interfaceC2717e);
        }
        Object obj = bVar.f12913r;
        Object objE = AbstractC2870b.m13422e();
        ?? r13 = bVar.f12915t;
        try {
            try {
                try {
                    try {
                        try {
                            if (r13 == 0) {
                                AbstractC2284p.m10703b(obj);
                                m14271f();
                                c5906uM29605o = this.f12897b.m29605o();
                                if (c5906uM29605o == null) {
                                    throw new IllegalStateException("must have a parent path");
                                }
                                this.f12896a.m29843m(c5906uM29605o, false);
                                InterfaceC8012a interfaceC8012a = this.f12902g;
                                bVar.f12909n = this;
                                bVar.f12910o = interfaceC6127p;
                                bVar.f12911p = c5906uM29605o;
                                bVar.f12912q = interfaceC8012a;
                                bVar.f12915t = 1;
                                if (interfaceC8012a.mo11336n(null, bVar) != objE) {
                                    r8 = this;
                                    r11 = interfaceC8012a;
                                }
                                return objE;
                            }
                            if (r13 != 1) {
                                if (r13 != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                interfaceC2907c = (InterfaceC2907c) bVar.f12912q;
                                C5906U c5906u = (C5906U) bVar.f12911p;
                                InterfaceC8012a interfaceC8012a2 = (InterfaceC8012a) bVar.f12910o;
                                C3136e c3136e = (C3136e) bVar.f12909n;
                                try {
                                    AbstractC2284p.m10703b(obj);
                                    r10 = c3136e;
                                    r9 = c5906u;
                                    r12 = interfaceC8012a2;
                                    C2267A c2267a = C2267A.f9604a;
                                    try {
                                        interfaceC2907c.close();
                                        th = null;
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                    if (th == null) {
                                        throw th;
                                    }
                                    if (r10.f12896a.m29837O(r9)) {
                                        r10.f12896a.mo29560c(r9, r10.f12897b);
                                    }
                                    C2267A c2267a2 = C2267A.f9604a;
                                    r12.mo11335m(null);
                                    return C2267A.f9604a;
                                } catch (Throwable th3) {
                                    th = th3;
                                    try {
                                        interfaceC2907c.close();
                                    } catch (Throwable th4) {
                                        AbstractC2269a.m10681a(th, th4);
                                    }
                                    throw th;
                                }
                            }
                            InterfaceC8012a interfaceC8012a3 = (InterfaceC8012a) bVar.f12912q;
                            c5906uM29605o = (C5906U) bVar.f12911p;
                            InterfaceC6127p interfaceC6127p2 = (InterfaceC6127p) bVar.f12910o;
                            C3136e c3136e2 = (C3136e) bVar.f12909n;
                            AbstractC2284p.m10703b(obj);
                            r11 = interfaceC8012a3;
                            interfaceC6127p = interfaceC6127p2;
                            r8 = c3136e2;
                            bVar.f12909n = r8;
                            bVar.f12910o = r11;
                            bVar.f12911p = M29608r;
                            bVar.f12912q = c3138g;
                            bVar.f12915t = 2;
                            if (interfaceC6127p.invoke(c3138g, bVar) != objE) {
                                r9 = M29608r;
                                interfaceC2907c = c3138g;
                                r10 = r8;
                                r12 = r11;
                                C2267A c2267a3 = C2267A.f9604a;
                                interfaceC2907c.close();
                                th = null;
                                if (th == null) {
                                    throw th;
                                }
                                if (r10.f12896a.m29837O(r9)) {
                                    r10.f12896a.mo29560c(r9, r10.f12897b);
                                }
                                C2267A c2267a4 = C2267A.f9604a;
                                r12.mo11335m(null);
                                return C2267A.f9604a;
                            }
                            return objE;
                        } catch (Throwable th5) {
                            th = th5;
                            interfaceC2907c = c3138g;
                            interfaceC2907c.close();
                            throw th;
                        }
                        r8.f12896a.mo29803J(M29608r, false);
                        c3138g = new C3138g(r8.f12896a, M29608r, r8.f12898c);
                    } catch (IOException e9) {
                        e = e9;
                        if (r8.f12896a.m29837O(M29608r)) {
                            try {
                                r8.f12896a.m29844v(M29608r);
                            } catch (IOException unused) {
                            }
                        }
                        throw e;
                    }
                    M29608r = c5906uM29605o.m29608r(r8.f12897b.m29602k() + ".tmp");
                } catch (Throwable th6) {
                    th = th6;
                    r11.mo11335m(null);
                    throw th;
                }
            } catch (IOException e10) {
                e = e10;
                r8 = bVar;
                r11 = r13;
                M29608r = objE;
            }
        } catch (Throwable th7) {
            th = th7;
            r11 = r13;
            r11.mo11335m(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0075 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0077  */
    /* JADX WARN: Code duplicated, block: B:31:0x007d A[Catch: all -> 0x007e, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x007e, blocks: (B:31:0x007d, B:40:0x008e, B:39:0x008b, B:36:0x0086), top: B:54:0x0022, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0096  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12, types: [a0.e] */
    /* JADX WARN: Type inference failed for: r0v14, types: [a0.e] */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v2, types: [a0.e$a, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [a0.e] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r9v0, types: [f7.q] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v14, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v9 */
    @Override // p216Y.InterfaceC2899K
    /* JADX INFO: renamed from: b */
    public Object mo13501b(InterfaceC6128q interfaceC6128q, InterfaceC2717e interfaceC2717e) throws Throwable {
        ?? aVar;
        Throwable th;
        InterfaceC2907c interfaceC2907c;
        ?? r9;
        ?? r8;
        if (interfaceC2717e instanceof a) {
            a aVar2 = (a) interfaceC2717e;
            int i8 = aVar2.f12908s;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                aVar2.f12908s = i8 - Integer.MIN_VALUE;
                aVar = aVar2;
            } else {
                aVar = new a(interfaceC2717e);
            }
        } else {
            aVar = new a(interfaceC2717e);
        }
        Object obj = aVar.f12906q;
        Object objE = AbstractC2870b.m13422e();
        int i9 = aVar.f12908s;
        try {
            if (i9 != 0) {
                if (i9 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC6128q = aVar.f12905p;
                interfaceC2907c = (InterfaceC2907c) aVar.f12904o;
                aVar = (C3136e) aVar.f12903n;
                try {
                    AbstractC2284p.m10703b(obj);
                    r8 = aVar;
                    r9 = interfaceC6128q;
                    try {
                        interfaceC2907c.close();
                        th = null;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    if (th == null) {
                        throw th;
                    }
                    if (r9 != 0) {
                        InterfaceC8012a.a.m37567b(r8.f12902g, null, 1, null);
                    }
                    return obj;
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        interfaceC2907c.close();
                    } catch (Throwable th4) {
                        AbstractC2269a.m10681a(th, th4);
                    }
                    throw th;
                }
            }
            AbstractC2284p.m10703b(obj);
            m14271f();
            boolean zM37566a = InterfaceC8012a.a.m37566a(this.f12902g, null, 1, null);
            try {
                C3133b c3133b = new C3133b(this.f12896a, this.f12897b, this.f12898c);
                try {
                    Boolean boolM32017a = AbstractC6551b.m32017a(zM37566a);
                    aVar.f12903n = this;
                    aVar.f12904o = c3133b;
                    aVar.f12905p = zM37566a;
                    aVar.f12908s = 1;
                    Object objMo2553e = interfaceC6128q.mo2553e(c3133b, boolM32017a, aVar);
                    if (objMo2553e == objE) {
                        return objE;
                    }
                    obj = objMo2553e;
                    r9 = zM37566a;
                    r8 = this;
                    interfaceC2907c = c3133b;
                    interfaceC2907c.close();
                    th = null;
                    if (th == null) {
                        throw th;
                    }
                    if (r9 != 0) {
                        InterfaceC8012a.a.m37567b(r8.f12902g, null, 1, null);
                    }
                    return obj;
                } catch (Throwable th5) {
                    th = th5;
                    interfaceC6128q = zM37566a;
                    aVar = this;
                    interfaceC2907c = c3133b;
                    interfaceC2907c.close();
                    throw th;
                }
            } catch (Throwable th6) {
                th = th6;
                interfaceC6128q = zM37566a;
                aVar = this;
                if (interfaceC6128q != 0) {
                    InterfaceC8012a.a.m37567b(aVar.f12902g, null, 1, null);
                }
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
            if (interfaceC6128q != 0) {
                InterfaceC8012a.a.m37567b(aVar.f12902g, null, 1, null);
            }
            throw th;
        }
    }

    @Override // p216Y.InterfaceC2907c
    public void close() {
        this.f12901f.m14252b(true);
        this.f12900e.mo1354c();
    }

    @Override // p216Y.InterfaceC2899K
    /* JADX INFO: renamed from: d */
    public InterfaceC2924t mo13502d() {
        return this.f12899d;
    }
}
