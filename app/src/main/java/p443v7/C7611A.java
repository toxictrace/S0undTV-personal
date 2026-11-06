package p443v7;

import kotlin.coroutines.jvm.internal.InterfaceC6554e;
import p205W6.InterfaceC2717e;
import p205W6.InterfaceC2721i;
import p214X6.AbstractC2870b;
import p398q7.AbstractC6981E;
import p398q7.AbstractC7024a;

/* JADX INFO: renamed from: v7.A */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C7611A extends AbstractC7024a implements InterfaceC6554e {

    /* JADX INFO: renamed from: q */
    public final InterfaceC2717e f32845q;

    public C7611A(InterfaceC2721i interfaceC2721i, InterfaceC2717e interfaceC2717e) {
        super(interfaceC2721i, true, true);
        this.f32845q = interfaceC2717e;
    }

    @Override // p398q7.C6988H0
    /* JADX INFO: renamed from: A */
    protected void mo33117A(Object obj) {
        AbstractC7639j.m35257b(AbstractC2870b.m13420c(this.f32845q), AbstractC6981E.m33064a(obj, this.f32845q));
    }

    @Override // p398q7.AbstractC7024a
    /* JADX INFO: renamed from: Q0 */
    protected void mo33237Q0(Object obj) {
        InterfaceC2717e interfaceC2717e = this.f32845q;
        interfaceC2717e.resumeWith(AbstractC6981E.m33064a(obj, interfaceC2717e));
    }

    @Override // kotlin.coroutines.jvm.internal.InterfaceC6554e
    public final InterfaceC6554e getCallerFrame() {
        InterfaceC2717e interfaceC2717e = this.f32845q;
        if (interfaceC2717e instanceof InterfaceC6554e) {
            return (InterfaceC6554e) interfaceC2717e;
        }
        return null;
    }

    @Override // p398q7.C6988H0
    /* JADX INFO: renamed from: j0 */
    protected final boolean mo33136j0() {
        return true;
    }

    /* JADX INFO: renamed from: V0 */
    public void mo33262V0() {
    }
}
