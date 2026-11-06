package p238a3;

import android.graphics.Bitmap;
import java.io.IOException;
import java.io.InputStream;
import p156R2.C2256i;
import p156R2.InterfaceC2258k;
import p174T2.InterfaceC2453x;
import p183U2.InterfaceC2529b;
import p183U2.InterfaceC2531d;
import p366n3.C6718d;
import p366n3.C6723i;

/* JADX INFO: renamed from: a3.c0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3180c0 implements InterfaceC2258k {

    /* JADX INFO: renamed from: a */
    private final C3205v f13005a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC2529b f13006b;

    /* JADX INFO: renamed from: a3.c0$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a implements C3205v.b {

        /* JADX INFO: renamed from: a */
        private final C3176a0 f13007a;

        /* JADX INFO: renamed from: b */
        private final C6718d f13008b;

        a(C3176a0 c3176a0, C6718d c6718d) {
            this.f13007a = c3176a0;
            this.f13008b = c6718d;
        }

        @Override // p238a3.C3205v.b
        /* JADX INFO: renamed from: a */
        public void mo10117a(InterfaceC2531d interfaceC2531d, Bitmap bitmap) throws IOException {
            IOException iOExceptionM32279a = this.f13008b.m32279a();
            if (iOExceptionM32279a != null) {
                if (bitmap == null) {
                    throw iOExceptionM32279a;
                }
                interfaceC2531d.mo12062d(bitmap);
                throw iOExceptionM32279a;
            }
        }

        @Override // p238a3.C3205v.b
        /* JADX INFO: renamed from: b */
        public void mo10118b() {
            this.f13007a.m14357b();
        }
    }

    public C3180c0(C3205v c3205v, InterfaceC2529b interfaceC2529b) {
        this.f13005a = c3205v;
        this.f13006b = interfaceC2529b;
    }

    @Override // p156R2.InterfaceC2258k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC2453x mo10067b(InputStream inputStream, int i8, int i9, C2256i c2256i) {
        boolean z8;
        C3176a0 c3176a0;
        if (inputStream instanceof C3176a0) {
            c3176a0 = (C3176a0) inputStream;
            z8 = false;
        } else {
            z8 = true;
            c3176a0 = new C3176a0(inputStream, this.f13006b);
        }
        C6718d c6718dM32278b = C6718d.m32278b(c3176a0);
        try {
            return this.f13005a.m14482f(new C6723i(c6718dM32278b), i8, i9, c2256i, new a(c3176a0, c6718dM32278b));
        } finally {
            c6718dM32278b.m32280c();
            if (z8) {
                c3176a0.m14358c();
            }
        }
    }

    @Override // p156R2.InterfaceC2258k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo10066a(InputStream inputStream, C2256i c2256i) {
        return this.f13005a.m14485p(inputStream);
    }
}
