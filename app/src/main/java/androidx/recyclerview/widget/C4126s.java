package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: renamed from: androidx.recyclerview.widget.s */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C4126s {

    /* JADX INFO: renamed from: a */
    final b f19260a;

    /* JADX INFO: renamed from: b */
    a f19261b = new a();

    /* JADX INFO: renamed from: androidx.recyclerview.widget.s$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a {

        /* JADX INFO: renamed from: a */
        int f19262a = 0;

        /* JADX INFO: renamed from: b */
        int f19263b;

        /* JADX INFO: renamed from: c */
        int f19264c;

        /* JADX INFO: renamed from: d */
        int f19265d;

        /* JADX INFO: renamed from: e */
        int f19266e;

        a() {
        }

        /* JADX INFO: renamed from: a */
        void m21617a(int i8) {
            this.f19262a = i8 | this.f19262a;
        }

        /* JADX INFO: renamed from: b */
        boolean m21618b() {
            int i8 = this.f19262a;
            if ((i8 & 7) != 0 && (i8 & m21619c(this.f19265d, this.f19263b)) == 0) {
                return false;
            }
            int i9 = this.f19262a;
            if ((i9 & 112) != 0 && (i9 & (m21619c(this.f19265d, this.f19264c) << 4)) == 0) {
                return false;
            }
            int i10 = this.f19262a;
            if ((i10 & 1792) != 0 && (i10 & (m21619c(this.f19266e, this.f19263b) << 8)) == 0) {
                return false;
            }
            int i11 = this.f19262a;
            return (i11 & 28672) == 0 || (i11 & (m21619c(this.f19266e, this.f19264c) << 12)) != 0;
        }

        /* JADX INFO: renamed from: c */
        int m21619c(int i8, int i9) {
            if (i8 > i9) {
                return 1;
            }
            return i8 == i9 ? 2 : 4;
        }

        /* JADX INFO: renamed from: d */
        void m21620d() {
            this.f19262a = 0;
        }

        /* JADX INFO: renamed from: e */
        void m21621e(int i8, int i9, int i10, int i11) {
            this.f19263b = i8;
            this.f19264c = i9;
            this.f19265d = i10;
            this.f19266e = i11;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.s$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    interface b {
        /* JADX INFO: renamed from: a */
        View mo21222a(int i8);

        /* JADX INFO: renamed from: b */
        int mo21223b(View view);

        /* JADX INFO: renamed from: c */
        int mo21224c();

        /* JADX INFO: renamed from: d */
        int mo21225d();

        /* JADX INFO: renamed from: e */
        int mo21226e(View view);
    }

    C4126s(b bVar) {
        this.f19260a = bVar;
    }

    /* JADX INFO: renamed from: a */
    View m21615a(int i8, int i9, int i10, int i11) {
        int iMo21224c = this.f19260a.mo21224c();
        int iMo21225d = this.f19260a.mo21225d();
        int i12 = i9 > i8 ? 1 : -1;
        View view = null;
        while (i8 != i9) {
            View viewMo21222a = this.f19260a.mo21222a(i8);
            this.f19261b.m21621e(iMo21224c, iMo21225d, this.f19260a.mo21223b(viewMo21222a), this.f19260a.mo21226e(viewMo21222a));
            if (i10 != 0) {
                this.f19261b.m21620d();
                this.f19261b.m21617a(i10);
                if (this.f19261b.m21618b()) {
                    return viewMo21222a;
                }
            }
            if (i11 != 0) {
                this.f19261b.m21620d();
                this.f19261b.m21617a(i11);
                if (this.f19261b.m21618b()) {
                    view = viewMo21222a;
                }
            }
            i8 += i12;
        }
        return view;
    }

    /* JADX INFO: renamed from: b */
    boolean m21616b(View view, int i8) {
        this.f19261b.m21621e(this.f19260a.mo21224c(), this.f19260a.mo21225d(), this.f19260a.mo21223b(view), this.f19260a.mo21226e(view));
        if (i8 == 0) {
            return false;
        }
        this.f19261b.m21620d();
        this.f19261b.m21617a(i8);
        return this.f19261b.m21618b();
    }
}
