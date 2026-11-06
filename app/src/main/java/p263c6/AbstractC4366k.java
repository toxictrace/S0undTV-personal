package p263c6;

import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import p204W5.C2710n;

/* JADX INFO: renamed from: c6.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4366k {

    /* JADX INFO: renamed from: a */
    static final char[] f20271a = {'!', '\"', '#', '$', '%', '&', '\'', '(', ')', '*', '+', ',', '-', '.', '/', ':', ';', '<', '=', '>', '?', '@', '[', '\\', ']', '^', '_'};

    /* JADX INFO: renamed from: c6.k$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f20272a;

        static {
            int[] iArr = new int[EnumC4368m.values().length];
            f20272a = iArr;
            try {
                iArr[EnumC4368m.FORCE_SQUARE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20272a[EnumC4368m.FORCE_RECTANGLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: c6.k$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b {

        /* JADX INFO: renamed from: g */
        private static final int[] f20273g = {3, 5, 8, 10, 12, 16, 18, 22, 30, 32, 36, 44, 49, 62, 86, 114, 144, 174, 204, 280, 368, 456, 576, 696, 816, 1050, 1304, 1558};

        /* JADX INFO: renamed from: h */
        private static final int[] f20274h = {3, 5, 8, 12, 18, 22, 30, 36, 44, 62, 86, 114, 144, 174, 204, 280, 368, 456, 576, 696, 816, 1050, 1304, 1558};

        /* JADX INFO: renamed from: i */
        private static final int[] f20275i = {5, 10, 16, 33, 32, 49};

        /* JADX INFO: renamed from: a */
        private final c f20276a;

        /* JADX INFO: renamed from: b */
        private final d f20277b;

        /* JADX INFO: renamed from: c */
        private final int f20278c;

        /* JADX INFO: renamed from: d */
        private final int f20279d;

        /* JADX INFO: renamed from: e */
        private final b f20280e;

        /* JADX INFO: renamed from: f */
        private final int f20281f;

        /* synthetic */ b(c cVar, d dVar, int i8, int i9, b bVar, a aVar) {
            this(cVar, dVar, i8, i9, bVar);
        }

        /* JADX INFO: renamed from: h */
        static byte[] m22895h(int i8) {
            return new byte[]{(byte) i8};
        }

        /* JADX INFO: renamed from: i */
        static byte[] m22896i(int i8, int i9) {
            return new byte[]{(byte) i8, (byte) i9};
        }

        /* JADX INFO: renamed from: j */
        private static int m22897j(boolean z8, int i8, char c9, int i9) {
            if (c9 == i9) {
                return 27;
            }
            if (z8) {
                if (c9 <= 31) {
                    return c9;
                }
                if (c9 == ' ') {
                    return 3;
                }
                if (c9 <= '/') {
                    return c9 - '!';
                }
                if (c9 <= '9') {
                    return c9 - ',';
                }
                if (c9 <= '@') {
                    return c9 - '+';
                }
                if (c9 <= 'Z') {
                    return c9 - '3';
                }
                if (c9 <= '_') {
                    return c9 - 'E';
                }
                return c9 <= 127 ? c9 - '`' : c9;
            }
            if (c9 == 0) {
                return 0;
            }
            if (i8 == 0 && c9 <= 3) {
                return c9 - 1;
            }
            if (i8 == 1 && c9 <= 31) {
                return c9;
            }
            if (c9 == ' ') {
                return 3;
            }
            if (c9 >= '!' && c9 <= '/') {
                return c9 - '!';
            }
            if (c9 >= '0' && c9 <= '9') {
                return c9 - ',';
            }
            if (c9 >= ':' && c9 <= '@') {
                return c9 - '+';
            }
            if (c9 >= 'A' && c9 <= 'Z') {
                return c9 - '@';
            }
            if (c9 >= '[' && c9 <= '_') {
                return c9 - 'E';
            }
            if (c9 == '`') {
                return 0;
            }
            if (c9 < 'a' || c9 > 'z') {
                return (c9 < '{' || c9 > 127) ? c9 : c9 - '`';
            }
            return c9 - 'S';
        }

        /* JADX INFO: renamed from: v */
        static int m22898v(char c9, boolean z8, int i8) {
            if (z8 && AbstractC4366k.m22885l(c9)) {
                return 0;
            }
            if (!z8 && AbstractC4366k.m22887n(c9)) {
                return 0;
            }
            if (z8 && AbstractC4366k.m22886m(c9, i8)) {
                return 1;
            }
            return (z8 || !AbstractC4366k.m22888o(c9, i8)) ? 2 : 1;
        }

        /* JADX INFO: renamed from: w */
        private static int m22899w(char c9) {
            if (c9 == '\r') {
                return 0;
            }
            if (c9 == '*') {
                return 1;
            }
            if (c9 == '>') {
                return 2;
            }
            if (c9 == ' ') {
                return 3;
            }
            if (c9 < '0' || c9 > '9') {
                return (c9 < 'A' || c9 > 'Z') ? c9 : c9 - '3';
            }
            return c9 - ',';
        }

        /* JADX INFO: renamed from: y */
        static void m22900y(byte[] bArr, int i8, int i9, int i10, int i11) {
            int i12 = ((i9 & 255) * 1600) + ((i10 & 255) * 40) + (i11 & 255) + 1;
            bArr[i8] = (byte) (i12 / 256);
            bArr[i8 + 1] = (byte) (i12 % 256);
        }

        /* JADX INFO: renamed from: g */
        int m22901g() {
            int i8 = 0;
            for (b bVar = this; bVar != null && bVar.f20277b == d.B256 && i8 <= 250; bVar = bVar.f20280e) {
                i8++;
            }
            return i8;
        }

        /* JADX INFO: renamed from: k */
        byte[] m22902k(boolean z8, int i8) {
            ArrayList arrayList = new ArrayList();
            for (int i9 = 0; i9 < this.f20279d; i9++) {
                char cCharAt = this.f20276a.charAt(this.f20278c + i9);
                if ((z8 && AbstractC4365j.m22863h(cCharAt)) || (!z8 && AbstractC4365j.m22865j(cCharAt))) {
                    arrayList.add(Byte.valueOf((byte) m22897j(z8, 0, cCharAt, i8)));
                } else if (AbstractC4366k.m22884k(cCharAt, i8)) {
                    char c9 = (char) ((cCharAt & 255) - 128);
                    if (!(z8 && AbstractC4365j.m22863h(c9)) && (z8 || !AbstractC4365j.m22865j(c9))) {
                        arrayList.add((byte) 1);
                        arrayList.add((byte) 30);
                        int iM22898v = m22898v(c9, z8, i8);
                        arrayList.add(Byte.valueOf((byte) iM22898v));
                        arrayList.add(Byte.valueOf((byte) m22897j(z8, iM22898v, c9, i8)));
                    } else {
                        arrayList.add((byte) 1);
                        arrayList.add((byte) 30);
                        arrayList.add(Byte.valueOf((byte) m22897j(z8, 0, c9, i8)));
                    }
                } else {
                    int iM22898v2 = m22898v(cCharAt, z8, i8);
                    arrayList.add(Byte.valueOf((byte) iM22898v2));
                    arrayList.add(Byte.valueOf((byte) m22897j(z8, iM22898v2, cCharAt, i8)));
                }
            }
            if (arrayList.size() % 3 != 0) {
                arrayList.add((byte) 0);
            }
            byte[] bArr = new byte[(arrayList.size() / 3) * 2];
            int i10 = 0;
            for (int i11 = 0; i11 < arrayList.size(); i11 += 3) {
                m22900y(bArr, i10, ((Byte) arrayList.get(i11)).byteValue() & 255, ((Byte) arrayList.get(i11 + 1)).byteValue() & 255, ((Byte) arrayList.get(i11 + 2)).byteValue() & 255);
                i10 += 2;
            }
            return bArr;
        }

        /* JADX INFO: renamed from: l */
        int m22903l(int i8) {
            return m22909r(i8) - i8;
        }

        /* JADX INFO: renamed from: m */
        byte[] m22904m() {
            int iOrdinal = this.f20277b.ordinal();
            if (iOrdinal == 0) {
                if (this.f20276a.mo12752b(this.f20278c)) {
                    return m22896i(241, this.f20276a.mo12751a(this.f20278c) + 1);
                }
                if (AbstractC4366k.m22884k(this.f20276a.charAt(this.f20278c), this.f20276a.m12773f())) {
                    return m22896i(235, this.f20276a.charAt(this.f20278c) - 127);
                }
                if (this.f20279d == 2) {
                    return m22895h(((this.f20276a.charAt(this.f20278c) - '0') * 10) + this.f20276a.charAt(this.f20278c + 1) + 82);
                }
                return this.f20276a.m12775h(this.f20278c) ? m22895h(232) : m22895h(this.f20276a.charAt(this.f20278c) + 1);
            }
            if (iOrdinal == 1) {
                return m22902k(true, this.f20276a.m12773f());
            }
            if (iOrdinal == 2) {
                return m22902k(false, this.f20276a.m12773f());
            }
            if (iOrdinal == 3) {
                return m22913x();
            }
            if (iOrdinal != 4) {
                return iOrdinal != 5 ? new byte[0] : m22895h(this.f20276a.charAt(this.f20278c));
            }
            return m22905n();
        }

        /* JADX INFO: renamed from: n */
        byte[] m22905n() {
            int iCeil = (int) Math.ceil(((double) this.f20279d) / 4.0d);
            byte[] bArr = new byte[iCeil * 3];
            int i8 = this.f20278c;
            int iMin = Math.min((this.f20279d + i8) - 1, this.f20276a.length() - 1);
            for (int i9 = 0; i9 < iCeil; i9 += 3) {
                int[] iArr = new int[4];
                for (int i10 = 0; i10 < 4; i10++) {
                    if (i8 <= iMin) {
                        iArr[i10] = this.f20276a.charAt(i8) & '?';
                        i8++;
                    } else {
                        iArr[i10] = i8 == iMin + 1 ? 31 : 0;
                    }
                }
                int i11 = (iArr[0] << 18) | (iArr[1] << 12) | (iArr[2] << 6) | iArr[3];
                bArr[i9] = (byte) ((i11 >> 16) & 255);
                bArr[i9 + 1] = (byte) ((i11 >> 8) & 255);
                bArr[i9 + 2] = (byte) (i11 & 255);
            }
            return bArr;
        }

        /* JADX INFO: renamed from: o */
        d m22906o() {
            if (this.f20277b == d.EDF) {
                if (this.f20279d < 4) {
                    return d.ASCII;
                }
                int iM22907p = m22907p();
                if (iM22907p > 0 && m22903l(this.f20281f + iM22907p) <= 2 - iM22907p) {
                    return d.ASCII;
                }
            }
            d dVar = this.f20277b;
            if (dVar == d.C40 || dVar == d.TEXT || dVar == d.X12) {
                if (this.f20278c + this.f20279d >= this.f20276a.length() && m22903l(this.f20281f) == 0) {
                    return d.ASCII;
                }
                if (m22907p() == 1 && m22903l(this.f20281f + 1) == 0) {
                    return d.ASCII;
                }
            }
            return this.f20277b;
        }

        /* JADX INFO: renamed from: p */
        int m22907p() {
            int length = this.f20276a.length();
            int i8 = this.f20278c + this.f20279d;
            int i9 = length - i8;
            if (i9 <= 4 && i8 < length) {
                if (i9 == 1) {
                    return AbstractC4366k.m22884k(this.f20276a.charAt(i8), this.f20276a.m12773f()) ? 0 : 1;
                }
                if (i9 == 2) {
                    if (!AbstractC4366k.m22884k(this.f20276a.charAt(i8), this.f20276a.m12773f())) {
                        int i10 = i8 + 1;
                        if (!AbstractC4366k.m22884k(this.f20276a.charAt(i10), this.f20276a.m12773f())) {
                            return (AbstractC4365j.m22861f(this.f20276a.charAt(i8)) && AbstractC4365j.m22861f(this.f20276a.charAt(i10))) ? 1 : 2;
                        }
                    }
                    return 0;
                }
                if (i9 == 3) {
                    if (AbstractC4365j.m22861f(this.f20276a.charAt(i8)) && AbstractC4365j.m22861f(this.f20276a.charAt(i8 + 1)) && !AbstractC4366k.m22884k(this.f20276a.charAt(i8 + 2), this.f20276a.m12773f())) {
                        return 2;
                    }
                    return (AbstractC4365j.m22861f(this.f20276a.charAt(i8 + 1)) && AbstractC4365j.m22861f(this.f20276a.charAt(i8 + 2)) && !AbstractC4366k.m22884k(this.f20276a.charAt(i8), this.f20276a.m12773f())) ? 2 : 0;
                }
                if (AbstractC4365j.m22861f(this.f20276a.charAt(i8)) && AbstractC4365j.m22861f(this.f20276a.charAt(i8 + 1)) && AbstractC4365j.m22861f(this.f20276a.charAt(i8 + 2)) && AbstractC4365j.m22861f(this.f20276a.charAt(i8 + 3))) {
                    return 2;
                }
            }
            return 0;
        }

        /* JADX WARN: Code duplicated, block: B:32:0x005f  */
        /* JADX WARN: Code duplicated, block: B:34:0x0067 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:35:0x0069 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:36:0x006b A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:37:0x006d A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:40:0x0073  */
        /* JADX WARN: Code duplicated, block: B:42:0x0078  */
        /* JADX WARN: Code duplicated, block: B:44:0x007d  */
        /* JADX WARN: Code duplicated, block: B:46:0x0082  */
        /* JADX WARN: Code duplicated, block: B:48:0x0087  */
        /* JADX INFO: renamed from: q */
        byte[] m22908q() {
            int iOrdinal;
            int iOrdinal2 = m22911t().ordinal();
            if (iOrdinal2 == 0) {
                iOrdinal = this.f20277b.ordinal();
                if (iOrdinal != 1) {
                    return m22895h(230);
                }
                if (iOrdinal != 2) {
                    return m22895h(239);
                }
                if (iOrdinal != 3) {
                    return m22895h(238);
                }
                if (iOrdinal != 4) {
                    return m22895h(240);
                }
                if (iOrdinal == 5) {
                    return m22895h(231);
                }
            } else if (iOrdinal2 == 1 || iOrdinal2 == 2 || iOrdinal2 == 3) {
                if (this.f20277b != m22911t()) {
                    int iOrdinal3 = this.f20277b.ordinal();
                    if (iOrdinal3 == 0) {
                        return m22895h(254);
                    }
                    if (iOrdinal3 == 1) {
                        return m22896i(254, 230);
                    }
                    if (iOrdinal3 == 2) {
                        return m22896i(254, 239);
                    }
                    if (iOrdinal3 == 3) {
                        return m22896i(254, 238);
                    }
                    if (iOrdinal3 == 4) {
                        return m22896i(254, 240);
                    }
                    if (iOrdinal3 == 5) {
                        return m22896i(254, 231);
                    }
                }
            } else if (iOrdinal2 != 4 && iOrdinal2 == 5) {
                iOrdinal = this.f20277b.ordinal();
                if (iOrdinal != 1) {
                    return m22895h(230);
                }
                if (iOrdinal != 2) {
                    return m22895h(239);
                }
                if (iOrdinal != 3) {
                    return m22895h(238);
                }
                if (iOrdinal != 4) {
                    return m22895h(240);
                }
                if (iOrdinal == 5) {
                    return m22895h(231);
                }
            }
            return new byte[0];
        }

        /* JADX INFO: renamed from: r */
        int m22909r(int i8) {
            int i9 = a.f20272a[this.f20276a.m22917l().ordinal()];
            if (i9 == 1) {
                for (int i10 : f20274h) {
                    if (i10 >= i8) {
                        return i10;
                    }
                }
            } else if (i9 == 2) {
                for (int i11 : f20275i) {
                    if (i11 >= i8) {
                        return i11;
                    }
                }
            }
            for (int i12 : f20273g) {
                if (i12 >= i8) {
                    return i12;
                }
            }
            int[] iArr = f20273g;
            return iArr[iArr.length - 1];
        }

        /* JADX INFO: renamed from: s */
        d m22910s() {
            return this.f20277b;
        }

        /* JADX INFO: renamed from: t */
        d m22911t() {
            b bVar = this.f20280e;
            return bVar == null ? d.ASCII : bVar.m22906o();
        }

        /* JADX INFO: renamed from: u */
        d m22912u() {
            b bVar = this.f20280e;
            return bVar == null ? d.ASCII : bVar.f20277b;
        }

        /* JADX INFO: renamed from: x */
        byte[] m22913x() {
            int i8 = (this.f20279d / 3) * 2;
            byte[] bArr = new byte[i8];
            for (int i9 = 0; i9 < i8; i9 += 2) {
                int i10 = (i9 / 2) * 3;
                m22900y(bArr, i9, m22899w(this.f20276a.charAt(this.f20278c + i10)), m22899w(this.f20276a.charAt(this.f20278c + i10 + 1)), m22899w(this.f20276a.charAt(this.f20278c + i10 + 2)));
            }
            return bArr;
        }

        /* JADX WARN: Code duplicated, block: B:27:0x0046 A[PHI: r11
          0x0046: PHI (r11v7 int) = (r11v4 int), (r11v4 int), (r11v4 int), (r11v10 int), (r11v10 int), (r11v18 int) binds: [B:77:0x00c1, B:79:0x00c5, B:81:0x00c9, B:58:0x0090, B:60:0x0094, B:26:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:34:0x0056 A[PHI: r11
          0x0056: PHI (r11v12 int) = (r11v10 int), (r11v10 int), (r11v10 int), (r11v18 int), (r11v18 int), (r11v18 int) binds: [B:64:0x009b, B:66:0x009f, B:67:0x00a1, B:29:0x004c, B:31:0x0050, B:33:0x0054] A[DONT_GENERATE, DONT_INLINE]] */
        private b(c cVar, d dVar, int i8, int i9, b bVar) {
            this.f20276a = cVar;
            this.f20277b = dVar;
            this.f20278c = i8;
            this.f20279d = i9;
            this.f20280e = bVar;
            int iM22883j = bVar != null ? bVar.f20281f : 0;
            d dVarM22911t = m22911t();
            int iOrdinal = dVar.ordinal();
            if (iOrdinal == 0) {
                iM22883j = (cVar.mo12752b(i8) || AbstractC4366k.m22884k(cVar.charAt(i8), cVar.m12773f())) ? iM22883j + 2 : iM22883j + 1;
                if (dVarM22911t == d.C40 || dVarM22911t == d.TEXT || dVarM22911t == d.X12) {
                    iM22883j++;
                }
            } else if (iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3) {
                d dVar2 = d.X12;
                if (dVar == dVar2) {
                    iM22883j += 2;
                } else {
                    iM22883j += AbstractC4366k.m22883j(cVar, i8, dVar == d.C40, new int[1]) * 2;
                }
                if (dVarM22911t == d.ASCII || dVarM22911t == d.B256) {
                    iM22883j++;
                } else if (dVarM22911t != dVar && (dVarM22911t == d.C40 || dVarM22911t == d.TEXT || dVarM22911t == dVar2)) {
                    iM22883j += 2;
                }
            } else if (iOrdinal == 4) {
                iM22883j = (dVarM22911t == d.ASCII || dVarM22911t == d.B256) ? iM22883j + 4 : (dVarM22911t == d.C40 || dVarM22911t == d.TEXT || dVarM22911t == d.X12) ? iM22883j + 5 : iM22883j + 3;
            } else if (iOrdinal == 5) {
                iM22883j = (dVarM22911t == d.B256 && m22901g() != 250) ? iM22883j + 1 : iM22883j + 2;
                if (dVarM22911t == d.ASCII) {
                    iM22883j++;
                } else if (dVarM22911t == d.C40 || dVarM22911t == d.TEXT || dVarM22911t == d.X12) {
                    iM22883j += 2;
                }
            }
            this.f20281f = iM22883j;
        }
    }

    /* JADX INFO: renamed from: c6.k$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class c extends C2710n {

        /* JADX INFO: renamed from: c */
        private final EnumC4368m f20282c;

        /* JADX INFO: renamed from: d */
        private final int f20283d;

        /* synthetic */ c(String str, Charset charset, int i8, EnumC4368m enumC4368m, int i9, a aVar) {
            this(str, charset, i8, enumC4368m, i9);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: k */
        public int m22916k() {
            return this.f20283d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: l */
        public EnumC4368m m22917l() {
            return this.f20282c;
        }

        private c(String str, Charset charset, int i8, EnumC4368m enumC4368m, int i9) {
            super(str, charset, i8);
            this.f20282c = enumC4368m;
            this.f20283d = i9;
        }
    }

    /* JADX INFO: renamed from: c6.k$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    enum d {
        ASCII,
        C40,
        TEXT,
        X12,
        EDF,
        B256
    }

    /* JADX INFO: renamed from: c6.k$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class e {

        /* JADX INFO: renamed from: a */
        private final byte[] f20291a;

        e(b bVar) {
            int i8;
            c cVar = bVar.f20276a;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            int i9 = 0;
            int iM22920c = ((bVar.f20277b == d.C40 || bVar.f20277b == d.TEXT || bVar.f20277b == d.X12) && bVar.m22906o() != d.ASCII) ? m22920c(b.m22895h(254), arrayList) : 0;
            for (b bVar2 = bVar; bVar2 != null; bVar2 = bVar2.f20280e) {
                iM22920c += m22920c(bVar2.m22904m(), arrayList);
                if (bVar2.f20280e == null || bVar2.m22912u() != bVar2.m22910s()) {
                    if (bVar2.m22910s() == d.B256) {
                        if (iM22920c <= 249) {
                            arrayList.add(0, Byte.valueOf((byte) iM22920c));
                            i8 = iM22920c + 1;
                        } else {
                            arrayList.add(0, Byte.valueOf((byte) (iM22920c % 250)));
                            arrayList.add(0, Byte.valueOf((byte) ((iM22920c / 250) + 249)));
                            i8 = iM22920c + 2;
                        }
                        arrayList2.add(Integer.valueOf(arrayList.size()));
                        arrayList3.add(Integer.valueOf(i8));
                    }
                    m22920c(bVar2.m22908q(), arrayList);
                    iM22920c = 0;
                }
            }
            if (cVar.m22916k() == 5) {
                m22920c(b.m22895h(236), arrayList);
            } else if (cVar.m22916k() == 6) {
                m22920c(b.m22895h(237), arrayList);
            }
            if (cVar.m12773f() > 0) {
                m22920c(b.m22895h(232), arrayList);
            }
            for (int i10 = 0; i10 < arrayList2.size(); i10++) {
                m22919a(arrayList, arrayList.size() - ((Integer) arrayList2.get(i10)).intValue(), ((Integer) arrayList3.get(i10)).intValue());
            }
            int iM22909r = bVar.m22909r(arrayList.size());
            if (arrayList.size() < iM22909r) {
                arrayList.add((byte) -127);
            }
            while (arrayList.size() < iM22909r) {
                arrayList.add(Byte.valueOf((byte) m22921d(arrayList.size() + 1)));
            }
            this.f20291a = new byte[arrayList.size()];
            while (true) {
                byte[] bArr = this.f20291a;
                if (i9 >= bArr.length) {
                    return;
                }
                bArr[i9] = ((Byte) arrayList.get(i9)).byteValue();
                i9++;
            }
        }

        /* JADX INFO: renamed from: a */
        static void m22919a(List list, int i8, int i9) {
            for (int i10 = 0; i10 < i9; i10++) {
                int i11 = i8 + i10;
                int iByteValue = (((Byte) list.get(i11)).byteValue() & 255) + (((i11 + 1) * 149) % 255) + 1;
                if (iByteValue > 255) {
                    iByteValue -= 256;
                }
                list.set(i11, Byte.valueOf((byte) iByteValue));
            }
        }

        /* JADX INFO: renamed from: c */
        static int m22920c(byte[] bArr, List list) {
            for (int length = bArr.length - 1; length >= 0; length--) {
                list.add(0, Byte.valueOf(bArr[length]));
            }
            return bArr.length;
        }

        /* JADX INFO: renamed from: d */
        private static int m22921d(int i8) {
            int i9 = (i8 * 149) % 253;
            int i10 = i9 + 130;
            return i10 <= 254 ? i10 : i9 - 124;
        }

        /* JADX INFO: renamed from: b */
        public byte[] m22922b() {
            return this.f20291a;
        }
    }

    /* JADX INFO: renamed from: e */
    static void m22878e(b[][] bVarArr, b bVar) {
        int i8 = bVar.f20278c + bVar.f20279d;
        if (bVarArr[i8][bVar.m22906o().ordinal()] == null || bVarArr[i8][bVar.m22906o().ordinal()].f20281f > bVar.f20281f) {
            bVarArr[i8][bVar.m22906o().ordinal()] = bVar;
        }
    }

    /* JADX INFO: renamed from: f */
    static void m22879f(c cVar, b[][] bVarArr, int i8, b bVar) {
        if (cVar.mo12752b(i8)) {
            m22878e(bVarArr, new b(cVar, d.ASCII, i8, 1, bVar, null));
            return;
        }
        char cCharAt = cVar.charAt(i8);
        int i9 = 0;
        if (bVar == null || bVar.m22906o() != d.EDF) {
            if (AbstractC4365j.m22861f(cCharAt) && cVar.m12774g(i8, 2) && AbstractC4365j.m22861f(cVar.charAt(i8 + 1))) {
                m22878e(bVarArr, new b(cVar, d.ASCII, i8, 2, bVar, null));
            } else {
                m22878e(bVarArr, new b(cVar, d.ASCII, i8, 1, bVar, null));
            }
            d[] dVarArr = {d.C40, d.TEXT};
            for (int i10 = 0; i10 < 2; i10++) {
                d dVar = dVarArr[i10];
                int[] iArr = new int[1];
                if (m22883j(cVar, i8, dVar == d.C40, iArr) > 0) {
                    m22878e(bVarArr, new b(cVar, dVar, i8, iArr[0], bVar, null));
                }
            }
            if (cVar.m12774g(i8, 3) && AbstractC4365j.m22866k(cVar.charAt(i8)) && AbstractC4365j.m22866k(cVar.charAt(i8 + 1)) && AbstractC4365j.m22866k(cVar.charAt(i8 + 2))) {
                m22878e(bVarArr, new b(cVar, d.X12, i8, 3, bVar, null));
            }
            m22878e(bVarArr, new b(cVar, d.B256, i8, 1, bVar, null));
        }
        while (i9 < 3) {
            int i11 = i8 + i9;
            if (!cVar.m12774g(i11, 1) || !AbstractC4365j.m22864i(cVar.charAt(i11))) {
                break;
            }
            int i12 = i9 + 1;
            m22878e(bVarArr, new b(cVar, d.EDF, i8, i12, bVar, null));
            i9 = i12;
        }
        if (i9 == 3 && cVar.m12774g(i8, 4) && AbstractC4365j.m22864i(cVar.charAt(i8 + 3))) {
            m22878e(bVarArr, new b(cVar, d.EDF, i8, 4, bVar, null));
        }
    }

    /* JADX INFO: renamed from: g */
    static byte[] m22880g(String str, Charset charset, int i8, EnumC4368m enumC4368m, int i9) {
        return m22882i(new c(str, charset, i8, enumC4368m, i9, null)).m22922b();
    }

    /* JADX INFO: renamed from: h */
    public static String m22881h(String str, Charset charset, int i8, EnumC4368m enumC4368m) {
        int i9;
        if (str.startsWith("[)>\u001e05\u001d") && str.endsWith("\u001e\u0004")) {
            str = str.substring(7, str.length() - 2);
            i9 = 5;
        } else if (str.startsWith("[)>\u001e06\u001d") && str.endsWith("\u001e\u0004")) {
            str = str.substring(7, str.length() - 2);
            i9 = 6;
        } else {
            i9 = 0;
        }
        return new String(m22880g(str, charset, i8, enumC4368m, i9), StandardCharsets.ISO_8859_1);
    }

    /* JADX INFO: renamed from: i */
    static e m22882i(c cVar) {
        int length = cVar.length();
        int i8 = 0;
        b[][] bVarArr = (b[][]) Array.newInstance((Class<?>) b.class, length + 1, 6);
        m22879f(cVar, bVarArr, 0, null);
        for (int i9 = 1; i9 <= length; i9++) {
            for (int i10 = 0; i10 < 6; i10++) {
                b bVar = bVarArr[i9][i10];
                if (bVar != null && i9 < length) {
                    m22879f(cVar, bVarArr, i9, bVar);
                }
            }
            for (int i11 = 0; i11 < 6; i11++) {
                bVarArr[i9 - 1][i11] = null;
            }
        }
        int i12 = -1;
        int i13 = Integer.MAX_VALUE;
        while (i8 < 6) {
            b bVar2 = bVarArr[length][i8];
            if (bVar2 != null) {
                int i14 = (i8 < 1 || i8 > 3) ? bVar2.f20281f : bVar2.f20281f + 1;
                if (i14 < i13) {
                    i12 = i8;
                    i13 = i14;
                }
            }
            i8++;
        }
        if (i12 >= 0) {
            return new e(bVarArr[length][i12]);
        }
        throw new IllegalStateException("Failed to encode \"" + cVar + "\"");
    }

    /* JADX INFO: renamed from: j */
    static int m22883j(c cVar, int i8, boolean z8, int[] iArr) {
        int i9 = 0;
        for (int i10 = i8; i10 < cVar.length(); i10++) {
            if (cVar.mo12752b(i10)) {
                iArr[0] = 0;
                return 0;
            }
            char cCharAt = cVar.charAt(i10);
            if ((z8 && AbstractC4365j.m22863h(cCharAt)) || (!z8 && AbstractC4365j.m22865j(cCharAt))) {
                i9++;
            } else if (m22884k(cCharAt, cVar.m12773f())) {
                int i11 = cCharAt & 255;
                i9 = (i11 < 128 || (!(z8 && AbstractC4365j.m22863h((char) (i11 + (-128)))) && (z8 || !AbstractC4365j.m22865j((char) (i11 + (-128)))))) ? i9 + 4 : i9 + 3;
            } else {
                i9 += 2;
            }
            if (i9 % 3 == 0 || ((i9 - 2) % 3 == 0 && i10 + 1 == cVar.length())) {
                iArr[0] = (i10 - i8) + 1;
                return (int) Math.ceil(((double) i9) / 3.0d);
            }
        }
        iArr[0] = 0;
        return 0;
    }

    /* JADX INFO: renamed from: k */
    static boolean m22884k(char c9, int i8) {
        return c9 != i8 && c9 >= 128 && c9 <= 255;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static boolean m22885l(char c9) {
        return c9 <= 31;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static boolean m22886m(char c9, int i8) {
        for (char c10 : f20271a) {
            if (c10 == c9) {
                return true;
            }
        }
        return c9 == i8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static boolean m22887n(char c9) {
        return m22885l(c9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static boolean m22888o(char c9, int i8) {
        return m22886m(c9, i8);
    }
}
