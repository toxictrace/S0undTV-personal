package p235a0;

import java.io.Closeable;
import kotlin.coroutines.jvm.internal.AbstractC6553d;
import p160R6.AbstractC2269a;
import p160R6.AbstractC2284p;
import p160R6.C2267A;
import p205W6.InterfaceC2717e;
import p214X6.AbstractC2870b;
import p216Y.InterfaceC2904P;
import p276d8.AbstractC5900N;
import p276d8.AbstractC5930j;
import p276d8.AbstractC5932l;
import p276d8.C5906U;
import p276d8.InterfaceC5922f;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: a0.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3138g extends C3133b implements InterfaceC2904P {

    /* JADX INFO: renamed from: a0.g$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a extends AbstractC6553d {

        /* JADX INFO: renamed from: n */
        Object f12916n;

        /* JADX INFO: renamed from: o */
        Object f12917o;

        /* JADX INFO: renamed from: p */
        Object f12918p;

        /* JADX INFO: renamed from: q */
        /* synthetic */ Object f12919q;

        /* JADX INFO: renamed from: s */
        int f12921s;

        a(InterfaceC2717e interfaceC2717e) {
            super(interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            this.f12919q = obj;
            this.f12921s |= Integer.MIN_VALUE;
            return C3138g.this.mo13506e(null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3138g(AbstractC5932l abstractC5932l, C5906U c5906u, InterfaceC3134c interfaceC3134c) {
        super(abstractC5932l, c5906u, interfaceC3134c);
        AbstractC6232n.m31003e(abstractC5932l, "fileSystem");
        AbstractC6232n.m31003e(c5906u, "path");
        AbstractC6232n.m31003e(interfaceC3134c, "serializer");
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0087 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v2, types: [W6.e, a0.g$a] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r10v6, types: [d8.j, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [d8.j] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r5v1, types: [a0.c] */
    @Override // p216Y.InterfaceC2904P
    /* JADX INFO: renamed from: e */
    public Object mo13506e(Object obj, InterfaceC2717e interfaceC2717e) throws Throwable {
        ?? aVar;
        ?? M29840c0;
        C2267A c2267a;
        Throwable th;
        Closeable closeable;
        ?? r8;
        Throwable th2;
        C2267A c2267a2;
        if (interfaceC2717e instanceof a) {
            a aVar2 = (a) interfaceC2717e;
            int i8 = aVar2.f12921s;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                aVar2.f12921s = i8 - Integer.MIN_VALUE;
                aVar = aVar2;
            } else {
                aVar = new a(interfaceC2717e);
            }
        } else {
            aVar = new a(interfaceC2717e);
        }
        Object obj2 = aVar.f12919q;
        Object objE = AbstractC2870b.m13422e();
        int i9 = aVar.f12921s;
        Throwable th3 = null;
        try {
            if (i9 == 0) {
                AbstractC2284p.m10703b(obj2);
                m14254f();
                M29840c0 = m14255g().m29840c0(m14256h());
                try {
                    InterfaceC5922f interfaceC5922fM29562b = AbstractC5900N.m29562b(AbstractC5930j.m29816Z(M29840c0, 0L, 1, null));
                    try {
                        ?? M14257i = m14257i();
                        aVar.f12916n = M29840c0;
                        aVar.f12917o = M29840c0;
                        aVar.f12918p = interfaceC5922fM29562b;
                        aVar.f12921s = 1;
                        if (M14257i.mo14260c(obj, interfaceC5922fM29562b, aVar) == objE) {
                            return objE;
                        }
                        ?? r9 = M29840c0;
                        r8 = r9;
                        closeable = interfaceC5922fM29562b;
                        aVar = r9;
                    } catch (Throwable th4) {
                        aVar = M29840c0;
                        th = th4;
                        closeable = interfaceC5922fM29562b;
                        if (closeable != null) {
                            closeable.close();
                        }
                        th2 = th;
                        c2267a2 = null;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    if (M29840c0 != 0) {
                        try {
                            M29840c0.close();
                        } catch (Throwable th6) {
                            AbstractC2269a.m10681a(th, th6);
                        }
                    }
                    th3 = th;
                    c2267a = null;
                }
            } else {
                if (i9 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                closeable = (Closeable) aVar.f12918p;
                AbstractC5930j abstractC5930j = (AbstractC5930j) aVar.f12917o;
                aVar = (Closeable) aVar.f12916n;
                try {
                    AbstractC2284p.m10703b(obj2);
                    aVar = aVar;
                    r8 = abstractC5930j;
                } catch (Throwable th7) {
                    th = th7;
                    if (closeable != null) {
                        try {
                            closeable.close();
                        } catch (Throwable th8) {
                            AbstractC2269a.m10681a(th, th8);
                        }
                    }
                    th2 = th;
                    c2267a2 = null;
                }
            }
            r8.flush();
            c2267a2 = C2267A.f9604a;
            if (closeable != null) {
                try {
                    closeable.close();
                } catch (Throwable th9) {
                    th2 = th9;
                }
            }
            th2 = null;
            if (th2 != null) {
                throw th2;
            }
            AbstractC6232n.m31000b(c2267a2);
            c2267a = C2267A.f9604a;
            if (aVar != 0) {
                try {
                    aVar.close();
                } catch (Throwable th10) {
                    th3 = th10;
                }
            }
            if (th3 != null) {
                throw th3;
            }
            AbstractC6232n.m31000b(c2267a);
            return C2267A.f9604a;
        } catch (Throwable th11) {
            th = th11;
            M29840c0 = aVar;
        }
    }
}
