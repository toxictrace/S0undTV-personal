package p370n7;

import java.util.Iterator;
import p160R6.C2267A;
import p205W6.InterfaceC2717e;
import p214X6.AbstractC2870b;

/* JADX INFO: renamed from: n7.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6745f {
    /* JADX INFO: renamed from: c */
    public abstract Object mo32374c(Object obj, InterfaceC2717e interfaceC2717e);

    /* JADX INFO: renamed from: d */
    public abstract Object mo32375d(Iterator it, InterfaceC2717e interfaceC2717e);

    /* JADX INFO: renamed from: e */
    public final Object m32377e(InterfaceC6743d interfaceC6743d, InterfaceC2717e interfaceC2717e) {
        Object objMo32375d = mo32375d(interfaceC6743d.iterator(), interfaceC2717e);
        return objMo32375d == AbstractC2870b.m13422e() ? objMo32375d : C2267A.f9604a;
    }
}
