package p226Z0;

import java.io.EOFException;
import p010B0.C0118I;
import p463y0.C7889x;
import p463y0.InterfaceC7880o;

/* JADX INFO: renamed from: Z0.p */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3029p implements InterfaceC3010Z {

    /* JADX INFO: renamed from: a */
    private final byte[] f12690a = new byte[4096];

    @Override // p226Z0.InterfaceC3010Z
    /* JADX INFO: renamed from: a */
    public int mo9801a(InterfaceC7880o interfaceC7880o, int i8, boolean z8, int i9) throws EOFException {
        int i10 = interfaceC7880o.read(this.f12690a, 0, Math.min(this.f12690a.length, i8));
        if (i10 != -1) {
            return i10;
        }
        if (z8) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // p226Z0.InterfaceC3010Z
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void mo9915b(long j8) {
        AbstractC3009Y.m13869a(this, j8);
    }

    @Override // p226Z0.InterfaceC3010Z
    /* JADX INFO: renamed from: d */
    public void mo9802d(C0118I c0118i, int i8, int i9) {
        c0118i.m180j0(i8);
    }

    @Override // p226Z0.InterfaceC3010Z
    /* JADX INFO: renamed from: e */
    public /* synthetic */ void mo9803e(C0118I c0118i, int i8) {
        AbstractC3009Y.m13871c(this, c0118i, i8);
    }

    @Override // p226Z0.InterfaceC3010Z
    /* JADX INFO: renamed from: g */
    public /* synthetic */ int mo9805g(InterfaceC7880o interfaceC7880o, int i8, boolean z8) {
        return AbstractC3009Y.m13870b(this, interfaceC7880o, i8, z8);
    }

    @Override // p226Z0.InterfaceC3010Z
    /* JADX INFO: renamed from: c */
    public void mo9917c(C7889x c7889x) {
    }

    @Override // p226Z0.InterfaceC3010Z
    /* JADX INFO: renamed from: f */
    public void mo9804f(long j8, int i8, int i9, int i10, InterfaceC3010Z.a aVar) {
    }
}
