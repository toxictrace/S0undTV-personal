package p229Z3;

import android.app.Activity;
import androidx.fragment.app.AbstractActivityC3595j;
import p239a4.AbstractC3261n;

/* JADX INFO: renamed from: Z3.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3092f {

    /* JADX INFO: renamed from: a */
    private final Object f12809a;

    public C3092f(Activity activity) {
        AbstractC3261n.m14644k(activity, "Activity must not be null");
        this.f12809a = activity;
    }

    /* JADX INFO: renamed from: a */
    public final Activity m14154a() {
        return (Activity) this.f12809a;
    }

    /* JADX INFO: renamed from: b */
    public final AbstractActivityC3595j m14155b() {
        return (AbstractActivityC3595j) this.f12809a;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m14156c() {
        return this.f12809a instanceof Activity;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m14157d() {
        return this.f12809a instanceof AbstractActivityC3595j;
    }
}
