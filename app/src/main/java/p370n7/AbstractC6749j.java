package p370n7;

import java.util.Iterator;
import p305g7.AbstractC6232n;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: n7.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6749j extends AbstractC6748i {

    /* JADX INFO: renamed from: n7.j$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a implements InterfaceC6743d {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Iterator f29565a;

        public a(Iterator it) {
            this.f29565a = it;
        }

        @Override // p370n7.InterfaceC6743d
        public Iterator iterator() {
            return this.f29565a;
        }
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC6743d m32380c(Iterator it) {
        AbstractC6232n.m31003e(it, "<this>");
        return m32381d(new a(it));
    }

    /* JADX INFO: renamed from: d */
    public static final InterfaceC6743d m32381d(InterfaceC6743d interfaceC6743d) {
        AbstractC6232n.m31003e(interfaceC6743d, "<this>");
        return interfaceC6743d instanceof C6740a ? interfaceC6743d : new C6740a(interfaceC6743d);
    }
}
