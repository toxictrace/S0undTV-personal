package p210X2;

import com.bumptech.glide.C4431l;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import p126O.InterfaceC1767e;
import p156R2.C2256i;
import p366n3.AbstractC6725k;

/* JADX INFO: renamed from: X2.r */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2811r {

    /* JADX INFO: renamed from: e */
    private static final c f11804e = new c();

    /* JADX INFO: renamed from: f */
    private static final InterfaceC2807n f11805f = new a();

    /* JADX INFO: renamed from: a */
    private final List f11806a;

    /* JADX INFO: renamed from: b */
    private final c f11807b;

    /* JADX INFO: renamed from: c */
    private final Set f11808c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC1767e f11809d;

    /* JADX INFO: renamed from: X2.r$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class a implements InterfaceC2807n {
        a() {
        }

        @Override // p210X2.InterfaceC2807n
        /* JADX INFO: renamed from: a */
        public boolean mo13206a(Object obj) {
            return false;
        }

        @Override // p210X2.InterfaceC2807n
        /* JADX INFO: renamed from: b */
        public InterfaceC2807n.a mo13207b(Object obj, int i8, int i9, C2256i c2256i) {
            return null;
        }
    }

    /* JADX INFO: renamed from: X2.r$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class b {

        /* JADX INFO: renamed from: a */
        private final Class f11810a;

        /* JADX INFO: renamed from: b */
        final Class f11811b;

        /* JADX INFO: renamed from: c */
        final InterfaceC2808o f11812c;

        public b(Class cls, Class cls2, InterfaceC2808o interfaceC2808o) {
            this.f11810a = cls;
            this.f11811b = cls2;
            this.f11812c = interfaceC2808o;
        }

        /* JADX INFO: renamed from: a */
        public boolean m13287a(Class cls) {
            return this.f11810a.isAssignableFrom(cls);
        }

        /* JADX INFO: renamed from: b */
        public boolean m13288b(Class cls, Class cls2) {
            return m13287a(cls) && this.f11811b.isAssignableFrom(cls2);
        }
    }

    /* JADX INFO: renamed from: X2.r$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class c {
        c() {
        }

        /* JADX INFO: renamed from: a */
        public C2810q m13289a(List list, InterfaceC1767e interfaceC1767e) {
            return new C2810q(list, interfaceC1767e);
        }
    }

    public C2811r(InterfaceC1767e interfaceC1767e) {
        this(interfaceC1767e, f11804e);
    }

    /* JADX INFO: renamed from: a */
    private void m13279a(Class cls, Class cls2, InterfaceC2808o interfaceC2808o, boolean z8) {
        b bVar = new b(cls, cls2, interfaceC2808o);
        List list = this.f11806a;
        list.add(z8 ? list.size() : 0, bVar);
    }

    /* JADX INFO: renamed from: c */
    private InterfaceC2807n m13280c(b bVar) {
        return (InterfaceC2807n) AbstractC6725k.m32302e(bVar.f11812c.mo13211c(this));
    }

    /* JADX INFO: renamed from: f */
    private static InterfaceC2807n m13281f() {
        return f11805f;
    }

    /* JADX INFO: renamed from: b */
    synchronized void m13282b(Class cls, Class cls2, InterfaceC2808o interfaceC2808o) {
        m13279a(cls, cls2, interfaceC2808o, true);
    }

    /* JADX INFO: renamed from: d */
    public synchronized InterfaceC2807n m13283d(Class cls, Class cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            boolean z8 = false;
            for (b bVar : this.f11806a) {
                if (this.f11808c.contains(bVar)) {
                    z8 = true;
                } else if (bVar.m13288b(cls, cls2)) {
                    this.f11808c.add(bVar);
                    arrayList.add(m13280c(bVar));
                    this.f11808c.remove(bVar);
                }
            }
            if (arrayList.size() > 1) {
                return this.f11807b.m13289a(arrayList, this.f11809d);
            }
            if (arrayList.size() == 1) {
                return (InterfaceC2807n) arrayList.get(0);
            }
            if (!z8) {
                throw new C4431l.c(cls, cls2);
            }
            return m13281f();
        } catch (Throwable th) {
            this.f11808c.clear();
            throw th;
        }
    }

    /* JADX INFO: renamed from: e */
    synchronized List m13284e(Class cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (b bVar : this.f11806a) {
                if (!this.f11808c.contains(bVar) && bVar.m13287a(cls)) {
                    this.f11808c.add(bVar);
                    arrayList.add(m13280c(bVar));
                    this.f11808c.remove(bVar);
                }
            }
        } catch (Throwable th) {
            this.f11808c.clear();
            throw th;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    synchronized List m13285g(Class cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (b bVar : this.f11806a) {
            if (!arrayList.contains(bVar.f11811b) && bVar.m13287a(cls)) {
                arrayList.add(bVar.f11811b);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    synchronized void m13286h(Class cls, Class cls2, InterfaceC2808o interfaceC2808o) {
        m13279a(cls, cls2, interfaceC2808o, false);
    }

    C2811r(InterfaceC1767e interfaceC1767e, c cVar) {
        this.f11806a = new ArrayList();
        this.f11808c = new HashSet();
        this.f11809d = interfaceC1767e;
        this.f11807b = cVar;
    }
}
