package p443v7;

import p205W6.InterfaceC2721i;
import p305g7.AbstractC6232n;
import p398q7.InterfaceC7017W0;

/* JADX INFO: renamed from: v7.S */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
final class C7628S {

    /* JADX INFO: renamed from: a */
    public final InterfaceC2721i f32863a;

    /* JADX INFO: renamed from: b */
    private final Object[] f32864b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC7017W0[] f32865c;

    /* JADX INFO: renamed from: d */
    private int f32866d;

    public C7628S(InterfaceC2721i interfaceC2721i, int i8) {
        this.f32863a = interfaceC2721i;
        this.f32864b = new Object[i8];
        this.f32865c = new InterfaceC7017W0[i8];
    }

    /* JADX INFO: renamed from: a */
    public final void m35223a(InterfaceC7017W0 interfaceC7017W0, Object obj) {
        Object[] objArr = this.f32864b;
        int i8 = this.f32866d;
        objArr[i8] = obj;
        InterfaceC7017W0[] interfaceC7017W0Arr = this.f32865c;
        this.f32866d = i8 + 1;
        AbstractC6232n.m31001c(interfaceC7017W0, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        interfaceC7017W0Arr[i8] = interfaceC7017W0;
    }

    /* JADX INFO: renamed from: b */
    public final void m35224b(InterfaceC2721i interfaceC2721i) {
        int length = this.f32865c.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i8 = length - 1;
            InterfaceC7017W0 interfaceC7017W0 = this.f32865c[length];
            AbstractC6232n.m31000b(interfaceC7017W0);
            interfaceC7017W0.mo33223L0(interfaceC2721i, this.f32864b[length]);
            if (i8 < 0) {
                return;
            } else {
                length = i8;
            }
        }
    }
}
