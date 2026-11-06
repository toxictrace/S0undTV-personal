package androidx.privacysandbox.ads.adservices.measurement;

import android.adservices.measurement.MeasurementManager;
import android.net.Uri;
import android.view.InputEvent;
import kotlin.coroutines.jvm.internal.AbstractC6557h;
import kotlin.coroutines.jvm.internal.AbstractC6562m;
import p099L.AbstractC1511s;
import p160R6.AbstractC2284p;
import p160R6.C2267A;
import p205W6.InterfaceC2717e;
import p214X6.AbstractC2870b;
import p295f7.InterfaceC6127p;
import p305g7.AbstractC6232n;
import p398q7.AbstractC7003P;
import p398q7.C7062p;
import p398q7.InterfaceC7001O;

/* JADX INFO: renamed from: androidx.privacysandbox.ads.adservices.measurement.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4045l extends AbstractC4035b {

    /* JADX INFO: renamed from: b */
    private final MeasurementManager f18682b;

    /* JADX INFO: renamed from: androidx.privacysandbox.ads.adservices.measurement.l$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a extends AbstractC6562m implements InterfaceC6127p {

        /* JADX INFO: renamed from: n */
        int f18683n;

        /* JADX INFO: renamed from: o */
        private /* synthetic */ Object f18684o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ AbstractC4045l f18685p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(AbstractC4046m abstractC4046m, AbstractC4045l abstractC4045l, InterfaceC2717e interfaceC2717e) {
            super(2, interfaceC2717e);
            this.f18685p = abstractC4045l;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
            a aVar = new a(null, this.f18685p, interfaceC2717e);
            aVar.f18684o = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            AbstractC2870b.m13422e();
            if (this.f18683n != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC2284p.m10703b(obj);
            throw null;
        }

        @Override // p295f7.InterfaceC6127p
        public final Object invoke(InterfaceC7001O interfaceC7001O, InterfaceC2717e interfaceC2717e) {
            return ((a) create(interfaceC7001O, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
        }
    }

    public AbstractC4045l(MeasurementManager measurementManager) {
        AbstractC6232n.m31003e(measurementManager, "mMeasurementManager");
        this.f18682b = measurementManager;
    }

    /* JADX INFO: renamed from: h */
    static /* synthetic */ Object m20587h(AbstractC4045l abstractC4045l, AbstractC4034a abstractC4034a, InterfaceC2717e interfaceC2717e) {
        new C7062p(AbstractC2870b.m13420c(interfaceC2717e), 1).m33365G();
        abstractC4045l.m20594i();
        throw null;
    }

    /* JADX INFO: renamed from: j */
    static /* synthetic */ Object m20588j(AbstractC4045l abstractC4045l, InterfaceC2717e interfaceC2717e) {
        C7062p c7062p = new C7062p(AbstractC2870b.m13420c(interfaceC2717e), 1);
        c7062p.m33365G();
        abstractC4045l.m20594i().getMeasurementApiStatus(new ExecutorC4044k(), AbstractC1511s.m6997a(c7062p));
        Object objM33363A = c7062p.m33363A();
        if (objM33363A == AbstractC2870b.m13422e()) {
            AbstractC6557h.m32030c(interfaceC2717e);
        }
        return objM33363A;
    }

    /* JADX INFO: renamed from: k */
    static /* synthetic */ Object m20589k(AbstractC4045l abstractC4045l, Uri uri, InputEvent inputEvent, InterfaceC2717e interfaceC2717e) {
        C7062p c7062p = new C7062p(AbstractC2870b.m13420c(interfaceC2717e), 1);
        c7062p.m33365G();
        abstractC4045l.m20594i().registerSource(uri, inputEvent, new ExecutorC4044k(), AbstractC1511s.m6997a(c7062p));
        Object objM33363A = c7062p.m33363A();
        if (objM33363A == AbstractC2870b.m13422e()) {
            AbstractC6557h.m32030c(interfaceC2717e);
        }
        return objM33363A == AbstractC2870b.m13422e() ? objM33363A : C2267A.f9604a;
    }

    /* JADX INFO: renamed from: l */
    static /* synthetic */ Object m20590l(AbstractC4045l abstractC4045l, AbstractC4046m abstractC4046m, InterfaceC2717e interfaceC2717e) {
        Object objM33198d = AbstractC7003P.m33198d(new a(abstractC4046m, abstractC4045l, null), interfaceC2717e);
        return objM33198d == AbstractC2870b.m13422e() ? objM33198d : C2267A.f9604a;
    }

    /* JADX INFO: renamed from: m */
    static /* synthetic */ Object m20591m(AbstractC4045l abstractC4045l, Uri uri, InterfaceC2717e interfaceC2717e) {
        C7062p c7062p = new C7062p(AbstractC2870b.m13420c(interfaceC2717e), 1);
        c7062p.m33365G();
        abstractC4045l.m20594i().registerTrigger(uri, new ExecutorC4044k(), AbstractC1511s.m6997a(c7062p));
        Object objM33363A = c7062p.m33363A();
        if (objM33363A == AbstractC2870b.m13422e()) {
            AbstractC6557h.m32030c(interfaceC2717e);
        }
        return objM33363A == AbstractC2870b.m13422e() ? objM33363A : C2267A.f9604a;
    }

    /* JADX INFO: renamed from: n */
    static /* synthetic */ Object m20592n(AbstractC4045l abstractC4045l, AbstractC4047n abstractC4047n, InterfaceC2717e interfaceC2717e) {
        new C7062p(AbstractC2870b.m13420c(interfaceC2717e), 1).m33365G();
        abstractC4045l.m20594i();
        throw null;
    }

    /* JADX INFO: renamed from: o */
    static /* synthetic */ Object m20593o(AbstractC4045l abstractC4045l, AbstractC4048o abstractC4048o, InterfaceC2717e interfaceC2717e) {
        new C7062p(AbstractC2870b.m13420c(interfaceC2717e), 1).m33365G();
        abstractC4045l.m20594i();
        throw null;
    }

    @Override // androidx.privacysandbox.ads.adservices.measurement.AbstractC4035b
    /* JADX INFO: renamed from: a */
    public Object mo20572a(AbstractC4034a abstractC4034a, InterfaceC2717e interfaceC2717e) {
        return m20587h(this, abstractC4034a, interfaceC2717e);
    }

    @Override // androidx.privacysandbox.ads.adservices.measurement.AbstractC4035b
    /* JADX INFO: renamed from: b */
    public Object mo20573b(InterfaceC2717e interfaceC2717e) {
        return m20588j(this, interfaceC2717e);
    }

    @Override // androidx.privacysandbox.ads.adservices.measurement.AbstractC4035b
    /* JADX INFO: renamed from: c */
    public Object mo20574c(Uri uri, InputEvent inputEvent, InterfaceC2717e interfaceC2717e) {
        return m20589k(this, uri, inputEvent, interfaceC2717e);
    }

    @Override // androidx.privacysandbox.ads.adservices.measurement.AbstractC4035b
    /* JADX INFO: renamed from: d */
    public Object mo20575d(AbstractC4046m abstractC4046m, InterfaceC2717e interfaceC2717e) {
        return m20590l(this, abstractC4046m, interfaceC2717e);
    }

    @Override // androidx.privacysandbox.ads.adservices.measurement.AbstractC4035b
    /* JADX INFO: renamed from: e */
    public Object mo20576e(Uri uri, InterfaceC2717e interfaceC2717e) {
        return m20591m(this, uri, interfaceC2717e);
    }

    @Override // androidx.privacysandbox.ads.adservices.measurement.AbstractC4035b
    /* JADX INFO: renamed from: f */
    public Object mo20577f(AbstractC4047n abstractC4047n, InterfaceC2717e interfaceC2717e) {
        return m20592n(this, abstractC4047n, interfaceC2717e);
    }

    @Override // androidx.privacysandbox.ads.adservices.measurement.AbstractC4035b
    /* JADX INFO: renamed from: g */
    public Object mo20578g(AbstractC4048o abstractC4048o, InterfaceC2717e interfaceC2717e) {
        return m20593o(this, abstractC4048o, interfaceC2717e);
    }

    /* JADX INFO: renamed from: i */
    protected final MeasurementManager m20594i() {
        return this.f18682b;
    }
}
