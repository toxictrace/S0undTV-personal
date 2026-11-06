package p412s3;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: s3.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7243m extends AbstractC7236f {
    public C7243m(C7239i c7239i, AbstractC7234d abstractC7234d, int i8) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(abstractC7234d.f31382a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        this.f31395a = c7239i.m34032J(byteBufferAllocate, abstractC7234d.f31385d + ((long) (i8 * abstractC7234d.f31388g)) + 44);
    }
}
