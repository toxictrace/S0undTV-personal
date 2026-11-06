package p273d5;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;
import p118N0.AbstractC1725j;
import p221Y4.C2969g;
import p252b5.AbstractC4295j;
import p262c5.C4355i;
import p313h5.C6276g;

/* JADX INFO: renamed from: d5.p */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C5884p {

    /* JADX INFO: renamed from: a */
    private final C5875g f26356a;

    /* JADX INFO: renamed from: b */
    private final C4355i f26357b;

    /* JADX INFO: renamed from: c */
    private String f26358c;

    /* JADX INFO: renamed from: d */
    private final a f26359d = new a(false);

    /* JADX INFO: renamed from: e */
    private final a f26360e = new a(true);

    /* JADX INFO: renamed from: f */
    private final C5879k f26361f = new C5879k(128);

    /* JADX INFO: renamed from: g */
    private final AtomicMarkableReference f26362g = new AtomicMarkableReference(null, false);

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d5.p$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a {

        /* JADX INFO: renamed from: a */
        final AtomicMarkableReference f26363a;

        /* JADX INFO: renamed from: b */
        private final AtomicReference f26364b = new AtomicReference(null);

        /* JADX INFO: renamed from: c */
        private final boolean f26365c;

        public a(boolean z8) {
            this.f26365c = z8;
            this.f26363a = new AtomicMarkableReference(new C5873e(64, z8 ? 8192 : 1024), false);
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m29538a(a aVar) throws Throwable {
            aVar.f26364b.set(null);
            aVar.m29540d();
        }

        /* JADX INFO: renamed from: c */
        private void m29539c() {
            Runnable runnable = new Runnable() { // from class: d5.o
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    C5884p.a.m29538a(this.f26355n);
                }
            };
            if (AbstractC1725j.m8233a(this.f26364b, null, runnable)) {
                C5884p.this.f26357b.f20253b.m22777e(runnable);
            }
        }

        /* JADX INFO: renamed from: d */
        private void m29540d() throws Throwable {
            Map mapM29453a;
            synchronized (this) {
                try {
                    if (this.f26363a.isMarked()) {
                        mapM29453a = ((C5873e) this.f26363a.getReference()).m29453a();
                        AtomicMarkableReference atomicMarkableReference = this.f26363a;
                        atomicMarkableReference.set((C5873e) atomicMarkableReference.getReference(), false);
                    } else {
                        mapM29453a = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (mapM29453a != null) {
                C5884p.this.f26356a.m29480r(C5884p.this.f26358c, mapM29453a, this.f26365c);
            }
        }

        /* JADX INFO: renamed from: b */
        public Map m29541b() {
            return ((C5873e) this.f26363a.getReference()).m29453a();
        }

        /* JADX INFO: renamed from: e */
        public boolean m29542e(String str, String str2) {
            synchronized (this) {
                try {
                    if (!((C5873e) this.f26363a.getReference()).m29454d(str, str2)) {
                        return false;
                    }
                    AtomicMarkableReference atomicMarkableReference = this.f26363a;
                    atomicMarkableReference.set((C5873e) atomicMarkableReference.getReference(), true);
                    m29539c();
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public C5884p(String str, C6276g c6276g, C4355i c4355i) {
        this.f26358c = str;
        this.f26356a = new C5875g(c6276g);
        this.f26357b = c4355i;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m29522c(C5884p c5884p, String str, Map map, List list) throws Throwable {
        if (c5884p.m29532j() != null) {
            c5884p.f26356a.m29482t(str, c5884p.m29532j());
        }
        if (!map.isEmpty()) {
            c5884p.f26356a.m29479q(str, map);
        }
        if (list.isEmpty()) {
            return;
        }
        c5884p.f26356a.m29481s(str, list);
    }

    /* JADX INFO: renamed from: k */
    public static C5884p m29526k(String str, C6276g c6276g, C4355i c4355i) {
        C5875g c5875g = new C5875g(c6276g);
        C5884p c5884p = new C5884p(str, c6276g, c4355i);
        ((C5873e) c5884p.f26359d.f26363a.getReference()).m29455e(c5875g.m29476i(str, false));
        ((C5873e) c5884p.f26360e.f26363a.getReference()).m29455e(c5875g.m29476i(str, true));
        c5884p.f26362g.set(c5875g.m29478k(str), false);
        c5884p.f26361f.m29519c(c5875g.m29477j(str));
        return c5884p;
    }

    /* JADX INFO: renamed from: l */
    public static String m29527l(String str, C6276g c6276g) {
        return new C5875g(c6276g).m29478k(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public void m29528m() throws Throwable {
        boolean z8;
        String strM29532j;
        synchronized (this.f26362g) {
            try {
                z8 = false;
                if (this.f26362g.isMarked()) {
                    strM29532j = m29532j();
                    this.f26362g.set(strM29532j, false);
                    z8 = true;
                } else {
                    strM29532j = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z8) {
            this.f26356a.m29482t(this.f26358c, strM29532j);
        }
    }

    /* JADX INFO: renamed from: g */
    public Map m29529g(Map map) {
        if (map.isEmpty()) {
            return this.f26359d.m29541b();
        }
        HashMap map2 = new HashMap(this.f26359d.m29541b());
        int i8 = 0;
        for (Map.Entry entry : map.entrySet()) {
            String strM29452c = C5873e.m29452c((String) entry.getKey(), 1024);
            if (map2.size() < 64 || map2.containsKey(strM29452c)) {
                map2.put(strM29452c, C5873e.m29452c((String) entry.getValue(), 1024));
            } else {
                i8++;
            }
        }
        if (i8 > 0) {
            C2969g.m13753f().m13762k("Ignored " + i8 + " keys when adding event specific keys. Maximum allowable: 1024");
        }
        return Collections.unmodifiableMap(map2);
    }

    /* JADX INFO: renamed from: h */
    public Map m29530h() {
        return this.f26360e.m29541b();
    }

    /* JADX INFO: renamed from: i */
    public List m29531i() {
        return this.f26361f.m29517a();
    }

    /* JADX INFO: renamed from: j */
    public String m29532j() {
        return (String) this.f26362g.getReference();
    }

    /* JADX INFO: renamed from: n */
    public boolean m29533n(String str, String str2) {
        return this.f26359d.m29542e(str, str2);
    }

    /* JADX INFO: renamed from: o */
    public boolean m29534o(String str, String str2) {
        return this.f26360e.m29542e(str, str2);
    }

    /* JADX INFO: renamed from: p */
    public void m29535p(final String str) {
        synchronized (this.f26358c) {
            this.f26358c = str;
            final Map mapM29541b = this.f26359d.m29541b();
            final List listM29518b = this.f26361f.m29518b();
            this.f26357b.f20253b.m22777e(new Runnable() { // from class: d5.l
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    C5884p.m29522c(this.f26348n, str, mapM29541b, listM29518b);
                }
            });
        }
    }

    /* JADX INFO: renamed from: q */
    public void m29536q(String str) {
        String strM29452c = C5873e.m29452c(str, 1024);
        synchronized (this.f26362g) {
            try {
                if (AbstractC4295j.m22535z(strM29452c, (String) this.f26362g.getReference())) {
                    return;
                }
                this.f26362g.set(strM29452c, true);
                this.f26357b.f20253b.m22777e(new Runnable() { // from class: d5.m
                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        this.f26352n.m29528m();
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public boolean m29537r(List list) {
        synchronized (this.f26361f) {
            try {
                if (!this.f26361f.m29519c(list)) {
                    return false;
                }
                final List listM29518b = this.f26361f.m29518b();
                this.f26357b.f20253b.m22777e(new Runnable() { // from class: d5.n
                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        C5884p c5884p = this.f26353n;
                        c5884p.f26356a.m29481s(c5884p.f26358c, listM29518b);
                    }
                });
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
