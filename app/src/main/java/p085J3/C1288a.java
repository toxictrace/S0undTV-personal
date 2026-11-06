package p085J3;

import java.util.Arrays;

/* JADX INFO: renamed from: J3.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C1288a extends AbstractC1293f {

    /* JADX INFO: renamed from: a */
    private final Iterable f5126a;

    /* JADX INFO: renamed from: b */
    private final byte[] f5127b;

    /* JADX INFO: renamed from: J3.a$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC1293f.a {

        /* JADX INFO: renamed from: a */
        private Iterable f5128a;

        /* JADX INFO: renamed from: b */
        private byte[] f5129b;

        b() {
        }

        @Override // p085J3.AbstractC1293f.a
        /* JADX INFO: renamed from: a */
        public AbstractC1293f mo5555a() {
            String str = "";
            if (this.f5128a == null) {
                str = " events";
            }
            if (str.isEmpty()) {
                return new C1288a(this.f5128a, this.f5129b);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // p085J3.AbstractC1293f.a
        /* JADX INFO: renamed from: b */
        public AbstractC1293f.a mo5556b(Iterable iterable) {
            if (iterable == null) {
                throw new NullPointerException("Null events");
            }
            this.f5128a = iterable;
            return this;
        }

        @Override // p085J3.AbstractC1293f.a
        /* JADX INFO: renamed from: c */
        public AbstractC1293f.a mo5557c(byte[] bArr) {
            this.f5129b = bArr;
            return this;
        }
    }

    @Override // p085J3.AbstractC1293f
    /* JADX INFO: renamed from: b */
    public Iterable mo5553b() {
        return this.f5126a;
    }

    @Override // p085J3.AbstractC1293f
    /* JADX INFO: renamed from: c */
    public byte[] mo5554c() {
        return this.f5127b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1293f) {
            AbstractC1293f abstractC1293f = (AbstractC1293f) obj;
            if (this.f5126a.equals(abstractC1293f.mo5553b())) {
                if (Arrays.equals(this.f5127b, abstractC1293f instanceof C1288a ? ((C1288a) abstractC1293f).f5127b : abstractC1293f.mo5554c())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f5126a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f5127b);
    }

    public String toString() {
        return "BackendRequest{events=" + this.f5126a + ", extras=" + Arrays.toString(this.f5127b) + "}";
    }

    private C1288a(Iterable iterable, byte[] bArr) {
        this.f5126a = iterable;
        this.f5127b = bArr;
    }
}
