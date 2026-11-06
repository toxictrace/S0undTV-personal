package p291f3;

import android.graphics.Bitmap;
import java.io.ByteArrayOutputStream;
import p156R2.C2256i;
import p174T2.InterfaceC2453x;
import p250b3.C4251b;

/* JADX INFO: renamed from: f3.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C6064a implements InterfaceC6068e {

    /* JADX INFO: renamed from: a */
    private final Bitmap.CompressFormat f27199a;

    /* JADX INFO: renamed from: b */
    private final int f27200b;

    public C6064a() {
        this(Bitmap.CompressFormat.JPEG, 100);
    }

    @Override // p291f3.InterfaceC6068e
    /* JADX INFO: renamed from: a */
    public InterfaceC2453x mo30580a(InterfaceC2453x interfaceC2453x, C2256i c2256i) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ((Bitmap) interfaceC2453x.get()).compress(this.f27199a, this.f27200b, byteArrayOutputStream);
        interfaceC2453x.mo10139b();
        return new C4251b(byteArrayOutputStream.toByteArray());
    }

    public C6064a(Bitmap.CompressFormat compressFormat, int i8) {
        this.f27199a = compressFormat;
        this.f27200b = i8;
    }
}
