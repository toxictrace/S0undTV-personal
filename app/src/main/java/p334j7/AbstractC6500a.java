package p334j7;

import java.util.Random;

/* JADX INFO: renamed from: j7.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6500a extends AbstractC6502c {
    @Override // p334j7.AbstractC6502c
    /* JADX INFO: renamed from: b */
    public int mo31839b(int i8) {
        return AbstractC6503d.m31849d(mo31842f().nextInt(), i8);
    }

    @Override // p334j7.AbstractC6502c
    /* JADX INFO: renamed from: c */
    public int mo31840c() {
        return mo31842f().nextInt();
    }

    @Override // p334j7.AbstractC6502c
    /* JADX INFO: renamed from: d */
    public int mo31841d(int i8) {
        return mo31842f().nextInt(i8);
    }

    /* JADX INFO: renamed from: f */
    public abstract Random mo31842f();
}
