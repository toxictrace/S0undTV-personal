package p019C0;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;
import p010B0.AbstractC0144e0;
import p010B0.C0118I;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: C0.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0239l {

    /* JADX INFO: renamed from: a */
    private final b f873a;

    /* JADX INFO: renamed from: b */
    private final ArrayDeque f874b = new ArrayDeque();

    /* JADX INFO: renamed from: c */
    private final ArrayDeque f875c = new ArrayDeque();

    /* JADX INFO: renamed from: d */
    private final PriorityQueue f876d = new PriorityQueue();

    /* JADX INFO: renamed from: e */
    private int f877e = -1;

    /* JADX INFO: renamed from: f */
    private a f878f;

    /* JADX INFO: renamed from: C0.l$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a implements Comparable {

        /* JADX INFO: renamed from: o */
        public long f880o = -9223372036854775807L;

        /* JADX INFO: renamed from: n */
        public final List f879n = new ArrayList();

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int compareTo(a aVar) {
            return Long.compare(this.f880o, aVar.f880o);
        }

        /* JADX INFO: renamed from: f */
        public void m955f(long j8, C0118I c0118i) {
            AbstractC1315o.m5650d(j8 != -9223372036854775807L);
            AbstractC1315o.m5667u(this.f879n.isEmpty());
            this.f880o = j8;
            this.f879n.add(c0118i);
        }
    }

    /* JADX INFO: renamed from: C0.l$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo956a(long j8, C0118I c0118i);
    }

    public C0239l(b bVar) {
        this.f873a = bVar;
    }

    /* JADX INFO: renamed from: c */
    private C0118I m947c(C0118I c0118i) {
        C0118I c0118i2 = this.f874b.isEmpty() ? new C0118I() : (C0118I) this.f874b.pop();
        c0118i2.m173e0(c0118i.m167b());
        System.arraycopy(c0118i.m175g(), c0118i.m177h(), c0118i2.m175g(), 0, c0118i2.m167b());
        return c0118i2;
    }

    /* JADX INFO: renamed from: e */
    private void m948e(int i8) {
        while (this.f876d.size() > i8) {
            a aVar = (a) AbstractC0144e0.m396i((a) this.f876d.poll());
            for (int i9 = 0; i9 < aVar.f879n.size(); i9++) {
                this.f873a.mo956a(aVar.f880o, (C0118I) aVar.f879n.get(i9));
                this.f874b.push((C0118I) aVar.f879n.get(i9));
            }
            aVar.f879n.clear();
            a aVar2 = this.f878f;
            if (aVar2 != null && aVar2.f880o == aVar.f880o) {
                this.f878f = null;
            }
            this.f875c.push(aVar);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m949a(long j8, C0118I c0118i) {
        int i8;
        if (j8 == -9223372036854775807L || (i8 = this.f877e) == 0 || (i8 != -1 && this.f876d.size() >= this.f877e && j8 < ((a) AbstractC0144e0.m396i((a) this.f876d.peek())).f880o)) {
            this.f873a.mo956a(j8, c0118i);
            return;
        }
        C0118I c0118iM947c = m947c(c0118i);
        a aVar = this.f878f;
        if (aVar != null && j8 == aVar.f880o) {
            aVar.f879n.add(c0118iM947c);
            return;
        }
        a aVar2 = this.f875c.isEmpty() ? new a() : (a) this.f875c.pop();
        aVar2.m955f(j8, c0118iM947c);
        this.f876d.add(aVar2);
        this.f878f = aVar2;
        int i9 = this.f877e;
        if (i9 != -1) {
            m948e(i9);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m950b() {
        this.f876d.clear();
    }

    /* JADX INFO: renamed from: d */
    public void m951d() {
        m948e(0);
    }

    /* JADX INFO: renamed from: f */
    public int m952f() {
        return this.f877e;
    }

    /* JADX INFO: renamed from: g */
    public void m953g(int i8) {
        AbstractC1315o.m5667u(i8 >= 0);
        this.f877e = i8;
        m948e(i8);
    }
}
