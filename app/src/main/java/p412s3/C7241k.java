package p412s3;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: s3.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7241k extends AbstractC7235e {
    public C7241k(C7239i c7239i, AbstractC7234d abstractC7234d, long j8) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(abstractC7234d.f31382a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long j9 = abstractC7234d.f31384c + (j8 * ((long) abstractC7234d.f31386e));
        this.f31391a = c7239i.m34032J(byteBufferAllocate, j9);
        this.f31392b = c7239i.m34038r(byteBufferAllocate, 8 + j9);
        this.f31393c = c7239i.m34038r(byteBufferAllocate, 16 + j9);
        this.f31394d = c7239i.m34038r(byteBufferAllocate, j9 + 40);
    }
}
