package p082J0;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import p046F0.InterfaceC0452b;
import p064H0.C0767G1;

/* JADX INFO: renamed from: J0.F */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1188F {

    /* JADX INFO: renamed from: J0.F$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final byte[] f4708a;

        /* JADX INFO: renamed from: b */
        private final String f4709b;

        /* JADX INFO: renamed from: c */
        private final int f4710c;

        public a(byte[] bArr, String str, int i8) {
            this.f4708a = bArr;
            this.f4709b = str;
            this.f4710c = i8;
        }

        /* JADX INFO: renamed from: a */
        public byte[] m5259a() {
            return this.f4708a;
        }

        /* JADX INFO: renamed from: b */
        public String m5260b() {
            return this.f4709b;
        }
    }

    /* JADX INFO: renamed from: J0.F$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo5261a(InterfaceC1188F interfaceC1188F, byte[] bArr, int i8, int i9, byte[] bArr2);
    }

    /* JADX INFO: renamed from: J0.F$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface c {
        /* JADX INFO: renamed from: a */
        InterfaceC1188F mo5262a(UUID uuid);
    }

    /* JADX INFO: renamed from: J0.F$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class d {

        /* JADX INFO: renamed from: a */
        private final byte[] f4711a;

        /* JADX INFO: renamed from: b */
        private final String f4712b;

        public d(byte[] bArr, String str) {
            this.f4711a = bArr;
            this.f4712b = str;
        }

        /* JADX INFO: renamed from: a */
        public byte[] m5263a() {
            return this.f4711a;
        }

        /* JADX INFO: renamed from: b */
        public String m5264b() {
            return this.f4712b;
        }
    }

    /* JADX INFO: renamed from: a */
    Map mo5236a(byte[] bArr);

    /* JADX INFO: renamed from: b */
    void mo5237b();

    /* JADX INFO: renamed from: c */
    d mo5238c();

    /* JADX INFO: renamed from: d */
    void mo5239d(b bVar);

    /* JADX INFO: renamed from: e */
    InterfaceC0452b mo5240e(byte[] bArr);

    /* JADX INFO: renamed from: f */
    byte[] mo5241f();

    /* JADX INFO: renamed from: g */
    boolean mo5242g(byte[] bArr, String str);

    /* JADX INFO: renamed from: h */
    void mo5243h(byte[] bArr, byte[] bArr2);

    /* JADX INFO: renamed from: i */
    void mo5244i(byte[] bArr);

    /* JADX INFO: renamed from: j */
    byte[] mo5245j(byte[] bArr, byte[] bArr2);

    /* JADX INFO: renamed from: k */
    void mo5246k(byte[] bArr);

    /* JADX INFO: renamed from: l */
    a mo5247l(byte[] bArr, List list, int i8, HashMap map);

    /* JADX INFO: renamed from: m */
    void mo5248m(byte[] bArr, C0767G1 c0767g1);

    /* JADX INFO: renamed from: n */
    int mo5249n();
}
