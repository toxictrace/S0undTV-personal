package p095K4;

import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import p086J4.AbstractC1311k;
import p086J4.AbstractC1315o;
import p086J4.InterfaceC1306f;
import p086J4.InterfaceC1316p;

/* JADX INFO: renamed from: K4.F */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1400F {

    /* JADX INFO: renamed from: K4.F$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends AbstractC1422b {

        /* JADX INFO: renamed from: p */
        final /* synthetic */ Iterator f5825p;

        /* JADX INFO: renamed from: q */
        final /* synthetic */ InterfaceC1316p f5826q;

        a(Iterator it, InterfaceC1316p interfaceC1316p) {
            this.f5825p = it;
            this.f5826q = interfaceC1316p;
        }

        @Override // p095K4.AbstractC1422b
        /* JADX INFO: renamed from: c */
        protected Object mo6413c() {
            while (this.f5825p.hasNext()) {
                Object next = this.f5825p.next();
                if (this.f5826q.apply(next)) {
                    return next;
                }
            }
            return m6551d();
        }
    }

    /* JADX INFO: renamed from: K4.F$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b extends AbstractC1431f0 {

        /* JADX INFO: renamed from: o */
        final /* synthetic */ InterfaceC1306f f5827o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Iterator it, InterfaceC1306f interfaceC1306f) {
            super(it);
            this.f5827o = interfaceC1306f;
        }

        @Override // p095K4.AbstractC1431f0
        /* JADX INFO: renamed from: c */
        Object mo6414c(Object obj) {
            return this.f5827o.apply(obj);
        }
    }

    /* JADX INFO: renamed from: K4.F$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class c extends AbstractC1420a {

        /* JADX INFO: renamed from: q */
        static final AbstractC1437i0 f5828q = new c(new Object[0], 0);

        /* JADX INFO: renamed from: p */
        private final Object[] f5829p;

        c(Object[] objArr, int i8) {
            super(objArr.length, i8);
            this.f5829p = objArr;
        }

        @Override // p095K4.AbstractC1420a
        /* JADX INFO: renamed from: c */
        protected Object mo6415c(int i8) {
            return this.f5829p[i8];
        }
    }

    /* JADX INFO: renamed from: K4.F$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private enum d implements Iterator {
        INSTANCE;

        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public Object next() {
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            AbstractC1436i.m6619d(false);
        }
    }

    /* JADX INFO: renamed from: K4.F$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class e extends AbstractC1435h0 {

        /* JADX INFO: renamed from: n */
        private final Object f5832n;

        /* JADX INFO: renamed from: o */
        private boolean f5833o;

        e(Object obj) {
            this.f5832n = obj;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.f5833o;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.f5833o) {
                throw new NoSuchElementException();
            }
            this.f5833o = true;
            return this.f5832n;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m6393a(Collection collection, Iterator it) {
        AbstractC1315o.m5662p(collection);
        AbstractC1315o.m5662p(it);
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= collection.add(it.next());
        }
        return zAdd;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m6394b(Iterator it, InterfaceC1316p interfaceC1316p) {
        return m6407o(it, interfaceC1316p) != -1;
    }

    /* JADX INFO: renamed from: c */
    static void m6395c(Iterator it) {
        AbstractC1315o.m5662p(it);
        while (it.hasNext()) {
            it.next();
            it.remove();
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m6396d(Iterator it, Object obj) {
        if (obj == null) {
            while (it.hasNext()) {
                if (it.next() == null) {
                    return true;
                }
            }
            return false;
        }
        while (it.hasNext()) {
            if (obj.equals(it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m6397e(Iterator it, Iterator it2) {
        while (it.hasNext()) {
            if (!it2.hasNext() || !AbstractC1311k.m5637a(it.next(), it2.next())) {
                return false;
            }
        }
        return !it2.hasNext();
    }

    /* JADX INFO: renamed from: f */
    static AbstractC1435h0 m6398f() {
        return m6399g();
    }

    /* JADX INFO: renamed from: g */
    static AbstractC1437i0 m6399g() {
        return c.f5828q;
    }

    /* JADX INFO: renamed from: h */
    static Iterator m6400h() {
        return d.INSTANCE;
    }

    /* JADX INFO: renamed from: i */
    public static AbstractC1435h0 m6401i(Iterator it, InterfaceC1316p interfaceC1316p) {
        AbstractC1315o.m5662p(it);
        AbstractC1315o.m5662p(interfaceC1316p);
        return new a(it, interfaceC1316p);
    }

    /* JADX INFO: renamed from: j */
    public static Object m6402j(Iterator it, InterfaceC1316p interfaceC1316p) {
        AbstractC1315o.m5662p(it);
        AbstractC1315o.m5662p(interfaceC1316p);
        while (it.hasNext()) {
            Object next = it.next();
            if (interfaceC1316p.apply(next)) {
                return next;
            }
        }
        throw new NoSuchElementException();
    }

    /* JADX INFO: renamed from: k */
    public static Object m6403k(Iterator it) {
        Object next;
        do {
            next = it.next();
        } while (it.hasNext());
        return next;
    }

    /* JADX INFO: renamed from: l */
    public static Object m6404l(Iterator it, Object obj) {
        return it.hasNext() ? m6403k(it) : obj;
    }

    /* JADX INFO: renamed from: m */
    public static Object m6405m(Iterator it, Object obj) {
        return it.hasNext() ? it.next() : obj;
    }

    /* JADX INFO: renamed from: n */
    public static Object m6406n(Iterator it) {
        Object next = it.next();
        if (!it.hasNext()) {
            return next;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("expected one element but was: <");
        sb.append(next);
        for (int i8 = 0; i8 < 4 && it.hasNext(); i8++) {
            sb.append(", ");
            sb.append(it.next());
        }
        if (it.hasNext()) {
            sb.append(", ...");
        }
        sb.append('>');
        throw new IllegalArgumentException(sb.toString());
    }

    /* JADX INFO: renamed from: o */
    public static int m6407o(Iterator it, InterfaceC1316p interfaceC1316p) {
        AbstractC1315o.m5663q(interfaceC1316p, "predicate");
        int i8 = 0;
        while (it.hasNext()) {
            if (interfaceC1316p.apply(it.next())) {
                return i8;
            }
            i8++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: p */
    static Object m6408p(Iterator it) {
        if (!it.hasNext()) {
            return null;
        }
        Object next = it.next();
        it.remove();
        return next;
    }

    /* JADX INFO: renamed from: q */
    public static boolean m6409q(Iterator it, Collection collection) {
        AbstractC1315o.m5662p(collection);
        boolean z8 = false;
        while (it.hasNext()) {
            if (collection.contains(it.next())) {
                it.remove();
                z8 = true;
            }
        }
        return z8;
    }

    /* JADX INFO: renamed from: r */
    public static boolean m6410r(Iterator it, InterfaceC1316p interfaceC1316p) {
        AbstractC1315o.m5662p(interfaceC1316p);
        boolean z8 = false;
        while (it.hasNext()) {
            if (interfaceC1316p.apply(it.next())) {
                it.remove();
                z8 = true;
            }
        }
        return z8;
    }

    /* JADX INFO: renamed from: s */
    public static AbstractC1435h0 m6411s(Object obj) {
        return new e(obj);
    }

    /* JADX INFO: renamed from: t */
    public static Iterator m6412t(Iterator it, InterfaceC1306f interfaceC1306f) {
        AbstractC1315o.m5662p(interfaceC1306f);
        return new b(it, interfaceC1306f);
    }
}
