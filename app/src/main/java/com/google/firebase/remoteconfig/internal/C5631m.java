package com.google.firebase.remoteconfig.internal;

import android.text.format.DateUtils;
import com.google.android.gms.common.util.InterfaceC4470e;
import com.google.firebase.installations.AbstractC5613g;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import p015B5.C0195i;
import p015B5.C0196j;
import p015B5.C0197k;
import p015B5.C0198l;
import p176T4.InterfaceC2457a;
import p386p4.AbstractC6895l;
import p386p4.AbstractC6898o;
import p386p4.InterfaceC6886c;
import p386p4.InterfaceC6894k;
import p432u5.InterfaceC7433b;
import p441v5.InterfaceC7497e;

/* JADX INFO: renamed from: com.google.firebase.remoteconfig.internal.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C5631m {

    /* JADX INFO: renamed from: j */
    public static final long f24380j = TimeUnit.HOURS.toSeconds(12);

    /* JADX INFO: renamed from: k */
    static final int[] f24381k = {2, 4, 8, 16, 32, 64, 128, 256};

    /* JADX INFO: renamed from: a */
    private final InterfaceC7497e f24382a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC7433b f24383b;

    /* JADX INFO: renamed from: c */
    private final Executor f24384c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC4470e f24385d;

    /* JADX INFO: renamed from: e */
    private final Random f24386e;

    /* JADX INFO: renamed from: f */
    private final C5624f f24387f;

    /* JADX INFO: renamed from: g */
    private final ConfigFetchHttpClient f24388g;

    /* JADX INFO: renamed from: h */
    private final C5638t f24389h;

    /* JADX INFO: renamed from: i */
    private final Map f24390i;

    /* JADX INFO: renamed from: com.google.firebase.remoteconfig.internal.m$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a {

        /* JADX INFO: renamed from: a */
        private final Date f24391a;

        /* JADX INFO: renamed from: b */
        private final int f24392b;

        /* JADX INFO: renamed from: c */
        private final C5625g f24393c;

        /* JADX INFO: renamed from: d */
        private final String f24394d;

        private a(Date date, int i8, C5625g c5625g, String str) {
            this.f24391a = date;
            this.f24392b = i8;
            this.f24393c = c5625g;
            this.f24394d = str;
        }

        /* JADX INFO: renamed from: a */
        public static a m28009a(Date date, C5625g c5625g) {
            return new a(date, 1, c5625g, null);
        }

        /* JADX INFO: renamed from: b */
        public static a m28010b(C5625g c5625g, String str) {
            return new a(c5625g.m27974h(), 0, c5625g, str);
        }

        /* JADX INFO: renamed from: c */
        public static a m28011c(Date date) {
            return new a(date, 2, null, null);
        }

        /* JADX INFO: renamed from: d */
        public C5625g m28012d() {
            return this.f24393c;
        }

        /* JADX INFO: renamed from: e */
        String m28013e() {
            return this.f24394d;
        }

        /* JADX INFO: renamed from: f */
        int m28014f() {
            return this.f24392b;
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.remoteconfig.internal.m$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum b {
        BASE("BASE"),
        REALTIME("REALTIME");


        /* JADX INFO: renamed from: n */
        private final String f24398n;

        b(String str) {
            this.f24398n = str;
        }

        /* JADX INFO: renamed from: f */
        String m28016f() {
            return this.f24398n;
        }
    }

    public C5631m(InterfaceC7497e interfaceC7497e, InterfaceC7433b interfaceC7433b, Executor executor, InterfaceC4470e interfaceC4470e, Random random, C5624f c5624f, ConfigFetchHttpClient configFetchHttpClient, C5638t c5638t, Map map) {
        this.f24382a = interfaceC7497e;
        this.f24383b = interfaceC7433b;
        this.f24384c = executor;
        this.f24385d = interfaceC4470e;
        this.f24386e = random;
        this.f24387f = c5624f;
        this.f24388g = configFetchHttpClient;
        this.f24389h = c5638t;
        this.f24390i = map;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ AbstractC6895l m27985a(C5631m c5631m, AbstractC6895l abstractC6895l, AbstractC6895l abstractC6895l2, Date date, Map map, AbstractC6895l abstractC6895l3) {
        c5631m.getClass();
        if (abstractC6895l.mo32770m()) {
            return !abstractC6895l2.mo32770m() ? AbstractC6898o.m32790d(new C0195i("Firebase Installations failed to get installation auth token for fetch.", abstractC6895l2.mo32766i())) : c5631m.m27994l((String) abstractC6895l.mo32767j(), ((AbstractC5613g) abstractC6895l2.mo32767j()).mo27838b(), date, map);
        }
        return AbstractC6898o.m32790d(new C0195i("Firebase Installations failed to get installation ID for fetch.", abstractC6895l.mo32766i()));
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ AbstractC6895l m27987c(C5631m c5631m, Date date, AbstractC6895l abstractC6895l) {
        c5631m.m28004x(abstractC6895l, date);
        return abstractC6895l;
    }

    /* JADX INFO: renamed from: f */
    private boolean m27990f(long j8, Date date) {
        Date dateM28060e = this.f24389h.m28060e();
        if (dateM28060e.equals(C5638t.f24447f)) {
            return false;
        }
        return date.before(new Date(dateM28060e.getTime() + TimeUnit.SECONDS.toMillis(j8)));
    }

    /* JADX INFO: renamed from: g */
    private C0198l m27991g(C0198l c0198l) throws C0195i {
        String str;
        int iM738a = c0198l.m738a();
        if (iM738a == 401) {
            str = "The request did not have the required credentials. Please make sure your google-services.json is valid.";
        } else if (iM738a == 403) {
            str = "The user is not authorized to access the project. Please make sure you are using the API key that corresponds to your Firebase project.";
        } else {
            if (iM738a == 429) {
                throw new C0195i("The throttled response from the server was not handled correctly by the FRC SDK.");
            }
            if (iM738a != 500) {
                switch (iM738a) {
                    case 502:
                    case 503:
                    case 504:
                        str = "The server is unavailable. Please try again later.";
                        break;
                    default:
                        str = "The server returned an unexpected error.";
                        break;
                }
            } else {
                str = "There was an internal server error.";
            }
        }
        return new C0198l(c0198l.m738a(), "Fetch failed: " + str, c0198l);
    }

    /* JADX INFO: renamed from: h */
    private String m27992h(long j8) {
        return String.format("Fetch is throttled. Please wait before calling fetch again: %s", DateUtils.formatElapsedTime(TimeUnit.MILLISECONDS.toSeconds(j8)));
    }

    /* JADX INFO: renamed from: k */
    private a m27993k(String str, String str2, Date date, Map map) throws C0196j {
        Date date2;
        try {
            date2 = date;
            try {
                a aVarFetch = this.f24388g.fetch(this.f24388g.m27940d(), str, str2, m27999s(), this.f24389h.m28059d(), map, m27997p(), date2, this.f24389h.m28057b());
                if (aVarFetch.m28012d() != null) {
                    this.f24389h.m28069n(aVarFetch.m28012d().m27977k());
                }
                if (aVarFetch.m28013e() != null) {
                    this.f24389h.m28068m(aVarFetch.m28013e());
                }
                this.f24389h.m28064i();
                return aVarFetch;
            } catch (C0198l e9) {
                e = e9;
                C0198l c0198l = e;
                C5638t.a aVarM28002v = m28002v(c0198l.m738a(), date2);
                if (m28001u(aVarM28002v, c0198l.m738a())) {
                    throw new C0197k(aVarM28002v.m28075a().getTime());
                }
                throw m27991g(c0198l);
            }
        } catch (C0198l e10) {
            e = e10;
            date2 = date;
        }
    }

    /* JADX INFO: renamed from: l */
    private AbstractC6895l m27994l(String str, String str2, Date date, Map map) {
        try {
            final a aVarM27993k = m27993k(str, str2, date, map);
            return aVarM27993k.m28014f() != 0 ? AbstractC6898o.m32791e(aVarM27993k) : this.f24387f.m27962i(aVarM27993k.m28012d()).mo32771n(this.f24384c, new InterfaceC6894k() { // from class: com.google.firebase.remoteconfig.internal.l
                @Override // p386p4.InterfaceC6894k
                /* JADX INFO: renamed from: a */
                public final AbstractC6895l mo735a(Object obj) {
                    return AbstractC6898o.m32791e(aVarM27993k);
                }
            });
        } catch (C0196j e9) {
            return AbstractC6898o.m32790d(e9);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public AbstractC6895l m27995m(AbstractC6895l abstractC6895l, long j8, final Map map) {
        final C5631m c5631m;
        AbstractC6895l abstractC6895lMo32765h;
        final Date date = new Date(this.f24385d.mo23442a());
        if (abstractC6895l.mo32770m() && m27990f(j8, date)) {
            return AbstractC6898o.m32791e(a.m28011c(date));
        }
        Date dateM27996o = m27996o(date);
        if (dateM27996o != null) {
            abstractC6895lMo32765h = AbstractC6898o.m32790d(new C0197k(m27992h(dateM27996o.getTime() - date.getTime()), dateM27996o.getTime()));
            c5631m = this;
        } else {
            final AbstractC6895l id = this.f24382a.getId();
            final AbstractC6895l abstractC6895lMo27871a = this.f24382a.mo27871a(false);
            c5631m = this;
            abstractC6895lMo32765h = AbstractC6898o.m32796j(id, abstractC6895lMo27871a).mo32765h(this.f24384c, new InterfaceC6886c() { // from class: com.google.firebase.remoteconfig.internal.j
                @Override // p386p4.InterfaceC6886c
                /* JADX INFO: renamed from: a */
                public final Object mo736a(AbstractC6895l abstractC6895l2) {
                    return C5631m.m27985a(this.f24372a, id, abstractC6895lMo27871a, date, map, abstractC6895l2);
                }
            });
        }
        return abstractC6895lMo32765h.mo32765h(c5631m.f24384c, new InterfaceC6886c() { // from class: com.google.firebase.remoteconfig.internal.k
            @Override // p386p4.InterfaceC6886c
            /* JADX INFO: renamed from: a */
            public final Object mo736a(AbstractC6895l abstractC6895l2) {
                return C5631m.m27987c(this.f24377a, date, abstractC6895l2);
            }
        });
    }

    /* JADX INFO: renamed from: o */
    private Date m27996o(Date date) {
        Date dateM28075a = this.f24389h.m28056a().m28075a();
        if (date.before(dateM28075a)) {
            return dateM28075a;
        }
        return null;
    }

    /* JADX INFO: renamed from: p */
    private Long m27997p() {
        InterfaceC2457a interfaceC2457a = (InterfaceC2457a) this.f24383b.get();
        if (interfaceC2457a == null) {
            return null;
        }
        return (Long) interfaceC2457a.mo11553b(true).get("_fot");
    }

    /* JADX INFO: renamed from: q */
    private long m27998q(int i8) {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        int[] iArr = f24381k;
        long millis = timeUnit.toMillis(iArr[Math.min(i8, iArr.length) - 1]);
        return (millis / 2) + ((long) this.f24386e.nextInt((int) millis));
    }

    /* JADX INFO: renamed from: s */
    private Map m27999s() {
        HashMap map = new HashMap();
        InterfaceC2457a interfaceC2457a = (InterfaceC2457a) this.f24383b.get();
        if (interfaceC2457a != null) {
            for (Map.Entry entry : interfaceC2457a.mo11553b(false).entrySet()) {
                map.put((String) entry.getKey(), entry.getValue().toString());
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: t */
    private boolean m28000t(int i8) {
        return i8 == 429 || i8 == 502 || i8 == 503 || i8 == 504;
    }

    /* JADX INFO: renamed from: u */
    private boolean m28001u(C5638t.a aVar, int i8) {
        return aVar.m28076b() > 1 || i8 == 429;
    }

    /* JADX INFO: renamed from: v */
    private C5638t.a m28002v(int i8, Date date) {
        if (m28000t(i8)) {
            m28003w(date);
        }
        return this.f24389h.m28056a();
    }

    /* JADX INFO: renamed from: w */
    private void m28003w(Date date) {
        int iM28076b = this.f24389h.m28056a().m28076b() + 1;
        this.f24389h.m28066k(iM28076b, new Date(date.getTime() + m27998q(iM28076b)));
    }

    /* JADX INFO: renamed from: x */
    private void m28004x(AbstractC6895l abstractC6895l, Date date) {
        if (abstractC6895l.mo32770m()) {
            this.f24389h.m28073r(date);
            return;
        }
        Exception excMo32766i = abstractC6895l.mo32766i();
        if (excMo32766i == null) {
            return;
        }
        if (excMo32766i instanceof C0197k) {
            this.f24389h.m28074s();
        } else {
            this.f24389h.m28072q();
        }
    }

    /* JADX INFO: renamed from: i */
    public AbstractC6895l m28005i() {
        return m28006j(this.f24389h.m28062g());
    }

    /* JADX INFO: renamed from: j */
    public AbstractC6895l m28006j(final long j8) {
        final HashMap map = new HashMap(this.f24390i);
        map.put("X-Firebase-RC-Fetch-Type", b.BASE.m28016f() + "/1");
        return this.f24387f.m27959e().mo32765h(this.f24384c, new InterfaceC6886c() { // from class: com.google.firebase.remoteconfig.internal.h
            @Override // p386p4.InterfaceC6886c
            /* JADX INFO: renamed from: a */
            public final Object mo736a(AbstractC6895l abstractC6895l) {
                return this.f24367a.m27995m(abstractC6895l, j8, map);
            }
        });
    }

    /* JADX INFO: renamed from: n */
    public AbstractC6895l m28007n(b bVar, int i8) {
        final HashMap map = new HashMap(this.f24390i);
        map.put("X-Firebase-RC-Fetch-Type", bVar.m28016f() + "/" + i8);
        return this.f24387f.m27959e().mo32765h(this.f24384c, new InterfaceC6886c() { // from class: com.google.firebase.remoteconfig.internal.i
            @Override // p386p4.InterfaceC6886c
            /* JADX INFO: renamed from: a */
            public final Object mo736a(AbstractC6895l abstractC6895l) {
                return this.f24370a.m27995m(abstractC6895l, 0L, map);
            }
        });
    }

    /* JADX INFO: renamed from: r */
    public long m28008r() {
        return this.f24389h.m28061f();
    }
}
