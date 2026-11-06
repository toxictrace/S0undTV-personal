package p010B0;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import p086J4.AbstractC1315o;
import p463y0.C7887v;

/* JADX INFO: renamed from: B0.t */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0171t {

    /* JADX INFO: renamed from: a */
    private final InterfaceC0149h f575a;

    /* JADX INFO: renamed from: b */
    private final Thread f576b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC0167q f577c;

    /* JADX INFO: renamed from: d */
    private final b f578d;

    /* JADX INFO: renamed from: e */
    private final CopyOnWriteArraySet f579e;

    /* JADX INFO: renamed from: f */
    private final ArrayDeque f580f;

    /* JADX INFO: renamed from: g */
    private final ArrayDeque f581g;

    /* JADX INFO: renamed from: h */
    private final Object f582h;

    /* JADX INFO: renamed from: i */
    private boolean f583i;

    /* JADX INFO: renamed from: j */
    private boolean f584j;

    /* JADX INFO: renamed from: B0.t$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo600a(Object obj);
    }

    /* JADX INFO: renamed from: B0.t$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo601a(Object obj, C7887v c7887v);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B0.t$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class c {

        /* JADX INFO: renamed from: a */
        public final Object f585a;

        /* JADX INFO: renamed from: b */
        private C7887v.b f586b = new C7887v.b();

        /* JADX INFO: renamed from: c */
        private boolean f587c;

        /* JADX INFO: renamed from: d */
        private boolean f588d;

        public c(Object obj) {
            this.f585a = obj;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public void m603d(b bVar) {
            this.f588d = true;
            if (bVar == null || !this.f587c) {
                return;
            }
            this.f587c = false;
            bVar.mo601a(this.f585a, this.f586b.m37033e());
        }

        /* JADX INFO: renamed from: b */
        public void m604b(int i8, a aVar) {
            if (this.f588d) {
                return;
            }
            if (i8 != -1) {
                this.f586b.m37029a(i8);
            }
            this.f587c = true;
            aVar.mo600a(this.f585a);
        }

        /* JADX INFO: renamed from: c */
        public void m605c(b bVar) {
            if (this.f588d || !this.f587c) {
                return;
            }
            C7887v c7887vM37033e = this.f586b.m37033e();
            this.f586b = new C7887v.b();
            this.f587c = false;
            bVar.mo601a(this.f585a, c7887vM37033e);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || c.class != obj.getClass()) {
                return false;
            }
            return this.f585a.equals(((c) obj).f585a);
        }

        public int hashCode() {
            return this.f585a.hashCode();
        }
    }

    public C0171t(Looper looper) {
        this(looper.getThread());
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m587a(CopyOnWriteArraySet copyOnWriteArraySet, int i8, a aVar) {
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((c) it.next()).m604b(i8, aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public boolean m589f(Message message) {
        b bVar = (b) AbstractC1315o.m5662p(this.f578d);
        Iterator it = this.f579e.iterator();
        while (it.hasNext()) {
            ((c) it.next()).m605c(bVar);
            if (((InterfaceC0167q) AbstractC1315o.m5662p(this.f577c)).mo256e(1)) {
                break;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: m */
    private void m590m() {
        if (this.f584j) {
            AbstractC1315o.m5667u(m594g());
        }
    }

    /* JADX INFO: renamed from: c */
    public void m591c(Object obj) {
        AbstractC1315o.m5662p(obj);
        synchronized (this.f582h) {
            try {
                if (this.f583i) {
                    return;
                }
                this.f579e.add(new c(obj));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public C0171t m592d(Looper looper, InterfaceC0149h interfaceC0149h, b bVar) {
        AbstractC1315o.m5667u(interfaceC0149h != null || bVar == null);
        return new C0171t(this.f579e, looper, looper.getThread(), interfaceC0149h, bVar, this.f584j);
    }

    /* JADX INFO: renamed from: e */
    public void m593e() {
        m590m();
        if (this.f581g.isEmpty()) {
            return;
        }
        if (this.f578d != null && !((InterfaceC0167q) AbstractC1315o.m5662p(this.f577c)).mo256e(1)) {
            InterfaceC0167q interfaceC0167q = this.f577c;
            interfaceC0167q.mo260i(interfaceC0167q.mo255d(1));
        }
        boolean zIsEmpty = this.f580f.isEmpty();
        this.f580f.addAll(this.f581g);
        this.f581g.clear();
        if (zIsEmpty) {
            while (!this.f580f.isEmpty()) {
                ((Runnable) this.f580f.peekFirst()).run();
                this.f580f.removeFirst();
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public boolean m594g() {
        return Thread.currentThread() == this.f576b;
    }

    /* JADX INFO: renamed from: h */
    public void m595h(final int i8, final a aVar) {
        m590m();
        final CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet(this.f579e);
        this.f581g.add(new Runnable() { // from class: B0.s
            @Override // java.lang.Runnable
            public final void run() {
                C0171t.m587a(copyOnWriteArraySet, i8, aVar);
            }
        });
    }

    /* JADX INFO: renamed from: i */
    public void m596i() {
        m590m();
        synchronized (this.f582h) {
            this.f583i = true;
        }
        Iterator it = this.f579e.iterator();
        while (it.hasNext()) {
            ((c) it.next()).m603d(this.f578d);
        }
        this.f579e.clear();
    }

    /* JADX INFO: renamed from: j */
    public void m597j(Object obj) {
        m590m();
        for (c cVar : this.f579e) {
            if (cVar.f585a.equals(obj)) {
                cVar.m603d(this.f578d);
                this.f579e.remove(cVar);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public void m598k(int i8, a aVar) {
        m595h(i8, aVar);
        m593e();
    }

    /* JADX INFO: renamed from: l */
    public void m599l(a aVar) {
        m598k(-1, aVar);
    }

    public C0171t(Thread thread) {
        this(new CopyOnWriteArraySet(), null, thread, null, null, true);
    }

    public C0171t(Looper looper, InterfaceC0149h interfaceC0149h, b bVar) {
        this(new CopyOnWriteArraySet(), looper, looper.getThread(), interfaceC0149h, bVar, true);
    }

    private C0171t(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, Thread thread, InterfaceC0149h interfaceC0149h, b bVar, boolean z8) {
        this.f575a = interfaceC0149h;
        this.f576b = thread;
        this.f579e = copyOnWriteArraySet;
        this.f578d = bVar;
        this.f582h = new Object();
        this.f580f = new ArrayDeque();
        this.f581g = new ArrayDeque();
        if (looper != null && interfaceC0149h != null && bVar != null) {
            this.f577c = interfaceC0149h.mo247e(looper, new Handler.Callback() { // from class: B0.r
                @Override // android.os.Handler.Callback
                public final boolean handleMessage(Message message) {
                    return this.f571n.m589f(message);
                }
            });
        } else {
            this.f577c = null;
        }
        this.f584j = z8;
    }
}
