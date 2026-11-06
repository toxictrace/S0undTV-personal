package p411s2;

import android.net.NetworkRequest;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: s2.w */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C7227w {

    /* JADX INFO: renamed from: a */
    public static final C7227w f31374a = new C7227w();

    private C7227w() {
    }

    /* JADX INFO: renamed from: a */
    public final int[] m34017a(NetworkRequest networkRequest) {
        AbstractC6232n.m31003e(networkRequest, "request");
        int[] capabilities = networkRequest.getCapabilities();
        AbstractC6232n.m31002d(capabilities, "request.capabilities");
        return capabilities;
    }

    /* JADX INFO: renamed from: b */
    public final int[] m34018b(NetworkRequest networkRequest) {
        AbstractC6232n.m31003e(networkRequest, "request");
        int[] transportTypes = networkRequest.getTransportTypes();
        AbstractC6232n.m31002d(transportTypes, "request.transportTypes");
        return transportTypes;
    }
}
