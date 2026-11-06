package p239a4;

import android.net.Uri;

/* JADX INFO: renamed from: a4.m0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3260m0 {

    /* JADX INFO: renamed from: a */
    private static final Uri f13222a;

    /* JADX INFO: renamed from: b */
    private static final Uri f13223b;

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f13224c = 0;

    static {
        Uri uri = Uri.parse("https://plus.google.com/");
        f13222a = uri;
        f13223b = uri.buildUpon().appendPath("circles").appendPath("find").build();
    }
}
