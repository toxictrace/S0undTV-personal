package p226Z0;

import java.util.Arrays;
import p010B0.C0118I;
import p463y0.C7889x;
import p463y0.InterfaceC7880o;

/* JADX INFO: renamed from: Z0.Z */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC3010Z {

    /* JADX INFO: renamed from: Z0.Z$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f12551a;

        /* JADX INFO: renamed from: b */
        public final byte[] f12552b;

        /* JADX INFO: renamed from: c */
        public final int f12553c;

        /* JADX INFO: renamed from: d */
        public final int f12554d;

        public a(int i8, byte[] bArr, int i9, int i10) {
            this.f12551a = i8;
            this.f12552b = bArr;
            this.f12553c = i9;
            this.f12554d = i10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f12551a == aVar.f12551a && this.f12553c == aVar.f12553c && this.f12554d == aVar.f12554d && Arrays.equals(this.f12552b, aVar.f12552b)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (((((this.f12551a * 31) + Arrays.hashCode(this.f12552b)) * 31) + this.f12553c) * 31) + this.f12554d;
        }
    }

    /* JADX INFO: renamed from: a */
    int mo9801a(InterfaceC7880o interfaceC7880o, int i8, boolean z8, int i9);

    /* JADX INFO: renamed from: b */
    void mo9915b(long j8);

    /* JADX INFO: renamed from: c */
    void mo9917c(C7889x c7889x);

    /* JADX INFO: renamed from: d */
    void mo9802d(C0118I c0118i, int i8, int i9);

    /* JADX INFO: renamed from: e */
    void mo9803e(C0118I c0118i, int i8);

    /* JADX INFO: renamed from: f */
    void mo9804f(long j8, int i8, int i9, int i10, a aVar);

    /* JADX INFO: renamed from: g */
    int mo9805g(InterfaceC7880o interfaceC7880o, int i8, boolean z8);
}
