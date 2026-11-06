package p098K7;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p089J7.C1368z;
import p160R6.AbstractC2287s;
import p160R6.C2282n;
import p169S6.AbstractC2364j;
import p169S6.AbstractC2370p;
import p232Z6.AbstractC3123c;
import p305g7.AbstractC6221c;
import p305g7.AbstractC6232n;
import p379o7.AbstractC6804a;
import p379o7.AbstractC6817n;

/* JADX INFO: renamed from: K7.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1486g {
    /* JADX INFO: renamed from: a */
    private static final String m6881a(char c9) {
        String string = Integer.toString(c9, AbstractC6804a.m32564a(16));
        AbstractC6232n.m31002d(string, "toString(...)");
        if (string.length() >= 2) {
            return string;
        }
        return '0' + string;
    }

    /* JADX INFO: renamed from: b */
    public static final C1368z.a m6882b(C1368z.a aVar, String str, String str2) {
        AbstractC6232n.m31003e(aVar, "<this>");
        AbstractC6232n.m31003e(str, "name");
        AbstractC6232n.m31003e(str2, "value");
        m6898r(str);
        m6899s(str2, str);
        m6883c(aVar, str, str2);
        return aVar;
    }

    /* JADX INFO: renamed from: c */
    public static final C1368z.a m6883c(C1368z.a aVar, String str, String str2) {
        AbstractC6232n.m31003e(aVar, "<this>");
        AbstractC6232n.m31003e(str, "name");
        AbstractC6232n.m31003e(str2, "value");
        aVar.m6188f().add(str);
        aVar.m6188f().add(AbstractC6817n.m32532X0(str2).toString());
        return aVar;
    }

    /* JADX INFO: renamed from: d */
    public static final C1368z m6884d(C1368z.a aVar) {
        AbstractC6232n.m31003e(aVar, "<this>");
        return new C1368z((String[]) aVar.m6188f().toArray(new String[0]));
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m6885e(C1368z c1368z, Object obj) {
        AbstractC6232n.m31003e(c1368z, "<this>");
        return (obj instanceof C1368z) && Arrays.equals(c1368z.m6177d(), ((C1368z) obj).m6177d());
    }

    /* JADX INFO: renamed from: f */
    public static final String m6886f(C1368z.a aVar, String str) {
        AbstractC6232n.m31003e(aVar, "<this>");
        AbstractC6232n.m31003e(str, "name");
        int size = aVar.m6188f().size() - 2;
        int iM14228b = AbstractC3123c.m14228b(size, 0, -2);
        if (iM14228b > size) {
            return null;
        }
        while (!AbstractC6817n.m32622C(str, (String) aVar.m6188f().get(size), true)) {
            if (size == iM14228b) {
                return null;
            }
            size -= 2;
        }
        return (String) aVar.m6188f().get(size + 1);
    }

    /* JADX INFO: renamed from: g */
    public static final int m6887g(C1368z c1368z) {
        AbstractC6232n.m31003e(c1368z, "<this>");
        return Arrays.hashCode(c1368z.m6177d());
    }

    /* JADX INFO: renamed from: h */
    public static final String m6888h(String[] strArr, String str) {
        AbstractC6232n.m31003e(strArr, "namesAndValues");
        AbstractC6232n.m31003e(str, "name");
        int length = strArr.length - 2;
        int iM14228b = AbstractC3123c.m14228b(length, 0, -2);
        if (iM14228b > length) {
            return null;
        }
        while (!AbstractC6817n.m32622C(str, strArr[length], true)) {
            if (length == iM14228b) {
                return null;
            }
            length -= 2;
        }
        return strArr[length + 1];
    }

    /* JADX INFO: renamed from: i */
    public static final C1368z m6889i(String... strArr) {
        AbstractC6232n.m31003e(strArr, "inputNamesAndValues");
        if (strArr.length % 2 != 0) {
            throw new IllegalArgumentException("Expected alternating header names and values");
        }
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        int length = strArr2.length;
        int i8 = 0;
        for (int i9 = 0; i9 < length; i9++) {
            if (strArr2[i9] == null) {
                throw new IllegalArgumentException("Headers cannot be null");
            }
            strArr2[i9] = AbstractC6817n.m32532X0(strArr[i9]).toString();
        }
        int iM14228b = AbstractC3123c.m14228b(0, strArr2.length - 1, 2);
        if (iM14228b >= 0) {
            while (true) {
                String str = strArr2[i8];
                String str2 = strArr2[i8 + 1];
                m6898r(str);
                m6899s(str2, str);
                if (i8 == iM14228b) {
                    break;
                }
                i8 += 2;
            }
        }
        return new C1368z(strArr2);
    }

    /* JADX INFO: renamed from: j */
    public static final Iterator m6890j(C1368z c1368z) {
        AbstractC6232n.m31003e(c1368z, "<this>");
        int size = c1368z.size();
        C2282n[] c2282nArr = new C2282n[size];
        for (int i8 = 0; i8 < size; i8++) {
            c2282nArr[i8] = AbstractC2287s.m10704a(c1368z.m6178e(i8), c1368z.m6181m(i8));
        }
        return AbstractC6221c.m30975a(c2282nArr);
    }

    /* JADX INFO: renamed from: k */
    public static final String m6891k(C1368z c1368z, int i8) {
        AbstractC6232n.m31003e(c1368z, "<this>");
        String str = (String) AbstractC2364j.m11005E(c1368z.m6177d(), i8 * 2);
        if (str != null) {
            return str;
        }
        throw new IndexOutOfBoundsException("name[" + i8 + ']');
    }

    /* JADX INFO: renamed from: l */
    public static final C1368z.a m6892l(C1368z c1368z) {
        AbstractC6232n.m31003e(c1368z, "<this>");
        C1368z.a aVar = new C1368z.a();
        AbstractC2370p.m11057z(aVar.m6188f(), c1368z.m6177d());
        return aVar;
    }

    /* JADX INFO: renamed from: m */
    public static final C1368z.a m6893m(C1368z.a aVar, String str) {
        AbstractC6232n.m31003e(aVar, "<this>");
        AbstractC6232n.m31003e(str, "name");
        int i8 = 0;
        while (i8 < aVar.m6188f().size()) {
            if (AbstractC6817n.m32622C(str, (String) aVar.m6188f().get(i8), true)) {
                aVar.m6188f().remove(i8);
                aVar.m6188f().remove(i8);
                i8 -= 2;
            }
            i8 += 2;
        }
        return aVar;
    }

    /* JADX INFO: renamed from: n */
    public static final C1368z.a m6894n(C1368z.a aVar, String str, String str2) {
        AbstractC6232n.m31003e(aVar, "<this>");
        AbstractC6232n.m31003e(str, "name");
        AbstractC6232n.m31003e(str2, "value");
        m6898r(str);
        m6899s(str2, str);
        aVar.m6189g(str);
        m6883c(aVar, str, str2);
        return aVar;
    }

    /* JADX INFO: renamed from: o */
    public static final String m6895o(C1368z c1368z) {
        AbstractC6232n.m31003e(c1368z, "<this>");
        StringBuilder sb = new StringBuilder();
        int size = c1368z.size();
        for (int i8 = 0; i8 < size; i8++) {
            String strM6178e = c1368z.m6178e(i8);
            String strM6181m = c1368z.m6181m(i8);
            sb.append(strM6178e);
            sb.append(": ");
            if (AbstractC1489j.m6944y(strM6178e)) {
                strM6181m = "██";
            }
            sb.append(strM6181m);
            sb.append("\n");
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: p */
    public static final String m6896p(C1368z c1368z, int i8) {
        AbstractC6232n.m31003e(c1368z, "<this>");
        String str = (String) AbstractC2364j.m11005E(c1368z.m6177d(), (i8 * 2) + 1);
        if (str != null) {
            return str;
        }
        throw new IndexOutOfBoundsException("value[" + i8 + ']');
    }

    /* JADX INFO: renamed from: q */
    public static final List m6897q(C1368z c1368z, String str) {
        AbstractC6232n.m31003e(c1368z, "<this>");
        AbstractC6232n.m31003e(str, "name");
        int size = c1368z.size();
        List listUnmodifiableList = null;
        ArrayList arrayList = null;
        for (int i8 = 0; i8 < size; i8++) {
            if (AbstractC6817n.m32622C(str, c1368z.m6178e(i8), true)) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(c1368z.m6181m(i8));
            }
        }
        if (arrayList != null) {
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
            AbstractC6232n.m31002d(listUnmodifiableList, "unmodifiableList(...)");
        }
        return listUnmodifiableList == null ? AbstractC2370p.m11036j() : listUnmodifiableList;
    }

    /* JADX INFO: renamed from: r */
    public static final void m6898r(String str) {
        AbstractC6232n.m31003e(str, "name");
        if (str.length() <= 0) {
            throw new IllegalArgumentException("name is empty");
        }
        int length = str.length();
        for (int i8 = 0; i8 < length; i8++) {
            char cCharAt = str.charAt(i8);
            if ('!' > cCharAt || cCharAt >= 127) {
                throw new IllegalArgumentException(("Unexpected char 0x" + m6881a(cCharAt) + " at " + i8 + " in header name: " + str).toString());
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public static final void m6899s(String str, String str2) {
        AbstractC6232n.m31003e(str, "value");
        AbstractC6232n.m31003e(str2, "name");
        int length = str.length();
        for (int i8 = 0; i8 < length; i8++) {
            char cCharAt = str.charAt(i8);
            if (cCharAt != '\t' && (' ' > cCharAt || cCharAt >= 127)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Unexpected char 0x");
                sb.append(m6881a(cCharAt));
                sb.append(" at ");
                sb.append(i8);
                sb.append(" in ");
                sb.append(str2);
                sb.append(" value");
                sb.append(AbstractC1489j.m6944y(str2) ? "" : ": " + str);
                throw new IllegalArgumentException(sb.toString().toString());
            }
        }
    }
}
