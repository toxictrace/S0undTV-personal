package p419t1;

import java.util.ArrayList;
import p010B0.AbstractC0144e0;
import p131O4.C1796f;
import p226Z0.InterfaceC3006V;

/* JADX INFO: renamed from: t1.B */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7301B implements InterfaceC3006V {

    /* JADX INFO: renamed from: a */
    public final int f31541a;

    /* JADX INFO: renamed from: b */
    public final C1796f f31542b;

    public C7301B(int i8, int[] iArr) {
        this.f31541a = i8;
        this.f31542b = iArr != null ? C1796f.m8536c(iArr) : C1796f.m8537g();
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(this.f31542b.m8544f());
        for (int i8 = 0; i8 < this.f31542b.m8544f(); i8++) {
            arrayList.add(AbstractC0144e0.m440w1(this.f31542b.m8542d(i8)));
        }
        return "UnsupportedBrands{major=" + AbstractC0144e0.m440w1(this.f31541a) + ", compatible=" + arrayList + "}";
    }
}
