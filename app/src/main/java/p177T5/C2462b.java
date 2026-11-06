package p177T5;

import p204W5.C2697a;

/* JADX INFO: renamed from: T5.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C2462b extends AbstractC2467g {

    /* JADX INFO: renamed from: c */
    private final int f10413c;

    /* JADX INFO: renamed from: d */
    private final int f10414d;

    C2462b(AbstractC2467g abstractC2467g, int i8, int i9) {
        super(abstractC2467g);
        this.f10413c = i8;
        this.f10414d = i9;
    }

    @Override // p177T5.AbstractC2467g
    /* JADX INFO: renamed from: c */
    public void mo11569c(C2697a c2697a, byte[] bArr) {
        int i8 = this.f10414d;
        for (int i9 = 0; i9 < i8; i9++) {
            if (i9 == 0 || (i9 == 31 && i8 <= 62)) {
                c2697a.m12680c(31, 5);
                if (i8 > 62) {
                    c2697a.m12680c(i8 - 31, 16);
                } else if (i9 == 0) {
                    c2697a.m12680c(Math.min(i8, 31), 5);
                } else {
                    c2697a.m12680c(i8 - 31, 5);
                }
            }
            c2697a.m12680c(bArr[this.f10413c + i9], 8);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("<");
        sb.append(this.f10413c);
        sb.append("::");
        sb.append((this.f10413c + this.f10414d) - 1);
        sb.append('>');
        return sb.toString();
    }
}
