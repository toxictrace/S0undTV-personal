package p179T7;

import java.io.IOException;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: T7.A */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2476A extends IOException {

    /* JADX INFO: renamed from: n */
    public final EnumC2478b f10479n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2476A(EnumC2478b enumC2478b) {
        super("stream was reset: " + enumC2478b);
        AbstractC6232n.m31003e(enumC2478b, "errorCode");
        this.f10479n = enumC2478b;
    }
}
