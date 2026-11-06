package p051F5;

import android.content.Context;
import android.os.Process;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p160R6.AbstractC2276h;
import p160R6.AbstractC2287s;
import p160R6.C2282n;
import p160R6.InterfaceC2275g;
import p169S6.AbstractC2345G;
import p295f7.InterfaceC6112a;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: F5.B */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0491B implements InterfaceC0540x {

    /* JADX INFO: renamed from: a */
    private final Context f2135a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC2275g f2136b;

    /* JADX INFO: renamed from: c */
    private final int f2137c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC2275g f2138d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC2275g f2139e;

    /* JADX INFO: renamed from: f */
    private boolean f2140f;

    public C0491B(Context context, final InterfaceC0516a0 interfaceC0516a0) {
        AbstractC6232n.m31003e(context, "appContext");
        AbstractC6232n.m31003e(interfaceC0516a0, "uuidGenerator");
        this.f2135a = context;
        this.f2136b = AbstractC2276h.m10687b(new InterfaceC6112a() { // from class: F5.y
            @Override // p295f7.InterfaceC6112a
            /* JADX INFO: renamed from: c */
            public final Object mo1354c() {
                return C0491B.m2454p(this.f2358n);
            }
        });
        this.f2137c = Process.myPid();
        this.f2138d = AbstractC2276h.m10687b(new InterfaceC6112a() { // from class: F5.z
            @Override // p295f7.InterfaceC6112a
            /* JADX INFO: renamed from: c */
            public final Object mo1354c() {
                return C0491B.m2455q(interfaceC0516a0);
            }
        });
        this.f2139e = AbstractC2276h.m10687b(new InterfaceC6112a() { // from class: F5.A
            @Override // p295f7.InterfaceC6112a
            /* JADX INFO: renamed from: c */
            public final Object mo1354c() {
                return C0491B.m2453o(this.f2134n);
            }
        });
    }

    /* JADX INFO: renamed from: j */
    private final List m2450j() {
        return C0494E.f2147a.m2472a(this.f2135a);
    }

    /* JADX INFO: renamed from: l */
    private final C0493D m2451l() {
        return (C0493D) this.f2139e.getValue();
    }

    /* JADX INFO: renamed from: n */
    private final boolean m2452n(C0493D c0493d, C0539w c0539w) {
        if (AbstractC6232n.m30999a(mo2458c(), c0493d.m2469c())) {
            return (c0493d.m2468b() == c0539w.m2611a() && AbstractC6232n.m30999a(m2463m(), c0539w.m2612b())) ? false : true;
        }
        return c0493d.m2468b() != c0539w.m2611a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final C0493D m2453o(C0491B c0491b) {
        return C0494E.f2147a.m2473b(c0491b.f2135a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final String m2454p(C0491B c0491b) {
        return c0491b.m2451l().m2469c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static final String m2455q(InterfaceC0516a0 interfaceC0516a0) {
        String string = interfaceC0516a0.next().toString();
        AbstractC6232n.m31002d(string, "toString(...)");
        return string;
    }

    @Override // p051F5.InterfaceC0540x
    /* JADX INFO: renamed from: a */
    public void mo2456a() {
        this.f2140f = true;
    }

    @Override // p051F5.InterfaceC0540x
    /* JADX INFO: renamed from: b */
    public boolean mo2457b(Map map) {
        AbstractC6232n.m31003e(map, "processDataMap");
        if (this.f2140f) {
            return false;
        }
        List<C0493D> listM2450j = m2450j();
        ArrayList arrayList = new ArrayList();
        for (C0493D c0493d : listM2450j) {
            C0539w c0539w = (C0539w) map.get(c0493d.m2469c());
            C2282n c2282n = c0539w != null ? new C2282n(c0493d, c0539w) : null;
            if (c2282n != null) {
                arrayList.add(c2282n);
            }
        }
        if (arrayList.isEmpty()) {
            return true;
        }
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            C2282n c2282n2 = (C2282n) obj;
            if (!m2452n((C0493D) c2282n2.m10689a(), (C0539w) c2282n2.m10690b())) {
                return false;
            }
        }
        return true;
    }

    @Override // p051F5.InterfaceC0540x
    /* JADX INFO: renamed from: c */
    public String mo2458c() {
        return (String) this.f2136b.getValue();
    }

    @Override // p051F5.InterfaceC0540x
    /* JADX INFO: renamed from: d */
    public boolean mo2459d(Map map) {
        AbstractC6232n.m31003e(map, "processDataMap");
        C0539w c0539w = (C0539w) map.get(mo2458c());
        return (c0539w != null && c0539w.m2611a() == m2462k() && AbstractC6232n.m30999a(c0539w.m2612b(), m2463m())) ? false : true;
    }

    @Override // p051F5.InterfaceC0540x
    /* JADX INFO: renamed from: e */
    public Map mo2460e() {
        return InterfaceC0540x.a.m2615a(this);
    }

    @Override // p051F5.InterfaceC0540x
    /* JADX INFO: renamed from: f */
    public Map mo2461f(Map map) {
        Map mapU;
        if (map != null && (mapU = AbstractC2345G.m10936u(map)) != null) {
            mapU.put(mo2458c(), new C0539w(Process.myPid(), m2463m()));
            Map mapS = AbstractC2345G.m10934s(mapU);
            if (mapS != null) {
                return mapS;
            }
        }
        return AbstractC2345G.m10921f(AbstractC2287s.m10704a(mo2458c(), new C0539w(Process.myPid(), m2463m())));
    }

    /* JADX INFO: renamed from: k */
    public int m2462k() {
        return this.f2137c;
    }

    /* JADX INFO: renamed from: m */
    public String m2463m() {
        return (String) this.f2138d.getValue();
    }
}
