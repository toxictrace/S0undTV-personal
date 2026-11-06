package p082J0;

import android.net.Uri;
import java.io.IOException;
import java.util.Map;
import p028D0.C0291k;

/* JADX INFO: renamed from: J0.U */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1202U extends IOException {

    /* JADX INFO: renamed from: n */
    public final C0291k f4735n;

    /* JADX INFO: renamed from: o */
    public final Uri f4736o;

    /* JADX INFO: renamed from: p */
    public final Map f4737p;

    /* JADX INFO: renamed from: q */
    public final long f4738q;

    public C1202U(C0291k c0291k, Uri uri, Map map, long j8, Throwable th) {
        super(th);
        this.f4735n = c0291k;
        this.f4736o = uri;
        this.f4737p = map;
        this.f4738q = j8;
    }
}
