package p127O0;

import p319i1.InterfaceC6291c;
import p328j1.C6410b;
import p337k1.C6516b;
import p355m1.C6604a;
import p364n1.C6696i;
import p383p1.C6843c;
import p463y0.C7889x;

/* JADX INFO: renamed from: O0.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1773a {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC1773a f7811a = new a();

    /* JADX INFO: renamed from: O0.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements InterfaceC1773a {
        a() {
        }

        @Override // p127O0.InterfaceC1773a
        /* JADX INFO: renamed from: a */
        public boolean mo8447a(C7889x c7889x) {
            String str = c7889x.f34893q;
            return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str);
        }

        @Override // p127O0.InterfaceC1773a
        /* JADX INFO: renamed from: b */
        public InterfaceC6291c mo8448b(C7889x c7889x) {
            String str = c7889x.f34893q;
            if (str != null) {
                switch (str) {
                    case "application/vnd.dvb.ait":
                        return new C6410b();
                    case "application/x-icy":
                        return new C6604a();
                    case "application/id3":
                        return new C6696i();
                    case "application/x-emsg":
                        return new C6516b();
                    case "application/x-scte35":
                        return new C6843c();
                }
            }
            throw new IllegalArgumentException("Attempted to create decoder for unsupported MIME type: " + str);
        }
    }

    /* JADX INFO: renamed from: a */
    boolean mo8447a(C7889x c7889x);

    /* JADX INFO: renamed from: b */
    InterfaceC6291c mo8448b(C7889x c7889x);
}
