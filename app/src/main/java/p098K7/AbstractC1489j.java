package p098K7;

import java.io.Closeable;
import java.io.EOFException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import p160R6.AbstractC2269a;
import p160R6.C2267A;
import p169S6.AbstractC2364j;
import p169S6.AbstractC2370p;
import p276d8.AbstractC5932l;
import p276d8.C5903Q;
import p276d8.C5906U;
import p276d8.C5920e;
import p276d8.C5926h;
import p276d8.InterfaceC5917c0;
import p276d8.InterfaceC5922f;
import p276d8.InterfaceC5924g;
import p305g7.AbstractC6232n;
import p379o7.AbstractC6817n;

/* JADX INFO: renamed from: K7.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1489j {

    /* JADX INFO: renamed from: a */
    public static final byte[] f6143a = new byte[0];

    /* JADX INFO: renamed from: b */
    private static final C5903Q f6144b;

    static {
        C5903Q.a aVar = C5903Q.f26369q;
        C5926h.a aVar2 = C5926h.f26436q;
        f6144b = aVar.m29595d(aVar2.m29796b("efbbbf"), aVar2.m29796b("feff"), aVar2.m29796b("fffe0000"), aVar2.m29796b("fffe"), aVar2.m29796b("0000feff"));
    }

    /* JADX INFO: renamed from: A */
    public static final int m6912A(InterfaceC5924g interfaceC5924g) {
        AbstractC6232n.m31003e(interfaceC5924g, "<this>");
        return m6921b(interfaceC5924g.readByte(), 255) | (m6921b(interfaceC5924g.readByte(), 255) << 16) | (m6921b(interfaceC5924g.readByte(), 255) << 8);
    }

    /* JADX INFO: renamed from: B */
    public static final int m6913B(C5920e c5920e, byte b9) throws EOFException {
        AbstractC6232n.m31003e(c5920e, "<this>");
        int i8 = 0;
        while (!c5920e.mo29638M() && c5920e.m29732X(0L) == b9) {
            i8++;
            c5920e.readByte();
        }
        return i8;
    }

    /* JADX INFO: renamed from: C */
    public static final long m6914C(String str, long j8) {
        AbstractC6232n.m31003e(str, "<this>");
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return j8;
        }
    }

    /* JADX INFO: renamed from: D */
    public static final int m6915D(String str, int i8) {
        if (str != null) {
            try {
                long j8 = Long.parseLong(str);
                if (j8 > 2147483647L) {
                    return Integer.MAX_VALUE;
                }
                if (j8 < 0) {
                    return 0;
                }
                return (int) j8;
            } catch (NumberFormatException unused) {
            }
        }
        return i8;
    }

    /* JADX INFO: renamed from: E */
    public static final String m6916E(String str, int i8, int i9) {
        AbstractC6232n.m31003e(str, "<this>");
        int iM6936q = m6936q(str, i8, i9);
        String strSubstring = str.substring(iM6936q, m6938s(str, iM6936q, i9));
        AbstractC6232n.m31002d(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: F */
    public static /* synthetic */ String m6917F(String str, int i8, int i9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i8 = 0;
        }
        if ((i10 & 2) != 0) {
            i9 = str.length();
        }
        return m6916E(str, i8, i9);
    }

    /* JADX INFO: renamed from: G */
    public static final Throwable m6918G(Exception exc, List list) {
        AbstractC6232n.m31003e(exc, "<this>");
        AbstractC6232n.m31003e(list, "suppressed");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC2269a.m10681a(exc, (Exception) it.next());
        }
        return exc;
    }

    /* JADX INFO: renamed from: H */
    public static final void m6919H(InterfaceC5922f interfaceC5922f, int i8) {
        AbstractC6232n.m31003e(interfaceC5922f, "<this>");
        interfaceC5922f.writeByte((i8 >>> 16) & 255);
        interfaceC5922f.writeByte((i8 >>> 8) & 255);
        interfaceC5922f.writeByte(i8 & 255);
    }

    /* JADX INFO: renamed from: a */
    public static final void m6920a(List list, Object obj) {
        AbstractC6232n.m31003e(list, "<this>");
        if (list.contains(obj)) {
            return;
        }
        list.add(obj);
    }

    /* JADX INFO: renamed from: b */
    public static final int m6921b(byte b9, int i8) {
        return b9 & i8;
    }

    /* JADX INFO: renamed from: c */
    public static final int m6922c(short s8, int i8) {
        return s8 & i8;
    }

    /* JADX INFO: renamed from: d */
    public static final long m6923d(int i8, long j8) {
        return j8 & ((long) i8);
    }

    /* JADX INFO: renamed from: e */
    public static final void m6924e(long j8, long j9, long j10) {
        if ((j9 | j10) < 0 || j9 > j8 || j8 - j9 < j10) {
            throw new ArrayIndexOutOfBoundsException("length=" + j8 + ", offset=" + j9 + ", count=" + j9);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m6925f(Closeable closeable) {
        AbstractC6232n.m31003e(closeable, "<this>");
        try {
            closeable.close();
        } catch (RuntimeException e9) {
            throw e9;
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: g */
    public static final String[] m6926g(String[] strArr, String str) {
        AbstractC6232n.m31003e(strArr, "<this>");
        AbstractC6232n.m31003e(str, "value");
        Object[] objArrCopyOf = Arrays.copyOf(strArr, strArr.length + 1);
        AbstractC6232n.m31002d(objArrCopyOf, "copyOf(...)");
        String[] strArr2 = (String[]) objArrCopyOf;
        strArr2[AbstractC2364j.m11004D(strArr2)] = str;
        return strArr2;
    }

    /* JADX INFO: renamed from: h */
    public static final void m6927h(AbstractC5932l abstractC5932l, C5906U c5906u) throws IOException {
        AbstractC6232n.m31003e(abstractC5932l, "<this>");
        AbstractC6232n.m31003e(c5906u, "directory");
        try {
            IOException iOException = null;
            for (C5906U c5906u2 : abstractC5932l.mo29804V(c5906u)) {
                try {
                    if (abstractC5932l.m29838X(c5906u2).m29835e()) {
                        m6927h(abstractC5932l, c5906u2);
                    }
                    abstractC5932l.m29844v(c5906u2);
                } catch (IOException e9) {
                    if (iOException == null) {
                        iOException = e9;
                    }
                }
            }
            if (iOException != null) {
                throw iOException;
            }
        } catch (FileNotFoundException unused) {
        }
    }

    /* JADX INFO: renamed from: i */
    public static final void m6928i(AbstractC5932l abstractC5932l, C5906U c5906u) {
        AbstractC6232n.m31003e(abstractC5932l, "<this>");
        AbstractC6232n.m31003e(c5906u, "path");
        try {
            abstractC5932l.m29844v(c5906u);
        } catch (FileNotFoundException unused) {
        }
    }

    /* JADX INFO: renamed from: j */
    public static final int m6929j(String str, char c9, int i8, int i9) {
        AbstractC6232n.m31003e(str, "<this>");
        while (i8 < i9) {
            if (str.charAt(i8) == c9) {
                return i8;
            }
            i8++;
        }
        return i9;
    }

    /* JADX INFO: renamed from: k */
    public static final int m6930k(String str, String str2, int i8, int i9) {
        AbstractC6232n.m31003e(str, "<this>");
        AbstractC6232n.m31003e(str2, "delimiters");
        while (i8 < i9) {
            if (AbstractC6817n.m32521S(str2, str.charAt(i8), false, 2, null)) {
                return i8;
            }
            i8++;
        }
        return i9;
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ int m6931l(String str, char c9, int i8, int i9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            i8 = 0;
        }
        if ((i10 & 4) != 0) {
            i9 = str.length();
        }
        return m6929j(str, c9, i8, i9);
    }

    /* JADX INFO: renamed from: m */
    public static final C5903Q m6932m() {
        return f6144b;
    }

    /* JADX INFO: renamed from: n */
    public static final boolean m6933n(String[] strArr, String[] strArr2, Comparator comparator) {
        AbstractC6232n.m31003e(strArr, "<this>");
        AbstractC6232n.m31003e(comparator, "comparator");
        if (strArr.length != 0 && strArr2 != null && strArr2.length != 0) {
            for (String str : strArr) {
                for (String str2 : strArr2) {
                    if (comparator.compare(str, str2) == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: o */
    public static final int m6934o(String[] strArr, String str, Comparator comparator) {
        AbstractC6232n.m31003e(strArr, "<this>");
        AbstractC6232n.m31003e(str, "value");
        AbstractC6232n.m31003e(comparator, "comparator");
        int length = strArr.length;
        for (int i8 = 0; i8 < length; i8++) {
            if (comparator.compare(strArr[i8], str) == 0) {
                return i8;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: p */
    public static final int m6935p(String str) {
        AbstractC6232n.m31003e(str, "<this>");
        int length = str.length();
        for (int i8 = 0; i8 < length; i8++) {
            char cCharAt = str.charAt(i8);
            if (AbstractC6232n.m31004f(cCharAt, 31) <= 0 || AbstractC6232n.m31004f(cCharAt, 127) >= 0) {
                return i8;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: q */
    public static final int m6936q(String str, int i8, int i9) {
        AbstractC6232n.m31003e(str, "<this>");
        while (i8 < i9) {
            char cCharAt = str.charAt(i8);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i8;
            }
            i8++;
        }
        return i9;
    }

    /* JADX INFO: renamed from: r */
    public static /* synthetic */ int m6937r(String str, int i8, int i9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i8 = 0;
        }
        if ((i10 & 2) != 0) {
            i9 = str.length();
        }
        return m6936q(str, i8, i9);
    }

    /* JADX INFO: renamed from: s */
    public static final int m6938s(String str, int i8, int i9) {
        AbstractC6232n.m31003e(str, "<this>");
        int i10 = i9 - 1;
        if (i8 <= i10) {
            while (true) {
                char cCharAt = str.charAt(i10);
                if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                    return i10 + 1;
                }
                if (i10 == i8) {
                    break;
                }
                i10--;
            }
        }
        return i8;
    }

    /* JADX INFO: renamed from: t */
    public static /* synthetic */ int m6939t(String str, int i8, int i9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i8 = 0;
        }
        if ((i10 & 2) != 0) {
            i9 = str.length();
        }
        return m6938s(str, i8, i9);
    }

    /* JADX INFO: renamed from: u */
    public static final int m6940u(String str, int i8) {
        AbstractC6232n.m31003e(str, "<this>");
        int length = str.length();
        while (i8 < length) {
            char cCharAt = str.charAt(i8);
            if (cCharAt != ' ' && cCharAt != '\t') {
                return i8;
            }
            i8++;
        }
        return str.length();
    }

    /* JADX INFO: renamed from: v */
    public static final List m6941v(Iterable iterable, Iterable iterable2) {
        AbstractC6232n.m31003e(iterable, "a");
        AbstractC6232n.m31003e(iterable2, "b");
        Iterator it = iterable.iterator();
        Iterator it2 = iterable2.iterator();
        List listC = AbstractC2370p.m11029c();
        while (true) {
            if (!it.hasNext() && !it2.hasNext()) {
                return AbstractC2370p.m11027a(listC);
            }
            if (it.hasNext()) {
                listC.add(it.next());
            }
            if (it2.hasNext()) {
                listC.add(it2.next());
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public static final String[] m6942w(String[] strArr, String[] strArr2, Comparator comparator) {
        AbstractC6232n.m31003e(strArr, "<this>");
        AbstractC6232n.m31003e(strArr2, "other");
        AbstractC6232n.m31003e(comparator, "comparator");
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            for (String str2 : strArr2) {
                if (comparator.compare(str, str2) == 0) {
                    arrayList.add(str);
                    break;
                }
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0033  */
    /* JADX WARN: Code duplicated, block: B:26:0x0038  */
    /* JADX INFO: renamed from: x */
    public static final boolean m6943x(AbstractC5932l abstractC5932l, C5906U c5906u) throws Throwable {
        Throwable th;
        AbstractC6232n.m31003e(abstractC5932l, "<this>");
        AbstractC6232n.m31003e(c5906u, "file");
        InterfaceC5917c0 interfaceC5917c0M29842k0 = abstractC5932l.m29842k0(c5906u);
        try {
            try {
                abstractC5932l.m29844v(c5906u);
                if (interfaceC5917c0M29842k0 != null) {
                    try {
                        interfaceC5917c0M29842k0.close();
                    } catch (Throwable unused) {
                    }
                }
                return true;
            } catch (IOException unused2) {
                C2267A c2267a = C2267A.f9604a;
                if (interfaceC5917c0M29842k0 != null) {
                    try {
                        interfaceC5917c0M29842k0.close();
                    } catch (Throwable th2) {
                        th = th2;
                        if (th != null) {
                            throw th;
                        }
                        abstractC5932l.m29844v(c5906u);
                        return false;
                    }
                }
                th = null;
                if (th != null) {
                    throw th;
                }
                abstractC5932l.m29844v(c5906u);
                return false;
            }
        } catch (Throwable th3) {
            if (interfaceC5917c0M29842k0 != null) {
                try {
                    interfaceC5917c0M29842k0.close();
                } catch (Throwable th4) {
                    AbstractC2269a.m10681a(th3, th4);
                }
            }
            th = th3;
            if (th != null) {
                throw th;
            }
            abstractC5932l.m29844v(c5906u);
            return false;
        }
    }

    /* JADX INFO: renamed from: y */
    public static final boolean m6944y(String str) {
        AbstractC6232n.m31003e(str, "name");
        return AbstractC6817n.m32622C(str, "Authorization", true) || AbstractC6817n.m32622C(str, "Cookie", true) || AbstractC6817n.m32622C(str, "Proxy-Authorization", true) || AbstractC6817n.m32622C(str, "Set-Cookie", true);
    }

    /* JADX INFO: renamed from: z */
    public static final int m6945z(char c9) {
        if ('0' <= c9 && c9 < ':') {
            return c9 - '0';
        }
        if ('a' <= c9 && c9 < 'g') {
            return c9 - 'W';
        }
        if ('A' > c9 || c9 >= 'G') {
            return -1;
        }
        return c9 - '7';
    }
}
