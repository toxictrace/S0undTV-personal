package p343k7;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import p305g7.AbstractC6232n;
import p334j7.AbstractC6500a;

/* JADX INFO: renamed from: k7.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6549a extends AbstractC6500a {
    @Override // p334j7.AbstractC6502c
    /* JADX INFO: renamed from: e */
    public int mo31845e(int i8, int i9) {
        return ThreadLocalRandom.current().nextInt(i8, i9);
    }

    @Override // p334j7.AbstractC6500a
    /* JADX INFO: renamed from: f */
    public Random mo31842f() {
        ThreadLocalRandom threadLocalRandomCurrent = ThreadLocalRandom.current();
        AbstractC6232n.m31002d(threadLocalRandomCurrent, "current(...)");
        return threadLocalRandomCurrent;
    }
}
