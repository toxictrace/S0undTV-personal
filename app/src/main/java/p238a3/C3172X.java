package p238a3;

import android.graphics.ImageDecoder;
import com.bumptech.glide.load.AbstractC4433a;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.InputStream;
import java.util.List;
import p156R2.C2256i;
import p156R2.InterfaceC2258k;
import p174T2.InterfaceC2453x;
import p183U2.InterfaceC2529b;
import p366n3.AbstractC6715a;

/* JADX INFO: renamed from: a3.X */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3172X implements InterfaceC2258k {

    /* JADX INFO: renamed from: a */
    private final C3185f f12982a = new C3185f();

    /* JADX INFO: renamed from: b */
    private final List f12983b;

    /* JADX INFO: renamed from: c */
    private final boolean f12984c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC2529b f12985d;

    /* JADX INFO: renamed from: e */
    private final boolean f12986e;

    public C3172X(List list, boolean z8, InterfaceC2529b interfaceC2529b, boolean z9) {
        this.f12983b = list;
        this.f12984c = z8;
        this.f12985d = interfaceC2529b;
        this.f12986e = z9;
    }

    @Override // p156R2.InterfaceC2258k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC2453x mo10067b(InputStream inputStream, int i8, int i9, C2256i c2256i) {
        InterfaceC2529b interfaceC2529b;
        return this.f12982a.m14386c(ImageDecoder.createSource((!this.f12986e || (interfaceC2529b = this.f12985d) == null) ? AbstractC6715a.m32266c(inputStream, this.f12984c) : AbstractC6715a.m32267d(inputStream, this.f12984c, interfaceC2529b)), i8, i9, c2256i);
    }

    @Override // p156R2.InterfaceC2258k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo10066a(InputStream inputStream, C2256i c2256i) {
        if (!this.f12986e) {
            return true;
        }
        InterfaceC2529b interfaceC2529b = this.f12985d;
        return (interfaceC2529b == null || AbstractC4433a.m23261f(this.f12983b, inputStream, interfaceC2529b) == ImageHeaderParser.ImageType.UNKNOWN) ? false : true;
    }
}
