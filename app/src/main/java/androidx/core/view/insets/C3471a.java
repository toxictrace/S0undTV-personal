package androidx.core.view.insets;

import android.graphics.RectF;
import android.support.v4.media.session.AbstractC3307b;
import java.util.ArrayList;
import java.util.List;
import p054G.C0578d;
import p171T.AbstractC2383a;

/* JADX INFO: renamed from: androidx.core.view.insets.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C3471a implements C3474d.d {

    /* JADX INFO: renamed from: a */
    private final ArrayList f15022a = new ArrayList();

    /* JADX INFO: renamed from: b */
    private final C3474d f15023b;

    /* JADX INFO: renamed from: c */
    private C0578d f15024c;

    /* JADX INFO: renamed from: d */
    private C0578d f15025d;

    /* JADX INFO: renamed from: e */
    private int f15026e;

    /* JADX INFO: renamed from: f */
    private boolean f15027f;

    C3471a(C3474d c3474d, List list) {
        C0578d c0578d = C0578d.f2445e;
        this.f15024c = c0578d;
        this.f15025d = c0578d;
        m15852f(list, false);
        m15852f(list, true);
        c3474d.m15871g(this);
        this.f15023b = c3474d;
    }

    /* JADX INFO: renamed from: f */
    private void m15852f(List list, boolean z8) {
        if (list.size() <= 0) {
            return;
        }
        AbstractC3307b.m14783a(list.get(0));
        throw null;
    }

    /* JADX INFO: renamed from: j */
    private void m15853j() {
        C0578d c0578d = C0578d.f2445e;
        int size = this.f15022a.size() - 1;
        if (size < 0) {
            return;
        }
        AbstractC3307b.m14783a(this.f15022a.get(size));
        throw null;
    }

    @Override // androidx.core.view.insets.C3474d.d
    /* JADX INFO: renamed from: a */
    public void mo15854a() {
        this.f15026e++;
    }

    @Override // androidx.core.view.insets.C3474d.d
    /* JADX INFO: renamed from: b */
    public void mo15855b() {
        int i8 = this.f15026e;
        boolean z8 = i8 > 0;
        int i9 = i8 - 1;
        this.f15026e = i9;
        if (z8 && i9 == 0) {
            m15853j();
        }
    }

    @Override // androidx.core.view.insets.C3474d.d
    /* JADX INFO: renamed from: c */
    public void mo15856c(int i8, C0578d c0578d, RectF rectF) {
        int size = this.f15022a.size() - 1;
        if (size < 0) {
            return;
        }
        AbstractC3307b.m14783a(this.f15022a.get(size));
        throw null;
    }

    @Override // androidx.core.view.insets.C3474d.d
    /* JADX INFO: renamed from: d */
    public void mo15857d(C0578d c0578d, C0578d c0578d2) {
        this.f15024c = c0578d;
        this.f15025d = c0578d2;
        m15853j();
    }

    @Override // androidx.core.view.insets.C3474d.d
    /* JADX INFO: renamed from: e */
    public void mo15858e(int i8) {
        int size = this.f15022a.size() - 1;
        if (size < 0) {
            return;
        }
        AbstractC3307b.m14783a(this.f15022a.get(size));
        throw null;
    }

    /* JADX INFO: renamed from: g */
    void m15859g() {
        if (this.f15027f) {
            return;
        }
        this.f15027f = true;
        this.f15023b.m15874m(this);
        int size = this.f15022a.size() - 1;
        if (size < 0) {
            this.f15022a.clear();
        } else {
            AbstractC3307b.m14783a(this.f15022a.get(size));
            throw null;
        }
    }

    /* JADX INFO: renamed from: h */
    AbstractC2383a m15860h(int i8) {
        AbstractC3307b.m14783a(this.f15022a.get(i8));
        return null;
    }

    /* JADX INFO: renamed from: i */
    int m15861i() {
        return this.f15022a.size();
    }
}
