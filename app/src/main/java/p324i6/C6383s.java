package p324i6;

import p141P5.C1981h;
import p141P5.C1986m;
import p204W5.C2697a;

/* JADX INFO: renamed from: i6.s */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6383s {

    /* JADX INFO: renamed from: a */
    private final C2697a f28262a;

    /* JADX INFO: renamed from: b */
    private final C6377m f28263b = new C6377m();

    /* JADX INFO: renamed from: c */
    private final StringBuilder f28264c = new StringBuilder();

    C6383s(C2697a c2697a) {
        this.f28262a = c2697a;
    }

    /* JADX INFO: renamed from: b */
    private C6378n m31436b(int i8) {
        char c9;
        int iM31452f = m31452f(i8, 5);
        if (iM31452f == 15) {
            return new C6378n(i8 + 5, '$');
        }
        if (iM31452f >= 5 && iM31452f < 15) {
            return new C6378n(i8 + 5, (char) (iM31452f + 43));
        }
        int iM31452f2 = m31452f(i8, 6);
        if (iM31452f2 >= 32 && iM31452f2 < 58) {
            return new C6378n(i8 + 6, (char) (iM31452f2 + 33));
        }
        switch (iM31452f2) {
            case 58:
                c9 = '*';
                break;
            case 59:
                c9 = ',';
                break;
            case 60:
                c9 = '-';
                break;
            case 61:
                c9 = '.';
                break;
            case 62:
                c9 = '/';
                break;
            default:
                throw new IllegalStateException("Decoding invalid alphanumeric value: " + iM31452f2);
        }
        return new C6378n(i8 + 6, c9);
    }

    /* JADX INFO: renamed from: d */
    private C6378n m31437d(int i8) throws C1981h {
        int iM31452f = m31452f(i8, 5);
        if (iM31452f == 15) {
            return new C6378n(i8 + 5, '$');
        }
        char c9 = '+';
        if (iM31452f >= 5 && iM31452f < 15) {
            return new C6378n(i8 + 5, (char) (iM31452f + 43));
        }
        int iM31452f2 = m31452f(i8, 7);
        if (iM31452f2 >= 64 && iM31452f2 < 90) {
            return new C6378n(i8 + 7, (char) (iM31452f2 + 1));
        }
        if (iM31452f2 >= 90 && iM31452f2 < 116) {
            return new C6378n(i8 + 7, (char) (iM31452f2 + 7));
        }
        switch (m31452f(i8, 8)) {
            case 232:
                c9 = '!';
                break;
            case 233:
                c9 = '\"';
                break;
            case 234:
                c9 = '%';
                break;
            case 235:
                c9 = '&';
                break;
            case 236:
                c9 = '\'';
                break;
            case 237:
                c9 = '(';
                break;
            case 238:
                c9 = ')';
                break;
            case 239:
                c9 = '*';
                break;
            case 240:
                break;
            case 241:
                c9 = ',';
                break;
            case 242:
                c9 = '-';
                break;
            case 243:
                c9 = '.';
                break;
            case 244:
                c9 = '/';
                break;
            case 245:
                c9 = ':';
                break;
            case 246:
                c9 = ';';
                break;
            case 247:
                c9 = '<';
                break;
            case 248:
                c9 = '=';
                break;
            case 249:
                c9 = '>';
                break;
            case 250:
                c9 = '?';
                break;
            case 251:
                c9 = '_';
                break;
            case 252:
                c9 = ' ';
                break;
            default:
                throw C1981h.m9421a();
        }
        return new C6378n(i8 + 8, c9);
    }

    /* JADX INFO: renamed from: e */
    private C6380p m31438e(int i8) {
        int i9 = i8 + 7;
        if (i9 > this.f28262a.m12687o()) {
            int iM31452f = m31452f(i8, 4);
            return iM31452f == 0 ? new C6380p(this.f28262a.m12687o(), 10, 10) : new C6380p(this.f28262a.m12687o(), iM31452f - 1, 10);
        }
        int iM31452f2 = m31452f(i8, 7) - 8;
        return new C6380p(i9, iM31452f2 / 11, iM31452f2 % 11);
    }

    /* JADX INFO: renamed from: g */
    static int m31439g(C2697a c2697a, int i8, int i9) {
        int i10 = 0;
        for (int i11 = 0; i11 < i9; i11++) {
            if (c2697a.m12683h(i8 + i11)) {
                i10 |= 1 << ((i9 - i11) - 1);
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: h */
    private boolean m31440h(int i8) {
        int i9 = i8 + 3;
        if (i9 > this.f28262a.m12687o()) {
            return false;
        }
        while (i8 < i9) {
            if (this.f28262a.m12683h(i8)) {
                return false;
            }
            i8++;
        }
        return true;
    }

    /* JADX INFO: renamed from: i */
    private boolean m31441i(int i8) {
        int i9;
        if (i8 + 1 > this.f28262a.m12687o()) {
            return false;
        }
        for (int i10 = 0; i10 < 5 && (i9 = i10 + i8) < this.f28262a.m12687o(); i10++) {
            if (i10 == 2) {
                if (!this.f28262a.m12683h(i8 + 2)) {
                    return false;
                }
            } else if (this.f28262a.m12683h(i9)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: j */
    private boolean m31442j(int i8) {
        int i9;
        if (i8 + 1 > this.f28262a.m12687o()) {
            return false;
        }
        for (int i10 = 0; i10 < 4 && (i9 = i10 + i8) < this.f28262a.m12687o(); i10++) {
            if (this.f28262a.m12683h(i9)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: k */
    private boolean m31443k(int i8) {
        int iM31452f;
        if (i8 + 5 > this.f28262a.m12687o()) {
            return false;
        }
        int iM31452f2 = m31452f(i8, 5);
        if (iM31452f2 < 5 || iM31452f2 >= 16) {
            return i8 + 6 <= this.f28262a.m12687o() && (iM31452f = m31452f(i8, 6)) >= 16 && iM31452f < 63;
        }
        return true;
    }

    /* JADX INFO: renamed from: l */
    private boolean m31444l(int i8) {
        int iM31452f;
        if (i8 + 5 > this.f28262a.m12687o()) {
            return false;
        }
        int iM31452f2 = m31452f(i8, 5);
        if (iM31452f2 >= 5 && iM31452f2 < 16) {
            return true;
        }
        if (i8 + 7 > this.f28262a.m12687o()) {
            return false;
        }
        int iM31452f3 = m31452f(i8, 7);
        if (iM31452f3 < 64 || iM31452f3 >= 116) {
            return i8 + 8 <= this.f28262a.m12687o() && (iM31452f = m31452f(i8, 8)) >= 232 && iM31452f < 253;
        }
        return true;
    }

    /* JADX INFO: renamed from: m */
    private boolean m31445m(int i8) {
        if (i8 + 7 > this.f28262a.m12687o()) {
            return i8 + 4 <= this.f28262a.m12687o();
        }
        int i9 = i8;
        while (true) {
            int i10 = i8 + 3;
            if (i9 >= i10) {
                return this.f28262a.m12683h(i10);
            }
            if (this.f28262a.m12683h(i9)) {
                return true;
            }
            i9++;
        }
    }

    /* JADX INFO: renamed from: n */
    private C6376l m31446n() {
        while (m31443k(this.f28263b.m31412a())) {
            C6378n c6378nM31436b = m31436b(this.f28263b.m31412a());
            this.f28263b.m31419h(c6378nM31436b.m31430a());
            if (c6378nM31436b.m31422c()) {
                return new C6376l(new C6379o(this.f28263b.m31412a(), this.f28264c.toString()), true);
            }
            this.f28264c.append(c6378nM31436b.m31421b());
        }
        if (m31440h(this.f28263b.m31412a())) {
            this.f28263b.m31413b(3);
            this.f28263b.m31418g();
        } else if (m31441i(this.f28263b.m31412a())) {
            if (this.f28263b.m31412a() + 5 < this.f28262a.m12687o()) {
                this.f28263b.m31413b(5);
            } else {
                this.f28263b.m31419h(this.f28262a.m12687o());
            }
            this.f28263b.m31417f();
        }
        return new C6376l();
    }

    /* JADX INFO: renamed from: o */
    private C6379o m31447o() throws C1981h {
        C6376l c6376lM31449q;
        boolean zM31411b;
        do {
            int iM31412a = this.f28263b.m31412a();
            if (this.f28263b.m31414c()) {
                c6376lM31449q = m31446n();
                zM31411b = c6376lM31449q.m31411b();
            } else if (this.f28263b.m31415d()) {
                c6376lM31449q = m31448p();
                zM31411b = c6376lM31449q.m31411b();
            } else {
                c6376lM31449q = m31449q();
                zM31411b = c6376lM31449q.m31411b();
            }
            if (iM31412a == this.f28263b.m31412a() && !zM31411b) {
                break;
            }
        } while (!zM31411b);
        return c6376lM31449q.m31410a();
    }

    /* JADX INFO: renamed from: p */
    private C6376l m31448p() throws C1981h {
        while (m31444l(this.f28263b.m31412a())) {
            C6378n c6378nM31437d = m31437d(this.f28263b.m31412a());
            this.f28263b.m31419h(c6378nM31437d.m31430a());
            if (c6378nM31437d.m31422c()) {
                return new C6376l(new C6379o(this.f28263b.m31412a(), this.f28264c.toString()), true);
            }
            this.f28264c.append(c6378nM31437d.m31421b());
        }
        if (m31440h(this.f28263b.m31412a())) {
            this.f28263b.m31413b(3);
            this.f28263b.m31418g();
        } else if (m31441i(this.f28263b.m31412a())) {
            if (this.f28263b.m31412a() + 5 < this.f28262a.m12687o()) {
                this.f28263b.m31413b(5);
            } else {
                this.f28263b.m31419h(this.f28262a.m12687o());
            }
            this.f28263b.m31416e();
        }
        return new C6376l();
    }

    /* JADX INFO: renamed from: q */
    private C6376l m31449q() {
        while (m31445m(this.f28263b.m31412a())) {
            C6380p c6380pM31438e = m31438e(this.f28263b.m31412a());
            this.f28263b.m31419h(c6380pM31438e.m31430a());
            if (c6380pM31438e.m31428d()) {
                return new C6376l(c6380pM31438e.m31429e() ? new C6379o(this.f28263b.m31412a(), this.f28264c.toString()) : new C6379o(this.f28263b.m31412a(), this.f28264c.toString(), c6380pM31438e.m31427c()), true);
            }
            this.f28264c.append(c6380pM31438e.m31426b());
            if (c6380pM31438e.m31429e()) {
                return new C6376l(new C6379o(this.f28263b.m31412a(), this.f28264c.toString()), true);
            }
            this.f28264c.append(c6380pM31438e.m31427c());
        }
        if (m31442j(this.f28263b.m31412a())) {
            this.f28263b.m31416e();
            this.f28263b.m31413b(4);
        }
        return new C6376l();
    }

    /* JADX INFO: renamed from: a */
    String m31450a(StringBuilder sb, int i8) throws C1986m, C1981h {
        String str = null;
        while (true) {
            C6379o c6379oM31451c = m31451c(i8, str);
            String strM31431a = AbstractC6382r.m31431a(c6379oM31451c.m31423b());
            if (strM31431a != null) {
                sb.append(strM31431a);
            }
            String strValueOf = c6379oM31451c.m31425d() ? String.valueOf(c6379oM31451c.m31424c()) : null;
            if (i8 == c6379oM31451c.m31430a()) {
                return sb.toString();
            }
            i8 = c6379oM31451c.m31430a();
            str = strValueOf;
        }
    }

    /* JADX INFO: renamed from: c */
    C6379o m31451c(int i8, String str) throws C1981h {
        this.f28264c.setLength(0);
        if (str != null) {
            this.f28264c.append(str);
        }
        this.f28263b.m31419h(i8);
        C6379o c6379oM31447o = m31447o();
        return (c6379oM31447o == null || !c6379oM31447o.m31425d()) ? new C6379o(this.f28263b.m31412a(), this.f28264c.toString()) : new C6379o(this.f28263b.m31412a(), this.f28264c.toString(), c6379oM31447o.m31424c());
    }

    /* JADX INFO: renamed from: f */
    int m31452f(int i8, int i9) {
        return m31439g(this.f28262a, i8, i9);
    }
}
