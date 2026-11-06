package p337k1;

import java.nio.ByteBuffer;
import java.util.Arrays;
import p010B0.C0118I;
import p086J4.AbstractC1315o;
import p319i1.AbstractC6294f;
import p319i1.C6292d;
import p463y0.C7847E;

/* JADX INFO: renamed from: k1.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6516b extends AbstractC6294f {
    @Override // p319i1.AbstractC6294f
    /* JADX INFO: renamed from: b */
    protected C7847E mo31217b(C6292d c6292d, ByteBuffer byteBuffer) {
        return new C7847E(m31867c(new C0118I(byteBuffer.array(), byteBuffer.limit())));
    }

    /* JADX INFO: renamed from: c */
    public C6515a m31867c(C0118I c0118i) {
        return new C6515a((String) AbstractC1315o.m5662p(c0118i.m153N()), (String) AbstractC1315o.m5662p(c0118i.m153N()), c0118i.m152M(), c0118i.m152M(), Arrays.copyOfRange(c0118i.m175g(), c0118i.m177h(), c0118i.m182l()));
    }
}
