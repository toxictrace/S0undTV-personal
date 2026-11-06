package p263c6;

/* JADX INFO: renamed from: c6.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4356a implements InterfaceC4362g {
    C4356a() {
    }

    /* JADX INFO: renamed from: b */
    private static char m22807b(char c9, char c10) {
        if (AbstractC4365j.m22861f(c9) && AbstractC4365j.m22861f(c10)) {
            return (char) (((c9 - '0') * 10) + (c10 - '0') + 130);
        }
        throw new IllegalArgumentException("not digits: " + c9 + c10);
    }

    @Override // p263c6.InterfaceC4362g
    /* JADX INFO: renamed from: a */
    public void mo22808a(C4363h c4363h) {
        if (AbstractC4365j.m22856a(c4363h.m22839d(), c4363h.f20263d) >= 2) {
            c4363h.m22852r(m22807b(c4363h.m22839d().charAt(c4363h.f20263d), c4363h.m22839d().charAt(c4363h.f20263d + 1)));
            c4363h.f20263d += 2;
            return;
        }
        char cM22838c = c4363h.m22838c();
        int iM22869n = AbstractC4365j.m22869n(c4363h.m22839d(), c4363h.f20263d, m22809c());
        if (iM22869n == m22809c()) {
            if (!AbstractC4365j.m22862g(cM22838c)) {
                c4363h.m22852r((char) (cM22838c + 1));
                c4363h.f20263d++;
                return;
            } else {
                c4363h.m22852r((char) 235);
                c4363h.m22852r((char) (cM22838c - 127));
                c4363h.f20263d++;
                return;
            }
        }
        if (iM22869n == 1) {
            c4363h.m22852r((char) 230);
            c4363h.m22849o(1);
            return;
        }
        if (iM22869n == 2) {
            c4363h.m22852r((char) 239);
            c4363h.m22849o(2);
            return;
        }
        if (iM22869n == 3) {
            c4363h.m22852r((char) 238);
            c4363h.m22849o(3);
            return;
        }
        if (iM22869n == 4) {
            c4363h.m22852r((char) 240);
            c4363h.m22849o(4);
        } else if (iM22869n == 5) {
            c4363h.m22852r((char) 231);
            c4363h.m22849o(5);
        } else {
            throw new IllegalStateException("Illegal mode: " + iM22869n);
        }
    }

    /* JADX INFO: renamed from: c */
    public int m22809c() {
        return 0;
    }
}
