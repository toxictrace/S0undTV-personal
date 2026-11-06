package p263c6;

/* JADX INFO: renamed from: c6.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C4358c implements InterfaceC4362g {
    C4358c() {
    }

    /* JADX INFO: renamed from: b */
    private int m22812b(C4363h c4363h, StringBuilder sb, StringBuilder sb2, int i8) {
        int length = sb.length();
        sb.delete(length - i8, length);
        c4363h.f20263d--;
        int iMo22815c = mo22815c(c4363h.m22838c(), sb2);
        c4363h.m22845k();
        return iMo22815c;
    }

    /* JADX INFO: renamed from: e */
    private static String m22813e(CharSequence charSequence) {
        int iCharAt = (charSequence.charAt(0) * 1600) + (charSequence.charAt(1) * '(') + charSequence.charAt(2) + 1;
        return new String(new char[]{(char) (iCharAt / 256), (char) (iCharAt % 256)});
    }

    /* JADX INFO: renamed from: h */
    static void m22814h(C4363h c4363h, StringBuilder sb) {
        c4363h.m22853s(m22813e(sb));
        sb.delete(0, 3);
    }

    @Override // p263c6.InterfaceC4362g
    /* JADX INFO: renamed from: a */
    public void mo22808a(C4363h c4363h) {
        StringBuilder sb = new StringBuilder();
        while (c4363h.m22843i()) {
            char cM22838c = c4363h.m22838c();
            c4363h.f20263d++;
            int iMo22815c = mo22815c(cM22838c, sb);
            int iM22836a = c4363h.m22836a() + ((sb.length() / 3) * 2);
            c4363h.m22851q(iM22836a);
            int iM22926a = c4363h.m22842g().m22926a() - iM22836a;
            if (!c4363h.m22843i()) {
                StringBuilder sb2 = new StringBuilder();
                if (sb.length() % 3 == 2 && iM22926a != 2) {
                    iMo22815c = m22812b(c4363h, sb, sb2, iMo22815c);
                }
                while (sb.length() % 3 == 1 && (iMo22815c > 3 || iM22926a != 1)) {
                    iMo22815c = m22812b(c4363h, sb, sb2, iMo22815c);
                }
                break;
            }
            if (sb.length() % 3 == 0 && AbstractC4365j.m22869n(c4363h.m22839d(), c4363h.f20263d, mo22817f()) != mo22817f()) {
                c4363h.m22849o(0);
                break;
            }
        }
        mo22818g(c4363h, sb);
    }

    /* JADX INFO: renamed from: c */
    int mo22815c(char c9, StringBuilder sb) {
        if (c9 == ' ') {
            sb.append((char) 3);
            return 1;
        }
        if (c9 >= '0' && c9 <= '9') {
            sb.append((char) (c9 - ','));
            return 1;
        }
        if (c9 >= 'A' && c9 <= 'Z') {
            sb.append((char) (c9 - '3'));
            return 1;
        }
        if (c9 < ' ') {
            sb.append((char) 0);
            sb.append(c9);
            return 2;
        }
        if (c9 <= '/') {
            sb.append((char) 1);
            sb.append((char) (c9 - '!'));
            return 2;
        }
        if (c9 <= '@') {
            sb.append((char) 1);
            sb.append((char) (c9 - '+'));
            return 2;
        }
        if (c9 <= '_') {
            sb.append((char) 1);
            sb.append((char) (c9 - 'E'));
            return 2;
        }
        if (c9 > 127) {
            sb.append("\u0001\u001e");
            return mo22815c((char) (c9 - 128), sb) + 2;
        }
        sb.append((char) 2);
        sb.append((char) (c9 - '`'));
        return 2;
    }

    /* JADX INFO: renamed from: d */
    void m22816d(C4363h c4363h) {
        StringBuilder sb = new StringBuilder();
        int i8 = c4363h.f20263d;
        int length = 0;
        int iMo22815c = 0;
        while (c4363h.m22843i()) {
            char cM22838c = c4363h.m22838c();
            c4363h.f20263d++;
            iMo22815c = mo22815c(cM22838c, sb);
            if (sb.length() % 3 == 0) {
                i8 = c4363h.f20263d;
                length = sb.length();
            }
        }
        if (length != sb.length()) {
            int iM22836a = c4363h.m22836a() + ((sb.length() / 3) * 2) + 1;
            c4363h.m22851q(iM22836a);
            int iM22926a = c4363h.m22842g().m22926a() - iM22836a;
            int length2 = sb.length() % 3;
            if ((length2 == 2 && iM22926a != 2) || (length2 == 1 && (iMo22815c > 3 || iM22926a != 1))) {
                sb.setLength(length);
                c4363h.f20263d = i8;
            }
        }
        if (sb.length() > 0) {
            c4363h.m22852r((char) 230);
        }
        mo22818g(c4363h, sb);
    }

    /* JADX INFO: renamed from: f */
    public int mo22817f() {
        return 1;
    }

    /* JADX INFO: renamed from: g */
    void mo22818g(C4363h c4363h, StringBuilder sb) {
        int length = (sb.length() / 3) * 2;
        int length2 = sb.length() % 3;
        int iM22836a = c4363h.m22836a() + length;
        c4363h.m22851q(iM22836a);
        int iM22926a = c4363h.m22842g().m22926a() - iM22836a;
        if (length2 == 2) {
            sb.append((char) 0);
            while (sb.length() >= 3) {
                m22814h(c4363h, sb);
            }
            if (c4363h.m22843i()) {
                c4363h.m22852r((char) 254);
            }
        } else if (iM22926a == 1 && length2 == 1) {
            while (sb.length() >= 3) {
                m22814h(c4363h, sb);
            }
            if (c4363h.m22843i()) {
                c4363h.m22852r((char) 254);
            }
            c4363h.f20263d--;
        } else {
            if (length2 != 0) {
                throw new IllegalStateException("Unexpected case. Please report!");
            }
            while (sb.length() >= 3) {
                m22814h(c4363h, sb);
            }
            if (iM22926a > 0 || c4363h.m22843i()) {
                c4363h.m22852r((char) 254);
            }
        }
        c4363h.m22849o(0);
    }
}
