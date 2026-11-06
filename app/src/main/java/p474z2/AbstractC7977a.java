package p474z2;

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.List;
import p093K2.C1387a;
import p093K2.C1389c;
import p447w2.AbstractC7694e;

/* JADX INFO: renamed from: z2.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7977a {

    /* JADX INFO: renamed from: c */
    private final d f35352c;

    /* JADX INFO: renamed from: e */
    protected C1389c f35354e;

    /* JADX INFO: renamed from: a */
    final List f35350a = new ArrayList(1);

    /* JADX INFO: renamed from: b */
    private boolean f35351b = false;

    /* JADX INFO: renamed from: d */
    protected float f35353d = 0.0f;

    /* JADX INFO: renamed from: f */
    private Object f35355f = null;

    /* JADX INFO: renamed from: g */
    private float f35356g = -1.0f;

    /* JADX INFO: renamed from: h */
    private float f35357h = -1.0f;

    /* JADX INFO: renamed from: z2.a$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo2248a();
    }

    /* JADX INFO: renamed from: z2.a$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class c implements d {
        private c() {
        }

        @Override // p474z2.AbstractC7977a.d
        /* JADX INFO: renamed from: a */
        public boolean mo37439a(float f9) {
            throw new IllegalStateException("not implemented");
        }

        @Override // p474z2.AbstractC7977a.d
        /* JADX INFO: renamed from: b */
        public C1387a mo37440b() {
            throw new IllegalStateException("not implemented");
        }

        @Override // p474z2.AbstractC7977a.d
        /* JADX INFO: renamed from: c */
        public boolean mo37441c(float f9) {
            return false;
        }

        @Override // p474z2.AbstractC7977a.d
        /* JADX INFO: renamed from: d */
        public float mo37442d() {
            return 1.0f;
        }

        @Override // p474z2.AbstractC7977a.d
        /* JADX INFO: renamed from: e */
        public float mo37443e() {
            return 0.0f;
        }

        @Override // p474z2.AbstractC7977a.d
        public boolean isEmpty() {
            return true;
        }
    }

    /* JADX INFO: renamed from: z2.a$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private interface d {
        /* JADX INFO: renamed from: a */
        boolean mo37439a(float f9);

        /* JADX INFO: renamed from: b */
        C1387a mo37440b();

        /* JADX INFO: renamed from: c */
        boolean mo37441c(float f9);

        /* JADX INFO: renamed from: d */
        float mo37442d();

        /* JADX INFO: renamed from: e */
        float mo37443e();

        boolean isEmpty();
    }

    /* JADX INFO: renamed from: z2.a$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class e implements d {

        /* JADX INFO: renamed from: a */
        private final List f35358a;

        /* JADX INFO: renamed from: c */
        private C1387a f35360c = null;

        /* JADX INFO: renamed from: d */
        private float f35361d = -1.0f;

        /* JADX INFO: renamed from: b */
        private C1387a f35359b = m37444f(0.0f);

        e(List list) {
            this.f35358a = list;
        }

        /* JADX INFO: renamed from: f */
        private C1387a m37444f(float f9) {
            List list = this.f35358a;
            C1387a c1387a = (C1387a) list.get(list.size() - 1);
            if (f9 >= c1387a.m6318f()) {
                return c1387a;
            }
            for (int size = this.f35358a.size() - 2; size >= 1; size--) {
                C1387a c1387a2 = (C1387a) this.f35358a.get(size);
                if (this.f35359b != c1387a2 && c1387a2.m6313a(f9)) {
                    return c1387a2;
                }
            }
            return (C1387a) this.f35358a.get(0);
        }

        @Override // p474z2.AbstractC7977a.d
        /* JADX INFO: renamed from: a */
        public boolean mo37439a(float f9) {
            C1387a c1387a = this.f35360c;
            C1387a c1387a2 = this.f35359b;
            if (c1387a == c1387a2 && this.f35361d == f9) {
                return true;
            }
            this.f35360c = c1387a2;
            this.f35361d = f9;
            return false;
        }

        @Override // p474z2.AbstractC7977a.d
        /* JADX INFO: renamed from: b */
        public C1387a mo37440b() {
            return this.f35359b;
        }

        @Override // p474z2.AbstractC7977a.d
        /* JADX INFO: renamed from: c */
        public boolean mo37441c(float f9) {
            if (this.f35359b.m6313a(f9)) {
                return !this.f35359b.m6321i();
            }
            this.f35359b = m37444f(f9);
            return true;
        }

        @Override // p474z2.AbstractC7977a.d
        /* JADX INFO: renamed from: d */
        public float mo37442d() {
            List list = this.f35358a;
            return ((C1387a) list.get(list.size() - 1)).m6315c();
        }

        @Override // p474z2.AbstractC7977a.d
        /* JADX INFO: renamed from: e */
        public float mo37443e() {
            return ((C1387a) this.f35358a.get(0)).m6318f();
        }

        @Override // p474z2.AbstractC7977a.d
        public boolean isEmpty() {
            return false;
        }
    }

    /* JADX INFO: renamed from: z2.a$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class f implements d {

        /* JADX INFO: renamed from: a */
        private final C1387a f35362a;

        /* JADX INFO: renamed from: b */
        private float f35363b = -1.0f;

        f(List list) {
            this.f35362a = (C1387a) list.get(0);
        }

        @Override // p474z2.AbstractC7977a.d
        /* JADX INFO: renamed from: a */
        public boolean mo37439a(float f9) {
            if (this.f35363b == f9) {
                return true;
            }
            this.f35363b = f9;
            return false;
        }

        @Override // p474z2.AbstractC7977a.d
        /* JADX INFO: renamed from: b */
        public C1387a mo37440b() {
            return this.f35362a;
        }

        @Override // p474z2.AbstractC7977a.d
        /* JADX INFO: renamed from: c */
        public boolean mo37441c(float f9) {
            return !this.f35362a.m6321i();
        }

        @Override // p474z2.AbstractC7977a.d
        /* JADX INFO: renamed from: d */
        public float mo37442d() {
            return this.f35362a.m6315c();
        }

        @Override // p474z2.AbstractC7977a.d
        /* JADX INFO: renamed from: e */
        public float mo37443e() {
            return this.f35362a.m6318f();
        }

        @Override // p474z2.AbstractC7977a.d
        public boolean isEmpty() {
            return false;
        }
    }

    AbstractC7977a(List list) {
        this.f35352c = m37423q(list);
    }

    /* JADX INFO: renamed from: g */
    private float m37422g() {
        if (this.f35356g == -1.0f) {
            this.f35356g = this.f35352c.mo37443e();
        }
        return this.f35356g;
    }

    /* JADX INFO: renamed from: q */
    private static d m37423q(List list) {
        if (list.isEmpty()) {
            return new c();
        }
        return list.size() == 1 ? new f(list) : new e(list);
    }

    /* JADX INFO: renamed from: a */
    public void m37424a(b bVar) {
        this.f35350a.add(bVar);
    }

    /* JADX INFO: renamed from: b */
    protected C1387a m37425b() {
        if (AbstractC7694e.m35377h()) {
            AbstractC7694e.m35371b("BaseKeyframeAnimation#getCurrentKeyframe");
        }
        C1387a c1387aMo37440b = this.f35352c.mo37440b();
        if (AbstractC7694e.m35377h()) {
            AbstractC7694e.m35372c("BaseKeyframeAnimation#getCurrentKeyframe");
        }
        return c1387aMo37440b;
    }

    /* JADX INFO: renamed from: c */
    float mo37426c() {
        if (this.f35357h == -1.0f) {
            this.f35357h = this.f35352c.mo37442d();
        }
        return this.f35357h;
    }

    /* JADX INFO: renamed from: d */
    protected float m37427d() {
        Interpolator interpolator;
        C1387a c1387aM37425b = m37425b();
        if (c1387aM37425b == null || c1387aM37425b.m6321i() || (interpolator = c1387aM37425b.f5781d) == null) {
            return 0.0f;
        }
        return interpolator.getInterpolation(m37428e());
    }

    /* JADX INFO: renamed from: e */
    float m37428e() {
        if (this.f35351b) {
            return 0.0f;
        }
        C1387a c1387aM37425b = m37425b();
        if (c1387aM37425b.m6321i()) {
            return 0.0f;
        }
        return (this.f35353d - c1387aM37425b.m6318f()) / (c1387aM37425b.m6315c() - c1387aM37425b.m6318f());
    }

    /* JADX INFO: renamed from: f */
    public float m37429f() {
        return this.f35353d;
    }

    /* JADX INFO: renamed from: h */
    public Object mo37430h() {
        float fM37428e = m37428e();
        if (this.f35354e == null && this.f35352c.mo37439a(fM37428e) && !mo37438p()) {
            return this.f35355f;
        }
        C1387a c1387aM37425b = m37425b();
        Interpolator interpolator = c1387aM37425b.f5782e;
        Object objMo37431i = (interpolator == null || c1387aM37425b.f5783f == null) ? mo37431i(c1387aM37425b, m37427d()) : mo37432j(c1387aM37425b, fM37428e, interpolator.getInterpolation(fM37428e), c1387aM37425b.f5783f.getInterpolation(fM37428e));
        this.f35355f = objMo37431i;
        return objMo37431i;
    }

    /* JADX INFO: renamed from: i */
    abstract Object mo37431i(C1387a c1387a, float f9);

    /* JADX INFO: renamed from: j */
    protected Object mo37432j(C1387a c1387a, float f9, float f10, float f11) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    /* JADX INFO: renamed from: k */
    public boolean m37433k() {
        return this.f35354e != null;
    }

    /* JADX INFO: renamed from: l */
    public void mo37434l() {
        if (AbstractC7694e.m35377h()) {
            AbstractC7694e.m35371b("BaseKeyframeAnimation#notifyListeners");
        }
        for (int i8 = 0; i8 < this.f35350a.size(); i8++) {
            ((b) this.f35350a.get(i8)).mo2248a();
        }
        if (AbstractC7694e.m35377h()) {
            AbstractC7694e.m35372c("BaseKeyframeAnimation#notifyListeners");
        }
    }

    /* JADX INFO: renamed from: m */
    public void m37435m() {
        this.f35351b = true;
    }

    /* JADX INFO: renamed from: n */
    public void mo37436n(float f9) {
        if (AbstractC7694e.m35377h()) {
            AbstractC7694e.m35371b("BaseKeyframeAnimation#setProgress");
        }
        if (this.f35352c.isEmpty()) {
            if (AbstractC7694e.m35377h()) {
                AbstractC7694e.m35372c("BaseKeyframeAnimation#setProgress");
                return;
            }
            return;
        }
        if (f9 < m37422g()) {
            f9 = m37422g();
        } else if (f9 > mo37426c()) {
            f9 = mo37426c();
        }
        if (f9 == this.f35353d) {
            if (AbstractC7694e.m35377h()) {
                AbstractC7694e.m35372c("BaseKeyframeAnimation#setProgress");
            }
        } else {
            this.f35353d = f9;
            if (this.f35352c.mo37441c(f9)) {
                mo37434l();
            }
            if (AbstractC7694e.m35377h()) {
                AbstractC7694e.m35372c("BaseKeyframeAnimation#setProgress");
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public void m37437o(C1389c c1389c) {
        C1389c c1389c2 = this.f35354e;
        if (c1389c2 != null) {
            c1389c2.m6332c(null);
        }
        this.f35354e = c1389c;
        if (c1389c != null) {
            c1389c.m6332c(this);
        }
    }

    /* JADX INFO: renamed from: p */
    protected boolean mo37438p() {
        return false;
    }
}
