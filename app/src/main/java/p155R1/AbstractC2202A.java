package p155R1;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p182U1.AbstractC2527b;
import p305g7.AbstractC6232n;
import p361m7.InterfaceC6677b;

/* JADX INFO: renamed from: R1.A */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract /* synthetic */ class AbstractC2202A {
    /* JADX INFO: renamed from: a */
    public static final void m10355a(AbstractC2246y abstractC2246y) {
        AbstractC6232n.m31003e(abstractC2246y, "<this>");
        if (abstractC2246y.m10590s().m10827b()) {
            throw new IllegalStateException("Database is closed");
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m10356b(AbstractC2246y abstractC2246y, C2226e c2226e) {
        AbstractC6232n.m31003e(abstractC2246y, "<this>");
        AbstractC6232n.m31003e(c2226e, "configuration");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Set setM10595x = abstractC2246y.m10595x();
        int size = c2226e.f9460r.size();
        boolean[] zArr = new boolean[size];
        Iterator it = setM10595x.iterator();
        while (true) {
            int i8 = -1;
            if (!it.hasNext()) {
                int size2 = c2226e.f9460r.size() - 1;
                if (size2 >= 0) {
                    while (true) {
                        int i9 = size2 - 1;
                        if (size2 >= size || !zArr[size2]) {
                            throw new IllegalArgumentException("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.");
                        }
                        if (i9 < 0) {
                            break;
                        } else {
                            size2 = i9;
                        }
                    }
                }
                for (AbstractC2527b abstractC2527b : abstractC2246y.m10583k(linkedHashMap)) {
                    if (!c2226e.f9446d.m10614c(abstractC2527b.f10789a, abstractC2527b.f10790b)) {
                        c2226e.f9446d.m10612a(abstractC2527b);
                    }
                }
                return;
            }
            InterfaceC6677b interfaceC6677b = (InterfaceC6677b) it.next();
            int size3 = c2226e.f9460r.size() - 1;
            if (size3 >= 0) {
                while (true) {
                    int i10 = size3 - 1;
                    if (interfaceC6677b.mo30988c(c2226e.f9460r.get(size3))) {
                        zArr[size3] = true;
                        i8 = size3;
                        break;
                    } else if (i10 < 0) {
                        break;
                    } else {
                        size3 = i10;
                    }
                }
            }
            if (i8 < 0) {
                throw new IllegalArgumentException(("A required auto migration spec (" + interfaceC6677b.mo30986a() + ") is missing in the database configuration.").toString());
            }
            linkedHashMap.put(interfaceC6677b, c2226e.f9460r.get(i8));
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m10357c(Set set, Set set2) {
        AbstractC6232n.m31003e(set, "migrationStartAndEndVersions");
        AbstractC6232n.m31003e(set2, "migrationsNotRequiredFrom");
        if (set.isEmpty()) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            if (set2.contains(Integer.valueOf(iIntValue))) {
                throw new IllegalArgumentException(("Inconsistency detected. A Migration was supplied to addMigration() that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(). Start version is: " + iIntValue).toString());
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m10358d(AbstractC2246y abstractC2246y, C2226e c2226e) {
        AbstractC6232n.m31003e(abstractC2246y, "<this>");
        AbstractC6232n.m31003e(c2226e, "configuration");
        Map mapM10560A = abstractC2246y.m10560A();
        boolean[] zArr = new boolean[c2226e.f9459q.size()];
        for (Map.Entry entry : mapM10560A.entrySet()) {
            InterfaceC6677b interfaceC6677b = (InterfaceC6677b) entry.getKey();
            for (InterfaceC6677b interfaceC6677b2 : (List) entry.getValue()) {
                int size = c2226e.f9459q.size() - 1;
                if (size < 0) {
                    size = -1;
                    break;
                }
                while (true) {
                    int i8 = size - 1;
                    if (interfaceC6677b2.mo30988c(c2226e.f9459q.get(size))) {
                        zArr[size] = true;
                        break;
                    } else {
                        if (i8 < 0) {
                            size = -1;
                            break;
                        }
                        size = i8;
                    }
                }
                if (size < 0) {
                    throw new IllegalArgumentException(("A required type converter (" + interfaceC6677b2.mo30986a() + ") for " + interfaceC6677b.mo30986a() + " is missing in the database configuration.").toString());
                }
                abstractC2246y.m10578f(interfaceC6677b2, c2226e.f9459q.get(size));
            }
        }
        int size2 = c2226e.f9459q.size() - 1;
        if (size2 < 0) {
            return;
        }
        while (true) {
            int i9 = size2 - 1;
            if (!zArr[size2]) {
                throw new IllegalArgumentException("Unexpected type converter " + c2226e.f9459q.get(size2) + ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.");
            }
            if (i9 < 0) {
                return;
            } else {
                size2 = i9;
            }
        }
    }
}
