package p305g7;

import p361m7.InterfaceC6677b;
import p361m7.InterfaceC6678c;
import p361m7.InterfaceC6679d;
import p361m7.InterfaceC6680e;
import p361m7.InterfaceC6681f;
import p361m7.InterfaceC6682g;

/* JADX INFO: renamed from: g7.C */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6215C {

    /* JADX INFO: renamed from: a */
    private static final C6216D f27850a;

    /* JADX INFO: renamed from: b */
    private static final InterfaceC6677b[] f27851b;

    static {
        C6216D c6216d = null;
        try {
            c6216d = (C6216D) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (c6216d == null) {
            c6216d = new C6216D();
        }
        f27850a = c6216d;
        f27851b = new InterfaceC6677b[0];
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC6679d m30952a(AbstractC6229k abstractC6229k) {
        return f27850a.m30960a(abstractC6229k);
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC6677b m30953b(Class cls) {
        return f27850a.m30961b(cls);
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC6678c m30954c(Class cls) {
        return f27850a.m30962c(cls, "");
    }

    /* JADX INFO: renamed from: d */
    public static InterfaceC6680e m30955d(AbstractC6235q abstractC6235q) {
        return f27850a.m30963d(abstractC6235q);
    }

    /* JADX INFO: renamed from: e */
    public static InterfaceC6681f m30956e(AbstractC6237s abstractC6237s) {
        return f27850a.m30964e(abstractC6237s);
    }

    /* JADX INFO: renamed from: f */
    public static InterfaceC6682g m30957f(AbstractC6239u abstractC6239u) {
        return f27850a.m30965f(abstractC6239u);
    }

    /* JADX INFO: renamed from: g */
    public static String m30958g(InterfaceC6228j interfaceC6228j) {
        return f27850a.m30966g(interfaceC6228j);
    }

    /* JADX INFO: renamed from: h */
    public static String m30959h(AbstractC6233o abstractC6233o) {
        return f27850a.m30967h(abstractC6233o);
    }
}
