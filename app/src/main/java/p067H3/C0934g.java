package p067H3;

import java.util.Arrays;

/* JADX INFO: renamed from: H3.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C0934g extends AbstractC0944q {

    /* JADX INFO: renamed from: a */
    private final byte[] f3682a;

    /* JADX INFO: renamed from: b */
    private final byte[] f3683b;

    /* JADX INFO: renamed from: H3.g$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC0944q.a {

        /* JADX INFO: renamed from: a */
        private byte[] f3684a;

        /* JADX INFO: renamed from: b */
        private byte[] f3685b;

        b() {
        }

        @Override // p067H3.AbstractC0944q.a
        /* JADX INFO: renamed from: a */
        public AbstractC0944q mo4097a() {
            return new C0934g(this.f3684a, this.f3685b);
        }

        @Override // p067H3.AbstractC0944q.a
        /* JADX INFO: renamed from: b */
        public AbstractC0944q.a mo4098b(byte[] bArr) {
            this.f3684a = bArr;
            return this;
        }

        @Override // p067H3.AbstractC0944q.a
        /* JADX INFO: renamed from: c */
        public AbstractC0944q.a mo4099c(byte[] bArr) {
            this.f3685b = bArr;
            return this;
        }
    }

    @Override // p067H3.AbstractC0944q
    /* JADX INFO: renamed from: b */
    public byte[] mo4095b() {
        return this.f3682a;
    }

    @Override // p067H3.AbstractC0944q
    /* JADX INFO: renamed from: c */
    public byte[] mo4096c() {
        return this.f3683b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC0944q) {
            AbstractC0944q abstractC0944q = (AbstractC0944q) obj;
            boolean z8 = abstractC0944q instanceof C0934g;
            if (Arrays.equals(this.f3682a, z8 ? ((C0934g) abstractC0944q).f3682a : abstractC0944q.mo4095b())) {
                if (Arrays.equals(this.f3683b, z8 ? ((C0934g) abstractC0944q).f3683b : abstractC0944q.mo4096c())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return ((Arrays.hashCode(this.f3682a) ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f3683b);
    }

    public String toString() {
        return "ExperimentIds{clearBlob=" + Arrays.toString(this.f3682a) + ", encryptedBlob=" + Arrays.toString(this.f3683b) + "}";
    }

    private C0934g(byte[] bArr, byte[] bArr2) {
        this.f3682a = bArr;
        this.f3683b = bArr2;
    }
}
