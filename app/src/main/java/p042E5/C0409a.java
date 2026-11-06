package p042E5;

import p377o5.C6792c;
import p377o5.InterfaceC6793d;
import p377o5.InterfaceC6794e;
import p387p5.InterfaceC6910a;
import p387p5.InterfaceC6911b;

/* JADX INFO: renamed from: E5.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0409a implements InterfaceC6910a {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC6910a f1712a = new C0409a();

    /* JADX INFO: renamed from: E5.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a implements InterfaceC6793d {

        /* JADX INFO: renamed from: a */
        static final a f1713a = new a();

        /* JADX INFO: renamed from: b */
        private static final C6792c f1714b = C6792c.m32483d("rolloutId");

        /* JADX INFO: renamed from: c */
        private static final C6792c f1715c = C6792c.m32483d("variantId");

        /* JADX INFO: renamed from: d */
        private static final C6792c f1716d = C6792c.m32483d("parameterKey");

        /* JADX INFO: renamed from: e */
        private static final C6792c f1717e = C6792c.m32483d("parameterValue");

        /* JADX INFO: renamed from: f */
        private static final C6792c f1718f = C6792c.m32483d("templateVersion");

        private a() {
        }

        @Override // p377o5.InterfaceC6793d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo1886a(AbstractC0412d abstractC0412d, InterfaceC6794e interfaceC6794e) {
            interfaceC6794e.mo32488a(f1714b, abstractC0412d.mo1890d());
            interfaceC6794e.mo32488a(f1715c, abstractC0412d.mo1892f());
            interfaceC6794e.mo32488a(f1716d, abstractC0412d.mo1888b());
            interfaceC6794e.mo32488a(f1717e, abstractC0412d.mo1889c());
            interfaceC6794e.mo32490e(f1718f, abstractC0412d.mo1891e());
        }
    }

    private C0409a() {
    }

    @Override // p387p5.InterfaceC6910a
    /* JADX INFO: renamed from: a */
    public void mo1885a(InterfaceC6911b interfaceC6911b) {
        a aVar = a.f1713a;
        interfaceC6911b.mo32807a(AbstractC0412d.class, aVar);
        interfaceC6911b.mo32807a(C0410b.class, aVar);
    }
}
