package androidx.leanback.widget;

import android.view.View;

/* JADX INFO: renamed from: androidx.leanback.widget.J */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C3682J {

    /* JADX INFO: renamed from: a */
    private int f16586a = 0;

    /* JADX INFO: renamed from: b */
    public final a f16587b;

    /* JADX INFO: renamed from: c */
    public final a f16588c;

    /* JADX INFO: renamed from: d */
    private a f16589d;

    /* JADX INFO: renamed from: e */
    private a f16590e;

    /* JADX INFO: renamed from: androidx.leanback.widget.J$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a extends C3683K.a {

        /* JADX INFO: renamed from: g */
        private final int f16591g;

        a(int i8) {
            this.f16591g = i8;
        }

        /* JADX INFO: renamed from: l */
        public int m18329l(View view) {
            return AbstractC3684L.m18343a(view, this, this.f16591g);
        }
    }

    C3682J() {
        a aVar = new a(1);
        this.f16587b = aVar;
        a aVar2 = new a(0);
        this.f16588c = aVar2;
        this.f16589d = aVar2;
        this.f16590e = aVar;
    }

    /* JADX INFO: renamed from: a */
    public final a m18327a() {
        return this.f16589d;
    }

    /* JADX INFO: renamed from: b */
    public final void m18328b(int i8) {
        this.f16586a = i8;
        if (i8 == 0) {
            this.f16589d = this.f16588c;
            this.f16590e = this.f16587b;
        } else {
            this.f16589d = this.f16587b;
            this.f16590e = this.f16588c;
        }
    }
}
