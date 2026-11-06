package p089J7;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p098K7.AbstractC1487h;
import p098K7.AbstractC1489j;
import p169S6.AbstractC2370p;
import p255b8.AbstractC4314a;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p352l7.AbstractC6584d;
import p352l7.C6581a;
import p379o7.AbstractC6817n;
import p379o7.C6815l;

/* JADX INFO: renamed from: J7.A */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1329A {

    /* JADX INFO: renamed from: j */
    public static final b f5221j = new b(null);

    /* JADX INFO: renamed from: a */
    private final String f5222a;

    /* JADX INFO: renamed from: b */
    private final String f5223b;

    /* JADX INFO: renamed from: c */
    private final String f5224c;

    /* JADX INFO: renamed from: d */
    private final String f5225d;

    /* JADX INFO: renamed from: e */
    private final int f5226e;

    /* JADX INFO: renamed from: f */
    private final List f5227f;

    /* JADX INFO: renamed from: g */
    private final List f5228g;

    /* JADX INFO: renamed from: h */
    private final String f5229h;

    /* JADX INFO: renamed from: i */
    private final String f5230i;

    /* JADX INFO: renamed from: J7.A$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private String f5231a;

        /* JADX INFO: renamed from: d */
        private String f5234d;

        /* JADX INFO: renamed from: g */
        private List f5237g;

        /* JADX INFO: renamed from: h */
        private String f5238h;

        /* JADX INFO: renamed from: b */
        private String f5232b = "";

        /* JADX INFO: renamed from: c */
        private String f5233c = "";

        /* JADX INFO: renamed from: e */
        private int f5235e = -1;

        /* JADX INFO: renamed from: f */
        private final List f5236f = AbstractC2370p.m11042p("");

        /* JADX INFO: renamed from: A */
        private final List m5726A(String str) {
            ArrayList arrayList = new ArrayList();
            int i8 = 0;
            while (i8 <= str.length()) {
                String str2 = str;
                int iE0 = AbstractC6817n.m32539e0(str2, '&', i8, false, 4, null);
                if (iE0 == -1) {
                    iE0 = str2.length();
                }
                int iE1 = AbstractC6817n.m32539e0(str2, '=', i8, false, 4, null);
                if (iE1 == -1 || iE1 > iE0) {
                    String strSubstring = str2.substring(i8, iE0);
                    AbstractC6232n.m31002d(strSubstring, "substring(...)");
                    arrayList.add(strSubstring);
                    arrayList.add(null);
                } else {
                    String strSubstring2 = str2.substring(i8, iE1);
                    AbstractC6232n.m31002d(strSubstring2, "substring(...)");
                    arrayList.add(strSubstring2);
                    String strSubstring3 = str2.substring(iE1 + 1, iE0);
                    AbstractC6232n.m31002d(strSubstring3, "substring(...)");
                    arrayList.add(strSubstring3);
                }
                i8 = iE0 + 1;
                str = str2;
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: b */
        private final int m5727b() {
            int i8 = this.f5235e;
            if (i8 != -1) {
                return i8;
            }
            b bVar = C1329A.f5221j;
            String str = this.f5231a;
            AbstractC6232n.m31000b(str);
            return bVar.m5756b(str);
        }

        /* JADX INFO: renamed from: f */
        private final boolean m5728f(String str) {
            return AbstractC6232n.m30999a(str, ".") || AbstractC6817n.m32622C(str, "%2e", true);
        }

        /* JADX INFO: renamed from: g */
        private final boolean m5729g(String str) {
            return AbstractC6232n.m30999a(str, "..") || AbstractC6817n.m32622C(str, "%2e.", true) || AbstractC6817n.m32622C(str, ".%2e", true) || AbstractC6817n.m32622C(str, "%2e%2e", true);
        }

        /* JADX INFO: renamed from: i */
        private final int m5730i(String str, int i8, int i9) {
            try {
                int i10 = Integer.parseInt(AbstractC4314a.m22616b(str, i8, i9, "", false, false, false, false, 120, null));
                if (1 > i10 || i10 >= 65536) {
                    return -1;
                }
                return i10;
            } catch (NumberFormatException unused) {
            }
        }

        /* JADX INFO: renamed from: k */
        private final void m5731k() {
            List list = this.f5236f;
            if (((String) list.remove(list.size() - 1)).length() != 0 || this.f5236f.isEmpty()) {
                this.f5236f.add("");
            } else {
                List list2 = this.f5236f;
                list2.set(list2.size() - 1, "");
            }
        }

        /* JADX INFO: renamed from: m */
        private final int m5732m(String str, int i8, int i9) {
            while (i8 < i9) {
                char cCharAt = str.charAt(i8);
                if (cCharAt == ':') {
                    return i8;
                }
                if (cCharAt == '[') {
                    do {
                        i8++;
                        if (i8 >= i9) {
                            break;
                        }
                    } while (str.charAt(i8) != ']');
                }
                i8++;
            }
            return i9;
        }

        /* JADX INFO: renamed from: n */
        private final void m5733n(String str, int i8, int i9, boolean z8, boolean z9) {
            String strM22616b = AbstractC4314a.m22616b(str, i8, i9, " \"<>^`{}|/\\?#", z9, false, false, false, 112, null);
            if (m5728f(strM22616b)) {
                return;
            }
            if (m5729g(strM22616b)) {
                m5731k();
                return;
            }
            List list = this.f5236f;
            if (((CharSequence) list.get(list.size() - 1)).length() == 0) {
                List list2 = this.f5236f;
                list2.set(list2.size() - 1, strM22616b);
            } else {
                this.f5236f.add(strM22616b);
            }
            if (z8) {
                this.f5236f.add("");
            }
        }

        /* JADX INFO: renamed from: p */
        private final void m5734p(String str, int i8, int i9) {
            if (i8 == i9) {
                return;
            }
            char cCharAt = str.charAt(i8);
            if (cCharAt == '/' || cCharAt == '\\') {
                this.f5236f.clear();
                this.f5236f.add("");
                i8++;
            } else {
                List list = this.f5236f;
                list.set(list.size() - 1, "");
            }
            int i10 = i8;
            while (i10 < i9) {
                int iM6930k = AbstractC1489j.m6930k(str, "/\\", i10, i9);
                boolean z8 = iM6930k < i9;
                str = str;
                m5733n(str, i10, iM6930k, z8, true);
                i10 = z8 ? iM6930k + 1 : iM6930k;
            }
        }

        /* JADX INFO: renamed from: r */
        private final int m5735r(String str, int i8, int i9) {
            if (i9 - i8 < 2) {
                return -1;
            }
            char cCharAt = str.charAt(i8);
            if ((AbstractC6232n.m31004f(cCharAt, 97) >= 0 && AbstractC6232n.m31004f(cCharAt, 122) <= 0) || (AbstractC6232n.m31004f(cCharAt, 65) >= 0 && AbstractC6232n.m31004f(cCharAt, 90) <= 0)) {
                while (true) {
                    i8++;
                    if (i8 >= i9) {
                        break;
                    }
                    char cCharAt2 = str.charAt(i8);
                    if ('a' > cCharAt2 || cCharAt2 >= '{') {
                        if ('A' > cCharAt2 || cCharAt2 >= '[') {
                            if ('0' > cCharAt2 || cCharAt2 >= ':') {
                                if (cCharAt2 != '+' && cCharAt2 != '-' && cCharAt2 != '.') {
                                    if (cCharAt2 == ':') {
                                        return i8;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return -1;
        }

        /* JADX INFO: renamed from: y */
        private final int m5736y(String str, int i8, int i9) {
            int i10 = 0;
            while (i8 < i9) {
                char cCharAt = str.charAt(i8);
                if (cCharAt != '/' && cCharAt != '\\') {
                    break;
                }
                i10++;
                i8++;
            }
            return i10;
        }

        /* JADX INFO: renamed from: z */
        private final void m5737z(List list, StringBuilder sb) {
            int size = list.size();
            for (int i8 = 0; i8 < size; i8++) {
                sb.append('/');
                sb.append((String) list.get(i8));
            }
        }

        /* JADX INFO: renamed from: B */
        public final a m5738B(String str) {
            AbstractC6232n.m31003e(str, "username");
            this.f5232b = AbstractC4314a.m22616b(str, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, 123, null);
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final C1329A m5739a() {
            ArrayList arrayList;
            String str = this.f5231a;
            if (str == null) {
                throw new IllegalStateException("scheme == null");
            }
            String strM22621g = AbstractC4314a.m22621g(this.f5232b, 0, 0, false, 7, null);
            String strM22621g2 = AbstractC4314a.m22621g(this.f5233c, 0, 0, false, 7, null);
            String str2 = this.f5234d;
            if (str2 == null) {
                throw new IllegalStateException("host == null");
            }
            int iM5727b = m5727b();
            List list = this.f5236f;
            ArrayList arrayList2 = new ArrayList(AbstractC2370p.m11047u(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(AbstractC4314a.m22621g((String) it.next(), 0, 0, false, 7, null));
            }
            List<String> list2 = this.f5237g;
            if (list2 != null) {
                ArrayList arrayList3 = new ArrayList(AbstractC2370p.m11047u(list2, 10));
                for (String str3 : list2) {
                    arrayList3.add(str3 != null ? AbstractC4314a.m22621g(str3, 0, 0, true, 3, null) : null);
                }
                arrayList = arrayList3;
            } else {
                arrayList = null;
            }
            String str4 = this.f5238h;
            return new C1329A(str, strM22621g, strM22621g2, str2, iM5727b, arrayList2, arrayList, str4 != null ? AbstractC4314a.m22621g(str4, 0, 0, false, 7, null) : null, toString(), null);
        }

        /* JADX INFO: renamed from: c */
        public final a m5740c(String str) {
            String strM22616b;
            this.f5237g = (str == null || (strM22616b = AbstractC4314a.m22616b(str, 0, 0, " \"'<>#", true, false, true, false, 83, null)) == null) ? null : m5726A(strM22616b);
            return this;
        }

        /* JADX INFO: renamed from: d */
        public final List m5741d() {
            return this.f5236f;
        }

        /* JADX INFO: renamed from: e */
        public final a m5742e(String str) {
            AbstractC6232n.m31003e(str, "host");
            String strM6910k = AbstractC1487h.m6910k(AbstractC4314a.m22621g(str, 0, 0, false, 7, null));
            if (strM6910k != null) {
                this.f5234d = strM6910k;
                return this;
            }
            throw new IllegalArgumentException("unexpected host: " + str);
        }

        /* JADX INFO: renamed from: h */
        public final a m5743h(C1329A c1329a, String str) {
            int iM6930k;
            boolean z8;
            int i8;
            int i9;
            char c9;
            String str2 = str;
            AbstractC6232n.m31003e(str2, "input");
            int iM6937r = AbstractC1489j.m6937r(str2, 0, 0, 3, null);
            int iM6939t = AbstractC1489j.m6939t(str2, iM6937r, 0, 2, null);
            int iM5735r = m5735r(str2, iM6937r, iM6939t);
            boolean z9 = true;
            if (iM5735r != -1) {
                if (AbstractC6817n.m32630K(str2, "https:", iM6937r, true)) {
                    this.f5231a = "https";
                    iM6937r += 6;
                } else {
                    if (!AbstractC6817n.m32630K(str2, "http:", iM6937r, true)) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Expected URL scheme 'http' or 'https' but was '");
                        String strSubstring = str2.substring(0, iM5735r);
                        AbstractC6232n.m31002d(strSubstring, "substring(...)");
                        sb.append(strSubstring);
                        sb.append('\'');
                        throw new IllegalArgumentException(sb.toString());
                    }
                    this.f5231a = "http";
                    iM6937r += 5;
                }
            } else {
                if (c1329a == null) {
                    if (str2.length() > 6) {
                        str2 = AbstractC6817n.m32563a1(str2, 6) + "...";
                    }
                    throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but no scheme was found for " + str2);
                }
                this.f5231a = c1329a.m5723p();
            }
            int iM5736y = m5736y(str2, iM6937r, iM6939t);
            char c10 = '?';
            char c11 = '#';
            if (iM5736y >= 2 || c1329a == null || !AbstractC6232n.m30999a(c1329a.m5723p(), this.f5231a)) {
                boolean z10 = false;
                boolean z11 = false;
                int i10 = iM6937r + iM5736y;
                while (true) {
                    iM6930k = AbstractC1489j.m6930k(str2, "@/\\?#", i10, iM6939t);
                    byte bCharAt = iM6930k != iM6939t ? str2.charAt(iM6930k) : (byte) -1;
                    if (bCharAt == -1 || bCharAt == c11 || bCharAt == 47 || bCharAt == 92 || bCharAt == c10) {
                        break;
                    }
                    if (bCharAt == 64) {
                        if (z10) {
                            z8 = z9;
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(this.f5233c);
                            sb2.append("%40");
                            str2 = str;
                            i8 = iM6930k;
                            sb2.append(AbstractC4314a.m22616b(str2, i10, iM6930k, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, 112, null));
                            this.f5233c = sb2.toString();
                        } else {
                            int iM6929j = AbstractC1489j.m6929j(str2, ':', i10, iM6930k);
                            z8 = z9;
                            String strM22616b = AbstractC4314a.m22616b(str2, i10, iM6929j, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, 112, null);
                            if (z11) {
                                strM22616b = this.f5232b + "%40" + strM22616b;
                            }
                            this.f5232b = strM22616b;
                            if (iM6929j != iM6930k) {
                                i9 = iM6930k;
                                this.f5233c = AbstractC4314a.m22616b(str, iM6929j + 1, i9, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, 112, null);
                                z10 = z8;
                            } else {
                                i9 = iM6930k;
                            }
                            str2 = str;
                            i8 = i9;
                            z11 = z8;
                        }
                        i10 = i8 + 1;
                        z9 = z8;
                        c11 = '#';
                        c10 = '?';
                    }
                }
                int iM5732m = m5732m(str2, i10, iM6930k);
                int i11 = iM5732m + 1;
                if (i11 < iM6930k) {
                    this.f5234d = AbstractC1487h.m6910k(AbstractC4314a.m22621g(str2, i10, iM5732m, false, 4, null));
                    int iM5730i = m5730i(str2, i11, iM6930k);
                    this.f5235e = iM5730i;
                    if (iM5730i == -1) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("Invalid URL port: \"");
                        String strSubstring2 = str2.substring(i11, iM6930k);
                        AbstractC6232n.m31002d(strSubstring2, "substring(...)");
                        sb3.append(strSubstring2);
                        sb3.append('\"');
                        throw new IllegalArgumentException(sb3.toString().toString());
                    }
                } else {
                    this.f5234d = AbstractC1487h.m6910k(AbstractC4314a.m22621g(str2, i10, iM5732m, false, 4, null));
                    b bVar = C1329A.f5221j;
                    String str3 = this.f5231a;
                    AbstractC6232n.m31000b(str3);
                    this.f5235e = bVar.m5756b(str3);
                }
                if (this.f5234d == null) {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append("Invalid URL host: \"");
                    String strSubstring3 = str2.substring(i10, iM5732m);
                    AbstractC6232n.m31002d(strSubstring3, "substring(...)");
                    sb4.append(strSubstring3);
                    sb4.append('\"');
                    throw new IllegalArgumentException(sb4.toString().toString());
                }
                iM6937r = iM6930k;
            } else {
                this.f5232b = c1329a.m5714f();
                this.f5233c = c1329a.m5710b();
                this.f5234d = c1329a.m5715g();
                this.f5235e = c1329a.m5719l();
                this.f5236f.clear();
                this.f5236f.addAll(c1329a.m5712d());
                if (iM6937r == iM6939t || str2.charAt(iM6937r) == '#') {
                    m5740c(c1329a.m5713e());
                }
            }
            int iM6930k2 = AbstractC1489j.m6930k(str2, "?#", iM6937r, iM6939t);
            m5734p(str2, iM6937r, iM6930k2);
            if (iM6930k2 >= iM6939t || str2.charAt(iM6930k2) != '?') {
                c9 = '#';
            } else {
                c9 = '#';
                int iM6929j2 = AbstractC1489j.m6929j(str2, '#', iM6930k2, iM6939t);
                this.f5237g = m5726A(AbstractC4314a.m22616b(str2, iM6930k2 + 1, iM6929j2, " \"'<>#", true, false, true, false, 80, null));
                iM6930k2 = iM6929j2;
            }
            if (iM6930k2 < iM6939t && str2.charAt(iM6930k2) == c9) {
                this.f5238h = AbstractC4314a.m22616b(str2, iM6930k2 + 1, iM6939t, "", true, false, false, true, 48, null);
            }
            return this;
        }

        /* JADX INFO: renamed from: j */
        public final a m5744j(String str) {
            AbstractC6232n.m31003e(str, "password");
            this.f5233c = AbstractC4314a.m22616b(str, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, 123, null);
            return this;
        }

        /* JADX INFO: renamed from: l */
        public final a m5745l(int i8) {
            if (1 <= i8 && i8 < 65536) {
                this.f5235e = i8;
                return this;
            }
            throw new IllegalArgumentException(("unexpected port: " + i8).toString());
        }

        /* JADX INFO: renamed from: o */
        public final a m5746o() {
            String str = this.f5234d;
            this.f5234d = str != null ? new C6815l("[\"<>^`{|}]").m32593c(str, "") : null;
            int size = this.f5236f.size();
            for (int i8 = 0; i8 < size; i8++) {
                List list = this.f5236f;
                list.set(i8, AbstractC4314a.m22616b((String) list.get(i8), 0, 0, "[]", true, true, false, false, 99, null));
            }
            List list2 = this.f5237g;
            if (list2 != null) {
                int size2 = list2.size();
                for (int i9 = 0; i9 < size2; i9++) {
                    String str2 = (String) list2.get(i9);
                    list2.set(i9, str2 != null ? AbstractC4314a.m22616b(str2, 0, 0, "\\^`{|}", true, true, true, false, 67, null) : null);
                }
            }
            String str3 = this.f5238h;
            this.f5238h = str3 != null ? AbstractC4314a.m22616b(str3, 0, 0, " \"#<>\\^`{|}", true, true, false, true, 35, null) : null;
            return this;
        }

        /* JADX INFO: renamed from: q */
        public final a m5747q(String str) {
            AbstractC6232n.m31003e(str, "scheme");
            if (AbstractC6817n.m32622C(str, "http", true)) {
                this.f5231a = "http";
                return this;
            }
            if (AbstractC6817n.m32622C(str, "https", true)) {
                this.f5231a = "https";
                return this;
            }
            throw new IllegalArgumentException("unexpected scheme: " + str);
        }

        /* JADX INFO: renamed from: s */
        public final void m5748s(String str) {
            this.f5238h = str;
        }

        /* JADX INFO: renamed from: t */
        public final void m5749t(String str) {
            AbstractC6232n.m31003e(str, "<set-?>");
            this.f5233c = str;
        }

        /* JADX WARN: Code duplicated, block: B:29:0x0085  */
        public String toString() {
            StringBuilder sb = new StringBuilder();
            String str = this.f5231a;
            if (str != null) {
                sb.append(str);
                sb.append("://");
            } else {
                sb.append("//");
            }
            if (this.f5232b.length() > 0 || this.f5233c.length() > 0) {
                sb.append(this.f5232b);
                if (this.f5233c.length() > 0) {
                    sb.append(':');
                    sb.append(this.f5233c);
                }
                sb.append('@');
            }
            String str2 = this.f5234d;
            if (str2 != null) {
                AbstractC6232n.m31000b(str2);
                if (AbstractC6817n.m32521S(str2, ':', false, 2, null)) {
                    sb.append('[');
                    sb.append(this.f5234d);
                    sb.append(']');
                } else {
                    sb.append(this.f5234d);
                }
            }
            if (this.f5235e != -1 || this.f5231a != null) {
                int iM5727b = m5727b();
                String str3 = this.f5231a;
                if (str3 != null) {
                    b bVar = C1329A.f5221j;
                    AbstractC6232n.m31000b(str3);
                    if (iM5727b != bVar.m5756b(str3)) {
                        sb.append(':');
                        sb.append(iM5727b);
                    }
                } else {
                    sb.append(':');
                    sb.append(iM5727b);
                }
            }
            m5737z(this.f5236f, sb);
            if (this.f5237g != null) {
                sb.append('?');
                b bVar2 = C1329A.f5221j;
                List list = this.f5237g;
                AbstractC6232n.m31000b(list);
                bVar2.m5755e(list, sb);
            }
            if (this.f5238h != null) {
                sb.append('#');
                sb.append(this.f5238h);
            }
            return sb.toString();
        }

        /* JADX INFO: renamed from: u */
        public final void m5750u(String str) {
            AbstractC6232n.m31003e(str, "<set-?>");
            this.f5232b = str;
        }

        /* JADX INFO: renamed from: v */
        public final void m5751v(String str) {
            this.f5234d = str;
        }

        /* JADX INFO: renamed from: w */
        public final void m5752w(int i8) {
            this.f5235e = i8;
        }

        /* JADX INFO: renamed from: x */
        public final void m5753x(String str) {
            this.f5231a = str;
        }
    }

    /* JADX INFO: renamed from: J7.A$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {
        public /* synthetic */ b(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public final void m5755e(List list, StringBuilder sb) {
            C6581a c6581aJ = AbstractC6584d.m32096j(AbstractC6584d.m32097k(0, list.size()), 2);
            int iM32078b = c6581aJ.m32078b();
            int iM32079d = c6581aJ.m32079d();
            int iM32080e = c6581aJ.m32080e();
            if ((iM32080e <= 0 || iM32078b > iM32079d) && (iM32080e >= 0 || iM32079d > iM32078b)) {
                return;
            }
            while (true) {
                String str = (String) list.get(iM32078b);
                String str2 = (String) list.get(iM32078b + 1);
                if (iM32078b > 0) {
                    sb.append('&');
                }
                sb.append(str);
                if (str2 != null) {
                    sb.append('=');
                    sb.append(str2);
                }
                if (iM32078b == iM32079d) {
                    return;
                } else {
                    iM32078b += iM32080e;
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public final int m5756b(String str) {
            AbstractC6232n.m31003e(str, "scheme");
            if (AbstractC6232n.m30999a(str, "http")) {
                return 80;
            }
            return AbstractC6232n.m30999a(str, "https") ? 443 : -1;
        }

        /* JADX INFO: renamed from: c */
        public final C1329A m5757c(String str) {
            AbstractC6232n.m31003e(str, "<this>");
            return new a().m5743h(null, str).m5739a();
        }

        /* JADX INFO: renamed from: d */
        public final C1329A m5758d(String str) {
            AbstractC6232n.m31003e(str, "<this>");
            try {
                return m5757c(str);
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        private b() {
        }
    }

    public /* synthetic */ C1329A(String str, String str2, String str3, String str4, int i8, List list, List list2, String str5, String str6, AbstractC6226h abstractC6226h) {
        this(str, str2, str3, str4, i8, list, list2, str5, str6);
    }

    /* JADX INFO: renamed from: k */
    public static final C1329A m5708k(String str) {
        return f5221j.m5758d(str);
    }

    /* JADX INFO: renamed from: a */
    public final String m5709a() {
        if (this.f5229h == null) {
            return null;
        }
        String strSubstring = this.f5230i.substring(AbstractC6817n.m32539e0(this.f5230i, '#', 0, false, 6, null) + 1);
        AbstractC6232n.m31002d(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: b */
    public final String m5710b() {
        if (this.f5224c.length() == 0) {
            return "";
        }
        String strSubstring = this.f5230i.substring(AbstractC6817n.m32539e0(this.f5230i, ':', this.f5222a.length() + 3, false, 4, null) + 1, AbstractC6817n.m32539e0(this.f5230i, '@', 0, false, 6, null));
        AbstractC6232n.m31002d(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: c */
    public final String m5711c() {
        int iE0 = AbstractC6817n.m32539e0(this.f5230i, '/', this.f5222a.length() + 3, false, 4, null);
        String str = this.f5230i;
        String strSubstring = this.f5230i.substring(iE0, AbstractC1489j.m6930k(str, "?#", iE0, str.length()));
        AbstractC6232n.m31002d(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: d */
    public final List m5712d() {
        int iE0 = AbstractC6817n.m32539e0(this.f5230i, '/', this.f5222a.length() + 3, false, 4, null);
        String str = this.f5230i;
        int iM6930k = AbstractC1489j.m6930k(str, "?#", iE0, str.length());
        ArrayList arrayList = new ArrayList();
        while (iE0 < iM6930k) {
            int i8 = iE0 + 1;
            int iM6929j = AbstractC1489j.m6929j(this.f5230i, '/', i8, iM6930k);
            String strSubstring = this.f5230i.substring(i8, iM6929j);
            AbstractC6232n.m31002d(strSubstring, "substring(...)");
            arrayList.add(strSubstring);
            iE0 = iM6929j;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public final String m5713e() {
        if (this.f5228g == null) {
            return null;
        }
        int iE0 = AbstractC6817n.m32539e0(this.f5230i, '?', 0, false, 6, null) + 1;
        String str = this.f5230i;
        String strSubstring = this.f5230i.substring(iE0, AbstractC1489j.m6929j(str, '#', iE0, str.length()));
        AbstractC6232n.m31002d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C1329A) && AbstractC6232n.m30999a(((C1329A) obj).f5230i, this.f5230i);
    }

    /* JADX INFO: renamed from: f */
    public final String m5714f() {
        if (this.f5223b.length() == 0) {
            return "";
        }
        int length = this.f5222a.length() + 3;
        String str = this.f5230i;
        String strSubstring = this.f5230i.substring(length, AbstractC1489j.m6930k(str, ":@", length, str.length()));
        AbstractC6232n.m31002d(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: g */
    public final String m5715g() {
        return this.f5225d;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m5716h() {
        return AbstractC6232n.m30999a(this.f5222a, "https");
    }

    public int hashCode() {
        return this.f5230i.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public final a m5717i() {
        a aVar = new a();
        aVar.m5753x(this.f5222a);
        aVar.m5750u(m5714f());
        aVar.m5749t(m5710b());
        aVar.m5751v(this.f5225d);
        aVar.m5752w(this.f5226e != f5221j.m5756b(this.f5222a) ? this.f5226e : -1);
        aVar.m5741d().clear();
        aVar.m5741d().addAll(m5712d());
        aVar.m5740c(m5713e());
        aVar.m5748s(m5709a());
        return aVar;
    }

    /* JADX INFO: renamed from: j */
    public final a m5718j(String str) {
        AbstractC6232n.m31003e(str, "link");
        try {
            return new a().m5743h(this, str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: l */
    public final int m5719l() {
        return this.f5226e;
    }

    /* JADX INFO: renamed from: m */
    public final String m5720m() {
        if (this.f5228g == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        f5221j.m5755e(this.f5228g, sb);
        return sb.toString();
    }

    /* JADX INFO: renamed from: n */
    public final String m5721n() {
        a aVarM5718j = m5718j("/...");
        AbstractC6232n.m31000b(aVarM5718j);
        return aVarM5718j.m5738B("").m5744j("").m5739a().toString();
    }

    /* JADX INFO: renamed from: o */
    public final C1329A m5722o(String str) {
        AbstractC6232n.m31003e(str, "link");
        a aVarM5718j = m5718j(str);
        if (aVarM5718j != null) {
            return aVarM5718j.m5739a();
        }
        return null;
    }

    /* JADX INFO: renamed from: p */
    public final String m5723p() {
        return this.f5222a;
    }

    /* JADX INFO: renamed from: q */
    public final URI m5724q() {
        String string = m5717i().m5746o().toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e9) {
            try {
                URI uriCreate = URI.create(new C6815l("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]").m32593c(string, ""));
                AbstractC6232n.m31000b(uriCreate);
                return uriCreate;
            } catch (Exception unused) {
                throw new RuntimeException(e9);
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public final URL m5725r() {
        try {
            return new URL(this.f5230i);
        } catch (MalformedURLException e9) {
            throw new RuntimeException(e9);
        }
    }

    public String toString() {
        return this.f5230i;
    }

    private C1329A(String str, String str2, String str3, String str4, int i8, List list, List list2, String str5, String str6) {
        this.f5222a = str;
        this.f5223b = str2;
        this.f5224c = str3;
        this.f5225d = str4;
        this.f5226e = i8;
        this.f5227f = list;
        this.f5228g = list2;
        this.f5229h = str5;
        this.f5230i = str6;
    }
}
