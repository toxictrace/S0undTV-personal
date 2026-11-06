package p379o7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p160R6.AbstractC2287s;
import p160R6.C2282n;
import p169S6.AbstractC2364j;
import p169S6.AbstractC2370p;
import p295f7.InterfaceC6127p;
import p305g7.AbstractC6232n;
import p352l7.AbstractC6584d;
import p352l7.C6581a;
import p352l7.C6583c;
import p370n7.AbstractC6746g;
import p370n7.InterfaceC6743d;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: o7.C */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6801C extends AbstractC6829z {

    /* JADX INFO: renamed from: o7.C$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a implements InterfaceC6743d {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CharSequence f29672a;

        public a(CharSequence charSequence) {
            this.f29672a = charSequence;
        }

        @Override // p370n7.InterfaceC6743d
        public Iterator iterator() {
            return new C6809f(this.f29672a);
        }
    }

    /* JADX INFO: renamed from: A0 */
    public static String m32499A0(String str, CharSequence charSequence) {
        AbstractC6232n.m31003e(str, "<this>");
        AbstractC6232n.m31003e(charSequence, "delimiter");
        return m32500B0(str, charSequence, charSequence);
    }

    /* JADX INFO: renamed from: B0 */
    public static final String m32500B0(String str, CharSequence charSequence, CharSequence charSequence2) {
        AbstractC6232n.m31003e(str, "<this>");
        AbstractC6232n.m31003e(charSequence, "prefix");
        AbstractC6232n.m31003e(charSequence2, "suffix");
        if (str.length() < charSequence.length() + charSequence2.length() || !m32510L0(str, charSequence, false, 2, null) || !m32531X(str, charSequence2, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(charSequence.length(), str.length() - charSequence2.length());
        AbstractC6232n.m31002d(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: C0 */
    public static final void m32501C0(int i8) {
        if (i8 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + i8).toString());
    }

    /* JADX INFO: renamed from: D0 */
    public static final List m32502D0(CharSequence charSequence, char[] cArr, boolean z8, int i8) {
        AbstractC6232n.m31003e(charSequence, "<this>");
        AbstractC6232n.m31003e(cArr, "delimiters");
        if (cArr.length == 1) {
            return m32504F0(charSequence, String.valueOf(cArr[0]), z8, i8);
        }
        Iterable iterableE = AbstractC6746g.m32382e(m32554t0(charSequence, cArr, 0, z8, i8, 2, null));
        ArrayList arrayList = new ArrayList(AbstractC2370p.m11047u(iterableE, 10));
        Iterator it = iterableE.iterator();
        while (it.hasNext()) {
            arrayList.add(m32511M0(charSequence, (C6583c) it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: E0 */
    public static final List m32503E0(CharSequence charSequence, String[] strArr, boolean z8, int i8) {
        AbstractC6232n.m31003e(charSequence, "<this>");
        AbstractC6232n.m31003e(strArr, "delimiters");
        if (strArr.length == 1) {
            String str = strArr[0];
            if (str.length() != 0) {
                return m32504F0(charSequence, str, z8, i8);
            }
        }
        Iterable iterableE = AbstractC6746g.m32382e(m32555u0(charSequence, strArr, 0, z8, i8, 2, null));
        ArrayList arrayList = new ArrayList(AbstractC2370p.m11047u(iterableE, 10));
        Iterator it = iterableE.iterator();
        while (it.hasNext()) {
            arrayList.add(m32511M0(charSequence, (C6583c) it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: F0 */
    private static final List m32504F0(CharSequence charSequence, String str, boolean z8, int i8) {
        m32501C0(i8);
        int length = 0;
        int iM32536b0 = m32536b0(charSequence, str, 0, z8);
        if (iM32536b0 == -1 || i8 == 1) {
            return AbstractC2370p.m11030d(charSequence.toString());
        }
        boolean z9 = i8 > 0;
        ArrayList arrayList = new ArrayList(z9 ? AbstractC6584d.m32090d(i8, 10) : 10);
        do {
            arrayList.add(charSequence.subSequence(length, iM32536b0).toString());
            length = str.length() + iM32536b0;
            if (z9 && arrayList.size() == i8 - 1) {
                break;
            }
            iM32536b0 = m32536b0(charSequence, str, length, z8);
        } while (iM32536b0 != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    /* JADX INFO: renamed from: G0 */
    public static /* synthetic */ List m32505G0(CharSequence charSequence, char[] cArr, boolean z8, int i8, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            z8 = false;
        }
        if ((i9 & 4) != 0) {
            i8 = 0;
        }
        return m32502D0(charSequence, cArr, z8, i8);
    }

    /* JADX INFO: renamed from: H0 */
    public static /* synthetic */ List m32506H0(CharSequence charSequence, String[] strArr, boolean z8, int i8, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            z8 = false;
        }
        if ((i9 & 4) != 0) {
            i8 = 0;
        }
        return m32503E0(charSequence, strArr, z8, i8);
    }

    /* JADX INFO: renamed from: I0 */
    public static final boolean m32507I0(CharSequence charSequence, char c9, boolean z8) {
        AbstractC6232n.m31003e(charSequence, "<this>");
        return charSequence.length() > 0 && AbstractC6806c.m32567d(charSequence.charAt(0), c9, z8);
    }

    /* JADX INFO: renamed from: J0 */
    public static final boolean m32508J0(CharSequence charSequence, CharSequence charSequence2, boolean z8) {
        AbstractC6232n.m31003e(charSequence, "<this>");
        AbstractC6232n.m31003e(charSequence2, "prefix");
        return (!z8 && (charSequence instanceof String) && (charSequence2 instanceof String)) ? AbstractC6829z.m32633N((String) charSequence, (String) charSequence2, false, 2, null) : m32558x0(charSequence, 0, charSequence2, 0, charSequence2.length(), z8);
    }

    /* JADX INFO: renamed from: K0 */
    public static /* synthetic */ boolean m32509K0(CharSequence charSequence, char c9, boolean z8, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            z8 = false;
        }
        return m32507I0(charSequence, c9, z8);
    }

    /* JADX INFO: renamed from: L0 */
    public static /* synthetic */ boolean m32510L0(CharSequence charSequence, CharSequence charSequence2, boolean z8, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            z8 = false;
        }
        return m32508J0(charSequence, charSequence2, z8);
    }

    /* JADX INFO: renamed from: M0 */
    public static final String m32511M0(CharSequence charSequence, C6583c c6583c) {
        AbstractC6232n.m31003e(charSequence, "<this>");
        AbstractC6232n.m31003e(c6583c, "range");
        return charSequence.subSequence(c6583c.m32085n().intValue(), c6583c.m32084m().intValue() + 1).toString();
    }

    /* JADX INFO: renamed from: N0 */
    public static String m32512N0(String str, char c9, String str2) {
        AbstractC6232n.m31003e(str, "<this>");
        AbstractC6232n.m31003e(str2, "missingDelimiterValue");
        int iM32539e0 = m32539e0(str, c9, 0, false, 6, null);
        if (iM32539e0 == -1) {
            return str2;
        }
        String strSubstring = str.substring(iM32539e0 + 1, str.length());
        AbstractC6232n.m31002d(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: O0 */
    public static String m32514O0(String str, String str2, String str3) {
        AbstractC6232n.m31003e(str, "<this>");
        AbstractC6232n.m31003e(str2, "delimiter");
        AbstractC6232n.m31003e(str3, "missingDelimiterValue");
        int iM32540f0 = m32540f0(str, str2, 0, false, 6, null);
        if (iM32540f0 == -1) {
            return str3;
        }
        String strSubstring = str.substring(iM32540f0 + str2.length(), str.length());
        AbstractC6232n.m31002d(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: P0 */
    public static /* synthetic */ String m32516P0(String str, char c9, String str2, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            str2 = str;
        }
        return m32512N0(str, c9, str2);
    }

    /* JADX INFO: renamed from: Q */
    public static final boolean m32517Q(CharSequence charSequence, char c9, boolean z8) {
        AbstractC6232n.m31003e(charSequence, "<this>");
        return m32539e0(charSequence, c9, 0, z8, 2, null) >= 0;
    }

    /* JADX INFO: renamed from: Q0 */
    public static /* synthetic */ String m32518Q0(String str, String str2, String str3, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            str3 = str;
        }
        return m32514O0(str, str2, str3);
    }

    /* JADX INFO: renamed from: R */
    public static boolean m32519R(CharSequence charSequence, CharSequence charSequence2, boolean z8) {
        AbstractC6232n.m31003e(charSequence, "<this>");
        AbstractC6232n.m31003e(charSequence2, "other");
        if (charSequence2 instanceof String) {
            return m32540f0(charSequence, (String) charSequence2, 0, z8, 2, null) >= 0;
        }
        return m32538d0(charSequence, charSequence2, 0, charSequence.length(), z8, false, 16, null) >= 0;
    }

    /* JADX INFO: renamed from: R0 */
    public static String m32520R0(String str, char c9, String str2) {
        AbstractC6232n.m31003e(str, "<this>");
        AbstractC6232n.m31003e(str2, "missingDelimiterValue");
        int iM32545k0 = m32545k0(str, c9, 0, false, 6, null);
        if (iM32545k0 == -1) {
            return str2;
        }
        String strSubstring = str.substring(iM32545k0 + 1, str.length());
        AbstractC6232n.m31002d(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: S */
    public static /* synthetic */ boolean m32521S(CharSequence charSequence, char c9, boolean z8, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            z8 = false;
        }
        return m32517Q(charSequence, c9, z8);
    }

    /* JADX INFO: renamed from: S0 */
    public static /* synthetic */ String m32522S0(String str, char c9, String str2, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            str2 = str;
        }
        return m32520R0(str, c9, str2);
    }

    /* JADX INFO: renamed from: T */
    public static /* synthetic */ boolean m32523T(CharSequence charSequence, CharSequence charSequence2, boolean z8, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            z8 = false;
        }
        return m32519R(charSequence, charSequence2, z8);
    }

    /* JADX INFO: renamed from: T0 */
    public static final String m32524T0(String str, char c9, String str2) {
        AbstractC6232n.m31003e(str, "<this>");
        AbstractC6232n.m31003e(str2, "missingDelimiterValue");
        int iM32539e0 = m32539e0(str, c9, 0, false, 6, null);
        if (iM32539e0 == -1) {
            return str2;
        }
        String strSubstring = str.substring(0, iM32539e0);
        AbstractC6232n.m31002d(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: U */
    public static final boolean m32525U(CharSequence charSequence, char c9, boolean z8) {
        AbstractC6232n.m31003e(charSequence, "<this>");
        return charSequence.length() > 0 && AbstractC6806c.m32567d(charSequence.charAt(m32534Z(charSequence)), c9, z8);
    }

    /* JADX INFO: renamed from: U0 */
    public static /* synthetic */ String m32526U0(String str, char c9, String str2, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            str2 = str;
        }
        return m32524T0(str, c9, str2);
    }

    /* JADX INFO: renamed from: V */
    public static final boolean m32527V(CharSequence charSequence, CharSequence charSequence2, boolean z8) {
        AbstractC6232n.m31003e(charSequence, "<this>");
        AbstractC6232n.m31003e(charSequence2, "suffix");
        return (!z8 && (charSequence instanceof String) && (charSequence2 instanceof String)) ? AbstractC6829z.m32621B((String) charSequence, (String) charSequence2, false, 2, null) : m32558x0(charSequence, charSequence.length() - charSequence2.length(), charSequence2, 0, charSequence2.length(), z8);
    }

    /* JADX INFO: renamed from: V0 */
    public static final String m32528V0(String str, char c9, String str2) {
        AbstractC6232n.m31003e(str, "<this>");
        AbstractC6232n.m31003e(str2, "missingDelimiterValue");
        int iM32545k0 = m32545k0(str, c9, 0, false, 6, null);
        if (iM32545k0 == -1) {
            return str2;
        }
        String strSubstring = str.substring(0, iM32545k0);
        AbstractC6232n.m31002d(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: W */
    public static /* synthetic */ boolean m32529W(CharSequence charSequence, char c9, boolean z8, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            z8 = false;
        }
        return m32525U(charSequence, c9, z8);
    }

    /* JADX INFO: renamed from: W0 */
    public static /* synthetic */ String m32530W0(String str, char c9, String str2, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            str2 = str;
        }
        return m32528V0(str, c9, str2);
    }

    /* JADX INFO: renamed from: X */
    public static /* synthetic */ boolean m32531X(CharSequence charSequence, CharSequence charSequence2, boolean z8, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            z8 = false;
        }
        return m32527V(charSequence, charSequence2, z8);
    }

    /* JADX INFO: renamed from: X0 */
    public static CharSequence m32532X0(CharSequence charSequence) {
        AbstractC6232n.m31003e(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i8 = 0;
        boolean z8 = false;
        while (i8 <= length) {
            boolean zM32566c = AbstractC6805b.m32566c(charSequence.charAt(!z8 ? i8 : length));
            if (z8) {
                if (!zM32566c) {
                    break;
                }
                length--;
            } else if (zM32566c) {
                i8++;
            } else {
                z8 = true;
            }
        }
        return charSequence.subSequence(i8, length + 1);
    }

    /* JADX INFO: renamed from: Y */
    private static final C2282n m32533Y(CharSequence charSequence, Collection collection, int i8, boolean z8, boolean z9) {
        CharSequence charSequence2;
        Object next;
        boolean z10;
        Object next2;
        if (!z8 && collection.size() == 1) {
            String str = (String) AbstractC2370p.m11081c0(collection);
            int iM32540f0 = !z9 ? m32540f0(charSequence, str, i8, false, 4, null) : m32546l0(charSequence, str, i8, false, 4, null);
            if (iM32540f0 < 0) {
                return null;
            }
            return AbstractC2287s.m10704a(Integer.valueOf(iM32540f0), str);
        }
        CharSequence charSequence3 = charSequence;
        C6581a c6583c = !z9 ? new C6583c(AbstractC6584d.m32088b(i8, 0), charSequence3.length()) : AbstractC6584d.m32095i(AbstractC6584d.m32090d(i8, m32534Z(charSequence3)), 0);
        if (charSequence3 instanceof String) {
            int iM32078b = c6583c.m32078b();
            int iM32079d = c6583c.m32079d();
            int iM32080e = c6583c.m32080e();
            if ((iM32080e > 0 && iM32078b <= iM32079d) || (iM32080e < 0 && iM32079d <= iM32078b)) {
                int i9 = iM32078b;
                while (true) {
                    Iterator it = collection.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z10 = z8;
                            next2 = null;
                            break;
                        }
                        next2 = it.next();
                        String str2 = (String) next2;
                        z10 = z8;
                        if (AbstractC6829z.m32624E(str2, 0, (String) charSequence3, i9, str2.length(), z10)) {
                            break;
                        }
                        z8 = z10;
                    }
                    String str3 = (String) next2;
                    if (str3 != null) {
                        return AbstractC2287s.m10704a(Integer.valueOf(i9), str3);
                    }
                    if (i9 != iM32079d) {
                        i9 += iM32080e;
                        z8 = z10;
                    }
                }
            }
        } else {
            boolean z11 = z8;
            int iM32078b2 = c6583c.m32078b();
            int iM32079d2 = c6583c.m32079d();
            int iM32080e2 = c6583c.m32080e();
            if ((iM32080e2 > 0 && iM32078b2 <= iM32079d2) || (iM32080e2 < 0 && iM32079d2 <= iM32078b2)) {
                int i10 = iM32078b2;
                while (true) {
                    Iterator it2 = collection.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            charSequence2 = charSequence3;
                            next = null;
                            break;
                        }
                        next = it2.next();
                        String str4 = (String) next;
                        boolean z12 = z11;
                        charSequence2 = charSequence3;
                        z11 = z12;
                        if (m32558x0(str4, 0, charSequence2, i10, str4.length(), z12)) {
                            break;
                        }
                        charSequence3 = charSequence2;
                    }
                    String str5 = (String) next;
                    if (str5 != null) {
                        return AbstractC2287s.m10704a(Integer.valueOf(i10), str5);
                    }
                    if (i10 != iM32079d2) {
                        i10 += iM32080e2;
                        charSequence3 = charSequence2;
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: Z */
    public static final int m32534Z(CharSequence charSequence) {
        AbstractC6232n.m31003e(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    /* JADX INFO: renamed from: a0 */
    public static final int m32535a0(CharSequence charSequence, char c9, int i8, boolean z8) {
        AbstractC6232n.m31003e(charSequence, "<this>");
        return (z8 || !(charSequence instanceof String)) ? m32541g0(charSequence, new char[]{c9}, i8, z8) : ((String) charSequence).indexOf(c9, i8);
    }

    /* JADX INFO: renamed from: b0 */
    public static final int m32536b0(CharSequence charSequence, String str, int i8, boolean z8) {
        AbstractC6232n.m31003e(charSequence, "<this>");
        AbstractC6232n.m31003e(str, "string");
        return (z8 || !(charSequence instanceof String)) ? m32538d0(charSequence, str, i8, charSequence.length(), z8, false, 16, null) : ((String) charSequence).indexOf(str, i8);
    }

    /* JADX INFO: renamed from: c0 */
    private static final int m32537c0(CharSequence charSequence, CharSequence charSequence2, int i8, int i9, boolean z8, boolean z9) {
        C6581a c6583c = !z9 ? new C6583c(AbstractC6584d.m32088b(i8, 0), AbstractC6584d.m32090d(i9, charSequence.length())) : AbstractC6584d.m32095i(AbstractC6584d.m32090d(i8, m32534Z(charSequence)), AbstractC6584d.m32088b(i9, 0));
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            int iM32078b = c6583c.m32078b();
            int iM32079d = c6583c.m32079d();
            int iM32080e = c6583c.m32080e();
            if ((iM32080e <= 0 || iM32078b > iM32079d) && (iM32080e >= 0 || iM32079d > iM32078b)) {
                return -1;
            }
            int i10 = iM32078b;
            while (true) {
                String str = (String) charSequence2;
                boolean z10 = z8;
                if (AbstractC6829z.m32624E(str, 0, (String) charSequence, i10, str.length(), z10)) {
                    return i10;
                }
                if (i10 == iM32079d) {
                    return -1;
                }
                i10 += iM32080e;
                z8 = z10;
            }
        } else {
            boolean z11 = z8;
            int iM32078b2 = c6583c.m32078b();
            int iM32079d2 = c6583c.m32079d();
            int iM32080e2 = c6583c.m32080e();
            if ((iM32080e2 <= 0 || iM32078b2 > iM32079d2) && (iM32080e2 >= 0 || iM32079d2 > iM32078b2)) {
                return -1;
            }
            int i11 = iM32078b2;
            while (true) {
                boolean z12 = z11;
                CharSequence charSequence3 = charSequence;
                CharSequence charSequence4 = charSequence2;
                z11 = z12;
                if (m32558x0(charSequence4, 0, charSequence3, i11, charSequence2.length(), z12)) {
                    return i11;
                }
                if (i11 == iM32079d2) {
                    return -1;
                }
                i11 += iM32080e2;
                charSequence2 = charSequence4;
                charSequence = charSequence3;
            }
        }
    }

    /* JADX INFO: renamed from: d0 */
    static /* synthetic */ int m32538d0(CharSequence charSequence, CharSequence charSequence2, int i8, int i9, boolean z8, boolean z9, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            z9 = false;
        }
        return m32537c0(charSequence, charSequence2, i8, i9, z8, z9);
    }

    /* JADX INFO: renamed from: e0 */
    public static /* synthetic */ int m32539e0(CharSequence charSequence, char c9, int i8, boolean z8, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            i8 = 0;
        }
        if ((i9 & 4) != 0) {
            z8 = false;
        }
        return m32535a0(charSequence, c9, i8, z8);
    }

    /* JADX INFO: renamed from: f0 */
    public static /* synthetic */ int m32540f0(CharSequence charSequence, String str, int i8, boolean z8, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            i8 = 0;
        }
        if ((i9 & 4) != 0) {
            z8 = false;
        }
        return m32536b0(charSequence, str, i8, z8);
    }

    /* JADX INFO: renamed from: g0 */
    public static final int m32541g0(CharSequence charSequence, char[] cArr, int i8, boolean z8) {
        AbstractC6232n.m31003e(charSequence, "<this>");
        AbstractC6232n.m31003e(cArr, "chars");
        if (!z8 && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(AbstractC2364j.m11014N(cArr), i8);
        }
        int iB = AbstractC6584d.m32088b(i8, 0);
        int iM32534Z = m32534Z(charSequence);
        if (iB > iM32534Z) {
            return -1;
        }
        while (true) {
            char cCharAt = charSequence.charAt(iB);
            for (char c9 : cArr) {
                if (AbstractC6806c.m32567d(c9, cCharAt, z8)) {
                    return iB;
                }
            }
            if (iB == iM32534Z) {
                return -1;
            }
            iB++;
        }
    }

    /* JADX INFO: renamed from: h0 */
    public static boolean m32542h0(CharSequence charSequence) {
        AbstractC6232n.m31003e(charSequence, "<this>");
        for (int i8 = 0; i8 < charSequence.length(); i8++) {
            if (!AbstractC6805b.m32566c(charSequence.charAt(i8))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: i0 */
    public static final int m32543i0(CharSequence charSequence, char c9, int i8, boolean z8) {
        AbstractC6232n.m31003e(charSequence, "<this>");
        return (z8 || !(charSequence instanceof String)) ? m32547m0(charSequence, new char[]{c9}, i8, z8) : ((String) charSequence).lastIndexOf(c9, i8);
    }

    /* JADX INFO: renamed from: j0 */
    public static final int m32544j0(CharSequence charSequence, String str, int i8, boolean z8) {
        AbstractC6232n.m31003e(charSequence, "<this>");
        AbstractC6232n.m31003e(str, "string");
        return (z8 || !(charSequence instanceof String)) ? m32537c0(charSequence, str, i8, 0, z8, true) : ((String) charSequence).lastIndexOf(str, i8);
    }

    /* JADX INFO: renamed from: k0 */
    public static /* synthetic */ int m32545k0(CharSequence charSequence, char c9, int i8, boolean z8, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            i8 = m32534Z(charSequence);
        }
        if ((i9 & 4) != 0) {
            z8 = false;
        }
        return m32543i0(charSequence, c9, i8, z8);
    }

    /* JADX INFO: renamed from: l0 */
    public static /* synthetic */ int m32546l0(CharSequence charSequence, String str, int i8, boolean z8, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            i8 = m32534Z(charSequence);
        }
        if ((i9 & 4) != 0) {
            z8 = false;
        }
        return m32544j0(charSequence, str, i8, z8);
    }

    /* JADX INFO: renamed from: m0 */
    public static final int m32547m0(CharSequence charSequence, char[] cArr, int i8, boolean z8) {
        AbstractC6232n.m31003e(charSequence, "<this>");
        AbstractC6232n.m31003e(cArr, "chars");
        if (!z8 && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).lastIndexOf(AbstractC2364j.m11014N(cArr), i8);
        }
        for (int iD = AbstractC6584d.m32090d(i8, m32534Z(charSequence)); -1 < iD; iD--) {
            char cCharAt = charSequence.charAt(iD);
            for (char c9 : cArr) {
                if (AbstractC6806c.m32567d(c9, cCharAt, z8)) {
                    return iD;
                }
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: n0 */
    public static final InterfaceC6743d m32548n0(CharSequence charSequence) {
        AbstractC6232n.m31003e(charSequence, "<this>");
        return new a(charSequence);
    }

    /* JADX INFO: renamed from: o0 */
    public static List m32549o0(CharSequence charSequence) {
        AbstractC6232n.m31003e(charSequence, "<this>");
        return AbstractC6746g.m32388k(m32548n0(charSequence));
    }

    /* JADX INFO: renamed from: p0 */
    public static final CharSequence m32550p0(CharSequence charSequence, int i8, char c9) {
        AbstractC6232n.m31003e(charSequence, "<this>");
        if (i8 < 0) {
            throw new IllegalArgumentException("Desired length " + i8 + " is less than zero.");
        }
        if (i8 <= charSequence.length()) {
            return charSequence.subSequence(0, charSequence.length());
        }
        StringBuilder sb = new StringBuilder(i8);
        int length = i8 - charSequence.length();
        int i9 = 1;
        if (1 <= length) {
            while (true) {
                sb.append(c9);
                if (i9 == length) {
                    break;
                }
                i9++;
            }
        }
        sb.append(charSequence);
        return sb;
    }

    /* JADX INFO: renamed from: q0 */
    public static String m32551q0(String str, int i8, char c9) {
        AbstractC6232n.m31003e(str, "<this>");
        return m32550p0(str, i8, c9).toString();
    }

    /* JADX INFO: renamed from: r0 */
    private static final InterfaceC6743d m32552r0(CharSequence charSequence, final char[] cArr, int i8, final boolean z8, int i9) {
        m32501C0(i9);
        return new C6808e(charSequence, i8, i9, new InterfaceC6127p() { // from class: o7.B
            @Override // p295f7.InterfaceC6127p
            public final Object invoke(Object obj, Object obj2) {
                return AbstractC6801C.m32556v0(cArr, z8, (CharSequence) obj, ((Integer) obj2).intValue());
            }
        });
    }

    /* JADX INFO: renamed from: s0 */
    private static final InterfaceC6743d m32553s0(CharSequence charSequence, String[] strArr, int i8, final boolean z8, int i9) {
        m32501C0(i9);
        final List listE = AbstractC2364j.m10982e(strArr);
        return new C6808e(charSequence, i8, i9, new InterfaceC6127p() { // from class: o7.A
            @Override // p295f7.InterfaceC6127p
            public final Object invoke(Object obj, Object obj2) {
                return AbstractC6801C.m32557w0(listE, z8, (CharSequence) obj, ((Integer) obj2).intValue());
            }
        });
    }

    /* JADX INFO: renamed from: t0 */
    static /* synthetic */ InterfaceC6743d m32554t0(CharSequence charSequence, char[] cArr, int i8, boolean z8, int i9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            i8 = 0;
        }
        if ((i10 & 4) != 0) {
            z8 = false;
        }
        if ((i10 & 8) != 0) {
            i9 = 0;
        }
        return m32552r0(charSequence, cArr, i8, z8, i9);
    }

    /* JADX INFO: renamed from: u0 */
    static /* synthetic */ InterfaceC6743d m32555u0(CharSequence charSequence, String[] strArr, int i8, boolean z8, int i9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            i8 = 0;
        }
        if ((i10 & 4) != 0) {
            z8 = false;
        }
        if ((i10 & 8) != 0) {
            i9 = 0;
        }
        return m32553s0(charSequence, strArr, i8, z8, i9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v0 */
    public static final C2282n m32556v0(char[] cArr, boolean z8, CharSequence charSequence, int i8) {
        AbstractC6232n.m31003e(charSequence, "$this$DelimitedRangesSequence");
        int iM32541g0 = m32541g0(charSequence, cArr, i8, z8);
        if (iM32541g0 < 0) {
            return null;
        }
        return AbstractC2287s.m10704a(Integer.valueOf(iM32541g0), 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w0 */
    public static final C2282n m32557w0(List list, boolean z8, CharSequence charSequence, int i8) {
        AbstractC6232n.m31003e(charSequence, "$this$DelimitedRangesSequence");
        C2282n c2282nM32533Y = m32533Y(charSequence, list, i8, z8, false);
        if (c2282nM32533Y != null) {
            return AbstractC2287s.m10704a(c2282nM32533Y.m10691c(), Integer.valueOf(((String) c2282nM32533Y.m10692d()).length()));
        }
        return null;
    }

    /* JADX INFO: renamed from: x0 */
    public static final boolean m32558x0(CharSequence charSequence, int i8, CharSequence charSequence2, int i9, int i10, boolean z8) {
        AbstractC6232n.m31003e(charSequence, "<this>");
        AbstractC6232n.m31003e(charSequence2, "other");
        if (i9 < 0 || i8 < 0 || i8 > charSequence.length() - i10 || i9 > charSequence2.length() - i10) {
            return false;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            if (!AbstractC6806c.m32567d(charSequence.charAt(i8 + i11), charSequence2.charAt(i9 + i11), z8)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: y0 */
    public static String m32559y0(String str, CharSequence charSequence) {
        AbstractC6232n.m31003e(str, "<this>");
        AbstractC6232n.m31003e(charSequence, "prefix");
        if (!m32510L0(str, charSequence, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(charSequence.length());
        AbstractC6232n.m31002d(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: z0 */
    public static String m32560z0(String str, CharSequence charSequence) {
        AbstractC6232n.m31003e(str, "<this>");
        AbstractC6232n.m31003e(charSequence, "suffix");
        if (!m32531X(str, charSequence, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(0, str.length() - charSequence.length());
        AbstractC6232n.m31002d(strSubstring, "substring(...)");
        return strSubstring;
    }
}
