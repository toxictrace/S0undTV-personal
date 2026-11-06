package p089J7;

import java.io.IOException;
import p223Y6.AbstractC2981b;
import p223Y6.InterfaceC2980a;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p379o7.AbstractC6817n;

/* JADX INFO: renamed from: J7.E */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC1333E {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2("h2"),
    H2_PRIOR_KNOWLEDGE("h2_prior_knowledge"),
    QUIC("quic"),
    HTTP_3("h3");


    /* JADX INFO: renamed from: n */
    private final String f5325n;

    /* JADX INFO: renamed from: x */
    private static final /* synthetic */ InterfaceC2980a f5324x = AbstractC2981b.m13799a(m5862b());

    /* JADX INFO: renamed from: o */
    public static final a f5315o = new a(null);

    /* JADX INFO: renamed from: J7.E$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final EnumC1333E m5864a(String str) throws IOException {
            AbstractC6232n.m31003e(str, "protocol");
            EnumC1333E enumC1333E = EnumC1333E.HTTP_1_0;
            if (AbstractC6232n.m30999a(str, enumC1333E.f5325n)) {
                return enumC1333E;
            }
            EnumC1333E enumC1333E2 = EnumC1333E.HTTP_1_1;
            if (AbstractC6232n.m30999a(str, enumC1333E2.f5325n)) {
                return enumC1333E2;
            }
            EnumC1333E enumC1333E3 = EnumC1333E.H2_PRIOR_KNOWLEDGE;
            if (AbstractC6232n.m30999a(str, enumC1333E3.f5325n)) {
                return enumC1333E3;
            }
            EnumC1333E enumC1333E4 = EnumC1333E.HTTP_2;
            if (AbstractC6232n.m30999a(str, enumC1333E4.f5325n)) {
                return enumC1333E4;
            }
            EnumC1333E enumC1333E5 = EnumC1333E.SPDY_3;
            if (AbstractC6232n.m30999a(str, enumC1333E5.f5325n)) {
                return enumC1333E5;
            }
            EnumC1333E enumC1333E6 = EnumC1333E.QUIC;
            if (AbstractC6232n.m30999a(str, enumC1333E6.f5325n)) {
                return enumC1333E6;
            }
            EnumC1333E enumC1333E7 = EnumC1333E.HTTP_3;
            if (AbstractC6817n.m32633N(str, enumC1333E7.f5325n, false, 2, null)) {
                return enumC1333E7;
            }
            throw new IOException("Unexpected protocol: " + str);
        }

        private a() {
        }
    }

    EnumC1333E(String str) {
        this.f5325n = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f5325n;
    }
}
