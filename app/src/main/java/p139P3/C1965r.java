package p139P3;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import p058G3.C0702b;
import p076I3.AbstractC1122i;
import p076I3.AbstractC1129p;
import p076I3.C1121h;
import p085J3.AbstractC1293f;
import p085J3.AbstractC1294g;
import p085J3.InterfaceC1292e;
import p085J3.InterfaceC1300m;
import p103L3.C1542a;
import p103L3.C1544c;
import p112M3.AbstractC1604a;
import p148Q3.AbstractC2157k;
import p148Q3.InterfaceC2149c;
import p148Q3.InterfaceC2150d;
import p157R3.C2261a;
import p157R3.InterfaceC2262b;
import p166S3.InterfaceC2331a;

/* JADX INFO: renamed from: P3.r */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C1965r {

    /* JADX INFO: renamed from: a */
    private final Context f8381a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1292e f8382b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC2150d f8383c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC1971x f8384d;

    /* JADX INFO: renamed from: e */
    private final Executor f8385e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC2262b f8386f;

    /* JADX INFO: renamed from: g */
    private final InterfaceC2331a f8387g;

    /* JADX INFO: renamed from: h */
    private final InterfaceC2331a f8388h;

    /* JADX INFO: renamed from: i */
    private final InterfaceC2149c f8389i;

    public C1965r(Context context, InterfaceC1292e interfaceC1292e, InterfaceC2150d interfaceC2150d, InterfaceC1971x interfaceC1971x, Executor executor, InterfaceC2262b interfaceC2262b, InterfaceC2331a interfaceC2331a, InterfaceC2331a interfaceC2331a2, InterfaceC2149c interfaceC2149c) {
        this.f8381a = context;
        this.f8382b = interfaceC1292e;
        this.f8383c = interfaceC2150d;
        this.f8384d = interfaceC1971x;
        this.f8385e = executor;
        this.f8386f = interfaceC2262b;
        this.f8387g = interfaceC2331a;
        this.f8388h = interfaceC2331a2;
        this.f8389i = interfaceC2149c;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Object m9381b(C1965r c1965r, Iterable iterable, AbstractC1129p abstractC1129p, long j8) {
        c1965r.f8383c.mo10221T0(iterable);
        c1965r.f8383c.mo10233z(abstractC1129p, c1965r.f8387g.mo10864a() + j8);
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Object m9382c(C1965r c1965r) {
        c1965r.f8389i.mo10223b();
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ Object m9384e(C1965r c1965r, Iterable iterable) {
        c1965r.f8383c.mo10232u(iterable);
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ Object m9385f(C1965r c1965r, AbstractC1129p abstractC1129p, int i8) {
        c1965r.f8384d.mo9365a(abstractC1129p, i8 + 1);
        return null;
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ Object m9386g(C1965r c1965r, AbstractC1129p abstractC1129p, long j8) {
        c1965r.f8383c.mo10233z(abstractC1129p, c1965r.f8387g.mo10864a() + j8);
        return null;
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ Object m9387h(C1965r c1965r, Map map) {
        c1965r.getClass();
        for (Map.Entry entry : map.entrySet()) {
            c1965r.f8389i.mo10224c(((Integer) entry.getValue()).intValue(), C1544c.b.INVALID_PAYLOD, (String) entry.getKey());
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m9388i(final C1965r c1965r, final AbstractC1129p abstractC1129p, final int i8, Runnable runnable) {
        c1965r.getClass();
        try {
            InterfaceC2262b interfaceC2262b = c1965r.f8386f;
            final InterfaceC2150d interfaceC2150d = c1965r.f8383c;
            Objects.requireNonNull(interfaceC2150d);
            interfaceC2262b.mo10222a(new InterfaceC2262b.a() { // from class: P3.i
                @Override // p157R3.InterfaceC2262b.a
                /* JADX INFO: renamed from: f */
                public final Object mo8512f() {
                    return Integer.valueOf(interfaceC2150d.mo10231s());
                }
            });
            if (c1965r.m9390k()) {
                c1965r.m9391l(abstractC1129p, i8);
            } else {
                c1965r.f8386f.mo10222a(new InterfaceC2262b.a() { // from class: P3.j
                    @Override // p157R3.InterfaceC2262b.a
                    /* JADX INFO: renamed from: f */
                    public final Object mo8512f() {
                        return C1965r.m9385f(this.f8362a, abstractC1129p, i8);
                    }
                });
            }
        } catch (C2261a unused) {
            c1965r.f8384d.mo9365a(abstractC1129p, i8 + 1);
        } finally {
            runnable.run();
        }
    }

    /* JADX INFO: renamed from: j */
    public AbstractC1122i m9389j(InterfaceC1300m interfaceC1300m) {
        InterfaceC2262b interfaceC2262b = this.f8386f;
        final InterfaceC2149c interfaceC2149c = this.f8389i;
        Objects.requireNonNull(interfaceC2149c);
        return interfaceC1300m.mo5583b(AbstractC1122i.m5047a().mo5013i(this.f8387g.mo10864a()).mo5019o(this.f8388h.mo10864a()).mo5018n("GDT_CLIENT_METRICS").mo5012h(new C1121h(C0702b.m3170b("proto"), ((C1542a) interfaceC2262b.mo10222a(new InterfaceC2262b.a() { // from class: P3.h
            @Override // p157R3.InterfaceC2262b.a
            /* JADX INFO: renamed from: f */
            public final Object mo8512f() {
                return interfaceC2149c.mo10228k();
            }
        })).m7242f())).mo5008d());
    }

    /* JADX INFO: renamed from: k */
    boolean m9390k() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f8381a.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    /* JADX INFO: renamed from: l */
    public AbstractC1294g m9391l(final AbstractC1129p abstractC1129p, int i8) {
        AbstractC1294g abstractC1294gMo5582a;
        InterfaceC1300m interfaceC1300mMo5564a = this.f8382b.mo5564a(abstractC1129p.mo5031b());
        AbstractC1294g abstractC1294gM5568e = AbstractC1294g.m5568e(0L);
        final long j8 = 0;
        while (((Boolean) this.f8386f.mo10222a(new InterfaceC2262b.a() { // from class: P3.k
            @Override // p157R3.InterfaceC2262b.a
            /* JADX INFO: renamed from: f */
            public final Object mo8512f() {
                return Boolean.valueOf(this.f8365a.f8383c.mo10219R(abstractC1129p));
            }
        })).booleanValue()) {
            final Iterable iterable = (Iterable) this.f8386f.mo10222a(new InterfaceC2262b.a() { // from class: P3.l
                @Override // p157R3.InterfaceC2262b.a
                /* JADX INFO: renamed from: f */
                public final Object mo8512f() {
                    return this.f8367a.f8383c.mo10230p0(abstractC1129p);
                }
            });
            if (!iterable.iterator().hasNext()) {
                return abstractC1294gM5568e;
            }
            if (interfaceC1300mMo5564a == null) {
                AbstractC1604a.m7514b("Uploader", "Unknown backend for %s, deleting event batch for it...", abstractC1129p);
                abstractC1294gMo5582a = AbstractC1294g.m5566a();
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((AbstractC2157k) it.next()).mo10262b());
                }
                if (abstractC1129p.m5066e()) {
                    arrayList.add(m9389j(interfaceC1300mMo5564a));
                }
                abstractC1294gMo5582a = interfaceC1300mMo5564a.mo5582a(AbstractC1293f.m5565a().mo5556b(arrayList).mo5557c(abstractC1129p.mo5032c()).mo5555a());
            }
            abstractC1294gM5568e = abstractC1294gMo5582a;
            if (abstractC1294gM5568e.mo5559c() == AbstractC1294g.a.TRANSIENT_ERROR) {
                final AbstractC1129p abstractC1129p2 = abstractC1129p;
                this.f8386f.mo10222a(new InterfaceC2262b.a() { // from class: P3.m
                    @Override // p157R3.InterfaceC2262b.a
                    /* JADX INFO: renamed from: f */
                    public final Object mo8512f() {
                        return C1965r.m9381b(this.f8369a, iterable, abstractC1129p2, j8);
                    }
                });
                this.f8384d.mo9366b(abstractC1129p2, i8 + 1, true);
                return abstractC1294gM5568e;
            }
            AbstractC1129p abstractC1129p3 = abstractC1129p;
            this.f8386f.mo10222a(new InterfaceC2262b.a() { // from class: P3.n
                @Override // p157R3.InterfaceC2262b.a
                /* JADX INFO: renamed from: f */
                public final Object mo8512f() {
                    return C1965r.m9384e(this.f8373a, iterable);
                }
            });
            if (abstractC1294gM5568e.mo5559c() == AbstractC1294g.a.OK) {
                long jMax = Math.max(j8, abstractC1294gM5568e.mo5558b());
                if (abstractC1129p3.m5066e()) {
                    this.f8386f.mo10222a(new InterfaceC2262b.a() { // from class: P3.o
                        @Override // p157R3.InterfaceC2262b.a
                        /* JADX INFO: renamed from: f */
                        public final Object mo8512f() {
                            return C1965r.m9382c(this.f8375a);
                        }
                    });
                }
                j8 = jMax;
            } else if (abstractC1294gM5568e.mo5559c() == AbstractC1294g.a.INVALID_PAYLOAD) {
                final HashMap map = new HashMap();
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    String strMo5006n = ((AbstractC2157k) it2.next()).mo10262b().mo5006n();
                    if (map.containsKey(strMo5006n)) {
                        map.put(strMo5006n, Integer.valueOf(((Integer) map.get(strMo5006n)).intValue() + 1));
                    } else {
                        map.put(strMo5006n, 1);
                    }
                }
                this.f8386f.mo10222a(new InterfaceC2262b.a() { // from class: P3.p
                    @Override // p157R3.InterfaceC2262b.a
                    /* JADX INFO: renamed from: f */
                    public final Object mo8512f() {
                        return C1965r.m9387h(this.f8376a, map);
                    }
                });
            }
            abstractC1129p = abstractC1129p3;
        }
        final AbstractC1129p abstractC1129p4 = abstractC1129p;
        this.f8386f.mo10222a(new InterfaceC2262b.a() { // from class: P3.q
            @Override // p157R3.InterfaceC2262b.a
            /* JADX INFO: renamed from: f */
            public final Object mo8512f() {
                return C1965r.m9386g(this.f8378a, abstractC1129p4, j8);
            }
        });
        return abstractC1294gM5568e;
    }

    /* JADX INFO: renamed from: m */
    public void m9392m(final AbstractC1129p abstractC1129p, final int i8, final Runnable runnable) {
        this.f8385e.execute(new Runnable() { // from class: P3.g
            @Override // java.lang.Runnable
            public final void run() {
                C1965r.m9388i(this.f8356n, abstractC1129p, i8, runnable);
            }
        });
    }
}
