package p060G5;

import p223Y6.AbstractC2981b;
import p223Y6.InterfaceC2980a;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: G5.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0732c {

    /* JADX INFO: renamed from: G5.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum a {
        CRASHLYTICS,
        PERFORMANCE,
        MATT_SAYS_HI;


        /* JADX INFO: renamed from: r */
        private static final /* synthetic */ InterfaceC2980a f3190r = AbstractC2981b.m13799a(m3455b());
    }

    /* JADX INFO: renamed from: G5.c$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private final String f3191a;

        public b(String str) {
            AbstractC6232n.m31003e(str, "sessionId");
            this.f3191a = str;
        }

        /* JADX INFO: renamed from: a */
        public final String m3456a() {
            return this.f3191a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && AbstractC6232n.m30999a(this.f3191a, ((b) obj).f3191a);
        }

        public int hashCode() {
            return this.f3191a.hashCode();
        }

        public String toString() {
            return "SessionDetails(sessionId=" + this.f3191a + ')';
        }
    }

    /* JADX INFO: renamed from: a */
    boolean mo3452a();

    /* JADX INFO: renamed from: b */
    a mo3453b();

    /* JADX INFO: renamed from: c */
    void mo3454c(b bVar);
}
