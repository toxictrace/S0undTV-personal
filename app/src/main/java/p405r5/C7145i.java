package p405r5;

import java.io.IOException;
import p377o5.C6791b;
import p377o5.C6792c;
import p377o5.InterfaceC6796g;

/* JADX INFO: renamed from: r5.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C7145i implements InterfaceC6796g {

    /* JADX INFO: renamed from: a */
    private boolean f31129a = false;

    /* JADX INFO: renamed from: b */
    private boolean f31130b = false;

    /* JADX INFO: renamed from: c */
    private C6792c f31131c;

    /* JADX INFO: renamed from: d */
    private final C7142f f31132d;

    C7145i(C7142f c7142f) {
        this.f31132d = c7142f;
    }

    /* JADX INFO: renamed from: a */
    private void m33675a() {
        if (this.f31129a) {
            throw new C6791b("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f31129a = true;
    }

    @Override // p377o5.InterfaceC6796g
    /* JADX INFO: renamed from: b */
    public InterfaceC6796g mo32494b(String str) throws IOException {
        m33675a();
        this.f31132d.m33660i(this.f31131c, str, this.f31130b);
        return this;
    }

    @Override // p377o5.InterfaceC6796g
    /* JADX INFO: renamed from: c */
    public InterfaceC6796g mo32495c(boolean z8) {
        m33675a();
        this.f31132d.m33666o(this.f31131c, z8, this.f31130b);
        return this;
    }

    /* JADX INFO: renamed from: d */
    void m33676d(C6792c c6792c, boolean z8) {
        this.f31129a = false;
        this.f31131c = c6792c;
        this.f31130b = z8;
    }
}
