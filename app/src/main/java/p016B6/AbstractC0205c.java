package p016B6;

import com.google.gson.C5654f;
import com.google.gson.C5675j;
import com.s0und.s0undtv.helpers.AbstractC5833e;
import java.util.ArrayList;
import p034D6.C0358h;
import p034D6.C0363m;
import p115M6.AbstractC1641d;
import p115M6.AbstractC1642e;
import p160R6.C2282n;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: B6.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0205c {

    /* JADX INFO: renamed from: a */
    public static final a f654a = new a(null);

    /* JADX INFO: renamed from: B6.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C2282n m754a(C5675j c5675j) {
            String strMo28179r;
            String strMo28179r2;
            AbstractC6232n.m31003e(c5675j, "input");
            String str = "";
            try {
                C5675j c5675jM28183m = c5675j.m28317B("data").m28183m().m28317B("video").m28183m();
                if (c5675jM28183m != null) {
                    strMo28179r = c5675jM28183m.m28317B("broadcastType").mo28179r();
                    AbstractC6232n.m31002d(strMo28179r, "getAsString(...)");
                    try {
                        strMo28179r2 = c5675jM28183m.m28317B("animatedPreviewURL").mo28179r();
                        AbstractC6232n.m31002d(strMo28179r2, "getAsString(...)");
                    } catch (Exception e9) {
                        e = e9;
                        e.printStackTrace();
                        AbstractC1642e.m7753b(e);
                        strMo28179r2 = "";
                    }
                    str = strMo28179r;
                } else {
                    strMo28179r2 = "";
                }
            } catch (Exception e10) {
                e = e10;
                strMo28179r = "";
            }
            return new C2282n(str, strMo28179r2);
        }

        /* JADX INFO: renamed from: b */
        public final ArrayList m755b(C5654f c5654f) {
            AbstractC6232n.m31003e(c5654f, "json_input");
            ArrayList arrayList = new ArrayList();
            try {
                int size = c5654f.size();
                for (int i8 = 0; i8 < size; i8++) {
                    C5675j c5675jM28183m = c5654f.m28181z(i8).m28183m();
                    C0358h c0358h = new C0358h();
                    c0358h.m1522e0(AbstractC1641d.n.FOLLOWED_GAMES);
                    c0358h.m1520d0(AbstractC1641d.b.GAME);
                    c0358h.m1544p0(c5675jM28183m.m28317B("id").m28186v() ? 0L : c5675jM28183m.m28317B("id").mo28178o());
                    c0358h.m1479E0(c5675jM28183m.m28317B("displayName").m28186v() ? "" : c5675jM28183m.m28317B("displayName").mo28179r());
                    c0358h.m1518c0(c5675jM28183m.m28317B("boxArtURL").m28186v() ? "" : c5675jM28183m.m28317B("boxArtURL").mo28179r());
                    c0358h.m1497N0(c5675jM28183m.m28317B("viewersCount").m28186v() ? "0" : c5675jM28183m.m28317B("viewersCount").mo28179r());
                    c0358h.m1542o0(c5675jM28183m.m28317B("displayName").m28186v() ? "" : c5675jM28183m.m28317B("displayName").mo28179r());
                    c0358h.m1475C0("");
                    c0358h.m1511Y("");
                    c0358h.m1556v0("");
                    c0358h.m1495M0("");
                    if (c0358h.m1505S() > 0) {
                        AbstractC5833e.m29337a(arrayList, c0358h);
                    }
                }
                return arrayList;
            } catch (Exception e9) {
                e9.printStackTrace();
                return arrayList;
            }
        }

        /* JADX INFO: renamed from: c */
        public final C2282n m756c(C5654f c5654f) {
            String str;
            AbstractC6232n.m31003e(c5654f, "json_input");
            ArrayList arrayList = new ArrayList();
            String str2 = "";
            try {
                int size = c5654f.size();
                int i8 = 0;
                str = "";
                while (i8 < size) {
                    try {
                        C5675j c5675jM28183m = c5654f.m28181z(i8).m28183m();
                        C5675j c5675jM28183m2 = c5675jM28183m.m28317B("node").m28183m();
                        String strMo28179r = c5675jM28183m.m28317B("cursor").mo28179r();
                        AbstractC6232n.m31002d(strMo28179r, "getAsString(...)");
                        try {
                            C0358h c0358h = new C0358h();
                            c0358h.m1522e0(AbstractC1641d.n.TOP_GAMES);
                            c0358h.m1520d0(AbstractC1641d.b.GAME);
                            c0358h.m1544p0(c5675jM28183m2.m28317B("id").m28186v() ? 0L : c5675jM28183m2.m28317B("id").mo28178o());
                            c0358h.m1479E0(c5675jM28183m2.m28317B("displayName").m28186v() ? "" : c5675jM28183m2.m28317B("displayName").mo28179r());
                            c0358h.m1518c0(c5675jM28183m2.m28317B("boxArtURL").m28186v() ? "" : c5675jM28183m2.m28317B("boxArtURL").mo28179r());
                            c0358h.m1497N0(c5675jM28183m2.m28317B("viewersCount").m28186v() ? "0" : c5675jM28183m2.m28317B("viewersCount").mo28179r());
                            c0358h.m1542o0(c5675jM28183m2.m28317B("displayName").m28186v() ? "" : c5675jM28183m2.m28317B("displayName").mo28179r());
                            c0358h.m1475C0("");
                            c0358h.m1511Y("");
                            c0358h.m1556v0("");
                            c0358h.m1495M0("");
                            if (c0358h.m1505S() > 0) {
                                AbstractC5833e.m29337a(arrayList, c0358h);
                            }
                            i8++;
                            str = strMo28179r;
                        } catch (Exception e9) {
                            e = e9;
                            str2 = strMo28179r;
                            e.printStackTrace();
                            str = str2;
                            return new C2282n(arrayList, str);
                        }
                    } catch (Exception e10) {
                        e = e10;
                        str2 = str;
                    }
                }
            } catch (Exception e11) {
                e = e11;
            }
            return new C2282n(arrayList, str);
        }

        /* JADX INFO: renamed from: d */
        public final ArrayList m757d(C5675j c5675j) {
            AbstractC6232n.m31003e(c5675j, "input");
            ArrayList arrayList = new ArrayList();
            try {
                C5675j c5675jM28183m = c5675j.m28317B("data").m28183m().m28317B("video").m28183m();
                if (c5675jM28183m != null) {
                    C5654f c5654fM28182l = c5675jM28183m.m28317B("moments").m28183m().m28317B("edges").m28182l();
                    if (c5654fM28182l.size() != 0) {
                        int size = c5654fM28182l.size();
                        for (int i8 = 0; i8 < size; i8++) {
                            try {
                                C5675j c5675jM28183m2 = c5654fM28182l.m28181z(i8).m28183m().m28317B("node").m28183m();
                                String strMo28179r = c5675jM28183m2.m28317B("description").mo28179r();
                                long jMo28178o = c5675jM28183m2.m28317B("positionMilliseconds").mo28178o();
                                long jMo28178o2 = c5675jM28183m2.m28317B("durationMilliseconds").mo28178o();
                                String strMo28179r2 = c5675jM28183m2.m28317B("details").m28183m().m28317B("game").m28186v() ? "" : c5675jM28183m2.m28317B("details").m28183m().m28317B("game").m28183m().m28317B("boxArtURL").mo28179r();
                                AbstractC6232n.m31000b(strMo28179r2);
                                if (strMo28179r2.length() == 0) {
                                    strMo28179r2 = "https://static-cdn.jtvnw.net/ttv-static/404_boxart-285x380.jpg";
                                }
                                String str = strMo28179r2;
                                AbstractC6232n.m31000b(strMo28179r);
                                AbstractC6232n.m31000b(str);
                                arrayList.add(new C0363m(strMo28179r, jMo28178o, jMo28178o2, str));
                            } catch (Exception e9) {
                                e9.printStackTrace();
                            }
                        }
                    }
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            return arrayList;
        }

        private a() {
        }
    }
}
