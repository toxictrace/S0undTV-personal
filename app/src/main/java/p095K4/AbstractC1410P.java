package p095K4;

import p086J4.AbstractC1311k;

/* JADX INFO: renamed from: K4.P */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1410P {

    /* JADX INFO: renamed from: K4.P$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static abstract class a implements InterfaceC1409O.a {
        a() {
        }

        public boolean equals(Object obj) {
            if (obj instanceof InterfaceC1409O.a) {
                InterfaceC1409O.a aVar = (InterfaceC1409O.a) obj;
                if (getCount() == aVar.getCount() && AbstractC1311k.m5637a(mo6489a(), aVar.mo6489a())) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            Object objMo6489a = mo6489a();
            return (objMo6489a == null ? 0 : objMo6489a.hashCode()) ^ getCount();
        }

        public String toString() {
            String strValueOf = String.valueOf(mo6489a());
            int count = getCount();
            if (count == 1) {
                return strValueOf;
            }
            return strValueOf + " x " + count;
        }
    }

    /* JADX INFO: renamed from: a */
    static InterfaceC1409O m6490a(Iterable iterable) {
        return (InterfaceC1409O) iterable;
    }

    /* JADX INFO: renamed from: b */
    static boolean m6491b(InterfaceC1409O interfaceC1409O, Object obj) {
        if (obj == interfaceC1409O) {
            return true;
        }
        if (obj instanceof InterfaceC1409O) {
            InterfaceC1409O interfaceC1409O2 = (InterfaceC1409O) obj;
            if (interfaceC1409O.size() == interfaceC1409O2.size() && interfaceC1409O.entrySet().size() == interfaceC1409O2.entrySet().size()) {
                for (InterfaceC1409O.a aVar : interfaceC1409O2.entrySet()) {
                    if (interfaceC1409O.mo6488q(aVar.mo6489a()) != aVar.getCount()) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    static int m6492c(Iterable iterable) {
        if (iterable instanceof InterfaceC1409O) {
            return ((InterfaceC1409O) iterable).mo6487i().size();
        }
        return 11;
    }
}
