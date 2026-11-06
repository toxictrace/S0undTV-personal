package p419t1;

import java.util.ArrayList;
import java.util.List;
import p010B0.C0118I;
import p086J4.C1319s;
import p226Z0.C3000O;
import p226Z0.InterfaceC3033t;
import p373o1.C6763b;
import p463y0.C7849G;

/* JADX INFO: renamed from: t1.u */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C7322u {

    /* JADX INFO: renamed from: d */
    private static final C1319s f31725d = C1319s.m5683d(':');

    /* JADX INFO: renamed from: e */
    private static final C1319s f31726e = C1319s.m5683d('*');

    /* JADX INFO: renamed from: a */
    private final List f31727a = new ArrayList();

    /* JADX INFO: renamed from: b */
    private int f31728b = 0;

    /* JADX INFO: renamed from: c */
    private int f31729c;

    /* JADX INFO: renamed from: t1.u$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a {

        /* JADX INFO: renamed from: a */
        public final int f31730a;

        /* JADX INFO: renamed from: b */
        public final long f31731b;

        /* JADX INFO: renamed from: c */
        public final int f31732c;

        public a(int i8, long j8, int i9) {
            this.f31730a = i8;
            this.f31731b = j8;
            this.f31732c = i9;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m34507a(InterfaceC3033t interfaceC3033t, C3000O c3000o) {
        C0118I c0118i = new C0118I(8);
        interfaceC3033t.readFully(c0118i.m175g(), 0, 8);
        this.f31729c = c0118i.m146G() + 8;
        if (c0118i.m142C() != 1397048916) {
            c3000o.f12529a = 0L;
        } else {
            c3000o.f12529a = interfaceC3033t.getPosition() - ((long) (this.f31729c - 12));
            this.f31728b = 2;
        }
    }

    /* JADX INFO: renamed from: b */
    private static int m34508b(String str) throws C7849G {
        str.getClass();
        switch (str) {
            case "SlowMotion_Data":
                return 2192;
            case "Super_SlowMotion_Edit_Data":
                return 2819;
            case "Super_SlowMotion_Data":
                return 2816;
            case "Super_SlowMotion_Deflickering_On":
                return 2820;
            case "Super_SlowMotion_BGM":
                return 2817;
            default:
                throw C7849G.m36770a("Invalid SEF name", null);
        }
    }

    /* JADX INFO: renamed from: d */
    private void m34509d(InterfaceC3033t interfaceC3033t, C3000O c3000o) {
        long jMo13826b = interfaceC3033t.mo13826b();
        int i8 = this.f31729c - 20;
        C0118I c0118i = new C0118I(i8);
        interfaceC3033t.readFully(c0118i.m175g(), 0, i8);
        for (int i9 = 0; i9 < i8 / 12; i9++) {
            c0118i.m180j0(2);
            short sM148I = c0118i.m148I();
            if (sM148I == 2192 || sM148I == 2816 || sM148I == 2817 || sM148I == 2819 || sM148I == 2820) {
                this.f31727a.add(new a(sM148I, (jMo13826b - ((long) this.f31729c)) - ((long) c0118i.m146G()), c0118i.m146G()));
            } else {
                c0118i.m180j0(8);
            }
        }
        if (this.f31727a.isEmpty()) {
            c3000o.f12529a = 0L;
        } else {
            this.f31728b = 3;
            c3000o.f12529a = ((a) this.f31727a.get(0)).f31731b;
        }
    }

    /* JADX INFO: renamed from: e */
    private void m34510e(InterfaceC3033t interfaceC3033t, List list) throws C7849G {
        long position = interfaceC3033t.getPosition();
        int iMo13826b = (int) ((interfaceC3033t.mo13826b() - interfaceC3033t.getPosition()) - ((long) this.f31729c));
        C0118I c0118i = new C0118I(iMo13826b);
        interfaceC3033t.readFully(c0118i.m175g(), 0, iMo13826b);
        for (int i8 = 0; i8 < this.f31727a.size(); i8++) {
            a aVar = (a) this.f31727a.get(i8);
            c0118i.m179i0((int) (aVar.f31731b - position));
            c0118i.m180j0(4);
            int iM146G = c0118i.m146G();
            int iM34508b = m34508b(c0118i.m156Q(iM146G));
            int i9 = aVar.f31732c - (iM146G + 8);
            if (iM34508b == 2192) {
                list.add(m34511f(c0118i, i9));
            } else if (iM34508b != 2816 && iM34508b != 2817 && iM34508b != 2819 && iM34508b != 2820) {
                throw new IllegalStateException();
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private static C6763b m34511f(C0118I c0118i, int i8) throws C7849G {
        ArrayList arrayList = new ArrayList();
        List listM5687g = f31726e.m5687g(c0118i.m156Q(i8));
        for (int i9 = 0; i9 < listM5687g.size(); i9++) {
            List listM5687g2 = f31725d.m5687g((CharSequence) listM5687g.get(i9));
            if (listM5687g2.size() != 3) {
                throw C7849G.m36770a(null, null);
            }
            try {
                arrayList.add(new C6763b.a(Long.parseLong((String) listM5687g2.get(0)), Long.parseLong((String) listM5687g2.get(1)), 1 << (Integer.parseInt((String) listM5687g2.get(2)) - 1)));
            } catch (NumberFormatException e9) {
                throw C7849G.m36770a(null, e9);
            }
        }
        return new C6763b(arrayList);
    }

    /* JADX INFO: renamed from: c */
    public int m34512c(InterfaceC3033t interfaceC3033t, C3000O c3000o, List list) throws C7849G {
        int i8 = this.f31728b;
        long j8 = 0;
        if (i8 == 0) {
            long jMo13826b = interfaceC3033t.mo13826b();
            if (jMo13826b != -1 && jMo13826b >= 8) {
                j8 = jMo13826b - 8;
            }
            c3000o.f12529a = j8;
            this.f31728b = 1;
        } else if (i8 == 1) {
            m34507a(interfaceC3033t, c3000o);
        } else if (i8 == 2) {
            m34509d(interfaceC3033t, c3000o);
        } else {
            if (i8 != 3) {
                throw new IllegalStateException();
            }
            m34510e(interfaceC3033t, list);
            c3000o.f12529a = 0L;
        }
        return 1;
    }

    /* JADX INFO: renamed from: g */
    public void m34513g() {
        this.f31727a.clear();
        this.f31728b = 0;
    }
}
