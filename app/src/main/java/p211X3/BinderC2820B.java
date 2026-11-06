package p211X3;

import java.util.Arrays;

/* JADX INFO: renamed from: X3.B */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class BinderC2820B extends AbstractBinderC2819A {

    /* JADX INFO: renamed from: e */
    private final byte[] f11838e;

    BinderC2820B(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.f11838e = bArr;
    }

    @Override // p211X3.AbstractBinderC2819A
    /* JADX INFO: renamed from: c0 */
    final byte[] mo13313c0() {
        return this.f11838e;
    }
}
