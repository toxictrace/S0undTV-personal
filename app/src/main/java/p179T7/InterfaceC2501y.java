package p179T7;

import java.util.List;
import p276d8.InterfaceC5924g;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: T7.y */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC2501y {

    /* JADX INFO: renamed from: a */
    public static final a f10674a = a.f10676a;

    /* JADX INFO: renamed from: b */
    public static final InterfaceC2501y f10675b = new a.C8060a();

    /* JADX INFO: renamed from: T7.y$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ a f10676a = new a();

        /* JADX INFO: renamed from: T7.y$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        private static final class C8060a implements InterfaceC2501y {
            @Override // p179T7.InterfaceC2501y
            /* JADX INFO: renamed from: a */
            public boolean mo11942a(int i8, List list) {
                AbstractC6232n.m31003e(list, "requestHeaders");
                return true;
            }

            @Override // p179T7.InterfaceC2501y
            /* JADX INFO: renamed from: b */
            public boolean mo11943b(int i8, List list, boolean z8) {
                AbstractC6232n.m31003e(list, "responseHeaders");
                return true;
            }

            @Override // p179T7.InterfaceC2501y
            /* JADX INFO: renamed from: c */
            public void mo11944c(int i8, EnumC2478b enumC2478b) {
                AbstractC6232n.m31003e(enumC2478b, "errorCode");
            }

            @Override // p179T7.InterfaceC2501y
            /* JADX INFO: renamed from: d */
            public boolean mo11945d(int i8, InterfaceC5924g interfaceC5924g, int i9, boolean z8) {
                AbstractC6232n.m31003e(interfaceC5924g, "source");
                interfaceC5924g.skip(i9);
                return true;
            }
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    boolean mo11942a(int i8, List list);

    /* JADX INFO: renamed from: b */
    boolean mo11943b(int i8, List list, boolean z8);

    /* JADX INFO: renamed from: c */
    void mo11944c(int i8, EnumC2478b enumC2478b);

    /* JADX INFO: renamed from: d */
    boolean mo11945d(int i8, InterfaceC5924g interfaceC5924g, int i9, boolean z8);
}
