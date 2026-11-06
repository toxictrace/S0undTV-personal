package p465y2;

import java.util.ArrayList;
import java.util.List;
import p039E2.C0394t;
import p048F2.AbstractC0474b;
import p474z2.AbstractC7977a;
import p474z2.C7980d;

/* JADX INFO: renamed from: y2.u */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7913u implements InterfaceC7895c, AbstractC7977a.b {

    /* JADX INFO: renamed from: a */
    private final String f35157a;

    /* JADX INFO: renamed from: b */
    private final boolean f35158b;

    /* JADX INFO: renamed from: c */
    private final List f35159c = new ArrayList();

    /* JADX INFO: renamed from: d */
    private final C0394t.a f35160d;

    /* JADX INFO: renamed from: e */
    private final AbstractC7977a f35161e;

    /* JADX INFO: renamed from: f */
    private final AbstractC7977a f35162f;

    /* JADX INFO: renamed from: g */
    private final AbstractC7977a f35163g;

    public C7913u(AbstractC0474b abstractC0474b, C0394t c0394t) {
        this.f35157a = c0394t.m1774c();
        this.f35158b = c0394t.m1778g();
        this.f35160d = c0394t.m1777f();
        C7980d c7980dMo1297a = c0394t.m1776e().mo1297a();
        this.f35161e = c7980dMo1297a;
        C7980d c7980dMo1297a2 = c0394t.m1773b().mo1297a();
        this.f35162f = c7980dMo1297a2;
        C7980d c7980dMo1297a3 = c0394t.m1775d().mo1297a();
        this.f35163g = c7980dMo1297a3;
        abstractC0474b.m2280k(c7980dMo1297a);
        abstractC0474b.m2280k(c7980dMo1297a2);
        abstractC0474b.m2280k(c7980dMo1297a3);
        c7980dMo1297a.m37424a(this);
        c7980dMo1297a2.m37424a(this);
        c7980dMo1297a3.m37424a(this);
    }

    @Override // p474z2.AbstractC7977a.b
    /* JADX INFO: renamed from: a */
    public void mo2248a() {
        for (int i8 = 0; i8 < this.f35159c.size(); i8++) {
            ((AbstractC7977a.b) this.f35159c.get(i8)).mo2248a();
        }
    }

    /* JADX INFO: renamed from: e */
    void m37191e(AbstractC7977a.b bVar) {
        this.f35159c.add(bVar);
    }

    /* JADX INFO: renamed from: g */
    public AbstractC7977a m37192g() {
        return this.f35162f;
    }

    /* JADX INFO: renamed from: j */
    public AbstractC7977a m37193j() {
        return this.f35163g;
    }

    /* JADX INFO: renamed from: k */
    public AbstractC7977a m37194k() {
        return this.f35161e;
    }

    /* JADX INFO: renamed from: l */
    C0394t.a m37195l() {
        return this.f35160d;
    }

    /* JADX INFO: renamed from: m */
    public boolean m37196m() {
        return this.f35158b;
    }

    @Override // p465y2.InterfaceC7895c
    /* JADX INFO: renamed from: c */
    public void mo2277c(List list, List list2) {
    }
}
