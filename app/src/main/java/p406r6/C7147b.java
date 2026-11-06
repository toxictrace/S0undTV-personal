package p406r6;

import java.lang.reflect.Array;
import java.util.Arrays;

/* JADX INFO: renamed from: r6.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7147b {

    /* JADX INFO: renamed from: a */
    private final byte[][] f31135a;

    /* JADX INFO: renamed from: b */
    private final int f31136b;

    /* JADX INFO: renamed from: c */
    private final int f31137c;

    public C7147b(int i8, int i9) {
        this.f31135a = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i9, i8);
        this.f31136b = i8;
        this.f31137c = i9;
    }

    /* JADX INFO: renamed from: a */
    public void m33679a(byte b9) {
        for (byte[] bArr : this.f31135a) {
            Arrays.fill(bArr, b9);
        }
    }

    /* JADX INFO: renamed from: b */
    public byte m33680b(int i8, int i9) {
        return this.f31135a[i9][i8];
    }

    /* JADX INFO: renamed from: c */
    public byte[][] m33681c() {
        return this.f31135a;
    }

    /* JADX INFO: renamed from: d */
    public int m33682d() {
        return this.f31137c;
    }

    /* JADX INFO: renamed from: e */
    public int m33683e() {
        return this.f31136b;
    }

    /* JADX INFO: renamed from: f */
    public void m33684f(int i8, int i9, int i10) {
        this.f31135a[i9][i8] = (byte) i10;
    }

    /* JADX INFO: renamed from: g */
    public void m33685g(int i8, int i9, boolean z8) {
        this.f31135a[i9][i8] = z8 ? (byte) 1 : (byte) 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder((this.f31136b * 2 * this.f31137c) + 2);
        for (int i8 = 0; i8 < this.f31137c; i8++) {
            byte[] bArr = this.f31135a[i8];
            for (int i9 = 0; i9 < this.f31136b; i9++) {
                byte b9 = bArr[i9];
                if (b9 == 0) {
                    sb.append(" 0");
                } else if (b9 != 1) {
                    sb.append("  ");
                } else {
                    sb.append(" 1");
                }
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}
