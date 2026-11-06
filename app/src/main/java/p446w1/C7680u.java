package p446w1;

import android.util.SparseArray;
import p226Z0.InterfaceC3002Q;
import p226Z0.InterfaceC3010Z;
import p226Z0.InterfaceC3034u;

/* JADX INFO: renamed from: w1.u */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7680u implements InterfaceC3034u {

    /* JADX INFO: renamed from: n */
    private final InterfaceC3034u f32968n;

    /* JADX INFO: renamed from: o */
    private final InterfaceC7679t.a f32969o;

    /* JADX INFO: renamed from: p */
    private final SparseArray f32970p = new SparseArray();

    /* JADX INFO: renamed from: q */
    private boolean f32971q;

    public C7680u(InterfaceC3034u interfaceC3034u, InterfaceC7679t.a aVar) {
        this.f32968n = interfaceC3034u;
        this.f32969o = aVar;
    }

    @Override // p226Z0.InterfaceC3034u
    /* JADX INFO: renamed from: n */
    public void mo9797n(InterfaceC3002Q interfaceC3002Q) {
        this.f32968n.mo9797n(interfaceC3002Q);
    }

    @Override // p226Z0.InterfaceC3034u
    /* JADX INFO: renamed from: q */
    public void mo9798q() {
        this.f32968n.mo9798q();
        if (this.f32971q) {
            for (int i8 = 0; i8 < this.f32970p.size(); i8++) {
                ((C7682w) this.f32970p.valueAt(i8)).m35363k(true);
            }
        }
    }

    @Override // p226Z0.InterfaceC3034u
    /* JADX INFO: renamed from: v */
    public InterfaceC3010Z mo9799v(int i8, int i9) {
        if (i9 != 3 && i9 != 5) {
            this.f32971q = true;
        }
        if (i9 != 3) {
            return this.f32968n.mo9799v(i8, i9);
        }
        C7682w c7682w = (C7682w) this.f32970p.get(i8);
        if (c7682w != null) {
            return c7682w;
        }
        C7682w c7682w2 = new C7682w(this.f32968n.mo9799v(i8, i9), this.f32969o);
        this.f32970p.put(i8, c7682w2);
        return c7682w2;
    }
}
