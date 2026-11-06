package p030D2;

import java.util.List;
import p474z2.AbstractC7977a;
import p474z2.C7990n;

/* JADX INFO: renamed from: D2.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0316i implements InterfaceC0322o {

    /* JADX INFO: renamed from: a */
    private final C0309b f1185a;

    /* JADX INFO: renamed from: b */
    private final C0309b f1186b;

    public C0316i(C0309b c0309b, C0309b c0309b2) {
        this.f1185a = c0309b;
        this.f1186b = c0309b2;
    }

    @Override // p030D2.InterfaceC0322o
    /* JADX INFO: renamed from: a */
    public AbstractC7977a mo1297a() {
        return new C7990n(this.f1185a.mo1297a(), this.f1186b.mo1297a());
    }

    @Override // p030D2.InterfaceC0322o
    /* JADX INFO: renamed from: b */
    public List mo1298b() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }

    @Override // p030D2.InterfaceC0322o
    /* JADX INFO: renamed from: c */
    public boolean mo1299c() {
        return this.f1185a.mo1299c() && this.f1186b.mo1299c();
    }
}
