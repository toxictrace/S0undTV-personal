package p328j1;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import p010B0.C0115F;
import p319i1.AbstractC6294f;
import p319i1.C6292d;
import p463y0.C7847E;

/* JADX INFO: renamed from: j1.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6410b extends AbstractC6294f {
    /* JADX INFO: renamed from: c */
    private static C7847E m31519c(C0115F c0115f) {
        c0115f.m125r(12);
        int iM111d = (c0115f.m111d() + c0115f.m115h(12)) - 4;
        c0115f.m125r(44);
        c0115f.m126s(c0115f.m115h(12));
        c0115f.m125r(16);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String strM119l = null;
            if (c0115f.m111d() >= iM111d) {
                break;
            }
            c0115f.m125r(48);
            int iM115h = c0115f.m115h(8);
            c0115f.m125r(4);
            int iM111d2 = c0115f.m111d() + c0115f.m115h(12);
            String strM119l2 = null;
            while (c0115f.m111d() < iM111d2) {
                int iM115h2 = c0115f.m115h(8);
                int iM115h3 = c0115f.m115h(8);
                int iM111d3 = c0115f.m111d() + iM115h3;
                if (iM115h2 == 2) {
                    int iM115h4 = c0115f.m115h(16);
                    c0115f.m125r(8);
                    if (iM115h4 == 3) {
                        while (c0115f.m111d() < iM111d3) {
                            strM119l = c0115f.m119l(c0115f.m115h(8), StandardCharsets.US_ASCII);
                            int iM115h5 = c0115f.m115h(8);
                            for (int i8 = 0; i8 < iM115h5; i8++) {
                                c0115f.m126s(c0115f.m115h(8));
                            }
                        }
                    }
                } else if (iM115h2 == 21) {
                    strM119l2 = c0115f.m119l(iM115h3, StandardCharsets.US_ASCII);
                }
                c0115f.m123p(iM111d3 * 8);
            }
            c0115f.m123p(iM111d2 * 8);
            if (strM119l != null && strM119l2 != null) {
                arrayList.add(new C6409a(iM115h, strM119l + strM119l2));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new C7847E(arrayList);
    }

    @Override // p319i1.AbstractC6294f
    /* JADX INFO: renamed from: b */
    protected C7847E mo31217b(C6292d c6292d, ByteBuffer byteBuffer) {
        if (byteBuffer.get() == 116) {
            return m31519c(new C0115F(byteBuffer.array(), byteBuffer.limit()));
        }
        return null;
    }
}
