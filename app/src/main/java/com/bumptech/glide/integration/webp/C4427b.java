package com.bumptech.glide.integration.webp;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.C4431l;
import com.bumptech.glide.ComponentCallbacks2C4420d;
import java.io.InputStream;
import java.nio.ByteBuffer;
import p147Q2.C2107a;
import p147Q2.C2108b;
import p147Q2.C2109c;
import p147Q2.C2110d;
import p147Q2.C2111e;
import p147Q2.C2112f;
import p147Q2.C2113g;
import p147Q2.C2118l;
import p147Q2.C2119m;
import p147Q2.C2120n;
import p183U2.InterfaceC2529b;
import p183U2.InterfaceC2531d;
import p238a3.C3175a;
import p311h3.AbstractC6259c;

/* JADX INFO: renamed from: com.bumptech.glide.integration.webp.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C4427b extends AbstractC6259c {
    @Override // p311h3.AbstractC6259c
    /* JADX INFO: renamed from: a */
    public void mo23157a(Context context, ComponentCallbacks2C4420d componentCallbacks2C4420d, C4431l c4431l) {
        Resources resources = context.getResources();
        InterfaceC2531d interfaceC2531dM23177g = componentCallbacks2C4420d.m23177g();
        InterfaceC2529b interfaceC2529bM23176f = componentCallbacks2C4420d.m23176f();
        C2118l c2118l = new C2118l(c4431l.m23239g(), resources.getDisplayMetrics(), interfaceC2531dM23177g, interfaceC2529bM23176f);
        C2107a c2107a = new C2107a(interfaceC2529bM23176f, interfaceC2531dM23177g);
        C2109c c2109c = new C2109c(c2118l);
        C2112f c2112f = new C2112f(c2118l, interfaceC2529bM23176f);
        C2110d c2110d = new C2110d(context, interfaceC2529bM23176f, interfaceC2531dM23177g);
        c4431l.m23250r("Bitmap", ByteBuffer.class, Bitmap.class, c2109c).m23250r("Bitmap", InputStream.class, Bitmap.class, c2112f).m23250r("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new C3175a(resources, c2109c)).m23250r("BitmapDrawable", InputStream.class, BitmapDrawable.class, new C3175a(resources, c2112f)).m23250r("Bitmap", ByteBuffer.class, Bitmap.class, new C2108b(c2107a)).m23250r("Bitmap", InputStream.class, Bitmap.class, new C2111e(c2107a)).m23248p(ByteBuffer.class, C2119m.class, c2110d).m23248p(InputStream.class, C2119m.class, new C2113g(c2110d, interfaceC2529bM23176f)).m23247o(C2119m.class, new C2120n());
    }
}
