package p412s3;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: s3.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7232b extends AbstractC7233c {
    public C7232b(C7239i c7239i, AbstractC7234d abstractC7234d, long j8, int i8) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(abstractC7234d.f31382a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long j9 = j8 + ((long) (i8 * 16));
        this.f31380a = c7239i.m34038r(byteBufferAllocate, j9);
        this.f31381b = c7239i.m34038r(byteBufferAllocate, j9 + 8);
    }
}
