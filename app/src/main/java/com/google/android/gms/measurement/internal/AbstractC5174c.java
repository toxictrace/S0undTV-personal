package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.C4542E1;
import com.google.android.gms.internal.measurement.C4596K1;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import p239a4.AbstractC3261n;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC5174c {

    /* JADX INFO: renamed from: a */
    final String f22219a;

    /* JADX INFO: renamed from: b */
    final int f22220b;

    /* JADX INFO: renamed from: c */
    Boolean f22221c;

    /* JADX INFO: renamed from: d */
    Boolean f22222d;

    /* JADX INFO: renamed from: e */
    Long f22223e;

    /* JADX INFO: renamed from: f */
    Long f22224f;

    AbstractC5174c(String str, int i8) {
        this.f22219a = str;
        this.f22220b = i8;
    }

    /* JADX INFO: renamed from: d */
    private static Boolean m25434d(String str, int i8, boolean z8, String str2, List list, String str3, C5289q2 c5289q2) {
        if (i8 == 7) {
            if (list == null || list.isEmpty()) {
                return null;
            }
        } else if (str2 == null) {
            return null;
        }
        if (!z8 && i8 != 2) {
            str = str.toUpperCase(Locale.ENGLISH);
        }
        switch (i8 - 1) {
            case 1:
                if (str3 == null) {
                    return null;
                }
                try {
                    return Boolean.valueOf(Pattern.compile(str3, true != z8 ? 66 : 0).matcher(str).matches());
                } catch (PatternSyntaxException unused) {
                    if (c5289q2 != null) {
                        c5289q2.m25590r().m25571b("Invalid regular expression in REGEXP audience filter. expression", str3);
                    }
                    return null;
                }
            case 2:
                return Boolean.valueOf(str.startsWith(str2));
            case 3:
                return Boolean.valueOf(str.endsWith(str2));
            case 4:
                return Boolean.valueOf(str.contains(str2));
            case 5:
                return Boolean.valueOf(str.equals(str2));
            case 6:
                if (list == null) {
                    return null;
                }
                return Boolean.valueOf(list.contains(str));
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: e */
    static Boolean m25435e(Boolean bool, boolean z8) {
        if (bool == null) {
            return null;
        }
        return Boolean.valueOf(bool.booleanValue() != z8);
    }

    /* JADX INFO: renamed from: f */
    static Boolean m25436f(String str, C4596K1 c4596k1, C5289q2 c5289q2) {
        List list;
        AbstractC3261n.m14643j(c4596k1);
        if (str == null || !c4596k1.m23735F() || c4596k1.m23742O() == 1 || (c4596k1.m23742O() != 7 ? !c4596k1.m23736G() : c4596k1.m23741L() == 0)) {
            return null;
        }
        int iM23742O = c4596k1.m23742O();
        boolean zM23739J = c4596k1.m23739J();
        String strM23737H = (zM23739J || iM23742O == 2 || iM23742O == 7) ? c4596k1.m23737H() : c4596k1.m23737H().toUpperCase(Locale.ENGLISH);
        if (c4596k1.m23741L() == 0) {
            list = null;
        } else {
            List listM23740K = c4596k1.m23740K();
            if (!zM23739J) {
                ArrayList arrayList = new ArrayList(listM23740K.size());
                Iterator it = listM23740K.iterator();
                while (it.hasNext()) {
                    arrayList.add(((String) it.next()).toUpperCase(Locale.ENGLISH));
                }
                listM23740K = Collections.unmodifiableList(arrayList);
            }
            list = listM23740K;
        }
        return m25434d(str, iM23742O, zM23739J, strM23737H, list, iM23742O == 2 ? strM23737H : null, c5289q2);
    }

    /* JADX INFO: renamed from: g */
    static Boolean m25437g(long j8, C4542E1 c4542e1) {
        try {
            return m25440j(new BigDecimal(j8), c4542e1, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: h */
    static Boolean m25438h(double d9, C4542E1 c4542e1) {
        try {
            return m25440j(new BigDecimal(d9), c4542e1, Math.ulp(d9));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: i */
    static Boolean m25439i(String str, C4542E1 c4542e1) {
        if (!C5325u6.m25804O(str)) {
            return null;
        }
        try {
            return m25440j(new BigDecimal(str), c4542e1, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: j */
    static Boolean m25440j(BigDecimal bigDecimal, C4542E1 c4542e1, double d9) {
        BigDecimal bigDecimal2;
        BigDecimal bigDecimal3;
        BigDecimal bigDecimal4;
        AbstractC3261n.m14643j(c4542e1);
        if (c4542e1.m23588F()) {
            if (c4542e1.m23597Q() != 1) {
                if (c4542e1.m23597Q() == 5) {
                    if (!c4542e1.m23593K() || !c4542e1.m23595M()) {
                        return null;
                    }
                } else if (!c4542e1.m23591I()) {
                    return null;
                }
                int iM23597Q = c4542e1.m23597Q();
                if (c4542e1.m23597Q() == 5) {
                    if (C5325u6.m25804O(c4542e1.m23594L()) && C5325u6.m25804O(c4542e1.m23596N())) {
                        try {
                            BigDecimal bigDecimal5 = new BigDecimal(c4542e1.m23594L());
                            bigDecimal4 = new BigDecimal(c4542e1.m23596N());
                            bigDecimal3 = bigDecimal5;
                            bigDecimal2 = null;
                        } catch (NumberFormatException unused) {
                        }
                    }
                    return null;
                }
                if (!C5325u6.m25804O(c4542e1.m23592J())) {
                    return null;
                }
                try {
                    bigDecimal2 = new BigDecimal(c4542e1.m23592J());
                    bigDecimal3 = null;
                    bigDecimal4 = null;
                } catch (NumberFormatException unused2) {
                }
                if (iM23597Q == 5) {
                    if (bigDecimal3 == null) {
                        return null;
                    }
                } else if (bigDecimal2 == null) {
                    return null;
                }
                int i8 = iM23597Q - 1;
                if (i8 == 1) {
                    if (bigDecimal2 == null) {
                        return null;
                    }
                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) < 0);
                }
                if (i8 == 2) {
                    if (bigDecimal2 == null) {
                        return null;
                    }
                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) > 0);
                }
                if (i8 != 3) {
                    if (i8 == 4 && bigDecimal3 != null) {
                        return Boolean.valueOf(bigDecimal.compareTo(bigDecimal3) >= 0 && bigDecimal.compareTo(bigDecimal4) <= 0);
                    }
                    return null;
                }
                if (bigDecimal2 == null) {
                    return null;
                }
                if (d9 != 0.0d) {
                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2.subtract(new BigDecimal(d9).multiply(new BigDecimal(2)))) > 0 && bigDecimal.compareTo(bigDecimal2.add(new BigDecimal(d9).multiply(new BigDecimal(2)))) < 0);
                }
                return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) == 0);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    abstract int mo25426a();

    /* JADX INFO: renamed from: b */
    abstract boolean mo25427b();

    /* JADX INFO: renamed from: c */
    abstract boolean mo25428c();
}
