package p222Y5;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: Y5.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2978d {

    /* JADX INFO: renamed from: a */
    private final C2975a f12466a;

    /* JADX INFO: renamed from: b */
    private final List f12467b;

    public C2978d(C2975a c2975a) {
        this.f12466a = c2975a;
        ArrayList arrayList = new ArrayList();
        this.f12467b = arrayList;
        arrayList.add(new C2976b(c2975a, new int[]{1}));
    }

    /* JADX INFO: renamed from: a */
    private C2976b m13797a(int i8) {
        if (i8 >= this.f12467b.size()) {
            List list = this.f12467b;
            C2976b c2976bM13791i = (C2976b) list.get(list.size() - 1);
            for (int size = this.f12467b.size(); size <= i8; size++) {
                C2975a c2975a = this.f12466a;
                c2976bM13791i = c2976bM13791i.m13791i(new C2976b(c2975a, new int[]{1, c2975a.m13775c((size - 1) + c2975a.m13776d())}));
                this.f12467b.add(c2976bM13791i);
            }
        }
        return (C2976b) this.f12467b.get(i8);
    }

    /* JADX INFO: renamed from: b */
    public void m13798b(int[] iArr, int i8) {
        if (i8 == 0) {
            throw new IllegalArgumentException("No error correction bytes");
        }
        int length = iArr.length - i8;
        if (length <= 0) {
            throw new IllegalArgumentException("No data bytes provided");
        }
        C2976b c2976bM13797a = m13797a(i8);
        int[] iArr2 = new int[length];
        System.arraycopy(iArr, 0, iArr2, 0, length);
        int[] iArrM13787e = new C2976b(this.f12466a, iArr2).m13792j(i8, 1).m13784b(c2976bM13797a)[1].m13787e();
        int length2 = i8 - iArrM13787e.length;
        for (int i9 = 0; i9 < length2; i9++) {
            iArr[length + i9] = 0;
        }
        System.arraycopy(iArrM13787e, 0, iArr, length + length2, iArrM13787e.length);
    }
}
