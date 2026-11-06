package p286e8;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import p160R6.AbstractC2269a;
import p160R6.AbstractC2287s;
import p160R6.C2267A;
import p169S6.AbstractC2345G;
import p169S6.AbstractC2370p;
import p196V6.AbstractC2639a;
import p276d8.AbstractC5900N;
import p276d8.AbstractC5930j;
import p276d8.AbstractC5932l;
import p276d8.C5906U;
import p276d8.C5927h0;
import p276d8.InterfaceC5924g;
import p295f7.InterfaceC6123l;
import p295f7.InterfaceC6127p;
import p305g7.AbstractC6232n;
import p305g7.C6213A;
import p305g7.C6214B;
import p305g7.C6242x;
import p379o7.AbstractC6804a;
import p379o7.AbstractC6817n;

/* JADX INFO: renamed from: e8.r */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6042r {

    /* JADX INFO: renamed from: e8.r$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return AbstractC2639a.m12416a(((C6038n) obj).m30478b(), ((C6038n) obj2).m30478b());
        }
    }

    /* JADX INFO: renamed from: d */
    private static final Map m30491d(List list) {
        C5906U c5906uM29612e = C5906U.a.m29612e(C5906U.f26374o, "/", false, 1, null);
        Map mapL = AbstractC2345G.m10927l(AbstractC2287s.m10704a(c5906uM29612e, new C6038n(c5906uM29612e, true, null, 0L, 0L, 0L, 0, 0L, 0, 0, null, null, null, null, null, null, 65532, null)));
        for (C6038n c6038n : AbstractC2370p.m11085g0(list, new a())) {
            if (((C6038n) mapL.put(c6038n.m30478b(), c6038n)) == null) {
                while (true) {
                    C5906U c5906uM29605o = c6038n.m30478b().m29605o();
                    if (c5906uM29605o == null) {
                        break;
                    }
                    C6038n c6038n2 = (C6038n) mapL.get(c5906uM29605o);
                    if (c6038n2 != null) {
                        c6038n2.m30479c().add(c6038n.m30478b());
                        break;
                    }
                    C6038n c6038n3 = new C6038n(c5906uM29605o, true, null, 0L, 0L, 0L, 0, 0L, 0, 0, null, null, null, null, null, null, 65532, null);
                    mapL.put(c5906uM29605o, c6038n3);
                    c6038n3.m30479c().add(c6038n.m30478b());
                    c6038n = c6038n3;
                }
            }
        }
        return mapL;
    }

    /* JADX INFO: renamed from: e */
    public static final Long m30492e(int i8, int i9) {
        if (i9 == -1) {
            return null;
        }
        return Long.valueOf(AbstractC6046v.m30510a(((i8 >> 9) & 127) + 1980, (i8 >> 5) & 15, i8 & 31, (i9 >> 11) & 31, (i9 >> 5) & 63, (i9 & 31) << 1));
    }

    /* JADX INFO: renamed from: f */
    public static final long m30493f(long j8) {
        return (j8 / ((long) 10000)) - 11644473600000L;
    }

    /* JADX INFO: renamed from: g */
    private static final String m30494g(int i8) {
        StringBuilder sb = new StringBuilder();
        sb.append("0x");
        String string = Integer.toString(i8, AbstractC6804a.m32564a(16));
        AbstractC6232n.m31002d(string, "toString(...)");
        sb.append(string);
        return sb.toString();
    }

    /* JADX INFO: renamed from: h */
    public static final C5927h0 m30495h(C5906U c5906u, AbstractC5932l abstractC5932l, InterfaceC6123l interfaceC6123l) {
        Throwable th;
        Throwable th2;
        Throwable th3;
        AbstractC6232n.m31003e(c5906u, "zipPath");
        AbstractC6232n.m31003e(abstractC5932l, "fileSystem");
        AbstractC6232n.m31003e(interfaceC6123l, "predicate");
        AbstractC5930j abstractC5930jMo29805Z = abstractC5932l.mo29805Z(c5906u);
        try {
            long size = abstractC5930jMo29805Z.size() - ((long) 22);
            if (size < 0) {
                throw new IOException("not a zip: size=" + abstractC5930jMo29805Z.size());
            }
            long jMax = Math.max(size - 65536, 0L);
            do {
                InterfaceC5924g interfaceC5924gM29563c = AbstractC5900N.m29563c(abstractC5930jMo29805Z.m29827c0(size));
                try {
                    if (interfaceC5924gM29563c.mo29636G0() == 101010256) {
                        C6033i c6033iM30499l = m30499l(interfaceC5924gM29563c);
                        String strMo29654t = interfaceC5924gM29563c.mo29654t(c6033iM30499l.m30460b());
                        interfaceC5924gM29563c.close();
                        long j8 = size - ((long) 20);
                        Throwable th4 = null;
                        if (j8 > 0) {
                            InterfaceC5924g interfaceC5924gM29563c2 = AbstractC5900N.m29563c(abstractC5930jMo29805Z.m29827c0(j8));
                            try {
                                if (interfaceC5924gM29563c2.mo29636G0() == 117853008) {
                                    int iMo29636G0 = interfaceC5924gM29563c2.mo29636G0();
                                    long jMo29641R0 = interfaceC5924gM29563c2.mo29641R0();
                                    if (interfaceC5924gM29563c2.mo29636G0() != 1 || iMo29636G0 != 0) {
                                        throw new IOException("unsupported zip: spanned");
                                    }
                                    InterfaceC5924g interfaceC5924gM29563c3 = AbstractC5900N.m29563c(abstractC5930jMo29805Z.m29827c0(jMo29641R0));
                                    try {
                                        int iMo29636G1 = interfaceC5924gM29563c3.mo29636G0();
                                        if (iMo29636G1 != 101075792) {
                                            throw new IOException("bad zip: expected " + m30494g(101075792) + " but was " + m30494g(iMo29636G1));
                                        }
                                        c6033iM30499l = m30504q(interfaceC5924gM29563c3, c6033iM30499l);
                                        C2267A c2267a = C2267A.f9604a;
                                        if (interfaceC5924gM29563c3 != null) {
                                            try {
                                                interfaceC5924gM29563c3.close();
                                            } catch (Throwable th5) {
                                                th3 = th5;
                                            }
                                        }
                                        th3 = null;
                                        if (th3 != null) {
                                            throw th3;
                                        }
                                    } catch (Throwable th6) {
                                        if (interfaceC5924gM29563c3 != null) {
                                            try {
                                                interfaceC5924gM29563c3.close();
                                                C2267A c2267a2 = C2267A.f9604a;
                                            } catch (Throwable th7) {
                                                try {
                                                    AbstractC2269a.m10681a(th6, th7);
                                                } catch (Throwable th8) {
                                                    th = th8;
                                                    c6033iM30499l = c6033iM30499l;
                                                    if (interfaceC5924gM29563c2 != null) {
                                                        try {
                                                            interfaceC5924gM29563c2.close();
                                                            C2267A c2267a3 = C2267A.f9604a;
                                                        } catch (Throwable th9) {
                                                            AbstractC2269a.m10681a(th, th9);
                                                        }
                                                    }
                                                    th2 = th;
                                                }
                                            }
                                        }
                                        th3 = th6;
                                        c6033iM30499l = c6033iM30499l;
                                    }
                                }
                                C2267A c2267a4 = C2267A.f9604a;
                                if (interfaceC5924gM29563c2 != null) {
                                    try {
                                        interfaceC5924gM29563c2.close();
                                    } catch (Throwable th10) {
                                        th2 = th10;
                                    }
                                }
                                th2 = null;
                            } catch (Throwable th11) {
                                th = th11;
                            }
                            if (th2 != null) {
                                throw th2;
                            }
                        }
                        ArrayList arrayList = new ArrayList();
                        InterfaceC5924g interfaceC5924gM29563c4 = AbstractC5900N.m29563c(abstractC5930jMo29805Z.m29827c0(c6033iM30499l.m30459a()));
                        try {
                            long jM30461c = c6033iM30499l.m30461c();
                            for (long j9 = 0; j9 < jM30461c; j9++) {
                                C6038n c6038nM30496i = m30496i(interfaceC5924gM29563c4);
                                if (c6038nM30496i.m30485i() >= c6033iM30499l.m30459a()) {
                                    throw new IOException("bad zip: local file header offset >= central directory offset");
                                }
                                if (((Boolean) interfaceC6123l.mo103a(c6038nM30496i)).booleanValue()) {
                                    arrayList.add(c6038nM30496i);
                                }
                            }
                            C2267A c2267a5 = C2267A.f9604a;
                            if (interfaceC5924gM29563c4 != null) {
                                try {
                                    interfaceC5924gM29563c4.close();
                                } catch (Throwable th12) {
                                    th4 = th12;
                                }
                            }
                        } catch (Throwable th13) {
                            if (interfaceC5924gM29563c4 != null) {
                                try {
                                    interfaceC5924gM29563c4.close();
                                    C2267A c2267a6 = C2267A.f9604a;
                                } catch (Throwable th14) {
                                    AbstractC2269a.m10681a(th13, th14);
                                }
                            }
                            th4 = th13;
                        }
                        if (th4 != null) {
                            throw th4;
                        }
                        C5927h0 c5927h0 = new C5927h0(c5906u, abstractC5932l, m30491d(arrayList), strMo29654t);
                        if (abstractC5930jMo29805Z != null) {
                            try {
                                abstractC5930jMo29805Z.close();
                                C2267A c2267a7 = C2267A.f9604a;
                            } catch (Throwable unused) {
                            }
                        }
                        return c5927h0;
                    }
                    interfaceC5924gM29563c.close();
                    size--;
                } catch (Throwable th15) {
                    interfaceC5924gM29563c.close();
                    throw th15;
                }
            } while (size >= jMax);
            throw new IOException("not a zip: end of central directory signature not found");
        } catch (Throwable th16) {
            if (abstractC5930jMo29805Z == null) {
                throw th16;
            }
            try {
                abstractC5930jMo29805Z.close();
                C2267A c2267a8 = C2267A.f9604a;
                throw th16;
            } catch (Throwable th17) {
                AbstractC2269a.m10681a(th16, th17);
                throw th16;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public static final C6038n m30496i(final InterfaceC5924g interfaceC5924g) throws IOException {
        AbstractC6232n.m31003e(interfaceC5924g, "<this>");
        int iMo29636G0 = interfaceC5924g.mo29636G0();
        if (iMo29636G0 != 33639248) {
            throw new IOException("bad zip: expected " + m30494g(33639248) + " but was " + m30494g(iMo29636G0));
        }
        interfaceC5924g.skip(4L);
        short sMo29639N0 = interfaceC5924g.mo29639N0();
        int i8 = sMo29639N0 & 65535;
        if ((sMo29639N0 & 1) != 0) {
            throw new IOException("unsupported zip: general purpose bit flag=" + m30494g(i8));
        }
        int iMo29639N0 = interfaceC5924g.mo29639N0() & 65535;
        int iMo29639N1 = interfaceC5924g.mo29639N0() & 65535;
        int iMo29639N2 = interfaceC5924g.mo29639N0() & 65535;
        long jMo29636G0 = ((long) interfaceC5924g.mo29636G0()) & 4294967295L;
        final C6213A c6213a = new C6213A();
        c6213a.f27848n = ((long) interfaceC5924g.mo29636G0()) & 4294967295L;
        final C6213A c6213a2 = new C6213A();
        c6213a2.f27848n = ((long) interfaceC5924g.mo29636G0()) & 4294967295L;
        int iMo29639N3 = interfaceC5924g.mo29639N0() & 65535;
        int iMo29639N4 = interfaceC5924g.mo29639N0() & 65535;
        int iMo29639N5 = interfaceC5924g.mo29639N0() & 65535;
        interfaceC5924g.skip(8L);
        final C6213A c6213a3 = new C6213A();
        c6213a3.f27848n = ((long) interfaceC5924g.mo29636G0()) & 4294967295L;
        String strMo29654t = interfaceC5924g.mo29654t(iMo29639N3);
        if (AbstractC6817n.m32521S(strMo29654t, (char) 0, false, 2, null)) {
            throw new IOException("bad zip: filename contains 0x00");
        }
        long j8 = c6213a2.f27848n == 4294967295L ? 8 : 0L;
        if (c6213a.f27848n == 4294967295L) {
            j8 += (long) 8;
        }
        if (c6213a3.f27848n == 4294967295L) {
            j8 += (long) 8;
        }
        final long j9 = j8;
        final C6214B c6214b = new C6214B();
        final C6214B c6214b2 = new C6214B();
        final C6214B c6214b3 = new C6214B();
        final C6242x c6242x = new C6242x();
        m30500m(interfaceC5924g, iMo29639N4, new InterfaceC6127p() { // from class: e8.p
            @Override // p295f7.InterfaceC6127p
            public final Object invoke(Object obj, Object obj2) {
                return AbstractC6042r.m30497j(c6242x, j9, c6213a2, interfaceC5924g, c6213a, c6213a3, c6214b, c6214b2, c6214b3, ((Integer) obj).intValue(), ((Long) obj2).longValue());
            }
        });
        if (j9 <= 0 || c6242x.f27880n) {
            return new C6038n(C5906U.a.m29612e(C5906U.f26374o, "/", false, 1, null).m29608r(strMo29654t), AbstractC6817n.m32621B(strMo29654t, "/", false, 2, null), interfaceC5924g.mo29654t(iMo29639N5), jMo29636G0, c6213a.f27848n, c6213a2.f27848n, iMo29639N0, c6213a3.f27848n, iMo29639N2, iMo29639N1, (Long) c6214b.f27849n, (Long) c6214b2.f27849n, (Long) c6214b3.f27849n, null, null, null, 57344, null);
        }
        throw new IOException("bad zip: zip64 extra required but absent");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final C2267A m30497j(C6242x c6242x, long j8, C6213A c6213a, final InterfaceC5924g interfaceC5924g, C6213A c6213a2, C6213A c6213a3, final C6214B c6214b, final C6214B c6214b2, final C6214B c6214b3, int i8, long j9) throws IOException {
        if (i8 != 1) {
            if (i8 == 10) {
                if (j9 < 4) {
                    throw new IOException("bad zip: NTFS extra too short");
                }
                interfaceC5924g.skip(4L);
                m30500m(interfaceC5924g, (int) (j9 - 4), new InterfaceC6127p() { // from class: e8.q
                    @Override // p295f7.InterfaceC6127p
                    public final Object invoke(Object obj, Object obj2) {
                        return AbstractC6042r.m30498k(c6214b, interfaceC5924g, c6214b2, c6214b3, ((Integer) obj).intValue(), ((Long) obj2).longValue());
                    }
                });
            }
        } else {
            if (c6242x.f27880n) {
                throw new IOException("bad zip: zip64 extra repeated");
            }
            c6242x.f27880n = true;
            if (j9 < j8) {
                throw new IOException("bad zip: zip64 extra too short");
            }
            long jMo29641R0 = c6213a.f27848n;
            if (jMo29641R0 == 4294967295L) {
                jMo29641R0 = interfaceC5924g.mo29641R0();
            }
            c6213a.f27848n = jMo29641R0;
            c6213a2.f27848n = c6213a2.f27848n == 4294967295L ? interfaceC5924g.mo29641R0() : 0L;
            c6213a3.f27848n = c6213a3.f27848n == 4294967295L ? interfaceC5924g.mo29641R0() : 0L;
        }
        return C2267A.f9604a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final C2267A m30498k(C6214B c6214b, InterfaceC5924g interfaceC5924g, C6214B c6214b2, C6214B c6214b3, int i8, long j8) throws IOException {
        if (i8 == 1) {
            if (c6214b.f27849n != null) {
                throw new IOException("bad zip: NTFS extra attribute tag 0x0001 repeated");
            }
            if (j8 != 24) {
                throw new IOException("bad zip: NTFS extra attribute tag 0x0001 size != 24");
            }
            c6214b.f27849n = Long.valueOf(interfaceC5924g.mo29641R0());
            c6214b2.f27849n = Long.valueOf(interfaceC5924g.mo29641R0());
            c6214b3.f27849n = Long.valueOf(interfaceC5924g.mo29641R0());
        }
        return C2267A.f9604a;
    }

    /* JADX INFO: renamed from: l */
    private static final C6033i m30499l(InterfaceC5924g interfaceC5924g) throws IOException {
        int iMo29639N0 = interfaceC5924g.mo29639N0() & 65535;
        int iMo29639N1 = interfaceC5924g.mo29639N0() & 65535;
        long jMo29639N0 = interfaceC5924g.mo29639N0() & 65535;
        if (jMo29639N0 != (interfaceC5924g.mo29639N0() & 65535) || iMo29639N0 != 0 || iMo29639N1 != 0) {
            throw new IOException("unsupported zip: spanned");
        }
        interfaceC5924g.skip(4L);
        return new C6033i(jMo29639N0, 4294967295L & ((long) interfaceC5924g.mo29636G0()), interfaceC5924g.mo29639N0() & 65535);
    }

    /* JADX INFO: renamed from: m */
    private static final void m30500m(InterfaceC5924g interfaceC5924g, int i8, InterfaceC6127p interfaceC6127p) throws IOException {
        long j8 = i8;
        while (j8 != 0) {
            if (j8 < 4) {
                throw new IOException("bad zip: truncated header in extra field");
            }
            int iMo29639N0 = interfaceC5924g.mo29639N0() & 65535;
            long jMo29639N0 = ((long) interfaceC5924g.mo29639N0()) & 65535;
            long j9 = j8 - ((long) 4);
            if (j9 < jMo29639N0) {
                throw new IOException("bad zip: truncated value in extra field");
            }
            interfaceC5924g.mo29643V0(jMo29639N0);
            long size = interfaceC5924g.mo29650d().size();
            interfaceC6127p.invoke(Integer.valueOf(iMo29639N0), Long.valueOf(jMo29639N0));
            long size2 = (interfaceC5924g.mo29650d().size() + jMo29639N0) - size;
            if (size2 < 0) {
                throw new IOException("unsupported zip: too many bytes processed for " + iMo29639N0);
            }
            if (size2 > 0) {
                interfaceC5924g.mo29650d().skip(size2);
            }
            j8 = j9 - jMo29639N0;
        }
    }

    /* JADX INFO: renamed from: n */
    public static final C6038n m30501n(InterfaceC5924g interfaceC5924g, C6038n c6038n) throws IOException {
        AbstractC6232n.m31003e(interfaceC5924g, "<this>");
        AbstractC6232n.m31003e(c6038n, "centralDirectoryZipEntry");
        C6038n c6038nM30502o = m30502o(interfaceC5924g, c6038n);
        AbstractC6232n.m31000b(c6038nM30502o);
        return c6038nM30502o;
    }

    /* JADX INFO: renamed from: o */
    private static final C6038n m30502o(final InterfaceC5924g interfaceC5924g, C6038n c6038n) throws IOException {
        int iMo29636G0 = interfaceC5924g.mo29636G0();
        if (iMo29636G0 != 67324752) {
            throw new IOException("bad zip: expected " + m30494g(67324752) + " but was " + m30494g(iMo29636G0));
        }
        interfaceC5924g.skip(2L);
        short sMo29639N0 = interfaceC5924g.mo29639N0();
        int i8 = sMo29639N0 & 65535;
        if ((sMo29639N0 & 1) != 0) {
            throw new IOException("unsupported zip: general purpose bit flag=" + m30494g(i8));
        }
        interfaceC5924g.skip(18L);
        long jMo29639N0 = ((long) interfaceC5924g.mo29639N0()) & 65535;
        int iMo29639N0 = interfaceC5924g.mo29639N0() & 65535;
        interfaceC5924g.skip(jMo29639N0);
        if (c6038n == null) {
            interfaceC5924g.skip(iMo29639N0);
            return null;
        }
        final C6214B c6214b = new C6214B();
        final C6214B c6214b2 = new C6214B();
        final C6214B c6214b3 = new C6214B();
        m30500m(interfaceC5924g, iMo29639N0, new InterfaceC6127p() { // from class: e8.o
            @Override // p295f7.InterfaceC6127p
            public final Object invoke(Object obj, Object obj2) {
                return AbstractC6042r.m30503p(interfaceC5924g, c6214b, c6214b2, c6214b3, ((Integer) obj).intValue(), ((Long) obj2).longValue());
            }
        });
        return c6038n.m30477a((Integer) c6214b.f27849n, (Integer) c6214b2.f27849n, (Integer) c6214b3.f27849n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final C2267A m30503p(InterfaceC5924g interfaceC5924g, C6214B c6214b, C6214B c6214b2, C6214B c6214b3, int i8, long j8) throws IOException {
        if (i8 == 21589) {
            if (j8 < 1) {
                throw new IOException("bad zip: extended timestamp extra too short");
            }
            byte b9 = interfaceC5924g.readByte();
            boolean z8 = (b9 & 1) == 1;
            boolean z9 = (b9 & 2) == 2;
            boolean z10 = (b9 & 4) == 4;
            long j9 = z8 ? 5L : 1L;
            if (z9) {
                j9 += 4;
            }
            if (z10) {
                j9 += 4;
            }
            if (j8 < j9) {
                throw new IOException("bad zip: extended timestamp extra too short");
            }
            if (z8) {
                c6214b.f27849n = Integer.valueOf(interfaceC5924g.mo29636G0());
            }
            if (z9) {
                c6214b2.f27849n = Integer.valueOf(interfaceC5924g.mo29636G0());
            }
            if (z10) {
                c6214b3.f27849n = Integer.valueOf(interfaceC5924g.mo29636G0());
            }
        }
        return C2267A.f9604a;
    }

    /* JADX INFO: renamed from: q */
    private static final C6033i m30504q(InterfaceC5924g interfaceC5924g, C6033i c6033i) throws IOException {
        interfaceC5924g.skip(12L);
        int iMo29636G0 = interfaceC5924g.mo29636G0();
        int iMo29636G1 = interfaceC5924g.mo29636G0();
        long jMo29641R0 = interfaceC5924g.mo29641R0();
        if (jMo29641R0 != interfaceC5924g.mo29641R0() || iMo29636G0 != 0 || iMo29636G1 != 0) {
            throw new IOException("unsupported zip: spanned");
        }
        interfaceC5924g.skip(8L);
        return new C6033i(jMo29641R0, interfaceC5924g.mo29641R0(), c6033i.m30460b());
    }

    /* JADX INFO: renamed from: r */
    public static final void m30505r(InterfaceC5924g interfaceC5924g) {
        AbstractC6232n.m31003e(interfaceC5924g, "<this>");
        m30502o(interfaceC5924g, null);
    }
}
