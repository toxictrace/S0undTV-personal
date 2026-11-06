package p210X2;

import com.bumptech.glide.C4431l;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p126O.InterfaceC1767e;

/* JADX INFO: renamed from: X2.p */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2809p {

    /* JADX INFO: renamed from: a */
    private final C2811r f11791a;

    /* JADX INFO: renamed from: b */
    private final a f11792b;

    /* JADX INFO: renamed from: X2.p$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class a {

        /* JADX INFO: renamed from: a */
        private final Map f11793a = new HashMap();

        /* JADX INFO: renamed from: X2.p$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        private static class C8069a {

            /* JADX INFO: renamed from: a */
            final List f11794a;

            public C8069a(List list) {
                this.f11794a = list;
            }
        }

        a() {
        }

        /* JADX INFO: renamed from: a */
        public void m13275a() {
            this.f11793a.clear();
        }

        /* JADX INFO: renamed from: b */
        public List m13276b(Class cls) {
            C8069a c8069a = (C8069a) this.f11793a.get(cls);
            if (c8069a == null) {
                return null;
            }
            return c8069a.f11794a;
        }

        /* JADX INFO: renamed from: c */
        public void m13277c(Class cls, List list) {
            if (((C8069a) this.f11793a.put(cls, new C8069a(list))) == null) {
                return;
            }
            throw new IllegalStateException("Already cached loaders for model: " + cls);
        }
    }

    public C2809p(InterfaceC1767e interfaceC1767e) {
        this(new C2811r(interfaceC1767e));
    }

    /* JADX INFO: renamed from: b */
    private static Class m13269b(Object obj) {
        return obj.getClass();
    }

    /* JADX INFO: renamed from: e */
    private synchronized List m13270e(Class cls) {
        List listM13276b;
        listM13276b = this.f11792b.m13276b(cls);
        if (listM13276b == null) {
            listM13276b = Collections.unmodifiableList(this.f11791a.m13284e(cls));
            this.f11792b.m13277c(cls, listM13276b);
        }
        return listM13276b;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m13271a(Class cls, Class cls2, InterfaceC2808o interfaceC2808o) {
        this.f11791a.m13282b(cls, cls2, interfaceC2808o);
        this.f11792b.m13275a();
    }

    /* JADX INFO: renamed from: c */
    public synchronized List m13272c(Class cls) {
        return this.f11791a.m13285g(cls);
    }

    /* JADX INFO: renamed from: d */
    public List m13273d(Object obj) {
        List listM13270e = m13270e(m13269b(obj));
        if (listM13270e.isEmpty()) {
            throw new C4431l.c(obj);
        }
        int size = listM13270e.size();
        List arrayList = Collections.EMPTY_LIST;
        boolean z8 = true;
        for (int i8 = 0; i8 < size; i8++) {
            InterfaceC2807n interfaceC2807n = (InterfaceC2807n) listM13270e.get(i8);
            if (interfaceC2807n.mo13206a(obj)) {
                if (z8) {
                    arrayList = new ArrayList(size - i8);
                    z8 = false;
                }
                arrayList.add(interfaceC2807n);
            }
        }
        if (arrayList.isEmpty()) {
            throw new C4431l.c(obj, listM13270e);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    public synchronized void m13274f(Class cls, Class cls2, InterfaceC2808o interfaceC2808o) {
        this.f11791a.m13286h(cls, cls2, interfaceC2808o);
        this.f11792b.m13275a();
    }

    private C2809p(C2811r c2811r) {
        this.f11792b = new a();
        this.f11791a = c2811r;
    }
}
