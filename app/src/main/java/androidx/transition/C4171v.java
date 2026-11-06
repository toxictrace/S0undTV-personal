package androidx.transition;

import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.transition.v */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C4171v extends AbstractC4160k {

    /* JADX INFO: renamed from: b0 */
    int f19491b0;

    /* JADX INFO: renamed from: Z */
    ArrayList f19489Z = new ArrayList();

    /* JADX INFO: renamed from: a0 */
    private boolean f19490a0 = true;

    /* JADX INFO: renamed from: c0 */
    boolean f19492c0 = false;

    /* JADX INFO: renamed from: d0 */
    private int f19493d0 = 0;

    /* JADX INFO: renamed from: androidx.transition.v$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends AbstractC4168s {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AbstractC4160k f19494a;

        a(AbstractC4160k abstractC4160k) {
            this.f19494a = abstractC4160k;
        }

        @Override // androidx.transition.AbstractC4160k.f
        /* JADX INFO: renamed from: d */
        public void mo21763d(AbstractC4160k abstractC4160k) {
            this.f19494a.mo21825b0();
            abstractC4160k.mo21820X(this);
        }
    }

    /* JADX INFO: renamed from: androidx.transition.v$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class b extends AbstractC4168s {

        /* JADX INFO: renamed from: a */
        C4171v f19496a;

        b(C4171v c4171v) {
            this.f19496a = c4171v;
        }

        @Override // androidx.transition.AbstractC4168s, androidx.transition.AbstractC4160k.f
        /* JADX INFO: renamed from: a */
        public void mo21760a(AbstractC4160k abstractC4160k) {
            C4171v c4171v = this.f19496a;
            if (c4171v.f19492c0) {
                return;
            }
            c4171v.m21834i0();
            this.f19496a.f19492c0 = true;
        }

        @Override // androidx.transition.AbstractC4160k.f
        /* JADX INFO: renamed from: d */
        public void mo21763d(AbstractC4160k abstractC4160k) {
            C4171v c4171v = this.f19496a;
            int i8 = c4171v.f19491b0 - 1;
            c4171v.f19491b0 = i8;
            if (i8 == 0) {
                c4171v.f19492c0 = false;
                c4171v.m21840t();
            }
            abstractC4160k.mo21820X(this);
        }
    }

    /* JADX INFO: renamed from: n0 */
    private void m21857n0(AbstractC4160k abstractC4160k) {
        this.f19489Z.add(abstractC4160k);
        abstractC4160k.f19438E = this;
    }

    /* JADX INFO: renamed from: w0 */
    private void m21858w0() {
        b bVar = new b(this);
        ArrayList arrayList = this.f19489Z;
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            ((AbstractC4160k) obj).mo21823a(bVar);
        }
        this.f19491b0 = this.f19489Z.size();
    }

    @Override // androidx.transition.AbstractC4160k
    /* JADX INFO: renamed from: V */
    public void mo21818V(View view) {
        super.mo21818V(view);
        int size = this.f19489Z.size();
        for (int i8 = 0; i8 < size; i8++) {
            ((AbstractC4160k) this.f19489Z.get(i8)).mo21818V(view);
        }
    }

    @Override // androidx.transition.AbstractC4160k
    /* JADX INFO: renamed from: Z */
    public void mo21822Z(View view) {
        super.mo21822Z(view);
        int size = this.f19489Z.size();
        for (int i8 = 0; i8 < size; i8++) {
            ((AbstractC4160k) this.f19489Z.get(i8)).mo21822Z(view);
        }
    }

    @Override // androidx.transition.AbstractC4160k
    /* JADX INFO: renamed from: b0 */
    protected void mo21825b0() {
        if (this.f19489Z.isEmpty()) {
            m21834i0();
            m21840t();
            return;
        }
        m21858w0();
        int i8 = 0;
        if (this.f19490a0) {
            ArrayList arrayList = this.f19489Z;
            int size = arrayList.size();
            while (i8 < size) {
                Object obj = arrayList.get(i8);
                i8++;
                ((AbstractC4160k) obj).mo21825b0();
            }
            return;
        }
        for (int i9 = 1; i9 < this.f19489Z.size(); i9++) {
            ((AbstractC4160k) this.f19489Z.get(i9 - 1)).mo21823a(new a((AbstractC4160k) this.f19489Z.get(i9)));
        }
        AbstractC4160k abstractC4160k = (AbstractC4160k) this.f19489Z.get(0);
        if (abstractC4160k != null) {
            abstractC4160k.mo21825b0();
        }
    }

    @Override // androidx.transition.AbstractC4160k
    protected void cancel() {
        super.cancel();
        int size = this.f19489Z.size();
        for (int i8 = 0; i8 < size; i8++) {
            ((AbstractC4160k) this.f19489Z.get(i8)).cancel();
        }
    }

    @Override // androidx.transition.AbstractC4160k
    /* JADX INFO: renamed from: d0 */
    public void mo21827d0(AbstractC4160k.e eVar) {
        super.mo21827d0(eVar);
        this.f19493d0 |= 8;
        int size = this.f19489Z.size();
        for (int i8 = 0; i8 < size; i8++) {
            ((AbstractC4160k) this.f19489Z.get(i8)).mo21827d0(eVar);
        }
    }

    @Override // androidx.transition.AbstractC4160k
    /* JADX INFO: renamed from: f0 */
    public void mo21830f0(AbstractC4156g abstractC4156g) {
        super.mo21830f0(abstractC4156g);
        this.f19493d0 |= 4;
        if (this.f19489Z != null) {
            for (int i8 = 0; i8 < this.f19489Z.size(); i8++) {
                ((AbstractC4160k) this.f19489Z.get(i8)).mo21830f0(abstractC4156g);
            }
        }
    }

    @Override // androidx.transition.AbstractC4160k
    /* JADX INFO: renamed from: g */
    public void mo21750g(C4173x c4173x) {
        if (m21816M(c4173x.f19499b)) {
            ArrayList arrayList = this.f19489Z;
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj = arrayList.get(i8);
                i8++;
                AbstractC4160k abstractC4160k = (AbstractC4160k) obj;
                if (abstractC4160k.m21816M(c4173x.f19499b)) {
                    abstractC4160k.mo21750g(c4173x);
                    c4173x.f19500c.add(abstractC4160k);
                }
            }
        }
    }

    @Override // androidx.transition.AbstractC4160k
    /* JADX INFO: renamed from: g0 */
    public void mo21831g0(AbstractC4170u abstractC4170u) {
        super.mo21831g0(abstractC4170u);
        this.f19493d0 |= 2;
        int size = this.f19489Z.size();
        for (int i8 = 0; i8 < size; i8++) {
            ((AbstractC4160k) this.f19489Z.get(i8)).mo21831g0(abstractC4170u);
        }
    }

    @Override // androidx.transition.AbstractC4160k
    /* JADX INFO: renamed from: i */
    void mo21833i(C4173x c4173x) {
        super.mo21833i(c4173x);
        int size = this.f19489Z.size();
        for (int i8 = 0; i8 < size; i8++) {
            ((AbstractC4160k) this.f19489Z.get(i8)).mo21833i(c4173x);
        }
    }

    @Override // androidx.transition.AbstractC4160k
    /* JADX INFO: renamed from: j */
    public void mo21751j(C4173x c4173x) {
        if (m21816M(c4173x.f19499b)) {
            ArrayList arrayList = this.f19489Z;
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj = arrayList.get(i8);
                i8++;
                AbstractC4160k abstractC4160k = (AbstractC4160k) obj;
                if (abstractC4160k.m21816M(c4173x.f19499b)) {
                    abstractC4160k.mo21751j(c4173x);
                    c4173x.f19500c.add(abstractC4160k);
                }
            }
        }
    }

    @Override // androidx.transition.AbstractC4160k
    /* JADX INFO: renamed from: j0 */
    String mo21835j0(String str) {
        String strMo21835j0 = super.mo21835j0(str);
        for (int i8 = 0; i8 < this.f19489Z.size(); i8++) {
            StringBuilder sb = new StringBuilder();
            sb.append(strMo21835j0);
            sb.append("\n");
            sb.append(((AbstractC4160k) this.f19489Z.get(i8)).mo21835j0(str + "  "));
            strMo21835j0 = sb.toString();
        }
        return strMo21835j0;
    }

    @Override // androidx.transition.AbstractC4160k
    /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
    public C4171v mo21823a(AbstractC4160k.f fVar) {
        return (C4171v) super.mo21823a(fVar);
    }

    @Override // androidx.transition.AbstractC4160k
    /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
    public C4171v mo21824b(View view) {
        for (int i8 = 0; i8 < this.f19489Z.size(); i8++) {
            ((AbstractC4160k) this.f19489Z.get(i8)).mo21824b(view);
        }
        return (C4171v) super.mo21824b(view);
    }

    /* JADX INFO: renamed from: m0 */
    public C4171v m21861m0(AbstractC4160k abstractC4160k) {
        m21857n0(abstractC4160k);
        long j8 = this.f19457p;
        if (j8 >= 0) {
            abstractC4160k.mo21826c0(j8);
        }
        if ((this.f19493d0 & 1) != 0) {
            abstractC4160k.mo21829e0(m21843x());
        }
        if ((this.f19493d0 & 2) != 0) {
            m21808B();
            abstractC4160k.mo21831g0(null);
        }
        if ((this.f19493d0 & 4) != 0) {
            abstractC4160k.mo21830f0(m21807A());
        }
        if ((this.f19493d0 & 8) != 0) {
            abstractC4160k.mo21827d0(m21842w());
        }
        return this;
    }

    /* JADX INFO: renamed from: o0 */
    public AbstractC4160k m21862o0(int i8) {
        if (i8 < 0 || i8 >= this.f19489Z.size()) {
            return null;
        }
        return (AbstractC4160k) this.f19489Z.get(i8);
    }

    @Override // androidx.transition.AbstractC4160k
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public AbstractC4160k clone() {
        C4171v c4171v = (C4171v) super.clone();
        c4171v.f19489Z = new ArrayList();
        int size = this.f19489Z.size();
        for (int i8 = 0; i8 < size; i8++) {
            c4171v.m21857n0(((AbstractC4160k) this.f19489Z.get(i8)).clone());
        }
        return c4171v;
    }

    /* JADX INFO: renamed from: p0 */
    public int m21863p0() {
        return this.f19489Z.size();
    }

    @Override // androidx.transition.AbstractC4160k
    /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
    public C4171v mo21820X(AbstractC4160k.f fVar) {
        return (C4171v) super.mo21820X(fVar);
    }

    @Override // androidx.transition.AbstractC4160k
    /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
    public C4171v mo21821Y(View view) {
        for (int i8 = 0; i8 < this.f19489Z.size(); i8++) {
            ((AbstractC4160k) this.f19489Z.get(i8)).mo21821Y(view);
        }
        return (C4171v) super.mo21821Y(view);
    }

    @Override // androidx.transition.AbstractC4160k
    /* JADX INFO: renamed from: s */
    void mo21839s(ViewGroup viewGroup, C4174y c4174y, C4174y c4174y2, ArrayList arrayList, ArrayList arrayList2) {
        long jM21810E = m21810E();
        int size = this.f19489Z.size();
        for (int i8 = 0; i8 < size; i8++) {
            AbstractC4160k abstractC4160k = (AbstractC4160k) this.f19489Z.get(i8);
            if (jM21810E > 0 && (this.f19490a0 || i8 == 0)) {
                long jM21810E2 = abstractC4160k.m21810E();
                if (jM21810E2 > 0) {
                    abstractC4160k.mo21832h0(jM21810E2 + jM21810E);
                } else {
                    abstractC4160k.mo21832h0(jM21810E);
                }
            }
            abstractC4160k.mo21839s(viewGroup, c4174y, c4174y2, arrayList, arrayList2);
        }
    }

    @Override // androidx.transition.AbstractC4160k
    /* JADX INFO: renamed from: s0, reason: merged with bridge method [inline-methods] */
    public C4171v mo21826c0(long j8) {
        ArrayList arrayList;
        super.mo21826c0(j8);
        if (this.f19457p >= 0 && (arrayList = this.f19489Z) != null) {
            int size = arrayList.size();
            for (int i8 = 0; i8 < size; i8++) {
                ((AbstractC4160k) this.f19489Z.get(i8)).mo21826c0(j8);
            }
        }
        return this;
    }

    @Override // androidx.transition.AbstractC4160k
    /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
    public C4171v mo21829e0(TimeInterpolator timeInterpolator) {
        this.f19493d0 |= 1;
        ArrayList arrayList = this.f19489Z;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i8 = 0; i8 < size; i8++) {
                ((AbstractC4160k) this.f19489Z.get(i8)).mo21829e0(timeInterpolator);
            }
        }
        return (C4171v) super.mo21829e0(timeInterpolator);
    }

    /* JADX INFO: renamed from: u0 */
    public C4171v m21868u0(int i8) {
        if (i8 == 0) {
            this.f19490a0 = true;
            return this;
        }
        if (i8 == 1) {
            this.f19490a0 = false;
            return this;
        }
        throw new AndroidRuntimeException("Invalid parameter for TransitionSet ordering: " + i8);
    }

    @Override // androidx.transition.AbstractC4160k
    /* JADX INFO: renamed from: v0, reason: merged with bridge method [inline-methods] */
    public C4171v mo21832h0(long j8) {
        return (C4171v) super.mo21832h0(j8);
    }
}
