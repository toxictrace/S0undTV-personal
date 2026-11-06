package p023C4;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.view.View;
import android.view.animation.PathInterpolator;
import p395q4.AbstractC6951a;

/* JADX INFO: renamed from: C4.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0261a {

    /* JADX INFO: renamed from: a */
    private final TimeInterpolator f1021a = new PathInterpolator(0.1f, 0.1f, 0.0f, 1.0f);

    /* JADX INFO: renamed from: b */
    protected final View f1022b;

    /* JADX INFO: renamed from: c */
    protected final int f1023c;

    /* JADX INFO: renamed from: d */
    protected final int f1024d;

    /* JADX INFO: renamed from: e */
    protected final int f1025e;

    public AbstractC0261a(View view) {
        this.f1022b = view;
        Context context = view.getContext();
        this.f1023c = AbstractC0264d.m1116f(context, AbstractC6951a.f30092w, 300);
        this.f1024d = AbstractC0264d.m1116f(context, AbstractC6951a.f30095z, 150);
        this.f1025e = AbstractC0264d.m1116f(context, AbstractC6951a.f30094y, 100);
    }
}
