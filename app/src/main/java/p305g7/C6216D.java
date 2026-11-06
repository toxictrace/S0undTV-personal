package p305g7;

import p361m7.InterfaceC6677b;
import p361m7.InterfaceC6678c;
import p361m7.InterfaceC6679d;
import p361m7.InterfaceC6680e;
import p361m7.InterfaceC6681f;
import p361m7.InterfaceC6682g;

/* JADX INFO: renamed from: g7.D */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C6216D {
    /* JADX INFO: renamed from: b */
    public InterfaceC6677b m30961b(Class cls) {
        return new C6224f(cls);
    }

    /* JADX INFO: renamed from: c */
    public InterfaceC6678c m30962c(Class cls, String str) {
        return new C6234p(cls, str);
    }

    /* JADX INFO: renamed from: g */
    public String m30966g(InterfaceC6228j interfaceC6228j) {
        String string = interfaceC6228j.getClass().getGenericInterfaces()[0].toString();
        return string.startsWith("kotlin.jvm.functions.") ? string.substring(21) : string;
    }

    /* JADX INFO: renamed from: h */
    public String m30967h(AbstractC6233o abstractC6233o) {
        return m30966g(abstractC6233o);
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC6679d m30960a(AbstractC6229k abstractC6229k) {
        return abstractC6229k;
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC6680e m30963d(AbstractC6235q abstractC6235q) {
        return abstractC6235q;
    }

    /* JADX INFO: renamed from: e */
    public InterfaceC6681f m30964e(AbstractC6237s abstractC6237s) {
        return abstractC6237s;
    }

    /* JADX INFO: renamed from: f */
    public InterfaceC6682g m30965f(AbstractC6239u abstractC6239u) {
        return abstractC6239u;
    }
}
