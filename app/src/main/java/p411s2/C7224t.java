package p411s2;

import android.net.NetworkRequest;
import p169S6.AbstractC2364j;
import p305g7.AbstractC6232n;
import p320i2.AbstractC6340v;

/* JADX INFO: renamed from: s2.t */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7224t {

    /* JADX INFO: renamed from: a */
    public static final C7224t f31373a = new C7224t();

    private C7224t() {
    }

    /* JADX INFO: renamed from: a */
    public static final NetworkRequest m34011a(int[] iArr, int[] iArr2) {
        AbstractC6232n.m31003e(iArr, "capabilities");
        AbstractC6232n.m31003e(iArr2, "transports");
        NetworkRequest.Builder builder = new NetworkRequest.Builder();
        for (int i8 : iArr) {
            try {
                builder.addCapability(i8);
            } catch (IllegalArgumentException e9) {
                AbstractC6340v.m31329e().mo31340l(C7228x.f31375b.m34021a(), "Ignoring adding capability '" + i8 + '\'', e9);
            }
        }
        for (int i9 : AbstractC7229y.f31378a) {
            if (!AbstractC2364j.m11024y(iArr, i9)) {
                try {
                    builder.removeCapability(i9);
                } catch (IllegalArgumentException e10) {
                    AbstractC6340v.m31329e().mo31340l(C7228x.f31375b.m34021a(), "Ignoring removing default capability '" + i9 + '\'', e10);
                }
            }
        }
        for (int i10 : iArr2) {
            builder.addTransportType(i10);
        }
        NetworkRequest networkRequestBuild = builder.build();
        AbstractC6232n.m31002d(networkRequestBuild, "networkRequest.build()");
        return networkRequestBuild;
    }

    /* JADX INFO: renamed from: b */
    public final C7228x m34012b(int[] iArr, int[] iArr2) {
        AbstractC6232n.m31003e(iArr, "capabilities");
        AbstractC6232n.m31003e(iArr2, "transports");
        return new C7228x(m34011a(iArr, iArr2));
    }

    /* JADX INFO: renamed from: c */
    public final boolean m34013c(NetworkRequest networkRequest, int i8) {
        AbstractC6232n.m31003e(networkRequest, "request");
        return networkRequest.hasCapability(i8);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m34014d(NetworkRequest networkRequest, int i8) {
        AbstractC6232n.m31003e(networkRequest, "request");
        return networkRequest.hasTransport(i8);
    }
}
