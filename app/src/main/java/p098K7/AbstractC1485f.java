package p098K7;

import p089J7.C1346d;
import p089J7.C1368z;
import p305g7.AbstractC6232n;
import p379o7.AbstractC6817n;
import p389p7.AbstractC6924c;
import p389p7.C6922a;
import p389p7.EnumC6925d;

/* JADX INFO: renamed from: K7.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1485f {
    /* JADX INFO: renamed from: a */
    public static final C1346d m6872a(C1346d.a aVar) {
        AbstractC6232n.m31003e(aVar, "<this>");
        return new C1346d(aVar.m6036f(), aVar.m6037g(), aVar.m6033c(), -1, false, false, false, aVar.m6034d(), aVar.m6035e(), aVar.m6039i(), aVar.m6038h(), aVar.m6032b(), null);
    }

    /* JADX INFO: renamed from: b */
    public static final int m6873b(long j8) {
        if (j8 > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) j8;
    }

    /* JADX INFO: renamed from: c */
    public static final C1346d m6874c(C1346d.b bVar) {
        AbstractC6232n.m31003e(bVar, "<this>");
        C1346d.a aVarM6042l = new C1346d.a().m6042l();
        C6922a.a aVar = C6922a.f29952o;
        return aVarM6042l.m6040j(AbstractC6924c.m32907o(Integer.MAX_VALUE, EnumC6925d.SECONDS)).m6031a();
    }

    /* JADX INFO: renamed from: d */
    public static final C1346d m6875d(C1346d.b bVar) {
        AbstractC6232n.m31003e(bVar, "<this>");
        return new C1346d.a().m6041k().m6031a();
    }

    /* JADX INFO: renamed from: e */
    public static final C1346d.a m6876e(C1346d.a aVar) {
        AbstractC6232n.m31003e(aVar, "<this>");
        aVar.m6043m(true);
        return aVar;
    }

    /* JADX INFO: renamed from: f */
    public static final C1346d.a m6877f(C1346d.a aVar) {
        AbstractC6232n.m31003e(aVar, "<this>");
        aVar.m6044n(true);
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004f  */
    /* JADX WARN: Code duplicated, block: B:17:0x006e  */
    /* JADX WARN: Code duplicated, block: B:28:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:32:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:37:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:39:0x0100  */
    /* JADX WARN: Code duplicated, block: B:41:0x010a  */
    /* JADX WARN: Code duplicated, block: B:43:0x0112  */
    /* JADX WARN: Code duplicated, block: B:44:0x0118  */
    /* JADX WARN: Code duplicated, block: B:46:0x0120  */
    /* JADX WARN: Code duplicated, block: B:47:0x0126  */
    /* JADX WARN: Code duplicated, block: B:49:0x012e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0134  */
    /* JADX WARN: Code duplicated, block: B:52:0x013c  */
    /* JADX WARN: Code duplicated, block: B:53:0x0142  */
    /* JADX WARN: Code duplicated, block: B:55:0x014a  */
    /* JADX WARN: Code duplicated, block: B:56:0x0152  */
    /* JADX WARN: Code duplicated, block: B:58:0x015a  */
    /* JADX WARN: Code duplicated, block: B:59:0x0160  */
    /* JADX WARN: Code duplicated, block: B:61:0x0169  */
    /* JADX WARN: Code duplicated, block: B:62:0x0171  */
    /* JADX WARN: Code duplicated, block: B:64:0x0179  */
    /* JADX WARN: Code duplicated, block: B:65:0x0181  */
    /* JADX WARN: Code duplicated, block: B:67:0x0189  */
    /* JADX INFO: renamed from: g */
    public static final C1346d m6878g(C1346d.b bVar, C1368z c1368z) {
        int iM6880i;
        int iM6880i2;
        boolean z8;
        String string;
        int i8;
        String str;
        String string2;
        C1368z c1368z2 = c1368z;
        AbstractC6232n.m31003e(bVar, "<this>");
        AbstractC6232n.m31003e(c1368z2, "headers");
        int size = c1368z2.size();
        boolean z9 = true;
        boolean z10 = true;
        int i9 = 0;
        String str2 = null;
        boolean z11 = false;
        boolean z12 = false;
        int iM6915D = -1;
        int iM6915D2 = -1;
        boolean z13 = false;
        boolean z14 = false;
        boolean z15 = false;
        int iM6915D3 = -1;
        int iM6915D4 = -1;
        boolean z16 = false;
        boolean z17 = false;
        boolean z18 = false;
        while (i9 < size) {
            String strM6178e = c1368z2.m6178e(i9);
            String strM6181m = c1368z2.m6181m(i9);
            if (AbstractC6817n.m32622C(strM6178e, "Cache-Control", z9)) {
                if (str2 == null) {
                    str2 = strM6181m;
                }
                iM6880i = 0;
                while (iM6880i < strM6181m.length()) {
                    iM6880i2 = m6880i(strM6181m, "=,;", iM6880i);
                    String strSubstring = strM6181m.substring(iM6880i, iM6880i2);
                    z8 = z9;
                    AbstractC6232n.m31002d(strSubstring, "substring(...)");
                    string = AbstractC6817n.m32532X0(strSubstring).toString();
                    if (iM6880i2 != strM6181m.length()) {
                        i8 = size;
                        if (strM6181m.charAt(iM6880i2) == ',' && strM6181m.charAt(iM6880i2) != ';') {
                            int iM6940u = AbstractC1489j.m6940u(strM6181m, iM6880i2 + 1);
                            if (iM6940u >= strM6181m.length() || strM6181m.charAt(iM6940u) != '\"') {
                                str = strM6181m;
                                iM6880i = m6880i(str, ",;", iM6940u);
                                String strSubstring2 = str.substring(iM6940u, iM6880i);
                                AbstractC6232n.m31002d(strSubstring2, "substring(...)");
                                string2 = AbstractC6817n.m32532X0(strSubstring2).toString();
                            } else {
                                int i10 = iM6940u + 1;
                                String str3 = strM6181m;
                                int iE0 = AbstractC6817n.m32539e0(str3, '\"', i10, false, 4, null);
                                str = str3;
                                String strSubstring3 = str.substring(i10, iE0);
                                AbstractC6232n.m31002d(strSubstring3, "substring(...)");
                                iM6880i = iE0 + 1;
                                string2 = strSubstring3;
                            }
                        }
                        if (AbstractC6817n.m32622C("no-cache", string, z8)) {
                            z9 = z8;
                            z11 = z9;
                        } else if (AbstractC6817n.m32622C("no-store", string, z8)) {
                            z9 = z8;
                            z12 = z9;
                        } else {
                            if (AbstractC6817n.m32622C("max-age", string, z8)) {
                                iM6915D = AbstractC1489j.m6915D(string2, -1);
                            } else if (AbstractC6817n.m32622C("s-maxage", string, z8)) {
                                iM6915D2 = AbstractC1489j.m6915D(string2, -1);
                            } else if (AbstractC6817n.m32622C("private", string, z8)) {
                                z9 = z8;
                                z13 = z9;
                            } else if (AbstractC6817n.m32622C("public", string, z8)) {
                                z9 = z8;
                                z14 = z9;
                            } else if (AbstractC6817n.m32622C("must-revalidate", string, z8)) {
                                z9 = z8;
                                z15 = z9;
                            } else if (AbstractC6817n.m32622C("max-stale", string, z8)) {
                                iM6915D3 = AbstractC1489j.m6915D(string2, Integer.MAX_VALUE);
                            } else if (AbstractC6817n.m32622C("min-fresh", string, z8)) {
                                iM6915D4 = AbstractC1489j.m6915D(string2, -1);
                            } else if (AbstractC6817n.m32622C("only-if-cached", string, z8)) {
                                z9 = z8;
                                z16 = z9;
                            } else if (AbstractC6817n.m32622C("no-transform", string, z8)) {
                                z9 = z8;
                                z17 = z9;
                            } else if (AbstractC6817n.m32622C("immutable", string, z8)) {
                                z9 = z8;
                                z18 = z9;
                            }
                            z9 = z8;
                        }
                        strM6181m = str;
                        size = i8;
                    } else {
                        i8 = size;
                    }
                    str = strM6181m;
                    iM6880i = iM6880i2 + 1;
                    string2 = null;
                    if (AbstractC6817n.m32622C("no-cache", string, z8)) {
                        z9 = z8;
                        z11 = z9;
                    } else if (AbstractC6817n.m32622C("no-store", string, z8)) {
                        z9 = z8;
                        z12 = z9;
                    } else {
                        if (AbstractC6817n.m32622C("max-age", string, z8)) {
                            iM6915D = AbstractC1489j.m6915D(string2, -1);
                        } else if (AbstractC6817n.m32622C("s-maxage", string, z8)) {
                            iM6915D2 = AbstractC1489j.m6915D(string2, -1);
                        } else if (AbstractC6817n.m32622C("private", string, z8)) {
                            z9 = z8;
                            z13 = z9;
                        } else if (AbstractC6817n.m32622C("public", string, z8)) {
                            z9 = z8;
                            z14 = z9;
                        } else if (AbstractC6817n.m32622C("must-revalidate", string, z8)) {
                            z9 = z8;
                            z15 = z9;
                        } else if (AbstractC6817n.m32622C("max-stale", string, z8)) {
                            iM6915D3 = AbstractC1489j.m6915D(string2, Integer.MAX_VALUE);
                        } else if (AbstractC6817n.m32622C("min-fresh", string, z8)) {
                            iM6915D4 = AbstractC1489j.m6915D(string2, -1);
                        } else if (AbstractC6817n.m32622C("only-if-cached", string, z8)) {
                            z9 = z8;
                            z16 = z9;
                        } else if (AbstractC6817n.m32622C("no-transform", string, z8)) {
                            z9 = z8;
                            z17 = z9;
                        } else if (AbstractC6817n.m32622C("immutable", string, z8)) {
                            z9 = z8;
                            z18 = z9;
                        }
                        z9 = z8;
                    }
                    strM6181m = str;
                    size = i8;
                }
                i9++;
                c1368z2 = c1368z;
                z9 = z9;
                size = size;
            } else {
                if (AbstractC6817n.m32622C(strM6178e, "Pragma", z9)) {
                }
                i9++;
                c1368z2 = c1368z;
                z9 = z9;
                size = size;
            }
            z10 = false;
            iM6880i = 0;
            while (iM6880i < strM6181m.length()) {
                iM6880i2 = m6880i(strM6181m, "=,;", iM6880i);
                String strSubstring4 = strM6181m.substring(iM6880i, iM6880i2);
                z8 = z9;
                AbstractC6232n.m31002d(strSubstring4, "substring(...)");
                string = AbstractC6817n.m32532X0(strSubstring4).toString();
                if (iM6880i2 != strM6181m.length()) {
                    i8 = size;
                    if (strM6181m.charAt(iM6880i2) == ',') {
                    }
                    if (AbstractC6817n.m32622C("no-cache", string, z8)) {
                        z9 = z8;
                        z11 = z9;
                    } else if (AbstractC6817n.m32622C("no-store", string, z8)) {
                        z9 = z8;
                        z12 = z9;
                    } else {
                        if (AbstractC6817n.m32622C("max-age", string, z8)) {
                            iM6915D = AbstractC1489j.m6915D(string2, -1);
                        } else if (AbstractC6817n.m32622C("s-maxage", string, z8)) {
                            iM6915D2 = AbstractC1489j.m6915D(string2, -1);
                        } else if (AbstractC6817n.m32622C("private", string, z8)) {
                            z9 = z8;
                            z13 = z9;
                        } else if (AbstractC6817n.m32622C("public", string, z8)) {
                            z9 = z8;
                            z14 = z9;
                        } else if (AbstractC6817n.m32622C("must-revalidate", string, z8)) {
                            z9 = z8;
                            z15 = z9;
                        } else if (AbstractC6817n.m32622C("max-stale", string, z8)) {
                            iM6915D3 = AbstractC1489j.m6915D(string2, Integer.MAX_VALUE);
                        } else if (AbstractC6817n.m32622C("min-fresh", string, z8)) {
                            iM6915D4 = AbstractC1489j.m6915D(string2, -1);
                        } else if (AbstractC6817n.m32622C("only-if-cached", string, z8)) {
                            z9 = z8;
                            z16 = z9;
                        } else if (AbstractC6817n.m32622C("no-transform", string, z8)) {
                            z9 = z8;
                            z17 = z9;
                        } else if (AbstractC6817n.m32622C("immutable", string, z8)) {
                            z9 = z8;
                            z18 = z9;
                        }
                        z9 = z8;
                    }
                    strM6181m = str;
                    size = i8;
                } else {
                    i8 = size;
                }
                str = strM6181m;
                iM6880i = iM6880i2 + 1;
                string2 = null;
                if (AbstractC6817n.m32622C("no-cache", string, z8)) {
                    z9 = z8;
                    z11 = z9;
                } else if (AbstractC6817n.m32622C("no-store", string, z8)) {
                    z9 = z8;
                    z12 = z9;
                } else {
                    if (AbstractC6817n.m32622C("max-age", string, z8)) {
                        iM6915D = AbstractC1489j.m6915D(string2, -1);
                    } else if (AbstractC6817n.m32622C("s-maxage", string, z8)) {
                        iM6915D2 = AbstractC1489j.m6915D(string2, -1);
                    } else if (AbstractC6817n.m32622C("private", string, z8)) {
                        z9 = z8;
                        z13 = z9;
                    } else if (AbstractC6817n.m32622C("public", string, z8)) {
                        z9 = z8;
                        z14 = z9;
                    } else if (AbstractC6817n.m32622C("must-revalidate", string, z8)) {
                        z9 = z8;
                        z15 = z9;
                    } else if (AbstractC6817n.m32622C("max-stale", string, z8)) {
                        iM6915D3 = AbstractC1489j.m6915D(string2, Integer.MAX_VALUE);
                    } else if (AbstractC6817n.m32622C("min-fresh", string, z8)) {
                        iM6915D4 = AbstractC1489j.m6915D(string2, -1);
                    } else if (AbstractC6817n.m32622C("only-if-cached", string, z8)) {
                        z9 = z8;
                        z16 = z9;
                    } else if (AbstractC6817n.m32622C("no-transform", string, z8)) {
                        z9 = z8;
                        z17 = z9;
                    } else if (AbstractC6817n.m32622C("immutable", string, z8)) {
                        z9 = z8;
                        z18 = z9;
                    }
                    z9 = z8;
                }
                strM6181m = str;
                size = i8;
            }
            i9++;
            c1368z2 = c1368z;
            z9 = z9;
            size = size;
        }
        return new C1346d(z11, z12, iM6915D, iM6915D2, z13, z14, z15, iM6915D3, iM6915D4, z16, z17, z18, !z10 ? null : str2);
    }

    /* JADX INFO: renamed from: h */
    public static final String m6879h(C1346d c1346d) {
        AbstractC6232n.m31003e(c1346d, "<this>");
        String strM6017a = c1346d.m6017a();
        if (strM6017a != null) {
            return strM6017a;
        }
        StringBuilder sb = new StringBuilder();
        if (c1346d.m6025i()) {
            sb.append("no-cache, ");
        }
        if (c1346d.m6026j()) {
            sb.append("no-store, ");
        }
        if (c1346d.m6021e() != -1) {
            sb.append("max-age=");
            sb.append(c1346d.m6021e());
            sb.append(", ");
        }
        if (c1346d.m6029m() != -1) {
            sb.append("s-maxage=");
            sb.append(c1346d.m6029m());
            sb.append(", ");
        }
        if (c1346d.m6019c()) {
            sb.append("private, ");
        }
        if (c1346d.m6020d()) {
            sb.append("public, ");
        }
        if (c1346d.m6024h()) {
            sb.append("must-revalidate, ");
        }
        if (c1346d.m6022f() != -1) {
            sb.append("max-stale=");
            sb.append(c1346d.m6022f());
            sb.append(", ");
        }
        if (c1346d.m6023g() != -1) {
            sb.append("min-fresh=");
            sb.append(c1346d.m6023g());
            sb.append(", ");
        }
        if (c1346d.m6028l()) {
            sb.append("only-if-cached, ");
        }
        if (c1346d.m6027k()) {
            sb.append("no-transform, ");
        }
        if (c1346d.m6018b()) {
            sb.append("immutable, ");
        }
        if (sb.length() == 0) {
            return "";
        }
        AbstractC6232n.m31002d(sb.delete(sb.length() - 2, sb.length()), "delete(...)");
        String string = sb.toString();
        c1346d.m6030n(string);
        return string;
    }

    /* JADX INFO: renamed from: i */
    private static final int m6880i(String str, String str2, int i8) {
        int length = str.length();
        while (i8 < length) {
            if (AbstractC6817n.m32521S(str2, str.charAt(i8), false, 2, null)) {
                return i8;
            }
            i8++;
        }
        return str.length();
    }
}
