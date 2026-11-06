package p281e3;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import com.bumptech.glide.load.AbstractC4433a;
import com.bumptech.glide.load.ImageHeaderParser;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Queue;
import p129O2.C1779c;
import p129O2.C1780d;
import p129O2.C1781e;
import p129O2.InterfaceC1777a;
import p156R2.C2256i;
import p156R2.EnumC2249b;
import p156R2.InterfaceC2258k;
import p183U2.InterfaceC2529b;
import p183U2.InterfaceC2531d;
import p228Z2.C3058n;
import p366n3.AbstractC6721g;
import p366n3.AbstractC6726l;

/* JADX INFO: renamed from: e3.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C5972a implements InterfaceC2258k {

    /* JADX INFO: renamed from: f */
    private static final a f26605f = new a();

    /* JADX INFO: renamed from: g */
    private static final b f26606g = new b();

    /* JADX INFO: renamed from: a */
    private final Context f26607a;

    /* JADX INFO: renamed from: b */
    private final List f26608b;

    /* JADX INFO: renamed from: c */
    private final b f26609c;

    /* JADX INFO: renamed from: d */
    private final a f26610d;

    /* JADX INFO: renamed from: e */
    private final C5973b f26611e;

    /* JADX INFO: renamed from: e3.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a {
        a() {
        }

        /* JADX INFO: renamed from: a */
        InterfaceC1777a m29984a(InterfaceC1777a.a aVar, C1779c c1779c, ByteBuffer byteBuffer, int i8) {
            return new C1781e(aVar, c1779c, byteBuffer, i8);
        }
    }

    /* JADX INFO: renamed from: e3.a$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class b {

        /* JADX INFO: renamed from: a */
        private final Queue f26612a = AbstractC6726l.m32310g(0);

        b() {
        }

        /* JADX INFO: renamed from: a */
        synchronized C1780d m29985a(ByteBuffer byteBuffer) {
            C1780d c1780d;
            try {
                c1780d = (C1780d) this.f26612a.poll();
                if (c1780d == null) {
                    c1780d = new C1780d();
                }
            } catch (Throwable th) {
                throw th;
            }
            return c1780d.m8501p(byteBuffer);
        }

        /* JADX INFO: renamed from: b */
        synchronized void m29986b(C1780d c1780d) {
            c1780d.m8499a();
            this.f26612a.offer(c1780d);
        }
    }

    public C5972a(Context context, List list, InterfaceC2531d interfaceC2531d, InterfaceC2529b interfaceC2529b) {
        this(context, list, interfaceC2531d, interfaceC2529b, f26606g, f26605f);
    }

    /* JADX INFO: renamed from: c */
    private C5976e m29980c(ByteBuffer byteBuffer, int i8, int i9, C1780d c1780d, C2256i c2256i) {
        StringBuilder sb;
        long jM32286b = AbstractC6721g.m32286b();
        try {
            C1779c c1779cM8500c = c1780d.m8500c();
            if (c1779cM8500c.m8481b() > 0 && c1779cM8500c.m8482c() == 0) {
                Bitmap.Config config = c2256i.m10640c(AbstractC5980i.f26652a) == EnumC2249b.PREFER_RGB_565 ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                InterfaceC1777a interfaceC1777aM29984a = this.f26610d.m29984a(this.f26611e, c1779cM8500c, byteBuffer, m29981e(c1779cM8500c, i8, i9));
                interfaceC1777aM29984a.mo8470e(config);
                interfaceC1777aM29984a.mo8467b();
                Bitmap bitmapMo8466a = interfaceC1777aM29984a.mo8466a();
                if (bitmapMo8466a == null) {
                    if (Log.isLoggable("BufferGifDecoder", 2)) {
                        sb = new StringBuilder();
                    }
                    return null;
                }
                C5976e c5976e = new C5976e(new C5974c(this.f26607a, interfaceC1777aM29984a, C3058n.m14041c(), i8, i9, bitmapMo8466a));
                if (Log.isLoggable("BufferGifDecoder", 2)) {
                    Log.v("BufferGifDecoder", "Decoded GIF from stream in " + AbstractC6721g.m32285a(jM32286b));
                }
                return c5976e;
            }
            if (!Log.isLoggable("BufferGifDecoder", 2)) {
                return null;
            }
            sb = new StringBuilder();
            sb.append("Decoded GIF from stream in ");
            sb.append(AbstractC6721g.m32285a(jM32286b));
            Log.v("BufferGifDecoder", sb.toString());
            return null;
        } catch (Throwable th) {
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                Log.v("BufferGifDecoder", "Decoded GIF from stream in " + AbstractC6721g.m32285a(jM32286b));
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: e */
    private static int m29981e(C1779c c1779c, int i8, int i9) {
        int iMin = Math.min(c1779c.m8480a() / i9, c1779c.m8483d() / i8);
        int iMax = Math.max(1, iMin == 0 ? 0 : Integer.highestOneBit(iMin));
        if (Log.isLoggable("BufferGifDecoder", 2) && iMax > 1) {
            Log.v("BufferGifDecoder", "Downsampling GIF, sampleSize: " + iMax + ", target dimens: [" + i8 + "x" + i9 + "], actual dimens: [" + c1779c.m8483d() + "x" + c1779c.m8480a() + "]");
        }
        return iMax;
    }

    @Override // p156R2.InterfaceC2258k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public C5976e mo10067b(ByteBuffer byteBuffer, int i8, int i9, C2256i c2256i) {
        C1780d c1780dM29985a = this.f26609c.m29985a(byteBuffer);
        try {
            return m29980c(byteBuffer, i8, i9, c1780dM29985a, c2256i);
        } finally {
            this.f26609c.m29986b(c1780dM29985a);
        }
    }

    @Override // p156R2.InterfaceC2258k
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean mo10066a(ByteBuffer byteBuffer, C2256i c2256i) {
        return !((Boolean) c2256i.m10640c(AbstractC5980i.f26653b)).booleanValue() && AbstractC4433a.m23262g(this.f26608b, byteBuffer) == ImageHeaderParser.ImageType.GIF;
    }

    C5972a(Context context, List list, InterfaceC2531d interfaceC2531d, InterfaceC2529b interfaceC2529b, b bVar, a aVar) {
        this.f26607a = context.getApplicationContext();
        this.f26608b = list;
        this.f26610d = aVar;
        this.f26611e = new C5973b(interfaceC2531d, interfaceC2529b);
        this.f26609c = bVar;
    }
}
