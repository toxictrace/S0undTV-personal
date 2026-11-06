package p446w1;

import java.util.Objects;
import p002A1.C0014b;
import p011B1.C0178a;
import p020C1.C0245d;
import p029D1.C0307a;
import p038E1.C0374a;
import p047F1.C0463a;
import p047F1.C0469g;
import p463y0.C7889x;
import p464y1.C7892a;
import p473z1.C7976a;

/* JADX INFO: renamed from: w1.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7667h implements InterfaceC7679t.a {
    @Override // p446w1.InterfaceC7679t.a
    /* JADX INFO: renamed from: a */
    public boolean mo35333a(C7889x c7889x) {
        String str = c7889x.f34893q;
        return Objects.equals(str, "text/x-ssa") || Objects.equals(str, "text/vtt") || Objects.equals(str, "application/x-mp4-vtt") || Objects.equals(str, "application/x-subrip") || Objects.equals(str, "application/x-quicktime-tx3g") || Objects.equals(str, "application/pgs") || Objects.equals(str, "application/vobsub") || Objects.equals(str, "application/dvbsubs") || Objects.equals(str, "application/ttml+xml");
    }

    @Override // p446w1.InterfaceC7679t.a
    /* JADX INFO: renamed from: b */
    public InterfaceC7679t mo35334b(C7889x c7889x) {
        String str = c7889x.f34893q;
        if (str != null) {
            switch (str) {
                case "application/dvbsubs":
                    return new C7892a(c7889x.f34896t);
                case "application/pgs":
                    return new C7976a();
                case "application/x-mp4-vtt":
                    return new C0463a();
                case "text/vtt":
                    return new C0469g();
                case "application/x-quicktime-tx3g":
                    return new C0307a(c7889x.f34896t);
                case "text/x-ssa":
                    return new C0014b(c7889x.f34896t);
                case "application/vobsub":
                    return new C0374a(c7889x.f34896t);
                case "application/x-subrip":
                    return new C0178a();
                case "application/ttml+xml":
                    return new C0245d();
            }
        }
        throw new IllegalArgumentException("Unsupported MIME type: " + str);
    }

    @Override // p446w1.InterfaceC7679t.a
    /* JADX INFO: renamed from: c */
    public int mo35335c(C7889x c7889x) {
        String str = c7889x.f34893q;
        if (str != null) {
            switch (str) {
                case "application/dvbsubs":
                case "application/pgs":
                case "application/x-mp4-vtt":
                    return 2;
                case "text/vtt":
                    return 1;
                case "application/x-quicktime-tx3g":
                    return 2;
                case "text/x-ssa":
                    return 1;
                case "application/vobsub":
                    return 2;
                case "application/x-subrip":
                case "application/ttml+xml":
                    return 1;
            }
        }
        throw new IllegalArgumentException("Unsupported MIME type: " + str);
    }
}
