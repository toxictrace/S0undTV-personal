package p089J7;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p098K7.AbstractC1492m;
import p134O7.C1820m;
import p169S6.AbstractC2370p;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: J7.q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1359q {

    /* JADX INFO: renamed from: c */
    private Runnable f5642c;

    /* JADX INFO: renamed from: d */
    private ExecutorService f5643d;

    /* JADX INFO: renamed from: a */
    private int f5640a = 64;

    /* JADX INFO: renamed from: b */
    private int f5641b = 5;

    /* JADX INFO: renamed from: e */
    private final ArrayDeque f5644e = new ArrayDeque();

    /* JADX INFO: renamed from: f */
    private final ArrayDeque f5645f = new ArrayDeque();

    /* JADX INFO: renamed from: g */
    private final ArrayDeque f5646g = new ArrayDeque();

    /* JADX INFO: renamed from: J7.q$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final List f5647a;

        /* JADX INFO: renamed from: b */
        private final Runnable f5648b;

        public a(List list, Runnable runnable) {
            AbstractC6232n.m31003e(list, "callsToExecute");
            this.f5647a = list;
            this.f5648b = runnable;
        }

        /* JADX INFO: renamed from: a */
        public final List m6114a() {
            return this.f5647a;
        }

        /* JADX INFO: renamed from: b */
        public final Runnable m6115b() {
            return this.f5648b;
        }
    }

    /* JADX INFO: renamed from: d */
    private final C1820m.a m6106d(String str) {
        Iterator it = this.f5645f.iterator();
        AbstractC6232n.m31002d(it, "iterator(...)");
        while (it.hasNext()) {
            C1820m.a aVar = (C1820m.a) it.next();
            if (AbstractC6232n.m30999a(aVar.m8763f(), str)) {
                return aVar;
            }
        }
        Iterator it2 = this.f5644e.iterator();
        AbstractC6232n.m31002d(it2, "iterator(...)");
        while (it2.hasNext()) {
            C1820m.a aVar2 = (C1820m.a) it2.next();
            if (AbstractC6232n.m30999a(aVar2.m8763f(), str)) {
                return aVar2;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    private final void m6107g(C1820m.a aVar, C1820m c1820m, C1820m.a aVar2) {
        a aVar3;
        C1820m.a aVarM6106d;
        AbstractC1492m.m6950e(this);
        boolean zIsShutdown = m6111c().isShutdown();
        synchronized (this) {
            if (c1820m != null) {
                try {
                    if (!this.f5646g.remove(c1820m)) {
                        throw new IllegalStateException("Call wasn't in-flight!");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (aVar2 != null) {
                aVar2.m8762e().decrementAndGet();
                if (!this.f5645f.remove(aVar2)) {
                    throw new IllegalStateException("Call wasn't in-flight!");
                }
            }
            if (aVar != null) {
                this.f5644e.add(aVar);
                if (!aVar.m8761d().m8750p() && (aVarM6106d = m6106d(aVar.m8763f())) != null) {
                    aVar.m8764g(aVarM6106d);
                }
            }
            Runnable runnable = (!(c1820m == null && aVar2 == null) && (zIsShutdown || this.f5645f.isEmpty()) && this.f5646g.isEmpty()) ? this.f5642c : null;
            if (zIsShutdown) {
                List listK0 = AbstractC2370p.m11089k0(this.f5644e);
                this.f5644e.clear();
                aVar3 = new a(listK0, runnable);
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = this.f5644e.iterator();
                AbstractC6232n.m31002d(it, "iterator(...)");
                while (it.hasNext()) {
                    C1820m.a aVar4 = (C1820m.a) it.next();
                    if (this.f5645f.size() >= this.f5640a) {
                        break;
                    }
                    if (aVar4.m8762e().get() < this.f5641b) {
                        it.remove();
                        aVar4.m8762e().incrementAndGet();
                        AbstractC6232n.m31000b(aVar4);
                        arrayList.add(aVar4);
                        this.f5645f.add(aVar4);
                    }
                }
                aVar3 = new a(arrayList, runnable);
            }
        }
        int size = aVar3.m6114a().size();
        boolean z8 = true;
        for (int i8 = 0; i8 < size; i8++) {
            C1820m.a aVar5 = (C1820m.a) aVar3.m6114a().get(i8);
            if (aVar5 == aVar) {
                z8 = false;
            } else {
                aVar5.m8761d().m8749o().m6145m(aVar5.m8761d(), this);
            }
            if (zIsShutdown) {
                C1820m.a.m8758c(aVar5, null, 1, null);
            } else {
                aVar5.m8759a(m6111c());
            }
        }
        if (z8 && aVar != null) {
            aVar.m8761d().m8749o().m6146n(aVar.m8761d(), this);
        }
        Runnable runnableM6115b = aVar3.m6115b();
        if (runnableM6115b != null) {
            runnableM6115b.run();
        }
    }

    /* JADX INFO: renamed from: h */
    static /* synthetic */ void m6108h(C1359q c1359q, C1820m.a aVar, C1820m c1820m, C1820m.a aVar2, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            aVar = null;
        }
        if ((i8 & 2) != 0) {
            c1820m = null;
        }
        if ((i8 & 4) != 0) {
            aVar2 = null;
        }
        c1359q.m6107g(aVar, c1820m, aVar2);
    }

    /* JADX INFO: renamed from: a */
    public final void m6109a(C1820m.a aVar) {
        AbstractC6232n.m31003e(aVar, "call");
        m6108h(this, aVar, null, null, 6, null);
    }

    /* JADX INFO: renamed from: b */
    public final synchronized boolean m6110b(C1820m c1820m) {
        AbstractC6232n.m31003e(c1820m, "call");
        return this.f5646g.add(c1820m);
    }

    /* JADX INFO: renamed from: c */
    public final synchronized ExecutorService m6111c() {
        ExecutorService executorService;
        try {
            if (this.f5643d == null) {
                this.f5643d = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), AbstractC1492m.m6962q(AbstractC1492m.f6150c + " Dispatcher", false));
            }
            executorService = this.f5643d;
            AbstractC6232n.m31000b(executorService);
        } catch (Throwable th) {
            throw th;
        }
        return executorService;
    }

    /* JADX INFO: renamed from: e */
    public final void m6112e(C1820m.a aVar) {
        AbstractC6232n.m31003e(aVar, "call");
        m6108h(this, null, null, aVar, 3, null);
    }

    /* JADX INFO: renamed from: f */
    public final void m6113f(C1820m c1820m) {
        AbstractC6232n.m31003e(c1820m, "call");
        m6108h(this, null, c1820m, null, 5, null);
    }
}
