package p379o7;

import java.util.ArrayList;
import java.util.List;
import p169S6.AbstractC2370p;
import p169S6.AbstractC2380z;
import p295f7.InterfaceC6123l;
import p305g7.AbstractC6232n;
import p370n7.AbstractC6746g;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: o7.s */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6822s extends AbstractC6818o {
    /* JADX INFO: renamed from: e */
    private static final InterfaceC6123l m32602e(final String str) {
        return str.length() == 0 ? new InterfaceC6123l() { // from class: o7.p
            @Override // p295f7.InterfaceC6123l
            /* JADX INFO: renamed from: a */
            public final Object mo103a(Object obj) {
                return AbstractC6822s.m32603f((String) obj);
            }
        } : new InterfaceC6123l() { // from class: o7.q
            @Override // p295f7.InterfaceC6123l
            /* JADX INFO: renamed from: a */
            public final Object mo103a(Object obj) {
                return AbstractC6822s.m32604g(str, (String) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final String m32603f(String str) {
        AbstractC6232n.m31003e(str, "line");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final String m32604g(String str, String str2) {
        AbstractC6232n.m31003e(str2, "line");
        return str + str2;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0019  */
    /* JADX WARN: Code duplicated, block: B:13:0x001e A[RETURN] */
    /* JADX INFO: renamed from: h */
    private static final int m32605h(String str) {
        int length = str.length();
        int i8 = 0;
        while (i8 < length) {
            if (!AbstractC6805b.m32566c(str.charAt(i8))) {
                if (i8 == -1) {
                    return str.length();
                }
                return i8;
            }
            i8++;
        }
        i8 = -1;
        if (i8 == -1) {
            return str.length();
        }
        return i8;
    }

    /* JADX INFO: renamed from: i */
    public static final String m32606i(String str, final String str2) {
        AbstractC6232n.m31003e(str, "<this>");
        AbstractC6232n.m31003e(str2, "indent");
        return AbstractC6746g.m32386i(AbstractC6746g.m32387j(AbstractC6801C.m32548n0(str), new InterfaceC6123l() { // from class: o7.r
            @Override // p295f7.InterfaceC6123l
            /* JADX INFO: renamed from: a */
            public final Object mo103a(Object obj) {
                return AbstractC6822s.m32608k(str2, (String) obj);
            }
        }), "\n", null, null, 0, null, null, 62, null);
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ String m32607j(String str, String str2, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            str2 = "    ";
        }
        return m32606i(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final String m32608k(String str, String str2) {
        AbstractC6232n.m31003e(str2, "it");
        if (AbstractC6801C.m32542h0(str2)) {
            return str2.length() < str.length() ? str : str2;
        }
        return str + str2;
    }

    /* JADX INFO: renamed from: l */
    public static final String m32609l(String str, String str2) {
        String str3;
        AbstractC6232n.m31003e(str, "<this>");
        AbstractC6232n.m31003e(str2, "newIndent");
        List listM32549o0 = AbstractC6801C.m32549o0(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM32549o0) {
            if (!AbstractC6801C.m32542h0((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC2370p.m11047u(arrayList, 10));
        int size = arrayList.size();
        int i8 = 0;
        int i9 = 0;
        while (i9 < size) {
            Object obj2 = arrayList.get(i9);
            i9++;
            arrayList2.add(Integer.valueOf(m32605h((String) obj2)));
        }
        Integer num = (Integer) AbstractC2370p.m11077Y(arrayList2);
        int iIntValue = num != null ? num.intValue() : 0;
        int length = str.length() + (str2.length() * listM32549o0.size());
        InterfaceC6123l interfaceC6123lM32602e = m32602e(str2);
        int iL = AbstractC2370p.m11038l(listM32549o0);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : listM32549o0) {
            int i10 = i8 + 1;
            if (i8 < 0) {
                AbstractC2370p.m11046t();
            }
            String str4 = (String) obj3;
            if ((i8 == 0 || i8 == iL) && AbstractC6801C.m32542h0(str4)) {
                str4 = null;
            } else {
                String strM32561Y0 = AbstractC6803E.m32561Y0(str4, iIntValue);
                if (strM32561Y0 != null && (str3 = (String) interfaceC6123lM32602e.mo103a(strM32561Y0)) != null) {
                    str4 = str3;
                }
            }
            if (str4 != null) {
                arrayList3.add(str4);
            }
            i8 = i10;
        }
        return ((StringBuilder) AbstractC2380z.m11070R(arrayList3, new StringBuilder(length), (124 & 2) != 0 ? ", " : "\n", (124 & 4) != 0 ? "" : null, (124 & 8) == 0 ? null : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : null)).toString();
    }

    /* JADX INFO: renamed from: m */
    public static final String m32610m(String str, String str2, String str3) {
        String str4;
        String str5;
        AbstractC6232n.m31003e(str, "<this>");
        AbstractC6232n.m31003e(str2, "newIndent");
        AbstractC6232n.m31003e(str3, "marginPrefix");
        if (AbstractC6801C.m32542h0(str3)) {
            throw new IllegalArgumentException("marginPrefix must be non-blank string.");
        }
        List listM32549o0 = AbstractC6801C.m32549o0(str);
        int length = str.length() + (str2.length() * listM32549o0.size());
        InterfaceC6123l interfaceC6123lM32602e = m32602e(str2);
        int iL = AbstractC2370p.m11038l(listM32549o0);
        ArrayList arrayList = new ArrayList();
        int i8 = 0;
        for (Object obj : listM32549o0) {
            int i9 = i8 + 1;
            if (i8 < 0) {
                AbstractC2370p.m11046t();
            }
            String str6 = (String) obj;
            String strSubstring = null;
            if ((i8 == 0 || i8 == iL) && AbstractC6801C.m32542h0(str6)) {
                str4 = str3;
                str6 = null;
            } else {
                int length2 = str6.length();
                int i10 = 0;
                while (true) {
                    if (i10 >= length2) {
                        i10 = -1;
                        break;
                    }
                    if (!AbstractC6805b.m32566c(str6.charAt(i10))) {
                        break;
                    }
                    i10++;
                }
                if (i10 == -1) {
                    str4 = str3;
                } else {
                    int i11 = i10;
                    str4 = str3;
                    if (AbstractC6829z.m32632M(str6, str4, i11, false, 4, null)) {
                        int length3 = str4.length() + i11;
                        AbstractC6232n.m31001c(str6, "null cannot be cast to non-null type java.lang.String");
                        strSubstring = str6.substring(length3);
                        AbstractC6232n.m31002d(strSubstring, "substring(...)");
                    }
                }
                if (strSubstring != null && (str5 = (String) interfaceC6123lM32602e.mo103a(strSubstring)) != null) {
                    str6 = str5;
                }
            }
            if (str6 != null) {
                arrayList.add(str6);
            }
            i8 = i9;
            str3 = str4;
        }
        return ((StringBuilder) AbstractC2380z.m11070R(arrayList, new StringBuilder(length), (124 & 2) != 0 ? ", " : "\n", (124 & 4) != 0 ? "" : null, (124 & 8) == 0 ? null : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : null)).toString();
    }

    /* JADX INFO: renamed from: n */
    public static String m32611n(String str) {
        AbstractC6232n.m31003e(str, "<this>");
        return m32609l(str, "");
    }

    /* JADX INFO: renamed from: o */
    public static final String m32612o(String str, String str2) {
        AbstractC6232n.m31003e(str, "<this>");
        AbstractC6232n.m31003e(str2, "marginPrefix");
        return m32610m(str, "", str2);
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ String m32613p(String str, String str2, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            str2 = "|";
        }
        return m32612o(str, str2);
    }
}
