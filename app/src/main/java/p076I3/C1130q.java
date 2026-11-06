package p076I3;

import java.util.Set;
import p058G3.C0702b;
import p058G3.InterfaceC0707g;
import p058G3.InterfaceC0708h;
import p058G3.InterfaceC0709i;

/* JADX INFO: renamed from: I3.q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C1130q implements InterfaceC0709i {

    /* JADX INFO: renamed from: a */
    private final Set f4503a;

    /* JADX INFO: renamed from: b */
    private final AbstractC1129p f4504b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC1133t f4505c;

    C1130q(Set set, AbstractC1129p abstractC1129p, InterfaceC1133t interfaceC1133t) {
        this.f4503a = set;
        this.f4504b = abstractC1129p;
        this.f4505c = interfaceC1133t;
    }

    @Override // p058G3.InterfaceC0709i
    /* JADX INFO: renamed from: a */
    public InterfaceC0708h mo3176a(String str, Class cls, C0702b c0702b, InterfaceC0707g interfaceC0707g) {
        if (this.f4503a.contains(c0702b)) {
            return new C1132s(this.f4504b, str, c0702b, interfaceC0707g, this.f4505c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", c0702b, this.f4503a));
    }
}
