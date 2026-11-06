package p056G1;

import java.util.Arrays;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: G1.x */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0690x {

    /* JADX INFO: renamed from: a */
    private final int f2965a;

    /* JADX INFO: renamed from: b */
    private boolean f2966b;

    /* JADX INFO: renamed from: c */
    private boolean f2967c;

    /* JADX INFO: renamed from: d */
    public byte[] f2968d;

    /* JADX INFO: renamed from: e */
    public int f2969e;

    public C0690x(int i8, int i9) {
        this.f2965a = i8;
        byte[] bArr = new byte[i9 + 3];
        this.f2968d = bArr;
        bArr[2] = 1;
    }

    /* JADX INFO: renamed from: a */
    public void m3131a(byte[] bArr, int i8, int i9) {
        if (this.f2966b) {
            int i10 = i9 - i8;
            byte[] bArr2 = this.f2968d;
            int length = bArr2.length;
            int i11 = this.f2969e;
            if (length < i11 + i10) {
                this.f2968d = Arrays.copyOf(bArr2, (i11 + i10) * 2);
            }
            System.arraycopy(bArr, i8, this.f2968d, this.f2969e, i10);
            this.f2969e += i10;
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m3132b(int i8) {
        if (!this.f2966b) {
            return false;
        }
        this.f2969e -= i8;
        this.f2966b = false;
        this.f2967c = true;
        return true;
    }

    /* JADX INFO: renamed from: c */
    public boolean m3133c() {
        return this.f2967c;
    }

    /* JADX INFO: renamed from: d */
    public void m3134d() {
        this.f2966b = false;
        this.f2967c = false;
    }

    /* JADX INFO: renamed from: e */
    public void m3135e(int i8) {
        AbstractC1315o.m5667u(!this.f2966b);
        boolean z8 = i8 == this.f2965a;
        this.f2966b = z8;
        if (z8) {
            this.f2969e = 3;
            this.f2967c = false;
        }
    }
}
