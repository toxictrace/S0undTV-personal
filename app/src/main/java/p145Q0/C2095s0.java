package p145Q0;

import android.net.Uri;
import java.util.List;
import p095K4.AbstractC1451w;
import p463y0.C7849G;

/* JADX INFO: renamed from: Q0.s0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2095s0 extends C7849G {

    /* JADX INFO: renamed from: p */
    public final Uri f9003p;

    /* JADX INFO: renamed from: q */
    public final AbstractC1451w f9004q;

    public C2095s0(String str, Uri uri, List list) {
        super(str, null, false, 1);
        this.f9003p = uri;
        this.f9004q = AbstractC1451w.m6729x(list);
    }

    @Override // p463y0.C7849G, java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        if (this.f9004q.isEmpty()) {
            return message;
        }
        return message + "\nsniff failures: " + this.f9004q;
    }
}
