package p263c6;

/* JADX INFO: renamed from: c6.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4361f implements InterfaceC4362g {
    C4361f() {
    }

    /* JADX INFO: renamed from: b */
    private static void m22831b(char c9, StringBuilder sb) {
        if (c9 >= ' ' && c9 <= '?') {
            sb.append(c9);
        } else if (c9 < '@' || c9 > '^') {
            AbstractC4365j.m22860e(c9);
        } else {
            sb.append((char) (c9 - '@'));
        }
    }

    /* JADX INFO: renamed from: c */
    private static String m22832c(CharSequence charSequence) {
        int length = charSequence.length();
        if (length == 0) {
            throw new IllegalStateException("StringBuilder must not be empty");
        }
        int iCharAt = (charSequence.charAt(0) << 18) + ((length >= 2 ? charSequence.charAt(1) : (char) 0) << '\f') + ((length >= 3 ? charSequence.charAt(2) : (char) 0) << 6) + (length >= 4 ? charSequence.charAt(3) : (char) 0);
        char c9 = (char) ((iCharAt >> 16) & 255);
        char c10 = (char) ((iCharAt >> 8) & 255);
        char c11 = (char) (iCharAt & 255);
        StringBuilder sb = new StringBuilder(3);
        sb.append(c9);
        if (length >= 2) {
            sb.append(c10);
        }
        if (length >= 3) {
            sb.append(c11);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: e */
    private static void m22833e(C4363h c4363h, CharSequence charSequence) {
        try {
            int length = charSequence.length();
            if (length == 0) {
                c4363h.m22849o(0);
                return;
            }
            boolean z8 = true;
            if (length == 1) {
                c4363h.m22850p();
                int iM22926a = c4363h.m22842g().m22926a() - c4363h.m22836a();
                int iM22841f = c4363h.m22841f();
                if (iM22841f > iM22926a) {
                    c4363h.m22851q(c4363h.m22836a() + 1);
                    iM22926a = c4363h.m22842g().m22926a() - c4363h.m22836a();
                }
                if (iM22841f <= iM22926a && iM22926a <= 2) {
                    c4363h.m22849o(0);
                    return;
                }
            }
            if (length > 4) {
                throw new IllegalStateException("Count must not exceed 4");
            }
            int i8 = length - 1;
            String strM22832c = m22832c(charSequence);
            if (c4363h.m22843i() || i8 > 2) {
                z8 = false;
            }
            if (i8 <= 2) {
                c4363h.m22851q(c4363h.m22836a() + i8);
                if (c4363h.m22842g().m22926a() - c4363h.m22836a() >= 3) {
                    c4363h.m22851q(c4363h.m22836a() + strM22832c.length());
                    z8 = false;
                }
            }
            if (z8) {
                c4363h.m22845k();
                c4363h.f20263d -= i8;
            } else {
                c4363h.m22853s(strM22832c);
            }
            c4363h.m22849o(0);
        } catch (Throwable th) {
            c4363h.m22849o(0);
            throw th;
        }
    }

    @Override // p263c6.InterfaceC4362g
    /* JADX INFO: renamed from: a */
    public void mo22808a(C4363h c4363h) {
        StringBuilder sb = new StringBuilder();
        while (c4363h.m22843i()) {
            m22831b(c4363h.m22838c(), sb);
            c4363h.f20263d++;
            if (sb.length() >= 4) {
                c4363h.m22853s(m22832c(sb));
                sb.delete(0, 4);
                if (AbstractC4365j.m22869n(c4363h.m22839d(), c4363h.f20263d, m22834d()) != m22834d()) {
                    c4363h.m22849o(0);
                    break;
                }
            }
        }
        sb.append((char) 31);
        m22833e(c4363h, sb);
    }

    /* JADX INFO: renamed from: d */
    public int m22834d() {
        return 4;
    }
}
