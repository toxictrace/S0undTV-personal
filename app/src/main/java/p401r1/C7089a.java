package p401r1;

import java.util.ArrayDeque;
import p086J4.AbstractC1315o;
import p226Z0.InterfaceC3033t;
import p463y0.C7849G;

/* JADX INFO: renamed from: r1.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C7089a implements InterfaceC7091c {

    /* JADX INFO: renamed from: a */
    private final byte[] f30800a = new byte[8];

    /* JADX INFO: renamed from: b */
    private final ArrayDeque f30801b = new ArrayDeque();

    /* JADX INFO: renamed from: c */
    private final C7095g f30802c = new C7095g();

    /* JADX INFO: renamed from: d */
    private InterfaceC7090b f30803d;

    /* JADX INFO: renamed from: e */
    private int f30804e;

    /* JADX INFO: renamed from: f */
    private int f30805f;

    /* JADX INFO: renamed from: g */
    private long f30806g;

    /* JADX INFO: renamed from: r1.a$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b {

        /* JADX INFO: renamed from: a */
        private final int f30807a;

        /* JADX INFO: renamed from: b */
        private final long f30808b;

        private b(int i8, long j8) {
            this.f30807a = i8;
            this.f30808b = j8;
        }
    }

    /* JADX INFO: renamed from: c */
    private long m33404c(InterfaceC3033t interfaceC3033t) {
        interfaceC3033t.mo13833j();
        while (true) {
            interfaceC3033t.mo13836p(this.f30800a, 0, 4);
            int iM33487c = C7095g.m33487c(this.f30800a[0]);
            if (iM33487c != -1 && iM33487c <= 4) {
                int iM33486a = (int) C7095g.m33486a(this.f30800a, iM33487c, false);
                if (this.f30803d.mo33414c(iM33486a)) {
                    interfaceC3033t.mo13834k(iM33487c);
                    return iM33486a;
                }
            }
            interfaceC3033t.mo13834k(1);
        }
    }

    /* JADX INFO: renamed from: d */
    private double m33405d(InterfaceC3033t interfaceC3033t, int i8) {
        long jM33406e = m33406e(interfaceC3033t, i8);
        return i8 == 4 ? Float.intBitsToFloat((int) jM33406e) : Double.longBitsToDouble(jM33406e);
    }

    /* JADX INFO: renamed from: e */
    private long m33406e(InterfaceC3033t interfaceC3033t, int i8) {
        interfaceC3033t.readFully(this.f30800a, 0, i8);
        long j8 = 0;
        for (int i9 = 0; i9 < i8; i9++) {
            j8 = (j8 << 8) | ((long) (this.f30800a[i9] & 255));
        }
        return j8;
    }

    /* JADX INFO: renamed from: f */
    private static String m33407f(InterfaceC3033t interfaceC3033t, int i8) {
        if (i8 == 0) {
            return "";
        }
        byte[] bArr = new byte[i8];
        interfaceC3033t.readFully(bArr, 0, i8);
        while (i8 > 0 && bArr[i8 - 1] == 0) {
            i8--;
        }
        return new String(bArr, 0, i8);
    }

    @Override // p401r1.InterfaceC7091c
    /* JADX INFO: renamed from: a */
    public boolean mo33408a(InterfaceC3033t interfaceC3033t) throws C7849G {
        AbstractC1315o.m5662p(this.f30803d);
        while (true) {
            b bVar = (b) this.f30801b.peek();
            if (bVar != null && interfaceC3033t.getPosition() >= bVar.f30808b) {
                this.f30803d.mo33412a(((b) this.f30801b.pop()).f30807a);
                return true;
            }
            if (this.f30804e == 0) {
                long jM33489d = this.f30802c.m33489d(interfaceC3033t, true, false, 4);
                if (jM33489d == -2) {
                    jM33489d = m33404c(interfaceC3033t);
                }
                if (jM33489d == -1) {
                    return false;
                }
                this.f30805f = (int) jM33489d;
                this.f30804e = 1;
            }
            if (this.f30804e == 1) {
                this.f30806g = this.f30802c.m33489d(interfaceC3033t, false, true, 8);
                this.f30804e = 2;
            }
            int iMo33413b = this.f30803d.mo33413b(this.f30805f);
            if (iMo33413b != 0) {
                if (iMo33413b == 1) {
                    long position = interfaceC3033t.getPosition();
                    this.f30801b.push(new b(this.f30805f, this.f30806g + position));
                    this.f30803d.mo33418g(this.f30805f, position, this.f30806g);
                    this.f30804e = 0;
                    return true;
                }
                if (iMo33413b == 2) {
                    long j8 = this.f30806g;
                    if (j8 <= 8) {
                        this.f30803d.mo33419h(this.f30805f, m33406e(interfaceC3033t, (int) j8));
                        this.f30804e = 0;
                        return true;
                    }
                    throw C7849G.m36770a("Invalid integer size: " + this.f30806g, null);
                }
                if (iMo33413b == 3) {
                    long j9 = this.f30806g;
                    if (j9 <= 2147483647L) {
                        this.f30803d.mo33415d(this.f30805f, m33407f(interfaceC3033t, (int) j9));
                        this.f30804e = 0;
                        return true;
                    }
                    throw C7849G.m36770a("String element size: " + this.f30806g, null);
                }
                if (iMo33413b == 4) {
                    this.f30803d.mo33417f(this.f30805f, (int) this.f30806g, interfaceC3033t);
                    this.f30804e = 0;
                    return true;
                }
                if (iMo33413b != 5) {
                    throw C7849G.m36770a("Invalid element type " + iMo33413b, null);
                }
                long j10 = this.f30806g;
                if (j10 == 4 || j10 == 8) {
                    this.f30803d.mo33416e(this.f30805f, m33405d(interfaceC3033t, (int) j10));
                    this.f30804e = 0;
                    return true;
                }
                throw C7849G.m36770a("Invalid float size: " + this.f30806g, null);
            }
            interfaceC3033t.mo13834k((int) this.f30806g);
            this.f30804e = 0;
        }
    }

    @Override // p401r1.InterfaceC7091c
    /* JADX INFO: renamed from: b */
    public void mo33409b(InterfaceC7090b interfaceC7090b) {
        this.f30803d = interfaceC7090b;
    }

    @Override // p401r1.InterfaceC7091c
    public void reset() {
        this.f30804e = 0;
        this.f30801b.clear();
        this.f30802c.m33490e();
    }
}
