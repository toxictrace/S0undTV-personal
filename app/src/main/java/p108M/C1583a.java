package p108M;

import android.graphics.Typeface;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: M.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C1583a {

    /* JADX INFO: renamed from: a */
    private final AbstractC1592j.c f6823a;

    /* JADX INFO: renamed from: b */
    private final Executor f6824b;

    /* JADX INFO: renamed from: M.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements Runnable {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ AbstractC1592j.c f6825n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ Typeface f6826o;

        a(AbstractC1592j.c cVar, Typeface typeface) {
            this.f6825n = cVar;
            this.f6826o = typeface;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f6825n.mo2773b(this.f6826o);
        }
    }

    /* JADX INFO: renamed from: M.a$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b implements Runnable {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ AbstractC1592j.c f6828n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ int f6829o;

        b(AbstractC1592j.c cVar, int i8) {
            this.f6828n = cVar;
            this.f6829o = i8;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f6828n.mo2772a(this.f6829o);
        }
    }

    C1583a(AbstractC1592j.c cVar, Executor executor) {
        this.f6823a = cVar;
        this.f6824b = executor;
    }

    /* JADX INFO: renamed from: a */
    private void m7414a(int i8) {
        this.f6824b.execute(new b(this.f6823a, i8));
    }

    /* JADX INFO: renamed from: c */
    private void m7415c(Typeface typeface) {
        this.f6824b.execute(new a(this.f6823a, typeface));
    }

    /* JADX INFO: renamed from: b */
    void m7416b(AbstractC1591i.e eVar) {
        if (eVar.m7447a()) {
            m7415c(eVar.f6860a);
        } else {
            m7414a(eVar.f6861b);
        }
    }
}
