package p177T5;

import p204W5.C2697a;

/* JADX INFO: renamed from: T5.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C2465e extends AbstractC2467g {

    /* JADX INFO: renamed from: c */
    private final short f10423c;

    /* JADX INFO: renamed from: d */
    private final short f10424d;

    C2465e(AbstractC2467g abstractC2467g, int i8, int i9) {
        super(abstractC2467g);
        this.f10423c = (short) i8;
        this.f10424d = (short) i9;
    }

    @Override // p177T5.AbstractC2467g
    /* JADX INFO: renamed from: c */
    void mo11569c(C2697a c2697a, byte[] bArr) {
        c2697a.m12680c(this.f10423c, this.f10424d);
    }

    public String toString() {
        short s8 = this.f10423c;
        short s9 = this.f10424d;
        return '<' + Integer.toBinaryString((s8 & ((1 << s9) - 1)) | (1 << s9) | (1 << this.f10424d)).substring(1) + '>';
    }
}
