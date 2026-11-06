package com.google.firebase.concurrent;

import androidx.concurrent.futures.AbstractC3436a;
import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.google.firebase.concurrent.p */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class ScheduledFutureC5604p extends AbstractC3436a implements ScheduledFuture {

    /* JADX INFO: renamed from: u */
    private final ScheduledFuture f24242u;

    /* JADX INFO: renamed from: com.google.firebase.concurrent.p$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements b {
        a() {
        }

        @Override // com.google.firebase.concurrent.ScheduledFutureC5604p.b
        /* JADX INFO: renamed from: a */
        public void mo27823a(Throwable th) {
            ScheduledFutureC5604p.this.mo15603w(th);
        }

        @Override // com.google.firebase.concurrent.ScheduledFutureC5604p.b
        public void set(Object obj) {
            ScheduledFutureC5604p.this.mo15602v(obj);
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.concurrent.p$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    interface b {
        /* JADX INFO: renamed from: a */
        void mo27823a(Throwable th);

        void set(Object obj);
    }

    /* JADX INFO: renamed from: com.google.firebase.concurrent.p$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    interface c {
        /* JADX INFO: renamed from: a */
        ScheduledFuture mo27807a(b bVar);
    }

    ScheduledFutureC5604p(c cVar) {
        this.f24242u = cVar.mo27807a(new a());
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public int compareTo(Delayed delayed) {
        return this.f24242u.compareTo(delayed);
    }

    @Override // java.util.concurrent.Delayed
    public long getDelay(TimeUnit timeUnit) {
        return this.f24242u.getDelay(timeUnit);
    }

    @Override // androidx.concurrent.futures.AbstractC3436a
    /* JADX INFO: renamed from: i */
    protected void mo15599i() {
        this.f24242u.cancel(m15604y());
    }
}
