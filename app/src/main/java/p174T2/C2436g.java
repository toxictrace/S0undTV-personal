package p174T2;

import com.bumptech.glide.C4422f;
import com.bumptech.glide.EnumC4429j;
import com.bumptech.glide.load.data.InterfaceC4439e;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p156R2.C2256i;
import p156R2.InterfaceC2251d;
import p156R2.InterfaceC2253f;
import p156R2.InterfaceC2259l;
import p156R2.InterfaceC2260m;
import p183U2.InterfaceC2529b;
import p192V2.InterfaceC2594a;
import p210X2.InterfaceC2807n;
import p228Z2.C3058n;

/* JADX INFO: renamed from: T2.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C2436g {

    /* JADX INFO: renamed from: a */
    private final List f10185a = new ArrayList();

    /* JADX INFO: renamed from: b */
    private final List f10186b = new ArrayList();

    /* JADX INFO: renamed from: c */
    private C4422f f10187c;

    /* JADX INFO: renamed from: d */
    private Object f10188d;

    /* JADX INFO: renamed from: e */
    private int f10189e;

    /* JADX INFO: renamed from: f */
    private int f10190f;

    /* JADX INFO: renamed from: g */
    private Class f10191g;

    /* JADX INFO: renamed from: h */
    private RunnableC2439j.e f10192h;

    /* JADX INFO: renamed from: i */
    private C2256i f10193i;

    /* JADX INFO: renamed from: j */
    private Map f10194j;

    /* JADX INFO: renamed from: k */
    private Class f10195k;

    /* JADX INFO: renamed from: l */
    private boolean f10196l;

    /* JADX INFO: renamed from: m */
    private boolean f10197m;

    /* JADX INFO: renamed from: n */
    private InterfaceC2253f f10198n;

    /* JADX INFO: renamed from: o */
    private EnumC4429j f10199o;

    /* JADX INFO: renamed from: p */
    private AbstractC2441l f10200p;

    /* JADX INFO: renamed from: q */
    private boolean f10201q;

    /* JADX INFO: renamed from: r */
    private boolean f10202r;

    C2436g() {
    }

    /* JADX INFO: renamed from: a */
    void m11403a() {
        this.f10187c = null;
        this.f10188d = null;
        this.f10198n = null;
        this.f10191g = null;
        this.f10195k = null;
        this.f10193i = null;
        this.f10199o = null;
        this.f10194j = null;
        this.f10200p = null;
        this.f10185a.clear();
        this.f10196l = false;
        this.f10186b.clear();
        this.f10197m = false;
    }

    /* JADX INFO: renamed from: b */
    InterfaceC2529b m11404b() {
        return this.f10187c.m23192b();
    }

    /* JADX INFO: renamed from: c */
    List m11405c() {
        if (!this.f10197m) {
            this.f10197m = true;
            this.f10186b.clear();
            List listM11409g = m11409g();
            int size = listM11409g.size();
            for (int i8 = 0; i8 < size; i8++) {
                InterfaceC2807n.a aVar = (InterfaceC2807n.a) listM11409g.get(i8);
                if (!this.f10186b.contains(aVar.f11788a)) {
                    this.f10186b.add(aVar.f11788a);
                }
                for (int i9 = 0; i9 < aVar.f11789b.size(); i9++) {
                    if (!this.f10186b.contains(aVar.f11789b.get(i9))) {
                        this.f10186b.add((InterfaceC2253f) aVar.f11789b.get(i9));
                    }
                }
            }
        }
        return this.f10186b;
    }

    /* JADX INFO: renamed from: d */
    InterfaceC2594a m11406d() {
        return this.f10192h.mo11465a();
    }

    /* JADX INFO: renamed from: e */
    AbstractC2441l m11407e() {
        return this.f10200p;
    }

    /* JADX INFO: renamed from: f */
    int m11408f() {
        return this.f10190f;
    }

    /* JADX INFO: renamed from: g */
    List m11409g() {
        if (!this.f10196l) {
            this.f10196l = true;
            this.f10185a.clear();
            List listM23241i = this.f10187c.m23199i().m23241i(this.f10188d);
            int size = listM23241i.size();
            for (int i8 = 0; i8 < size; i8++) {
                InterfaceC2807n.a aVarMo13207b = ((InterfaceC2807n) listM23241i.get(i8)).mo13207b(this.f10188d, this.f10189e, this.f10190f, this.f10193i);
                if (aVarMo13207b != null) {
                    this.f10185a.add(aVarMo13207b);
                }
            }
        }
        return this.f10185a;
    }

    /* JADX INFO: renamed from: h */
    C2451v m11410h(Class cls) {
        return this.f10187c.m23199i().m23240h(cls, this.f10191g, this.f10195k);
    }

    /* JADX INFO: renamed from: i */
    Class m11411i() {
        return this.f10188d.getClass();
    }

    /* JADX INFO: renamed from: j */
    List m11412j(File file) {
        return this.f10187c.m23199i().m23241i(file);
    }

    /* JADX INFO: renamed from: k */
    C2256i m11413k() {
        return this.f10193i;
    }

    /* JADX INFO: renamed from: l */
    EnumC4429j m11414l() {
        return this.f10199o;
    }

    /* JADX INFO: renamed from: m */
    List m11415m() {
        return this.f10187c.m23199i().m23242j(this.f10188d.getClass(), this.f10191g, this.f10195k);
    }

    /* JADX INFO: renamed from: n */
    InterfaceC2259l m11416n(InterfaceC2453x interfaceC2453x) {
        return this.f10187c.m23199i().m23243k(interfaceC2453x);
    }

    /* JADX INFO: renamed from: o */
    InterfaceC4439e m11417o(Object obj) {
        return this.f10187c.m23199i().m23244l(obj);
    }

    /* JADX INFO: renamed from: p */
    InterfaceC2253f m11418p() {
        return this.f10198n;
    }

    /* JADX INFO: renamed from: q */
    InterfaceC2251d m11419q(Object obj) {
        return this.f10187c.m23199i().m23245m(obj);
    }

    /* JADX INFO: renamed from: r */
    Class m11420r() {
        return this.f10195k;
    }

    /* JADX INFO: renamed from: s */
    InterfaceC2260m m11421s(Class cls) {
        InterfaceC2260m interfaceC2260m = (InterfaceC2260m) this.f10194j.get(cls);
        if (interfaceC2260m == null) {
            for (Map.Entry entry : this.f10194j.entrySet()) {
                if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                    interfaceC2260m = (InterfaceC2260m) entry.getValue();
                    break;
                }
            }
        }
        if (interfaceC2260m != null) {
            return interfaceC2260m;
        }
        if (!this.f10194j.isEmpty() || !this.f10201q) {
            return C3058n.m14041c();
        }
        throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
    }

    /* JADX INFO: renamed from: t */
    int m11422t() {
        return this.f10189e;
    }

    /* JADX INFO: renamed from: u */
    boolean m11423u(Class cls) {
        return m11410h(cls) != null;
    }

    /* JADX INFO: renamed from: v */
    void m11424v(C4422f c4422f, Object obj, InterfaceC2253f interfaceC2253f, int i8, int i9, AbstractC2441l abstractC2441l, Class cls, Class cls2, EnumC4429j enumC4429j, C2256i c2256i, Map map, boolean z8, boolean z9, RunnableC2439j.e eVar) {
        this.f10187c = c4422f;
        this.f10188d = obj;
        this.f10198n = interfaceC2253f;
        this.f10189e = i8;
        this.f10190f = i9;
        this.f10200p = abstractC2441l;
        this.f10191g = cls;
        this.f10192h = eVar;
        this.f10195k = cls2;
        this.f10199o = enumC4429j;
        this.f10193i = c2256i;
        this.f10194j = map;
        this.f10201q = z8;
        this.f10202r = z9;
    }

    /* JADX INFO: renamed from: w */
    boolean m11425w(InterfaceC2453x interfaceC2453x) {
        return this.f10187c.m23199i().m23246n(interfaceC2453x);
    }

    /* JADX INFO: renamed from: x */
    boolean m11426x() {
        return this.f10202r;
    }

    /* JADX INFO: renamed from: y */
    boolean m11427y(InterfaceC2253f interfaceC2253f) {
        List listM11409g = m11409g();
        int size = listM11409g.size();
        for (int i8 = 0; i8 < size; i8++) {
            if (((InterfaceC2807n.a) listM11409g.get(i8)).f11788a.equals(interfaceC2253f)) {
                return true;
            }
        }
        return false;
    }
}
