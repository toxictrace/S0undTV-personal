package p321i3;

import java.util.ArrayList;
import java.util.List;
import p156R2.InterfaceC2251d;

/* JADX INFO: renamed from: i3.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C6345a {

    /* JADX INFO: renamed from: a */
    private final List f28187a = new ArrayList();

    /* JADX INFO: renamed from: i3.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a {

        /* JADX INFO: renamed from: a */
        private final Class f28188a;

        /* JADX INFO: renamed from: b */
        final InterfaceC2251d f28189b;

        a(Class cls, InterfaceC2251d interfaceC2251d) {
            this.f28188a = cls;
            this.f28189b = interfaceC2251d;
        }

        /* JADX INFO: renamed from: a */
        boolean m31349a(Class cls) {
            return this.f28188a.isAssignableFrom(cls);
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m31347a(Class cls, InterfaceC2251d interfaceC2251d) {
        this.f28187a.add(new a(cls, interfaceC2251d));
    }

    /* JADX INFO: renamed from: b */
    public synchronized InterfaceC2251d m31348b(Class cls) {
        for (a aVar : this.f28187a) {
            if (aVar.m31349a(cls)) {
                return aVar.f28189b;
            }
        }
        return null;
    }
}
