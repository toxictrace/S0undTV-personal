package p281e3;

import android.graphics.Bitmap;
import p129O2.InterfaceC1777a;
import p183U2.InterfaceC2529b;
import p183U2.InterfaceC2531d;

/* JADX INFO: renamed from: e3.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5973b implements InterfaceC1777a.a {

    /* JADX INFO: renamed from: a */
    private final InterfaceC2531d f26613a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC2529b f26614b;

    public C5973b(InterfaceC2531d interfaceC2531d, InterfaceC2529b interfaceC2529b) {
        this.f26613a = interfaceC2531d;
        this.f26614b = interfaceC2529b;
    }

    @Override // p129O2.InterfaceC1777a.a
    /* JADX INFO: renamed from: a */
    public Bitmap mo8474a(int i8, int i9, Bitmap.Config config) {
        return this.f26613a.mo12064f(i8, i9, config);
    }

    @Override // p129O2.InterfaceC1777a.a
    /* JADX INFO: renamed from: b */
    public int[] mo8475b(int i8) {
        InterfaceC2529b interfaceC2529b = this.f26614b;
        return interfaceC2529b == null ? new int[i8] : (int[]) interfaceC2529b.mo12055e(i8, int[].class);
    }

    @Override // p129O2.InterfaceC1777a.a
    /* JADX INFO: renamed from: c */
    public void mo8476c(Bitmap bitmap) {
        this.f26613a.mo12062d(bitmap);
    }

    @Override // p129O2.InterfaceC1777a.a
    /* JADX INFO: renamed from: d */
    public void mo8477d(byte[] bArr) {
        InterfaceC2529b interfaceC2529b = this.f26614b;
        if (interfaceC2529b == null) {
            return;
        }
        interfaceC2529b.put(bArr);
    }

    @Override // p129O2.InterfaceC1777a.a
    /* JADX INFO: renamed from: e */
    public byte[] mo8478e(int i8) {
        InterfaceC2529b interfaceC2529b = this.f26614b;
        return interfaceC2529b == null ? new byte[i8] : (byte[]) interfaceC2529b.mo12055e(i8, byte[].class);
    }

    @Override // p129O2.InterfaceC1777a.a
    /* JADX INFO: renamed from: f */
    public void mo8479f(int[] iArr) {
        InterfaceC2529b interfaceC2529b = this.f26614b;
        if (interfaceC2529b == null) {
            return;
        }
        interfaceC2529b.put(iArr);
    }
}
