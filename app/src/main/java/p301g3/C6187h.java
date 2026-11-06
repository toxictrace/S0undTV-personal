package p301g3;

import android.app.Activity;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import p238a3.C3170V;
import p366n3.AbstractC6726l;

/* JADX INFO: renamed from: g3.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6187h implements InterfaceC6188i {

    /* JADX INFO: renamed from: a */
    final Set f27768a = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: b */
    volatile boolean f27769b;

    /* JADX INFO: renamed from: g3.h$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements ViewTreeObserver.OnDrawListener {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ View f27770n;

        /* JADX INFO: renamed from: g3.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class RunnableC8132a implements Runnable {

            /* JADX INFO: renamed from: n */
            final /* synthetic */ ViewTreeObserver.OnDrawListener f27772n;

            RunnableC8132a(ViewTreeObserver.OnDrawListener onDrawListener) {
                this.f27772n = onDrawListener;
            }

            @Override // java.lang.Runnable
            public void run() {
                C3170V.m14335b().m14341h();
                C6187h.this.f27769b = true;
                C6187h.m30874b(a.this.f27770n, this.f27772n);
                C6187h.this.f27768a.clear();
            }
        }

        a(View view) {
            this.f27770n = view;
        }

        @Override // android.view.ViewTreeObserver.OnDrawListener
        public void onDraw() {
            AbstractC6726l.m32327x(new RunnableC8132a(this));
        }
    }

    C6187h() {
    }

    /* JADX INFO: renamed from: b */
    static void m30874b(View view, ViewTreeObserver.OnDrawListener onDrawListener) {
        view.getViewTreeObserver().removeOnDrawListener(onDrawListener);
    }

    @Override // p301g3.InterfaceC6188i
    /* JADX INFO: renamed from: a */
    public void mo30872a(Activity activity) {
        if (!this.f27769b && this.f27768a.add(activity)) {
            View decorView = activity.getWindow().getDecorView();
            decorView.getViewTreeObserver().addOnDrawListener(new a(decorView));
        }
    }
}
