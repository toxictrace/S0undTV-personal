package p462y;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: y.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7832f implements InterfaceC7830d {

    /* JADX INFO: renamed from: d */
    AbstractC7842p f34116d;

    /* JADX INFO: renamed from: f */
    int f34118f;

    /* JADX INFO: renamed from: g */
    public int f34119g;

    /* JADX INFO: renamed from: a */
    public InterfaceC7830d f34113a = null;

    /* JADX INFO: renamed from: b */
    public boolean f34114b = false;

    /* JADX INFO: renamed from: c */
    public boolean f34115c = false;

    /* JADX INFO: renamed from: e */
    a f34117e = a.UNKNOWN;

    /* JADX INFO: renamed from: h */
    int f34120h = 1;

    /* JADX INFO: renamed from: i */
    C7833g f34121i = null;

    /* JADX INFO: renamed from: j */
    public boolean f34122j = false;

    /* JADX INFO: renamed from: k */
    List f34123k = new ArrayList();

    /* JADX INFO: renamed from: l */
    List f34124l = new ArrayList();

    /* JADX INFO: renamed from: y.f$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    enum a {
        UNKNOWN,
        HORIZONTAL_DIMENSION,
        VERTICAL_DIMENSION,
        LEFT,
        RIGHT,
        TOP,
        BOTTOM,
        BASELINE
    }

    public C7832f(AbstractC7842p abstractC7842p) {
        this.f34116d = abstractC7842p;
    }

    @Override // p462y.InterfaceC7830d
    /* JADX INFO: renamed from: a */
    public void mo36530a(InterfaceC7830d interfaceC7830d) {
        Iterator it = this.f34124l.iterator();
        while (it.hasNext()) {
            if (!((C7832f) it.next()).f34122j) {
                return;
            }
        }
        this.f34115c = true;
        InterfaceC7830d interfaceC7830d2 = this.f34113a;
        if (interfaceC7830d2 != null) {
            interfaceC7830d2.mo36530a(this);
        }
        if (this.f34114b) {
            this.f34116d.mo36530a(this);
            return;
        }
        C7832f c7832f = null;
        int i8 = 0;
        for (C7832f c7832f2 : this.f34124l) {
            if (!(c7832f2 instanceof C7833g)) {
                i8++;
                c7832f = c7832f2;
            }
        }
        if (c7832f != null && i8 == 1 && c7832f.f34122j) {
            C7833g c7833g = this.f34121i;
            if (c7833g != null) {
                if (!c7833g.f34122j) {
                    return;
                } else {
                    this.f34118f = this.f34120h * c7833g.f34119g;
                }
            }
            mo36552d(c7832f.f34119g + this.f34118f);
        }
        InterfaceC7830d interfaceC7830d3 = this.f34113a;
        if (interfaceC7830d3 != null) {
            interfaceC7830d3.mo36530a(this);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m36550b(InterfaceC7830d interfaceC7830d) {
        this.f34123k.add(interfaceC7830d);
        if (this.f34122j) {
            interfaceC7830d.mo36530a(interfaceC7830d);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m36551c() {
        this.f34124l.clear();
        this.f34123k.clear();
        this.f34122j = false;
        this.f34119g = 0;
        this.f34115c = false;
        this.f34114b = false;
    }

    /* JADX INFO: renamed from: d */
    public void mo36552d(int i8) {
        if (this.f34122j) {
            return;
        }
        this.f34122j = true;
        this.f34119g = i8;
        for (InterfaceC7830d interfaceC7830d : this.f34123k) {
            interfaceC7830d.mo36530a(interfaceC7830d);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f34116d.f34166b.m35774t());
        sb.append(":");
        sb.append(this.f34117e);
        sb.append("(");
        sb.append(this.f34122j ? Integer.valueOf(this.f34119g) : "unresolved");
        sb.append(") <t=");
        sb.append(this.f34124l.size());
        sb.append(":d=");
        sb.append(this.f34123k.size());
        sb.append(">");
        return sb.toString();
    }
}
