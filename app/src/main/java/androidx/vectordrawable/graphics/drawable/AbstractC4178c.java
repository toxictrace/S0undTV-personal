package androidx.vectordrawable.graphics.drawable;

import android.content.Context;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;

/* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4178c {
    /* JADX INFO: renamed from: a */
    public static Interpolator m21881a(Context context, int i8) {
        return AnimationUtils.loadInterpolator(context, i8);
    }
}
