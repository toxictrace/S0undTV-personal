package p419t1;

import p010B0.AbstractC0172u;
import p086J4.AbstractC1315o;
import p226Z0.InterfaceC3010Z;

/* JADX INFO: renamed from: t1.y */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7326y {

    /* JADX INFO: renamed from: a */
    public final boolean f31762a;

    /* JADX INFO: renamed from: b */
    public final String f31763b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC3010Z.a f31764c;

    /* JADX INFO: renamed from: d */
    public final int f31765d;

    /* JADX INFO: renamed from: e */
    public final byte[] f31766e;

    public C7326y(boolean z8, String str, int i8, byte[] bArr, int i9, int i10, byte[] bArr2) {
        AbstractC1315o.m5650d((bArr2 == null) ^ (i8 == 0));
        this.f31762a = z8;
        this.f31763b = str;
        this.f31765d = i8;
        this.f31766e = bArr2;
        this.f31764c = new InterfaceC3010Z.a(m34552a(str), bArr, i9, i10);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: a */
    private static int m34552a(String str) {
        if (str == null) {
            return 1;
        }
        byte b9 = -1;
        switch (str.hashCode()) {
            case 3046605:
                if (str.equals("cbc1")) {
                    b9 = 0;
                }
                break;
            case 3046671:
                if (str.equals("cbcs")) {
                    b9 = 1;
                }
                break;
            case 3049879:
                if (str.equals("cenc")) {
                    b9 = 2;
                }
                break;
            case 3049895:
                if (str.equals("cens")) {
                    b9 = 3;
                }
                break;
        }
        switch (b9) {
            case 0:
            case 1:
                return 2;
            default:
                AbstractC0172u.m613h("TrackEncryptionBox", "Unsupported protection scheme type '" + str + "'. Assuming AES-CTR crypto mode.");
            case 2:
            case 3:
                return 1;
        }
    }
}
