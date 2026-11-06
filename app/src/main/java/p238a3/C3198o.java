package p238a3;

import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import p183U2.InterfaceC2529b;
import p366n3.AbstractC6725k;

/* JADX INFO: renamed from: a3.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3198o implements ImageHeaderParser {

    /* JADX INFO: renamed from: a */
    static final byte[] f13036a = "Exif\u0000\u0000".getBytes(Charset.forName("UTF-8"));

    /* JADX INFO: renamed from: b */
    static final byte[] f13037b = "MPF".getBytes(Charset.forName("UTF-8"));

    /* JADX INFO: renamed from: c */
    private static final int[] f13038c = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    /* JADX INFO: renamed from: a3.o$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a implements c {

        /* JADX INFO: renamed from: a */
        private final ByteBuffer f13039a;

        a(ByteBuffer byteBuffer) {
            this.f13039a = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // p238a3.C3198o.c
        /* JADX INFO: renamed from: a */
        public int mo14444a() {
            return (mo14446c() << 8) | mo14446c();
        }

        @Override // p238a3.C3198o.c
        /* JADX INFO: renamed from: b */
        public int mo14445b(byte[] bArr, int i8) {
            int iMin = Math.min(i8, this.f13039a.remaining());
            if (iMin == 0) {
                return -1;
            }
            this.f13039a.get(bArr, 0, iMin);
            return iMin;
        }

        @Override // p238a3.C3198o.c
        /* JADX INFO: renamed from: c */
        public short mo14446c() throws c.a {
            if (this.f13039a.remaining() >= 1) {
                return (short) (this.f13039a.get() & 255);
            }
            throw new c.a();
        }

        @Override // p238a3.C3198o.c
        public long skip(long j8) {
            int iMin = (int) Math.min(this.f13039a.remaining(), j8);
            ByteBuffer byteBuffer = this.f13039a;
            byteBuffer.position(byteBuffer.position() + iMin);
            return iMin;
        }
    }

    /* JADX INFO: renamed from: a3.o$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b {

        /* JADX INFO: renamed from: a */
        private final ByteBuffer f13040a;

        b(byte[] bArr, int i8) {
            this.f13040a = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i8);
        }

        /* JADX INFO: renamed from: c */
        private boolean m14447c(int i8, int i9) {
            return this.f13040a.remaining() - i8 >= i9;
        }

        /* JADX INFO: renamed from: a */
        short m14448a(int i8) {
            if (m14447c(i8, 2)) {
                return this.f13040a.getShort(i8);
            }
            return (short) -1;
        }

        /* JADX INFO: renamed from: b */
        int m14449b(int i8) {
            if (m14447c(i8, 4)) {
                return this.f13040a.getInt(i8);
            }
            return -1;
        }

        /* JADX INFO: renamed from: d */
        int m14450d() {
            return this.f13040a.remaining();
        }

        /* JADX INFO: renamed from: e */
        void m14451e(ByteOrder byteOrder) {
            this.f13040a.order(byteOrder);
        }
    }

    /* JADX INFO: renamed from: a3.o$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private interface c {

        /* JADX INFO: renamed from: a3.o$c$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class a extends IOException {
            a() {
                super("Unexpectedly reached end of a file");
            }
        }

        /* JADX INFO: renamed from: a */
        int mo14444a();

        /* JADX INFO: renamed from: b */
        int mo14445b(byte[] bArr, int i8);

        /* JADX INFO: renamed from: c */
        short mo14446c();

        long skip(long j8);
    }

    /* JADX INFO: renamed from: a3.o$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class d implements c {

        /* JADX INFO: renamed from: a */
        private final InputStream f13041a;

        d(InputStream inputStream) {
            this.f13041a = inputStream;
        }

        @Override // p238a3.C3198o.c
        /* JADX INFO: renamed from: a */
        public int mo14444a() {
            return (mo14446c() << 8) | mo14446c();
        }

        @Override // p238a3.C3198o.c
        /* JADX INFO: renamed from: b */
        public int mo14445b(byte[] bArr, int i8) throws c.a {
            int i9 = 0;
            int i10 = 0;
            while (i9 < i8 && (i10 = this.f13041a.read(bArr, i9, i8 - i9)) != -1) {
                i9 += i10;
            }
            if (i9 == 0 && i10 == -1) {
                throw new c.a();
            }
            return i9;
        }

        @Override // p238a3.C3198o.c
        /* JADX INFO: renamed from: c */
        public short mo14446c() throws IOException {
            int i8 = this.f13041a.read();
            if (i8 != -1) {
                return (short) i8;
            }
            throw new c.a();
        }

        @Override // p238a3.C3198o.c
        public long skip(long j8) throws IOException {
            if (j8 < 0) {
                return 0L;
            }
            long j9 = j8;
            while (j9 > 0) {
                long jSkip = this.f13041a.skip(j9);
                if (jSkip <= 0) {
                    if (this.f13041a.read() == -1) {
                        break;
                    }
                    jSkip = 1;
                }
                j9 -= jSkip;
            }
            return j8 - j9;
        }
    }

    /* JADX INFO: renamed from: g */
    private static int m14423g(int i8, int i9) {
        return i8 + 2 + (i9 * 12);
    }

    /* JADX INFO: renamed from: h */
    private int m14424h(c cVar, InterfaceC2529b interfaceC2529b) {
        try {
            int iMo14444a = cVar.mo14444a();
            if (!m14426j(iMo14444a)) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Parser doesn't handle magic number: " + iMo14444a);
                }
                return -1;
            }
            int iM14433q = m14433q(cVar);
            if (iM14433q == -1) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Failed to parse exif segment length, or exif segment not found");
                }
                return -1;
            }
            byte[] bArr = (byte[]) interfaceC2529b.mo12055e(iM14433q, byte[].class);
            try {
                return m14436t(cVar, bArr, iM14433q);
            } finally {
                interfaceC2529b.put(bArr);
            }
        } catch (c.a unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: i */
    private ImageHeaderParser.ImageType m14425i(c cVar) {
        try {
            int iMo14444a = cVar.mo14444a();
            if (iMo14444a == 65496) {
                return ImageHeaderParser.ImageType.JPEG;
            }
            int iMo14446c = (iMo14444a << 8) | cVar.mo14446c();
            if (iMo14446c == 4671814) {
                return ImageHeaderParser.ImageType.GIF;
            }
            int iMo14446c2 = (iMo14446c << 8) | cVar.mo14446c();
            if (iMo14446c2 == -1991225785) {
                cVar.skip(21L);
                try {
                    return cVar.mo14446c() >= 3 ? ImageHeaderParser.ImageType.PNG_A : ImageHeaderParser.ImageType.PNG;
                } catch (c.a unused) {
                    return ImageHeaderParser.ImageType.PNG;
                }
            }
            if (iMo14446c2 != 1380533830) {
                return m14437u(cVar, iMo14446c2);
            }
            cVar.skip(4L);
            if (((cVar.mo14444a() << 16) | cVar.mo14444a()) != 1464156752) {
                return ImageHeaderParser.ImageType.UNKNOWN;
            }
            int iMo14444a2 = (cVar.mo14444a() << 16) | cVar.mo14444a();
            if ((iMo14444a2 & (-256)) != 1448097792) {
                return ImageHeaderParser.ImageType.UNKNOWN;
            }
            int i8 = iMo14444a2 & 255;
            if (i8 != 88) {
                if (i8 != 76) {
                    return ImageHeaderParser.ImageType.WEBP;
                }
                cVar.skip(4L);
                return (cVar.mo14446c() & 8) != 0 ? ImageHeaderParser.ImageType.WEBP_A : ImageHeaderParser.ImageType.WEBP;
            }
            cVar.skip(4L);
            short sMo14446c = cVar.mo14446c();
            if ((sMo14446c & 2) != 0) {
                return ImageHeaderParser.ImageType.ANIMATED_WEBP;
            }
            return (sMo14446c & 16) != 0 ? ImageHeaderParser.ImageType.WEBP_A : ImageHeaderParser.ImageType.WEBP;
        } catch (c.a unused2) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
    }

    /* JADX INFO: renamed from: j */
    private static boolean m14426j(int i8) {
        return (i8 & 65496) == 65496 || i8 == 19789 || i8 == 18761;
    }

    /* JADX INFO: renamed from: k */
    private boolean m14427k(byte[] bArr, int i8) {
        return m14430n(bArr, i8, f13036a);
    }

    /* JADX INFO: renamed from: l */
    private boolean m14428l(c cVar, InterfaceC2529b interfaceC2529b) {
        if (m14425i(cVar) != ImageHeaderParser.ImageType.JPEG) {
            return false;
        }
        int iM14432p = m14432p(cVar);
        while (iM14432p > 0) {
            byte[] bArr = (byte[]) interfaceC2529b.mo12055e(iM14432p, byte[].class);
            try {
                if (m14429m(cVar, bArr, iM14432p)) {
                    return true;
                }
                interfaceC2529b.put(bArr);
                iM14432p = m14432p(cVar);
            } finally {
                interfaceC2529b.put(bArr);
            }
        }
        if (Log.isLoggable("DfltImageHeaderParser", 2)) {
            Log.v("DfltImageHeaderParser", "hasMpf: Failed to parse APP2 segment length, or no APP2 segment with MPF metadata not found");
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    private boolean m14429m(c cVar, byte[] bArr, int i8) {
        int iMo14445b = cVar.mo14445b(bArr, i8);
        if (iMo14445b == i8) {
            return m14430n(bArr, i8, f13037b);
        }
        if (!Log.isLoggable("DfltImageHeaderParser", 3)) {
            return false;
        }
        Log.d("DfltImageHeaderParser", "Unable to read APP2 segment data, length: " + i8 + ", actually read: " + iMo14445b);
        return false;
    }

    /* JADX INFO: renamed from: n */
    private boolean m14430n(byte[] bArr, int i8, byte[] bArr2) {
        boolean z8 = (bArr == null || bArr2 == null || i8 <= bArr2.length) ? false : true;
        if (z8) {
            for (int i9 = 0; i9 < bArr2.length; i9++) {
                if (bArr[i9] != bArr2[i9]) {
                    return false;
                }
            }
        }
        return z8;
    }

    /* JADX INFO: renamed from: o */
    private static boolean m14431o(int i8) {
        return i8 == 1751476579 || i8 == 1751476600 || i8 == 1751479907 || i8 == 1751479928 || i8 == 1835623985 || i8 == 1836279345;
    }

    /* JADX INFO: renamed from: p */
    private int m14432p(c cVar) {
        return m14434r(cVar, 226);
    }

    /* JADX INFO: renamed from: q */
    private int m14433q(c cVar) {
        return m14434r(cVar, 225);
    }

    /* JADX INFO: renamed from: r */
    private int m14434r(c cVar, int i8) {
        short sMo14446c;
        int iMo14444a;
        long j8;
        long jSkip;
        do {
            short sMo14446c2 = cVar.mo14446c();
            if (sMo14446c2 != 255) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Unknown segmentId=" + ((int) sMo14446c2));
                }
                return -1;
            }
            sMo14446c = cVar.mo14446c();
            if (sMo14446c == 218) {
                return -1;
            }
            if (sMo14446c == 217) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Found MARKER_EOI in " + i8 + " segment");
                }
                return -1;
            }
            iMo14444a = cVar.mo14444a() - 2;
            if (sMo14446c == i8) {
                return iMo14444a;
            }
            j8 = iMo14444a;
            jSkip = cVar.skip(j8);
        } while (jSkip == j8);
        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
            Log.d("DfltImageHeaderParser", "Unable to skip enough data, type: " + ((int) sMo14446c) + ", wanted to skip: " + iMo14444a + ", but actually skipped: " + jSkip);
        }
        return -1;
    }

    /* JADX INFO: renamed from: s */
    private static int m14435s(b bVar) {
        ByteOrder byteOrder;
        short sM14448a = bVar.m14448a(6);
        if (sM14448a != 18761) {
            if (sM14448a != 19789 && Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Unknown endianness = " + ((int) sM14448a));
            }
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        }
        bVar.m14451e(byteOrder);
        int iM14449b = bVar.m14449b(10) + 6;
        short sM14448a2 = bVar.m14448a(iM14449b);
        for (int i8 = 0; i8 < sM14448a2; i8++) {
            int iM14423g = m14423g(iM14449b, i8);
            short sM14448a3 = bVar.m14448a(iM14423g);
            if (sM14448a3 == 274) {
                short sM14448a4 = bVar.m14448a(iM14423g + 2);
                if (sM14448a4 >= 1 && sM14448a4 <= 12) {
                    int iM14449b2 = bVar.m14449b(iM14423g + 4);
                    if (iM14449b2 >= 0) {
                        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                            Log.d("DfltImageHeaderParser", "Got tagIndex=" + i8 + " tagType=" + ((int) sM14448a3) + " formatCode=" + ((int) sM14448a4) + " componentCount=" + iM14449b2);
                        }
                        int i9 = iM14449b2 + f13038c[sM14448a4];
                        if (i9 <= 4) {
                            int i10 = iM14423g + 8;
                            if (i10 >= 0 && i10 <= bVar.m14450d()) {
                                if (i9 >= 0 && i9 + i10 <= bVar.m14450d()) {
                                    return bVar.m14448a(i10);
                                }
                                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                    Log.d("DfltImageHeaderParser", "Illegal number of bytes for TI tag data tagType=" + ((int) sM14448a3));
                                }
                            } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                Log.d("DfltImageHeaderParser", "Illegal tagValueOffset=" + i10 + " tagType=" + ((int) sM14448a3));
                            }
                        } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                            Log.d("DfltImageHeaderParser", "Got byte count > 4, not orientation, continuing, formatCode=" + ((int) sM14448a4));
                        }
                    } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                        Log.d("DfltImageHeaderParser", "Negative tiff component count");
                    }
                } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Got invalid format code = " + ((int) sM14448a4));
                }
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: t */
    private int m14436t(c cVar, byte[] bArr, int i8) {
        int iMo14445b = cVar.mo14445b(bArr, i8);
        if (iMo14445b == i8) {
            if (m14427k(bArr, i8)) {
                return m14435s(new b(bArr, i8));
            }
            if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Missing jpeg exif preamble");
            }
            return -1;
        }
        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
            Log.d("DfltImageHeaderParser", "Unable to read exif segment data, length: " + i8 + ", actually read: " + iMo14445b);
        }
        return -1;
    }

    /* JADX INFO: renamed from: u */
    private ImageHeaderParser.ImageType m14437u(c cVar, int i8) {
        if (((cVar.mo14444a() << 16) | cVar.mo14444a()) != 1718909296) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
        int iMo14444a = (cVar.mo14444a() << 16) | cVar.mo14444a();
        if (iMo14444a == 1635150195) {
            return ImageHeaderParser.ImageType.ANIMATED_AVIF;
        }
        int i9 = 0;
        boolean z8 = iMo14444a == 1635150182;
        boolean zM14431o = m14431o(iMo14444a);
        cVar.skip(4L);
        int i10 = i8 - 16;
        if (i10 % 4 == 0) {
            while (i9 < 5 && i10 > 0) {
                int iMo14444a2 = (cVar.mo14444a() << 16) | cVar.mo14444a();
                if (iMo14444a2 == 1635150195) {
                    return ImageHeaderParser.ImageType.ANIMATED_AVIF;
                }
                if (iMo14444a2 == 1635150182) {
                    z8 = true;
                } else if (m14431o(iMo14444a2)) {
                    zM14431o = true;
                }
                i9++;
                i10 -= 4;
            }
        }
        if (z8) {
            return ImageHeaderParser.ImageType.AVIF;
        }
        return zM14431o ? ImageHeaderParser.ImageType.HEIF : ImageHeaderParser.ImageType.UNKNOWN;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* JADX INFO: renamed from: a */
    public ImageHeaderParser.ImageType mo14438a(ByteBuffer byteBuffer) {
        return m14425i(new a((ByteBuffer) AbstractC6725k.m32302e(byteBuffer)));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* JADX INFO: renamed from: b */
    public boolean mo14439b(ByteBuffer byteBuffer, InterfaceC2529b interfaceC2529b) {
        return m14428l(new a((ByteBuffer) AbstractC6725k.m32302e(byteBuffer)), (InterfaceC2529b) AbstractC6725k.m32302e(interfaceC2529b));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* JADX INFO: renamed from: c */
    public int mo14440c(InputStream inputStream, InterfaceC2529b interfaceC2529b) {
        return m14424h(new d((InputStream) AbstractC6725k.m32302e(inputStream)), (InterfaceC2529b) AbstractC6725k.m32302e(interfaceC2529b));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* JADX INFO: renamed from: d */
    public int mo14441d(ByteBuffer byteBuffer, InterfaceC2529b interfaceC2529b) {
        return m14424h(new a((ByteBuffer) AbstractC6725k.m32302e(byteBuffer)), (InterfaceC2529b) AbstractC6725k.m32302e(interfaceC2529b));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* JADX INFO: renamed from: e */
    public ImageHeaderParser.ImageType mo14442e(InputStream inputStream) {
        return m14425i(new d((InputStream) AbstractC6725k.m32302e(inputStream)));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* JADX INFO: renamed from: f */
    public boolean mo14443f(InputStream inputStream, InterfaceC2529b interfaceC2529b) {
        return m14428l(new d((InputStream) AbstractC6725k.m32302e(inputStream)), (InterfaceC2529b) AbstractC6725k.m32302e(interfaceC2529b));
    }
}
