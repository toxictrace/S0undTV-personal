package p329j2;

import java.util.List;
import p402r2.C7114n;
import p402r2.C7123w;

/* JADX INFO: renamed from: j2.A */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC6411A {

    /* JADX INFO: renamed from: a */
    public static final a f28358a = a.f28359a;

    /* JADX INFO: renamed from: j2.A$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ a f28359a = new a();

        private a() {
        }

        /* JADX INFO: renamed from: c */
        public static /* synthetic */ InterfaceC6411A m31524c(a aVar, boolean z8, int i8, Object obj) {
            if ((i8 & 1) != 0) {
                z8 = true;
            }
            return aVar.m31526b(z8);
        }

        /* JADX INFO: renamed from: a */
        public final InterfaceC6411A m31525a() {
            return m31524c(this, false, 1, null);
        }

        /* JADX INFO: renamed from: b */
        public final InterfaceC6411A m31526b(boolean z8) {
            C6412B c6412b = new C6412B();
            return z8 ? new C6413C(c6412b) : c6412b;
        }
    }

    /* JADX INFO: renamed from: a */
    C6462y mo31520a(C7123w c7123w);

    /* JADX INFO: renamed from: b */
    boolean mo31521b(C7114n c7114n);

    /* JADX INFO: renamed from: c */
    C6462y mo31522c(C7114n c7114n);

    /* JADX INFO: renamed from: d */
    C6462y mo31523d(C7114n c7114n);

    List remove(String str);
}
