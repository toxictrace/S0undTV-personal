package p076I3;

import java.util.Arrays;
import p058G3.EnumC0705e;

/* JADX INFO: renamed from: I3.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C1117d extends AbstractC1129p {

    /* JADX INFO: renamed from: a */
    private final String f4476a;

    /* JADX INFO: renamed from: b */
    private final byte[] f4477b;

    /* JADX INFO: renamed from: c */
    private final EnumC0705e f4478c;

    /* JADX INFO: renamed from: I3.d$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC1129p.a {

        /* JADX INFO: renamed from: a */
        private String f4479a;

        /* JADX INFO: renamed from: b */
        private byte[] f4480b;

        /* JADX INFO: renamed from: c */
        private EnumC0705e f4481c;

        b() {
        }

        @Override // p076I3.AbstractC1129p.a
        /* JADX INFO: renamed from: a */
        public AbstractC1129p mo5034a() {
            String str = "";
            if (this.f4479a == null) {
                str = " backendName";
            }
            if (this.f4481c == null) {
                str = str + " priority";
            }
            if (str.isEmpty()) {
                return new C1117d(this.f4479a, this.f4480b, this.f4481c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // p076I3.AbstractC1129p.a
        /* JADX INFO: renamed from: b */
        public AbstractC1129p.a mo5035b(String str) {
            if (str == null) {
                throw new NullPointerException("Null backendName");
            }
            this.f4479a = str;
            return this;
        }

        @Override // p076I3.AbstractC1129p.a
        /* JADX INFO: renamed from: c */
        public AbstractC1129p.a mo5036c(byte[] bArr) {
            this.f4480b = bArr;
            return this;
        }

        @Override // p076I3.AbstractC1129p.a
        /* JADX INFO: renamed from: d */
        public AbstractC1129p.a mo5037d(EnumC0705e enumC0705e) {
            if (enumC0705e == null) {
                throw new NullPointerException("Null priority");
            }
            this.f4481c = enumC0705e;
            return this;
        }
    }

    @Override // p076I3.AbstractC1129p
    /* JADX INFO: renamed from: b */
    public String mo5031b() {
        return this.f4476a;
    }

    @Override // p076I3.AbstractC1129p
    /* JADX INFO: renamed from: c */
    public byte[] mo5032c() {
        return this.f4477b;
    }

    @Override // p076I3.AbstractC1129p
    /* JADX INFO: renamed from: d */
    public EnumC0705e mo5033d() {
        return this.f4478c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1129p) {
            AbstractC1129p abstractC1129p = (AbstractC1129p) obj;
            if (this.f4476a.equals(abstractC1129p.mo5031b())) {
                if (Arrays.equals(this.f4477b, abstractC1129p instanceof C1117d ? ((C1117d) abstractC1129p).f4477b : abstractC1129p.mo5032c()) && this.f4478c.equals(abstractC1129p.mo5033d())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f4476a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f4477b)) * 1000003) ^ this.f4478c.hashCode();
    }

    private C1117d(String str, byte[] bArr, EnumC0705e enumC0705e) {
        this.f4476a = str;
        this.f4477b = bArr;
        this.f4478c = enumC0705e;
    }
}
