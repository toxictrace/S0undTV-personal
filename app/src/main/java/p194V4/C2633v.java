package p194V4;

import android.support.v4.media.session.AbstractC3307b;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import p414s5.AbstractC7246a;
import p414s5.InterfaceC7247b;
import p414s5.InterfaceC7248c;
import p414s5.InterfaceC7249d;

/* JADX INFO: renamed from: V4.v */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C2633v implements InterfaceC7249d, InterfaceC7248c {

    /* JADX INFO: renamed from: a */
    private final Map f11118a = new HashMap();

    /* JADX INFO: renamed from: b */
    private Queue f11119b = new ArrayDeque();

    /* JADX INFO: renamed from: c */
    private final Executor f11120c;

    C2633v(Executor executor) {
        this.f11120c = executor;
    }

    /* JADX INFO: renamed from: d */
    private synchronized Set m12406d(AbstractC7246a abstractC7246a) {
        throw null;
    }

    @Override // p414s5.InterfaceC7249d
    /* JADX INFO: renamed from: a */
    public synchronized void mo12407a(Class cls, Executor executor, InterfaceC7247b interfaceC7247b) {
        try {
            AbstractC2609E.m12309b(cls);
            AbstractC2609E.m12309b(interfaceC7247b);
            AbstractC2609E.m12309b(executor);
            if (!this.f11118a.containsKey(cls)) {
                this.f11118a.put(cls, new ConcurrentHashMap());
            }
            ((ConcurrentHashMap) this.f11118a.get(cls)).put(interfaceC7247b, executor);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    void m12408c() {
        Queue queue;
        synchronized (this) {
            try {
                queue = this.f11119b;
                if (queue != null) {
                    this.f11119b = null;
                } else {
                    queue = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (queue != null) {
            Iterator it = queue.iterator();
            while (it.hasNext()) {
                AbstractC3307b.m14783a(it.next());
                m12409e(null);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public void m12409e(final AbstractC7246a abstractC7246a) {
        AbstractC2609E.m12309b(abstractC7246a);
        synchronized (this) {
            try {
                Queue queue = this.f11119b;
                if (queue != null) {
                    queue.add(abstractC7246a);
                    return;
                }
                for (final Map.Entry entry : m12406d(abstractC7246a)) {
                    ((Executor) entry.getValue()).execute(new Runnable(entry, abstractC7246a) { // from class: V4.u

                        /* JADX INFO: renamed from: n */
                        public final /* synthetic */ Map.Entry f11117n;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ((InterfaceC7247b) this.f11117n.getKey()).mo11562a(null);
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
