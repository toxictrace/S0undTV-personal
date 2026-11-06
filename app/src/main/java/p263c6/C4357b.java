package p263c6;

/* JADX INFO: renamed from: c6.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4357b implements InterfaceC4362g {
    C4357b() {
    }

    /* JADX INFO: renamed from: c */
    private static char m22810c(char c9, int i8) {
        int i9 = c9 + ((i8 * 149) % 255) + 1;
        return i9 <= 255 ? (char) i9 : (char) (i9 - 256);
    }

    @Override // p263c6.InterfaceC4362g
    /* JADX INFO: renamed from: a */
    public void mo22808a(C4363h c4363h) {
        StringBuilder sb = new StringBuilder();
        sb.append((char) 0);
        while (c4363h.m22843i()) {
            sb.append(c4363h.m22838c());
            c4363h.f20263d++;
            if (AbstractC4365j.m22869n(c4363h.m22839d(), c4363h.f20263d, m22811b()) != m22811b()) {
                c4363h.m22849o(0);
                break;
            }
        }
        int length = sb.length() - 1;
        int iM22836a = c4363h.m22836a() + length + 1;
        c4363h.m22851q(iM22836a);
        boolean z8 = c4363h.m22842g().m22926a() - iM22836a > 0;
        if (c4363h.m22843i() || z8) {
            if (length <= 249) {
                sb.setCharAt(0, (char) length);
            } else {
                if (length > 1555) {
                    throw new IllegalStateException("Message length not in valid ranges: " + length);
                }
                sb.setCharAt(0, (char) ((length / 250) + 249));
                sb.insert(1, (char) (length % 250));
            }
        }
        int length2 = sb.length();
        for (int i8 = 0; i8 < length2; i8++) {
            c4363h.m22852r(m22810c(sb.charAt(i8), c4363h.m22836a() + 1));
        }
    }

    /* JADX INFO: renamed from: b */
    public int m22811b() {
        return 5;
    }
}
