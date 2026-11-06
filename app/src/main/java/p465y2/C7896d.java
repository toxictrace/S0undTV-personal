package p465y2;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.C4414o;
import java.util.ArrayList;
import java.util.List;
import p021C2.C0254e;
import p021C2.InterfaceC0255f;
import p030D2.C0321n;
import p039E2.C0391q;
import p039E2.InterfaceC0377c;
import p048F2.AbstractC0474b;
import p084J2.C1265d;
import p084J2.C1285x;
import p093K2.C1389c;
import p447w2.C7698i;
import p474z2.AbstractC7977a;
import p474z2.C7995s;

/* JADX INFO: renamed from: y2.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7896d implements InterfaceC7897e, InterfaceC7905m, AbstractC7977a.b, InterfaceC0255f {

    /* JADX INFO: renamed from: a */
    private final C1285x.b f35031a;

    /* JADX INFO: renamed from: b */
    private final RectF f35032b;

    /* JADX INFO: renamed from: c */
    private final C1285x f35033c;

    /* JADX INFO: renamed from: d */
    private final Matrix f35034d;

    /* JADX INFO: renamed from: e */
    private final Path f35035e;

    /* JADX INFO: renamed from: f */
    private final RectF f35036f;

    /* JADX INFO: renamed from: g */
    private final String f35037g;

    /* JADX INFO: renamed from: h */
    private final boolean f35038h;

    /* JADX INFO: renamed from: i */
    private final List f35039i;

    /* JADX INFO: renamed from: j */
    private final C4414o f35040j;

    /* JADX INFO: renamed from: k */
    private List f35041k;

    /* JADX INFO: renamed from: l */
    private C7995s f35042l;

    public C7896d(C4414o c4414o, AbstractC0474b abstractC0474b, C0391q c0391q, C7698i c7698i) {
        this(c4414o, abstractC0474b, c0391q.m1754c(), c0391q.m1755d(), m37161g(c4414o, c7698i, abstractC0474b, c0391q.m1753b()), m37162k(c0391q.m1753b()));
    }

    /* JADX INFO: renamed from: g */
    private static List m37161g(C4414o c4414o, C7698i c7698i, AbstractC0474b abstractC0474b, List list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i8 = 0; i8 < list.size(); i8++) {
            InterfaceC7895c interfaceC7895cMo1306a = ((InterfaceC0377c) list.get(i8)).mo1306a(c4414o, c7698i, abstractC0474b);
            if (interfaceC7895cMo1306a != null) {
                arrayList.add(interfaceC7895cMo1306a);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: k */
    static C0321n m37162k(List list) {
        for (int i8 = 0; i8 < list.size(); i8++) {
            InterfaceC0377c interfaceC0377c = (InterfaceC0377c) list.get(i8);
            if (interfaceC0377c instanceof C0321n) {
                return (C0321n) interfaceC0377c;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: o */
    private boolean m37163o() {
        int i8 = 0;
        for (int i9 = 0; i9 < this.f35039i.size(); i9++) {
            if ((this.f35039i.get(i9) instanceof InterfaceC7897e) && (i8 = i8 + 1) >= 2) {
                return true;
            }
        }
        return false;
    }

    @Override // p474z2.AbstractC7977a.b
    /* JADX INFO: renamed from: a */
    public void mo2248a() {
        this.f35040j.invalidateSelf();
    }

    @Override // p465y2.InterfaceC7895c
    /* JADX INFO: renamed from: c */
    public void mo2277c(List list, List list2) {
        ArrayList arrayList = new ArrayList(list.size() + this.f35039i.size());
        arrayList.addAll(list);
        for (int size = this.f35039i.size() - 1; size >= 0; size--) {
            InterfaceC7895c interfaceC7895c = (InterfaceC7895c) this.f35039i.get(size);
            interfaceC7895c.mo2277c(arrayList, this.f35039i.subList(0, size));
            arrayList.add(interfaceC7895c);
        }
    }

    @Override // p465y2.InterfaceC7897e
    /* JADX INFO: renamed from: d */
    public void mo2278d(Canvas canvas, Matrix matrix, int i8, C1265d c1265d) {
        if (this.f35038h) {
            return;
        }
        this.f35034d.set(matrix);
        C7995s c7995s = this.f35042l;
        if (c7995s != null) {
            this.f35034d.preConcat(c7995s.m37487i());
            i8 = (int) (((((this.f35042l.m37489k() == null ? 100 : ((Integer) this.f35042l.m37489k().mo37430h()).intValue()) / 100.0f) * i8) / 255.0f) * 255.0f);
        }
        boolean z8 = (this.f35040j.m23116d0() && m37163o() && i8 != 255) || (c1265d != null && this.f35040j.m23117e0() && m37163o());
        int i9 = z8 ? 255 : i8;
        if (z8) {
            this.f35032b.set(0.0f, 0.0f, 0.0f, 0.0f);
            mo2279f(this.f35032b, matrix, true);
            C1285x.b bVar = this.f35031a;
            bVar.f5111a = i8;
            if (c1265d != null) {
                c1265d.m5440a(bVar);
                c1265d = null;
            } else {
                bVar.f5114d = null;
            }
            canvas = this.f35033c.m5522j(canvas, this.f35032b, this.f35031a);
        } else if (c1265d != null) {
            C1265d c1265d2 = new C1265d(c1265d);
            c1265d2.m5448i(i9);
            c1265d = c1265d2;
        }
        for (int size = this.f35039i.size() - 1; size >= 0; size--) {
            Object obj = this.f35039i.get(size);
            if (obj instanceof InterfaceC7897e) {
                ((InterfaceC7897e) obj).mo2278d(canvas, this.f35034d, i9, c1265d);
            }
        }
        if (z8) {
            this.f35033c.m5520e();
        }
    }

    @Override // p021C2.InterfaceC0255f
    /* JADX INFO: renamed from: e */
    public void mo1088e(C0254e c0254e, int i8, List list, C0254e c0254e2) {
        if (c0254e.m1085g(getName(), i8) || "__container".equals(getName())) {
            if (!"__container".equals(getName())) {
                c0254e2 = c0254e2.m1081a(getName());
                if (c0254e.m1082c(getName(), i8)) {
                    list.add(c0254e2.m1087i(this));
                }
            }
            if (c0254e.m1086h(getName(), i8)) {
                int iM1084e = i8 + c0254e.m1084e(getName(), i8);
                for (int i9 = 0; i9 < this.f35039i.size(); i9++) {
                    InterfaceC7895c interfaceC7895c = (InterfaceC7895c) this.f35039i.get(i9);
                    if (interfaceC7895c instanceof InterfaceC0255f) {
                        ((InterfaceC0255f) interfaceC7895c).mo1088e(c0254e, iM1084e, list, c0254e2);
                    }
                }
            }
        }
    }

    @Override // p465y2.InterfaceC7897e
    /* JADX INFO: renamed from: f */
    public void mo2279f(RectF rectF, Matrix matrix, boolean z8) {
        this.f35034d.set(matrix);
        C7995s c7995s = this.f35042l;
        if (c7995s != null) {
            this.f35034d.preConcat(c7995s.m37487i());
        }
        this.f35036f.set(0.0f, 0.0f, 0.0f, 0.0f);
        for (int size = this.f35039i.size() - 1; size >= 0; size--) {
            InterfaceC7895c interfaceC7895c = (InterfaceC7895c) this.f35039i.get(size);
            if (interfaceC7895c instanceof InterfaceC7897e) {
                ((InterfaceC7897e) interfaceC7895c).mo2279f(this.f35036f, this.f35034d, z8);
                rectF.union(this.f35036f);
            }
        }
    }

    @Override // p465y2.InterfaceC7895c
    public String getName() {
        return this.f35037g;
    }

    @Override // p465y2.InterfaceC7905m
    /* JADX INFO: renamed from: i */
    public Path mo37164i() {
        this.f35034d.reset();
        C7995s c7995s = this.f35042l;
        if (c7995s != null) {
            this.f35034d.set(c7995s.m37487i());
        }
        this.f35035e.reset();
        if (this.f35038h) {
            return this.f35035e;
        }
        for (int size = this.f35039i.size() - 1; size >= 0; size--) {
            InterfaceC7895c interfaceC7895c = (InterfaceC7895c) this.f35039i.get(size);
            if (interfaceC7895c instanceof InterfaceC7905m) {
                this.f35035e.addPath(((InterfaceC7905m) interfaceC7895c).mo37164i(), this.f35034d);
            }
        }
        return this.f35035e;
    }

    @Override // p021C2.InterfaceC0255f
    /* JADX INFO: renamed from: j */
    public void mo1089j(Object obj, C1389c c1389c) {
        C7995s c7995s = this.f35042l;
        if (c7995s != null) {
            c7995s.m37485f(obj, c1389c);
        }
    }

    /* JADX INFO: renamed from: l */
    public List m37165l() {
        return this.f35039i;
    }

    /* JADX INFO: renamed from: m */
    List m37166m() {
        if (this.f35041k == null) {
            this.f35041k = new ArrayList();
            for (int i8 = 0; i8 < this.f35039i.size(); i8++) {
                InterfaceC7895c interfaceC7895c = (InterfaceC7895c) this.f35039i.get(i8);
                if (interfaceC7895c instanceof InterfaceC7905m) {
                    this.f35041k.add((InterfaceC7905m) interfaceC7895c);
                }
            }
        }
        return this.f35041k;
    }

    /* JADX INFO: renamed from: n */
    Matrix m37167n() {
        C7995s c7995s = this.f35042l;
        if (c7995s != null) {
            return c7995s.m37487i();
        }
        this.f35034d.reset();
        return this.f35034d;
    }

    C7896d(C4414o c4414o, AbstractC0474b abstractC0474b, String str, boolean z8, List list, C0321n c0321n) {
        this.f35031a = new C1285x.b();
        this.f35032b = new RectF();
        this.f35033c = new C1285x();
        this.f35034d = new Matrix();
        this.f35035e = new Path();
        this.f35036f = new RectF();
        this.f35037g = str;
        this.f35040j = c4414o;
        this.f35038h = z8;
        this.f35039i = list;
        if (c0321n != null) {
            C7995s c7995sM1307b = c0321n.m1307b();
            this.f35042l = c7995sM1307b;
            c7995sM1307b.m37483d(abstractC0474b);
            this.f35042l.m37484e(this);
        }
        ArrayList arrayList = new ArrayList();
        for (int size = list.size() - 1; size >= 0; size--) {
            InterfaceC7895c interfaceC7895c = (InterfaceC7895c) list.get(size);
            if (interfaceC7895c instanceof InterfaceC7902j) {
                arrayList.add((InterfaceC7902j) interfaceC7895c);
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            ((InterfaceC7902j) arrayList.get(size2)).mo37177g(list.listIterator(list.size()));
        }
    }
}
