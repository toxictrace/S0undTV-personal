package p434u7;

import kotlin.coroutines.jvm.internal.AbstractC6553d;
import kotlin.coroutines.jvm.internal.AbstractC6557h;
import kotlin.coroutines.jvm.internal.InterfaceC6554e;
import p160R6.C2267A;
import p160R6.C2283o;
import p205W6.C2722j;
import p205W6.InterfaceC2717e;
import p205W6.InterfaceC2721i;
import p214X6.AbstractC2870b;
import p295f7.InterfaceC6127p;
import p295f7.InterfaceC6128q;
import p305g7.AbstractC6232n;
import p379o7.AbstractC6817n;
import p398q7.AbstractC6982E0;
import p425t7.InterfaceC7385f;

/* JADX INFO: renamed from: u7.t */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7475t extends AbstractC6553d implements InterfaceC7385f, InterfaceC6554e {

    /* JADX INFO: renamed from: n */
    public final InterfaceC7385f f32519n;

    /* JADX INFO: renamed from: o */
    public final InterfaceC2721i f32520o;

    /* JADX INFO: renamed from: p */
    public final int f32521p;

    /* JADX INFO: renamed from: q */
    private InterfaceC2721i f32522q;

    /* JADX INFO: renamed from: r */
    private InterfaceC2717e f32523r;

    public C7475t(InterfaceC7385f interfaceC7385f, InterfaceC2721i interfaceC2721i) {
        super(C7471p.f32513n, C2722j.f11421n);
        this.f32519n = interfaceC7385f;
        this.f32520o = interfaceC2721i;
        this.f32521p = ((Number) interfaceC2721i.mo10365X(0, new InterfaceC6127p() { // from class: u7.s
            @Override // p295f7.InterfaceC6127p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(C7475t.m35140j(((Integer) obj).intValue(), (InterfaceC2721i.b) obj2));
            }
        })).intValue();
    }

    /* JADX INFO: renamed from: h */
    private final void m35139h(InterfaceC2721i interfaceC2721i, InterfaceC2721i interfaceC2721i2, Object obj) {
        if (interfaceC2721i2 instanceof C7466k) {
            m35142u((C7466k) interfaceC2721i2, obj);
        }
        AbstractC7478w.m35146b(this, interfaceC2721i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final int m35140j(int i8, InterfaceC2721i.b bVar) {
        return i8 + 1;
    }

    /* JADX INFO: renamed from: t */
    private final Object m35141t(InterfaceC2717e interfaceC2717e, Object obj) {
        InterfaceC2721i context = interfaceC2717e.getContext();
        AbstractC6982E0.m33071e(context);
        InterfaceC2721i interfaceC2721i = this.f32522q;
        if (interfaceC2721i != context) {
            m35139h(context, interfaceC2721i, obj);
            this.f32522q = context;
        }
        this.f32523r = interfaceC2717e;
        InterfaceC6128q interfaceC6128q = AbstractC7476u.f32524a;
        InterfaceC7385f interfaceC7385f = this.f32519n;
        AbstractC6232n.m31001c(interfaceC7385f, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>");
        AbstractC6232n.m31001c(this, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Unit>");
        Object objMo2553e = interfaceC6128q.mo2553e(interfaceC7385f, obj, this);
        if (!AbstractC6232n.m30999a(objMo2553e, AbstractC2870b.m13422e())) {
            this.f32523r = null;
        }
        return objMo2553e;
    }

    /* JADX INFO: renamed from: u */
    private final void m35142u(C7466k c7466k, Object obj) {
        throw new IllegalStateException(AbstractC6817n.m32611n("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + c7466k.f32512o + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
    }

    @Override // p425t7.InterfaceC7385f
    /* JADX INFO: renamed from: b */
    public Object mo2556b(Object obj, InterfaceC2717e interfaceC2717e) {
        try {
            Object objM35141t = m35141t(interfaceC2717e, obj);
            if (objM35141t == AbstractC2870b.m13422e()) {
                AbstractC6557h.m32030c(interfaceC2717e);
            }
            return objM35141t == AbstractC2870b.m13422e() ? objM35141t : C2267A.f9604a;
        } catch (Throwable th) {
            this.f32522q = new C7466k(th, interfaceC2717e.getContext());
            throw th;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC6550a, kotlin.coroutines.jvm.internal.InterfaceC6554e
    public InterfaceC6554e getCallerFrame() {
        InterfaceC2717e interfaceC2717e = this.f32523r;
        if (interfaceC2717e instanceof InterfaceC6554e) {
            return (InterfaceC6554e) interfaceC2717e;
        }
        return null;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC6553d, p205W6.InterfaceC2717e
    public InterfaceC2721i getContext() {
        InterfaceC2721i interfaceC2721i = this.f32522q;
        return interfaceC2721i == null ? C2722j.f11421n : interfaceC2721i;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
    protected Object invokeSuspend(Object obj) {
        Throwable thM10696d = C2283o.m10696d(obj);
        if (thM10696d != null) {
            this.f32522q = new C7466k(thM10696d, getContext());
        }
        InterfaceC2717e interfaceC2717e = this.f32523r;
        if (interfaceC2717e != null) {
            interfaceC2717e.resumeWith(obj);
        }
        return AbstractC2870b.m13422e();
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC6553d, kotlin.coroutines.jvm.internal.AbstractC6550a
    public void releaseIntercepted() {
        super.releaseIntercepted();
    }
}
