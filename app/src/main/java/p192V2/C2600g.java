package p192V2;

import p156R2.InterfaceC2253f;
import p174T2.InterfaceC2453x;
import p366n3.C6722h;

/* JADX INFO: renamed from: V2.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2600g extends C6722h implements InterfaceC2601h {

    /* JADX INFO: renamed from: e */
    private InterfaceC2601h.a f11026e;

    public C2600g(long j8) {
        super(j8);
    }

    @Override // p192V2.InterfaceC2601h
    /* JADX INFO: renamed from: a */
    public void mo12274a(int i8) {
        if (i8 >= 40) {
            m32288b();
        } else if (i8 >= 20 || i8 == 15) {
            m32294n(m32291i() / 2);
        }
    }

    @Override // p192V2.InterfaceC2601h
    /* JADX INFO: renamed from: d */
    public /* bridge */ /* synthetic */ InterfaceC2453x mo12275d(InterfaceC2253f interfaceC2253f, InterfaceC2453x interfaceC2453x) {
        return (InterfaceC2453x) super.m32292l(interfaceC2253f, interfaceC2453x);
    }

    @Override // p192V2.InterfaceC2601h
    /* JADX INFO: renamed from: e */
    public void mo12276e(InterfaceC2601h.a aVar) {
        this.f11026e = aVar;
    }

    @Override // p192V2.InterfaceC2601h
    /* JADX INFO: renamed from: f */
    public /* bridge */ /* synthetic */ InterfaceC2453x mo12277f(InterfaceC2253f interfaceC2253f) {
        return (InterfaceC2453x) super.m32293m(interfaceC2253f);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p366n3.C6722h
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public int mo12278j(InterfaceC2453x interfaceC2453x) {
        return interfaceC2453x == null ? super.mo12278j(null) : interfaceC2453x.mo10140c();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p366n3.C6722h
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void mo12279k(InterfaceC2253f interfaceC2253f, InterfaceC2453x interfaceC2453x) {
        InterfaceC2601h.a aVar = this.f11026e;
        if (aVar == null || interfaceC2453x == null) {
            return;
        }
        aVar.mo11488b(interfaceC2453x);
    }
}
