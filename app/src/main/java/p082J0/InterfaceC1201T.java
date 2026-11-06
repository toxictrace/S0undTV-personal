package p082J0;

import java.util.UUID;
import p145Q0.C2102y;

/* JADX INFO: renamed from: J0.T */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1201T {

    /* JADX INFO: renamed from: J0.T$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final byte[] f4731a;

        /* JADX INFO: renamed from: b */
        public final C2102y f4732b;

        /* JADX INFO: renamed from: J0.T$b$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class a {

            /* JADX INFO: renamed from: a */
            private final byte[] f4733a;

            /* JADX INFO: renamed from: b */
            private C2102y f4734b;

            public a(byte[] bArr) {
                this.f4733a = bArr;
            }

            /* JADX INFO: renamed from: c */
            public b m5298c() {
                return new b(this);
            }

            /* JADX INFO: renamed from: d */
            public a m5299d(C2102y c2102y) {
                this.f4734b = c2102y;
                return this;
            }
        }

        private b(a aVar) {
            this.f4731a = aVar.f4733a;
            this.f4732b = aVar.f4734b;
        }
    }

    /* JADX INFO: renamed from: a */
    b mo5288a(UUID uuid, InterfaceC1188F.d dVar);

    /* JADX INFO: renamed from: b */
    b mo5289b(UUID uuid, InterfaceC1188F.a aVar);
}
