package androidx.leanback.app;

import android.R;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;

/* JADX INFO: renamed from: androidx.leanback.app.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3626o {

    /* JADX INFO: renamed from: b */
    ViewGroup f16299b;

    /* JADX INFO: renamed from: c */
    View f16300c;

    /* JADX INFO: renamed from: f */
    boolean f16303f;

    /* JADX INFO: renamed from: g */
    boolean f16304g;

    /* JADX INFO: renamed from: a */
    private long f16298a = 1000;

    /* JADX INFO: renamed from: d */
    private Handler f16301d = new Handler();

    /* JADX INFO: renamed from: e */
    boolean f16302e = true;

    /* JADX INFO: renamed from: h */
    private Runnable f16305h = new a();

    /* JADX INFO: renamed from: androidx.leanback.app.o$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3626o c3626o = C3626o.this;
            if (c3626o.f16302e) {
                boolean z8 = c3626o.f16303f;
                if ((z8 || c3626o.f16299b != null) && c3626o.f16304g) {
                    View view = c3626o.f16300c;
                    if (view != null) {
                        if (z8) {
                            view.setVisibility(0);
                        }
                    } else {
                        c3626o.f16300c = new ProgressBar(C3626o.this.f16299b.getContext(), null, R.attr.progressBarStyleLarge);
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                        layoutParams.gravity = 17;
                        C3626o c3626o2 = C3626o.this;
                        c3626o2.f16299b.addView(c3626o2.f16300c, layoutParams);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m17871a() {
        this.f16304g = false;
        if (this.f16303f) {
            this.f16300c.setVisibility(4);
        } else {
            View view = this.f16300c;
            if (view != null) {
                this.f16299b.removeView(view);
                this.f16300c = null;
            }
        }
        this.f16301d.removeCallbacks(this.f16305h);
    }

    /* JADX INFO: renamed from: b */
    public void m17872b(long j8) {
        this.f16298a = j8;
    }

    /* JADX INFO: renamed from: c */
    public void m17873c(View view) {
        if (view != null && view.getParent() == null) {
            throw new IllegalArgumentException("Must have a parent");
        }
        this.f16300c = view;
        if (view != null) {
            view.setVisibility(4);
            this.f16303f = true;
        }
    }

    /* JADX INFO: renamed from: d */
    public void m17874d(ViewGroup viewGroup) {
        this.f16299b = viewGroup;
    }

    /* JADX INFO: renamed from: e */
    public void m17875e() {
        if (this.f16302e) {
            this.f16304g = true;
            this.f16301d.postDelayed(this.f16305h, this.f16298a);
        }
    }
}
