package p405r5;

/* JADX INFO: renamed from: r5.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7137a {

    /* JADX INFO: renamed from: a */
    private int f31103a;

    /* JADX INFO: renamed from: b */
    private InterfaceC7140d.a f31104b = InterfaceC7140d.a.DEFAULT;

    /* JADX INFO: renamed from: r5.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a implements InterfaceC7140d {

        /* JADX INFO: renamed from: a */
        private final int f31105a;

        /* JADX INFO: renamed from: b */
        private final InterfaceC7140d.a f31106b;

        a(int i8, InterfaceC7140d.a aVar) {
            this.f31105a = i8;
            this.f31106b = aVar;
        }

        @Override // java.lang.annotation.Annotation
        public Class annotationType() {
            return InterfaceC7140d.class;
        }

        @Override // java.lang.annotation.Annotation
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof InterfaceC7140d)) {
                return false;
            }
            InterfaceC7140d interfaceC7140d = (InterfaceC7140d) obj;
            return this.f31105a == interfaceC7140d.tag() && this.f31106b.equals(interfaceC7140d.intEncoding());
        }

        @Override // java.lang.annotation.Annotation
        public int hashCode() {
            return (14552422 ^ this.f31105a) + (this.f31106b.hashCode() ^ 2041407134);
        }

        @Override // p405r5.InterfaceC7140d
        public InterfaceC7140d.a intEncoding() {
            return this.f31106b;
        }

        @Override // p405r5.InterfaceC7140d
        public int tag() {
            return this.f31105a;
        }

        @Override // java.lang.annotation.Annotation
        public String toString() {
            return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f31105a + "intEncoding=" + this.f31106b + ')';
        }
    }

    /* JADX INFO: renamed from: b */
    public static C7137a m33645b() {
        return new C7137a();
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC7140d m33646a() {
        return new a(this.f31103a, this.f31104b);
    }

    /* JADX INFO: renamed from: c */
    public C7137a m33647c(int i8) {
        this.f31103a = i8;
        return this;
    }
}
