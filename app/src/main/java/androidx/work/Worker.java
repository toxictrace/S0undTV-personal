package androidx.work;

import android.content.Context;
import com.google.common.util.concurrent.InterfaceFutureC5571h;
import java.util.concurrent.Executor;
import p295f7.InterfaceC6112a;
import p305g7.AbstractC6232n;
import p305g7.AbstractC6233o;
import p320i2.AbstractC6318X;
import p320i2.C6329k;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class Worker extends AbstractC4194c {

    /* JADX INFO: renamed from: androidx.work.Worker$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class C4189a extends AbstractC6233o implements InterfaceC6112a {
        C4189a() {
            super(0);
        }

        @Override // p295f7.InterfaceC6112a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final C6329k mo1354c() {
            return Worker.this.m21997o();
        }
    }

    /* JADX INFO: renamed from: androidx.work.Worker$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class C4190b extends AbstractC6233o implements InterfaceC6112a {
        C4190b() {
            super(0);
        }

        @Override // p295f7.InterfaceC6112a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final AbstractC4194c.a mo1354c() {
            return Worker.this.mo21996n();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Worker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        AbstractC6232n.m31003e(context, "context");
        AbstractC6232n.m31003e(workerParameters, "workerParams");
    }

    @Override // androidx.work.AbstractC4194c
    /* JADX INFO: renamed from: c */
    public InterfaceFutureC5571h mo21986c() {
        Executor executorM22069b = m22069b();
        AbstractC6232n.m31002d(executorM22069b, "backgroundExecutor");
        return AbstractC6318X.m31267e(executorM22069b, new C4189a());
    }

    @Override // androidx.work.AbstractC4194c
    /* JADX INFO: renamed from: l */
    public final InterfaceFutureC5571h mo21988l() {
        Executor executorM22069b = m22069b();
        AbstractC6232n.m31002d(executorM22069b, "backgroundExecutor");
        return AbstractC6318X.m31267e(executorM22069b, new C4190b());
    }

    /* JADX INFO: renamed from: n */
    public abstract AbstractC4194c.a mo21996n();

    /* JADX INFO: renamed from: o */
    public C6329k m21997o() {
        throw new IllegalStateException("Expedited WorkRequests require a Worker to provide an implementation for `getForegroundInfo()`");
    }
}
