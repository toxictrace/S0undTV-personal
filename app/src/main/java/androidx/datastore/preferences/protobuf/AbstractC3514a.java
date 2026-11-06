package androidx.datastore.preferences.protobuf;

import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3514a implements InterfaceC3498J {
    protected int memoizedHashCode = 0;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class a implements InterfaceC3498J.a {
        /* JADX INFO: renamed from: e */
        protected static void m16196e(Iterable iterable, List list) {
            AbstractC3546u.m16794a(iterable);
            m16197g(iterable, list);
        }

        /* JADX INFO: renamed from: g */
        private static void m16197g(Iterable iterable, List list) {
            if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
                ((ArrayList) list).ensureCapacity(list.size() + ((Collection) iterable).size());
            }
            int size = list.size();
            for (Object obj : iterable) {
                if (obj == null) {
                    String str = "Element at index " + (list.size() - size) + " is null.";
                    for (int size2 = list.size() - 1; size2 >= size; size2--) {
                        list.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                list.add(obj);
            }
        }

        /* JADX INFO: renamed from: h */
        protected static C3523e0 m16198h(InterfaceC3498J interfaceC3498J) {
            return new C3523e0(interfaceC3498J);
        }
    }

    /* JADX INFO: renamed from: e */
    protected static void m16192e(Iterable iterable, List list) {
        a.m16196e(iterable, list);
    }

    /* JADX INFO: renamed from: f */
    abstract int mo16193f(InterfaceC3512Y interfaceC3512Y);

    /* JADX INFO: renamed from: g */
    C3523e0 m16194g() {
        return new C3523e0(this);
    }

    /* JADX INFO: renamed from: h */
    public void m16195h(OutputStream outputStream) {
        AbstractC3530i abstractC3530iM16471Y = AbstractC3530i.m16471Y(outputStream, AbstractC3530i.m16452C(mo16052b()));
        mo16053c(abstractC3530iM16471Y);
        abstractC3530iM16471Y.mo16514V();
    }
}
