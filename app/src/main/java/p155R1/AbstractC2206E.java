package p155R1;

import p227Z1.InterfaceC3041b;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: R1.E */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2206E implements InterfaceC2207F {

    /* JADX INFO: renamed from: a */
    private final int f9307a;

    /* JADX INFO: renamed from: b */
    private final String f9308b;

    /* JADX INFO: renamed from: c */
    private final String f9309c;

    /* JADX INFO: renamed from: R1.E$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final boolean f9310a;

        /* JADX INFO: renamed from: b */
        public final String f9311b;

        public a(boolean z8, String str) {
            this.f9310a = z8;
            this.f9311b = str;
        }
    }

    public AbstractC2206E(int i8, String str, String str2) {
        AbstractC6232n.m31003e(str, "identityHash");
        AbstractC6232n.m31003e(str2, "legacyIdentityHash");
        this.f9307a = i8;
        this.f9308b = str;
        this.f9309c = str2;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo10369a(InterfaceC3041b interfaceC3041b);

    /* JADX INFO: renamed from: b */
    public abstract void mo10370b(InterfaceC3041b interfaceC3041b);

    /* JADX INFO: renamed from: c */
    public final String m10371c() {
        return this.f9308b;
    }

    /* JADX INFO: renamed from: d */
    public final String m10372d() {
        return this.f9309c;
    }

    /* JADX INFO: renamed from: e */
    public final int m10373e() {
        return this.f9307a;
    }

    /* JADX INFO: renamed from: f */
    public abstract void mo10374f(InterfaceC3041b interfaceC3041b);

    /* JADX INFO: renamed from: g */
    public abstract void mo10375g(InterfaceC3041b interfaceC3041b);

    /* JADX INFO: renamed from: h */
    public abstract void mo10376h(InterfaceC3041b interfaceC3041b);

    /* JADX INFO: renamed from: i */
    public abstract void mo10377i(InterfaceC3041b interfaceC3041b);

    /* JADX INFO: renamed from: j */
    public abstract a mo10378j(InterfaceC3041b interfaceC3041b);
}
