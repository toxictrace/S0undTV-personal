package p260c3;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import com.bumptech.glide.load.AbstractC4433a;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import p156R2.C2256i;
import p156R2.InterfaceC2258k;
import p174T2.InterfaceC2453x;
import p183U2.InterfaceC2529b;
import p228Z2.C3056l;
import p366n3.AbstractC6715a;
import p366n3.AbstractC6726l;

/* JADX INFO: renamed from: c3.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4336h {

    /* JADX INFO: renamed from: a */
    private final List f20226a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC2529b f20227b;

    /* JADX INFO: renamed from: c3.h$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a implements InterfaceC2453x {

        /* JADX INFO: renamed from: n */
        private final AnimatedImageDrawable f20228n;

        a(AnimatedImageDrawable animatedImageDrawable) {
            this.f20228n = animatedImageDrawable;
        }

        @Override // p174T2.InterfaceC2453x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AnimatedImageDrawable get() {
            return this.f20228n;
        }

        @Override // p174T2.InterfaceC2453x
        /* JADX INFO: renamed from: b */
        public void mo10139b() {
            this.f20228n.stop();
            this.f20228n.clearAnimationCallbacks();
        }

        @Override // p174T2.InterfaceC2453x
        /* JADX INFO: renamed from: c */
        public int mo10140c() {
            return this.f20228n.getIntrinsicWidth() * this.f20228n.getIntrinsicHeight() * AbstractC6726l.m32313j(Bitmap.Config.ARGB_8888) * 2;
        }

        @Override // p174T2.InterfaceC2453x
        /* JADX INFO: renamed from: d */
        public Class mo10141d() {
            return Drawable.class;
        }
    }

    /* JADX INFO: renamed from: c3.h$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b implements InterfaceC2258k {

        /* JADX INFO: renamed from: a */
        private final C4336h f20229a;

        b(C4336h c4336h) {
            this.f20229a = c4336h;
        }

        @Override // p156R2.InterfaceC2258k
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC2453x mo10067b(ByteBuffer byteBuffer, int i8, int i9, C2256i c2256i) {
            return this.f20229a.m22748b(ImageDecoder.createSource(byteBuffer), i8, i9, c2256i);
        }

        @Override // p156R2.InterfaceC2258k
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean mo10066a(ByteBuffer byteBuffer, C2256i c2256i) {
            return this.f20229a.m22750d(byteBuffer);
        }
    }

    /* JADX INFO: renamed from: c3.h$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class c implements InterfaceC2258k {

        /* JADX INFO: renamed from: a */
        private final C4336h f20230a;

        c(C4336h c4336h) {
            this.f20230a = c4336h;
        }

        @Override // p156R2.InterfaceC2258k
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC2453x mo10067b(InputStream inputStream, int i8, int i9, C2256i c2256i) {
            return this.f20230a.m22748b(ImageDecoder.createSource(AbstractC6715a.m32265b(inputStream)), i8, i9, c2256i);
        }

        @Override // p156R2.InterfaceC2258k
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean mo10066a(InputStream inputStream, C2256i c2256i) {
            return this.f20230a.m22749c(inputStream);
        }
    }

    private C4336h(List list, InterfaceC2529b interfaceC2529b) {
        this.f20226a = list;
        this.f20227b = interfaceC2529b;
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC2258k m22745a(List list, InterfaceC2529b interfaceC2529b) {
        return new b(new C4336h(list, interfaceC2529b));
    }

    /* JADX INFO: renamed from: e */
    private boolean m22746e(ImageHeaderParser.ImageType imageType) {
        if (imageType != ImageHeaderParser.ImageType.ANIMATED_WEBP) {
            return Build.VERSION.SDK_INT >= 31 && imageType == ImageHeaderParser.ImageType.ANIMATED_AVIF;
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public static InterfaceC2258k m22747f(List list, InterfaceC2529b interfaceC2529b) {
        return new c(new C4336h(list, interfaceC2529b));
    }

    /* JADX INFO: renamed from: b */
    InterfaceC2453x m22748b(ImageDecoder.Source source, int i8, int i9, C2256i c2256i) throws IOException {
        Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(source, new C3056l(i8, i9, c2256i));
        if (AbstractC4330b.m22739a(drawableDecodeDrawable)) {
            return new a(AbstractC4331c.m22740a(drawableDecodeDrawable));
        }
        throw new IOException("Received unexpected drawable type for animated image, failing: " + drawableDecodeDrawable);
    }

    /* JADX INFO: renamed from: c */
    boolean m22749c(InputStream inputStream) {
        return m22746e(AbstractC4433a.m23261f(this.f20226a, inputStream, this.f20227b));
    }

    /* JADX INFO: renamed from: d */
    boolean m22750d(ByteBuffer byteBuffer) {
        return m22746e(AbstractC4433a.m23262g(this.f20226a, byteBuffer));
    }
}
