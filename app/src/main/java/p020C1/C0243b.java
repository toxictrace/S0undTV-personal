package p020C1;

import android.text.TextUtils;
import java.util.regex.Pattern;
import p086J4.AbstractC1303c;
import p095K4.AbstractC1397C;
import p095K4.AbstractC1399E;
import p095K4.AbstractC1427d0;

/* JADX INFO: renamed from: C1.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C0243b {

    /* JADX INFO: renamed from: d */
    private static final Pattern f902d = Pattern.compile("\\s+");

    /* JADX INFO: renamed from: e */
    private static final AbstractC1397C f903e = AbstractC1397C.m6363D("auto", "none");

    /* JADX INFO: renamed from: f */
    private static final AbstractC1397C f904f = AbstractC1397C.m6364E("dot", "sesame", "circle");

    /* JADX INFO: renamed from: g */
    private static final AbstractC1397C f905g = AbstractC1397C.m6363D("filled", "open");

    /* JADX INFO: renamed from: h */
    private static final AbstractC1397C f906h = AbstractC1397C.m6364E("after", "before", "outside");

    /* JADX INFO: renamed from: a */
    public final int f907a;

    /* JADX INFO: renamed from: b */
    public final int f908b;

    /* JADX INFO: renamed from: c */
    public final int f909c;

    private C0243b(int i8, int i9, int i10) {
        this.f907a = i8;
        this.f908b = i9;
        this.f909c = i10;
    }

    /* JADX INFO: renamed from: a */
    public static C0243b m977a(String str) {
        if (str == null) {
            return null;
        }
        String strM5596f = AbstractC1303c.m5596f(str.trim());
        if (strM5596f.isEmpty()) {
            return null;
        }
        return m978b(AbstractC1397C.m6375y(TextUtils.split(strM5596f, f902d)));
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004b  */
    /* JADX WARN: Code duplicated, block: B:21:0x005e  */
    /* JADX WARN: Code duplicated, block: B:27:0x006e  */
    /* JADX WARN: Code duplicated, block: B:30:0x007a  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:48:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:53:0x00da  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ee  */
    /* JADX INFO: renamed from: b */
    private static C0243b m978b(AbstractC1397C abstractC1397C) {
        int i8;
        AbstractC1427d0.f fVarM6605e;
        int i9;
        AbstractC1427d0.f fVarM6605e2;
        AbstractC1427d0.f fVarM6605e3;
        String str;
        int iHashCode;
        int i10;
        String str2;
        int iHashCode2;
        String str3;
        int iHashCode3;
        String str4 = (String) AbstractC1399E.m6384c(AbstractC1427d0.m6605e(f906h, abstractC1397C), "outside");
        int iHashCode4 = str4.hashCode();
        int i11 = 1;
        if (iHashCode4 != -1392885889) {
            if (iHashCode4 != -1106037339) {
                if (iHashCode4 == 92734940 && str4.equals("after")) {
                    i8 = 2;
                }
            } else if (str4.equals("outside")) {
                i8 = -2;
            }
            fVarM6605e = AbstractC1427d0.m6605e(f903e, abstractC1397C);
            i9 = -1;
            if (!fVarM6605e.isEmpty()) {
                str3 = (String) fVarM6605e.iterator().next();
                iHashCode3 = str3.hashCode();
                if (iHashCode3 != 3005871) {
                    str3.equals("auto");
                } else if (iHashCode3 == 3387192 && str3.equals("none")) {
                    i9 = 0;
                }
                return new C0243b(i9, 0, i8);
            }
            fVarM6605e2 = AbstractC1427d0.m6605e(f905g, abstractC1397C);
            fVarM6605e3 = AbstractC1427d0.m6605e(f904f, abstractC1397C);
            if (!fVarM6605e2.isEmpty() && fVarM6605e3.isEmpty()) {
                return new C0243b(-1, 0, i8);
            }
            str = (String) AbstractC1399E.m6384c(fVarM6605e2, "filled");
            iHashCode = str.hashCode();
            if (iHashCode != -1274499742) {
                if (iHashCode == 3417674 && str.equals("open")) {
                    i10 = 2;
                }
                str2 = (String) AbstractC1399E.m6384c(fVarM6605e3, "circle");
                iHashCode2 = str2.hashCode();
                if (iHashCode2 != -1360216880) {
                    str2.equals("circle");
                } else if (iHashCode2 != -905816648) {
                    if (iHashCode2 == 99657 && str2.equals("dot")) {
                        i11 = 2;
                    }
                } else if (str2.equals("sesame")) {
                    i11 = 3;
                }
                return new C0243b(i11, i10, i8);
            }
            str.equals("filled");
            i10 = 1;
            str2 = (String) AbstractC1399E.m6384c(fVarM6605e3, "circle");
            iHashCode2 = str2.hashCode();
            if (iHashCode2 != -1360216880) {
                str2.equals("circle");
            } else if (iHashCode2 != -905816648) {
                if (iHashCode2 == 99657) {
                    i11 = 2;
                }
            } else if (str2.equals("sesame")) {
                i11 = 3;
            }
            return new C0243b(i11, i10, i8);
        }
        str4.equals("before");
        i8 = 1;
        fVarM6605e = AbstractC1427d0.m6605e(f903e, abstractC1397C);
        i9 = -1;
        if (!fVarM6605e.isEmpty()) {
            str3 = (String) fVarM6605e.iterator().next();
            iHashCode3 = str3.hashCode();
            if (iHashCode3 != 3005871) {
                str3.equals("auto");
            } else if (iHashCode3 == 3387192) {
                i9 = 0;
            }
            return new C0243b(i9, 0, i8);
        }
        fVarM6605e2 = AbstractC1427d0.m6605e(f905g, abstractC1397C);
        fVarM6605e3 = AbstractC1427d0.m6605e(f904f, abstractC1397C);
        if (!fVarM6605e2.isEmpty()) {
        }
        str = (String) AbstractC1399E.m6384c(fVarM6605e2, "filled");
        iHashCode = str.hashCode();
        if (iHashCode != -1274499742) {
            if (iHashCode == 3417674) {
                i10 = 2;
            }
            str2 = (String) AbstractC1399E.m6384c(fVarM6605e3, "circle");
            iHashCode2 = str2.hashCode();
            if (iHashCode2 != -1360216880) {
                str2.equals("circle");
            } else if (iHashCode2 != -905816648) {
                if (iHashCode2 == 99657) {
                    i11 = 2;
                }
            } else if (str2.equals("sesame")) {
                i11 = 3;
            }
            return new C0243b(i11, i10, i8);
        }
        str.equals("filled");
        i10 = 1;
        str2 = (String) AbstractC1399E.m6384c(fVarM6605e3, "circle");
        iHashCode2 = str2.hashCode();
        if (iHashCode2 != -1360216880) {
            str2.equals("circle");
        } else if (iHashCode2 != -905816648) {
            if (iHashCode2 == 99657) {
                i11 = 2;
            }
        } else if (str2.equals("sesame")) {
            i11 = 3;
        }
        return new C0243b(i11, i10, i8);
    }
}
