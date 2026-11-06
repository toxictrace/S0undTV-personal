package p411s2;

import android.content.Context;
import android.os.Build;
import androidx.concurrent.futures.AbstractC3440e;
import androidx.work.AbstractC4194c;
import com.google.common.util.concurrent.InterfaceFutureC5571h;
import java.util.concurrent.Executor;
import kotlin.coroutines.jvm.internal.AbstractC6562m;
import p160R6.AbstractC2284p;
import p160R6.C2267A;
import p205W6.InterfaceC2717e;
import p214X6.AbstractC2870b;
import p295f7.InterfaceC6127p;
import p305g7.AbstractC6232n;
import p320i2.AbstractC6340v;
import p320i2.C6329k;
import p320i2.InterfaceC6330l;
import p329j2.AbstractC6439b0;
import p398q7.AbstractC7048i;
import p398q7.AbstractC7073u0;
import p398q7.InterfaceC7001O;
import p402r2.C7123w;
import p420t2.InterfaceC7330c;

/* JADX INFO: renamed from: s2.G */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7199G {

    /* JADX INFO: renamed from: a */
    private static final String f31335a;

    /* JADX INFO: renamed from: s2.G$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a extends AbstractC6562m implements InterfaceC6127p {

        /* JADX INFO: renamed from: n */
        int f31336n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ AbstractC4194c f31337o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ C7123w f31338p;

        /* JADX INFO: renamed from: q */
        final /* synthetic */ InterfaceC6330l f31339q;

        /* JADX INFO: renamed from: r */
        final /* synthetic */ Context f31340r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(AbstractC4194c abstractC4194c, C7123w c7123w, InterfaceC6330l interfaceC6330l, Context context, InterfaceC2717e interfaceC2717e) {
            super(2, interfaceC2717e);
            this.f31337o = abstractC4194c;
            this.f31338p = c7123w;
            this.f31339q = interfaceC6330l;
            this.f31340r = context;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
            return new a(this.f31337o, this.f31338p, this.f31339q, this.f31340r, interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objE = AbstractC2870b.m13422e();
            int i8 = this.f31336n;
            if (i8 == 0) {
                AbstractC2284p.m10703b(obj);
                InterfaceFutureC5571h interfaceFutureC5571hMo21986c = this.f31337o.mo21986c();
                AbstractC6232n.m31002d(interfaceFutureC5571hMo21986c, "worker.getForegroundInfoAsync()");
                AbstractC4194c abstractC4194c = this.f31337o;
                this.f31336n = 1;
                obj = AbstractC6439b0.m31639d(interfaceFutureC5571hMo21986c, abstractC4194c, this);
                if (obj != objE) {
                }
            }
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC2284p.m10703b(obj);
                return obj;
            }
            AbstractC2284p.m10703b(obj);
            C6329k c6329k = (C6329k) obj;
            if (c6329k == null) {
                throw new IllegalStateException("Worker was marked important (" + this.f31338p.f31017c + ") but did not provide ForegroundInfo");
            }
            String str = AbstractC7199G.f31335a;
            C7123w c7123w = this.f31338p;
            AbstractC6340v.m31329e().mo31332a(str, "Updating notification for " + c7123w.f31017c);
            InterfaceFutureC5571h interfaceFutureC5571hMo31312a = this.f31339q.mo31312a(this.f31340r, this.f31337o.m22070d(), c6329k);
            AbstractC6232n.m31002d(interfaceFutureC5571hMo31312a, "foregroundUpdater.setFor…orker.id, foregroundInfo)");
            this.f31336n = 2;
            Object objM15624a = AbstractC3440e.m15624a(interfaceFutureC5571hMo31312a, this);
            return objM15624a == objE ? objE : objM15624a;
        }

        @Override // p295f7.InterfaceC6127p
        public final Object invoke(InterfaceC7001O interfaceC7001O, InterfaceC2717e interfaceC2717e) {
            return ((a) create(interfaceC7001O, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
        }
    }

    static {
        String strM31331i = AbstractC6340v.m31331i("WorkForegroundRunnable");
        AbstractC6232n.m31002d(strM31331i, "tagWithPrefix(\"WorkForegroundRunnable\")");
        f31335a = strM31331i;
    }

    /* JADX INFO: renamed from: b */
    public static final Object m33961b(Context context, C7123w c7123w, AbstractC4194c abstractC4194c, InterfaceC6330l interfaceC6330l, InterfaceC7330c interfaceC7330c, InterfaceC2717e interfaceC2717e) {
        if (!c7123w.f31031q || Build.VERSION.SDK_INT >= 31) {
            return C2267A.f9604a;
        }
        Executor executorMo34562b = interfaceC7330c.mo34562b();
        AbstractC6232n.m31002d(executorMo34562b, "taskExecutor.mainThreadExecutor");
        Object objM33289g = AbstractC7048i.m33289g(AbstractC7073u0.m33390b(executorMo34562b), new a(abstractC4194c, c7123w, interfaceC6330l, context, null), interfaceC2717e);
        return objM33289g == AbstractC2870b.m13422e() ? objM33289g : C2267A.f9604a;
    }
}
