package p071H7;

import java.util.Arrays;
import p035D7.AbstractC0371g;
import p035D7.InterfaceC0368d;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: H7.t */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1004t {

    /* JADX INFO: renamed from: a */
    private Object[] f3938a = new Object[8];

    /* JADX INFO: renamed from: b */
    private int[] f3939b;

    /* JADX INFO: renamed from: c */
    private int f3940c;

    /* JADX INFO: renamed from: H7.t$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a {

        /* JADX INFO: renamed from: a */
        public static final a f3941a = new a();

        private a() {
        }
    }

    public C1004t() {
        int[] iArr = new int[8];
        for (int i8 = 0; i8 < 8; i8++) {
            iArr[i8] = -1;
        }
        this.f3939b = iArr;
        this.f3940c = -1;
    }

    /* JADX INFO: renamed from: e */
    private final void m4367e() {
        int i8 = this.f3940c * 2;
        Object[] objArrCopyOf = Arrays.copyOf(this.f3938a, i8);
        AbstractC6232n.m31002d(objArrCopyOf, "copyOf(...)");
        this.f3938a = objArrCopyOf;
        int[] iArrCopyOf = Arrays.copyOf(this.f3939b, i8);
        AbstractC6232n.m31002d(iArrCopyOf, "copyOf(...)");
        this.f3939b = iArrCopyOf;
    }

    /* JADX INFO: renamed from: a */
    public final String m4368a() {
        StringBuilder sb = new StringBuilder();
        sb.append("$");
        int i8 = this.f3940c + 1;
        for (int i9 = 0; i9 < i8; i9++) {
            Object obj = this.f3938a[i9];
            if (obj instanceof InterfaceC0368d) {
                InterfaceC0368d interfaceC0368d = (InterfaceC0368d) obj;
                if (!AbstractC6232n.m30999a(interfaceC0368d.mo1627e(), AbstractC0371g.b.f1430a)) {
                    int i10 = this.f3939b[i9];
                    if (i10 >= 0) {
                        sb.append(".");
                        sb.append(interfaceC0368d.mo1629g(i10));
                    }
                } else if (this.f3939b[i9] != -1) {
                    sb.append("[");
                    sb.append(this.f3939b[i9]);
                    sb.append("]");
                }
            } else if (obj != a.f3941a) {
                sb.append("[");
                sb.append("'");
                sb.append(obj);
                sb.append("'");
                sb.append("]");
            }
        }
        String string = sb.toString();
        AbstractC6232n.m31002d(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: b */
    public final void m4369b() {
        int i8 = this.f3940c;
        int[] iArr = this.f3939b;
        if (iArr[i8] == -2) {
            iArr[i8] = -1;
            this.f3940c = i8 - 1;
        }
        int i9 = this.f3940c;
        if (i9 != -1) {
            this.f3940c = i9 - 1;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m4370c(InterfaceC0368d interfaceC0368d) {
        AbstractC6232n.m31003e(interfaceC0368d, "sd");
        int i8 = this.f3940c + 1;
        this.f3940c = i8;
        if (i8 == this.f3938a.length) {
            m4367e();
        }
        this.f3938a[i8] = interfaceC0368d;
    }

    /* JADX INFO: renamed from: d */
    public final void m4371d() {
        int[] iArr = this.f3939b;
        int i8 = this.f3940c;
        if (iArr[i8] == -2) {
            this.f3938a[i8] = a.f3941a;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m4372f(Object obj) {
        int[] iArr = this.f3939b;
        int i8 = this.f3940c;
        if (iArr[i8] != -2) {
            int i9 = i8 + 1;
            this.f3940c = i9;
            if (i9 == this.f3938a.length) {
                m4367e();
            }
        }
        Object[] objArr = this.f3938a;
        int i10 = this.f3940c;
        objArr[i10] = obj;
        this.f3939b[i10] = -2;
    }

    /* JADX INFO: renamed from: g */
    public final void m4373g(int i8) {
        this.f3939b[this.f3940c] = i8;
    }

    public String toString() {
        return m4368a();
    }
}
