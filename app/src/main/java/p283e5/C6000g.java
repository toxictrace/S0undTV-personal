package p283e5;

import java.util.Arrays;

/* JADX INFO: renamed from: e5.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6000g extends AbstractC5992F.d.b {

    /* JADX INFO: renamed from: a */
    private final String f26891a;

    /* JADX INFO: renamed from: b */
    private final byte[] f26892b;

    /* JADX INFO: renamed from: e5.g$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC5992F.d.b.a {

        /* JADX INFO: renamed from: a */
        private String f26893a;

        /* JADX INFO: renamed from: b */
        private byte[] f26894b;

        b() {
        }

        @Override // p283e5.AbstractC5992F.d.b.a
        /* JADX INFO: renamed from: a */
        public AbstractC5992F.d.b mo30142a() {
            byte[] bArr;
            String str = this.f26893a;
            if (str != null && (bArr = this.f26894b) != null) {
                return new C6000g(str, bArr);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f26893a == null) {
                sb.append(" filename");
            }
            if (this.f26894b == null) {
                sb.append(" contents");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // p283e5.AbstractC5992F.d.b.a
        /* JADX INFO: renamed from: b */
        public AbstractC5992F.d.b.a mo30143b(byte[] bArr) {
            if (bArr == null) {
                throw new NullPointerException("Null contents");
            }
            this.f26894b = bArr;
            return this;
        }

        @Override // p283e5.AbstractC5992F.d.b.a
        /* JADX INFO: renamed from: c */
        public AbstractC5992F.d.b.a mo30144c(String str) {
            if (str == null) {
                throw new NullPointerException("Null filename");
            }
            this.f26893a = str;
            return this;
        }
    }

    @Override // p283e5.AbstractC5992F.d.b
    /* JADX INFO: renamed from: b */
    public byte[] mo30140b() {
        return this.f26892b;
    }

    @Override // p283e5.AbstractC5992F.d.b
    /* JADX INFO: renamed from: c */
    public String mo30141c() {
        return this.f26891a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC5992F.d.b) {
            AbstractC5992F.d.b bVar = (AbstractC5992F.d.b) obj;
            if (this.f26891a.equals(bVar.mo30141c())) {
                if (Arrays.equals(this.f26892b, bVar instanceof C6000g ? ((C6000g) bVar).f26892b : bVar.mo30140b())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f26891a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f26892b);
    }

    public String toString() {
        return "File{filename=" + this.f26891a + ", contents=" + Arrays.toString(this.f26892b) + "}";
    }

    private C6000g(String str, byte[] bArr) {
        this.f26891a = str;
        this.f26892b = bArr;
    }
}
