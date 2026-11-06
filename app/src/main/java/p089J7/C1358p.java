package p089J7;

import java.nio.charset.Charset;
import p276d8.C5926h;
import p305g7.AbstractC6232n;
import p379o7.C6807d;

/* JADX INFO: renamed from: J7.p */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1358p {

    /* JADX INFO: renamed from: a */
    public static final C1358p f5639a = new C1358p();

    private C1358p() {
    }

    /* JADX INFO: renamed from: a */
    public static final String m6103a(String str, String str2) {
        AbstractC6232n.m31003e(str, "username");
        AbstractC6232n.m31003e(str2, "password");
        return m6105c(str, str2, null, 4, null);
    }

    /* JADX INFO: renamed from: b */
    public static final String m6104b(String str, String str2, Charset charset) {
        AbstractC6232n.m31003e(str, "username");
        AbstractC6232n.m31003e(str2, "password");
        AbstractC6232n.m31003e(charset, "charset");
        return "Basic " + C5926h.m29776f(C5926h.f26436q.m29797c(str + ':' + str2, charset), false, 1, null);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ String m6105c(String str, String str2, Charset charset, int i8, Object obj) {
        if ((i8 & 4) != 0) {
            charset = C6807d.f29679g;
        }
        return m6104b(str, str2, charset);
    }
}
