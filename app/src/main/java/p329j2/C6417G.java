package p329j2;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p160R6.C2267A;
import p295f7.InterfaceC6112a;
import p320i2.AbstractC6299D;
import p320i2.AbstractC6308M;
import p320i2.AbstractC6311P;
import p320i2.AbstractC6340v;
import p320i2.EnumC6328j;
import p320i2.InterfaceC6344z;
import p411s2.AbstractC7209e;

/* JADX INFO: renamed from: j2.G */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C6417G extends AbstractC6308M {

    /* JADX INFO: renamed from: j */
    private static final String f28374j = AbstractC6340v.m31331i("WorkContinuationImpl");

    /* JADX INFO: renamed from: a */
    private final C6428S f28375a;

    /* JADX INFO: renamed from: b */
    private final String f28376b;

    /* JADX INFO: renamed from: c */
    private final EnumC6328j f28377c;

    /* JADX INFO: renamed from: d */
    private final List f28378d;

    /* JADX INFO: renamed from: e */
    private final List f28379e;

    /* JADX INFO: renamed from: f */
    private final List f28380f;

    /* JADX INFO: renamed from: g */
    private final List f28381g;

    /* JADX INFO: renamed from: h */
    private boolean f28382h;

    /* JADX INFO: renamed from: i */
    private InterfaceC6344z f28383i;

    public C6417G(C6428S c6428s, List list) {
        this(c6428s, null, EnumC6328j.KEEP, list, null);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ C2267A m31532a(C6417G c6417g) {
        c6417g.getClass();
        AbstractC7209e.m33980b(c6417g);
        return C2267A.f9604a;
    }

    /* JADX INFO: renamed from: j */
    private static boolean m31533j(C6417G c6417g, Set set) {
        set.addAll(c6417g.m31537d());
        Set setM31534m = m31534m(c6417g);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (setM31534m.contains((String) it.next())) {
                return true;
            }
        }
        List listM31539f = c6417g.m31539f();
        if (listM31539f != null && !listM31539f.isEmpty()) {
            Iterator it2 = listM31539f.iterator();
            while (it2.hasNext()) {
                if (m31533j((C6417G) it2.next(), set)) {
                    return true;
                }
            }
        }
        set.removeAll(c6417g.m31537d());
        return false;
    }

    /* JADX INFO: renamed from: m */
    public static Set m31534m(C6417G c6417g) {
        HashSet hashSet = new HashSet();
        List listM31539f = c6417g.m31539f();
        if (listM31539f != null && !listM31539f.isEmpty()) {
            Iterator it = listM31539f.iterator();
            while (it.hasNext()) {
                hashSet.addAll(((C6417G) it.next()).m31537d());
            }
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: b */
    public InterfaceC6344z m31535b() {
        if (this.f28382h) {
            AbstractC6340v.m31329e().mo31339k(f28374j, "Already enqueued work ids (" + TextUtils.join(", ", this.f28379e) + ")");
        } else {
            this.f28383i = AbstractC6299D.m31220c(this.f28375a.m31570j().m22020n(), "EnqueueRunnable_" + m31536c().name(), this.f28375a.m31576r().mo34563c(), new InterfaceC6112a() { // from class: j2.F
                @Override // p295f7.InterfaceC6112a
                /* JADX INFO: renamed from: c */
                public final Object mo1354c() {
                    return C6417G.m31532a(this.f28373n);
                }
            });
        }
        return this.f28383i;
    }

    /* JADX INFO: renamed from: c */
    public EnumC6328j m31536c() {
        return this.f28377c;
    }

    /* JADX INFO: renamed from: d */
    public List m31537d() {
        return this.f28379e;
    }

    /* JADX INFO: renamed from: e */
    public String m31538e() {
        return this.f28376b;
    }

    /* JADX INFO: renamed from: f */
    public List m31539f() {
        return this.f28381g;
    }

    /* JADX INFO: renamed from: g */
    public List m31540g() {
        return this.f28378d;
    }

    /* JADX INFO: renamed from: h */
    public C6428S m31541h() {
        return this.f28375a;
    }

    /* JADX INFO: renamed from: i */
    public boolean m31542i() {
        return m31533j(this, new HashSet());
    }

    /* JADX INFO: renamed from: k */
    public boolean m31543k() {
        return this.f28382h;
    }

    /* JADX INFO: renamed from: l */
    public void m31544l() {
        this.f28382h = true;
    }

    public C6417G(C6428S c6428s, String str, EnumC6328j enumC6328j, List list) {
        this(c6428s, str, enumC6328j, list, null);
    }

    public C6417G(C6428S c6428s, String str, EnumC6328j enumC6328j, List list, List list2) {
        this.f28375a = c6428s;
        this.f28376b = str;
        this.f28377c = enumC6328j;
        this.f28378d = list;
        this.f28381g = list2;
        this.f28379e = new ArrayList(list.size());
        this.f28380f = new ArrayList();
        if (list2 != null) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                this.f28380f.addAll(((C6417G) it.next()).f28380f);
            }
        }
        for (int i8 = 0; i8 < list.size(); i8++) {
            if (enumC6328j == EnumC6328j.REPLACE && ((AbstractC6311P) list.get(i8)).m31249d().m33559g() != Long.MAX_VALUE) {
                throw new IllegalArgumentException("Next Schedule Time Override must be used with ExistingPeriodicWorkPolicyUPDATE (preferably) or KEEP");
            }
            String strM31247b = ((AbstractC6311P) list.get(i8)).m31247b();
            this.f28379e.add(strM31247b);
            this.f28380f.add(strM31247b);
        }
    }
}
