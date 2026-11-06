package p163S0;

import java.util.Objects;
import p446w1.C7667h;
import p446w1.InterfaceC7671l;
import p446w1.InterfaceC7679t;
import p455x1.C7758a;
import p455x1.C7760c;
import p463y0.C7889x;

/* JADX INFO: renamed from: S0.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2318g {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC2318g f9690a = new a();

    /* JADX INFO: renamed from: S0.g$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements InterfaceC2318g {

        /* JADX INFO: renamed from: b */
        private final C7667h f9691b = new C7667h();

        a() {
        }

        @Override // p163S0.InterfaceC2318g
        /* JADX INFO: renamed from: a */
        public boolean mo10804a(C7889x c7889x) {
            String str = c7889x.f34893q;
            return this.f9691b.mo35333a(c7889x) || Objects.equals(str, "application/cea-608") || Objects.equals(str, "application/x-mp4-cea-608") || Objects.equals(str, "application/cea-708");
        }

        @Override // p163S0.InterfaceC2318g
        /* JADX INFO: renamed from: b */
        public InterfaceC7671l mo10805b(C7889x c7889x) {
            String str = c7889x.f34893q;
            if (str != null) {
                switch (str) {
                    case "application/x-mp4-cea-608":
                    case "application/cea-608":
                        return new C7758a(str, c7889x.f34871Q, 16000L);
                    case "application/cea-708":
                        return new C7760c(c7889x.f34871Q, c7889x.f34896t);
                }
            }
            if (!this.f9691b.mo35333a(c7889x)) {
                throw new IllegalArgumentException("Attempted to create decoder for unsupported MIME type: " + str);
            }
            InterfaceC7679t interfaceC7679tMo35334b = this.f9691b.mo35334b(c7889x);
            return new C2313b(interfaceC7679tMo35334b.getClass().getSimpleName() + "Decoder", interfaceC7679tMo35334b);
        }
    }

    /* JADX INFO: renamed from: a */
    boolean mo10804a(C7889x c7889x);

    /* JADX INFO: renamed from: b */
    InterfaceC7671l mo10805b(C7889x c7889x);
}
