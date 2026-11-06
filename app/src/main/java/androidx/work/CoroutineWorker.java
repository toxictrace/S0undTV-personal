package androidx.work;

import android.content.Context;
import com.google.common.util.concurrent.InterfaceFutureC5571h;
import kotlin.coroutines.jvm.internal.AbstractC6562m;
import p160R6.AbstractC2284p;
import p160R6.C2267A;
import p205W6.InterfaceC2717e;
import p205W6.InterfaceC2721i;
import p214X6.AbstractC2870b;
import p295f7.InterfaceC6127p;
import p305g7.AbstractC6232n;
import p320i2.AbstractC6339u;
import p398q7.AbstractC6984F0;
import p398q7.AbstractC6993K;
import p398q7.C7040f0;
import p398q7.InterfaceC7001O;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class CoroutineWorker extends AbstractC4194c {

    /* JADX INFO: renamed from: e */
    private final WorkerParameters f19615e;

    /* JADX INFO: renamed from: f */
    private final AbstractC6993K f19616f;

    /* JADX INFO: renamed from: androidx.work.CoroutineWorker$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class C4186a extends AbstractC6993K {

        /* JADX INFO: renamed from: p */
        public static final C4186a f19617p = new C4186a();

        /* JADX INFO: renamed from: q */
        private static final AbstractC6993K f19618q = C7040f0.m33277a();

        private C4186a() {
        }

        @Override // p398q7.AbstractC6993K
        /* JADX INFO: renamed from: d1 */
        public void mo21992d1(InterfaceC2721i interfaceC2721i, Runnable runnable) {
            AbstractC6232n.m31003e(interfaceC2721i, "context");
            AbstractC6232n.m31003e(runnable, "block");
            f19618q.mo21992d1(interfaceC2721i, runnable);
        }

        @Override // p398q7.AbstractC6993K
        /* JADX INFO: renamed from: f1 */
        public boolean mo21993f1(InterfaceC2721i interfaceC2721i) {
            AbstractC6232n.m31003e(interfaceC2721i, "context");
            return f19618q.mo21993f1(interfaceC2721i);
        }
    }

    /* JADX INFO: renamed from: androidx.work.CoroutineWorker$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class C4187b extends AbstractC6562m implements InterfaceC6127p {

        /* JADX INFO: renamed from: n */
        int f19619n;

        C4187b(InterfaceC2717e interfaceC2717e) {
            super(2, interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
            return CoroutineWorker.this.new C4187b(interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC2870b.m13422e();
            int i8 = this.f19619n;
            if (i8 != 0) {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC2284p.m10703b(obj);
                return obj;
            }
            AbstractC2284p.m10703b(obj);
            CoroutineWorker coroutineWorker = CoroutineWorker.this;
            this.f19619n = 1;
            Object objM21991p = coroutineWorker.m21991p(this);
            return objM21991p == objE ? objE : objM21991p;
        }

        @Override // p295f7.InterfaceC6127p
        public final Object invoke(InterfaceC7001O interfaceC7001O, InterfaceC2717e interfaceC2717e) {
            return ((C4187b) create(interfaceC7001O, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
        }
    }

    /* JADX INFO: renamed from: androidx.work.CoroutineWorker$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class C4188c extends AbstractC6562m implements InterfaceC6127p {

        /* JADX INFO: renamed from: n */
        int f19621n;

        C4188c(InterfaceC2717e interfaceC2717e) {
            super(2, interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
            return CoroutineWorker.this.new C4188c(interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC2870b.m13422e();
            int i8 = this.f19621n;
            if (i8 != 0) {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC2284p.m10703b(obj);
                return obj;
            }
            AbstractC2284p.m10703b(obj);
            CoroutineWorker coroutineWorker = CoroutineWorker.this;
            this.f19621n = 1;
            Object objMo21989n = coroutineWorker.mo21989n(this);
            return objMo21989n == objE ? objE : objMo21989n;
        }

        @Override // p295f7.InterfaceC6127p
        public final Object invoke(InterfaceC7001O interfaceC7001O, InterfaceC2717e interfaceC2717e) {
            return ((C4188c) create(interfaceC7001O, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        AbstractC6232n.m31003e(context, "appContext");
        AbstractC6232n.m31003e(workerParameters, "params");
        this.f19615e = workerParameters;
        this.f19616f = C4186a.f19617p;
    }

    /* JADX INFO: renamed from: q */
    static /* synthetic */ Object m21985q(CoroutineWorker coroutineWorker, InterfaceC2717e interfaceC2717e) {
        throw new IllegalStateException("Not implemented");
    }

    @Override // androidx.work.AbstractC4194c
    /* JADX INFO: renamed from: c */
    public final InterfaceFutureC5571h mo21986c() {
        return AbstractC6339u.m31326k(m21990o().mo10364W0(AbstractC6984F0.m33076b(null, 1, null)), null, new C4187b(null), 2, null);
    }

    @Override // androidx.work.AbstractC4194c
    /* JADX INFO: renamed from: j */
    public final void mo21987j() {
        super.mo21987j();
    }

    @Override // androidx.work.AbstractC4194c
    /* JADX INFO: renamed from: l */
    public final InterfaceFutureC5571h mo21988l() {
        InterfaceC2721i interfaceC2721iM21990o = !AbstractC6232n.m30999a(m21990o(), C4186a.f19617p) ? m21990o() : this.f19615e.m22005f();
        AbstractC6232n.m31002d(interfaceC2721iM21990o, "if (coroutineContext != …rkerContext\n            }");
        return AbstractC6339u.m31326k(interfaceC2721iM21990o.mo10364W0(AbstractC6984F0.m33076b(null, 1, null)), null, new C4188c(null), 2, null);
    }

    /* JADX INFO: renamed from: n */
    public abstract Object mo21989n(InterfaceC2717e interfaceC2717e);

    /* JADX INFO: renamed from: o */
    public AbstractC6993K m21990o() {
        return this.f19616f;
    }

    /* JADX INFO: renamed from: p */
    public Object m21991p(InterfaceC2717e interfaceC2717e) {
        return m21985q(this, interfaceC2717e);
    }
}
