package p265c8;

import p276d8.C5920e;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: c8.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4393j {

    /* JADX INFO: renamed from: a */
    public static final C4393j f20391a = new C4393j();

    private C4393j() {
    }

    /* JADX INFO: renamed from: a */
    public final String m23000a(int i8) {
        if (i8 < 1000 || i8 >= 5000) {
            return "Code must be in range [1000,5000): " + i8;
        }
        if ((1004 > i8 || i8 >= 1007) && (1015 > i8 || i8 >= 3000)) {
            return null;
        }
        return "Code " + i8 + " is reserved and may not be used.";
    }

    /* JADX INFO: renamed from: b */
    public final void m23001b(C5920e.a aVar, byte[] bArr) {
        AbstractC6232n.m31003e(aVar, "cursor");
        AbstractC6232n.m31003e(bArr, "key");
        int length = bArr.length;
        int i8 = 0;
        do {
            byte[] bArr2 = aVar.f26426r;
            int i9 = aVar.f26427s;
            int i10 = aVar.f26428t;
            if (bArr2 != null) {
                while (i9 < i10) {
                    int i11 = i8 % length;
                    bArr2[i9] = (byte) (bArr2[i9] ^ bArr[i11]);
                    i9++;
                    i8 = i11 + 1;
                }
            }
        } while (aVar.m29760b() != -1);
    }

    /* JADX INFO: renamed from: c */
    public final void m23002c(int i8) {
        String strM23000a = m23000a(i8);
        if (strM23000a == null) {
            return;
        }
        AbstractC6232n.m31000b(strM23000a);
        throw new IllegalArgumentException(strM23000a.toString());
    }
}
