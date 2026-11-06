package p263c6;

/* JADX INFO: renamed from: c6.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4370o extends C4358c {
    C4370o() {
    }

    @Override // p263c6.C4358c, p263c6.InterfaceC4362g
    /* JADX INFO: renamed from: a */
    public void mo22808a(C4363h c4363h) {
        StringBuilder sb = new StringBuilder();
        while (c4363h.m22843i()) {
            char cM22838c = c4363h.m22838c();
            c4363h.f20263d++;
            mo22815c(cM22838c, sb);
            if (sb.length() % 3 == 0) {
                C4358c.m22814h(c4363h, sb);
                if (AbstractC4365j.m22869n(c4363h.m22839d(), c4363h.f20263d, mo22817f()) != mo22817f()) {
                    c4363h.m22849o(0);
                    break;
                }
            }
        }
        mo22818g(c4363h, sb);
    }

    @Override // p263c6.C4358c
    /* JADX INFO: renamed from: c */
    int mo22815c(char c9, StringBuilder sb) {
        if (c9 == '\r') {
            sb.append((char) 0);
        } else if (c9 == ' ') {
            sb.append((char) 3);
        } else if (c9 == '*') {
            sb.append((char) 1);
        } else if (c9 == '>') {
            sb.append((char) 2);
        } else if (c9 >= '0' && c9 <= '9') {
            sb.append((char) (c9 - ','));
        } else if (c9 < 'A' || c9 > 'Z') {
            AbstractC4365j.m22860e(c9);
        } else {
            sb.append((char) (c9 - '3'));
        }
        return 1;
    }

    @Override // p263c6.C4358c
    /* JADX INFO: renamed from: f */
    public int mo22817f() {
        return 3;
    }

    @Override // p263c6.C4358c
    /* JADX INFO: renamed from: g */
    void mo22818g(C4363h c4363h, StringBuilder sb) {
        c4363h.m22850p();
        int iM22926a = c4363h.m22842g().m22926a() - c4363h.m22836a();
        c4363h.f20263d -= sb.length();
        if (c4363h.m22841f() > 1 || iM22926a > 1 || c4363h.m22841f() != iM22926a) {
            c4363h.m22852r((char) 254);
        }
        if (c4363h.m22840e() < 0) {
            c4363h.m22849o(0);
        }
    }
}
