package p075I2;

import java.io.Closeable;
import java.io.IOException;
import java.util.Arrays;
import p276d8.C5903Q;
import p276d8.C5920e;
import p276d8.C5926h;
import p276d8.InterfaceC5922f;
import p276d8.InterfaceC5924g;

/* JADX INFO: renamed from: I2.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1111c implements Closeable {

    /* JADX INFO: renamed from: t */
    private static final String[] f4393t = new String[128];

    /* JADX INFO: renamed from: n */
    int f4394n;

    /* JADX INFO: renamed from: o */
    int[] f4395o = new int[32];

    /* JADX INFO: renamed from: p */
    String[] f4396p = new String[32];

    /* JADX INFO: renamed from: q */
    int[] f4397q = new int[32];

    /* JADX INFO: renamed from: r */
    boolean f4398r;

    /* JADX INFO: renamed from: s */
    boolean f4399s;

    /* JADX INFO: renamed from: I2.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        final String[] f4400a;

        /* JADX INFO: renamed from: b */
        final C5903Q f4401b;

        private a(String[] strArr, C5903Q c5903q) {
            this.f4400a = strArr;
            this.f4401b = c5903q;
        }

        /* JADX INFO: renamed from: a */
        public static a m4974a(String... strArr) {
            try {
                C5926h[] c5926hArr = new C5926h[strArr.length];
                C5920e c5920e = new C5920e();
                for (int i8 = 0; i8 < strArr.length; i8++) {
                    AbstractC1111c.m4956n0(c5920e, strArr[i8]);
                    c5920e.readByte();
                    c5926hArr[i8] = c5920e.m29723H0();
                }
                return new a((String[]) strArr.clone(), C5903Q.m29585u(c5926hArr));
            } catch (IOException e9) {
                throw new AssertionError(e9);
            }
        }
    }

    /* JADX INFO: renamed from: I2.c$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum b {
        BEGIN_ARRAY,
        END_ARRAY,
        BEGIN_OBJECT,
        END_OBJECT,
        NAME,
        STRING,
        NUMBER,
        BOOLEAN,
        NULL,
        END_DOCUMENT
    }

    static {
        for (int i8 = 0; i8 <= 31; i8++) {
            f4393t[i8] = String.format("\\u%04x", Integer.valueOf(i8));
        }
        String[] strArr = f4393t;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
    }

    AbstractC1111c() {
    }

    /* JADX INFO: renamed from: X */
    public static AbstractC1111c m4954X(InterfaceC5924g interfaceC5924g) {
        return new C1113e(interfaceC5924g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:16:0x002b  */
    /* JADX INFO: renamed from: n0 */
    public static void m4956n0(InterfaceC5922f interfaceC5922f, String str) {
        String str2;
        String[] strArr = f4393t;
        interfaceC5922f.writeByte(34);
        int length = str.length();
        int i8 = 0;
        for (int i9 = 0; i9 < length; i9++) {
            char cCharAt = str.charAt(i9);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i8 < i9) {
                        interfaceC5922f.mo29630v0(str, i8, i9);
                    }
                    interfaceC5922f.mo29629m0(str2);
                    i8 = i9 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i8 < i9) {
                    interfaceC5922f.mo29630v0(str, i8, i9);
                }
                interfaceC5922f.mo29629m0(str2);
                i8 = i9 + 1;
            }
        }
        if (i8 < length) {
            interfaceC5922f.mo29630v0(str, i8, length);
        }
        interfaceC5922f.writeByte(34);
    }

    /* JADX INFO: renamed from: J */
    public abstract int mo4957J();

    /* JADX INFO: renamed from: O */
    public abstract String mo4958O();

    /* JADX INFO: renamed from: V */
    public abstract String mo4959V();

    /* JADX INFO: renamed from: Y */
    public abstract b mo4960Y();

    /* JADX INFO: renamed from: Z */
    final void m4961Z(int i8) {
        int i9 = this.f4394n;
        int[] iArr = this.f4395o;
        if (i9 == iArr.length) {
            if (i9 == 256) {
                throw new C1109a("Nesting too deep at " + m4966i());
            }
            this.f4395o = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f4396p;
            this.f4396p = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.f4397q;
            this.f4397q = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f4395o;
        int i10 = this.f4394n;
        this.f4394n = i10 + 1;
        iArr3[i10] = i8;
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo4962b();

    /* JADX INFO: renamed from: c */
    public abstract void mo4963c();

    /* JADX INFO: renamed from: c0 */
    public abstract int mo4964c0(a aVar);

    /* JADX INFO: renamed from: d0 */
    public abstract void mo4965d0();

    /* JADX INFO: renamed from: i */
    public final String m4966i() {
        return AbstractC1112d.m4976a(this.f4394n, this.f4395o, this.f4396p, this.f4397q);
    }

    /* JADX INFO: renamed from: k */
    public abstract void mo4967k();

    /* JADX INFO: renamed from: k0 */
    public abstract void mo4968k0();

    /* JADX INFO: renamed from: m */
    public abstract void mo4969m();

    /* JADX INFO: renamed from: n */
    public abstract boolean mo4970n();

    /* JADX INFO: renamed from: r */
    public abstract boolean mo4971r();

    /* JADX INFO: renamed from: v */
    public abstract double mo4972v();

    /* JADX INFO: renamed from: y0 */
    final C1110b m4973y0(String str) throws C1110b {
        throw new C1110b(str + " at path " + m4966i());
    }
}
