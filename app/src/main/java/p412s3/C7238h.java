package p412s3;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: s3.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7238h extends AbstractC7234d {

    /* JADX INFO: renamed from: j */
    private final C7239i f31397j;

    public C7238h(boolean z8, C7239i c7239i) {
        this.f31382a = z8;
        this.f31397j = c7239i;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(z8 ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        this.f31383b = c7239i.m34037n(byteBufferAllocate, 16L);
        this.f31384c = c7239i.m34038r(byteBufferAllocate, 32L);
        this.f31385d = c7239i.m34038r(byteBufferAllocate, 40L);
        this.f31386e = c7239i.m34037n(byteBufferAllocate, 54L);
        this.f31387f = c7239i.m34037n(byteBufferAllocate, 56L);
        this.f31388g = c7239i.m34037n(byteBufferAllocate, 58L);
        this.f31389h = c7239i.m34037n(byteBufferAllocate, 60L);
        this.f31390i = c7239i.m34037n(byteBufferAllocate, 62L);
    }

    @Override // p412s3.AbstractC7234d
    /* JADX INFO: renamed from: a */
    public AbstractC7233c mo34028a(long j8, int i8) {
        return new C7232b(this.f31397j, this, j8, i8);
    }

    @Override // p412s3.AbstractC7234d
    /* JADX INFO: renamed from: b */
    public AbstractC7235e mo34029b(long j8) {
        return new C7241k(this.f31397j, this, j8);
    }

    @Override // p412s3.AbstractC7234d
    /* JADX INFO: renamed from: c */
    public AbstractC7236f mo34030c(int i8) {
        return new C7243m(this.f31397j, this, i8);
    }
}
