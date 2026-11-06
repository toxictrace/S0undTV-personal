package p025C6;

import android.content.Context;
import com.google.gson.C5654f;
import com.google.gson.C5675j;
import com.s0und.s0undtv.helpers.C5834f;
import java.util.ArrayList;
import java.util.List;
import org.joda.time.Period;
import org.joda.time.format.PeriodFormatter;
import org.joda.time.format.PeriodFormatterBuilder;
import p034D6.C0358h;
import p115M6.AbstractC1640c;
import p115M6.AbstractC1641d;
import p115M6.AbstractC1642e;
import p433u6.AbstractC7435b;

/* JADX INFO: renamed from: C6.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0271b {
    /* JADX INFO: renamed from: a */
    public static void m1159a(ArrayList arrayList, C0358h c0358h) {
        try {
            if (!AbstractC1640c.f7068R) {
                arrayList.add(c0358h);
                return;
            }
            if (arrayList != null && c0358h != null && !C5834f.m29344g(c0358h.m1531j()) && !C5834f.m29343f(c0358h.m1551t()) && !C5834f.m29345h(c0358h.m1482G())) {
                arrayList.add(c0358h);
            }
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }

    /* JADX INFO: renamed from: b */
    public static ArrayList m1160b(Context context, AbstractC1641d.n nVar, C5654f c5654f) {
        ArrayList arrayList = new ArrayList();
        for (int i8 = 0; i8 < c5654f.size(); i8++) {
            try {
                C0358h c0358hM1167i = m1167i(c5654f.m28181z(i8).m28183m(), nVar);
                if (!c0358hM1167i.m1531j().isEmpty()) {
                    m1159a(arrayList, c0358hM1167i);
                }
            } catch (Exception e9) {
                e9.printStackTrace();
            }
        }
        if (context != null) {
            AbstractC7435b.f32308a.m35043b(context, arrayList);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public static ArrayList m1161c(C5654f c5654f, AbstractC1641d.n nVar, String str) {
        ArrayList arrayList = new ArrayList();
        for (int i8 = 0; i8 < c5654f.size(); i8++) {
            try {
                C5675j c5675jM28183m = c5654f.m28181z(i8).m28183m();
                C0358h c0358h = new C0358h();
                c0358h.m1520d0(AbstractC1641d.b.CLIP);
                c0358h.m1522e0(nVar);
                c0358h.m1542o0("");
                c0358h.m1528h0(m1175q(c5675jM28183m, "id"));
                c0358h.m1552t0((int) m1174p(c5675jM28183m, "broadcaster_id"));
                c0358h.m1524f0(m1175q(c5675jM28183m, "broadcaster_name"));
                c0358h.m1526g0(m1175q(c5675jM28183m, "broadcaster_login"));
                c0358h.m1514a0(m1175q(c5675jM28183m, "video_id"));
                c0358h.m1530i0((int) m1174p(c5675jM28183m, "vod_offset"));
                c0358h.m1511Y(str);
                c0358h.m1479E0(m1175q(c5675jM28183m, "title"));
                c0358h.m1501P0((int) m1174p(c5675jM28183m, "view_count"));
                c0358h.m1495M0(m1175q(c5675jM28183m, "url"));
                c0358h.m1564z0(m1175q(c5675jM28183m, "created_at"));
                c0358h.m1516b0(m1175q(c5675jM28183m, "thumbnail_url"));
                c0358h.m1485H0(Math.round(m1173o(c5675jM28183m, "duration")));
                arrayList.add(c0358h);
            } catch (Exception e9) {
                e9.printStackTrace();
                AbstractC1642e.m7753b(e9);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public static String m1162d(C5675j c5675j) {
        try {
            return c5675j.m28319D("pagination").m28317B("cursor") == null ? "" : c5675j.m28319D("pagination").m28317B("cursor").mo28179r();
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
            return "";
        }
    }

    /* JADX INFO: renamed from: e */
    private static PeriodFormatter m1163e(String str) {
        PeriodFormatter formatter = new PeriodFormatterBuilder().appendHours().appendSeparator("h").appendMinutes().appendSeparator("m").appendSeconds().appendLiteral("s").toFormatter();
        PeriodFormatter formatter2 = new PeriodFormatterBuilder().appendMinutes().appendSeparator("m").appendSeconds().appendLiteral("s").toFormatter();
        PeriodFormatter formatter3 = new PeriodFormatterBuilder().appendSeconds().appendLiteral("s").toFormatter();
        if (str.contains("h") && str.contains("m") && str.contains("s")) {
            return formatter;
        }
        if (!str.contains("h") && str.contains("m") && str.contains("s")) {
            return formatter2;
        }
        if (str.contains("h") || str.contains("m") || !str.contains("s")) {
            return null;
        }
        return formatter3;
    }

    /* JADX INFO: renamed from: f */
    public static List m1164f(C5654f c5654f) {
        C5675j c5675jM28183m;
        ArrayList arrayList = new ArrayList();
        for (int i8 = 0; i8 < c5654f.size() && (c5675jM28183m = c5654f.m28181z(i8).m28183m()) != null; i8++) {
            C0358h c0358h = new C0358h();
            c0358h.m1522e0(AbstractC1641d.n.FOLLOWED_CHANNELS);
            c0358h.m1520d0(AbstractC1641d.b.CHANNEL);
            c0358h.m1542o0("");
            c0358h.m1497N0("0");
            c0358h.m1552t0(c5675jM28183m.m28317B("broadcaster_id").m28186v() ? -1 : c5675jM28183m.m28317B("broadcaster_id").mo28177f());
            c0358h.m1526g0(c5675jM28183m.m28317B("broadcaster_login").m28186v() ? "" : c5675jM28183m.m28317B("broadcaster_login").mo28179r());
            c0358h.m1524f0(c5675jM28183m.m28317B("broadcaster_name").m28186v() ? "" : c5675jM28183m.m28317B("broadcaster_name").mo28179r());
            c0358h.m1538m0(c5675jM28183m.m28317B("followed_at").m28186v() ? "" : c5675jM28183m.m28317B("followed_at").mo28179r());
            c0358h.m1516b0("");
            arrayList.add(c0358h);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    public static ArrayList m1165g(C5654f c5654f, AbstractC1641d.n nVar) {
        ArrayList arrayList = new ArrayList();
        for (int i8 = 0; i8 < c5654f.size(); i8++) {
            try {
                C5675j c5675jM28183m = c5654f.m28181z(i8).m28183m();
                if (c5675jM28183m != null) {
                    C0358h c0358h = new C0358h();
                    c0358h.m1522e0(nVar);
                    c0358h.m1520d0(AbstractC1641d.b.GAME);
                    c0358h.m1544p0(c5675jM28183m.m28317B("id").m28186v() ? -1L : c5675jM28183m.m28317B("id").mo28178o());
                    c0358h.m1479E0(c5675jM28183m.m28317B("name").m28186v() ? "" : c5675jM28183m.m28317B("name").mo28179r());
                    c0358h.m1518c0(c5675jM28183m.m28317B("box_art_url").m28186v() ? "" : c5675jM28183m.m28317B("box_art_url").mo28179r());
                    c0358h.m1542o0(c5675jM28183m.m28317B("name").m28186v() ? "" : c5675jM28183m.m28317B("name").mo28179r());
                    c0358h.m1475C0("");
                    c0358h.m1511Y("");
                    c0358h.m1556v0("");
                    c0358h.m1495M0("");
                    m1159a(arrayList, c0358h);
                }
            } catch (Exception e9) {
                e9.printStackTrace();
                AbstractC1642e.m7753b(e9);
                return arrayList;
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    public static ArrayList m1166h(C5654f c5654f, AbstractC1641d.n nVar) {
        String str = "game_name";
        String str2 = "is_live";
        ArrayList arrayList = new ArrayList();
        int i8 = 0;
        while (i8 < c5654f.size()) {
            try {
                C5675j c5675jM28183m = c5654f.m28181z(i8).m28183m();
                if (c5675jM28183m != null) {
                    C0358h c0358h = new C0358h();
                    if (nVar == AbstractC1641d.n.SEARCH_CHANNEL) {
                        c0358h.m1522e0(nVar);
                        c0358h.m1520d0(AbstractC1641d.b.CHANNEL);
                    }
                    c0358h.m1552t0(c5675jM28183m.m28317B("id").m28186v() ? 0 : c5675jM28183m.m28317B("id").mo28177f());
                    c0358h.m1479E0(c5675jM28183m.m28317B("title").m28186v() ? "" : c5675jM28183m.m28317B("title").mo28179r());
                    c0358h.m1524f0(c5675jM28183m.m28317B("display_name").m28186v() ? "" : c5675jM28183m.m28317B("display_name").mo28179r());
                    c0358h.m1526g0(c5675jM28183m.m28317B("broadcaster_login").m28186v() ? "" : c5675jM28183m.m28317B("broadcaster_login").mo28179r());
                    c0358h.m1560x0(c5675jM28183m.m28317B(str2).m28186v() ? false : c5675jM28183m.m28317B(str2).mo28174b());
                    c0358h.m1542o0(c5675jM28183m.m28317B(str).m28186v() ? "" : c5675jM28183m.m28317B(str).mo28179r());
                    c0358h.m1544p0((c5675jM28183m.m28317B("game_id").m28186v() || c5675jM28183m.m28317B("game_id").mo28179r().equals("")) ? -1L : c5675jM28183m.m28317B("game_id").mo28178o());
                    c0358h.m1475C0("rerun");
                    c0358h.m1511Y(c5675jM28183m.m28317B("thumbnail_url").m28186v() ? "" : c5675jM28183m.m28317B("thumbnail_url").mo28179r());
                    c0358h.m1516b0(c5675jM28183m.m28317B("thumbnail_url").m28186v() ? "" : c5675jM28183m.m28317B("thumbnail_url").mo28179r());
                    c0358h.m1556v0(c5675jM28183m.m28317B("broadcaster_language").m28186v() ? "" : c5675jM28183m.m28317B("broadcaster_language").mo28179r());
                    c0358h.m1495M0("");
                    m1159a(arrayList, c0358h);
                }
                i8++;
                str = str;
                str2 = str2;
            } catch (Exception e9) {
                e9.printStackTrace();
                AbstractC1642e.m7753b(e9);
                return arrayList;
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: i */
    public static C0358h m1167i(C5675j c5675j, AbstractC1641d.n nVar) {
        C0358h c0358h = new C0358h();
        c0358h.m1520d0(AbstractC1641d.b.STREAM);
        c0358h.m1522e0(nVar);
        c0358h.m1552t0(c5675j.m28317B("user_id").m28186v() ? 0 : c5675j.m28317B("user_id").mo28177f());
        c0358h.m1479E0(c5675j.m28317B("title").m28186v() ? "" : c5675j.m28317B("title").mo28179r());
        c0358h.m1526g0(c5675j.m28317B("user_login").m28186v() ? "" : c5675j.m28317B("user_login").mo28179r());
        c0358h.m1524f0(c5675j.m28317B("user_name").m28186v() ? "" : c5675j.m28317B("user_name").mo28179r());
        c0358h.m1542o0(c5675j.m28317B("game_name").m28186v() ? "" : c5675j.m28317B("game_name").mo28179r());
        c0358h.m1544p0((c5675j.m28317B("game_id").m28186v() || c5675j.m28317B("game_id").mo28179r().equals("")) ? -1L : c5675j.m28317B("game_id").mo28178o());
        c0358h.m1516b0(c5675j.m28317B("thumbnail_url").m28186v() ? "" : c5675j.m28317B("thumbnail_url").mo28179r());
        c0358h.m1497N0(c5675j.m28317B("viewer_count").m28186v() ? "" : c5675j.m28317B("viewer_count").mo28179r());
        c0358h.m1475C0(c5675j.m28317B("type").m28186v() ? "" : c5675j.m28317B("type").mo28179r());
        c0358h.m1556v0(c5675j.m28317B("language").m28186v() ? "" : c5675j.m28317B("language").mo28179r());
        c0358h.m1471A0(c5675j.m28317B("started_at").m28186v() ? "" : c5675j.m28317B("started_at").mo28179r());
        return c0358h;
    }

    /* JADX INFO: renamed from: j */
    public static C0358h m1168j(C5675j c5675j) {
        C5675j c5675jM28183m;
        String strMo28179r = "";
        C0358h c0358h = null;
        try {
            C5654f c5654fM28182l = c5675j.m28317B("data").m28182l();
            if (c5654fM28182l != null && c5654fM28182l.size() != 0 && (c5675jM28183m = c5654fM28182l.m28181z(0).m28183m()) != null) {
                C0358h c0358h2 = new C0358h();
                try {
                    c0358h2.m1522e0(AbstractC1641d.n.FOLLOWED_CHANNELS);
                    c0358h2.m1520d0(AbstractC1641d.b.CHANNEL);
                    c0358h2.m1542o0("");
                    c0358h2.m1497N0("0");
                    c0358h2.m1475C0("");
                    c0358h2.m1552t0(c5675jM28183m.m28317B("id").m28186v() ? -1 : c5675jM28183m.m28317B("id").mo28177f());
                    c0358h2.m1479E0("");
                    c0358h2.m1526g0(c5675jM28183m.m28317B("login").m28186v() ? "" : c5675jM28183m.m28317B("login").mo28179r());
                    c0358h2.m1524f0(c5675jM28183m.m28317B("display_name").m28186v() ? "" : c5675jM28183m.m28317B("display_name").mo28179r());
                    c0358h2.m1516b0(c5675jM28183m.m28317B("profile_image_url").m28186v() ? "" : c5675jM28183m.m28317B("profile_image_url").mo28179r());
                    c0358h2.m1540n0(-1);
                    c0358h2.m1556v0("");
                    c0358h2.m1534k0(c5675jM28183m.m28317B("description").m28186v() ? "" : c5675jM28183m.m28317B("description").mo28179r());
                    c0358h2.m1512Z("");
                    if (!c5675jM28183m.m28317B("profile_image_url").m28186v()) {
                        strMo28179r = c5675jM28183m.m28317B("profile_image_url").mo28179r();
                    }
                    c0358h2.m1511Y(strMo28179r);
                    return c0358h2;
                } catch (Exception e9) {
                    e = e9;
                    c0358h = c0358h2;
                    e.printStackTrace();
                    AbstractC1642e.m7753b(e);
                    return c0358h;
                }
            }
            return null;
        } catch (Exception e10) {
            e = e10;
        }
    }

    /* JADX INFO: renamed from: k */
    public static List m1169k(C5675j c5675j) {
        C5675j c5675jM28183m;
        ArrayList arrayList = new ArrayList();
        try {
            C5654f c5654fM28182l = c5675j.m28317B("data").m28182l();
            if (c5654fM28182l != null && c5654fM28182l.size() != 0) {
                for (int i8 = 0; i8 < c5654fM28182l.size() && (c5675jM28183m = c5654fM28182l.m28181z(i8).m28183m()) != null; i8++) {
                    C0358h c0358h = new C0358h();
                    c0358h.m1522e0(AbstractC1641d.n.FOLLOWED_CHANNELS);
                    c0358h.m1520d0(AbstractC1641d.b.CHANNEL);
                    c0358h.m1542o0("");
                    c0358h.m1497N0("0");
                    c0358h.m1475C0("");
                    c0358h.m1552t0(c5675jM28183m.m28317B("id").m28186v() ? -1 : c5675jM28183m.m28317B("id").mo28177f());
                    c0358h.m1479E0("");
                    c0358h.m1526g0(c5675jM28183m.m28317B("login").m28186v() ? "" : c5675jM28183m.m28317B("login").mo28179r());
                    c0358h.m1524f0(c5675jM28183m.m28317B("display_name").m28186v() ? "" : c5675jM28183m.m28317B("display_name").mo28179r());
                    c0358h.m1516b0(c5675jM28183m.m28317B("profile_image_url").m28186v() ? "" : c5675jM28183m.m28317B("profile_image_url").mo28179r());
                    c0358h.m1540n0(-1);
                    c0358h.m1556v0("");
                    c0358h.m1534k0(c5675jM28183m.m28317B("description").m28186v() ? "" : c5675jM28183m.m28317B("description").mo28179r());
                    c0358h.m1512Z("");
                    c0358h.m1511Y(c5675jM28183m.m28317B("profile_image_url").m28186v() ? "" : c5675jM28183m.m28317B("profile_image_url").mo28179r());
                    arrayList.add(c0358h);
                }
            }
            return arrayList;
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: l */
    private static int m1170l(String str) {
        try {
            PeriodFormatter periodFormatterM1163e = m1163e(str);
            if (periodFormatterM1163e == null) {
                return -1;
            }
            return Period.parse(str, periodFormatterM1163e).toStandardSeconds().getSeconds();
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
            return -1;
        }
    }

    /* JADX INFO: renamed from: m */
    public static ArrayList m1171m(C5654f c5654f, AbstractC1641d.n nVar, String str) {
        int i8;
        String str2 = "title";
        String str3 = "user_id";
        ArrayList arrayList = new ArrayList();
        arrayList.add("recorded");
        arrayList.add("recording");
        ArrayList arrayList2 = new ArrayList();
        int i9 = 0;
        while (i9 < c5654f.size()) {
            try {
                C5675j c5675jM28183m = c5654f.m28181z(i9).m28183m();
                C0358h c0358h = new C0358h();
                i8 = i9;
                try {
                    c0358h.m1520d0(AbstractC1641d.b.VOD);
                    try {
                        c0358h.m1522e0(nVar);
                        c0358h.m1542o0("");
                        try {
                            c0358h.m1552t0(c5675jM28183m.m28317B(str3).m28186v() ? 0 : c5675jM28183m.m28317B(str3).mo28177f());
                            c0358h.m1524f0(c5675jM28183m.m28317B("user_name").m28186v() ? "" : c5675jM28183m.m28317B("user_name").mo28179r());
                            c0358h.m1526g0(c5675jM28183m.m28317B("user_login").m28186v() ? "" : c5675jM28183m.m28317B("user_login").mo28179r());
                            try {
                                c0358h.m1511Y(str);
                                try {
                                    c0358h.m1479E0(c5675jM28183m.m28317B(str2).m28186v() ? "" : c5675jM28183m.m28317B(str2).mo28179r());
                                    c0358h.m1514a0(c5675jM28183m.m28317B("id").m28186v() ? "" : c5675jM28183m.m28317B("id").mo28179r());
                                    c0358h.m1501P0(c5675jM28183m.m28317B("view_count").m28186v() ? 0 : c5675jM28183m.m28317B("view_count").mo28177f());
                                    c0358h.m1495M0(c5675jM28183m.m28317B("url").m28186v() ? "" : c5675jM28183m.m28317B("url").mo28179r());
                                    c0358h.m1564z0(c5675jM28183m.m28317B("published_at").m28186v() ? "" : c5675jM28183m.m28317B("published_at").mo28179r());
                                    c0358h.m1483G0(c5675jM28183m.m28317B("thumbnail_url").m28186v() ? "" : c5675jM28183m.m28317B("thumbnail_url").mo28179r());
                                    String strMo28179r = c5675jM28183m.m28317B("duration").m28186v() ? "" : c5675jM28183m.m28317B("duration").mo28179r();
                                    if (!strMo28179r.isEmpty()) {
                                        c0358h.m1485H0(m1170l(strMo28179r));
                                    }
                                    arrayList2.add(c0358h);
                                } catch (Exception e9) {
                                    e = e9;
                                    e.printStackTrace();
                                    AbstractC1642e.m7753b(e);
                                }
                            } catch (Exception e10) {
                                e = e10;
                                str2 = str2;
                                e.printStackTrace();
                                AbstractC1642e.m7753b(e);
                                i9 = i8 + 1;
                                str3 = str3;
                                str2 = str2;
                            }
                        } catch (Exception e11) {
                            e = e11;
                        }
                    } catch (Exception e12) {
                        e = e12;
                        e.printStackTrace();
                        AbstractC1642e.m7753b(e);
                        i9 = i8 + 1;
                        str3 = str3;
                        str2 = str2;
                    }
                } catch (Exception e13) {
                    e = e13;
                }
            } catch (Exception e14) {
                e = e14;
                i8 = i9;
            }
            i9 = i8 + 1;
            str3 = str3;
            str2 = str2;
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: n */
    private static boolean m1172n(C5675j c5675j, String str) {
        return c5675j.m28321F(str) && !c5675j.m28317B(str).m28186v();
    }

    /* JADX INFO: renamed from: o */
    private static float m1173o(C5675j c5675j, String str) {
        if (m1172n(c5675j, str)) {
            return c5675j.m28317B(str).mo28176e();
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: p */
    private static long m1174p(C5675j c5675j, String str) {
        if (m1172n(c5675j, str)) {
            return c5675j.m28317B(str).mo28178o();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: q */
    private static String m1175q(C5675j c5675j, String str) {
        return m1172n(c5675j, str) ? c5675j.m28317B(str).mo28179r() : "";
    }
}
