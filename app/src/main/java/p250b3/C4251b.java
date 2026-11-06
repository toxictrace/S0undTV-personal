package p250b3;

import p174T2.InterfaceC2453x;
import p366n3.AbstractC6725k;

/* JADX INFO: renamed from: b3.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C4251b implements InterfaceC2453x {

    /* JADX INFO: renamed from: n */
    private final byte[] f19940n;

    public C4251b(byte[] bArr) {
        this.f19940n = (byte[]) AbstractC6725k.m32302e(bArr);
    }

    @Override // p174T2.InterfaceC2453x
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public byte[] get() {
        return this.f19940n;
    }

    @Override // p174T2.InterfaceC2453x
    /* JADX INFO: renamed from: c */
    public int mo10140c() {
        return this.f19940n.length;
    }

    @Override // p174T2.InterfaceC2453x
    /* JADX INFO: renamed from: d */
    public Class mo10141d() {
        return byte[].class;
    }

    @Override // p174T2.InterfaceC2453x
    /* JADX INFO: renamed from: b */
    public void mo10139b() {
    }
}
