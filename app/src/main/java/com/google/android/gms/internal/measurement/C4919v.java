package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.v */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4919v implements Iterable, InterfaceC4883r {

    /* JADX INFO: renamed from: n */
    private final String f21672n;

    public C4919v(String str) {
        if (str == null) {
            throw new IllegalArgumentException("StringValue cannot be null.");
        }
        this.f21672n = str;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4883r
    /* JADX INFO: renamed from: b */
    public final String mo24541b() {
        return this.f21672n;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4883r
    /* JADX INFO: renamed from: d */
    public final Double mo24542d() {
        String str = this.f21672n;
        if (str.isEmpty()) {
            return Double.valueOf(0.0d);
        }
        try {
            return Double.valueOf(str);
        } catch (NumberFormatException unused) {
            return Double.valueOf(Double.NaN);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4883r
    /* JADX INFO: renamed from: e */
    public final Iterator mo24543e() {
        return new C4901t(this);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C4919v) {
            return this.f21672n.equals(((C4919v) obj).f21672n);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4883r
    /* JADX INFO: renamed from: f */
    public final Boolean mo24544f() {
        return Boolean.valueOf(!this.f21672n.isEmpty());
    }

    public final int hashCode() {
        return this.f21672n.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C4910u(this);
    }

    /* JADX INFO: renamed from: l */
    final /* synthetic */ String m24984l() {
        return this.f21672n;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4883r
    /* JADX INFO: renamed from: m */
    public final InterfaceC4883r mo24546m() {
        return new C4919v(this.f21672n);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:102:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:108:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:111:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:113:0x02fe A[LOOP:0: B:112:0x02fc->B:113:0x02fe, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:116:0x0311  */
    /* JADX WARN: Code duplicated, block: B:118:0x031d  */
    /* JADX WARN: Code duplicated, block: B:120:0x0328  */
    /* JADX WARN: Code duplicated, block: B:121:0x033c  */
    /* JADX WARN: Code duplicated, block: B:124:0x0346  */
    /* JADX WARN: Code duplicated, block: B:125:0x0353  */
    /* JADX WARN: Code duplicated, block: B:128:0x0363  */
    /* JADX WARN: Code duplicated, block: B:129:0x0376  */
    /* JADX WARN: Code duplicated, block: B:132:0x0385  */
    /* JADX WARN: Code duplicated, block: B:133:0x0390  */
    /* JADX WARN: Code duplicated, block: B:136:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:138:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:140:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:141:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:144:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:146:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:148:0x0400  */
    /* JADX WARN: Code duplicated, block: B:150:0x040c  */
    /* JADX WARN: Code duplicated, block: B:152:0x041b  */
    /* JADX WARN: Code duplicated, block: B:154:0x0427  */
    /* JADX WARN: Code duplicated, block: B:156:0x0438  */
    /* JADX WARN: Code duplicated, block: B:158:0x0444  */
    /* JADX WARN: Code duplicated, block: B:161:0x0452  */
    /* JADX WARN: Code duplicated, block: B:164:0x0468  */
    /* JADX WARN: Code duplicated, block: B:165:0x046b  */
    /* JADX WARN: Code duplicated, block: B:168:0x0484  */
    /* JADX WARN: Code duplicated, block: B:169:0x0487  */
    /* JADX WARN: Code duplicated, block: B:172:0x049b  */
    /* JADX WARN: Code duplicated, block: B:174:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:176:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:178:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:180:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:183:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:185:0x04f9  */
    /* JADX WARN: Code duplicated, block: B:187:0x0505  */
    /* JADX WARN: Code duplicated, block: B:189:0x050f  */
    /* JADX WARN: Code duplicated, block: B:191:0x0521  */
    /* JADX WARN: Code duplicated, block: B:193:0x052d  */
    /* JADX WARN: Code duplicated, block: B:195:0x0533  */
    /* JADX WARN: Code duplicated, block: B:198:0x0541 A[LOOP:1: B:196:0x053b->B:198:0x0541, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:202:0x0560  */
    /* JADX WARN: Code duplicated, block: B:204:0x056e  */
    /* JADX WARN: Code duplicated, block: B:206:0x0578  */
    /* JADX WARN: Code duplicated, block: B:207:0x0591  */
    /* JADX WARN: Code duplicated, block: B:217:0x05ae  */
    /* JADX WARN: Code duplicated, block: B:219:0x05ba  */
    /* JADX WARN: Code duplicated, block: B:221:0x05ca  */
    /* JADX WARN: Code duplicated, block: B:223:0x05d8  */
    /* JADX WARN: Code duplicated, block: B:225:0x05dc  */
    /* JADX WARN: Code duplicated, block: B:227:0x05ec  */
    /* JADX WARN: Code duplicated, block: B:229:0x0608  */
    /* JADX WARN: Code duplicated, block: B:231:0x060b  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c6 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:44:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:48:0x00df  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:53:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:54:0x0100  */
    /* JADX WARN: Code duplicated, block: B:57:0x0127  */
    /* JADX WARN: Code duplicated, block: B:59:0x0133  */
    /* JADX WARN: Code duplicated, block: B:61:0x013e  */
    /* JADX WARN: Code duplicated, block: B:63:0x0154  */
    /* JADX WARN: Code duplicated, block: B:66:0x0168  */
    /* JADX WARN: Code duplicated, block: B:68:0x016c  */
    /* JADX WARN: Code duplicated, block: B:69:0x0192  */
    /* JADX WARN: Code duplicated, block: B:72:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:74:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:76:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:77:0x0206  */
    /* JADX WARN: Code duplicated, block: B:80:0x020e  */
    /* JADX WARN: Code duplicated, block: B:82:0x0227  */
    /* JADX WARN: Code duplicated, block: B:85:0x0256  */
    /* JADX WARN: Code duplicated, block: B:87:0x0262  */
    /* JADX WARN: Code duplicated, block: B:89:0x026d  */
    /* JADX WARN: Code duplicated, block: B:91:0x027d  */
    /* JADX WARN: Code duplicated, block: B:93:0x0289  */
    /* JADX WARN: Code duplicated, block: B:94:0x028e  */
    /* JADX WARN: Code duplicated, block: B:96:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:97:0x02ba  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.InterfaceC4883r
    /* JADX INFO: renamed from: o */
    public final InterfaceC4883r mo24548o(String str, C4676T1 c4676t1, List list) {
        String str2;
        int i8;
        String str3;
        String strMo24541b;
        int i9;
        String str4;
        InterfaceC4883r interfaceC4883rM23996a;
        int i10;
        int i11;
        int iM24970i;
        C4919v c4919v;
        StringBuilder sb;
        int i12;
        double dDoubleValue;
        double dM24970i;
        int i13;
        int i14;
        String strMo24541b2;
        String str5;
        double dDoubleValue2;
        double dM24970i2;
        double dMin;
        double length;
        double dM24970i3;
        double dMin2;
        String str6;
        ArrayList arrayList;
        String strMo24541b3;
        long jM24969h;
        String[] strArrSplit;
        int length2;
        int i15;
        int i16;
        boolean zIsEmpty;
        String str7;
        int iM24970i2;
        int length3;
        InterfaceC4883r interfaceC4883rMo23789a;
        String str8;
        String str9;
        int iIndexOf;
        int i17;
        C4676T1 c4676t2;
        double dDoubleValue3;
        if ("charAt".equals(str) || "concat".equals(str) || "hasOwnProperty".equals(str) || "indexOf".equals(str) || "lastIndexOf".equals(str) || "match".equals(str) || "replace".equals(str) || "search".equals(str) || "slice".equals(str) || "split".equals(str) || "substring".equals(str) || "toLowerCase".equals(str) || "toLocaleLowerCase".equals(str) || "toString".equals(str) || "toUpperCase".equals(str)) {
            str2 = "toLocaleUpperCase";
            i8 = 0;
        } else {
            str2 = "toLocaleUpperCase";
            i8 = 0;
            if (!str2.equals(str)) {
                str3 = "trim";
                if (!str3.equals(str)) {
                    throw new IllegalArgumentException(String.format("%s is not a String function", str));
                }
            }
            strMo24541b = "undefined";
            switch (str.hashCode()) {
                case -1789698943:
                    i9 = i8;
                    if (str.equals("hasOwnProperty")) {
                        AbstractC4913u2.m24962a("hasOwnProperty", 1, list);
                        str4 = this.f21672n;
                        interfaceC4883rM23996a = c4676t1.m23996a((InterfaceC4883r) list.get(i9));
                        if ("length".equals(interfaceC4883rM23996a.mo24541b())) {
                            return InterfaceC4883r.f21549h;
                        }
                        double dDoubleValue4 = interfaceC4883rM23996a.mo24542d().doubleValue();
                        return (dDoubleValue4 == Math.floor(dDoubleValue4) || (i10 = (int) dDoubleValue4) < 0 || i10 >= str4.length()) ? InterfaceC4883r.f21550i : InterfaceC4883r.f21549h;
                    }
                    throw new IllegalArgumentException("Command not supported");
                case -1776922004:
                    i11 = i8;
                    if (str.equals("toString")) {
                        AbstractC4913u2.m24962a("toString", i11, list);
                        return this;
                    }
                    throw new IllegalArgumentException("Command not supported");
                case -1464939364:
                    if (str.equals("toLocaleLowerCase")) {
                        AbstractC4913u2.m24962a("toLocaleLowerCase", 0, list);
                        return new C4919v(this.f21672n.toLowerCase());
                    }
                    throw new IllegalArgumentException("Command not supported");
                case -1361633751:
                    if (str.equals("charAt")) {
                        AbstractC4913u2.m24964c("charAt", 1, list);
                        if (list.isEmpty()) {
                            iM24970i = 0;
                        } else {
                            iM24970i = (int) AbstractC4913u2.m24970i(c4676t1.m23996a((InterfaceC4883r) list.get(0)).mo24542d().doubleValue());
                        }
                        String str10 = this.f21672n;
                        return (iM24970i >= 0 || iM24970i >= str10.length()) ? InterfaceC4883r.f21551j : new C4919v(String.valueOf(str10.charAt(iM24970i)));
                    }
                    throw new IllegalArgumentException("Command not supported");
                case -1354795244:
                    c4919v = this;
                    if (str.equals("concat")) {
                        if (!list.isEmpty()) {
                            sb = new StringBuilder(c4919v.f21672n);
                            for (i12 = 0; i12 < list.size(); i12++) {
                                sb.append(c4676t1.m23996a((InterfaceC4883r) list.get(i12)).mo24541b());
                            }
                            return new C4919v(sb.toString());
                        }
                        return c4919v;
                    }
                    throw new IllegalArgumentException("Command not supported");
                case -1137582698:
                    if (str.equals("toLowerCase")) {
                        AbstractC4913u2.m24962a("toLowerCase", 0, list);
                        return new C4919v(this.f21672n.toLowerCase(Locale.ENGLISH));
                    }
                    throw new IllegalArgumentException("Command not supported");
                case -906336856:
                    if (str.equals("search")) {
                        AbstractC4913u2.m24964c("search", 1, list);
                        Matcher matcher = Pattern.compile(list.isEmpty() ? "undefined" : c4676t1.m23996a((InterfaceC4883r) list.get(0)).mo24541b()).matcher(this.f21672n);
                        return matcher.find() ? new C4811j(Double.valueOf(matcher.start())) : new C4811j(Double.valueOf(-1.0d));
                    }
                    throw new IllegalArgumentException("Command not supported");
                case -726908483:
                    if (str.equals(str2)) {
                        AbstractC4913u2.m24962a(str2, 0, list);
                        return new C4919v(this.f21672n.toUpperCase());
                    }
                    throw new IllegalArgumentException("Command not supported");
                case -467511597:
                    if (str.equals("lastIndexOf")) {
                        AbstractC4913u2.m24964c("lastIndexOf", 2, list);
                        String str11 = this.f21672n;
                        String strMo24541b4 = list.size() > 0 ? c4676t1.m23996a((InterfaceC4883r) list.get(0)).mo24541b() : "undefined";
                        if (list.size() < 2) {
                            dDoubleValue = Double.NaN;
                        } else {
                            dDoubleValue = c4676t1.m23996a((InterfaceC4883r) list.get(1)).mo24542d().doubleValue();
                        }
                        if (Double.isNaN(dDoubleValue)) {
                            dM24970i = Double.POSITIVE_INFINITY;
                        } else {
                            dM24970i = AbstractC4913u2.m24970i(dDoubleValue);
                        }
                        return new C4811j(Double.valueOf(str11.lastIndexOf(strMo24541b4, (int) dM24970i)));
                    }
                    throw new IllegalArgumentException("Command not supported");
                case -399551817:
                    i13 = i8;
                    if (str.equals("toUpperCase")) {
                        AbstractC4913u2.m24962a("toUpperCase", i13, list);
                        return new C4919v(this.f21672n.toUpperCase(Locale.ENGLISH));
                    }
                    throw new IllegalArgumentException("Command not supported");
                case 3568674:
                    i14 = i8;
                    if (str.equals(str3)) {
                        AbstractC4913u2.m24962a("toUpperCase", i14, list);
                        return new C4919v(this.f21672n.trim());
                    }
                    throw new IllegalArgumentException("Command not supported");
                case 103668165:
                    if (str.equals("match")) {
                        AbstractC4913u2.m24964c("match", 1, list);
                        String str12 = this.f21672n;
                        if (list.size() <= 0) {
                            strMo24541b2 = "";
                        } else {
                            strMo24541b2 = c4676t1.m23996a((InterfaceC4883r) list.get(0)).mo24541b();
                        }
                        Matcher matcher2 = Pattern.compile(strMo24541b2).matcher(str12);
                        return matcher2.find() ? new C4775f(Arrays.asList(new C4919v(matcher2.group()))) : InterfaceC4883r.f21545d;
                    }
                    throw new IllegalArgumentException("Command not supported");
                case 109526418:
                    if (str.equals("slice")) {
                        AbstractC4913u2.m24964c("slice", 2, list);
                        str5 = this.f21672n;
                        if (list.isEmpty()) {
                            dDoubleValue2 = 0.0d;
                        } else {
                            dDoubleValue2 = c4676t1.m23996a((InterfaceC4883r) list.get(0)).mo24542d().doubleValue();
                        }
                        dM24970i2 = AbstractC4913u2.m24970i(dDoubleValue2);
                        if (dM24970i2 < 0.0d) {
                            dMin = Math.max(((double) str5.length()) + dM24970i2, 0.0d);
                        } else {
                            dMin = Math.min(dM24970i2, str5.length());
                        }
                        if (list.size() > 1) {
                            length = c4676t1.m23996a((InterfaceC4883r) list.get(1)).mo24542d().doubleValue();
                        } else {
                            length = str5.length();
                        }
                        dM24970i3 = AbstractC4913u2.m24970i(length);
                        if (dM24970i3 < 0.0d) {
                            dMin2 = Math.max(((double) str5.length()) + dM24970i3, 0.0d);
                        } else {
                            dMin2 = Math.min(dM24970i3, str5.length());
                        }
                        int i18 = (int) dMin;
                        return new C4919v(str5.substring(i18, Math.max(0, ((int) dMin2) - i18) + i18));
                    }
                    throw new IllegalArgumentException("Command not supported");
                case 109648666:
                    if (str.equals("split")) {
                        AbstractC4913u2.m24964c("split", 2, list);
                        str6 = this.f21672n;
                        if (str6.length() == 0) {
                            return new C4775f(Arrays.asList(this));
                        }
                        arrayList = new ArrayList();
                        if (list.isEmpty()) {
                            arrayList.add(this);
                        } else {
                            strMo24541b3 = c4676t1.m23996a((InterfaceC4883r) list.get(0)).mo24541b();
                            if (list.size() > 1) {
                                jM24969h = AbstractC4913u2.m24969h(c4676t1.m23996a((InterfaceC4883r) list.get(1)).mo24542d().doubleValue());
                            } else {
                                jM24969h = 2147483647L;
                            }
                            if (jM24969h == 0) {
                                return new C4775f();
                            }
                            strArrSplit = str6.split(Pattern.quote(strMo24541b3), ((int) jM24969h) + 1);
                            length2 = strArrSplit.length;
                            if (strMo24541b3.isEmpty() || length2 <= 0) {
                                i15 = length2;
                                i16 = 0;
                            } else {
                                zIsEmpty = strArrSplit[0].isEmpty();
                                i15 = length2 - 1;
                                if (!strArrSplit[i15].isEmpty()) {
                                    i16 = zIsEmpty;
                                    i15 = length2;
                                    i16 = zIsEmpty;
                                }
                            }
                            i16 = zIsEmpty;
                            if (length2 > jM24969h) {
                                i15--;
                            }
                            while (i16 < i15) {
                                arrayList.add(new C4919v(strArrSplit[i16]));
                                i16++;
                            }
                        }
                        return new C4775f(arrayList);
                    }
                    throw new IllegalArgumentException("Command not supported");
                case 530542161:
                    if (str.equals("substring")) {
                        AbstractC4913u2.m24964c("substring", 2, list);
                        str7 = this.f21672n;
                        if (list.isEmpty()) {
                            iM24970i2 = 0;
                        } else {
                            iM24970i2 = (int) AbstractC4913u2.m24970i(c4676t1.m23996a((InterfaceC4883r) list.get(0)).mo24542d().doubleValue());
                        }
                        if (list.size() > 1) {
                            length3 = (int) AbstractC4913u2.m24970i(c4676t1.m23996a((InterfaceC4883r) list.get(1)).mo24542d().doubleValue());
                        } else {
                            length3 = str7.length();
                        }
                        int iMin = Math.min(Math.max(iM24970i2, 0), str7.length());
                        int iMin2 = Math.min(Math.max(length3, 0), str7.length());
                        return new C4919v(str7.substring(Math.min(iMin, iMin2), Math.max(iMin, iMin2)));
                    }
                    throw new IllegalArgumentException("Command not supported");
                case 1094496948:
                    c4919v = this;
                    if (str.equals("replace")) {
                        AbstractC4913u2.m24964c("replace", 2, list);
                        interfaceC4883rMo23789a = InterfaceC4883r.f21544c;
                        if (!list.isEmpty()) {
                            strMo24541b = c4676t1.m23996a((InterfaceC4883r) list.get(0)).mo24541b();
                            if (list.size() > 1) {
                                interfaceC4883rMo23789a = c4676t1.m23996a((InterfaceC4883r) list.get(1));
                            }
                        }
                        str8 = strMo24541b;
                        str9 = c4919v.f21672n;
                        iIndexOf = str9.indexOf(str8);
                        if (iIndexOf >= 0) {
                            if (interfaceC4883rMo23789a instanceof AbstractC4820k) {
                                i17 = 0;
                                interfaceC4883rMo23789a = ((AbstractC4820k) interfaceC4883rMo23789a).mo23789a(c4676t1, Arrays.asList(new C4919v(str8), new C4811j(Double.valueOf(iIndexOf)), c4919v));
                            } else {
                                i17 = 0;
                            }
                            String strSubstring = str9.substring(i17, iIndexOf);
                            String strMo24541b5 = interfaceC4883rMo23789a.mo24541b();
                            String strSubstring2 = str9.substring(iIndexOf + str8.length());
                            StringBuilder sb2 = new StringBuilder(String.valueOf(strSubstring).length() + String.valueOf(strMo24541b5).length() + String.valueOf(strSubstring2).length());
                            sb2.append(strSubstring);
                            sb2.append(strMo24541b5);
                            sb2.append(strSubstring2);
                            return new C4919v(sb2.toString());
                        }
                        return c4919v;
                    }
                    throw new IllegalArgumentException("Command not supported");
                case 1943291465:
                    if (str.equals("indexOf")) {
                        AbstractC4913u2.m24964c("indexOf", 2, list);
                        String str13 = this.f21672n;
                        if (list.size() <= 0) {
                            c4676t2 = c4676t1;
                        } else {
                            c4676t2 = c4676t1;
                            strMo24541b = c4676t2.m23996a((InterfaceC4883r) list.get(i8)).mo24541b();
                        }
                        String str14 = strMo24541b;
                        if (list.size() < 2) {
                            dDoubleValue3 = 0.0d;
                        } else {
                            dDoubleValue3 = c4676t2.m23996a((InterfaceC4883r) list.get(1)).mo24542d().doubleValue();
                        }
                        return new C4811j(Double.valueOf(str13.indexOf(str14, (int) AbstractC4913u2.m24970i(dDoubleValue3))));
                    }
                default:
                    throw new IllegalArgumentException("Command not supported");
            }
        }
        str3 = "trim";
        strMo24541b = "undefined";
        switch (str.hashCode()) {
            case -1789698943:
                i9 = i8;
                if (str.equals("hasOwnProperty")) {
                    AbstractC4913u2.m24962a("hasOwnProperty", 1, list);
                    str4 = this.f21672n;
                    interfaceC4883rM23996a = c4676t1.m23996a((InterfaceC4883r) list.get(i9));
                    if ("length".equals(interfaceC4883rM23996a.mo24541b())) {
                        return InterfaceC4883r.f21549h;
                    }
                    double dDoubleValue5 = interfaceC4883rM23996a.mo24542d().doubleValue();
                    if (dDoubleValue5 == Math.floor(dDoubleValue5)) {
                    }
                    break;
                }
                throw new IllegalArgumentException("Command not supported");
            case -1776922004:
                i11 = i8;
                if (str.equals("toString")) {
                    AbstractC4913u2.m24962a("toString", i11, list);
                    return this;
                }
                throw new IllegalArgumentException("Command not supported");
            case -1464939364:
                if (str.equals("toLocaleLowerCase")) {
                    AbstractC4913u2.m24962a("toLocaleLowerCase", 0, list);
                    return new C4919v(this.f21672n.toLowerCase());
                }
                throw new IllegalArgumentException("Command not supported");
            case -1361633751:
                if (str.equals("charAt")) {
                    AbstractC4913u2.m24964c("charAt", 1, list);
                    if (list.isEmpty()) {
                        iM24970i = (int) AbstractC4913u2.m24970i(c4676t1.m23996a((InterfaceC4883r) list.get(0)).mo24542d().doubleValue());
                    } else {
                        iM24970i = 0;
                    }
                    String str15 = this.f21672n;
                    if (iM24970i >= 0) {
                    }
                    break;
                }
                throw new IllegalArgumentException("Command not supported");
            case -1354795244:
                c4919v = this;
                if (str.equals("concat")) {
                    if (!list.isEmpty()) {
                        sb = new StringBuilder(c4919v.f21672n);
                        while (i12 < list.size()) {
                            sb.append(c4676t1.m23996a((InterfaceC4883r) list.get(i12)).mo24541b());
                        }
                        return new C4919v(sb.toString());
                    }
                    return c4919v;
                }
                throw new IllegalArgumentException("Command not supported");
            case -1137582698:
                if (str.equals("toLowerCase")) {
                    AbstractC4913u2.m24962a("toLowerCase", 0, list);
                    return new C4919v(this.f21672n.toLowerCase(Locale.ENGLISH));
                }
                throw new IllegalArgumentException("Command not supported");
            case -906336856:
                if (str.equals("search")) {
                    AbstractC4913u2.m24964c("search", 1, list);
                    Matcher matcher3 = Pattern.compile(list.isEmpty() ? "undefined" : c4676t1.m23996a((InterfaceC4883r) list.get(0)).mo24541b()).matcher(this.f21672n);
                    if (matcher3.find()) {
                    }
                }
                throw new IllegalArgumentException("Command not supported");
            case -726908483:
                if (str.equals(str2)) {
                    AbstractC4913u2.m24962a(str2, 0, list);
                    return new C4919v(this.f21672n.toUpperCase());
                }
                throw new IllegalArgumentException("Command not supported");
            case -467511597:
                if (str.equals("lastIndexOf")) {
                    AbstractC4913u2.m24964c("lastIndexOf", 2, list);
                    String str16 = this.f21672n;
                    String strMo24541b6 = list.size() > 0 ? c4676t1.m23996a((InterfaceC4883r) list.get(0)).mo24541b() : "undefined";
                    if (list.size() < 2) {
                        dDoubleValue = Double.NaN;
                    } else {
                        dDoubleValue = c4676t1.m23996a((InterfaceC4883r) list.get(1)).mo24542d().doubleValue();
                    }
                    if (Double.isNaN(dDoubleValue)) {
                        dM24970i = Double.POSITIVE_INFINITY;
                    } else {
                        dM24970i = AbstractC4913u2.m24970i(dDoubleValue);
                    }
                    return new C4811j(Double.valueOf(str16.lastIndexOf(strMo24541b6, (int) dM24970i)));
                }
                throw new IllegalArgumentException("Command not supported");
            case -399551817:
                i13 = i8;
                if (str.equals("toUpperCase")) {
                    AbstractC4913u2.m24962a("toUpperCase", i13, list);
                    return new C4919v(this.f21672n.toUpperCase(Locale.ENGLISH));
                }
                throw new IllegalArgumentException("Command not supported");
            case 3568674:
                i14 = i8;
                if (str.equals(str3)) {
                    AbstractC4913u2.m24962a("toUpperCase", i14, list);
                    return new C4919v(this.f21672n.trim());
                }
                throw new IllegalArgumentException("Command not supported");
            case 103668165:
                if (str.equals("match")) {
                    AbstractC4913u2.m24964c("match", 1, list);
                    String str17 = this.f21672n;
                    if (list.size() <= 0) {
                        strMo24541b2 = "";
                    } else {
                        strMo24541b2 = c4676t1.m23996a((InterfaceC4883r) list.get(0)).mo24541b();
                    }
                    Matcher matcher4 = Pattern.compile(strMo24541b2).matcher(str17);
                    if (matcher4.find()) {
                    }
                }
                throw new IllegalArgumentException("Command not supported");
            case 109526418:
                if (str.equals("slice")) {
                    AbstractC4913u2.m24964c("slice", 2, list);
                    str5 = this.f21672n;
                    if (list.isEmpty()) {
                        dDoubleValue2 = c4676t1.m23996a((InterfaceC4883r) list.get(0)).mo24542d().doubleValue();
                    } else {
                        dDoubleValue2 = 0.0d;
                    }
                    dM24970i2 = AbstractC4913u2.m24970i(dDoubleValue2);
                    if (dM24970i2 < 0.0d) {
                        dMin = Math.max(((double) str5.length()) + dM24970i2, 0.0d);
                    } else {
                        dMin = Math.min(dM24970i2, str5.length());
                    }
                    if (list.size() > 1) {
                        length = c4676t1.m23996a((InterfaceC4883r) list.get(1)).mo24542d().doubleValue();
                    } else {
                        length = str5.length();
                    }
                    dM24970i3 = AbstractC4913u2.m24970i(length);
                    if (dM24970i3 < 0.0d) {
                        dMin2 = Math.max(((double) str5.length()) + dM24970i3, 0.0d);
                    } else {
                        dMin2 = Math.min(dM24970i3, str5.length());
                    }
                    int i19 = (int) dMin;
                    return new C4919v(str5.substring(i19, Math.max(0, ((int) dMin2) - i19) + i19));
                }
                throw new IllegalArgumentException("Command not supported");
            case 109648666:
                if (str.equals("split")) {
                    AbstractC4913u2.m24964c("split", 2, list);
                    str6 = this.f21672n;
                    if (str6.length() == 0) {
                        return new C4775f(Arrays.asList(this));
                    }
                    arrayList = new ArrayList();
                    if (list.isEmpty()) {
                        arrayList.add(this);
                    } else {
                        strMo24541b3 = c4676t1.m23996a((InterfaceC4883r) list.get(0)).mo24541b();
                        if (list.size() > 1) {
                            jM24969h = AbstractC4913u2.m24969h(c4676t1.m23996a((InterfaceC4883r) list.get(1)).mo24542d().doubleValue());
                        } else {
                            jM24969h = 2147483647L;
                        }
                        if (jM24969h == 0) {
                            return new C4775f();
                        }
                        strArrSplit = str6.split(Pattern.quote(strMo24541b3), ((int) jM24969h) + 1);
                        length2 = strArrSplit.length;
                        if (strMo24541b3.isEmpty()) {
                            i15 = length2;
                            i16 = 0;
                        } else {
                            i15 = length2;
                            i16 = 0;
                        }
                        i16 = zIsEmpty;
                        if (length2 > jM24969h) {
                            i15--;
                        }
                        while (i16 < i15) {
                            arrayList.add(new C4919v(strArrSplit[i16]));
                            i16++;
                        }
                    }
                    return new C4775f(arrayList);
                }
                throw new IllegalArgumentException("Command not supported");
            case 530542161:
                if (str.equals("substring")) {
                    AbstractC4913u2.m24964c("substring", 2, list);
                    str7 = this.f21672n;
                    if (list.isEmpty()) {
                        iM24970i2 = (int) AbstractC4913u2.m24970i(c4676t1.m23996a((InterfaceC4883r) list.get(0)).mo24542d().doubleValue());
                    } else {
                        iM24970i2 = 0;
                    }
                    if (list.size() > 1) {
                        length3 = (int) AbstractC4913u2.m24970i(c4676t1.m23996a((InterfaceC4883r) list.get(1)).mo24542d().doubleValue());
                    } else {
                        length3 = str7.length();
                    }
                    int iMin3 = Math.min(Math.max(iM24970i2, 0), str7.length());
                    int iMin4 = Math.min(Math.max(length3, 0), str7.length());
                    return new C4919v(str7.substring(Math.min(iMin3, iMin4), Math.max(iMin3, iMin4)));
                }
                throw new IllegalArgumentException("Command not supported");
            case 1094496948:
                c4919v = this;
                if (str.equals("replace")) {
                    AbstractC4913u2.m24964c("replace", 2, list);
                    interfaceC4883rMo23789a = InterfaceC4883r.f21544c;
                    if (!list.isEmpty()) {
                        strMo24541b = c4676t1.m23996a((InterfaceC4883r) list.get(0)).mo24541b();
                        if (list.size() > 1) {
                            interfaceC4883rMo23789a = c4676t1.m23996a((InterfaceC4883r) list.get(1));
                        }
                    }
                    str8 = strMo24541b;
                    str9 = c4919v.f21672n;
                    iIndexOf = str9.indexOf(str8);
                    if (iIndexOf >= 0) {
                        if (interfaceC4883rMo23789a instanceof AbstractC4820k) {
                            i17 = 0;
                            interfaceC4883rMo23789a = ((AbstractC4820k) interfaceC4883rMo23789a).mo23789a(c4676t1, Arrays.asList(new C4919v(str8), new C4811j(Double.valueOf(iIndexOf)), c4919v));
                        } else {
                            i17 = 0;
                        }
                        String strSubstring3 = str9.substring(i17, iIndexOf);
                        String strMo24541b7 = interfaceC4883rMo23789a.mo24541b();
                        String strSubstring4 = str9.substring(iIndexOf + str8.length());
                        StringBuilder sb3 = new StringBuilder(String.valueOf(strSubstring3).length() + String.valueOf(strMo24541b7).length() + String.valueOf(strSubstring4).length());
                        sb3.append(strSubstring3);
                        sb3.append(strMo24541b7);
                        sb3.append(strSubstring4);
                        return new C4919v(sb3.toString());
                    }
                    return c4919v;
                }
                throw new IllegalArgumentException("Command not supported");
            case 1943291465:
                if (str.equals("indexOf")) {
                    AbstractC4913u2.m24964c("indexOf", 2, list);
                    String str18 = this.f21672n;
                    if (list.size() <= 0) {
                        c4676t2 = c4676t1;
                    } else {
                        c4676t2 = c4676t1;
                        strMo24541b = c4676t2.m23996a((InterfaceC4883r) list.get(i8)).mo24541b();
                    }
                    String str19 = strMo24541b;
                    if (list.size() < 2) {
                        dDoubleValue3 = 0.0d;
                    } else {
                        dDoubleValue3 = c4676t2.m23996a((InterfaceC4883r) list.get(1)).mo24542d().doubleValue();
                    }
                    return new C4811j(Double.valueOf(str18.indexOf(str19, (int) AbstractC4913u2.m24970i(dDoubleValue3))));
                }
            default:
                throw new IllegalArgumentException("Command not supported");
        }
    }

    public final String toString() {
        String str = this.f21672n;
        StringBuilder sb = new StringBuilder(str.length() + 2);
        sb.append("\"");
        sb.append(str);
        sb.append("\"");
        return sb.toString();
    }
}
