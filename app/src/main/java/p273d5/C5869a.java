package p273d5;

import p377o5.C6792c;
import p377o5.InterfaceC6793d;
import p377o5.InterfaceC6794e;
import p387p5.InterfaceC6910a;
import p387p5.InterfaceC6911b;

/* JADX INFO: renamed from: d5.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5869a implements InterfaceC6910a {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC6910a f26296a = new C5869a();

    /* JADX INFO: renamed from: d5.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a implements InterfaceC6793d {

        /* JADX INFO: renamed from: a */
        static final a f26297a = new a();

        /* JADX INFO: renamed from: b */
        private static final C6792c f26298b = C6792c.m32483d("rolloutId");

        /* JADX INFO: renamed from: c */
        private static final C6792c f26299c = C6792c.m32483d("parameterKey");

        /* JADX INFO: renamed from: d */
        private static final C6792c f26300d = C6792c.m32483d("parameterValue");

        /* JADX INFO: renamed from: e */
        private static final C6792c f26301e = C6792c.m32483d("variantId");

        /* JADX INFO: renamed from: f */
        private static final C6792c f26302f = C6792c.m32483d("templateVersion");

        private a() {
        }

        @Override // p377o5.InterfaceC6793d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo1886a(AbstractC5878j abstractC5878j, InterfaceC6794e interfaceC6794e) {
            interfaceC6794e.mo32488a(f26298b, abstractC5878j.mo29440e());
            interfaceC6794e.mo32488a(f26299c, abstractC5878j.mo29438c());
            interfaceC6794e.mo32488a(f26300d, abstractC5878j.mo29439d());
            interfaceC6794e.mo32488a(f26301e, abstractC5878j.mo29442g());
            interfaceC6794e.mo32490e(f26302f, abstractC5878j.mo29441f());
        }
    }

    private C5869a() {
    }

    @Override // p387p5.InterfaceC6910a
    /* JADX INFO: renamed from: a */
    public void mo1885a(InterfaceC6911b interfaceC6911b) {
        a aVar = a.f26297a;
        interfaceC6911b.mo32807a(AbstractC5878j.class, aVar);
        interfaceC6911b.mo32807a(C5870b.class, aVar);
    }
}
