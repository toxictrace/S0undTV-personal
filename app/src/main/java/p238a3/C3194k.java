package p238a3;

import android.graphics.ImageDecoder;
import java.nio.ByteBuffer;
import p156R2.C2256i;
import p156R2.InterfaceC2258k;
import p174T2.InterfaceC2453x;

/* JADX INFO: renamed from: a3.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3194k implements InterfaceC2258k {

    /* JADX INFO: renamed from: a */
    private final C3185f f13032a = new C3185f();

    @Override // p156R2.InterfaceC2258k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC2453x mo10067b(ByteBuffer byteBuffer, int i8, int i9, C2256i c2256i) {
        return this.f13032a.m14386c(ImageDecoder.createSource(byteBuffer), i8, i9, c2256i);
    }

    @Override // p156R2.InterfaceC2258k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo10066a(ByteBuffer byteBuffer, C2256i c2256i) {
        return true;
    }
}
