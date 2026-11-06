package p398q7;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.jvm.internal.AbstractC6557h;
import p160R6.C2267A;
import p160R6.C2283o;
import p205W6.InterfaceC2717e;
import p214X6.AbstractC2870b;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: q7.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
final class C7036e {

    /* JADX INFO: renamed from: b */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f30722b = AtomicIntegerFieldUpdater.newUpdater(C7036e.class, "notCompletedCount$volatile");

    /* JADX INFO: renamed from: a */
    private final InterfaceC7016W[] f30723a;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    /* JADX INFO: renamed from: q7.e$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private final class a extends AbstractC6986G0 {

        /* JADX INFO: renamed from: u */
        private static final /* synthetic */ AtomicReferenceFieldUpdater f30724u = AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "_disposer$volatile");
        private volatile /* synthetic */ Object _disposer$volatile;

        /* JADX INFO: renamed from: r */
        private final InterfaceC7058n f30725r;

        /* JADX INFO: renamed from: s */
        public InterfaceC7046h0 f30726s;

        public a(InterfaceC7058n interfaceC7058n) {
            this.f30725r = interfaceC7058n;
        }

        /* JADX INFO: renamed from: A */
        public final InterfaceC7046h0 m33270A() {
            InterfaceC7046h0 interfaceC7046h0 = this.f30726s;
            if (interfaceC7046h0 != null) {
                return interfaceC7046h0;
            }
            AbstractC6232n.m31013o("handle");
            return null;
        }

        /* JADX INFO: renamed from: C */
        public final void m33271C(b bVar) {
            f30724u.set(this, bVar);
        }

        /* JADX INFO: renamed from: D */
        public final void m33272D(InterfaceC7046h0 interfaceC7046h0) {
            this.f30726s = interfaceC7046h0;
        }

        @Override // p398q7.AbstractC6986G0
        /* JADX INFO: renamed from: w */
        public boolean mo33039w() {
            return false;
        }

        @Override // p398q7.AbstractC6986G0
        /* JADX INFO: renamed from: x */
        public void mo33040x(Throwable th) {
            if (th != null) {
                Object objMo33335p = this.f30725r.mo33335p(th);
                if (objMo33335p != null) {
                    this.f30725r.mo33338w(objMo33335p);
                    b bVarM33273z = m33273z();
                    if (bVarM33273z != null) {
                        bVarM33273z.m33275b();
                        return;
                    }
                    return;
                }
                return;
            }
            if (C7036e.m33267d().decrementAndGet(C7036e.this) == 0) {
                InterfaceC7058n interfaceC7058n = this.f30725r;
                InterfaceC7016W[] interfaceC7016WArr = C7036e.this.f30723a;
                ArrayList arrayList = new ArrayList(interfaceC7016WArr.length);
                for (InterfaceC7016W interfaceC7016W : interfaceC7016WArr) {
                    arrayList.add(interfaceC7016W.mo33222v());
                }
                interfaceC7058n.resumeWith(C2283o.m10694b(arrayList));
            }
        }

        /* JADX INFO: renamed from: z */
        public final b m33273z() {
            return (b) f30724u.get(this);
        }
    }

    /* JADX INFO: renamed from: q7.e$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private final class b implements InterfaceC7056m {

        /* JADX INFO: renamed from: a */
        private final a[] f30728a;

        public b(a[] aVarArr) {
            this.f30728a = aVarArr;
        }

        @Override // p398q7.InterfaceC7056m
        /* JADX INFO: renamed from: a */
        public void mo33274a(Throwable th) {
            m33275b();
        }

        /* JADX INFO: renamed from: b */
        public final void m33275b() {
            for (a aVar : this.f30728a) {
                aVar.m33270A().mo13619j();
            }
        }

        public String toString() {
            return "DisposeHandlersOnCancel[" + this.f30728a + ']';
        }
    }

    public C7036e(InterfaceC7016W[] interfaceC7016WArr) {
        this.f30723a = interfaceC7016WArr;
        this.notCompletedCount$volatile = interfaceC7016WArr.length;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ AtomicIntegerFieldUpdater m33267d() {
        return f30722b;
    }

    /* JADX INFO: renamed from: c */
    public final Object m33268c(InterfaceC2717e interfaceC2717e) {
        C7062p c7062p = new C7062p(AbstractC2870b.m13420c(interfaceC2717e), 1);
        c7062p.m33365G();
        int length = this.f30723a.length;
        a[] aVarArr = new a[length];
        for (int i8 = 0; i8 < length; i8++) {
            InterfaceC7016W interfaceC7016W = this.f30723a[i8];
            interfaceC7016W.start();
            a aVar = new a(c7062p);
            aVar.m33272D(AbstractC6984F0.m33082h(interfaceC7016W, false, aVar, 1, null));
            C2267A c2267a = C2267A.f9604a;
            aVarArr[i8] = aVar;
        }
        b bVar = new b(aVarArr);
        for (int i9 = 0; i9 < length; i9++) {
            aVarArr[i9].m33271C(bVar);
        }
        if (c7062p.mo33331k()) {
            bVar.m33275b();
        } else {
            AbstractC7066r.m33381c(c7062p, bVar);
        }
        Object objM33363A = c7062p.m33363A();
        if (objM33363A == AbstractC2870b.m13422e()) {
            AbstractC6557h.m32030c(interfaceC2717e);
        }
        return objM33363A;
    }
}
