package p194V4;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: V4.q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC2628q {

    /* JADX INFO: renamed from: V4.q$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class b {

        /* JADX INFO: renamed from: a */
        private final C2614c f11108a;

        /* JADX INFO: renamed from: b */
        private final Set f11109b = new HashSet();

        /* JADX INFO: renamed from: c */
        private final Set f11110c = new HashSet();

        b(C2614c c2614c) {
            this.f11108a = c2614c;
        }

        /* JADX INFO: renamed from: a */
        void m12384a(b bVar) {
            this.f11109b.add(bVar);
        }

        /* JADX INFO: renamed from: b */
        void m12385b(b bVar) {
            this.f11110c.add(bVar);
        }

        /* JADX INFO: renamed from: c */
        C2614c m12386c() {
            return this.f11108a;
        }

        /* JADX INFO: renamed from: d */
        Set m12387d() {
            return this.f11109b;
        }

        /* JADX INFO: renamed from: e */
        boolean m12388e() {
            return this.f11109b.isEmpty();
        }

        /* JADX INFO: renamed from: f */
        boolean m12389f() {
            return this.f11110c.isEmpty();
        }

        /* JADX INFO: renamed from: g */
        void m12390g(b bVar) {
            this.f11110c.remove(bVar);
        }
    }

    /* JADX INFO: renamed from: V4.q$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class c {

        /* JADX INFO: renamed from: a */
        private final C2610F f11111a;

        /* JADX INFO: renamed from: b */
        private final boolean f11112b;

        public boolean equals(Object obj) {
            if (obj instanceof c) {
                c cVar = (c) obj;
                if (cVar.f11111a.equals(this.f11111a) && cVar.f11112b == this.f11112b) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return ((this.f11111a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.f11112b).hashCode();
        }

        private c(C2610F c2610f, boolean z8) {
            this.f11111a = c2610f;
            this.f11112b = z8;
        }
    }

    /* JADX INFO: renamed from: a */
    static void m12381a(List list) {
        Set<b> setM12383c = m12383c(list);
        Set setM12382b = m12382b(setM12383c);
        int i8 = 0;
        while (!setM12382b.isEmpty()) {
            b bVar = (b) setM12382b.iterator().next();
            setM12382b.remove(bVar);
            i8++;
            for (b bVar2 : bVar.m12387d()) {
                bVar2.m12390g(bVar);
                if (bVar2.m12389f()) {
                    setM12382b.add(bVar2);
                }
            }
        }
        if (i8 == list.size()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (b bVar3 : setM12383c) {
            if (!bVar3.m12389f() && !bVar3.m12388e()) {
                arrayList.add(bVar3.m12386c());
            }
        }
        throw new C2630s(arrayList);
    }

    /* JADX INFO: renamed from: b */
    private static Set m12382b(Set set) {
        HashSet hashSet = new HashSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            if (bVar.m12389f()) {
                hashSet.add(bVar);
            }
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: c */
    private static Set m12383c(List list) {
        Set<b> set;
        HashMap map = new HashMap(list.size());
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                Iterator it2 = map.values().iterator();
                while (it2.hasNext()) {
                    for (b bVar : (Set) it2.next()) {
                        for (C2629r c2629r : bVar.m12386c().m12332g()) {
                            if (c2629r.m12402e() && (set = (Set) map.get(new c(c2629r.m12400c(), c2629r.m12404g()))) != null) {
                                for (b bVar2 : set) {
                                    bVar.m12384a(bVar2);
                                    bVar2.m12385b(bVar);
                                }
                            }
                        }
                    }
                }
                HashSet hashSet = new HashSet();
                Iterator it3 = map.values().iterator();
                while (it3.hasNext()) {
                    hashSet.addAll((Set) it3.next());
                }
                return hashSet;
            }
            C2614c c2614c = (C2614c) it.next();
            b bVar3 = new b(c2614c);
            for (C2610F c2610f : c2614c.m12335j()) {
                c cVar = new c(c2610f, !c2614c.m12339p());
                if (!map.containsKey(cVar)) {
                    map.put(cVar, new HashSet());
                }
                Set set2 = (Set) map.get(cVar);
                if (!set2.isEmpty() && !cVar.f11112b) {
                    throw new IllegalArgumentException(String.format("Multiple components provide %s.", c2610f));
                }
                set2.add(bVar3);
            }
        }
    }
}
