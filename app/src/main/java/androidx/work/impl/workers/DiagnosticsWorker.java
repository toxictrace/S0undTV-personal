package androidx.work.impl.workers;

import android.content.Context;
import androidx.work.AbstractC4194c;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p305g7.AbstractC6232n;
import p320i2.AbstractC6340v;
import p329j2.C6428S;
import p402r2.InterfaceC7098C;
import p402r2.InterfaceC7111k;
import p402r2.InterfaceC7116p;
import p402r2.InterfaceC7124x;
import p429u2.AbstractC7429b;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class DiagnosticsWorker extends Worker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagnosticsWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        AbstractC6232n.m31003e(context, "context");
        AbstractC6232n.m31003e(workerParameters, "parameters");
    }

    @Override // androidx.work.Worker
    /* JADX INFO: renamed from: n */
    public AbstractC4194c.a mo21996n() {
        C6428S c6428sM31566l = C6428S.m31566l(m22068a());
        AbstractC6232n.m31002d(c6428sM31566l, "getInstance(applicationContext)");
        WorkDatabase workDatabaseM31575q = c6428sM31566l.m31575q();
        AbstractC6232n.m31002d(workDatabaseM31575q, "workManager.workDatabase");
        InterfaceC7124x interfaceC7124xMo22088f0 = workDatabaseM31575q.mo22088f0();
        InterfaceC7116p interfaceC7116pMo22086d0 = workDatabaseM31575q.mo22086d0();
        InterfaceC7098C interfaceC7098CMo22089g0 = workDatabaseM31575q.mo22089g0();
        InterfaceC7111k interfaceC7111kMo22085c0 = workDatabaseM31575q.mo22085c0();
        List listMo33580g = interfaceC7124xMo22088f0.mo33580g(c6428sM31566l.m31570j().m22007a().mo31230a() - TimeUnit.DAYS.toMillis(1L));
        List listMo33587n = interfaceC7124xMo22088f0.mo33587n();
        List listMo33599z = interfaceC7124xMo22088f0.mo33599z(200);
        if (!listMo33580g.isEmpty()) {
            AbstractC6340v.m31329e().mo31336f(AbstractC7429b.f32240a, "Recently completed work:\n\n");
            AbstractC6340v.m31329e().mo31336f(AbstractC7429b.f32240a, AbstractC7429b.m34991d(interfaceC7116pMo22086d0, interfaceC7098CMo22089g0, interfaceC7111kMo22085c0, listMo33580g));
        }
        if (!listMo33587n.isEmpty()) {
            AbstractC6340v.m31329e().mo31336f(AbstractC7429b.f32240a, "Running work:\n\n");
            AbstractC6340v.m31329e().mo31336f(AbstractC7429b.f32240a, AbstractC7429b.m34991d(interfaceC7116pMo22086d0, interfaceC7098CMo22089g0, interfaceC7111kMo22085c0, listMo33587n));
        }
        if (!listMo33599z.isEmpty()) {
            AbstractC6340v.m31329e().mo31336f(AbstractC7429b.f32240a, "Enqueued work:\n\n");
            AbstractC6340v.m31329e().mo31336f(AbstractC7429b.f32240a, AbstractC7429b.m34991d(interfaceC7116pMo22086d0, interfaceC7098CMo22089g0, interfaceC7111kMo22085c0, listMo33599z));
        }
        AbstractC4194c.a aVarM22080c = AbstractC4194c.a.m22080c();
        AbstractC6232n.m31002d(aVarM22080c, "success()");
        return aVarM22080c;
    }
}
