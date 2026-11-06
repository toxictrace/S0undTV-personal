package p381p;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: p.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C6839a implements Iterable {

    /* JADX INFO: renamed from: n */
    b f29752n;

    /* JADX INFO: renamed from: o */
    private b f29753o;

    /* JADX INFO: renamed from: p */
    private final WeakHashMap f29754p = new WeakHashMap();

    /* JADX INFO: renamed from: q */
    private int f29755q = 0;

    /* JADX INFO: renamed from: p.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a extends d {
        a(b bVar, b bVar2) {
            super(bVar, bVar2);
        }

        @Override // p381p.C6839a.d
        /* JADX INFO: renamed from: d */
        b mo32684d(b bVar) {
            return bVar.f29759q;
        }

        @Override // p381p.C6839a.d
        /* JADX INFO: renamed from: e */
        b mo32685e(b bVar) {
            return bVar.f29758p;
        }
    }

    /* JADX INFO: renamed from: p.a$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class b implements Map.Entry {

        /* JADX INFO: renamed from: n */
        final Object f29756n;

        /* JADX INFO: renamed from: o */
        final Object f29757o;

        /* JADX INFO: renamed from: p */
        b f29758p;

        /* JADX INFO: renamed from: q */
        b f29759q;

        b(Object obj, Object obj2) {
            this.f29756n = obj;
            this.f29757o = obj2;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f29756n.equals(bVar.f29756n) && this.f29757o.equals(bVar.f29757o);
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f29756n;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f29757o;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.f29756n.hashCode() ^ this.f29757o.hashCode();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.f29756n + "=" + this.f29757o;
        }
    }

    /* JADX INFO: renamed from: p.a$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public class c extends e implements Iterator {

        /* JADX INFO: renamed from: n */
        private b f29760n;

        /* JADX INFO: renamed from: o */
        private boolean f29761o = true;

        c() {
        }

        @Override // p381p.C6839a.e
        /* JADX INFO: renamed from: c */
        void mo32686c(b bVar) {
            b bVar2 = this.f29760n;
            if (bVar == bVar2) {
                b bVar3 = bVar2.f29759q;
                this.f29760n = bVar3;
                this.f29761o = bVar3 == null;
            }
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            if (this.f29761o) {
                this.f29761o = false;
                this.f29760n = C6839a.this.f29752n;
            } else {
                b bVar = this.f29760n;
                this.f29760n = bVar != null ? bVar.f29758p : null;
            }
            return this.f29760n;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f29761o) {
                return C6839a.this.f29752n != null;
            }
            b bVar = this.f29760n;
            return (bVar == null || bVar.f29758p == null) ? false : true;
        }
    }

    /* JADX INFO: renamed from: p.a$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static abstract class d extends e implements Iterator {

        /* JADX INFO: renamed from: n */
        b f29763n;

        /* JADX INFO: renamed from: o */
        b f29764o;

        d(b bVar, b bVar2) {
            this.f29763n = bVar2;
            this.f29764o = bVar;
        }

        /* JADX INFO: renamed from: g */
        private b m32688g() {
            b bVar = this.f29764o;
            b bVar2 = this.f29763n;
            if (bVar == bVar2 || bVar2 == null) {
                return null;
            }
            return mo32685e(bVar);
        }

        @Override // p381p.C6839a.e
        /* JADX INFO: renamed from: c */
        public void mo32686c(b bVar) {
            if (this.f29763n == bVar && bVar == this.f29764o) {
                this.f29764o = null;
                this.f29763n = null;
            }
            b bVar2 = this.f29763n;
            if (bVar2 == bVar) {
                this.f29763n = mo32684d(bVar2);
            }
            if (this.f29764o == bVar) {
                this.f29764o = m32688g();
            }
        }

        /* JADX INFO: renamed from: d */
        abstract b mo32684d(b bVar);

        /* JADX INFO: renamed from: e */
        abstract b mo32685e(b bVar);

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            b bVar = this.f29764o;
            this.f29764o = m32688g();
            return bVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f29764o != null;
        }
    }

    /* JADX INFO: renamed from: p.a$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class e {
        /* JADX INFO: renamed from: c */
        abstract void mo32686c(b bVar);
    }

    /* JADX INFO: renamed from: b */
    protected b m32679b(Object obj) {
        b bVar = this.f29752n;
        while (bVar != null && !bVar.f29756n.equals(obj)) {
            bVar = bVar.f29758p;
        }
        return bVar;
    }

    /* JADX INFO: renamed from: d */
    public c m32680d() {
        c cVar = new c();
        this.f29754p.put(cVar, Boolean.FALSE);
        return cVar;
    }

    /* JADX INFO: renamed from: e */
    b m32681e(Object obj, Object obj2) {
        b bVar = new b(obj, obj2);
        this.f29755q++;
        b bVar2 = this.f29753o;
        if (bVar2 == null) {
            this.f29752n = bVar;
            this.f29753o = bVar;
            return bVar;
        }
        bVar2.f29758p = bVar;
        bVar.f29759q = bVar2;
        this.f29753o = bVar;
        return bVar;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C6839a)) {
            return false;
        }
        C6839a c6839a = (C6839a) obj;
        if (size() != c6839a.size()) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = c6839a.iterator();
        while (it.hasNext() && it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object next = it2.next();
            if ((entry == null && next != null) || (entry != null && !entry.equals(next))) {
                return false;
            }
        }
        return (it.hasNext() || it2.hasNext()) ? false : true;
    }

    /* JADX INFO: renamed from: f */
    public Object m32682f(Object obj, Object obj2) {
        b bVarM32679b = m32679b(obj);
        if (bVarM32679b != null) {
            return bVarM32679b.f29757o;
        }
        m32681e(obj, obj2);
        return null;
    }

    public int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            iHashCode += ((Map.Entry) it.next()).hashCode();
        }
        return iHashCode;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        a aVar = new a(this.f29752n, this.f29753o);
        this.f29754p.put(aVar, Boolean.FALSE);
        return aVar;
    }

    /* JADX INFO: renamed from: l */
    public Object m32683l(Object obj) {
        b bVarM32679b = m32679b(obj);
        if (bVarM32679b == null) {
            return null;
        }
        this.f29755q--;
        if (!this.f29754p.isEmpty()) {
            Iterator it = this.f29754p.keySet().iterator();
            while (it.hasNext()) {
                ((e) it.next()).mo32686c(bVarM32679b);
            }
        }
        b bVar = bVarM32679b.f29759q;
        if (bVar != null) {
            bVar.f29758p = bVarM32679b.f29758p;
        } else {
            this.f29752n = bVarM32679b.f29758p;
        }
        b bVar2 = bVarM32679b.f29758p;
        if (bVar2 != null) {
            bVar2.f29759q = bVar;
        } else {
            this.f29753o = bVar;
        }
        bVarM32679b.f29758p = null;
        bVarM32679b.f29759q = null;
        return bVarM32679b.f29757o;
    }

    public int size() {
        return this.f29755q;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        Iterator it = iterator();
        while (it.hasNext()) {
            sb.append(((Map.Entry) it.next()).toString());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
