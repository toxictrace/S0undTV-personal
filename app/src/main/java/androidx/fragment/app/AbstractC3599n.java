package androidx.fragment.app;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import p027D.AbstractC0274b;
import p126O.AbstractC1770h;
import p327j0.AbstractC6400k;

/* JADX INFO: renamed from: androidx.fragment.app.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3599n extends AbstractC6400k {

    /* JADX INFO: renamed from: n */
    private final Activity f15762n;

    /* JADX INFO: renamed from: o */
    private final Context f15763o;

    /* JADX INFO: renamed from: p */
    private final Handler f15764p;

    /* JADX INFO: renamed from: q */
    private final int f15765q;

    /* JADX INFO: renamed from: r */
    final AbstractC3602q f15766r;

    AbstractC3599n(AbstractActivityC3595j abstractActivityC3595j) {
        this(abstractActivityC3595j, abstractActivityC3595j, new Handler(), 0);
    }

    /* JADX INFO: renamed from: A */
    public void m17297A(ComponentCallbacksC3594i componentCallbacksC3594i, Intent intent, int i8, Bundle bundle) {
        if (i8 != -1) {
            throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
        }
        AbstractC0274b.m1189l(this.f15763o, intent, bundle);
    }

    /* JADX INFO: renamed from: B */
    public abstract void mo17268B();

    /* JADX INFO: renamed from: t */
    Activity m17298t() {
        return this.f15762n;
    }

    /* JADX INFO: renamed from: u */
    Context m17299u() {
        return this.f15763o;
    }

    /* JADX INFO: renamed from: v */
    public Handler m17300v() {
        return this.f15764p;
    }

    /* JADX INFO: renamed from: w */
    public abstract void mo17272w(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    /* JADX INFO: renamed from: x */
    public abstract Object mo17273x();

    /* JADX INFO: renamed from: y */
    public abstract LayoutInflater mo17274y();

    AbstractC3599n(Activity activity, Context context, Handler handler, int i8) {
        this.f15766r = new C3603r();
        this.f15762n = activity;
        this.f15763o = (Context) AbstractC1770h.m8444h(context, "context == null");
        this.f15764p = (Handler) AbstractC1770h.m8444h(handler, "handler == null");
        this.f15765q = i8;
    }

    /* JADX INFO: renamed from: z */
    public void m17301z(ComponentCallbacksC3594i componentCallbacksC3594i, String[] strArr, int i8) {
    }
}
