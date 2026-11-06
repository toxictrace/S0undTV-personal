package androidx.leanback.widget;

import android.app.Activity;
import android.os.Handler;
import android.text.TextUtils;
import androidx.leanback.transition.AbstractC3650d;
import androidx.leanback.transition.AbstractC3651e;
import java.lang.ref.WeakReference;
import p018C.AbstractC0212a;
import p135P.AbstractC1883a0;

/* JADX INFO: renamed from: androidx.leanback.widget.v */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3766v extends AbstractC3764u.c {

    /* JADX INFO: renamed from: b */
    Activity f17123b;

    /* JADX INFO: renamed from: c */
    private boolean f17124c;

    /* JADX INFO: renamed from: d */
    String f17125d;

    /* JADX INFO: renamed from: a */
    WeakReference f17122a = new WeakReference(null);

    /* JADX INFO: renamed from: e */
    private boolean f17126e = true;

    /* JADX INFO: renamed from: androidx.leanback.widget.v$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements Runnable {

        /* JADX INFO: renamed from: androidx.leanback.widget.v$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class C8094a extends AbstractC3651e {
            C8094a() {
            }

            @Override // androidx.leanback.transition.AbstractC3651e
            /* JADX INFO: renamed from: b */
            public void mo17617b(Object obj) {
                AbstractC3764u.d dVar = (AbstractC3764u.d) C3766v.this.f17122a.get();
                if (dVar != null && dVar.m18752t().isFocused()) {
                    dVar.m18752t().requestFocus();
                }
                AbstractC3650d.m17931t(obj, this);
            }
        }

        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC3764u.d dVar = (AbstractC3764u.d) C3766v.this.f17122a.get();
            if (dVar == null) {
                return;
            }
            AbstractC1883a0.m9015p0(dVar.m18754v().f16892n, C3766v.this.f17125d);
            Object objM17926o = AbstractC3650d.m17926o(C3766v.this.f17123b.getWindow());
            if (objM17926o != null) {
                AbstractC3650d.m17913b(objM17926o, new C8094a());
            }
            C3766v.this.m18790f();
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.v$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3766v.this.m18790f();
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.v$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class c implements Runnable {

        /* JADX INFO: renamed from: n */
        final WeakReference f17130n;

        c(C3766v c3766v) {
            this.f17130n = new WeakReference(c3766v);
        }

        @Override // java.lang.Runnable
        public void run() {
            C3766v c3766v = (C3766v) this.f17130n.get();
            if (c3766v == null) {
                return;
            }
            c3766v.m18789e();
        }
    }

    @Override // androidx.leanback.widget.AbstractC3764u.c
    /* JADX INFO: renamed from: a */
    public void mo18746a(AbstractC3764u.d dVar) {
        WeakReference weakReference = new WeakReference(dVar);
        this.f17122a = weakReference;
        if (this.f17126e) {
            AbstractC3764u.d dVar2 = (AbstractC3764u.d) weakReference.get();
            if (dVar2 != null) {
                AbstractC1883a0.m9015p0(dVar2.m18754v().f16892n, null);
            }
            dVar.m18753u().postOnAnimation(new a());
        }
    }

    /* JADX INFO: renamed from: b */
    public void m18786b(boolean z8) {
        this.f17126e = z8;
    }

    /* JADX INFO: renamed from: c */
    public void m18787c(Activity activity, String str) {
        m18788d(activity, str, 5000L);
    }

    /* JADX INFO: renamed from: d */
    public void m18788d(Activity activity, String str, long j8) {
        if ((activity == null && !TextUtils.isEmpty(str)) || (activity != null && TextUtils.isEmpty(str))) {
            throw new IllegalArgumentException();
        }
        if (activity == this.f17123b && TextUtils.equals(str, this.f17125d)) {
            return;
        }
        this.f17123b = activity;
        this.f17125d = str;
        m18786b(AbstractC3650d.m17926o(activity.getWindow()) != null);
        AbstractC0212a.m762n(this.f17123b);
        if (j8 > 0) {
            new Handler().postDelayed(new c(this), j8);
        }
    }

    /* JADX INFO: renamed from: e */
    public void m18789e() {
        new Handler().post(new b());
    }

    /* JADX INFO: renamed from: f */
    void m18790f() {
        if (this.f17124c || this.f17122a.get() == null) {
            return;
        }
        AbstractC0212a.m767s(this.f17123b);
        this.f17124c = true;
    }
}
