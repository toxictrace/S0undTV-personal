package p173T1;

import kotlin.coroutines.jvm.internal.AbstractC6562m;
import p160R6.AbstractC2276h;
import p160R6.AbstractC2284p;
import p160R6.C2267A;
import p160R6.InterfaceC2275g;
import p205W6.InterfaceC2717e;
import p205W6.InterfaceC2721i;
import p214X6.AbstractC2870b;
import p227Z1.InterfaceC3041b;
import p227Z1.InterfaceC3042c;
import p295f7.InterfaceC6112a;
import p295f7.InterfaceC6127p;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p398q7.AbstractC7048i;
import p398q7.InterfaceC7001O;

/* JADX INFO: renamed from: T1.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2423n implements InterfaceC2412c {

    /* JADX INFO: renamed from: n */
    private final InterfaceC3042c f10074n;

    /* JADX INFO: renamed from: o */
    private final String f10075o;

    /* JADX INFO: renamed from: p */
    private final InterfaceC6127p f10076p;

    /* JADX INFO: renamed from: q */
    private final InterfaceC2275g f10077q;

    /* JADX INFO: renamed from: T1.n$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a implements InterfaceC2721i.b {

        /* JADX INFO: renamed from: o */
        public static final C8055a f10078o = new C8055a(null);

        /* JADX INFO: renamed from: n */
        private final C2421l f10079n;

        /* JADX INFO: renamed from: T1.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class C8055a implements InterfaceC2721i.c {
            public /* synthetic */ C8055a(AbstractC6226h abstractC6226h) {
                this();
            }

            private C8055a() {
            }
        }

        public a(C2421l c2421l) {
            AbstractC6232n.m31003e(c2421l, "connectionWrapper");
            this.f10079n = c2421l;
        }

        @Override // p205W6.InterfaceC2721i
        /* JADX INFO: renamed from: W0 */
        public InterfaceC2721i mo10364W0(InterfaceC2721i interfaceC2721i) {
            return InterfaceC2721i.b.a.m12806d(this, interfaceC2721i);
        }

        @Override // p205W6.InterfaceC2721i
        /* JADX INFO: renamed from: X */
        public Object mo10365X(Object obj, InterfaceC6127p interfaceC6127p) {
            return InterfaceC2721i.b.a.m12803a(this, obj, interfaceC6127p);
        }

        @Override // p205W6.InterfaceC2721i
        /* JADX INFO: renamed from: Y */
        public InterfaceC2721i mo10366Y(InterfaceC2721i.c cVar) {
            return InterfaceC2721i.b.a.m12805c(this, cVar);
        }

        /* JADX INFO: renamed from: b */
        public final C2421l m11360b() {
            return this.f10079n;
        }

        @Override // p205W6.InterfaceC2721i.b, p205W6.InterfaceC2721i
        /* JADX INFO: renamed from: c */
        public InterfaceC2721i.b mo10367c(InterfaceC2721i.c cVar) {
            return InterfaceC2721i.b.a.m12804b(this, cVar);
        }

        @Override // p205W6.InterfaceC2721i.b
        public InterfaceC2721i.c getKey() {
            return f10078o;
        }
    }

    /* JADX INFO: renamed from: T1.n$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC6562m implements InterfaceC6127p {

        /* JADX INFO: renamed from: n */
        int f10080n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ InterfaceC6127p f10081o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ C2421l f10082p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(InterfaceC6127p interfaceC6127p, C2421l c2421l, InterfaceC2717e interfaceC2717e) {
            super(2, interfaceC2717e);
            this.f10081o = interfaceC6127p;
            this.f10082p = c2421l;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
            return new b(this.f10081o, this.f10082p, interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC2870b.m13422e();
            int i8 = this.f10080n;
            if (i8 != 0) {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC2284p.m10703b(obj);
                return obj;
            }
            AbstractC2284p.m10703b(obj);
            InterfaceC6127p interfaceC6127p = this.f10081o;
            C2421l c2421l = this.f10082p;
            this.f10080n = 1;
            Object objInvoke = interfaceC6127p.invoke(c2421l, this);
            return objInvoke == objE ? objE : objInvoke;
        }

        @Override // p295f7.InterfaceC6127p
        public final Object invoke(InterfaceC7001O interfaceC7001O, InterfaceC2717e interfaceC2717e) {
            return ((b) create(interfaceC7001O, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
        }
    }

    public C2423n(InterfaceC3042c interfaceC3042c, String str, InterfaceC6127p interfaceC6127p) {
        AbstractC6232n.m31003e(interfaceC3042c, "driver");
        AbstractC6232n.m31003e(str, "fileName");
        this.f10074n = interfaceC3042c;
        this.f10075o = str;
        this.f10076p = interfaceC6127p;
        this.f10077q = AbstractC2276h.m10687b(new InterfaceC6112a() { // from class: T1.m
            @Override // p295f7.InterfaceC6112a
            /* JADX INFO: renamed from: c */
            public final Object mo1354c() {
                return C2423n.m11359b(this.f10073n);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final InterfaceC3041b m11359b(C2423n c2423n) {
        return c2423n.f10074n.mo10493a(c2423n.f10075o);
    }

    @Override // p173T1.InterfaceC2412c, java.lang.AutoCloseable
    public void close() {
        if (this.f10077q.mo10680a()) {
            ((InterfaceC3041b) this.f10077q.getValue()).close();
        }
    }

    @Override // p173T1.InterfaceC2412c
    /* JADX INFO: renamed from: q */
    public Object mo11316q(boolean z8, InterfaceC6127p interfaceC6127p, InterfaceC2717e interfaceC2717e) {
        a aVar = (a) interfaceC2717e.getContext().mo10367c(a.f10078o);
        C2421l c2421lM11360b = aVar != null ? aVar.m11360b() : null;
        if (c2421lM11360b != null) {
            return interfaceC6127p.invoke(c2421lM11360b, interfaceC2717e);
        }
        C2421l c2421l = new C2421l(this.f10076p, (InterfaceC3041b) this.f10077q.getValue());
        return AbstractC7048i.m33289g(new a(c2421l), new b(interfaceC6127p, c2421l, null), interfaceC2717e);
    }
}
