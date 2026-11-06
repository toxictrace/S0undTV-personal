package com.bumptech.glide.load;

import java.io.InputStream;
import java.nio.ByteBuffer;
import p183U2.InterfaceC2529b;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public interface ImageHeaderParser {

    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum ImageType {
        GIF(true),
        JPEG(false),
        RAW(false),
        PNG_A(true),
        PNG(false),
        WEBP_A(true),
        WEBP(false),
        ANIMATED_WEBP(true),
        AVIF(true),
        ANIMATED_AVIF(true),
        HEIF(true),
        ANIMATED_HEIF(true),
        UNKNOWN(false);


        /* JADX INFO: renamed from: n */
        private final boolean f20653n;

        ImageType(boolean z8) {
            this.f20653n = z8;
        }

        public boolean hasAlpha() {
            return this.f20653n;
        }

        public boolean isWebp() {
            int i8 = C4432a.f20654a[ordinal()];
            return i8 == 1 || i8 == 2 || i8 == 3;
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.ImageHeaderParser$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static /* synthetic */ class C4432a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f20654a;

        static {
            int[] iArr = new int[ImageType.values().length];
            f20654a = iArr;
            try {
                iArr[ImageType.WEBP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20654a[ImageType.WEBP_A.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20654a[ImageType.ANIMATED_WEBP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    ImageType mo14438a(ByteBuffer byteBuffer);

    /* JADX INFO: renamed from: b */
    boolean mo14439b(ByteBuffer byteBuffer, InterfaceC2529b interfaceC2529b);

    /* JADX INFO: renamed from: c */
    int mo14440c(InputStream inputStream, InterfaceC2529b interfaceC2529b);

    /* JADX INFO: renamed from: d */
    int mo14441d(ByteBuffer byteBuffer, InterfaceC2529b interfaceC2529b);

    /* JADX INFO: renamed from: e */
    ImageType mo14442e(InputStream inputStream);

    /* JADX INFO: renamed from: f */
    boolean mo14443f(InputStream inputStream, InterfaceC2529b interfaceC2529b);
}
