package p216Y;

import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.coroutines.jvm.internal.AbstractC6551b;
import kotlin.coroutines.jvm.internal.AbstractC6553d;
import p160R6.AbstractC2269a;
import p160R6.AbstractC2284p;
import p160R6.C2267A;
import p205W6.InterfaceC2717e;
import p214X6.AbstractC2870b;
import p295f7.InterfaceC6112a;
import p295f7.InterfaceC6127p;
import p295f7.InterfaceC6128q;
import p305g7.AbstractC6232n;
import p479z7.AbstractC8018g;
import p479z7.InterfaceC8012a;

/* JADX INFO: renamed from: Y.p */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2920p implements InterfaceC2899K {

    /* JADX INFO: renamed from: a */
    private final File f12211a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC2893E f12212b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC2924t f12213c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC6112a f12214d;

    /* JADX INFO: renamed from: e */
    private final AtomicBoolean f12215e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC8012a f12216f;

    /* JADX INFO: renamed from: Y.p$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a extends AbstractC6553d {

        /* JADX INFO: renamed from: n */
        Object f12217n;

        /* JADX INFO: renamed from: o */
        Object f12218o;

        /* JADX INFO: renamed from: p */
        boolean f12219p;

        /* JADX INFO: renamed from: q */
        /* synthetic */ Object f12220q;

        /* JADX INFO: renamed from: s */
        int f12222s;

        a(InterfaceC2717e interfaceC2717e) {
            super(interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            this.f12220q = obj;
            this.f12222s |= Integer.MIN_VALUE;
            return C2920p.this.mo13501b(null, this);
        }
    }

    /* JADX INFO: renamed from: Y.p$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC6553d {

        /* JADX INFO: renamed from: n */
        Object f12223n;

        /* JADX INFO: renamed from: o */
        Object f12224o;

        /* JADX INFO: renamed from: p */
        Object f12225p;

        /* JADX INFO: renamed from: q */
        Object f12226q;

        /* JADX INFO: renamed from: r */
        /* synthetic */ Object f12227r;

        /* JADX INFO: renamed from: t */
        int f12229t;

        b(InterfaceC2717e interfaceC2717e) {
            super(interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            this.f12227r = obj;
            this.f12229t |= Integer.MIN_VALUE;
            return C2920p.this.mo13500a(null, this);
        }
    }

    public C2920p(File file, InterfaceC2893E interfaceC2893E, InterfaceC2924t interfaceC2924t, InterfaceC6112a interfaceC6112a) {
        AbstractC6232n.m31003e(file, "file");
        AbstractC6232n.m31003e(interfaceC2893E, "serializer");
        AbstractC6232n.m31003e(interfaceC2924t, "coordinator");
        AbstractC6232n.m31003e(interfaceC6112a, "onClose");
        this.f12211a = file;
        this.f12212b = interfaceC2893E;
        this.f12213c = interfaceC2924t;
        this.f12214d = interfaceC6112a;
        this.f12215e = new AtomicBoolean(false);
        this.f12216f = AbstractC8018g.m37586b(false, 1, null);
    }

    /* JADX INFO: renamed from: f */
    private final void m13590f() {
        if (this.f12215e.get()) {
            throw new IllegalStateException("StorageConnection has already been disposed.");
        }
    }

    /* JADX INFO: renamed from: g */
    private final void m13591g(File file) throws IOException {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
            if (parentFile.isDirectory()) {
                return;
            }
            throw new IOException("Unable to create parent directories of " + file);
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00bb A[Catch: all -> 0x00f0, IOException -> 0x00f2, TRY_ENTER, TryCatch #0 {all -> 0x00f0, blocks: (B:35:0x00bb, B:37:0x00c1, B:40:0x00ca, B:41:0x00ef, B:46:0x00f5, B:49:0x00fd, B:58:0x010c, B:60:0x0112, B:61:0x0115, B:56:0x010a, B:55:0x0107, B:24:0x007a, B:25:0x0096), top: B:64:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00fd A[Catch: all -> 0x00f0, IOException -> 0x00f2, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00f0, blocks: (B:35:0x00bb, B:37:0x00c1, B:40:0x00ca, B:41:0x00ef, B:46:0x00f5, B:49:0x00fd, B:58:0x010c, B:60:0x0112, B:61:0x0115, B:56:0x010a, B:55:0x0107, B:24:0x007a, B:25:0x0096), top: B:64:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int, z7.a] */
    @Override // p216Y.InterfaceC2899K
    /* JADX INFO: renamed from: a */
    public Object mo13500a(InterfaceC6127p interfaceC6127p, InterfaceC2717e interfaceC2717e) throws IOException {
        b bVar;
        File file;
        C2920p c2920p;
        InterfaceC8012a interfaceC8012a;
        C2921q c2921q;
        Throwable th;
        InterfaceC2907c interfaceC2907c;
        File file2;
        C2920p c2920p2;
        if (interfaceC2717e instanceof b) {
            bVar = (b) interfaceC2717e;
            int i8 = bVar.f12229t;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                bVar.f12229t = i8 - Integer.MIN_VALUE;
            } else {
                bVar = new b(interfaceC2717e);
            }
        } else {
            bVar = new b(interfaceC2717e);
        }
        Object obj = bVar.f12227r;
        Object objE = AbstractC2870b.m13422e();
        ?? r8 = bVar.f12229t;
        try {
            try {
                try {
                    try {
                        if (r8 == 0) {
                            AbstractC2284p.m10703b(obj);
                            m13590f();
                            m13591g(this.f12211a);
                            InterfaceC8012a interfaceC8012a2 = this.f12216f;
                            bVar.f12223n = this;
                            bVar.f12224o = interfaceC6127p;
                            bVar.f12225p = interfaceC8012a2;
                            bVar.f12229t = 1;
                            if (interfaceC8012a2.mo11336n(null, bVar) != objE) {
                                c2920p = this;
                                interfaceC8012a = interfaceC8012a2;
                            }
                            return objE;
                        }
                        if (r8 != 1) {
                            if (r8 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            interfaceC2907c = (InterfaceC2907c) bVar.f12226q;
                            File file3 = (File) bVar.f12225p;
                            interfaceC8012a = (InterfaceC8012a) bVar.f12224o;
                            c2920p2 = (C2920p) bVar.f12223n;
                            try {
                                AbstractC2284p.m10703b(obj);
                                file2 = file3;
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
                                if (file2.exists() && !AbstractC2917m.m13579a(file2, c2920p2.f12211a)) {
                                    throw new IOException("Unable to rename " + file2 + " to " + c2920p2.f12211a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                }
                                C2267A c2267a2 = C2267A.f9604a;
                                interfaceC8012a.mo11335m(null);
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
                        InterfaceC8012a interfaceC8012a3 = (InterfaceC8012a) bVar.f12225p;
                        InterfaceC6127p interfaceC6127p2 = (InterfaceC6127p) bVar.f12224o;
                        c2920p = (C2920p) bVar.f12223n;
                        AbstractC2284p.m10703b(obj);
                        interfaceC8012a = interfaceC8012a3;
                        interfaceC6127p = interfaceC6127p2;
                        bVar.f12223n = c2920p;
                        bVar.f12224o = interfaceC8012a;
                        bVar.f12225p = file;
                        bVar.f12226q = c2921q;
                        bVar.f12229t = 2;
                        if (interfaceC6127p.invoke(c2921q, bVar) != objE) {
                            file2 = file;
                            c2920p2 = c2920p;
                            interfaceC2907c = c2921q;
                            C2267A c2267a3 = C2267A.f9604a;
                            interfaceC2907c.close();
                            th = null;
                            if (th == null) {
                                throw th;
                            }
                            if (file2.exists()) {
                                throw new IOException("Unable to rename " + file2 + " to " + c2920p2.f12211a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                            }
                            C2267A c2267a4 = C2267A.f9604a;
                            interfaceC8012a.mo11335m(null);
                            return C2267A.f9604a;
                        }
                        return objE;
                    } catch (Throwable th5) {
                        th = th5;
                        interfaceC2907c = c2921q;
                        interfaceC2907c.close();
                        throw th;
                    }
                    c2921q = new C2921q(file, c2920p.f12212b);
                } catch (IOException e9) {
                    e = e9;
                    if (file.exists()) {
                        file.delete();
                    }
                    throw e;
                }
                file = new File(c2920p.f12211a.getAbsolutePath() + ".tmp");
            } catch (Throwable th6) {
                r8.mo11335m(null);
                throw th6;
            }
        } catch (IOException e10) {
            e = e10;
            file = objE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0073 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0075  */
    /* JADX WARN: Code duplicated, block: B:31:0x007b A[Catch: all -> 0x007c, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x007c, blocks: (B:31:0x007b, B:40:0x008c, B:39:0x0089, B:36:0x0084), top: B:52:0x0022, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0094  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12, types: [Y.p] */
    /* JADX WARN: Type inference failed for: r0v14, types: [Y.p] */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v2, types: [Y.p$a, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [Y.p] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r8v0, types: [f7.q] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v14, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v9 */
    @Override // p216Y.InterfaceC2899K
    /* JADX INFO: renamed from: b */
    public Object mo13501b(InterfaceC6128q interfaceC6128q, InterfaceC2717e interfaceC2717e) throws Throwable {
        ?? aVar;
        Throwable th;
        InterfaceC2907c interfaceC2907c;
        ?? r8;
        ?? r9;
        if (interfaceC2717e instanceof a) {
            a aVar2 = (a) interfaceC2717e;
            int i8 = aVar2.f12222s;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                aVar2.f12222s = i8 - Integer.MIN_VALUE;
                aVar = aVar2;
            } else {
                aVar = new a(interfaceC2717e);
            }
        } else {
            aVar = new a(interfaceC2717e);
        }
        Object obj = aVar.f12220q;
        Object objE = AbstractC2870b.m13422e();
        int i9 = aVar.f12222s;
        try {
            if (i9 != 0) {
                if (i9 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC6128q = aVar.f12219p;
                interfaceC2907c = (InterfaceC2907c) aVar.f12218o;
                aVar = (C2920p) aVar.f12217n;
                try {
                    AbstractC2284p.m10703b(obj);
                    r9 = aVar;
                    r8 = interfaceC6128q;
                    try {
                        interfaceC2907c.close();
                        th = null;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    if (th == null) {
                        throw th;
                    }
                    if (r8 != 0) {
                        InterfaceC8012a.a.m37567b(r9.f12216f, null, 1, null);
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
            m13590f();
            boolean zM37566a = InterfaceC8012a.a.m37566a(this.f12216f, null, 1, null);
            try {
                C2918n c2918n = new C2918n(this.f12211a, this.f12212b);
                try {
                    Boolean boolM32017a = AbstractC6551b.m32017a(zM37566a);
                    aVar.f12217n = this;
                    aVar.f12218o = c2918n;
                    aVar.f12219p = zM37566a;
                    aVar.f12222s = 1;
                    Object objMo2553e = interfaceC6128q.mo2553e(c2918n, boolM32017a, aVar);
                    if (objMo2553e == objE) {
                        return objE;
                    }
                    obj = objMo2553e;
                    r8 = zM37566a;
                    r9 = this;
                    interfaceC2907c = c2918n;
                    interfaceC2907c.close();
                    th = null;
                    if (th == null) {
                        throw th;
                    }
                    if (r8 != 0) {
                        InterfaceC8012a.a.m37567b(r9.f12216f, null, 1, null);
                    }
                    return obj;
                } catch (Throwable th5) {
                    th = th5;
                    interfaceC6128q = zM37566a;
                    aVar = this;
                    interfaceC2907c = c2918n;
                    interfaceC2907c.close();
                    throw th;
                }
            } catch (Throwable th6) {
                th = th6;
                interfaceC6128q = zM37566a;
                aVar = this;
                if (interfaceC6128q != 0) {
                    InterfaceC8012a.a.m37567b(aVar.f12216f, null, 1, null);
                }
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
            if (interfaceC6128q != 0) {
                InterfaceC8012a.a.m37567b(aVar.f12216f, null, 1, null);
            }
            throw th;
        }
    }

    @Override // p216Y.InterfaceC2907c
    public void close() {
        this.f12215e.set(true);
        this.f12214d.mo1354c();
    }

    @Override // p216Y.InterfaceC2899K
    /* JADX INFO: renamed from: d */
    public InterfaceC2924t mo13502d() {
        return this.f12213c;
    }
}
