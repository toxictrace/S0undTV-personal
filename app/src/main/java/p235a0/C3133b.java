package p235a0;

import java.io.Closeable;
import java.io.FileNotFoundException;
import kotlin.coroutines.jvm.internal.AbstractC6553d;
import p160R6.AbstractC2269a;
import p160R6.AbstractC2284p;
import p205W6.InterfaceC2717e;
import p214X6.AbstractC2870b;
import p216Y.InterfaceC2891C;
import p276d8.AbstractC5900N;
import p276d8.AbstractC5932l;
import p276d8.C5906U;
import p276d8.InterfaceC5924g;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: a0.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3133b implements InterfaceC2891C {

    /* JADX INFO: renamed from: a */
    private final AbstractC5932l f12876a;

    /* JADX INFO: renamed from: b */
    private final C5906U f12877b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC3134c f12878c;

    /* JADX INFO: renamed from: d */
    private final C3132a f12879d;

    /* JADX INFO: renamed from: a0.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a extends AbstractC6553d {

        /* JADX INFO: renamed from: n */
        Object f12880n;

        /* JADX INFO: renamed from: o */
        Object f12881o;

        /* JADX INFO: renamed from: p */
        /* synthetic */ Object f12882p;

        /* JADX INFO: renamed from: r */
        int f12884r;

        a(InterfaceC2717e interfaceC2717e) {
            super(interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            this.f12882p = obj;
            this.f12884r |= Integer.MIN_VALUE;
            return C3133b.m14253j(C3133b.this, this);
        }
    }

    public C3133b(AbstractC5932l abstractC5932l, C5906U c5906u, InterfaceC3134c interfaceC3134c) {
        AbstractC6232n.m31003e(abstractC5932l, "fileSystem");
        AbstractC6232n.m31003e(c5906u, "path");
        AbstractC6232n.m31003e(interfaceC3134c, "serializer");
        this.f12876a = abstractC5932l;
        this.f12877b = c5906u;
        this.f12878c = interfaceC3134c;
        this.f12879d = new C3132a(false);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0090 A[Catch: FileNotFoundException -> 0x008a, TryCatch #8 {FileNotFoundException -> 0x008a, blocks: (B:46:0x0090, B:47:0x0094, B:42:0x0086, B:39:0x0081), top: B:82:0x0081, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0094 A[Catch: FileNotFoundException -> 0x008a, TRY_LEAVE, TryCatch #8 {FileNotFoundException -> 0x008a, blocks: (B:46:0x0090, B:47:0x0094, B:42:0x0086, B:39:0x0081), top: B:82:0x0081, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x009f  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:70:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:71:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:76:0x00bf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:82:0x0081 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x0072 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x00cb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: j */
    static /* synthetic */ Object m14253j(C3133b c3133b, InterfaceC2717e interfaceC2717e) throws Throwable {
        a aVar;
        C3133b c3133b2;
        Closeable closeable;
        Throwable th;
        InterfaceC5924g interfaceC5924gM29563c;
        Throwable th2;
        Closeable closeable2;
        Object objMo14259b;
        Throwable th3;
        if (interfaceC2717e instanceof a) {
            aVar = (a) interfaceC2717e;
            int i8 = aVar.f12884r;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                aVar.f12884r = i8 - Integer.MIN_VALUE;
            } else {
                aVar = c3133b.new a(interfaceC2717e);
            }
        } else {
            aVar = c3133b.new a(interfaceC2717e);
        }
        Object obj = aVar.f12882p;
        Object objE = AbstractC2870b.m13422e();
        int i9 = aVar.f12884r;
        Throwable th4 = null;
        if (i9 == 0) {
            AbstractC2284p.m10703b(obj);
            c3133b.m14254f();
            try {
                InterfaceC5924g interfaceC5924gM29563c2 = AbstractC5900N.m29563c(c3133b.f12876a.mo29809y0(c3133b.f12877b));
                try {
                    InterfaceC3134c interfaceC3134c = c3133b.f12878c;
                    aVar.f12880n = c3133b;
                    aVar.f12881o = interfaceC5924gM29563c2;
                    aVar.f12884r = 1;
                    Object objMo14259b2 = interfaceC3134c.mo14259b(interfaceC5924gM29563c2, aVar);
                    if (objMo14259b2 != objE) {
                        closeable = interfaceC5924gM29563c2;
                        obj = objMo14259b2;
                        if (closeable != null) {
                            closeable.close();
                        }
                        th3 = null;
                        if (th3 == null) {
                            throw th3;
                        }
                        AbstractC6232n.m31000b(obj);
                        return obj;
                    }
                    return objE;
                } catch (Throwable th5) {
                    c3133b2 = c3133b;
                    closeable = interfaceC5924gM29563c2;
                    th = th5;
                    if (closeable != null) {
                        closeable.close();
                    }
                    th3 = th;
                    obj = null;
                }
            } catch (FileNotFoundException unused) {
                if (c3133b.f12876a.m29837O(c3133b.f12877b)) {
                    return c3133b.f12878c.mo14258a();
                }
                interfaceC5924gM29563c = AbstractC5900N.m29563c(c3133b.f12876a.mo29809y0(c3133b.f12877b));
                InterfaceC3134c interfaceC3134c2 = c3133b.f12878c;
                aVar.f12880n = interfaceC5924gM29563c;
                aVar.f12881o = null;
                aVar.f12884r = 2;
                objMo14259b = interfaceC3134c2.mo14259b(interfaceC5924gM29563c, aVar);
                if (objMo14259b != objE) {
                    obj = objMo14259b;
                    closeable2 = interfaceC5924gM29563c;
                    if (closeable2 != null) {
                        closeable2.close();
                    }
                    if (th4 != null) {
                        throw th4;
                    }
                    AbstractC6232n.m31000b(obj);
                    return obj;
                }
            }
        } else {
            if (i9 == 1) {
                closeable = (Closeable) aVar.f12881o;
                c3133b2 = (C3133b) aVar.f12880n;
                try {
                    AbstractC2284p.m10703b(obj);
                    if (closeable != null) {
                        try {
                            closeable.close();
                        } catch (Throwable th6) {
                            th3 = th6;
                        }
                    }
                    th3 = null;
                } catch (Throwable th7) {
                    th = th7;
                    if (closeable != null) {
                        try {
                            try {
                                closeable.close();
                            } catch (Throwable th8) {
                                AbstractC2269a.m10681a(th, th8);
                            }
                        } catch (FileNotFoundException unused2) {
                            c3133b = c3133b2;
                            if (c3133b.f12876a.m29837O(c3133b.f12877b)) {
                                return c3133b.f12878c.mo14258a();
                            }
                            interfaceC5924gM29563c = AbstractC5900N.m29563c(c3133b.f12876a.mo29809y0(c3133b.f12877b));
                            try {
                                InterfaceC3134c interfaceC3134c3 = c3133b.f12878c;
                                aVar.f12880n = interfaceC5924gM29563c;
                                aVar.f12881o = null;
                                aVar.f12884r = 2;
                                objMo14259b = interfaceC3134c3.mo14259b(interfaceC5924gM29563c, aVar);
                                if (objMo14259b != objE) {
                                    obj = objMo14259b;
                                    closeable2 = interfaceC5924gM29563c;
                                    if (closeable2 != null) {
                                        closeable2.close();
                                    }
                                    if (th4 != null) {
                                        throw th4;
                                    }
                                    AbstractC6232n.m31000b(obj);
                                    return obj;
                                }
                                return objE;
                            } catch (Throwable th9) {
                                th2 = th9;
                                closeable2 = interfaceC5924gM29563c;
                                if (closeable2 != null) {
                                    closeable2.close();
                                }
                                th4 = th2;
                                obj = null;
                            }
                        }
                    }
                    th3 = th;
                    obj = null;
                }
                if (th3 == null) {
                    throw th3;
                }
                AbstractC6232n.m31000b(obj);
                return obj;
            }
            if (i9 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            closeable2 = (Closeable) aVar.f12880n;
            try {
                AbstractC2284p.m10703b(obj);
                if (closeable2 != null) {
                    try {
                        closeable2.close();
                    } catch (Throwable th10) {
                        th4 = th10;
                    }
                }
            } catch (Throwable th11) {
                th2 = th11;
                if (closeable2 != null) {
                    try {
                        closeable2.close();
                    } catch (Throwable th12) {
                        AbstractC2269a.m10681a(th2, th12);
                    }
                }
                th4 = th2;
                obj = null;
            }
        }
        if (th4 != null) {
            throw th4;
        }
        AbstractC6232n.m31000b(obj);
        return obj;
    }

    @Override // p216Y.InterfaceC2891C
    /* JADX INFO: renamed from: c */
    public Object mo13475c(InterfaceC2717e interfaceC2717e) {
        return m14253j(this, interfaceC2717e);
    }

    @Override // p216Y.InterfaceC2907c
    public void close() {
        this.f12879d.m14252b(true);
    }

    /* JADX INFO: renamed from: f */
    protected final void m14254f() {
        if (this.f12879d.m14251a()) {
            throw new IllegalStateException("This scope has already been closed.");
        }
    }

    /* JADX INFO: renamed from: g */
    protected final AbstractC5932l m14255g() {
        return this.f12876a;
    }

    /* JADX INFO: renamed from: h */
    protected final C5906U m14256h() {
        return this.f12877b;
    }

    /* JADX INFO: renamed from: i */
    protected final InterfaceC3134c m14257i() {
        return this.f12878c;
    }
}
