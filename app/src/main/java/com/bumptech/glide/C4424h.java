package com.bumptech.glide;

import android.graphics.drawable.Drawable;
import android.widget.AbsListView;
import java.util.List;
import java.util.Queue;
import p330j3.InterfaceC6467d;
import p339k3.InterfaceC6530i;
import p339k3.InterfaceC6531j;
import p348l3.InterfaceC6572b;
import p366n3.AbstractC6726l;

/* JADX INFO: renamed from: com.bumptech.glide.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C4424h implements AbsListView.OnScrollListener {

    /* JADX INFO: renamed from: a */
    private final int f20588a;

    /* JADX INFO: renamed from: b */
    private final d f20589b;

    /* JADX INFO: renamed from: c */
    private final ComponentCallbacks2C4451o f20590c;

    /* JADX INFO: renamed from: d */
    private final a f20591d;

    /* JADX INFO: renamed from: e */
    private final b f20592e;

    /* JADX INFO: renamed from: f */
    private int f20593f;

    /* JADX INFO: renamed from: g */
    private int f20594g;

    /* JADX INFO: renamed from: i */
    private int f20596i;

    /* JADX INFO: renamed from: h */
    private int f20595h = -1;

    /* JADX INFO: renamed from: j */
    private boolean f20597j = true;

    /* JADX INFO: renamed from: com.bumptech.glide.h$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface a {
        /* JADX INFO: renamed from: g */
        List mo6819g(int i8);

        /* JADX INFO: renamed from: h */
        C4450n mo6820h(Object obj);
    }

    /* JADX INFO: renamed from: com.bumptech.glide.h$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface b {
        /* JADX INFO: renamed from: b */
        int[] mo6818b(Object obj, int i8, int i9);
    }

    /* JADX INFO: renamed from: com.bumptech.glide.h$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class d {

        /* JADX INFO: renamed from: a */
        final Queue f20601a;

        d(int i8) {
            this.f20601a = AbstractC6726l.m32310g(i8);
            for (int i9 = 0; i9 < i8; i9++) {
                this.f20601a.offer(new c());
            }
        }

        /* JADX INFO: renamed from: a */
        public c m23218a(int i8, int i9) {
            c cVar = (c) this.f20601a.poll();
            this.f20601a.offer(cVar);
            cVar.f20599o = i8;
            cVar.f20598n = i9;
            return cVar;
        }
    }

    public C4424h(ComponentCallbacks2C4451o componentCallbacks2C4451o, a aVar, b bVar, int i8) {
        this.f20590c = componentCallbacks2C4451o;
        this.f20591d = aVar;
        this.f20592e = bVar;
        this.f20588a = i8;
        this.f20589b = new d(i8 + 1);
    }

    /* JADX INFO: renamed from: a */
    private void m23204a() {
        for (int i8 = 0; i8 < this.f20589b.f20601a.size(); i8++) {
            this.f20590c.m23332p(this.f20589b.m23218a(0, 0));
        }
    }

    /* JADX INFO: renamed from: b */
    private void m23205b(int i8, int i9) {
        int iMin;
        int iMax;
        if (i8 < i9) {
            iMax = Math.max(this.f20593f, i8);
            iMin = i9;
        } else {
            iMin = Math.min(this.f20594g, i8);
            iMax = i9;
        }
        int iMin2 = Math.min(this.f20596i, iMin);
        int iMin3 = Math.min(this.f20596i, Math.max(0, iMax));
        if (i8 < i9) {
            for (int i10 = iMin3; i10 < iMin2; i10++) {
                m23207d(this.f20591d.mo6819g(i10), i10, true);
            }
        } else {
            for (int i11 = iMin2 - 1; i11 >= iMin3; i11--) {
                m23207d(this.f20591d.mo6819g(i11), i11, false);
            }
        }
        this.f20594g = iMin3;
        this.f20593f = iMin2;
    }

    /* JADX INFO: renamed from: c */
    private void m23206c(int i8, boolean z8) {
        if (this.f20597j != z8) {
            this.f20597j = z8;
            m23204a();
        }
        m23205b(i8, (z8 ? this.f20588a : -this.f20588a) + i8);
    }

    /* JADX INFO: renamed from: d */
    private void m23207d(List list, int i8, boolean z8) {
        int size = list.size();
        if (z8) {
            for (int i9 = 0; i9 < size; i9++) {
                m23208e(list.get(i9), i8, i9);
            }
            return;
        }
        for (int i10 = size - 1; i10 >= 0; i10--) {
            m23208e(list.get(i10), i8, i10);
        }
    }

    /* JADX INFO: renamed from: e */
    private void m23208e(Object obj, int i8, int i9) {
        int[] iArrMo6818b;
        C4450n c4450nMo6820h;
        if (obj == null || (iArrMo6818b = this.f20592e.mo6818b(obj, i8, i9)) == null || (c4450nMo6820h = this.f20591d.mo6820h(obj)) == null) {
            return;
        }
        c4450nMo6820h.m23326y0(this.f20589b.m23218a(iArrMo6818b[0], iArrMo6818b[1]));
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i8, int i9, int i10) {
        if (this.f20596i == 0 && i10 == 0) {
            return;
        }
        this.f20596i = i10;
        int i11 = this.f20595h;
        if (i8 > i11) {
            m23206c(i9 + i8, true);
        } else if (i8 < i11) {
            m23206c(i8, false);
        }
        this.f20595h = i8;
    }

    /* JADX INFO: renamed from: com.bumptech.glide.h$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class c implements InterfaceC6531j {

        /* JADX INFO: renamed from: n */
        int f20598n;

        /* JADX INFO: renamed from: o */
        int f20599o;

        /* JADX INFO: renamed from: p */
        private InterfaceC6467d f20600p;

        c() {
        }

        @Override // p339k3.InterfaceC6531j
        /* JADX INFO: renamed from: a */
        public InterfaceC6467d mo23209a() {
            return this.f20600p;
        }

        @Override // p339k3.InterfaceC6531j
        /* JADX INFO: renamed from: c */
        public void mo23211c(InterfaceC6530i interfaceC6530i) {
            interfaceC6530i.mo31760e(this.f20599o, this.f20598n);
        }

        @Override // p339k3.InterfaceC6531j
        /* JADX INFO: renamed from: d */
        public void mo23212d(InterfaceC6467d interfaceC6467d) {
            this.f20600p = interfaceC6467d;
        }

        @Override // p301g3.InterfaceC6191l
        /* JADX INFO: renamed from: b */
        public void mo23210b() {
        }

        @Override // p301g3.InterfaceC6191l
        /* JADX INFO: renamed from: e */
        public void mo23213e() {
        }

        @Override // p301g3.InterfaceC6191l
        /* JADX INFO: renamed from: i */
        public void mo23216i() {
        }

        @Override // p339k3.InterfaceC6531j
        /* JADX INFO: renamed from: g */
        public void mo23214g(InterfaceC6530i interfaceC6530i) {
        }

        @Override // p339k3.InterfaceC6531j
        /* JADX INFO: renamed from: h */
        public void mo23215h(Drawable drawable) {
        }

        @Override // p339k3.InterfaceC6531j
        /* JADX INFO: renamed from: k */
        public void mo23217k(Drawable drawable) {
        }

        @Override // p339k3.InterfaceC6531j
        /* JADX INFO: renamed from: n */
        public void mo4257n(Drawable drawable) {
        }

        @Override // p339k3.InterfaceC6531j
        /* JADX INFO: renamed from: j */
        public void mo4256j(Object obj, InterfaceC6572b interfaceC6572b) {
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i8) {
    }
}
