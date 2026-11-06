package p306g8;

import p296f8.InterfaceC6141g;
import p296f8.InterfaceC6142h;

/* JADX INFO: renamed from: g8.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6245a {

    /* JADX INFO: renamed from: c */
    private static final AbstractC6245a f27883c;

    /* JADX INFO: renamed from: a */
    public final InterfaceC6141g f27884a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC6142h f27885b;

    static {
        f27883c = AbstractC6246b.m31021c() ? AbstractC6246b.m31020b() : null;
    }

    public AbstractC6245a(InterfaceC6141g interfaceC6141g, InterfaceC6142h interfaceC6142h) {
        this.f27884a = interfaceC6141g;
        this.f27885b = interfaceC6142h;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m31017a() {
        return f27883c != null;
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC6245a m31018b() {
        return f27883c;
    }
}
