package p321i3;

import java.util.ArrayList;
import java.util.List;
import p156R2.InterfaceC2259l;

/* JADX INFO: renamed from: i3.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C6350f {

    /* JADX INFO: renamed from: a */
    private final List f28201a = new ArrayList();

    /* JADX INFO: renamed from: i3.f$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a {

        /* JADX INFO: renamed from: a */
        private final Class f28202a;

        /* JADX INFO: renamed from: b */
        final InterfaceC2259l f28203b;

        a(Class cls, InterfaceC2259l interfaceC2259l) {
            this.f28202a = cls;
            this.f28203b = interfaceC2259l;
        }

        /* JADX INFO: renamed from: a */
        boolean m31368a(Class cls) {
            return this.f28202a.isAssignableFrom(cls);
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m31365a(Class cls, InterfaceC2259l interfaceC2259l) {
        this.f28201a.add(new a(cls, interfaceC2259l));
    }

    /* JADX INFO: renamed from: b */
    public synchronized InterfaceC2259l m31366b(Class cls) {
        int size = this.f28201a.size();
        for (int i8 = 0; i8 < size; i8++) {
            a aVar = (a) this.f28201a.get(i8);
            if (aVar.m31368a(cls)) {
                return aVar.f28203b;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public synchronized void m31367c(Class cls, InterfaceC2259l interfaceC2259l) {
        this.f28201a.add(0, new a(cls, interfaceC2259l));
    }
}
