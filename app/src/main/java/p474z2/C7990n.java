package p474z2;

import android.graphics.PointF;
import java.util.Collections;
import p093K2.C1387a;
import p093K2.C1389c;

/* JADX INFO: renamed from: z2.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7990n extends AbstractC7977a {

    /* JADX INFO: renamed from: i */
    private final PointF f35392i;

    /* JADX INFO: renamed from: j */
    private final PointF f35393j;

    /* JADX INFO: renamed from: k */
    private final AbstractC7977a f35394k;

    /* JADX INFO: renamed from: l */
    private final AbstractC7977a f35395l;

    /* JADX INFO: renamed from: m */
    protected C1389c f35396m;

    /* JADX INFO: renamed from: n */
    protected C1389c f35397n;

    public C7990n(AbstractC7977a abstractC7977a, AbstractC7977a abstractC7977a2) {
        super(Collections.EMPTY_LIST);
        this.f35392i = new PointF();
        this.f35393j = new PointF();
        this.f35394k = abstractC7977a;
        this.f35395l = abstractC7977a2;
        mo37436n(m37429f());
    }

    @Override // p474z2.AbstractC7977a
    /* JADX INFO: renamed from: n */
    public void mo37436n(float f9) {
        this.f35394k.mo37436n(f9);
        this.f35395l.mo37436n(f9);
        this.f35392i.set(((Float) this.f35394k.mo37430h()).floatValue(), ((Float) this.f35395l.mo37430h()).floatValue());
        for (int i8 = 0; i8 < this.f35350a.size(); i8++) {
            ((AbstractC7977a.b) this.f35350a.get(i8)).mo2248a();
        }
    }

    @Override // p474z2.AbstractC7977a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public PointF mo37430h() {
        return mo37431i(null, 0.0f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p474z2.AbstractC7977a
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public PointF mo37431i(C1387a c1387a, float f9) {
        Float f10;
        C1387a c1387aM37425b;
        C1387a c1387aM37425b2;
        Float f11 = null;
        if (this.f35396m == null || (c1387aM37425b2 = this.f35394k.m37425b()) == null) {
            f10 = null;
        } else {
            Float f12 = c1387aM37425b2.f5785h;
            C1389c c1389c = this.f35396m;
            float f13 = c1387aM37425b2.f5784g;
            f10 = (Float) c1389c.m6331b(f13, f12 == null ? f13 : f12.floatValue(), (Float) c1387aM37425b2.f5779b, (Float) c1387aM37425b2.f5780c, this.f35394k.m37427d(), this.f35394k.m37428e(), this.f35394k.m37429f());
        }
        if (this.f35397n != null && (c1387aM37425b = this.f35395l.m37425b()) != null) {
            Float f14 = c1387aM37425b.f5785h;
            C1389c c1389c2 = this.f35397n;
            float f15 = c1387aM37425b.f5784g;
            f11 = (Float) c1389c2.m6331b(f15, f14 == null ? f15 : f14.floatValue(), (Float) c1387aM37425b.f5779b, (Float) c1387aM37425b.f5780c, this.f35395l.m37427d(), this.f35395l.m37428e(), this.f35395l.m37429f());
        }
        if (f10 == null) {
            this.f35393j.set(this.f35392i.x, 0.0f);
        } else {
            this.f35393j.set(f10.floatValue(), 0.0f);
        }
        if (f11 == null) {
            PointF pointF = this.f35393j;
            pointF.set(pointF.x, this.f35392i.y);
        } else {
            PointF pointF2 = this.f35393j;
            pointF2.set(pointF2.x, f11.floatValue());
        }
        return this.f35393j;
    }

    /* JADX INFO: renamed from: t */
    public void m37474t(C1389c c1389c) {
        C1389c c1389c2 = this.f35396m;
        if (c1389c2 != null) {
            c1389c2.m6332c(null);
        }
        this.f35396m = c1389c;
        if (c1389c != null) {
            c1389c.m6332c(this);
        }
    }

    /* JADX INFO: renamed from: u */
    public void m37475u(C1389c c1389c) {
        C1389c c1389c2 = this.f35397n;
        if (c1389c2 != null) {
            c1389c2.m6332c(null);
        }
        this.f35397n = c1389c;
        if (c1389c != null) {
            c1389c.m6332c(this);
        }
    }
}
