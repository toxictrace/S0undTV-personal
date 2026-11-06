package p276d8;

import p169S6.AbstractC2364j;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: d8.W */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C5908W {

    /* JADX INFO: renamed from: a */
    public int f26383a;

    /* JADX INFO: renamed from: b */
    public C5916c[] f26384b = new C5916c[8];

    /* JADX INFO: renamed from: c */
    private final void m29617c(int i8, C5916c c5916c) {
        C5916c c5916c2;
        while (true) {
            int i9 = i8 << 1;
            int i10 = i9 + 1;
            int i11 = this.f26383a;
            if (i10 > i11) {
                if (i9 > i11) {
                    break;
                }
                c5916c2 = this.f26384b[i9];
                AbstractC6232n.m31000b(c5916c2);
            } else {
                c5916c2 = this.f26384b[i9];
                AbstractC6232n.m31000b(c5916c2);
                C5916c c5916c3 = this.f26384b[i10];
                AbstractC6232n.m31000b(c5916c3);
                if (AbstractC6232n.m31005g(0L, c5916c3.m29708u() - c5916c2.m29708u()) >= 0) {
                    c5916c2 = c5916c3;
                }
            }
            if (AbstractC6232n.m31005g(0L, c5916c2.m29708u() - c5916c.m29708u()) <= 0) {
                break;
            }
            int i12 = c5916c2.f26418g;
            c5916c2.f26418g = i8;
            this.f26384b[i8] = c5916c2;
            i8 = i12;
        }
        this.f26384b[i8] = c5916c;
        c5916c.f26418g = i8;
    }

    /* JADX INFO: renamed from: d */
    private final void m29618d(int i8, C5916c c5916c) {
        while (true) {
            int i9 = i8 >> 1;
            if (i9 == 0) {
                break;
            }
            C5916c c5916c2 = this.f26384b[i9];
            AbstractC6232n.m31000b(c5916c2);
            if (AbstractC6232n.m31005g(0L, c5916c.m29708u() - c5916c2.m29708u()) <= 0) {
                break;
            }
            c5916c2.f26418g = i8;
            this.f26384b[i8] = c5916c2;
            i8 = i9;
        }
        this.f26384b[i8] = c5916c;
        c5916c.f26418g = i8;
    }

    /* JADX INFO: renamed from: a */
    public final void m29619a(C5916c c5916c) {
        AbstractC6232n.m31003e(c5916c, "node");
        int i8 = this.f26383a + 1;
        this.f26383a = i8;
        C5916c[] c5916cArr = this.f26384b;
        if (i8 == c5916cArr.length) {
            C5916c[] c5916cArr2 = new C5916c[i8 * 2];
            AbstractC2364j.m10989l(c5916cArr, c5916cArr2, 0, 0, 0, 14, null);
            this.f26384b = c5916cArr2;
        }
        m29618d(i8, c5916c);
    }

    /* JADX INFO: renamed from: b */
    public final C5916c m29620b() {
        return this.f26384b[1];
    }

    /* JADX INFO: renamed from: e */
    public final void m29621e(C5916c c5916c) {
        AbstractC6232n.m31003e(c5916c, "node");
        int i8 = c5916c.f26418g;
        if (i8 == -1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        int i9 = this.f26383a;
        C5916c c5916c2 = this.f26384b[i9];
        AbstractC6232n.m31000b(c5916c2);
        c5916c.f26418g = -1;
        this.f26384b[i9] = null;
        this.f26383a = i9 - 1;
        if (c5916c == c5916c2) {
            return;
        }
        int iM31005g = AbstractC6232n.m31005g(0L, c5916c2.m29708u() - c5916c.m29708u());
        if (iM31005g == 0) {
            this.f26384b[i8] = c5916c2;
            c5916c2.f26418g = i8;
        } else if (iM31005g < 0) {
            m29617c(i8, c5916c2);
        } else {
            m29618d(i8, c5916c2);
        }
    }
}
