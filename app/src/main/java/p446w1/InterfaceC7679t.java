package p446w1;

import p010B0.InterfaceC0157l;
import p463y0.C7889x;

/* JADX INFO: renamed from: w1.t */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC7679t {

    /* JADX INFO: renamed from: w1.t$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface a {

        /* JADX INFO: renamed from: a */
        public static final a f32964a = new C8176a();

        /* JADX INFO: renamed from: w1.t$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class C8176a implements a {
            C8176a() {
            }

            @Override // p446w1.InterfaceC7679t.a
            /* JADX INFO: renamed from: a */
            public boolean mo35333a(C7889x c7889x) {
                return false;
            }

            @Override // p446w1.InterfaceC7679t.a
            /* JADX INFO: renamed from: b */
            public InterfaceC7679t mo35334b(C7889x c7889x) {
                throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
            }

            @Override // p446w1.InterfaceC7679t.a
            /* JADX INFO: renamed from: c */
            public int mo35335c(C7889x c7889x) {
                return 1;
            }
        }

        /* JADX INFO: renamed from: a */
        boolean mo35333a(C7889x c7889x);

        /* JADX INFO: renamed from: b */
        InterfaceC7679t mo35334b(C7889x c7889x);

        /* JADX INFO: renamed from: c */
        int mo35335c(C7889x c7889x);
    }

    /* JADX INFO: renamed from: w1.t$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class b {

        /* JADX INFO: renamed from: c */
        private static final b f32965c = new b(-9223372036854775807L, false);

        /* JADX INFO: renamed from: a */
        public final long f32966a;

        /* JADX INFO: renamed from: b */
        public final boolean f32967b;

        private b(long j8, boolean z8) {
            this.f32966a = j8;
            this.f32967b = z8;
        }

        /* JADX INFO: renamed from: b */
        public static b m35358b() {
            return f32965c;
        }

        /* JADX INFO: renamed from: c */
        public static b m35359c(long j8) {
            return new b(j8, true);
        }
    }

    /* JADX INFO: renamed from: a */
    InterfaceC7670k mo51a(byte[] bArr, int i8, int i9);

    /* JADX INFO: renamed from: b */
    void mo52b(byte[] bArr, int i8, int i9, b bVar, InterfaceC0157l interfaceC0157l);

    /* JADX INFO: renamed from: c */
    int mo53c();

    void reset();
}
