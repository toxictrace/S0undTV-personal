package androidx.leanback.widget;

import android.util.Log;
import androidx.recyclerview.widget.AbstractC4113f;
import androidx.recyclerview.widget.InterfaceC4118k;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: renamed from: androidx.leanback.widget.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3724c extends AbstractC3712T {

    /* JADX INFO: renamed from: g */
    private static final Boolean f16850g = Boolean.FALSE;

    /* JADX INFO: renamed from: d */
    private final List f16851d;

    /* JADX INFO: renamed from: e */
    final List f16852e;

    /* JADX INFO: renamed from: f */
    InterfaceC4118k f16853f;

    /* JADX INFO: renamed from: androidx.leanback.widget.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends AbstractC4113f.b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ List f16854a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ AbstractC3744m f16855b;

        a(List list, AbstractC3744m abstractC3744m) {
            this.f16854a = list;
            this.f16855b = abstractC3744m;
        }

        @Override // androidx.recyclerview.widget.AbstractC4113f.b
        /* JADX INFO: renamed from: a */
        public boolean mo5195a(int i8, int i9) {
            return this.f16855b.mo17966a(C3724c.this.f16852e.get(i8), this.f16854a.get(i9));
        }

        @Override // androidx.recyclerview.widget.AbstractC4113f.b
        /* JADX INFO: renamed from: b */
        public boolean mo5196b(int i8, int i9) {
            return this.f16855b.mo17967b(C3724c.this.f16852e.get(i8), this.f16854a.get(i9));
        }

        @Override // androidx.recyclerview.widget.AbstractC4113f.b
        /* JADX INFO: renamed from: c */
        public Object mo5197c(int i8, int i9) {
            return this.f16855b.m18638c(C3724c.this.f16852e.get(i8), this.f16854a.get(i9));
        }

        @Override // androidx.recyclerview.widget.AbstractC4113f.b
        /* JADX INFO: renamed from: d */
        public int mo5198d() {
            return this.f16854a.size();
        }

        @Override // androidx.recyclerview.widget.AbstractC4113f.b
        /* JADX INFO: renamed from: e */
        public int mo5199e() {
            return C3724c.this.f16852e.size();
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.c$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b implements InterfaceC4118k {
        b() {
        }

        @Override // androidx.recyclerview.widget.InterfaceC4118k
        /* JADX INFO: renamed from: a */
        public void mo5200a(int i8, int i9) {
            if (C3724c.f16850g.booleanValue()) {
                Log.d("ArrayObjectAdapter", "onMoved");
            }
            C3724c.this.m18480h(i8, i9);
        }

        @Override // androidx.recyclerview.widget.InterfaceC4118k
        /* JADX INFO: renamed from: b */
        public void mo5201b(int i8, int i9) {
            if (C3724c.f16850g.booleanValue()) {
                Log.d("ArrayObjectAdapter", "onInserted");
            }
            C3724c.this.m18483k(i8, i9);
        }

        @Override // androidx.recyclerview.widget.InterfaceC4118k
        /* JADX INFO: renamed from: c */
        public void mo5202c(int i8, int i9) {
            if (C3724c.f16850g.booleanValue()) {
                Log.d("ArrayObjectAdapter", "onRemoved");
            }
            C3724c.this.m18484l(i8, i9);
        }

        @Override // androidx.recyclerview.widget.InterfaceC4118k
        /* JADX INFO: renamed from: d */
        public void mo5203d(int i8, int i9, Object obj) {
            if (C3724c.f16850g.booleanValue()) {
                Log.d("ArrayObjectAdapter", "onChanged");
            }
            C3724c.this.m18482j(i8, i9, obj);
        }
    }

    public C3724c(AbstractC3729e0 abstractC3729e0) {
        super(abstractC3729e0);
        this.f16851d = new ArrayList();
        this.f16852e = new ArrayList();
    }

    /* JADX INFO: renamed from: A */
    public void m18544A(List list, AbstractC3744m abstractC3744m) {
        if (abstractC3744m == null) {
            this.f16851d.clear();
            this.f16851d.addAll(list);
            m18479g();
            return;
        }
        this.f16852e.clear();
        this.f16852e.addAll(this.f16851d);
        AbstractC4113f.e eVarM21481b = AbstractC4113f.m21481b(new a(list, abstractC3744m));
        this.f16851d.clear();
        this.f16851d.addAll(list);
        if (this.f16853f == null) {
            this.f16853f = new b();
        }
        eVarM21481b.m21496b(this.f16853f);
        this.f16852e.clear();
    }

    @Override // androidx.leanback.widget.AbstractC3712T
    /* JADX INFO: renamed from: a */
    public Object mo5191a(int i8) {
        return this.f16851d.get(i8);
    }

    @Override // androidx.leanback.widget.AbstractC3712T
    /* JADX INFO: renamed from: f */
    public boolean mo5193f() {
        return true;
    }

    @Override // androidx.leanback.widget.AbstractC3712T
    /* JADX INFO: renamed from: p */
    public int mo5194p() {
        return this.f16851d.size();
    }

    /* JADX INFO: renamed from: s */
    public void m18545s(int i8, Object obj) {
        this.f16851d.add(i8, obj);
        m18483k(i8, 1);
    }

    /* JADX INFO: renamed from: t */
    public void m18546t(Object obj) {
        m18545s(this.f16851d.size(), obj);
    }

    /* JADX INFO: renamed from: u */
    public void m18547u(int i8, Collection collection) {
        int size = collection.size();
        if (size == 0) {
            return;
        }
        this.f16851d.addAll(i8, collection);
        m18483k(i8, size);
    }

    /* JADX INFO: renamed from: v */
    public void m18548v() {
        int size = this.f16851d.size();
        if (size == 0) {
            return;
        }
        this.f16851d.clear();
        m18484l(0, size);
    }

    /* JADX INFO: renamed from: w */
    public int m18549w(Object obj) {
        return this.f16851d.indexOf(obj);
    }

    /* JADX INFO: renamed from: x */
    public void m18550x(int i8, int i9) {
        m18481i(i8, i9);
    }

    /* JADX INFO: renamed from: y */
    public boolean m18551y(Object obj) {
        int iIndexOf = this.f16851d.indexOf(obj);
        if (iIndexOf >= 0) {
            this.f16851d.remove(iIndexOf);
            m18484l(iIndexOf, 1);
        }
        return iIndexOf >= 0;
    }

    /* JADX INFO: renamed from: z */
    public void m18552z(int i8, Object obj) {
        this.f16851d.set(i8, obj);
        m18481i(i8, 1);
    }

    public C3724c(AbstractC3727d0 abstractC3727d0) {
        super(abstractC3727d0);
        this.f16851d = new ArrayList();
        this.f16852e = new ArrayList();
    }

    public C3724c() {
        this.f16851d = new ArrayList();
        this.f16852e = new ArrayList();
    }
}
