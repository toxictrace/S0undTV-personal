package com.bumptech.glide.integration.webp;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import p183U2.InterfaceC2529b;
import p238a3.C3176a0;
import p366n3.AbstractC6725k;

/* JADX INFO: renamed from: com.bumptech.glide.integration.webp.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4428c {

    /* JADX INFO: renamed from: a */
    public static final boolean f20620a = m23228f();

    /* JADX INFO: renamed from: com.bumptech.glide.integration.webp.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a implements c {

        /* JADX INFO: renamed from: a */
        private final byte[] f20621a;

        /* JADX INFO: renamed from: b */
        private final int f20622b;

        /* JADX INFO: renamed from: c */
        private final int f20623c;

        /* JADX INFO: renamed from: d */
        private int f20624d;

        a(byte[] bArr, int i8, int i9) {
            this.f20621a = bArr;
            this.f20622b = i8;
            this.f20623c = i9;
            this.f20624d = i8;
        }

        @Override // com.bumptech.glide.integration.webp.AbstractC4428c.c
        /* JADX INFO: renamed from: a */
        public int mo23230a() {
            return ((mo23231b() << 8) & 65280) | (mo23231b() & 255);
        }

        @Override // com.bumptech.glide.integration.webp.AbstractC4428c.c
        /* JADX INFO: renamed from: b */
        public int mo23231b() {
            int i8 = this.f20624d;
            if (i8 >= this.f20622b + this.f20623c) {
                return -1;
            }
            byte[] bArr = this.f20621a;
            this.f20624d = i8 + 1;
            return bArr[i8];
        }

        @Override // com.bumptech.glide.integration.webp.AbstractC4428c.c
        public long skip(long j8) {
            int iMin = (int) Math.min((this.f20622b + this.f20623c) - this.f20624d, j8);
            this.f20624d += iMin;
            return iMin;
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.integration.webp.c$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b implements c {

        /* JADX INFO: renamed from: a */
        private final ByteBuffer f20625a;

        b(ByteBuffer byteBuffer) {
            this.f20625a = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // com.bumptech.glide.integration.webp.AbstractC4428c.c
        /* JADX INFO: renamed from: a */
        public int mo23230a() {
            return ((mo23231b() << 8) & 65280) | (mo23231b() & 255);
        }

        @Override // com.bumptech.glide.integration.webp.AbstractC4428c.c
        /* JADX INFO: renamed from: b */
        public int mo23231b() {
            if (this.f20625a.remaining() < 1) {
                return -1;
            }
            return this.f20625a.get();
        }

        @Override // com.bumptech.glide.integration.webp.AbstractC4428c.c
        public long skip(long j8) {
            int iMin = (int) Math.min(this.f20625a.remaining(), j8);
            ByteBuffer byteBuffer = this.f20625a;
            byteBuffer.position(byteBuffer.position() + iMin);
            return iMin;
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.integration.webp.c$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private interface c {
        /* JADX INFO: renamed from: a */
        int mo23230a();

        /* JADX INFO: renamed from: b */
        int mo23231b();

        long skip(long j8);
    }

    /* JADX INFO: renamed from: com.bumptech.glide.integration.webp.c$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class d implements c {

        /* JADX INFO: renamed from: a */
        private final InputStream f20626a;

        d(InputStream inputStream) {
            this.f20626a = inputStream;
        }

        @Override // com.bumptech.glide.integration.webp.AbstractC4428c.c
        /* JADX INFO: renamed from: a */
        public int mo23230a() {
            return ((this.f20626a.read() << 8) & 65280) | (this.f20626a.read() & 255);
        }

        @Override // com.bumptech.glide.integration.webp.AbstractC4428c.c
        /* JADX INFO: renamed from: b */
        public int mo23231b() {
            return this.f20626a.read();
        }

        @Override // com.bumptech.glide.integration.webp.AbstractC4428c.c
        public long skip(long j8) throws IOException {
            if (j8 < 0) {
                return 0L;
            }
            long j9 = j8;
            while (j9 > 0) {
                long jSkip = this.f20626a.skip(j9);
                if (jSkip <= 0) {
                    if (this.f20626a.read() == -1) {
                        break;
                    }
                    jSkip = 1;
                }
                j9 -= jSkip;
            }
            return j8 - j9;
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.integration.webp.c$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum e {
        WEBP_SIMPLE(false, false),
        WEBP_LOSSLESS(false, false),
        WEBP_LOSSLESS_WITH_ALPHA(true, false),
        WEBP_EXTENDED(false, false),
        WEBP_EXTENDED_WITH_ALPHA(true, false),
        WEBP_EXTENDED_ANIMATED(false, true),
        NONE_WEBP(false, false);


        /* JADX INFO: renamed from: n */
        private final boolean f20635n;

        /* JADX INFO: renamed from: o */
        private final boolean f20636o;

        e(boolean z8, boolean z9) {
            this.f20635n = z8;
            this.f20636o = z9;
        }
    }

    /* JADX INFO: renamed from: a */
    private static e m23223a(c cVar) {
        if ((((cVar.mo23230a() << 16) & (-65536)) | (cVar.mo23230a() & 65535)) != 1380533830) {
            return e.NONE_WEBP;
        }
        cVar.skip(4L);
        if ((((cVar.mo23230a() << 16) & (-65536)) | (cVar.mo23230a() & 65535)) != 1464156752) {
            return e.NONE_WEBP;
        }
        int iMo23230a = ((cVar.mo23230a() << 16) & (-65536)) | (cVar.mo23230a() & 65535);
        if (iMo23230a == 1448097824) {
            return e.WEBP_SIMPLE;
        }
        if (iMo23230a == 1448097868) {
            cVar.skip(4L);
            return (cVar.mo23231b() & 8) != 0 ? e.WEBP_LOSSLESS_WITH_ALPHA : e.WEBP_LOSSLESS;
        }
        if (iMo23230a != 1448097880) {
            return e.NONE_WEBP;
        }
        cVar.skip(4L);
        int iMo23231b = cVar.mo23231b();
        if ((iMo23231b & 2) != 0) {
            return e.WEBP_EXTENDED_ANIMATED;
        }
        return (iMo23231b & 16) != 0 ? e.WEBP_EXTENDED_WITH_ALPHA : e.WEBP_EXTENDED;
    }

    /* JADX INFO: renamed from: b */
    public static e m23224b(InputStream inputStream, InterfaceC2529b interfaceC2529b) throws IOException {
        if (inputStream == null) {
            return e.NONE_WEBP;
        }
        if (!inputStream.markSupported()) {
            inputStream = new C3176a0(inputStream, interfaceC2529b);
        }
        inputStream.mark(21);
        try {
            return m23223a(new d((InputStream) AbstractC6725k.m32302e(inputStream)));
        } finally {
            inputStream.reset();
        }
    }

    /* JADX INFO: renamed from: c */
    public static e m23225c(ByteBuffer byteBuffer) {
        return byteBuffer == null ? e.NONE_WEBP : m23223a(new b((ByteBuffer) AbstractC6725k.m32302e(byteBuffer)));
    }

    /* JADX INFO: renamed from: d */
    public static e m23226d(byte[] bArr, int i8, int i9) {
        return m23223a(new a(bArr, i8, i9));
    }

    /* JADX INFO: renamed from: e */
    public static boolean m23227e(e eVar) {
        return eVar == e.WEBP_EXTENDED_ANIMATED;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m23228f() {
        return true;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m23229g(e eVar) {
        return eVar == e.WEBP_SIMPLE || eVar == e.WEBP_LOSSLESS || eVar == e.WEBP_LOSSLESS_WITH_ALPHA || eVar == e.WEBP_EXTENDED || eVar == e.WEBP_EXTENDED_WITH_ALPHA;
    }
}
