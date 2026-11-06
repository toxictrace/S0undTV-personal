package p161R7;

import java.net.Proxy;
import p089J7.C1329A;
import p089J7.C1334F;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: R7.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2303i {

    /* JADX INFO: renamed from: a */
    public static final C2303i f9671a = new C2303i();

    private C2303i() {
    }

    /* JADX INFO: renamed from: b */
    private final boolean m10757b(C1334F c1334f, Proxy.Type type) {
        return !c1334f.m5872h() && type == Proxy.Type.HTTP;
    }

    /* JADX INFO: renamed from: a */
    public final String m10758a(C1334F c1334f, Proxy.Type type) {
        AbstractC6232n.m31003e(c1334f, "request");
        AbstractC6232n.m31003e(type, "proxyType");
        StringBuilder sb = new StringBuilder();
        sb.append(c1334f.m5873i());
        sb.append(' ');
        C2303i c2303i = f9671a;
        if (c2303i.m10757b(c1334f, type)) {
            sb.append(c1334f.m5875k());
        } else {
            sb.append(c2303i.m10759c(c1334f.m5875k()));
        }
        sb.append(" HTTP/1.1");
        return sb.toString();
    }

    /* JADX INFO: renamed from: c */
    public final String m10759c(C1329A c1329a) {
        AbstractC6232n.m31003e(c1329a, "url");
        String strM5711c = c1329a.m5711c();
        String strM5713e = c1329a.m5713e();
        if (strM5713e == null) {
            return strM5711c;
        }
        return strM5711c + '?' + strM5713e;
    }
}
