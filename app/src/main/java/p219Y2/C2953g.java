package p219Y2;

import java.io.InputStream;
import java.net.URL;
import p156R2.C2256i;
import p210X2.C2801h;
import p210X2.C2811r;
import p210X2.InterfaceC2807n;
import p210X2.InterfaceC2808o;

/* JADX INFO: renamed from: Y2.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2953g implements InterfaceC2807n {

    /* JADX INFO: renamed from: a */
    private final InterfaceC2807n f12406a;

    /* JADX INFO: renamed from: Y2.g$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a implements InterfaceC2808o {
        @Override // p210X2.InterfaceC2808o
        /* JADX INFO: renamed from: c */
        public InterfaceC2807n mo13211c(C2811r c2811r) {
            return new C2953g(c2811r.m13283d(C2801h.class, InputStream.class));
        }
    }

    public C2953g(InterfaceC2807n interfaceC2807n) {
        this.f12406a = interfaceC2807n;
    }

    @Override // p210X2.InterfaceC2807n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC2807n.a mo13207b(URL url, int i8, int i9, C2256i c2256i) {
        return this.f12406a.mo13207b(new C2801h(url), i8, i9, c2256i);
    }

    @Override // p210X2.InterfaceC2807n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo13206a(URL url) {
        return true;
    }
}
