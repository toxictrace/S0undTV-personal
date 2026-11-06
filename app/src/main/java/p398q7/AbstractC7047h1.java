package p398q7;

import kotlin.coroutines.jvm.internal.AbstractC6557h;
import p160R6.C2267A;
import p205W6.InterfaceC2717e;
import p205W6.InterfaceC2721i;
import p214X6.AbstractC2870b;
import p443v7.AbstractC7639j;
import p443v7.C7638i;

/* JADX INFO: renamed from: q7.h1 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7047h1 {
    /* JADX INFO: renamed from: a */
    public static final Object m33282a(InterfaceC2717e interfaceC2717e) {
        Object objE;
        InterfaceC2721i context = interfaceC2717e.getContext();
        AbstractC6982E0.m33071e(context);
        InterfaceC2717e interfaceC2717eC = AbstractC2870b.m13420c(interfaceC2717e);
        C7638i c7638i = interfaceC2717eC instanceof C7638i ? (C7638i) interfaceC2717eC : null;
        if (c7638i == null) {
            objE = C2267A.f9604a;
        } else {
            if (AbstractC7639j.m35259d(c7638i.f32875q, context)) {
                c7638i.m35251j(context, C2267A.f9604a);
            } else {
                C7044g1 c7044g1 = new C7044g1();
                InterfaceC2721i interfaceC2721iMo10364W0 = context.mo10364W0(c7044g1);
                C2267A c2267a = C2267A.f9604a;
                c7638i.m35251j(interfaceC2721iMo10364W0, c2267a);
                objE = (!c7044g1.f30739o || AbstractC7639j.m35260e(c7638i)) ? AbstractC2870b.m13422e() : c2267a;
            }
            objE = AbstractC2870b.m13422e();
        }
        if (objE == AbstractC2870b.m13422e()) {
            AbstractC6557h.m32030c(interfaceC2717e);
        }
        return objE == AbstractC2870b.m13422e() ? objE : C2267A.f9604a;
    }
}
