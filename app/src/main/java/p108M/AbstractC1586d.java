package p108M;

import android.content.Context;
import android.net.Uri;
import android.os.Build;

/* JADX INFO: renamed from: M.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC1586d {
    /* JADX INFO: renamed from: a */
    public static AbstractC1587e.a m7418a(Context context, Uri uri) {
        return Build.VERSION.SDK_INT < 24 ? new AbstractC1587e.b(context, uri) : new AbstractC1587e.c(context, uri);
    }
}
