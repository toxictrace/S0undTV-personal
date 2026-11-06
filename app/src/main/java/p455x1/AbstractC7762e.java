package p455x1;

import java.util.ArrayDeque;
import p010B0.AbstractC0144e0;
import p046F0.AbstractC0460j;
import p086J4.AbstractC1315o;
import p446w1.AbstractC7676q;
import p446w1.C7675p;
import p446w1.InterfaceC7670k;
import p446w1.InterfaceC7671l;

/* JADX INFO: renamed from: x1.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC7762e implements InterfaceC7671l {

    /* JADX INFO: renamed from: a */
    private final ArrayDeque f33648a = new ArrayDeque();

    /* JADX INFO: renamed from: b */
    private final ArrayDeque f33649b;

    /* JADX INFO: renamed from: c */
    private final ArrayDeque f33650c;

    /* JADX INFO: renamed from: d */
    private b f33651d;

    /* JADX INFO: renamed from: e */
    private long f33652e;

    /* JADX INFO: renamed from: f */
    private long f33653f;

    /* JADX INFO: renamed from: g */
    private long f33654g;

    /* JADX INFO: renamed from: x1.e$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b extends C7675p implements Comparable {

        /* JADX INFO: renamed from: x */
        private long f33655x;

        private b() {
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            if (m2114p() != bVar.m2114p()) {
                return m2114p() ? 1 : -1;
            }
            long j8 = this.f1843s - bVar.f1843s;
            if (j8 == 0) {
                j8 = this.f33655x - bVar.f33655x;
                if (j8 == 0) {
                    return 0;
                }
            }
            return j8 > 0 ? 1 : -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x1.e$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class c extends AbstractC7676q {

        /* JADX INFO: renamed from: t */
        private AbstractC0460j.a f33656t;

        public c(AbstractC0460j.a aVar) {
            this.f33656t = aVar;
        }

        @Override // p046F0.AbstractC0460j
        /* JADX INFO: renamed from: v */
        public final void mo2139v() {
            this.f33656t.mo2140a(this);
        }
    }

    public AbstractC7762e() {
        for (int i8 = 0; i8 < 10; i8++) {
            this.f33648a.add(new b());
        }
        this.f33649b = new ArrayDeque();
        for (int i9 = 0; i9 < 2; i9++) {
            this.f33649b.add(new c(new AbstractC0460j.a() { // from class: x1.d
                @Override // p046F0.AbstractC0460j.a
                /* JADX INFO: renamed from: a */
                public final void mo2140a(AbstractC0460j abstractC0460j) {
                    this.f33647a.m36026q((AbstractC7762e.c) abstractC0460j);
                }
            }));
        }
        this.f33650c = new ArrayDeque();
        this.f33654g = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: p */
    private void m36023p(b bVar) {
        bVar.mo2111m();
        this.f33648a.add(bVar);
    }

    @Override // p446w1.InterfaceC7671l
    /* JADX INFO: renamed from: a */
    public void mo35343a(long j8) {
        this.f33652e = j8;
    }

    @Override // p046F0.InterfaceC0457g
    /* JADX INFO: renamed from: d */
    public final void mo2130d(long j8) {
        this.f33654g = j8;
    }

    @Override // p046F0.InterfaceC0457g
    public void flush() {
        this.f33653f = 0L;
        this.f33652e = 0L;
        while (!this.f33650c.isEmpty()) {
            m36023p((b) AbstractC0144e0.m396i((b) this.f33650c.poll()));
        }
        b bVar = this.f33651d;
        if (bVar != null) {
            m36023p(bVar);
            this.f33651d = null;
        }
    }

    /* JADX INFO: renamed from: h */
    protected abstract InterfaceC7670k mo35964h();

    /* JADX INFO: renamed from: i */
    protected abstract void mo35965i(C7675p c7675p);

    @Override // p046F0.InterfaceC0457g
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public C7675p mo2131f() {
        AbstractC1315o.m5667u(this.f33651d == null);
        if (this.f33648a.isEmpty()) {
            return null;
        }
        b bVar = (b) this.f33648a.pollFirst();
        this.f33651d = bVar;
        return bVar;
    }

    @Override // p046F0.InterfaceC0457g
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public AbstractC7676q mo2129c() {
        if (this.f33649b.isEmpty()) {
            return null;
        }
        while (!this.f33650c.isEmpty() && ((b) AbstractC0144e0.m396i((b) this.f33650c.peek())).f1843s <= this.f33652e) {
            b bVar = (b) AbstractC0144e0.m396i((b) this.f33650c.poll());
            if (bVar.m2114p()) {
                AbstractC7676q abstractC7676q = (AbstractC7676q) AbstractC0144e0.m396i((AbstractC7676q) this.f33649b.pollFirst());
                abstractC7676q.m2110k(4);
                m36023p(bVar);
                return abstractC7676q;
            }
            mo35965i(bVar);
            if (mo35968n()) {
                InterfaceC7670k interfaceC7670kMo35964h = mo35964h();
                AbstractC7676q abstractC7676q2 = (AbstractC7676q) AbstractC0144e0.m396i((AbstractC7676q) this.f33649b.pollFirst());
                abstractC7676q2.m35354w(bVar.f1843s, interfaceC7670kMo35964h, Long.MAX_VALUE);
                m36023p(bVar);
                return abstractC7676q2;
            }
            m36023p(bVar);
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    protected final AbstractC7676q m36024l() {
        return (AbstractC7676q) this.f33649b.pollFirst();
    }

    /* JADX INFO: renamed from: m */
    protected final long m36025m() {
        return this.f33652e;
    }

    /* JADX INFO: renamed from: n */
    protected abstract boolean mo35968n();

    /* JADX WARN: Code duplicated, block: B:15:0x002d  */
    @Override // p046F0.InterfaceC0457g
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public void mo2132g(C7675p c7675p) {
        AbstractC1315o.m5650d(c7675p == this.f33651d);
        b bVar = (b) c7675p;
        if (bVar.m2114p()) {
            long j8 = this.f33653f;
            this.f33653f = 1 + j8;
            bVar.f33655x = j8;
            this.f33650c.add(bVar);
        } else {
            long j9 = bVar.f1843s;
            if (j9 != Long.MIN_VALUE) {
                long j10 = this.f33654g;
                if (j10 == -9223372036854775807L || j9 >= j10) {
                    long j11 = this.f33653f;
                    this.f33653f = 1 + j11;
                    bVar.f33655x = j11;
                    this.f33650c.add(bVar);
                } else {
                    m36023p(bVar);
                }
            } else {
                long j12 = this.f33653f;
                this.f33653f = 1 + j12;
                bVar.f33655x = j12;
                this.f33650c.add(bVar);
            }
        }
        this.f33651d = null;
    }

    /* JADX INFO: renamed from: q */
    protected void m36026q(AbstractC7676q abstractC7676q) {
        abstractC7676q.mo2111m();
        this.f33649b.add(abstractC7676q);
    }

    @Override // p046F0.InterfaceC0457g
    /* JADX INFO: renamed from: b */
    public void mo2128b() {
    }
}
