package androidx.profileinstaller;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: renamed from: androidx.profileinstaller.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC4058g {

    /* JADX INFO: renamed from: a */
    static final byte[] f18716a = {112, 114, 111, 0};

    /* JADX INFO: renamed from: b */
    static final byte[] f18717b = {112, 114, 109, 0};

    /* JADX INFO: renamed from: A */
    private static void m20653A(byte[] bArr, int i8, int i9, C4054c c4054c) {
        int iM20682m = m20682m(i8, i9, c4054c.f18704g);
        int i10 = iM20682m / 8;
        bArr[i10] = (byte) ((1 << (iM20682m % 8)) | bArr[i10]);
    }

    /* JADX INFO: renamed from: B */
    private static void m20654B(InputStream inputStream) {
        AbstractC4055d.m20629h(inputStream);
        int iM20631j = AbstractC4055d.m20631j(inputStream);
        if (iM20631j == 6 || iM20631j == 7) {
            return;
        }
        while (iM20631j > 0) {
            AbstractC4055d.m20631j(inputStream);
            for (int iM20631j2 = AbstractC4055d.m20631j(inputStream); iM20631j2 > 0; iM20631j2--) {
                AbstractC4055d.m20629h(inputStream);
            }
            iM20631j--;
        }
    }

    /* JADX INFO: renamed from: C */
    static boolean m20655C(OutputStream outputStream, byte[] bArr, C4054c[] c4054cArr) throws IOException {
        if (Arrays.equals(bArr, AbstractC4060i.f18729a)) {
            m20668P(outputStream, c4054cArr);
            return true;
        }
        if (Arrays.equals(bArr, AbstractC4060i.f18730b)) {
            m20667O(outputStream, c4054cArr);
            return true;
        }
        if (Arrays.equals(bArr, AbstractC4060i.f18732d)) {
            m20665M(outputStream, c4054cArr);
            return true;
        }
        if (Arrays.equals(bArr, AbstractC4060i.f18731c)) {
            m20666N(outputStream, c4054cArr);
            return true;
        }
        if (!Arrays.equals(bArr, AbstractC4060i.f18733e)) {
            return false;
        }
        m20664L(outputStream, c4054cArr);
        return true;
    }

    /* JADX INFO: renamed from: D */
    private static void m20656D(OutputStream outputStream, C4054c c4054c) throws IOException {
        int[] iArr = c4054c.f18705h;
        int length = iArr.length;
        int i8 = 0;
        int i9 = 0;
        while (i8 < length) {
            int i10 = iArr[i8];
            AbstractC4055d.m20637p(outputStream, i10 - i9);
            i8++;
            i9 = i10;
        }
    }

    /* JADX INFO: renamed from: E */
    private static C4061j m20657E(C4054c[] c4054cArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            AbstractC4055d.m20637p(byteArrayOutputStream, c4054cArr.length);
            int i8 = 2;
            for (C4054c c4054c : c4054cArr) {
                AbstractC4055d.m20638q(byteArrayOutputStream, c4054c.f18700c);
                AbstractC4055d.m20638q(byteArrayOutputStream, c4054c.f18701d);
                AbstractC4055d.m20638q(byteArrayOutputStream, c4054c.f18704g);
                String strM20679j = m20679j(c4054c.f18698a, c4054c.f18699b, AbstractC4060i.f18729a);
                int iM20632k = AbstractC4055d.m20632k(strM20679j);
                AbstractC4055d.m20637p(byteArrayOutputStream, iM20632k);
                i8 = i8 + 14 + iM20632k;
                AbstractC4055d.m20635n(byteArrayOutputStream, strM20679j);
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (i8 == byteArray.length) {
                C4061j c4061j = new C4061j(EnumC4056e.DEX_FILES, i8, byteArray, false);
                byteArrayOutputStream.close();
                return c4061j;
            }
            throw AbstractC4055d.m20624c("Expected size " + i8 + ", does not match actual size " + byteArray.length);
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: F */
    static void m20658F(OutputStream outputStream, byte[] bArr) throws IOException {
        outputStream.write(f18716a);
        outputStream.write(bArr);
    }

    /* JADX INFO: renamed from: G */
    private static void m20659G(OutputStream outputStream, C4054c c4054c) throws IOException {
        m20663K(outputStream, c4054c);
        m20656D(outputStream, c4054c);
        m20661I(outputStream, c4054c);
    }

    /* JADX INFO: renamed from: H */
    private static void m20660H(OutputStream outputStream, C4054c c4054c, String str) throws IOException {
        AbstractC4055d.m20637p(outputStream, AbstractC4055d.m20632k(str));
        AbstractC4055d.m20637p(outputStream, c4054c.f18702e);
        AbstractC4055d.m20638q(outputStream, c4054c.f18703f);
        AbstractC4055d.m20638q(outputStream, c4054c.f18700c);
        AbstractC4055d.m20638q(outputStream, c4054c.f18704g);
        AbstractC4055d.m20635n(outputStream, str);
    }

    /* JADX INFO: renamed from: I */
    private static void m20661I(OutputStream outputStream, C4054c c4054c) throws IOException {
        byte[] bArr = new byte[m20680k(c4054c.f18704g)];
        for (Map.Entry entry : c4054c.f18706i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            if ((iIntValue2 & 2) != 0) {
                m20653A(bArr, 2, iIntValue, c4054c);
            }
            if ((iIntValue2 & 4) != 0) {
                m20653A(bArr, 4, iIntValue, c4054c);
            }
        }
        outputStream.write(bArr);
    }

    /* JADX INFO: renamed from: J */
    private static void m20662J(OutputStream outputStream, int i8, C4054c c4054c) throws IOException {
        byte[] bArr = new byte[m20681l(i8, c4054c.f18704g)];
        for (Map.Entry entry : c4054c.f18706i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            int i9 = 0;
            for (int i10 = 1; i10 <= 4; i10 <<= 1) {
                if (i10 != 1 && (i10 & i8) != 0) {
                    if ((i10 & iIntValue2) == i10) {
                        int i11 = (c4054c.f18704g * i9) + iIntValue;
                        int i12 = i11 / 8;
                        bArr[i12] = (byte) ((1 << (i11 % 8)) | bArr[i12]);
                    }
                    i9++;
                }
            }
        }
        outputStream.write(bArr);
    }

    /* JADX INFO: renamed from: K */
    private static void m20663K(OutputStream outputStream, C4054c c4054c) throws IOException {
        int i8 = 0;
        for (Map.Entry entry : c4054c.f18706i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                AbstractC4055d.m20637p(outputStream, iIntValue - i8);
                AbstractC4055d.m20637p(outputStream, 0);
                i8 = iIntValue;
            }
        }
    }

    /* JADX INFO: renamed from: L */
    private static void m20664L(OutputStream outputStream, C4054c[] c4054cArr) throws IOException {
        AbstractC4055d.m20637p(outputStream, c4054cArr.length);
        for (C4054c c4054c : c4054cArr) {
            String strM20679j = m20679j(c4054c.f18698a, c4054c.f18699b, AbstractC4060i.f18733e);
            AbstractC4055d.m20637p(outputStream, AbstractC4055d.m20632k(strM20679j));
            AbstractC4055d.m20637p(outputStream, c4054c.f18706i.size());
            AbstractC4055d.m20637p(outputStream, c4054c.f18705h.length);
            AbstractC4055d.m20638q(outputStream, c4054c.f18700c);
            AbstractC4055d.m20635n(outputStream, strM20679j);
            Iterator it = c4054c.f18706i.keySet().iterator();
            while (it.hasNext()) {
                AbstractC4055d.m20637p(outputStream, ((Integer) it.next()).intValue());
            }
            for (int i8 : c4054c.f18705h) {
                AbstractC4055d.m20637p(outputStream, i8);
            }
        }
    }

    /* JADX INFO: renamed from: M */
    private static void m20665M(OutputStream outputStream, C4054c[] c4054cArr) throws IOException {
        AbstractC4055d.m20639r(outputStream, c4054cArr.length);
        for (C4054c c4054c : c4054cArr) {
            int size = c4054c.f18706i.size() * 4;
            String strM20679j = m20679j(c4054c.f18698a, c4054c.f18699b, AbstractC4060i.f18732d);
            AbstractC4055d.m20637p(outputStream, AbstractC4055d.m20632k(strM20679j));
            AbstractC4055d.m20637p(outputStream, c4054c.f18705h.length);
            AbstractC4055d.m20638q(outputStream, size);
            AbstractC4055d.m20638q(outputStream, c4054c.f18700c);
            AbstractC4055d.m20635n(outputStream, strM20679j);
            Iterator it = c4054c.f18706i.keySet().iterator();
            while (it.hasNext()) {
                AbstractC4055d.m20637p(outputStream, ((Integer) it.next()).intValue());
                AbstractC4055d.m20637p(outputStream, 0);
            }
            for (int i8 : c4054c.f18705h) {
                AbstractC4055d.m20637p(outputStream, i8);
            }
        }
    }

    /* JADX INFO: renamed from: N */
    private static void m20666N(OutputStream outputStream, C4054c[] c4054cArr) throws IOException {
        byte[] bArrM20671b = m20671b(c4054cArr, AbstractC4060i.f18731c);
        AbstractC4055d.m20639r(outputStream, c4054cArr.length);
        AbstractC4055d.m20634m(outputStream, bArrM20671b);
    }

    /* JADX INFO: renamed from: O */
    private static void m20667O(OutputStream outputStream, C4054c[] c4054cArr) throws IOException {
        byte[] bArrM20671b = m20671b(c4054cArr, AbstractC4060i.f18730b);
        AbstractC4055d.m20639r(outputStream, c4054cArr.length);
        AbstractC4055d.m20634m(outputStream, bArrM20671b);
    }

    /* JADX INFO: renamed from: P */
    private static void m20668P(OutputStream outputStream, C4054c[] c4054cArr) throws IOException {
        m20669Q(outputStream, c4054cArr);
    }

    /* JADX INFO: renamed from: Q */
    private static void m20669Q(OutputStream outputStream, C4054c[] c4054cArr) throws IOException {
        int length;
        ArrayList arrayList = new ArrayList(3);
        ArrayList arrayList2 = new ArrayList(3);
        arrayList.add(m20657E(c4054cArr));
        arrayList.add(m20672c(c4054cArr));
        arrayList.add(m20673d(c4054cArr));
        long length2 = ((long) AbstractC4060i.f18729a.length) + ((long) f18716a.length) + 4 + ((long) (arrayList.size() * 16));
        AbstractC4055d.m20638q(outputStream, arrayList.size());
        for (int i8 = 0; i8 < arrayList.size(); i8++) {
            C4061j c4061j = (C4061j) arrayList.get(i8);
            AbstractC4055d.m20638q(outputStream, c4061j.f18736a.m20641f());
            AbstractC4055d.m20638q(outputStream, length2);
            if (c4061j.f18739d) {
                byte[] bArr = c4061j.f18738c;
                long length3 = bArr.length;
                byte[] bArrM20623b = AbstractC4055d.m20623b(bArr);
                arrayList2.add(bArrM20623b);
                AbstractC4055d.m20638q(outputStream, bArrM20623b.length);
                AbstractC4055d.m20638q(outputStream, length3);
                length = bArrM20623b.length;
            } else {
                arrayList2.add(c4061j.f18738c);
                AbstractC4055d.m20638q(outputStream, c4061j.f18738c.length);
                AbstractC4055d.m20638q(outputStream, 0L);
                length = c4061j.f18738c.length;
            }
            length2 += (long) length;
        }
        for (int i9 = 0; i9 < arrayList2.size(); i9++) {
            outputStream.write((byte[]) arrayList2.get(i9));
        }
    }

    /* JADX INFO: renamed from: a */
    private static int m20670a(C4054c c4054c) {
        Iterator it = c4054c.f18706i.entrySet().iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue |= ((Integer) ((Map.Entry) it.next()).getValue()).intValue();
        }
        return iIntValue;
    }

    /* JADX INFO: renamed from: b */
    private static byte[] m20671b(C4054c[] c4054cArr, byte[] bArr) throws IOException {
        int i8 = 0;
        int iM20632k = 0;
        for (C4054c c4054c : c4054cArr) {
            iM20632k += AbstractC4055d.m20632k(m20679j(c4054c.f18698a, c4054c.f18699b, bArr)) + 16 + (c4054c.f18702e * 2) + c4054c.f18703f + m20680k(c4054c.f18704g);
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(iM20632k);
        if (Arrays.equals(bArr, AbstractC4060i.f18731c)) {
            int length = c4054cArr.length;
            while (i8 < length) {
                C4054c c4054c2 = c4054cArr[i8];
                m20660H(byteArrayOutputStream, c4054c2, m20679j(c4054c2.f18698a, c4054c2.f18699b, bArr));
                m20659G(byteArrayOutputStream, c4054c2);
                i8++;
            }
        } else {
            for (C4054c c4054c3 : c4054cArr) {
                m20660H(byteArrayOutputStream, c4054c3, m20679j(c4054c3.f18698a, c4054c3.f18699b, bArr));
            }
            int length2 = c4054cArr.length;
            while (i8 < length2) {
                m20659G(byteArrayOutputStream, c4054cArr[i8]);
                i8++;
            }
        }
        if (byteArrayOutputStream.size() == iM20632k) {
            return byteArrayOutputStream.toByteArray();
        }
        throw AbstractC4055d.m20624c("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + iM20632k);
    }

    /* JADX INFO: renamed from: c */
    private static C4061j m20672c(C4054c[] c4054cArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i8 = 0;
        for (int i9 = 0; i9 < c4054cArr.length; i9++) {
            try {
                C4054c c4054c = c4054cArr[i9];
                AbstractC4055d.m20637p(byteArrayOutputStream, i9);
                AbstractC4055d.m20637p(byteArrayOutputStream, c4054c.f18702e);
                i8 = i8 + 4 + (c4054c.f18702e * 2);
                m20656D(byteArrayOutputStream, c4054c);
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (i8 == byteArray.length) {
            C4061j c4061j = new C4061j(EnumC4056e.CLASSES, i8, byteArray, true);
            byteArrayOutputStream.close();
            return c4061j;
        }
        throw AbstractC4055d.m20624c("Expected size " + i8 + ", does not match actual size " + byteArray.length);
    }

    /* JADX INFO: renamed from: d */
    private static C4061j m20673d(C4054c[] c4054cArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i8 = 0;
        for (int i9 = 0; i9 < c4054cArr.length; i9++) {
            try {
                C4054c c4054c = c4054cArr[i9];
                int iM20670a = m20670a(c4054c);
                byte[] bArrM20674e = m20674e(iM20670a, c4054c);
                byte[] bArrM20675f = m20675f(c4054c);
                AbstractC4055d.m20637p(byteArrayOutputStream, i9);
                int length = bArrM20674e.length + 2 + bArrM20675f.length;
                AbstractC4055d.m20638q(byteArrayOutputStream, length);
                AbstractC4055d.m20637p(byteArrayOutputStream, iM20670a);
                byteArrayOutputStream.write(bArrM20674e);
                byteArrayOutputStream.write(bArrM20675f);
                i8 = i8 + 6 + length;
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (i8 == byteArray.length) {
            C4061j c4061j = new C4061j(EnumC4056e.METHODS, i8, byteArray, true);
            byteArrayOutputStream.close();
            return c4061j;
        }
        throw AbstractC4055d.m20624c("Expected size " + i8 + ", does not match actual size " + byteArray.length);
    }

    /* JADX INFO: renamed from: e */
    private static byte[] m20674e(int i8, C4054c c4054c) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            m20662J(byteArrayOutputStream, i8, c4054c);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: f */
    private static byte[] m20675f(C4054c c4054c) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            m20663K(byteArrayOutputStream, c4054c);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: g */
    private static String m20676g(String str, String str2) {
        if ("!".equals(str2)) {
            return str.replace(":", "!");
        }
        return ":".equals(str2) ? str.replace("!", ":") : str;
    }

    /* JADX INFO: renamed from: h */
    private static String m20677h(String str) {
        int iIndexOf = str.indexOf("!");
        if (iIndexOf < 0) {
            iIndexOf = str.indexOf(":");
        }
        return iIndexOf > 0 ? str.substring(iIndexOf + 1) : str;
    }

    /* JADX INFO: renamed from: i */
    private static C4054c m20678i(C4054c[] c4054cArr, String str) {
        if (c4054cArr.length <= 0) {
            return null;
        }
        String strM20677h = m20677h(str);
        for (int i8 = 0; i8 < c4054cArr.length; i8++) {
            if (c4054cArr[i8].f18699b.equals(strM20677h)) {
                return c4054cArr[i8];
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    private static String m20679j(String str, String str2, byte[] bArr) {
        String strM20702a = AbstractC4060i.m20702a(bArr);
        if (str.length() <= 0) {
            return m20676g(str2, strM20702a);
        }
        if (str2.equals("classes.dex")) {
            return str;
        }
        if (str2.contains("!") || str2.contains(":")) {
            return m20676g(str2, strM20702a);
        }
        if (str2.endsWith(".apk")) {
            return str2;
        }
        return str + AbstractC4060i.m20702a(bArr) + str2;
    }

    /* JADX INFO: renamed from: k */
    private static int m20680k(int i8) {
        return m20695z(i8 * 2) / 8;
    }

    /* JADX INFO: renamed from: l */
    private static int m20681l(int i8, int i9) {
        return m20695z(Integer.bitCount(i8 & (-2)) * i9) / 8;
    }

    /* JADX INFO: renamed from: m */
    private static int m20682m(int i8, int i9, int i10) {
        if (i8 == 1) {
            throw AbstractC4055d.m20624c("HOT methods are not stored in the bitmap");
        }
        if (i8 == 2) {
            return i9;
        }
        if (i8 == 4) {
            return i9 + i10;
        }
        throw AbstractC4055d.m20624c("Unexpected flag: " + i8);
    }

    /* JADX INFO: renamed from: n */
    private static int[] m20683n(InputStream inputStream, int i8) {
        int[] iArr = new int[i8];
        int iM20629h = 0;
        for (int i9 = 0; i9 < i8; i9++) {
            iM20629h += AbstractC4055d.m20629h(inputStream);
            iArr[i9] = iM20629h;
        }
        return iArr;
    }

    /* JADX INFO: renamed from: o */
    private static int m20684o(BitSet bitSet, int i8, int i9) {
        int i10 = bitSet.get(m20682m(2, i8, i9)) ? 2 : 0;
        return bitSet.get(m20682m(4, i8, i9)) ? i10 | 4 : i10;
    }

    /* JADX INFO: renamed from: p */
    static byte[] m20685p(InputStream inputStream, byte[] bArr) {
        if (Arrays.equals(bArr, AbstractC4055d.m20625d(inputStream, bArr.length))) {
            return AbstractC4055d.m20625d(inputStream, AbstractC4060i.f18730b.length);
        }
        throw AbstractC4055d.m20624c("Invalid magic");
    }

    /* JADX INFO: renamed from: q */
    private static void m20686q(InputStream inputStream, C4054c c4054c) {
        int iAvailable = inputStream.available() - c4054c.f18703f;
        int iM20629h = 0;
        while (inputStream.available() > iAvailable) {
            iM20629h += AbstractC4055d.m20629h(inputStream);
            c4054c.f18706i.put(Integer.valueOf(iM20629h), 1);
            for (int iM20629h2 = AbstractC4055d.m20629h(inputStream); iM20629h2 > 0; iM20629h2--) {
                m20654B(inputStream);
            }
        }
        if (inputStream.available() != iAvailable) {
            throw AbstractC4055d.m20624c("Read too much data during profile line parse");
        }
    }

    /* JADX INFO: renamed from: r */
    static C4054c[] m20687r(InputStream inputStream, byte[] bArr, byte[] bArr2, C4054c[] c4054cArr) {
        if (Arrays.equals(bArr, AbstractC4060i.f18734f)) {
            if (Arrays.equals(AbstractC4060i.f18729a, bArr2)) {
                throw AbstractC4055d.m20624c("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
            }
            return m20688s(inputStream, bArr, c4054cArr);
        }
        if (Arrays.equals(bArr, AbstractC4060i.f18735g)) {
            return m20690u(inputStream, bArr2, c4054cArr);
        }
        throw AbstractC4055d.m20624c("Unsupported meta version");
    }

    /* JADX INFO: renamed from: s */
    static C4054c[] m20688s(InputStream inputStream, byte[] bArr, C4054c[] c4054cArr) throws IOException {
        if (!Arrays.equals(bArr, AbstractC4060i.f18734f)) {
            throw AbstractC4055d.m20624c("Unsupported meta version");
        }
        int iM20631j = AbstractC4055d.m20631j(inputStream);
        byte[] bArrM20626e = AbstractC4055d.m20626e(inputStream, (int) AbstractC4055d.m20630i(inputStream), (int) AbstractC4055d.m20630i(inputStream));
        if (inputStream.read() > 0) {
            throw AbstractC4055d.m20624c("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrM20626e);
        try {
            C4054c[] c4054cArrM20689t = m20689t(byteArrayInputStream, iM20631j, c4054cArr);
            byteArrayInputStream.close();
            return c4054cArrM20689t;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: t */
    private static C4054c[] m20689t(InputStream inputStream, int i8, C4054c[] c4054cArr) {
        if (inputStream.available() == 0) {
            return new C4054c[0];
        }
        if (i8 != c4054cArr.length) {
            throw AbstractC4055d.m20624c("Mismatched number of dex files found in metadata");
        }
        String[] strArr = new String[i8];
        int[] iArr = new int[i8];
        for (int i9 = 0; i9 < i8; i9++) {
            int iM20629h = AbstractC4055d.m20629h(inputStream);
            iArr[i9] = AbstractC4055d.m20629h(inputStream);
            strArr[i9] = AbstractC4055d.m20627f(inputStream, iM20629h);
        }
        for (int i10 = 0; i10 < i8; i10++) {
            C4054c c4054c = c4054cArr[i10];
            if (!c4054c.f18699b.equals(strArr[i10])) {
                throw AbstractC4055d.m20624c("Order of dexfiles in metadata did not match baseline");
            }
            int i11 = iArr[i10];
            c4054c.f18702e = i11;
            c4054c.f18705h = m20683n(inputStream, i11);
        }
        return c4054cArr;
    }

    /* JADX INFO: renamed from: u */
    static C4054c[] m20690u(InputStream inputStream, byte[] bArr, C4054c[] c4054cArr) throws IOException {
        int iM20629h = AbstractC4055d.m20629h(inputStream);
        byte[] bArrM20626e = AbstractC4055d.m20626e(inputStream, (int) AbstractC4055d.m20630i(inputStream), (int) AbstractC4055d.m20630i(inputStream));
        if (inputStream.read() > 0) {
            throw AbstractC4055d.m20624c("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrM20626e);
        try {
            C4054c[] c4054cArrM20691v = m20691v(byteArrayInputStream, bArr, iM20629h, c4054cArr);
            byteArrayInputStream.close();
            return c4054cArrM20691v;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: v */
    private static C4054c[] m20691v(InputStream inputStream, byte[] bArr, int i8, C4054c[] c4054cArr) {
        if (inputStream.available() == 0) {
            return new C4054c[0];
        }
        if (i8 != c4054cArr.length) {
            throw AbstractC4055d.m20624c("Mismatched number of dex files found in metadata");
        }
        for (int i9 = 0; i9 < i8; i9++) {
            AbstractC4055d.m20629h(inputStream);
            String strM20627f = AbstractC4055d.m20627f(inputStream, AbstractC4055d.m20629h(inputStream));
            long jM20630i = AbstractC4055d.m20630i(inputStream);
            int iM20629h = AbstractC4055d.m20629h(inputStream);
            C4054c c4054cM20678i = m20678i(c4054cArr, strM20627f);
            if (c4054cM20678i == null) {
                throw AbstractC4055d.m20624c("Missing profile key: " + strM20627f);
            }
            c4054cM20678i.f18701d = jM20630i;
            int[] iArrM20683n = m20683n(inputStream, iM20629h);
            if (Arrays.equals(bArr, AbstractC4060i.f18733e)) {
                c4054cM20678i.f18702e = iM20629h;
                c4054cM20678i.f18705h = iArrM20683n;
            }
        }
        return c4054cArr;
    }

    /* JADX INFO: renamed from: w */
    private static void m20692w(InputStream inputStream, C4054c c4054c) {
        BitSet bitSetValueOf = BitSet.valueOf(AbstractC4055d.m20625d(inputStream, AbstractC4055d.m20622a(c4054c.f18704g * 2)));
        int i8 = 0;
        while (true) {
            int i9 = c4054c.f18704g;
            if (i8 >= i9) {
                return;
            }
            int iM20684o = m20684o(bitSetValueOf, i8, i9);
            if (iM20684o != 0) {
                Integer num = (Integer) c4054c.f18706i.get(Integer.valueOf(i8));
                if (num == null) {
                    num = 0;
                }
                c4054c.f18706i.put(Integer.valueOf(i8), Integer.valueOf(iM20684o | num.intValue()));
            }
            i8++;
        }
    }

    /* JADX INFO: renamed from: x */
    static C4054c[] m20693x(InputStream inputStream, byte[] bArr, String str) throws IOException {
        if (!Arrays.equals(bArr, AbstractC4060i.f18730b)) {
            throw AbstractC4055d.m20624c("Unsupported version");
        }
        int iM20631j = AbstractC4055d.m20631j(inputStream);
        byte[] bArrM20626e = AbstractC4055d.m20626e(inputStream, (int) AbstractC4055d.m20630i(inputStream), (int) AbstractC4055d.m20630i(inputStream));
        if (inputStream.read() > 0) {
            throw AbstractC4055d.m20624c("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrM20626e);
        try {
            C4054c[] c4054cArrM20694y = m20694y(byteArrayInputStream, str, iM20631j);
            byteArrayInputStream.close();
            return c4054cArrM20694y;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: y */
    private static C4054c[] m20694y(InputStream inputStream, String str, int i8) {
        if (inputStream.available() == 0) {
            return new C4054c[0];
        }
        C4054c[] c4054cArr = new C4054c[i8];
        for (int i9 = 0; i9 < i8; i9++) {
            int iM20629h = AbstractC4055d.m20629h(inputStream);
            int iM20629h2 = AbstractC4055d.m20629h(inputStream);
            c4054cArr[i9] = new C4054c(str, AbstractC4055d.m20627f(inputStream, iM20629h), AbstractC4055d.m20630i(inputStream), 0L, iM20629h2, (int) AbstractC4055d.m20630i(inputStream), (int) AbstractC4055d.m20630i(inputStream), new int[iM20629h2], new TreeMap());
        }
        for (int i10 = 0; i10 < i8; i10++) {
            C4054c c4054c = c4054cArr[i10];
            m20686q(inputStream, c4054c);
            c4054c.f18705h = m20683n(inputStream, c4054c.f18702e);
            m20692w(inputStream, c4054c);
        }
        return c4054cArr;
    }

    /* JADX INFO: renamed from: z */
    private static int m20695z(int i8) {
        return (i8 + 7) & (-8);
    }
}
