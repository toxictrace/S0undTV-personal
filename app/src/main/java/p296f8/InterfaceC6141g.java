package p296f8;

import java.util.logging.Level;
import p306g8.AbstractC6245a;

/* JADX INFO: renamed from: f8.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC6141g {

    /* JADX INFO: renamed from: f8.g$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static InterfaceC6141g m30740a() {
            return AbstractC6245a.m31017a() ? AbstractC6245a.m31018b().f27884a : new b();
        }
    }

    /* JADX INFO: renamed from: f8.g$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class b implements InterfaceC6141g {
        @Override // p296f8.InterfaceC6141g
        /* JADX INFO: renamed from: a */
        public void mo30738a(Level level, String str) {
            System.out.println("[" + level + "] " + str);
        }

        @Override // p296f8.InterfaceC6141g
        /* JADX INFO: renamed from: b */
        public void mo30739b(Level level, String str, Throwable th) {
            System.out.println("[" + level + "] " + str);
            th.printStackTrace(System.out);
        }
    }

    /* JADX INFO: renamed from: a */
    void mo30738a(Level level, String str);

    /* JADX INFO: renamed from: b */
    void mo30739b(Level level, String str, Throwable th);
}
