package p051F5;

import java.util.UUID;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: F5.b0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0518b0 implements InterfaceC0516a0 {

    /* JADX INFO: renamed from: a */
    public static final C0518b0 f2269a = new C0518b0();

    private C0518b0() {
    }

    @Override // p051F5.InterfaceC0516a0
    public UUID next() {
        UUID uuidRandomUUID = UUID.randomUUID();
        AbstractC6232n.m31002d(uuidRandomUUID, "randomUUID(...)");
        return uuidRandomUUID;
    }
}
