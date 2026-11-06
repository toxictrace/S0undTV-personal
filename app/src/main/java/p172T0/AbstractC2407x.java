package p172T0;

import android.graphics.Point;
import java.util.Arrays;
import java.util.List;
import p010B0.AbstractC0144e0;
import p095K4.AbstractC1451w;
import p145Q0.C2093r0;
import p463y0.C7857O;
import p463y0.C7860S;

/* JADX INFO: renamed from: T0.x */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2407x {
    /* JADX INFO: renamed from: a */
    public static C7860S m11304a(AbstractC2405v.a aVar, InterfaceC2406w[] interfaceC2406wArr) {
        List[] listArr = new List[interfaceC2406wArr.length];
        for (int i8 = 0; i8 < interfaceC2406wArr.length; i8++) {
            InterfaceC2406w interfaceC2406w = interfaceC2406wArr[i8];
            listArr[i8] = interfaceC2406w != null ? AbstractC1451w.m6716C(interfaceC2406w) : AbstractC1451w.m6715B();
        }
        return m11305b(aVar, listArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r3v10, types: [int] */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.util.List] */
    /* JADX INFO: renamed from: b */
    public static C7860S m11305b(AbstractC2405v.a aVar, List[] listArr) {
        boolean z8;
        List[] r8;
        AbstractC1451w.a aVar2 = new AbstractC1451w.a();
        boolean z9 = false;
        int i8 = 0;
        while (i8 < aVar.m11299d()) {
            C2093r0 c2093r0M11301f = aVar.m11301f(i8);
            int i9 = z9 ? 1 : 0;
            AbstractC2405v.a aVar3 = aVar;
            List[] listArr2 = listArr;
            boolean z10 = z9;
            while (i9 < c2093r0M11301f.f9000a) {
                C7857O c7857oM10017b = c2093r0M11301f.m10017b(i9);
                boolean z11 = aVar3.m11296a(i8, i9, z10) != 0 ? true : z10 ? 1 : 0;
                int i10 = c7857oM10017b.f34540a;
                int[] iArr = new int[i10];
                boolean[] zArr = new boolean[i10];
                int i11 = z10 ? 1 : 0;
                AbstractC2405v.a aVar4 = aVar3;
                List[] listArr3 = listArr2;
                boolean z12 = z10;
                while (i11 < c7857oM10017b.f34540a) {
                    iArr[i11] = aVar4.m11302g(i8, i9, i11);
                    int length = listArr3.length;
                    int i12 = z12 ? 1 : 0;
                    boolean z13 = i12;
                    while (i12 < length) {
                        r8 = listArr3;
                        z8 = z12;
                        List r9 = r8[i12];
                        for (int r10 = z8 ? 1 : 0; r10 < r9.size(); r10++) {
                            InterfaceC2406w interfaceC2406w = (InterfaceC2406w) r9.get(r10);
                            if (interfaceC2406w.mo9720a().equals(c7857oM10017b) && interfaceC2406w.mo11146d(i11) != -1) {
                                z13 = true;
                                break;
                            }
                        }
                        i12++;
                        r8 = listArr;
                        z8 = false;
                        z13 = z13;
                    }
                    r8 = listArr3;
                    z8 = z12;
                    zArr[i11] = z13;
                    i11++;
                    aVar4 = aVar;
                    listArr3 = listArr;
                    z12 = false;
                }
                aVar2.mo6354a(new C7860S.a(c7857oM10017b, z11, iArr, zArr));
                i9++;
                aVar3 = aVar;
                listArr2 = listArr;
                z10 = false;
            }
            i8++;
            z9 = false;
        }
        C2093r0 c2093r0M11303h = aVar.m11303h();
        for (int i13 = 0; i13 < c2093r0M11303h.f9000a; i13++) {
            C7857O c7857oM10017b2 = c2093r0M11303h.m10017b(i13);
            int[] iArr2 = new int[c7857oM10017b2.f34540a];
            Arrays.fill(iArr2, 0);
            aVar2.mo6354a(new C7860S.a(c7857oM10017b2, false, iArr2, new boolean[c7857oM10017b2.f34540a]));
        }
        return new C7860S(aVar2.m6738k());
    }

    /* JADX WARN: Code duplicated, block: B:11:0x000f  */
    /* JADX INFO: renamed from: c */
    public static Point m11306c(boolean z8, int i8, int i9, int i10, int i11) {
        if (z8) {
            if ((i10 > i11) == (i8 > i9)) {
                i9 = i8;
                i8 = i9;
            }
        } else {
            i9 = i8;
            i8 = i9;
        }
        int i12 = i10 * i8;
        int i13 = i11 * i9;
        return i12 >= i13 ? new Point(i9, AbstractC0144e0.m402k(i13, i10)) : new Point(AbstractC0144e0.m402k(i12, i11), i8);
    }
}
