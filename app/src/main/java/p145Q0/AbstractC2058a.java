package p145Q0;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashSet;
import p028D0.InterfaceC0279A;
import p064H0.C0767G1;
import p082J0.InterfaceC1226v;
import p086J4.AbstractC1315o;
import p181U0.InterfaceC2509d;
import p463y0.AbstractC7856N;
import p463y0.C7843A;

/* JADX INFO: renamed from: Q0.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2058a implements InterfaceC2039G {

    /* JADX INFO: renamed from: a */
    private final ArrayList f8760a = new ArrayList(1);

    /* JADX INFO: renamed from: b */
    private final HashSet f8761b = new HashSet(1);

    /* JADX INFO: renamed from: c */
    private final InterfaceC2047O.a f8762c = new InterfaceC2047O.a();

    /* JADX INFO: renamed from: d */
    private final InterfaceC1226v.a f8763d = new InterfaceC1226v.a();

    /* JADX INFO: renamed from: e */
    private Looper f8764e;

    /* JADX INFO: renamed from: f */
    private AbstractC7856N f8765f;

    /* JADX INFO: renamed from: g */
    private C0767G1 f8766g;

    /* JADX INFO: renamed from: h */
    private InterfaceC2509d f8767h;

    /* JADX INFO: renamed from: A */
    protected abstract void mo9725A(InterfaceC0279A interfaceC0279A);

    /* JADX INFO: renamed from: B */
    protected final void m9820B(AbstractC7856N abstractC7856N) {
        this.f8765f = abstractC7856N;
        ArrayList arrayList = this.f8760a;
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            ((InterfaceC2039G.c) obj).mo9688a(this, abstractC7856N);
        }
    }

    /* JADX INFO: renamed from: C */
    protected abstract void mo9626C();

    @Override // p145Q0.InterfaceC2039G
    /* JADX INFO: renamed from: b */
    public final void mo9666b(InterfaceC1226v interfaceC1226v) {
        this.f8763d.m5406n(interfaceC1226v);
    }

    @Override // p145Q0.InterfaceC2039G
    /* JADX INFO: renamed from: d */
    public final void mo9667d(Handler handler, InterfaceC2047O interfaceC2047O) {
        AbstractC1315o.m5662p(handler);
        AbstractC1315o.m5662p(interfaceC2047O);
        this.f8762c.m9697h(handler, interfaceC2047O);
    }

    @Override // p145Q0.InterfaceC2039G
    /* JADX INFO: renamed from: e */
    public final void mo9668e(Handler handler, InterfaceC1226v interfaceC1226v) {
        AbstractC1315o.m5662p(handler);
        AbstractC1315o.m5662p(interfaceC1226v);
        this.f8763d.m5399g(handler, interfaceC1226v);
    }

    @Override // p145Q0.InterfaceC2039G
    /* JADX INFO: renamed from: f */
    public final void mo9669f(InterfaceC2039G.c cVar) {
        this.f8760a.remove(cVar);
        if (!this.f8760a.isEmpty()) {
            mo9671h(cVar);
            return;
        }
        this.f8764e = null;
        this.f8765f = null;
        this.f8766g = null;
        this.f8761b.clear();
        mo9626C();
    }

    @Override // p145Q0.InterfaceC2039G
    /* JADX INFO: renamed from: h */
    public final void mo9671h(InterfaceC2039G.c cVar) {
        boolean zIsEmpty = this.f8761b.isEmpty();
        this.f8761b.remove(cVar);
        if (zIsEmpty || !this.f8761b.isEmpty()) {
            return;
        }
        mo9825v();
    }

    @Override // p145Q0.InterfaceC2039G
    /* JADX INFO: renamed from: j */
    public final void mo9672j(InterfaceC2047O interfaceC2047O) {
        this.f8762c.m9713x(interfaceC2047O);
    }

    @Override // p145Q0.InterfaceC2039G
    /* JADX INFO: renamed from: l */
    public /* synthetic */ boolean mo9674l() {
        return AbstractC2037E.m9660b(this);
    }

    @Override // p145Q0.InterfaceC2039G
    /* JADX INFO: renamed from: m */
    public /* synthetic */ AbstractC7856N mo9675m() {
        return AbstractC2037E.m9659a(this);
    }

    @Override // p145Q0.InterfaceC2039G
    /* JADX INFO: renamed from: o */
    public /* synthetic */ void mo9634o(C7843A c7843a) {
        AbstractC2037E.m9661c(this, c7843a);
    }

    @Override // p145Q0.InterfaceC2039G
    /* JADX INFO: renamed from: p */
    public final void mo9676p(InterfaceC2039G.c cVar) {
        AbstractC1315o.m5662p(this.f8764e);
        boolean zIsEmpty = this.f8761b.isEmpty();
        this.f8761b.add(cVar);
        if (zIsEmpty) {
            mo9826w();
        }
    }

    @Override // p145Q0.InterfaceC2039G
    /* JADX INFO: renamed from: q */
    public final void mo9677q(InterfaceC2039G.c cVar, C0767G1 c0767g1, InterfaceC2509d interfaceC2509d) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.f8764e;
        AbstractC1315o.m5650d(looper == null || looper == looperMyLooper);
        this.f8766g = c0767g1;
        this.f8767h = interfaceC2509d;
        AbstractC7856N abstractC7856N = this.f8765f;
        this.f8760a.add(cVar);
        if (this.f8764e == null) {
            this.f8764e = looperMyLooper;
            this.f8761b.add(cVar);
            mo9725A(interfaceC2509d.mo11968e());
        } else if (abstractC7856N != null) {
            mo9676p(cVar);
            cVar.mo9688a(this, abstractC7856N);
        }
    }

    /* JADX INFO: renamed from: r */
    protected final InterfaceC1226v.a m9821r(int i8, InterfaceC2039G.b bVar) {
        return this.f8763d.m5407o(i8, bVar);
    }

    /* JADX INFO: renamed from: s */
    protected final InterfaceC1226v.a m9822s(InterfaceC2039G.b bVar) {
        return this.f8763d.m5407o(0, bVar);
    }

    /* JADX INFO: renamed from: t */
    protected final InterfaceC2047O.a m9823t(int i8, InterfaceC2039G.b bVar) {
        return this.f8762c.m9696A(i8, bVar);
    }

    /* JADX INFO: renamed from: u */
    protected final InterfaceC2047O.a m9824u(InterfaceC2039G.b bVar) {
        return this.f8762c.m9696A(0, bVar);
    }

    /* JADX INFO: renamed from: x */
    protected final InterfaceC2509d m9827x() {
        return (InterfaceC2509d) AbstractC1315o.m5662p(this.f8767h);
    }

    /* JADX INFO: renamed from: y */
    protected final C0767G1 m9828y() {
        return (C0767G1) AbstractC1315o.m5662p(this.f8766g);
    }

    /* JADX INFO: renamed from: z */
    protected final boolean m9829z() {
        return !this.f8761b.isEmpty();
    }

    /* JADX INFO: renamed from: v */
    protected void mo9825v() {
    }

    /* JADX INFO: renamed from: w */
    protected void mo9826w() {
    }
}
