package p370n7;

import java.util.Iterator;
import p214X6.AbstractC2870b;
import p295f7.InterfaceC6127p;
import p305g7.AbstractC6232n;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: n7.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6747h {

    /* JADX INFO: renamed from: n7.h$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a implements InterfaceC6743d {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC6127p f29564a;

        public a(InterfaceC6127p interfaceC6127p) {
            this.f29564a = interfaceC6127p;
        }

        @Override // p370n7.InterfaceC6743d
        public Iterator iterator() {
            return AbstractC6747h.m32378a(this.f29564a);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final Iterator m32378a(InterfaceC6127p interfaceC6127p) {
        AbstractC6232n.m31003e(interfaceC6127p, "block");
        C6744e c6744e = new C6744e();
        c6744e.m32376h(AbstractC2870b.m13418a(interfaceC6127p, c6744e, c6744e));
        return c6744e;
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC6743d m32379b(InterfaceC6127p interfaceC6127p) {
        AbstractC6232n.m31003e(interfaceC6127p, "block");
        return new a(interfaceC6127p);
    }
}
