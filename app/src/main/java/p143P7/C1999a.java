package p143P7;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;
import p089J7.AbstractC1360r;
import p089J7.InterfaceC1361s;
import p169S6.AbstractC2364j;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: P7.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1999a implements InterfaceC1361s {

    /* JADX INFO: renamed from: c */
    public static final C1999a f8515c = new C1999a();

    private C1999a() {
    }

    @Override // p089J7.InterfaceC1361s
    /* JADX INFO: renamed from: a */
    public List mo6117a(String str) throws UnknownHostException {
        AbstractC6232n.m31003e(str, "hostname");
        try {
            InetAddress[] allByName = InetAddress.getAllByName(str);
            AbstractC6232n.m31002d(allByName, "getAllByName(...)");
            return AbstractC2364j.m11020T(allByName);
        } catch (NullPointerException e9) {
            UnknownHostException unknownHostException = new UnknownHostException("Broken system behaviour for dns lookup of " + str);
            unknownHostException.initCause(e9);
            throw unknownHostException;
        }
    }

    @Override // p089J7.InterfaceC1361s
    /* JADX INFO: renamed from: b */
    public /* synthetic */ InterfaceC1361s.a mo6118b(InterfaceC1361s.f fVar) {
        return AbstractC1360r.m6116a(this, fVar);
    }
}
