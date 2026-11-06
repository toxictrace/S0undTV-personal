package p447w2;

import android.graphics.Rect;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p021C2.C0257h;
import p048F2.C0477e;
import p084J2.AbstractC1268g;
import p084J2.AbstractC1273l;
import p084J2.AbstractC1287z;
import p408s.C7169i;
import p408s.C7177q;

/* JADX INFO: renamed from: w2.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7698i {

    /* JADX INFO: renamed from: c */
    private Map f33043c;

    /* JADX INFO: renamed from: d */
    private Map f33044d;

    /* JADX INFO: renamed from: e */
    private float f33045e;

    /* JADX INFO: renamed from: f */
    private Map f33046f;

    /* JADX INFO: renamed from: g */
    private List f33047g;

    /* JADX INFO: renamed from: h */
    private C7177q f33048h;

    /* JADX INFO: renamed from: i */
    private C7169i f33049i;

    /* JADX INFO: renamed from: j */
    private List f33050j;

    /* JADX INFO: renamed from: k */
    private Rect f33051k;

    /* JADX INFO: renamed from: l */
    private float f33052l;

    /* JADX INFO: renamed from: m */
    private float f33053m;

    /* JADX INFO: renamed from: n */
    private float f33054n;

    /* JADX INFO: renamed from: o */
    private boolean f33055o;

    /* JADX INFO: renamed from: q */
    private int f33057q;

    /* JADX INFO: renamed from: r */
    private int f33058r;

    /* JADX INFO: renamed from: a */
    private final C7684B f33041a = new C7684B();

    /* JADX INFO: renamed from: b */
    private final HashSet f33042b = new HashSet();

    /* JADX INFO: renamed from: p */
    private int f33056p = 0;

    /* JADX INFO: renamed from: a */
    public void m35380a(String str) {
        AbstractC1268g.m5461c(str);
        this.f33042b.add(str);
    }

    /* JADX INFO: renamed from: b */
    public Rect m35381b() {
        return this.f33051k;
    }

    /* JADX INFO: renamed from: c */
    public C7177q m35382c() {
        return this.f33048h;
    }

    /* JADX INFO: renamed from: d */
    public float m35383d() {
        return (long) ((m35384e() / this.f33054n) * 1000.0f);
    }

    /* JADX INFO: renamed from: e */
    public float m35384e() {
        return this.f33053m - this.f33052l;
    }

    /* JADX INFO: renamed from: f */
    public float m35385f() {
        return this.f33053m;
    }

    /* JADX INFO: renamed from: g */
    public Map m35386g() {
        return this.f33046f;
    }

    /* JADX INFO: renamed from: h */
    public float m35387h(float f9) {
        return AbstractC1273l.m5499i(this.f33052l, this.f33053m, f9);
    }

    /* JADX INFO: renamed from: i */
    public float m35388i() {
        return this.f33054n;
    }

    /* JADX INFO: renamed from: j */
    public Map m35389j() {
        float fM5538e = AbstractC1287z.m5538e();
        if (fM5538e != this.f33045e) {
            for (Map.Entry entry : this.f33044d.entrySet()) {
                this.f33044d.put((String) entry.getKey(), ((C7711v) entry.getValue()).m35439a(this.f33045e / fM5538e));
            }
        }
        this.f33045e = fM5538e;
        return this.f33044d;
    }

    /* JADX INFO: renamed from: k */
    public List m35390k() {
        return this.f33050j;
    }

    /* JADX INFO: renamed from: l */
    public C0257h m35391l(String str) {
        int size = this.f33047g.size();
        for (int i8 = 0; i8 < size; i8++) {
            C0257h c0257h = (C0257h) this.f33047g.get(i8);
            if (c0257h.m1093a(str)) {
                return c0257h;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public int m35392m() {
        return this.f33056p;
    }

    /* JADX INFO: renamed from: n */
    public C7684B m35393n() {
        return this.f33041a;
    }

    /* JADX INFO: renamed from: o */
    public List m35394o(String str) {
        return (List) this.f33043c.get(str);
    }

    /* JADX INFO: renamed from: p */
    public float m35395p() {
        return this.f33052l;
    }

    /* JADX INFO: renamed from: q */
    public boolean m35396q() {
        return this.f33055o;
    }

    /* JADX INFO: renamed from: r */
    public void m35397r(int i8) {
        this.f33056p += i8;
    }

    /* JADX INFO: renamed from: s */
    public void m35398s(Rect rect, float f9, float f10, float f11, List list, C7169i c7169i, Map map, Map map2, float f12, C7177q c7177q, Map map3, List list2, int i8, int i9) {
        this.f33051k = rect;
        this.f33052l = f9;
        this.f33053m = f10;
        this.f33054n = f11;
        this.f33050j = list;
        this.f33049i = c7169i;
        this.f33043c = map;
        this.f33044d = map2;
        this.f33045e = f12;
        this.f33048h = c7177q;
        this.f33046f = map3;
        this.f33047g = list2;
        this.f33057q = i8;
        this.f33058r = i9;
    }

    /* JADX INFO: renamed from: t */
    public C0477e m35399t(long j8) {
        return (C0477e) this.f33049i.m33831e(j8);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("LottieComposition:\n");
        Iterator it = this.f33050j.iterator();
        while (it.hasNext()) {
            sb.append(((C0477e) it.next()).m2313z("\t"));
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: u */
    public void m35400u(boolean z8) {
        this.f33055o = z8;
    }

    /* JADX INFO: renamed from: v */
    public void m35401v(boolean z8) {
        this.f33041a.m35365b(z8);
    }
}
