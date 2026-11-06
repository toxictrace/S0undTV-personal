package p118N0;

import java.util.List;

/* JADX INFO: renamed from: N0.P */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1703P {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC1703P f7503a = new InterfaceC1703P() { // from class: N0.M
        @Override // p118N0.InterfaceC1703P
        /* JADX INFO: renamed from: a */
        public final List mo8146a(String str, boolean z8, boolean z9) {
            return AbstractC1712Z.m8165k(str, z8, z9);
        }
    };

    /* JADX INFO: renamed from: b */
    public static final InterfaceC1703P f7504b = new InterfaceC1703P() { // from class: N0.N
        @Override // p118N0.InterfaceC1703P
        /* JADX INFO: renamed from: a */
        public final List mo8146a(String str, boolean z8, boolean z9) {
            return AbstractC1712Z.m8169o(InterfaceC1703P.f7503a.mo8146a(str, z8, z9));
        }
    };

    /* JADX INFO: renamed from: a */
    List mo8146a(String str, boolean z8, boolean z9);
}
