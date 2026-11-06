package p204W5;

import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.ArrayList;
import org.joda.time.DateTimeConstants;

/* JADX INFO: renamed from: W5.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2710n implements InterfaceC2705i {

    /* JADX INFO: renamed from: a */
    private final int[] f11394a;

    /* JADX INFO: renamed from: b */
    private final int f11395b;

    /* JADX INFO: renamed from: W5.n$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b {

        /* JADX INFO: renamed from: a */
        private final char f11396a;

        /* JADX INFO: renamed from: b */
        private final int f11397b;

        /* JADX INFO: renamed from: c */
        private final b f11398c;

        /* JADX INFO: renamed from: d */
        private final int f11399d;

        /* JADX INFO: renamed from: e */
        boolean m12780e() {
            return this.f11396a == 1000;
        }

        private b(char c9, C2704h c2704h, int i8, b bVar, int i9) {
            char c10 = c9 == i9 ? (char) 1000 : c9;
            this.f11396a = c10;
            this.f11397b = i8;
            this.f11398c = bVar;
            int length = c10 == 1000 ? 1 : c2704h.m12745b(c9, i8).length;
            length = (bVar == null ? 0 : bVar.f11397b) != i8 ? length + 3 : length;
            this.f11399d = bVar != null ? length + bVar.f11399d : length;
        }
    }

    public C2710n(String str, Charset charset, int i8) {
        this.f11395b = i8;
        C2704h c2704h = new C2704h(str, charset, i8);
        if (c2704h.m12750g() != 1) {
            this.f11394a = m12772e(str, c2704h, i8);
            return;
        }
        this.f11394a = new int[str.length()];
        for (int i9 = 0; i9 < this.f11394a.length; i9++) {
            char cCharAt = str.charAt(i9);
            int[] iArr = this.f11394a;
            if (cCharAt == i8) {
                cCharAt = 1000;
            }
            iArr[i9] = cCharAt;
        }
    }

    /* JADX INFO: renamed from: c */
    static void m12770c(b[][] bVarArr, int i8, b bVar) {
        if (bVarArr[i8][bVar.f11397b] == null || bVarArr[i8][bVar.f11397b].f11399d > bVar.f11399d) {
            bVarArr[i8][bVar.f11397b] = bVar;
        }
    }

    /* JADX INFO: renamed from: d */
    static void m12771d(String str, C2704h c2704h, b[][] bVarArr, int i8, b bVar, int i9) {
        int i10;
        int iM12749f;
        C2704h c2704h2;
        b bVar2;
        int i11;
        char cCharAt = str.charAt(i8);
        int iM12750g = c2704h.m12750g();
        if (c2704h.m12749f() < 0 || !(cCharAt == i9 || c2704h.m12744a(cCharAt, c2704h.m12749f()))) {
            i10 = iM12750g;
            iM12749f = 0;
        } else {
            iM12749f = c2704h.m12749f();
            i10 = iM12749f + 1;
        }
        int i12 = iM12749f;
        while (i12 < i10) {
            if (cCharAt == i9 || c2704h.m12744a(cCharAt, i12)) {
                c2704h2 = c2704h;
                bVar2 = bVar;
                i11 = i9;
                m12770c(bVarArr, i8 + 1, new b(cCharAt, c2704h2, i12, bVar2, i11));
            } else {
                c2704h2 = c2704h;
                bVar2 = bVar;
                i11 = i9;
            }
            i12++;
            c2704h = c2704h2;
            bVar = bVar2;
            i9 = i11;
        }
    }

    /* JADX INFO: renamed from: e */
    static int[] m12772e(String str, C2704h c2704h, int i8) {
        int length = str.length();
        b[][] bVarArr = (b[][]) Array.newInstance((Class<?>) b.class, length + 1, c2704h.m12750g());
        m12771d(str, c2704h, bVarArr, 0, null, i8);
        for (int i9 = 1; i9 <= length; i9++) {
            for (int i10 = 0; i10 < c2704h.m12750g(); i10++) {
                b bVar = bVarArr[i9][i10];
                if (bVar != null && i9 < length) {
                    m12771d(str, c2704h, bVarArr, i9, bVar, i8);
                }
            }
            for (int i11 = 0; i11 < c2704h.m12750g(); i11++) {
                bVarArr[i9 - 1][i11] = null;
            }
        }
        int i12 = -1;
        int i13 = Integer.MAX_VALUE;
        for (int i14 = 0; i14 < c2704h.m12750g(); i14++) {
            b bVar2 = bVarArr[length][i14];
            if (bVar2 != null && bVar2.f11399d < i13) {
                i13 = bVar2.f11399d;
                i12 = i14;
            }
        }
        if (i12 < 0) {
            throw new IllegalStateException("Failed to encode \"" + str + "\"");
        }
        ArrayList arrayList = new ArrayList();
        for (b bVar3 = bVarArr[length][i12]; bVar3 != null; bVar3 = bVar3.f11398c) {
            if (bVar3.m12780e()) {
                arrayList.add(0, Integer.valueOf(DateTimeConstants.MILLIS_PER_SECOND));
            } else {
                byte[] bArrM12745b = c2704h.m12745b(bVar3.f11396a, bVar3.f11397b);
                for (int length2 = bArrM12745b.length - 1; length2 >= 0; length2--) {
                    arrayList.add(0, Integer.valueOf(bArrM12745b[length2] & 255));
                }
            }
            if ((bVar3.f11398c == null ? 0 : bVar3.f11398c.f11397b) != bVar3.f11397b) {
                arrayList.add(0, Integer.valueOf(c2704h.m12748e(bVar3.f11397b) + 256));
            }
        }
        int size = arrayList.size();
        int[] iArr = new int[size];
        for (int i15 = 0; i15 < size; i15++) {
            iArr[i15] = ((Integer) arrayList.get(i15)).intValue();
        }
        return iArr;
    }

    @Override // p204W5.InterfaceC2705i
    /* JADX INFO: renamed from: a */
    public int mo12751a(int i8) {
        if (i8 < 0 || i8 >= length()) {
            throw new IndexOutOfBoundsException("" + i8);
        }
        if (mo12752b(i8)) {
            return this.f11394a[i8] - 256;
        }
        throw new IllegalArgumentException("value at " + i8 + " is not an ECI but a character");
    }

    @Override // p204W5.InterfaceC2705i
    /* JADX INFO: renamed from: b */
    public boolean mo12752b(int i8) {
        if (i8 >= 0 && i8 < length()) {
            int i9 = this.f11394a[i8];
            return i9 > 255 && i9 <= 999;
        }
        throw new IndexOutOfBoundsException("" + i8);
    }

    @Override // p204W5.InterfaceC2705i
    public char charAt(int i8) {
        if (i8 < 0 || i8 >= length()) {
            throw new IndexOutOfBoundsException("" + i8);
        }
        if (!mo12752b(i8)) {
            return (char) (m12775h(i8) ? this.f11395b : this.f11394a[i8]);
        }
        throw new IllegalArgumentException("value at " + i8 + " is not a character but an ECI");
    }

    /* JADX INFO: renamed from: f */
    public int m12773f() {
        return this.f11395b;
    }

    /* JADX INFO: renamed from: g */
    public boolean m12774g(int i8, int i9) {
        if ((i8 + i9) - 1 >= this.f11394a.length) {
            return false;
        }
        for (int i10 = 0; i10 < i9; i10++) {
            if (mo12752b(i8 + i10)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: h */
    public boolean m12775h(int i8) {
        if (i8 >= 0 && i8 < length()) {
            return this.f11394a[i8] == 1000;
        }
        throw new IndexOutOfBoundsException("" + i8);
    }

    @Override // p204W5.InterfaceC2705i
    public int length() {
        return this.f11394a.length;
    }

    @Override // p204W5.InterfaceC2705i
    public CharSequence subSequence(int i8, int i9) {
        if (i8 < 0 || i8 > i9 || i9 > length()) {
            throw new IndexOutOfBoundsException("" + i8);
        }
        StringBuilder sb = new StringBuilder();
        while (i8 < i9) {
            if (mo12752b(i8)) {
                throw new IllegalArgumentException("value at " + i8 + " is not a character but an ECI");
            }
            sb.append(charAt(i8));
            i8++;
        }
        return sb;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i8 = 0; i8 < length(); i8++) {
            if (i8 > 0) {
                sb.append(", ");
            }
            if (mo12752b(i8)) {
                sb.append("ECI(");
                sb.append(mo12751a(i8));
                sb.append(')');
            } else if (charAt(i8) < 128) {
                sb.append('\'');
                sb.append(charAt(i8));
                sb.append('\'');
            } else {
                sb.append((int) charAt(i8));
            }
        }
        return sb.toString();
    }
}
