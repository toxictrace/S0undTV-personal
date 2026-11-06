package p308h0;

import android.content.res.AssetManager;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.regex.Pattern;
import java.util.zip.CRC32;
import org.joda.time.DateTimeConstants;

/* JADX INFO: renamed from: h0.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C6250a {

    /* JADX INFO: renamed from: U */
    private static final SimpleDateFormat f27908U;

    /* JADX INFO: renamed from: V */
    private static final SimpleDateFormat f27909V;

    /* JADX INFO: renamed from: Z */
    private static final d[] f27913Z;

    /* JADX INFO: renamed from: a0 */
    private static final d[] f27914a0;

    /* JADX INFO: renamed from: b0 */
    private static final d[] f27915b0;

    /* JADX INFO: renamed from: c0 */
    private static final d[] f27916c0;

    /* JADX INFO: renamed from: d0 */
    private static final d[] f27917d0;

    /* JADX INFO: renamed from: e0 */
    private static final d f27918e0;

    /* JADX INFO: renamed from: f0 */
    private static final d[] f27919f0;

    /* JADX INFO: renamed from: g0 */
    private static final d[] f27920g0;

    /* JADX INFO: renamed from: h0 */
    private static final d[] f27921h0;

    /* JADX INFO: renamed from: i0 */
    private static final d[] f27922i0;

    /* JADX INFO: renamed from: j0 */
    static final d[][] f27923j0;

    /* JADX INFO: renamed from: k0 */
    private static final d[] f27924k0;

    /* JADX INFO: renamed from: l0 */
    private static final HashMap[] f27925l0;

    /* JADX INFO: renamed from: m0 */
    private static final HashMap[] f27926m0;

    /* JADX INFO: renamed from: n0 */
    private static final Set f27927n0;

    /* JADX INFO: renamed from: o0 */
    private static final HashMap f27928o0;

    /* JADX INFO: renamed from: p0 */
    private static final Charset f27929p0;

    /* JADX INFO: renamed from: q0 */
    static final byte[] f27930q0;

    /* JADX INFO: renamed from: r0 */
    private static final byte[] f27931r0;

    /* JADX INFO: renamed from: s0 */
    private static final Pattern f27932s0;

    /* JADX INFO: renamed from: t0 */
    private static final Pattern f27933t0;

    /* JADX INFO: renamed from: u0 */
    private static final Pattern f27934u0;

    /* JADX INFO: renamed from: v0 */
    private static final Pattern f27936v0;

    /* JADX INFO: renamed from: a */
    private String f27941a;

    /* JADX INFO: renamed from: b */
    private FileDescriptor f27942b;

    /* JADX INFO: renamed from: c */
    private AssetManager.AssetInputStream f27943c;

    /* JADX INFO: renamed from: d */
    private int f27944d;

    /* JADX INFO: renamed from: e */
    private boolean f27945e;

    /* JADX INFO: renamed from: f */
    private final HashMap[] f27946f;

    /* JADX INFO: renamed from: g */
    private Set f27947g;

    /* JADX INFO: renamed from: h */
    private ByteOrder f27948h;

    /* JADX INFO: renamed from: i */
    private boolean f27949i;

    /* JADX INFO: renamed from: j */
    private boolean f27950j;

    /* JADX INFO: renamed from: k */
    private boolean f27951k;

    /* JADX INFO: renamed from: l */
    private int f27952l;

    /* JADX INFO: renamed from: m */
    private int f27953m;

    /* JADX INFO: renamed from: n */
    private byte[] f27954n;

    /* JADX INFO: renamed from: o */
    private int f27955o;

    /* JADX INFO: renamed from: p */
    private int f27956p;

    /* JADX INFO: renamed from: q */
    private int f27957q;

    /* JADX INFO: renamed from: r */
    private int f27958r;

    /* JADX INFO: renamed from: s */
    private int f27959s;

    /* JADX INFO: renamed from: t */
    private c f27960t;

    /* JADX INFO: renamed from: u */
    private boolean f27961u;

    /* JADX INFO: renamed from: v */
    private static final boolean f27935v = Log.isLoggable("ExifInterface", 3);

    /* JADX INFO: renamed from: w */
    private static final List f27937w = Arrays.asList(1, 6, 3, 8);

    /* JADX INFO: renamed from: x */
    private static final List f27938x = Arrays.asList(2, 7, 4, 5);

    /* JADX INFO: renamed from: y */
    public static final int[] f27939y = {8, 8, 8};

    /* JADX INFO: renamed from: z */
    public static final int[] f27940z = {4};

    /* JADX INFO: renamed from: A */
    public static final int[] f27888A = {8};

    /* JADX INFO: renamed from: B */
    static final byte[] f27889B = {-1, -40, -1};

    /* JADX INFO: renamed from: C */
    private static final byte[] f27890C = {102, 116, 121, 112};

    /* JADX INFO: renamed from: D */
    private static final byte[] f27891D = {109, 105, 102, 49};

    /* JADX INFO: renamed from: E */
    private static final byte[] f27892E = {104, 101, 105, 99};

    /* JADX INFO: renamed from: F */
    private static final byte[] f27893F = {97, 118, 105, 102};

    /* JADX INFO: renamed from: G */
    private static final byte[] f27894G = {97, 118, 105, 115};

    /* JADX INFO: renamed from: H */
    private static final byte[] f27895H = {79, 76, 89, 77, 80, 0};

    /* JADX INFO: renamed from: I */
    private static final byte[] f27896I = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};

    /* JADX INFO: renamed from: J */
    private static final byte[] f27897J = {-119, 80, 78, 71, 13, 10, 26, 10};

    /* JADX INFO: renamed from: K */
    static final byte[] f27898K = "XML:com.adobe.xmp\u0000\u0000\u0000\u0000\u0000".getBytes(StandardCharsets.UTF_8);

    /* JADX INFO: renamed from: L */
    private static final byte[] f27899L = {82, 73, 70, 70};

    /* JADX INFO: renamed from: M */
    private static final byte[] f27900M = {87, 69, 66, 80};

    /* JADX INFO: renamed from: N */
    private static final byte[] f27901N = {69, 88, 73, 70};

    /* JADX INFO: renamed from: O */
    private static final byte[] f27902O = {-99, 1, 42};

    /* JADX INFO: renamed from: P */
    private static final byte[] f27903P = "VP8X".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: Q */
    private static final byte[] f27904Q = "VP8L".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: R */
    private static final byte[] f27905R = "VP8 ".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: S */
    private static final byte[] f27906S = "ANIM".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: T */
    private static final byte[] f27907T = "ANMF".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: W */
    private static final String[] f27910W = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};

    /* JADX INFO: renamed from: X */
    private static final int[] f27911X = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};

    /* JADX INFO: renamed from: Y */
    private static final byte[] f27912Y = {65, 83, 67, 73, 73, 0, 0, 0};

    /* JADX INFO: renamed from: h0.a$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class c {

        /* JADX INFO: renamed from: a */
        public final int f27970a;

        /* JADX INFO: renamed from: b */
        public final int f27971b;

        /* JADX INFO: renamed from: c */
        public final long f27972c;

        /* JADX INFO: renamed from: d */
        public final byte[] f27973d;

        c(int i8, int i9, byte[] bArr) {
            this(i8, i9, -1L, bArr);
        }

        /* JADX INFO: renamed from: a */
        public static c m31075a(String str) {
            byte[] bytes = (str + (char) 0).getBytes(C6250a.f27929p0);
            return new c(2, bytes.length, bytes);
        }

        /* JADX INFO: renamed from: b */
        public static c m31076b(long j8, ByteOrder byteOrder) {
            return m31077c(new long[]{j8}, byteOrder);
        }

        /* JADX INFO: renamed from: c */
        public static c m31077c(long[] jArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[C6250a.f27911X[4] * jArr.length]);
            byteBufferWrap.order(byteOrder);
            for (long j8 : jArr) {
                byteBufferWrap.putInt((int) j8);
            }
            return new c(4, jArr.length, byteBufferWrap.array());
        }

        /* JADX INFO: renamed from: d */
        public static c m31078d(e eVar, ByteOrder byteOrder) {
            return m31079e(new e[]{eVar}, byteOrder);
        }

        /* JADX INFO: renamed from: e */
        public static c m31079e(e[] eVarArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[C6250a.f27911X[5] * eVarArr.length]);
            byteBufferWrap.order(byteOrder);
            for (e eVar : eVarArr) {
                byteBufferWrap.putInt((int) eVar.f27978a);
                byteBufferWrap.putInt((int) eVar.f27979b);
            }
            return new c(5, eVarArr.length, byteBufferWrap.array());
        }

        /* JADX INFO: renamed from: f */
        public static c m31080f(int i8, ByteOrder byteOrder) {
            return m31081g(new int[]{i8}, byteOrder);
        }

        /* JADX INFO: renamed from: g */
        public static c m31081g(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[C6250a.f27911X[3] * iArr.length]);
            byteBufferWrap.order(byteOrder);
            for (int i8 : iArr) {
                byteBufferWrap.putShort((short) i8);
            }
            return new c(3, iArr.length, byteBufferWrap.array());
        }

        /* JADX INFO: renamed from: h */
        public double m31082h(ByteOrder byteOrder) throws Throwable {
            Object objM31085k = m31085k(byteOrder);
            if (objM31085k == null) {
                throw new NumberFormatException("NULL can't be converted to a double value");
            }
            if (objM31085k instanceof String) {
                return Double.parseDouble((String) objM31085k);
            }
            if (objM31085k instanceof long[]) {
                long[] jArr = (long[]) objM31085k;
                if (jArr.length == 1) {
                    return jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objM31085k instanceof int[]) {
                int[] iArr = (int[]) objM31085k;
                if (iArr.length == 1) {
                    return iArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objM31085k instanceof double[]) {
                double[] dArr = (double[]) objM31085k;
                if (dArr.length == 1) {
                    return dArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(objM31085k instanceof e[])) {
                throw new NumberFormatException("Couldn't find a double value");
            }
            e[] eVarArr = (e[]) objM31085k;
            if (eVarArr.length == 1) {
                return eVarArr[0].m31087a();
            }
            throw new NumberFormatException("There are more than one component");
        }

        /* JADX INFO: renamed from: i */
        public int m31083i(ByteOrder byteOrder) throws Throwable {
            Object objM31085k = m31085k(byteOrder);
            if (objM31085k == null) {
                throw new NumberFormatException("NULL can't be converted to a integer value");
            }
            if (objM31085k instanceof String) {
                return Integer.parseInt((String) objM31085k);
            }
            if (objM31085k instanceof long[]) {
                long[] jArr = (long[]) objM31085k;
                if (jArr.length == 1) {
                    return (int) jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(objM31085k instanceof int[])) {
                throw new NumberFormatException("Couldn't find a integer value");
            }
            int[] iArr = (int[]) objM31085k;
            if (iArr.length == 1) {
                return iArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }

        /* JADX INFO: renamed from: j */
        public String m31084j(ByteOrder byteOrder) throws Throwable {
            Object objM31085k = m31085k(byteOrder);
            if (objM31085k == null) {
                return null;
            }
            if (objM31085k instanceof String) {
                return (String) objM31085k;
            }
            StringBuilder sb = new StringBuilder();
            int i8 = 0;
            if (objM31085k instanceof long[]) {
                long[] jArr = (long[]) objM31085k;
                while (i8 < jArr.length) {
                    sb.append(jArr[i8]);
                    i8++;
                    if (i8 != jArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (objM31085k instanceof int[]) {
                int[] iArr = (int[]) objM31085k;
                while (i8 < iArr.length) {
                    sb.append(iArr[i8]);
                    i8++;
                    if (i8 != iArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (objM31085k instanceof double[]) {
                double[] dArr = (double[]) objM31085k;
                while (i8 < dArr.length) {
                    sb.append(dArr[i8]);
                    i8++;
                    if (i8 != dArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (!(objM31085k instanceof e[])) {
                return null;
            }
            e[] eVarArr = (e[]) objM31085k;
            while (i8 < eVarArr.length) {
                sb.append(eVarArr[i8].f27978a);
                sb.append('/');
                sb.append(eVarArr[i8].f27979b);
                i8++;
                if (i8 != eVarArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }

        /* JADX WARN: Code duplicated, block: B:108:0x0163 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:124:? A[SYNTHETIC] */
        /* JADX WARN: Not initialized variable reg: 4, insn: 0x0032: MOVE (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]) (LINE:51), block:B:18:0x0031 */
        /* JADX INFO: renamed from: k */
        Object m31085k(ByteOrder byteOrder) throws Throwable {
            Throwable th;
            IOException iOException;
            b bVar;
            InputStream inputStream;
            byte b9;
            byte b10;
            Object str;
            InputStream inputStream2 = null;
            try {
                try {
                    bVar = new b(this.f27973d);
                    try {
                        bVar.m31073m(byteOrder);
                        int length = 0;
                        switch (this.f27970a) {
                            case 1:
                            case 6:
                                byte[] bArr = this.f27973d;
                                if (bArr.length == 1 && (b9 = bArr[0]) >= 0 && b9 <= 1) {
                                    str = new String(new char[]{(char) (b9 + 48)});
                                    break;
                                } else {
                                    String str2 = new String(bArr, C6250a.f27929p0);
                                    try {
                                        bVar.close();
                                        return str2;
                                    } catch (IOException e9) {
                                        Log.e("ExifInterface", "IOException occurred while closing InputStream", e9);
                                        return str2;
                                    }
                                }
                                break;
                            case 2:
                            case 7:
                                if (this.f27971b >= C6250a.f27912Y.length) {
                                    int i8 = 0;
                                    while (true) {
                                        if (i8 >= C6250a.f27912Y.length) {
                                            length = C6250a.f27912Y.length;
                                        } else if (this.f27973d[i8] == C6250a.f27912Y[i8]) {
                                            i8++;
                                        }
                                    }
                                }
                                StringBuilder sb = new StringBuilder();
                                while (length < this.f27971b && (b10 = this.f27973d[length]) != 0) {
                                    if (b10 >= 32) {
                                        sb.append((char) b10);
                                    } else {
                                        sb.append('?');
                                    }
                                    length++;
                                }
                                str = sb.toString();
                                break;
                            case 3:
                                int[] iArr = new int[this.f27971b];
                                while (true) {
                                    str = iArr;
                                    if (length < this.f27971b) {
                                        iArr[length] = bVar.readUnsignedShort();
                                        length++;
                                    }
                                }
                                break;
                            case 4:
                                long[] jArr = new long[this.f27971b];
                                while (true) {
                                    str = jArr;
                                    if (length < this.f27971b) {
                                        jArr[length] = bVar.m31072k();
                                        length++;
                                    }
                                }
                                break;
                            case 5:
                                e[] eVarArr = new e[this.f27971b];
                                while (true) {
                                    str = eVarArr;
                                    if (length < this.f27971b) {
                                        eVarArr[length] = new e(bVar.m31072k(), bVar.m31072k(), null);
                                        length++;
                                    }
                                }
                                break;
                            case 8:
                                int[] iArr2 = new int[this.f27971b];
                                while (true) {
                                    str = iArr2;
                                    if (length < this.f27971b) {
                                        iArr2[length] = bVar.readShort();
                                        length++;
                                    }
                                }
                                break;
                            case DateTimeConstants.SEPTEMBER /* 9 */:
                                int[] iArr3 = new int[this.f27971b];
                                while (true) {
                                    str = iArr3;
                                    if (length < this.f27971b) {
                                        iArr3[length] = bVar.readInt();
                                        length++;
                                    }
                                }
                                break;
                            case DateTimeConstants.OCTOBER /* 10 */:
                                e[] eVarArr2 = new e[this.f27971b];
                                while (true) {
                                    str = eVarArr2;
                                    if (length < this.f27971b) {
                                        eVarArr2[length] = new e(bVar.readInt(), bVar.readInt(), null);
                                        length++;
                                    }
                                }
                                break;
                            case DateTimeConstants.NOVEMBER /* 11 */:
                                double[] dArr = new double[this.f27971b];
                                while (true) {
                                    str = dArr;
                                    if (length < this.f27971b) {
                                        dArr[length] = bVar.readFloat();
                                        length++;
                                    }
                                }
                                break;
                            case DateTimeConstants.DECEMBER /* 12 */:
                                double[] dArr2 = new double[this.f27971b];
                                while (true) {
                                    str = dArr2;
                                    if (length < this.f27971b) {
                                        dArr2[length] = bVar.readDouble();
                                        length++;
                                    }
                                }
                                break;
                            default:
                                try {
                                    bVar.close();
                                    return null;
                                } catch (IOException e10) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e10);
                                    return null;
                                }
                        }
                        try {
                            bVar.close();
                            return str;
                        } catch (IOException e11) {
                            Log.e("ExifInterface", "IOException occurred while closing InputStream", e11);
                            return str;
                        }
                    } catch (IOException e12) {
                        iOException = e12;
                        Log.w("ExifInterface", "IOException occurred during reading a value", iOException);
                        if (bVar != null) {
                            try {
                                bVar.close();
                            } catch (IOException e13) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e13);
                            }
                        }
                        return null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    inputStream2 = inputStream;
                    if (inputStream2 != null) {
                        throw th;
                    }
                    try {
                        inputStream2.close();
                        throw th;
                    } catch (IOException e14) {
                        Log.e("ExifInterface", "IOException occurred while closing InputStream", e14);
                        throw th;
                    }
                }
            } catch (IOException e15) {
                iOException = e15;
                bVar = null;
            } catch (Throwable th3) {
                th = th3;
                if (inputStream2 != null) {
                    throw th;
                }
                inputStream2.close();
                throw th;
            }
        }

        public String toString() {
            return "(" + C6250a.f27910W[this.f27970a] + ", data length:" + this.f27973d.length + ")";
        }

        c(int i8, int i9, long j8, byte[] bArr) {
            this.f27970a = i8;
            this.f27971b = i9;
            this.f27972c = j8;
            this.f27973d = bArr;
        }
    }

    /* JADX INFO: renamed from: h0.a$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class e {

        /* JADX INFO: renamed from: a */
        public final long f27978a;

        /* JADX INFO: renamed from: b */
        public final long f27979b;

        /* synthetic */ e(long j8, long j9, a aVar) {
            this(j8, j9);
        }

        /* JADX INFO: renamed from: a */
        public double m31087a() {
            return this.f27978a / this.f27979b;
        }

        public String toString() {
            return this.f27978a + "/" + this.f27979b;
        }

        private e(long j8, long j9) {
            if (j9 == 0) {
                this.f27978a = 0L;
                this.f27979b = 1L;
            } else {
                this.f27978a = j8;
                this.f27979b = j9;
            }
        }
    }

    static {
        d[] dVarArr = {new d("NewSubfileType", 254, 4), new d("SubfileType", 255, 4), new d("ImageWidth", 256, 3, 4), new d("ImageLength", 257, 3, 4), new d("BitsPerSample", 258, 3), new d("Compression", 259, 3), new d("PhotometricInterpretation", 262, 3), new d("ImageDescription", 270, 2), new d("Make", 271, 2), new d("Model", 272, 2), new d("StripOffsets", 273, 3, 4), new d("Orientation", 274, 3), new d("SamplesPerPixel", 277, 3), new d("RowsPerStrip", 278, 3, 4), new d("StripByteCounts", 279, 3, 4), new d("XResolution", 282, 5), new d("YResolution", 283, 5), new d("PlanarConfiguration", 284, 3), new d("ResolutionUnit", 296, 3), new d("TransferFunction", 301, 3), new d("Software", 305, 2), new d("DateTime", 306, 2), new d("Artist", 315, 2), new d("WhitePoint", 318, 5), new d("PrimaryChromaticities", 319, 5), new d("SubIFDPointer", 330, 4), new d("JPEGInterchangeFormat", 513, 4), new d("JPEGInterchangeFormatLength", 514, 4), new d("YCbCrCoefficients", 529, 5), new d("YCbCrSubSampling", 530, 3), new d("YCbCrPositioning", 531, 3), new d("ReferenceBlackWhite", 532, 5), new d("Copyright", 33432, 2), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("SensorTopBorder", 4, 4), new d("SensorLeftBorder", 5, 4), new d("SensorBottomBorder", 6, 4), new d("SensorRightBorder", 7, 4), new d("ISO", 23, 3), new d("JpgFromRaw", 46, 7), new d("Xmp", 700, 1)};
        f27913Z = dVarArr;
        d[] dVarArr2 = {new d("ExposureTime", 33434, 5), new d("FNumber", 33437, 5), new d("ExposureProgram", 34850, 3), new d("SpectralSensitivity", 34852, 2), new d("PhotographicSensitivity", 34855, 3), new d("OECF", 34856, 7), new d("SensitivityType", 34864, 3), new d("StandardOutputSensitivity", 34865, 4), new d("RecommendedExposureIndex", 34866, 4), new d("ISOSpeed", 34867, 4), new d("ISOSpeedLatitudeyyy", 34868, 4), new d("ISOSpeedLatitudezzz", 34869, 4), new d("ExifVersion", 36864, 2), new d("DateTimeOriginal", 36867, 2), new d("DateTimeDigitized", 36868, 2), new d("OffsetTime", 36880, 2), new d("OffsetTimeOriginal", 36881, 2), new d("OffsetTimeDigitized", 36882, 2), new d("ComponentsConfiguration", 37121, 7), new d("CompressedBitsPerPixel", 37122, 5), new d("ShutterSpeedValue", 37377, 10), new d("ApertureValue", 37378, 5), new d("BrightnessValue", 37379, 10), new d("ExposureBiasValue", 37380, 10), new d("MaxApertureValue", 37381, 5), new d("SubjectDistance", 37382, 5), new d("MeteringMode", 37383, 3), new d("LightSource", 37384, 3), new d("Flash", 37385, 3), new d("FocalLength", 37386, 5), new d("SubjectArea", 37396, 3), new d("MakerNote", 37500, 7), new d("UserComment", 37510, 7), new d("SubSecTime", 37520, 2), new d("SubSecTimeOriginal", 37521, 2), new d("SubSecTimeDigitized", 37522, 2), new d("FlashpixVersion", 40960, 7), new d("ColorSpace", 40961, 3), new d("PixelXDimension", 40962, 3, 4), new d("PixelYDimension", 40963, 3, 4), new d("RelatedSoundFile", 40964, 2), new d("InteroperabilityIFDPointer", 40965, 4), new d("FlashEnergy", 41483, 5), new d("SpatialFrequencyResponse", 41484, 7), new d("FocalPlaneXResolution", 41486, 5), new d("FocalPlaneYResolution", 41487, 5), new d("FocalPlaneResolutionUnit", 41488, 3), new d("SubjectLocation", 41492, 3), new d("ExposureIndex", 41493, 5), new d("SensingMethod", 41495, 3), new d("FileSource", 41728, 7), new d("SceneType", 41729, 7), new d("CFAPattern", 41730, 7), new d("CustomRendered", 41985, 3), new d("ExposureMode", 41986, 3), new d("WhiteBalance", 41987, 3), new d("DigitalZoomRatio", 41988, 5), new d("FocalLengthIn35mmFilm", 41989, 3), new d("SceneCaptureType", 41990, 3), new d("GainControl", 41991, 3), new d("Contrast", 41992, 3), new d("Saturation", 41993, 3), new d("Sharpness", 41994, 3), new d("DeviceSettingDescription", 41995, 7), new d("SubjectDistanceRange", 41996, 3), new d("ImageUniqueID", 42016, 2), new d("CameraOwnerName", 42032, 2), new d("BodySerialNumber", 42033, 2), new d("LensSpecification", 42034, 5), new d("LensMake", 42035, 2), new d("LensModel", 42036, 2), new d("Gamma", 42240, 5), new d("DNGVersion", 50706, 1), new d("DefaultCropSize", 50720, 3, 4)};
        f27914a0 = dVarArr2;
        d[] dVarArr3 = {new d("GPSVersionID", 0, 1), new d("GPSLatitudeRef", 1, 2), new d("GPSLatitude", 2, 5, 10), new d("GPSLongitudeRef", 3, 2), new d("GPSLongitude", 4, 5, 10), new d("GPSAltitudeRef", 5, 1), new d("GPSAltitude", 6, 5), new d("GPSTimeStamp", 7, 5), new d("GPSSatellites", 8, 2), new d("GPSStatus", 9, 2), new d("GPSMeasureMode", 10, 2), new d("GPSDOP", 11, 5), new d("GPSSpeedRef", 12, 2), new d("GPSSpeed", 13, 5), new d("GPSTrackRef", 14, 2), new d("GPSTrack", 15, 5), new d("GPSImgDirectionRef", 16, 2), new d("GPSImgDirection", 17, 5), new d("GPSMapDatum", 18, 2), new d("GPSDestLatitudeRef", 19, 2), new d("GPSDestLatitude", 20, 5), new d("GPSDestLongitudeRef", 21, 2), new d("GPSDestLongitude", 22, 5), new d("GPSDestBearingRef", 23, 2), new d("GPSDestBearing", 24, 5), new d("GPSDestDistanceRef", 25, 2), new d("GPSDestDistance", 26, 5), new d("GPSProcessingMethod", 27, 7), new d("GPSAreaInformation", 28, 7), new d("GPSDateStamp", 29, 2), new d("GPSDifferential", 30, 3), new d("GPSHPositioningError", 31, 5)};
        f27915b0 = dVarArr3;
        d[] dVarArr4 = {new d("InteroperabilityIndex", 1, 2)};
        f27916c0 = dVarArr4;
        d[] dVarArr5 = {new d("NewSubfileType", 254, 4), new d("SubfileType", 255, 4), new d("ThumbnailImageWidth", 256, 3, 4), new d("ThumbnailImageLength", 257, 3, 4), new d("BitsPerSample", 258, 3), new d("Compression", 259, 3), new d("PhotometricInterpretation", 262, 3), new d("ImageDescription", 270, 2), new d("Make", 271, 2), new d("Model", 272, 2), new d("StripOffsets", 273, 3, 4), new d("ThumbnailOrientation", 274, 3), new d("SamplesPerPixel", 277, 3), new d("RowsPerStrip", 278, 3, 4), new d("StripByteCounts", 279, 3, 4), new d("XResolution", 282, 5), new d("YResolution", 283, 5), new d("PlanarConfiguration", 284, 3), new d("ResolutionUnit", 296, 3), new d("TransferFunction", 301, 3), new d("Software", 305, 2), new d("DateTime", 306, 2), new d("Artist", 315, 2), new d("WhitePoint", 318, 5), new d("PrimaryChromaticities", 319, 5), new d("SubIFDPointer", 330, 4), new d("JPEGInterchangeFormat", 513, 4), new d("JPEGInterchangeFormatLength", 514, 4), new d("YCbCrCoefficients", 529, 5), new d("YCbCrSubSampling", 530, 3), new d("YCbCrPositioning", 531, 3), new d("ReferenceBlackWhite", 532, 5), new d("Copyright", 33432, 2), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("DNGVersion", 50706, 1), new d("DefaultCropSize", 50720, 3, 4)};
        f27917d0 = dVarArr5;
        f27918e0 = new d("StripOffsets", 273, 3);
        d[] dVarArr6 = {new d("ThumbnailImage", 256, 7), new d("CameraSettingsIFDPointer", 8224, 4), new d("ImageProcessingIFDPointer", 8256, 4)};
        f27919f0 = dVarArr6;
        d[] dVarArr7 = {new d("PreviewImageStart", 257, 4), new d("PreviewImageLength", 258, 4)};
        f27920g0 = dVarArr7;
        d[] dVarArr8 = {new d("AspectFrame", 4371, 3)};
        f27921h0 = dVarArr8;
        d[] dVarArr9 = {new d("ColorSpace", 55, 3)};
        f27922i0 = dVarArr9;
        d[][] dVarArr10 = {dVarArr, dVarArr2, dVarArr3, dVarArr4, dVarArr5, dVarArr, dVarArr6, dVarArr7, dVarArr8, dVarArr9};
        f27923j0 = dVarArr10;
        f27924k0 = new d[]{new d("SubIFDPointer", 330, 4), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("InteroperabilityIFDPointer", 40965, 4), new d("CameraSettingsIFDPointer", 8224, 1), new d("ImageProcessingIFDPointer", 8256, 1)};
        f27925l0 = new HashMap[dVarArr10.length];
        f27926m0 = new HashMap[dVarArr10.length];
        f27927n0 = Collections.unmodifiableSet(new HashSet(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance")));
        f27928o0 = new HashMap();
        Charset charsetForName = Charset.forName("US-ASCII");
        f27929p0 = charsetForName;
        f27930q0 = "Exif\u0000\u0000".getBytes(charsetForName);
        f27931r0 = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        Locale locale = Locale.US;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale);
        f27908U = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale);
        f27909V = simpleDateFormat2;
        simpleDateFormat2.setTimeZone(TimeZone.getTimeZone("UTC"));
        int i8 = 0;
        while (true) {
            d[][] dVarArr11 = f27923j0;
            if (i8 >= dVarArr11.length) {
                HashMap map = f27928o0;
                d[] dVarArr12 = f27924k0;
                map.put(Integer.valueOf(dVarArr12[0].f27974a), 5);
                map.put(Integer.valueOf(dVarArr12[1].f27974a), 1);
                map.put(Integer.valueOf(dVarArr12[2].f27974a), 2);
                map.put(Integer.valueOf(dVarArr12[3].f27974a), 3);
                map.put(Integer.valueOf(dVarArr12[4].f27974a), 7);
                map.put(Integer.valueOf(dVarArr12[5].f27974a), 8);
                f27932s0 = Pattern.compile(".*[1-9].*");
                f27933t0 = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                f27934u0 = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                f27936v0 = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            f27925l0[i8] = new HashMap();
            f27926m0[i8] = new HashMap();
            for (d dVar : dVarArr11[i8]) {
                f27925l0[i8].put(Integer.valueOf(dVar.f27974a), dVar);
                f27926m0[i8].put(dVar.f27975b, dVar);
            }
            i8++;
        }
    }

    public C6250a(InputStream inputStream) {
        this(inputStream, 0);
    }

    /* JADX INFO: renamed from: A */
    private boolean m31023A(byte[] bArr) {
        byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
        for (int i8 = 0; i8 < bytes.length; i8++) {
            if (bArr[i8] != bytes[i8]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: B */
    private boolean m31024B(byte[] bArr) throws Throwable {
        b bVar = null;
        try {
            b bVar2 = new b(bArr);
            try {
                ByteOrder byteOrderM31032J = m31032J(bVar2);
                this.f27948h = byteOrderM31032J;
                bVar2.m31073m(byteOrderM31032J);
                boolean z8 = bVar2.readShort() == 85;
                bVar2.close();
                return z8;
            } catch (Exception unused) {
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                return false;
            } catch (Throwable th) {
                th = th;
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: C */
    private static boolean m31025C(FileDescriptor fileDescriptor) {
        try {
            Os.lseek(fileDescriptor, 0L, OsConstants.SEEK_CUR);
            return true;
        } catch (Exception unused) {
            if (!f27935v) {
                return false;
            }
            Log.d("ExifInterface", "The file descriptor for the given input is not seekable");
            return false;
        }
    }

    /* JADX INFO: renamed from: D */
    private boolean m31026D(HashMap map) {
        c cVar;
        int iM31083i;
        c cVar2 = (c) map.get("BitsPerSample");
        if (cVar2 != null) {
            int[] iArr = (int[]) cVar2.m31085k(this.f27948h);
            int[] iArr2 = f27939y;
            if (Arrays.equals(iArr2, iArr)) {
                return true;
            }
            if (this.f27944d == 3 && (cVar = (c) map.get("PhotometricInterpretation")) != null && (((iM31083i = cVar.m31083i(this.f27948h)) == 1 && Arrays.equals(iArr, f27888A)) || (iM31083i == 6 && Arrays.equals(iArr, iArr2)))) {
                return true;
            }
        }
        if (!f27935v) {
            return false;
        }
        Log.d("ExifInterface", "Unsupported data type value");
        return false;
    }

    /* JADX INFO: renamed from: E */
    private boolean m31027E(HashMap map) {
        c cVar = (c) map.get("ImageLength");
        c cVar2 = (c) map.get("ImageWidth");
        if (cVar == null || cVar2 == null) {
            return false;
        }
        return cVar.m31083i(this.f27948h) <= 512 && cVar2.m31083i(this.f27948h) <= 512;
    }

    /* JADX INFO: renamed from: F */
    private boolean m31028F(byte[] bArr) {
        int i8 = 0;
        while (true) {
            byte[] bArr2 = f27899L;
            if (i8 >= bArr2.length) {
                int i9 = 0;
                while (true) {
                    byte[] bArr3 = f27900M;
                    if (i9 >= bArr3.length) {
                        return true;
                    }
                    if (bArr[f27899L.length + i9 + 4] != bArr3[i9]) {
                        return false;
                    }
                    i9++;
                }
            } else {
                if (bArr[i8] != bArr2[i8]) {
                    return false;
                }
                i8++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00af A[Catch: all -> 0x0013, TRY_LEAVE, TryCatch #2 {all -> 0x0013, blocks: (B:3:0x0002, B:5:0x0007, B:12:0x001c, B:14:0x0020, B:15:0x002e, B:17:0x0036, B:19:0x003f, B:38:0x0071, B:25:0x0050, B:32:0x005e, B:35:0x0066, B:36:0x006a, B:37:0x006e, B:39:0x007b, B:41:0x0085, B:44:0x008d, B:47:0x0095, B:50:0x009d, B:55:0x00ab, B:57:0x00af), top: B:66:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:70:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: G */
    private void m31029G(InputStream inputStream) {
        boolean z8;
        for (int i8 = 0; i8 < f27923j0.length; i8++) {
            try {
                try {
                    this.f27946f[i8] = new HashMap();
                } catch (Throwable th) {
                    m31047e();
                    if (f27935v) {
                        m31031I();
                    }
                    throw th;
                }
            } catch (IOException e9) {
                e = e9;
                z8 = f27935v;
                if (z8) {
                    Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file (ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e);
                }
                m31047e();
                if (z8) {
                    m31031I();
                    return;
                }
                return;
            } catch (UnsupportedOperationException e10) {
                e = e10;
                z8 = f27935v;
                if (z8) {
                    Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file (ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e);
                }
                m31047e();
                if (z8) {
                    m31031I();
                    return;
                }
                return;
            }
        }
        if (!this.f27945e) {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
            this.f27944d = m31051k(bufferedInputStream);
            inputStream = bufferedInputStream;
        }
        if (m31038P(this.f27944d)) {
            f fVar = new f(inputStream);
            if (!this.f27945e) {
                int i9 = this.f27944d;
                if (i9 == 12 || i9 == 15) {
                    m31049i(fVar, i9);
                } else if (i9 == 7) {
                    m31052l(fVar);
                } else if (i9 == 10) {
                    m31056q(fVar);
                } else {
                    m31055o(fVar);
                }
            } else if (!m31057r(fVar)) {
                m31047e();
                if (f27935v) {
                    m31031I();
                    return;
                }
                return;
            }
            fVar.m31088r(this.f27956p);
            m31037O(fVar);
        } else {
            b bVar = new b(inputStream);
            int i10 = this.f27944d;
            if (i10 == 4) {
                m31050j(bVar, 0, 0);
            } else if (i10 == 13) {
                m31053m(bVar);
            } else if (i10 == 9) {
                m31054n(bVar);
            } else if (i10 == 14) {
                m31058s(bVar);
            }
        }
        m31047e();
        if (f27935v) {
            m31031I();
        }
    }

    /* JADX INFO: renamed from: H */
    private void m31030H(b bVar) throws IOException {
        ByteOrder byteOrderM31032J = m31032J(bVar);
        this.f27948h = byteOrderM31032J;
        bVar.m31073m(byteOrderM31032J);
        int unsignedShort = bVar.readUnsignedShort();
        int i8 = this.f27944d;
        if (i8 != 7 && i8 != 10 && unsignedShort != 42) {
            throw new IOException("Invalid start code: " + Integer.toHexString(unsignedShort));
        }
        int i9 = bVar.readInt();
        if (i9 < 8) {
            throw new IOException("Invalid first Ifd offset: " + i9);
        }
        int i10 = i9 - 8;
        if (i10 > 0) {
            bVar.m31074n(i10);
        }
    }

    /* JADX INFO: renamed from: I */
    private void m31031I() {
        for (int i8 = 0; i8 < this.f27946f.length; i8++) {
            Log.d("ExifInterface", "The size of tag group[" + i8 + "]: " + this.f27946f[i8].size());
            for (Map.Entry entry : this.f27946f[i8].entrySet()) {
                c cVar = (c) entry.getValue();
                Log.d("ExifInterface", "tagName: " + ((String) entry.getKey()) + ", tagType: " + cVar.toString() + ", tagValue: '" + cVar.m31084j(this.f27948h) + "'");
            }
        }
    }

    /* JADX INFO: renamed from: J */
    private ByteOrder m31032J(b bVar) throws IOException {
        short s8 = bVar.readShort();
        if (s8 == 18761) {
            if (f27935v) {
                Log.d("ExifInterface", "readExifSegment: Byte Align II");
            }
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s8 == 19789) {
            if (f27935v) {
                Log.d("ExifInterface", "readExifSegment: Byte Align MM");
            }
            return ByteOrder.BIG_ENDIAN;
        }
        throw new IOException("Invalid byte order: " + Integer.toHexString(s8));
    }

    /* JADX INFO: renamed from: K */
    private void m31033K(byte[] bArr, int i8) throws IOException {
        f fVar = new f(bArr);
        m31030H(fVar);
        m31034L(fVar, i8);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0298  */
    /* JADX WARN: Code duplicated, block: B:102:0x02af  */
    /* JADX WARN: Code duplicated, block: B:105:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:107:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:110:0x030c  */
    /* JADX WARN: Code duplicated, block: B:112:0x0316  */
    /* JADX WARN: Code duplicated, block: B:121:0x0342  */
    /* JADX WARN: Code duplicated, block: B:148:0x0345 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x013e  */
    /* JADX WARN: Code duplicated, block: B:47:0x0145  */
    /* JADX WARN: Code duplicated, block: B:49:0x014b  */
    /* JADX WARN: Code duplicated, block: B:51:0x0153  */
    /* JADX WARN: Code duplicated, block: B:52:0x016a  */
    /* JADX WARN: Code duplicated, block: B:55:0x0171  */
    /* JADX WARN: Code duplicated, block: B:57:0x017b  */
    /* JADX WARN: Code duplicated, block: B:58:0x017d  */
    /* JADX WARN: Code duplicated, block: B:59:0x0182  */
    /* JADX WARN: Code duplicated, block: B:61:0x0185  */
    /* JADX WARN: Code duplicated, block: B:65:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:68:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:71:0x0204  */
    /* JADX WARN: Code duplicated, block: B:73:0x0207  */
    /* JADX WARN: Code duplicated, block: B:75:0x020b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x020d  */
    /* JADX WARN: Code duplicated, block: B:78:0x0211  */
    /* JADX WARN: Code duplicated, block: B:83:0x021e  */
    /* JADX WARN: Code duplicated, block: B:84:0x0223  */
    /* JADX WARN: Code duplicated, block: B:85:0x0228  */
    /* JADX WARN: Code duplicated, block: B:87:0x022f  */
    /* JADX WARN: Code duplicated, block: B:90:0x024d  */
    /* JADX WARN: Code duplicated, block: B:99:0x0296 A[DONT_INVERT] */
    /* JADX WARN: Instruction removed from duplicated block: B:100:0x0298, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:102:0x02af, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:51:0x0153, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:68:0x01e4, please report this as an issue */
    /* JADX INFO: renamed from: L */
    private void m31034L(f fVar, int i8) throws IOException {
        int i9;
        short s8;
        long j8;
        boolean z8;
        Integer num;
        int unsignedShort;
        long jM31072k;
        String str;
        int i10;
        this.f27947g.add(Integer.valueOf(fVar.m31070b()));
        short s9 = fVar.readShort();
        if (f27935v) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + ((int) s9));
        }
        if (s9 <= 0) {
            return;
        }
        short s10 = 0;
        while (s10 < s9) {
            int unsignedShort2 = fVar.readUnsignedShort();
            int unsignedShort3 = fVar.readUnsignedShort();
            int i11 = fVar.readInt();
            long jM31070b = ((long) fVar.m31070b()) + 4;
            d dVar = (d) f27925l0[i8].get(Integer.valueOf(unsignedShort2));
            boolean z9 = f27935v;
            if (z9) {
                i9 = 4;
                Log.d("ExifInterface", String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", Integer.valueOf(i8), Integer.valueOf(unsignedShort2), dVar != null ? dVar.f27975b : null, Integer.valueOf(unsignedShort3), Integer.valueOf(i11)));
            } else {
                i9 = 4;
            }
            if (dVar != null) {
                if (unsignedShort3 > 0) {
                    int[] iArr = f27911X;
                    if (unsignedShort3 < iArr.length) {
                        if (dVar.m31086a(unsignedShort3)) {
                            if (unsignedShort3 == 7) {
                                unsignedShort3 = dVar.f27976c;
                            }
                            s8 = s10;
                            j8 = ((long) i11) * ((long) iArr[unsignedShort3]);
                            if (j8 < 0 || j8 > 2147483647L) {
                                if (z9) {
                                    Log.d("ExifInterface", "Skip the tag entry since the number of components is invalid: " + i11);
                                }
                                z8 = false;
                            } else {
                                z8 = true;
                            }
                        } else if (z9) {
                            Log.d("ExifInterface", "Skip the tag entry since data format (" + f27910W[unsignedShort3] + ") is unexpected for tag: " + dVar.f27975b);
                        }
                    }
                    if (z8) {
                        if (j8 > 4) {
                            i10 = fVar.readInt();
                            if (z9) {
                                Log.d("ExifInterface", "seek to data offset: " + i10);
                            }
                            if (this.f27944d == 7) {
                                if ("MakerNote".equals(dVar.f27975b)) {
                                    this.f27957q = i10;
                                } else if (i8 != 6 && "ThumbnailImage".equals(dVar.f27975b)) {
                                    this.f27958r = i10;
                                    this.f27959s = i11;
                                    c cVarM31080f = c.m31080f(6, this.f27948h);
                                    c cVarM31076b = c.m31076b(this.f27958r, this.f27948h);
                                    c cVarM31076b2 = c.m31076b(this.f27959s, this.f27948h);
                                    this.f27946f[i9].put("Compression", cVarM31080f);
                                    this.f27946f[i9].put("JPEGInterchangeFormat", cVarM31076b);
                                    this.f27946f[i9].put("JPEGInterchangeFormatLength", cVarM31076b2);
                                }
                            }
                            fVar.m31088r(i10);
                        } else {
                            unsignedShort2 = unsignedShort2;
                            i11 = i11;
                            z9 = z9;
                        }
                        num = (Integer) f27928o0.get(Integer.valueOf(unsignedShort2));
                        if (z9) {
                            Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j8);
                        }
                        if (num != null) {
                            if (unsignedShort3 != 3) {
                                if (unsignedShort3 == i9) {
                                    jM31072k = fVar.m31072k();
                                } else if (unsignedShort3 == 8) {
                                    unsignedShort = fVar.readShort();
                                } else if (unsignedShort3 != 9 || unsignedShort3 == 13) {
                                    unsignedShort = fVar.readInt();
                                } else {
                                    jM31072k = -1;
                                }
                                if (z9) {
                                    Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(jM31072k), dVar.f27975b));
                                }
                                if (jM31072k > 0 || (fVar.m31069a() != -1 && jM31072k >= fVar.m31069a())) {
                                    if (z9) {
                                        str = "Skip jump into the IFD since its offset is invalid: " + jM31072k;
                                        if (fVar.m31069a() != -1) {
                                            str = str + " (total length: " + fVar.m31069a() + ")";
                                        }
                                        Log.d("ExifInterface", str);
                                    }
                                } else if (!this.f27947g.contains(Integer.valueOf((int) jM31072k))) {
                                    fVar.m31088r(jM31072k);
                                    m31034L(fVar, num.intValue());
                                } else if (z9) {
                                    Log.d("ExifInterface", "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + jM31072k + ")");
                                }
                                fVar.m31088r(jM31070b);
                            } else {
                                unsignedShort = fVar.readUnsignedShort();
                            }
                            jM31072k = unsignedShort;
                            if (z9) {
                                Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(jM31072k), dVar.f27975b));
                            }
                            if (jM31072k > 0) {
                                if (z9) {
                                    str = "Skip jump into the IFD since its offset is invalid: " + jM31072k;
                                    if (fVar.m31069a() != -1) {
                                        str = str + " (total length: " + fVar.m31069a() + ")";
                                    }
                                    Log.d("ExifInterface", str);
                                }
                            } else if (z9) {
                                str = "Skip jump into the IFD since its offset is invalid: " + jM31072k;
                                if (fVar.m31069a() != -1) {
                                    str = str + " (total length: " + fVar.m31069a() + ")";
                                }
                                Log.d("ExifInterface", str);
                            }
                            fVar.m31088r(jM31070b);
                        } else {
                            int iM31070b = fVar.m31070b() + this.f27956p;
                            byte[] bArr = new byte[(int) j8];
                            fVar.readFully(bArr);
                            c cVar = new c(unsignedShort3, i11, iM31070b, bArr);
                            this.f27946f[i8].put(dVar.f27975b, cVar);
                            if ("DNGVersion".equals(dVar.f27975b)) {
                                this.f27944d = 3;
                            }
                            if (((!"Make".equals(dVar.f27975b) || "Model".equals(dVar.f27975b)) && cVar.m31084j(this.f27948h).contains("PENTAX")) || ("Compression".equals(dVar.f27975b) && cVar.m31083i(this.f27948h) == 65535)) {
                                this.f27944d = 8;
                            }
                            if (fVar.m31070b() != jM31070b) {
                                fVar.m31088r(jM31070b);
                            }
                        }
                    } else {
                        fVar.m31088r(jM31070b);
                        s9 = s9;
                    }
                    s10 = (short) (s8 + 1);
                    s9 = s9;
                }
                s8 = s10;
                if (z9) {
                    Log.d("ExifInterface", "Skip the tag entry since data format is invalid: " + unsignedShort3);
                }
                j8 = 0;
                z8 = false;
                if (z8) {
                    fVar.m31088r(jM31070b);
                    s9 = s9;
                } else {
                    if (j8 > 4) {
                        i10 = fVar.readInt();
                        if (z9) {
                            Log.d("ExifInterface", "seek to data offset: " + i10);
                        }
                        if (this.f27944d == 7) {
                            if ("MakerNote".equals(dVar.f27975b)) {
                                this.f27957q = i10;
                            } else if (i8 != 6) {
                            }
                        }
                        fVar.m31088r(i10);
                    } else {
                        unsignedShort2 = unsignedShort2;
                        i11 = i11;
                        z9 = z9;
                    }
                    num = (Integer) f27928o0.get(Integer.valueOf(unsignedShort2));
                    if (z9) {
                        Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j8);
                    }
                    if (num != null) {
                        if (unsignedShort3 != 3) {
                            if (unsignedShort3 == i9) {
                                jM31072k = fVar.m31072k();
                            } else if (unsignedShort3 == 8) {
                                if (unsignedShort3 != 9) {
                                }
                                unsignedShort = fVar.readInt();
                            } else {
                                unsignedShort = fVar.readShort();
                            }
                            if (z9) {
                                Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(jM31072k), dVar.f27975b));
                            }
                            if (jM31072k > 0) {
                                if (z9) {
                                    str = "Skip jump into the IFD since its offset is invalid: " + jM31072k;
                                    if (fVar.m31069a() != -1) {
                                        str = str + " (total length: " + fVar.m31069a() + ")";
                                    }
                                    Log.d("ExifInterface", str);
                                }
                            } else if (z9) {
                                str = "Skip jump into the IFD since its offset is invalid: " + jM31072k;
                                if (fVar.m31069a() != -1) {
                                    str = str + " (total length: " + fVar.m31069a() + ")";
                                }
                                Log.d("ExifInterface", str);
                            }
                            fVar.m31088r(jM31070b);
                        } else {
                            unsignedShort = fVar.readUnsignedShort();
                        }
                        jM31072k = unsignedShort;
                        if (z9) {
                            Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(jM31072k), dVar.f27975b));
                        }
                        if (jM31072k > 0) {
                            if (z9) {
                                str = "Skip jump into the IFD since its offset is invalid: " + jM31072k;
                                if (fVar.m31069a() != -1) {
                                    str = str + " (total length: " + fVar.m31069a() + ")";
                                }
                                Log.d("ExifInterface", str);
                            }
                        } else if (z9) {
                            str = "Skip jump into the IFD since its offset is invalid: " + jM31072k;
                            if (fVar.m31069a() != -1) {
                                str = str + " (total length: " + fVar.m31069a() + ")";
                            }
                            Log.d("ExifInterface", str);
                        }
                        fVar.m31088r(jM31070b);
                    } else {
                        int iM31070b2 = fVar.m31070b() + this.f27956p;
                        byte[] bArr2 = new byte[(int) j8];
                        fVar.readFully(bArr2);
                        c cVar2 = new c(unsignedShort3, i11, iM31070b2, bArr2);
                        this.f27946f[i8].put(dVar.f27975b, cVar2);
                        if ("DNGVersion".equals(dVar.f27975b)) {
                            this.f27944d = 3;
                        }
                        if (!"Make".equals(dVar.f27975b)) {
                        }
                        this.f27944d = 8;
                        if (fVar.m31070b() != jM31070b) {
                            fVar.m31088r(jM31070b);
                        }
                    }
                }
                s10 = (short) (s8 + 1);
                s9 = s9;
            } else if (z9) {
                Log.d("ExifInterface", "Skip the tag entry since tag number is not defined: " + unsignedShort2);
            }
            s8 = s10;
            j8 = 0;
            z8 = false;
            if (z8) {
                fVar.m31088r(jM31070b);
                s9 = s9;
            } else {
                if (j8 > 4) {
                    i10 = fVar.readInt();
                    if (z9) {
                        Log.d("ExifInterface", "seek to data offset: " + i10);
                    }
                    if (this.f27944d == 7) {
                        if ("MakerNote".equals(dVar.f27975b)) {
                            this.f27957q = i10;
                        } else if (i8 != 6) {
                        }
                    }
                    fVar.m31088r(i10);
                } else {
                    unsignedShort2 = unsignedShort2;
                    i11 = i11;
                    z9 = z9;
                }
                num = (Integer) f27928o0.get(Integer.valueOf(unsignedShort2));
                if (z9) {
                    Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j8);
                }
                if (num != null) {
                    if (unsignedShort3 != 3) {
                        if (unsignedShort3 == i9) {
                            jM31072k = fVar.m31072k();
                        } else if (unsignedShort3 == 8) {
                            if (unsignedShort3 != 9) {
                            }
                            unsignedShort = fVar.readInt();
                        } else {
                            unsignedShort = fVar.readShort();
                        }
                        if (z9) {
                            Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(jM31072k), dVar.f27975b));
                        }
                        if (jM31072k > 0) {
                            if (z9) {
                                str = "Skip jump into the IFD since its offset is invalid: " + jM31072k;
                                if (fVar.m31069a() != -1) {
                                    str = str + " (total length: " + fVar.m31069a() + ")";
                                }
                                Log.d("ExifInterface", str);
                            }
                        } else if (z9) {
                            str = "Skip jump into the IFD since its offset is invalid: " + jM31072k;
                            if (fVar.m31069a() != -1) {
                                str = str + " (total length: " + fVar.m31069a() + ")";
                            }
                            Log.d("ExifInterface", str);
                        }
                        fVar.m31088r(jM31070b);
                    } else {
                        unsignedShort = fVar.readUnsignedShort();
                    }
                    jM31072k = unsignedShort;
                    if (z9) {
                        Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(jM31072k), dVar.f27975b));
                    }
                    if (jM31072k > 0) {
                        if (z9) {
                            str = "Skip jump into the IFD since its offset is invalid: " + jM31072k;
                            if (fVar.m31069a() != -1) {
                                str = str + " (total length: " + fVar.m31069a() + ")";
                            }
                            Log.d("ExifInterface", str);
                        }
                    } else if (z9) {
                        str = "Skip jump into the IFD since its offset is invalid: " + jM31072k;
                        if (fVar.m31069a() != -1) {
                            str = str + " (total length: " + fVar.m31069a() + ")";
                        }
                        Log.d("ExifInterface", str);
                    }
                    fVar.m31088r(jM31070b);
                } else {
                    int iM31070b3 = fVar.m31070b() + this.f27956p;
                    byte[] bArr3 = new byte[(int) j8];
                    fVar.readFully(bArr3);
                    c cVar3 = new c(unsignedShort3, i11, iM31070b3, bArr3);
                    this.f27946f[i8].put(dVar.f27975b, cVar3);
                    if ("DNGVersion".equals(dVar.f27975b)) {
                        this.f27944d = 3;
                    }
                    if (!"Make".equals(dVar.f27975b)) {
                    }
                    this.f27944d = 8;
                    if (fVar.m31070b() != jM31070b) {
                        fVar.m31088r(jM31070b);
                    }
                }
            }
            s10 = (short) (s8 + 1);
            s9 = s9;
        }
        int i12 = fVar.readInt();
        boolean z10 = f27935v;
        if (z10) {
            Log.d("ExifInterface", String.format("nextIfdOffset: %d", Integer.valueOf(i12)));
        }
        long j9 = i12;
        if (j9 <= 0) {
            if (z10) {
                Log.d("ExifInterface", "Stop reading file since a wrong offset may cause an infinite loop: " + i12);
                return;
            }
            return;
        }
        if (this.f27947g.contains(Integer.valueOf(i12))) {
            if (z10) {
                Log.d("ExifInterface", "Stop reading file since re-reading an IFD may cause an infinite loop: " + i12);
                return;
            }
            return;
        }
        fVar.m31088r(j9);
        if (this.f27946f[4].isEmpty()) {
            m31034L(fVar, 4);
        } else if (this.f27946f[5].isEmpty()) {
            m31034L(fVar, 5);
        }
    }

    /* JADX INFO: renamed from: M */
    private void m31035M(int i8, String str, String str2) {
        if (this.f27946f[i8].isEmpty() || this.f27946f[i8].get(str) == null) {
            return;
        }
        HashMap map = this.f27946f[i8];
        map.put(str2, (c) map.get(str));
        this.f27946f[i8].remove(str);
    }

    /* JADX INFO: renamed from: N */
    private void m31036N(f fVar, int i8) throws Throwable {
        c cVar = (c) this.f27946f[i8].get("ImageLength");
        c cVar2 = (c) this.f27946f[i8].get("ImageWidth");
        if (cVar == null || cVar2 == null) {
            c cVar3 = (c) this.f27946f[i8].get("JPEGInterchangeFormat");
            c cVar4 = (c) this.f27946f[i8].get("JPEGInterchangeFormatLength");
            if (cVar3 == null || cVar4 == null) {
                return;
            }
            int iM31083i = cVar3.m31083i(this.f27948h);
            int iM31083i2 = cVar3.m31083i(this.f27948h);
            fVar.m31088r(iM31083i);
            byte[] bArr = new byte[iM31083i2];
            fVar.readFully(bArr);
            m31050j(new b(bArr), iM31083i, i8);
        }
    }

    /* JADX INFO: renamed from: O */
    private void m31037O(b bVar) throws Throwable {
        HashMap map = this.f27946f[4];
        c cVar = (c) map.get("Compression");
        if (cVar == null) {
            this.f27955o = 6;
            m31060u(bVar, map);
            return;
        }
        int iM31083i = cVar.m31083i(this.f27948h);
        this.f27955o = iM31083i;
        if (iM31083i != 1) {
            if (iM31083i == 6) {
                m31060u(bVar, map);
                return;
            } else if (iM31083i != 7) {
                return;
            }
        }
        if (m31026D(map)) {
            m31061v(bVar, map);
        }
    }

    /* JADX INFO: renamed from: P */
    private static boolean m31038P(int i8) {
        return (i8 == 4 || i8 == 9 || i8 == 13 || i8 == 14) ? false : true;
    }

    /* JADX INFO: renamed from: Q */
    private void m31039Q(int i8, int i9) throws Throwable {
        if (this.f27946f[i8].isEmpty() || this.f27946f[i9].isEmpty()) {
            if (f27935v) {
                Log.d("ExifInterface", "Cannot perform swap since only one image data exists");
                return;
            }
            return;
        }
        c cVar = (c) this.f27946f[i8].get("ImageLength");
        c cVar2 = (c) this.f27946f[i8].get("ImageWidth");
        c cVar3 = (c) this.f27946f[i9].get("ImageLength");
        c cVar4 = (c) this.f27946f[i9].get("ImageWidth");
        if (cVar == null || cVar2 == null) {
            if (f27935v) {
                Log.d("ExifInterface", "First image does not contain valid size information");
                return;
            }
            return;
        }
        if (cVar3 == null || cVar4 == null) {
            if (f27935v) {
                Log.d("ExifInterface", "Second image does not contain valid size information");
                return;
            }
            return;
        }
        int iM31083i = cVar.m31083i(this.f27948h);
        int iM31083i2 = cVar2.m31083i(this.f27948h);
        int iM31083i3 = cVar3.m31083i(this.f27948h);
        int iM31083i4 = cVar4.m31083i(this.f27948h);
        if (iM31083i >= iM31083i3 || iM31083i2 >= iM31083i4) {
            return;
        }
        HashMap[] mapArr = this.f27946f;
        HashMap map = mapArr[i8];
        mapArr[i8] = mapArr[i9];
        mapArr[i9] = map;
    }

    /* JADX INFO: renamed from: R */
    private static void m31040R(CRC32 crc32, int i8) {
        crc32.update(i8 >>> 24);
        crc32.update(i8 >>> 16);
        crc32.update(i8 >>> 8);
        crc32.update(i8);
    }

    /* JADX INFO: renamed from: S */
    private void m31041S(f fVar, int i8) throws Throwable {
        c cVarM31080f;
        c cVarM31080f2;
        c cVar = (c) this.f27946f[i8].get("DefaultCropSize");
        c cVar2 = (c) this.f27946f[i8].get("SensorTopBorder");
        c cVar3 = (c) this.f27946f[i8].get("SensorLeftBorder");
        c cVar4 = (c) this.f27946f[i8].get("SensorBottomBorder");
        c cVar5 = (c) this.f27946f[i8].get("SensorRightBorder");
        if (cVar == null) {
            if (cVar2 == null || cVar3 == null || cVar4 == null || cVar5 == null) {
                m31036N(fVar, i8);
                return;
            }
            int iM31083i = cVar2.m31083i(this.f27948h);
            int iM31083i2 = cVar4.m31083i(this.f27948h);
            int iM31083i3 = cVar5.m31083i(this.f27948h);
            int iM31083i4 = cVar3.m31083i(this.f27948h);
            if (iM31083i2 <= iM31083i || iM31083i3 <= iM31083i4) {
                return;
            }
            c cVarM31080f3 = c.m31080f(iM31083i2 - iM31083i, this.f27948h);
            c cVarM31080f4 = c.m31080f(iM31083i3 - iM31083i4, this.f27948h);
            this.f27946f[i8].put("ImageLength", cVarM31080f3);
            this.f27946f[i8].put("ImageWidth", cVarM31080f4);
            return;
        }
        if (cVar.f27970a == 5) {
            e[] eVarArr = (e[]) cVar.m31085k(this.f27948h);
            if (eVarArr == null || eVarArr.length != 2) {
                Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(eVarArr));
                return;
            }
            cVarM31080f = c.m31078d(eVarArr[0], this.f27948h);
            cVarM31080f2 = c.m31078d(eVarArr[1], this.f27948h);
        } else {
            int[] iArr = (int[]) cVar.m31085k(this.f27948h);
            if (iArr == null || iArr.length != 2) {
                Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                return;
            }
            cVarM31080f = c.m31080f(iArr[0], this.f27948h);
            cVarM31080f2 = c.m31080f(iArr[1], this.f27948h);
        }
        this.f27946f[i8].put("ImageWidth", cVarM31080f);
        this.f27946f[i8].put("ImageLength", cVarM31080f2);
    }

    /* JADX INFO: renamed from: T */
    private void m31042T() throws Throwable {
        m31039Q(0, 5);
        m31039Q(0, 4);
        m31039Q(5, 4);
        c cVar = (c) this.f27946f[1].get("PixelXDimension");
        c cVar2 = (c) this.f27946f[1].get("PixelYDimension");
        if (cVar != null && cVar2 != null) {
            this.f27946f[0].put("ImageWidth", cVar);
            this.f27946f[0].put("ImageLength", cVar2);
        }
        if (this.f27946f[4].isEmpty() && m31027E(this.f27946f[5])) {
            HashMap[] mapArr = this.f27946f;
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap();
        }
        if (!m31027E(this.f27946f[4])) {
            Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
        }
        m31035M(0, "ThumbnailOrientation", "Orientation");
        m31035M(0, "ThumbnailImageLength", "ImageLength");
        m31035M(0, "ThumbnailImageWidth", "ImageWidth");
        m31035M(5, "ThumbnailOrientation", "Orientation");
        m31035M(5, "ThumbnailImageLength", "ImageLength");
        m31035M(5, "ThumbnailImageWidth", "ImageWidth");
        m31035M(4, "Orientation", "ThumbnailOrientation");
        m31035M(4, "ImageLength", "ThumbnailImageLength");
        m31035M(4, "ImageWidth", "ThumbnailImageWidth");
    }

    /* JADX INFO: renamed from: e */
    private void m31047e() {
        String strM31066f = m31066f("DateTimeOriginal");
        if (strM31066f != null && m31066f("DateTime") == null) {
            this.f27946f[0].put("DateTime", c.m31075a(strM31066f));
        }
        if (m31066f("ImageWidth") == null) {
            this.f27946f[0].put("ImageWidth", c.m31076b(0L, this.f27948h));
        }
        if (m31066f("ImageLength") == null) {
            this.f27946f[0].put("ImageLength", c.m31076b(0L, this.f27948h));
        }
        if (m31066f("Orientation") == null) {
            this.f27946f[0].put("Orientation", c.m31076b(0L, this.f27948h));
        }
        if (m31066f("LightSource") == null) {
            this.f27946f[1].put("LightSource", c.m31076b(0L, this.f27948h));
        }
    }

    /* JADX INFO: renamed from: h */
    private c m31048h(String str) {
        c cVar;
        c cVar2;
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        if ("ISOSpeedRatings".equals(str)) {
            if (f27935v) {
                Log.d("ExifInterface", "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str = "PhotographicSensitivity";
        }
        if ("Xmp".equals(str) && m31059t(this.f27944d) == 2 && (cVar2 = this.f27960t) != null) {
            return cVar2;
        }
        for (int i8 = 0; i8 < f27923j0.length; i8++) {
            c cVar3 = (c) this.f27946f[i8].get(str);
            if (cVar3 != null) {
                return cVar3;
            }
        }
        if (!"Xmp".equals(str) || (cVar = this.f27960t) == null) {
            return null;
        }
        return cVar;
    }

    /* JADX INFO: renamed from: i */
    private void m31049i(f fVar, int i8) {
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        int i9;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 28) {
            throw new UnsupportedOperationException("Reading EXIF from HEIC files is supported from SDK 28 and above");
        }
        if (i8 == 15 && i10 < 31) {
            throw new UnsupportedOperationException("Reading EXIF from AVIF files is supported from SDK 31 and above");
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                AbstractC6251b.a.m31091a(mediaMetadataRetriever, new a(fVar));
                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(33);
                String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(34);
                String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(26);
                String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(17);
                if ("yes".equals(strExtractMetadata6)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(29);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(30);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(31);
                } else if ("yes".equals(strExtractMetadata7)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(19);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(24);
                } else {
                    strExtractMetadata = null;
                    strExtractMetadata2 = null;
                    strExtractMetadata3 = null;
                }
                if (strExtractMetadata != null) {
                    this.f27946f[0].put("ImageWidth", c.m31080f(Integer.parseInt(strExtractMetadata), this.f27948h));
                }
                if (strExtractMetadata3 != null) {
                    this.f27946f[0].put("ImageLength", c.m31080f(Integer.parseInt(strExtractMetadata3), this.f27948h));
                }
                if (strExtractMetadata2 != null) {
                    int i11 = Integer.parseInt(strExtractMetadata2);
                    if (i11 == 90) {
                        i9 = 6;
                    } else if (i11 != 180) {
                        i9 = i11 != 270 ? 1 : 8;
                    } else {
                        i9 = 3;
                    }
                    this.f27946f[0].put("Orientation", c.m31080f(i9, this.f27948h));
                }
                if (strExtractMetadata4 != null && strExtractMetadata5 != null) {
                    int i12 = Integer.parseInt(strExtractMetadata4);
                    int i13 = Integer.parseInt(strExtractMetadata5);
                    if (i13 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    fVar.m31088r(i12);
                    byte[] bArr = new byte[6];
                    fVar.readFully(bArr);
                    int i14 = i12 + 6;
                    int i15 = i13 - 6;
                    if (!Arrays.equals(bArr, f27930q0)) {
                        throw new IOException("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i15];
                    fVar.readFully(bArr2);
                    this.f27956p = i14;
                    m31033K(bArr2, 0);
                }
                String strExtractMetadata8 = mediaMetadataRetriever.extractMetadata(41);
                String strExtractMetadata9 = mediaMetadataRetriever.extractMetadata(42);
                if (strExtractMetadata8 != null && strExtractMetadata9 != null) {
                    int i16 = Integer.parseInt(strExtractMetadata8);
                    int i17 = Integer.parseInt(strExtractMetadata9);
                    long j8 = i16;
                    fVar.m31088r(j8);
                    byte[] bArr3 = new byte[i17];
                    fVar.readFully(bArr3);
                    this.f27960t = new c(1, i17, j8, bArr3);
                    this.f27961u = true;
                }
                if (f27935v) {
                    Log.d("ExifInterface", "Heif meta: " + strExtractMetadata + "x" + strExtractMetadata3 + ", rotation " + strExtractMetadata2);
                }
                try {
                    mediaMetadataRetriever.release();
                } catch (IOException unused) {
                }
            } catch (Throwable th) {
                try {
                    mediaMetadataRetriever.release();
                    throw th;
                } catch (IOException unused2) {
                    throw th;
                }
            }
        } catch (RuntimeException e9) {
            throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.", e9);
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00b9 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:38:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:42:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:43:0x00df  */
    /* JADX WARN: Code duplicated, block: B:57:0x015c A[LOOP:0: B:10:0x0037->B:57:0x015c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:75:0x0162 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:31:0x00ab. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x00ae. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:33:0x00b1. Please report as an issue. */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1092)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    /* JADX INFO: renamed from: j */
    private void m31050j(p308h0.C6250a.b r20, int r21, int r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 500
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p308h0.C6250a.m31050j(h0.a$b, int, int):void");
    }

    /* JADX INFO: renamed from: k */
    private int m31051k(BufferedInputStream bufferedInputStream) throws Throwable {
        bufferedInputStream.mark(5000);
        byte[] bArr = new byte[5000];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        if (m31063x(bArr)) {
            return 4;
        }
        if (m31023A(bArr)) {
            return 9;
        }
        int iM31062w = m31062w(bArr);
        if (iM31062w != 0) {
            return iM31062w;
        }
        if (m31064y(bArr)) {
            return 7;
        }
        if (m31024B(bArr)) {
            return 10;
        }
        if (m31065z(bArr)) {
            return 13;
        }
        return m31028F(bArr) ? 14 : 0;
    }

    /* JADX INFO: renamed from: l */
    private void m31052l(f fVar) throws Throwable {
        int i8;
        int i9;
        m31055o(fVar);
        c cVar = (c) this.f27946f[1].get("MakerNote");
        if (cVar != null) {
            f fVar2 = new f(cVar.f27973d);
            fVar2.m31073m(this.f27948h);
            byte[] bArr = f27895H;
            byte[] bArr2 = new byte[bArr.length];
            fVar2.readFully(bArr2);
            fVar2.m31088r(0L);
            byte[] bArr3 = f27896I;
            byte[] bArr4 = new byte[bArr3.length];
            fVar2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                fVar2.m31088r(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                fVar2.m31088r(12L);
            }
            m31034L(fVar2, 6);
            c cVar2 = (c) this.f27946f[7].get("PreviewImageStart");
            c cVar3 = (c) this.f27946f[7].get("PreviewImageLength");
            if (cVar2 != null && cVar3 != null) {
                this.f27946f[5].put("JPEGInterchangeFormat", cVar2);
                this.f27946f[5].put("JPEGInterchangeFormatLength", cVar3);
            }
            c cVar4 = (c) this.f27946f[8].get("AspectFrame");
            if (cVar4 != null) {
                int[] iArr = (int[]) cVar4.m31085k(this.f27948h);
                if (iArr == null || iArr.length != 4) {
                    Log.w("ExifInterface", "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
                    return;
                }
                int i10 = iArr[2];
                int i11 = iArr[0];
                if (i10 <= i11 || (i8 = iArr[3]) <= (i9 = iArr[1])) {
                    return;
                }
                int i12 = (i10 - i11) + 1;
                int i13 = (i8 - i9) + 1;
                if (i12 < i13) {
                    int i14 = i12 + i13;
                    i13 = i14 - i13;
                    i12 = i14 - i13;
                }
                c cVarM31080f = c.m31080f(i12, this.f27948h);
                c cVarM31080f2 = c.m31080f(i13, this.f27948h);
                this.f27946f[0].put("ImageWidth", cVarM31080f);
                this.f27946f[0].put("ImageLength", cVarM31080f2);
            }
        }
    }

    /* JADX INFO: renamed from: m */
    private void m31053m(b bVar) throws Throwable {
        if (f27935v) {
            Log.d("ExifInterface", "getPngAttributes starting with: " + bVar);
        }
        bVar.m31073m(ByteOrder.BIG_ENDIAN);
        int iM31070b = bVar.m31070b();
        bVar.m31074n(f27897J.length);
        boolean z8 = false;
        boolean z9 = false;
        while (true) {
            if (z8 && z9) {
                break;
            }
            try {
                int i8 = bVar.readInt();
                int i9 = bVar.readInt();
                int iM31070b2 = bVar.m31070b() + i8 + 4;
                if (bVar.m31070b() - iM31070b == 16 && i9 != 1229472850) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appear as the first chunk");
                }
                if (i9 == 1229278788) {
                    break;
                }
                if (i9 == 1700284774 && !z8) {
                    this.f27956p = bVar.m31070b() - iM31070b;
                    byte[] bArr = new byte[i8];
                    bVar.readFully(bArr);
                    int i10 = bVar.readInt();
                    CRC32 crc32 = new CRC32();
                    m31040R(crc32, i9);
                    crc32.update(bArr);
                    if (((int) crc32.getValue()) != i10) {
                        throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + i10 + ", calculated CRC value: " + crc32.getValue());
                    }
                    m31033K(bArr, 0);
                    m31042T();
                    m31037O(new b(bArr));
                    z8 = true;
                } else if (i9 == 1767135348 && !z9) {
                    byte[] bArr2 = f27898K;
                    if (i8 >= bArr2.length) {
                        int length = bArr2.length;
                        byte[] bArr3 = new byte[length];
                        bVar.readFully(bArr3);
                        if (Arrays.equals(bArr3, bArr2)) {
                            int iM31070b3 = bVar.m31070b() - iM31070b;
                            int i11 = i8 - length;
                            byte[] bArr4 = new byte[i11];
                            bVar.readFully(bArr4);
                            this.f27960t = new c(1, i11, iM31070b3, bArr4);
                            z9 = true;
                        }
                    }
                }
                bVar.m31074n(iM31070b2 - bVar.m31070b());
            } catch (EOFException e9) {
                throw new IOException("Encountered corrupt PNG file.", e9);
            }
        }
        this.f27961u = z9;
    }

    /* JADX INFO: renamed from: n */
    private void m31054n(b bVar) throws Throwable {
        boolean z8 = f27935v;
        if (z8) {
            Log.d("ExifInterface", "getRafAttributes starting with: " + bVar);
        }
        bVar.m31074n(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        bVar.readFully(bArr);
        bVar.readFully(bArr2);
        bVar.readFully(bArr3);
        int i8 = ByteBuffer.wrap(bArr).getInt();
        int i9 = ByteBuffer.wrap(bArr2).getInt();
        int i10 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i9];
        bVar.m31074n(i8 - bVar.m31070b());
        bVar.readFully(bArr4);
        m31050j(new b(bArr4), i8, 5);
        bVar.m31074n(i10 - bVar.m31070b());
        bVar.m31073m(ByteOrder.BIG_ENDIAN);
        int i11 = bVar.readInt();
        if (z8) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + i11);
        }
        for (int i12 = 0; i12 < i11; i12++) {
            int unsignedShort = bVar.readUnsignedShort();
            int unsignedShort2 = bVar.readUnsignedShort();
            if (unsignedShort == f27918e0.f27974a) {
                short s8 = bVar.readShort();
                short s9 = bVar.readShort();
                c cVarM31080f = c.m31080f(s8, this.f27948h);
                c cVarM31080f2 = c.m31080f(s9, this.f27948h);
                this.f27946f[0].put("ImageLength", cVarM31080f);
                this.f27946f[0].put("ImageWidth", cVarM31080f2);
                if (f27935v) {
                    Log.d("ExifInterface", "Updated to length: " + ((int) s8) + ", width: " + ((int) s9));
                    return;
                }
                return;
            }
            bVar.m31074n(unsignedShort2);
        }
    }

    /* JADX INFO: renamed from: o */
    private void m31055o(f fVar) throws Throwable {
        c cVar;
        m31030H(fVar);
        m31034L(fVar, 0);
        m31041S(fVar, 0);
        m31041S(fVar, 5);
        m31041S(fVar, 4);
        m31042T();
        if (this.f27944d != 8 || (cVar = (c) this.f27946f[1].get("MakerNote")) == null) {
            return;
        }
        f fVar2 = new f(cVar.f27973d);
        fVar2.m31073m(this.f27948h);
        fVar2.m31074n(6);
        m31034L(fVar2, 9);
        c cVar2 = (c) this.f27946f[9].get("ColorSpace");
        if (cVar2 != null) {
            this.f27946f[1].put("ColorSpace", cVar2);
        }
    }

    /* JADX INFO: renamed from: q */
    private void m31056q(f fVar) throws Throwable {
        if (f27935v) {
            Log.d("ExifInterface", "getRw2Attributes starting with: " + fVar);
        }
        m31055o(fVar);
        c cVar = (c) this.f27946f[0].get("JpgFromRaw");
        if (cVar != null) {
            m31050j(new b(cVar.f27973d), (int) cVar.f27972c, 5);
        }
        c cVar2 = (c) this.f27946f[0].get("ISO");
        c cVar3 = (c) this.f27946f[1].get("PhotographicSensitivity");
        if (cVar2 == null || cVar3 != null) {
            return;
        }
        this.f27946f[1].put("PhotographicSensitivity", cVar2);
    }

    /* JADX INFO: renamed from: r */
    private boolean m31057r(f fVar) throws IOException {
        byte[] bArr = f27930q0;
        byte[] bArr2 = new byte[bArr.length];
        fVar.readFully(bArr2);
        if (!Arrays.equals(bArr2, bArr)) {
            Log.w("ExifInterface", "Given data is not EXIF-only.");
            return false;
        }
        byte[] bArrM31071c = fVar.m31071c();
        this.f27956p = bArr.length;
        m31033K(bArrM31071c, 0);
        return true;
    }

    /* JADX INFO: renamed from: s */
    private void m31058s(b bVar) throws Throwable {
        if (f27935v) {
            Log.d("ExifInterface", "getWebpAttributes starting with: " + bVar);
        }
        bVar.m31073m(ByteOrder.LITTLE_ENDIAN);
        bVar.m31074n(f27899L.length);
        int i8 = bVar.readInt() + 8;
        byte[] bArr = f27900M;
        bVar.m31074n(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                bVar.readFully(bArr2);
                int i9 = bVar.readInt();
                int i10 = length + 8;
                if (Arrays.equals(f27901N, bArr2)) {
                    byte[] bArrCopyOfRange = new byte[i9];
                    bVar.readFully(bArrCopyOfRange);
                    byte[] bArr3 = f27930q0;
                    if (AbstractC6251b.m31090b(bArrCopyOfRange, bArr3)) {
                        bArrCopyOfRange = Arrays.copyOfRange(bArrCopyOfRange, bArr3.length, i9);
                    }
                    this.f27956p = i10;
                    m31033K(bArrCopyOfRange, 0);
                    m31037O(new b(bArrCopyOfRange));
                    return;
                }
                if (i9 % 2 == 1) {
                    i9++;
                }
                length = i10 + i9;
                if (length == i8) {
                    return;
                }
                if (length > i8) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                bVar.m31074n(i9);
            } catch (EOFException e9) {
                throw new IOException("Encountered corrupt WebP file.", e9);
            }
        }
    }

    /* JADX INFO: renamed from: t */
    private static int m31059t(int i8) {
        if (i8 != 4) {
            return (i8 == 9 || i8 == 15 || i8 == 12 || i8 == 13) ? 2 : 1;
        }
        return 3;
    }

    /* JADX INFO: renamed from: u */
    private void m31060u(b bVar, HashMap map) throws Throwable {
        c cVar = (c) map.get("JPEGInterchangeFormat");
        c cVar2 = (c) map.get("JPEGInterchangeFormatLength");
        if (cVar == null || cVar2 == null) {
            return;
        }
        int iM31083i = cVar.m31083i(this.f27948h);
        int iM31083i2 = cVar2.m31083i(this.f27948h);
        if (this.f27944d == 7) {
            iM31083i += this.f27957q;
        }
        if (iM31083i > 0 && iM31083i2 > 0) {
            this.f27949i = true;
            if (this.f27941a == null && this.f27943c == null && this.f27942b == null) {
                byte[] bArr = new byte[iM31083i2];
                bVar.m31074n(iM31083i);
                bVar.readFully(bArr);
                this.f27954n = bArr;
            }
            this.f27952l = iM31083i;
            this.f27953m = iM31083i2;
        }
        if (f27935v) {
            Log.d("ExifInterface", "Setting thumbnail attributes with offset: " + iM31083i + ", length: " + iM31083i2);
        }
    }

    /* JADX INFO: renamed from: v */
    private void m31061v(b bVar, HashMap map) throws IOException {
        int i8;
        c cVar = (c) map.get("StripOffsets");
        c cVar2 = (c) map.get("StripByteCounts");
        if (cVar == null || cVar2 == null) {
            return;
        }
        long[] jArrM31089a = AbstractC6251b.m31089a(cVar.m31085k(this.f27948h));
        long[] jArrM31089a2 = AbstractC6251b.m31089a(cVar2.m31085k(this.f27948h));
        if (jArrM31089a == null || jArrM31089a.length == 0) {
            Log.w("ExifInterface", "stripOffsets should not be null or have zero length.");
            return;
        }
        if (jArrM31089a2 == null || jArrM31089a2.length == 0) {
            Log.w("ExifInterface", "stripByteCounts should not be null or have zero length.");
            return;
        }
        if (jArrM31089a.length != jArrM31089a2.length) {
            Log.w("ExifInterface", "stripOffsets and stripByteCounts should have same length.");
            return;
        }
        long j8 = 0;
        for (long j9 : jArrM31089a2) {
            j8 += j9;
        }
        int i9 = (int) j8;
        byte[] bArr = new byte[i9];
        int i10 = 1;
        this.f27951k = true;
        this.f27950j = true;
        this.f27949i = true;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i11 < jArrM31089a.length) {
            int i14 = (int) jArrM31089a[i11];
            int i15 = (int) jArrM31089a2[i11];
            if (i11 < jArrM31089a.length - i10) {
                i8 = i11;
                if (i14 + i15 != jArrM31089a[i8 + 1]) {
                    this.f27951k = false;
                }
            } else {
                i8 = i11;
            }
            int i16 = i14 - i12;
            if (i16 < 0) {
                Log.d("ExifInterface", "Invalid strip offset value");
                return;
            }
            try {
                bVar.m31074n(i16);
                int i17 = i12 + i16;
                byte[] bArr2 = new byte[i15];
                try {
                    bVar.readFully(bArr2);
                    i12 = i17 + i15;
                    System.arraycopy(bArr2, 0, bArr, i13, i15);
                    i13 += i15;
                    i11 = i8 + 1;
                    i10 = 1;
                } catch (EOFException unused) {
                    Log.d("ExifInterface", "Failed to read " + i15 + " bytes.");
                    return;
                }
            } catch (EOFException unused2) {
                Log.d("ExifInterface", "Failed to skip " + i16 + " bytes.");
                return;
            }
        }
        this.f27954n = bArr;
        if (this.f27951k) {
            this.f27952l = (int) jArrM31089a[0];
            this.f27953m = i9;
        }
    }

    /* JADX INFO: renamed from: w */
    private int m31062w(byte[] bArr) throws Throwable {
        long j8;
        b bVar = null;
        try {
            try {
                b bVar2 = new b(bArr);
                try {
                    long length = bVar2.readInt();
                    byte[] bArr2 = new byte[4];
                    bVar2.readFully(bArr2);
                    if (!Arrays.equals(bArr2, f27890C)) {
                        bVar2.close();
                        return 0;
                    }
                    if (length == 1) {
                        length = bVar2.readLong();
                        j8 = 16;
                        if (length < 16) {
                            bVar2.close();
                            return 0;
                        }
                    } else {
                        j8 = 8;
                    }
                    if (length > bArr.length) {
                        length = bArr.length;
                    }
                    long j9 = length - j8;
                    if (j9 < 8) {
                        bVar2.close();
                        return 0;
                    }
                    byte[] bArr3 = new byte[4];
                    boolean z8 = false;
                    boolean z9 = false;
                    boolean z10 = false;
                    for (long j10 = 0; j10 < j9 / 4; j10++) {
                        try {
                            bVar2.readFully(bArr3);
                            if (j10 != 1) {
                                if (Arrays.equals(bArr3, f27891D)) {
                                    z8 = true;
                                } else if (Arrays.equals(bArr3, f27892E)) {
                                    z9 = true;
                                } else if (Arrays.equals(bArr3, f27893F) || Arrays.equals(bArr3, f27894G)) {
                                    z10 = true;
                                }
                                if (!z8) {
                                    continue;
                                } else {
                                    if (z9) {
                                        bVar2.close();
                                        return 12;
                                    }
                                    if (z10) {
                                        bVar2.close();
                                        return 15;
                                    }
                                }
                            }
                        } catch (EOFException unused) {
                            bVar2.close();
                            return 0;
                        }
                    }
                    bVar2.close();
                } catch (Exception e9) {
                    e = e9;
                    bVar = bVar2;
                    if (f27935v) {
                        Log.d("ExifInterface", "Exception parsing HEIF file type box.", e);
                    }
                    if (bVar != null) {
                        bVar.close();
                    }
                } catch (Throwable th) {
                    th = th;
                    bVar = bVar2;
                    if (bVar != null) {
                        bVar.close();
                    }
                    throw th;
                }
            } catch (Exception e10) {
                e = e10;
            }
            return 0;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: x */
    private static boolean m31063x(byte[] bArr) {
        int i8 = 0;
        while (true) {
            byte[] bArr2 = f27889B;
            if (i8 >= bArr2.length) {
                return true;
            }
            if (bArr[i8] != bArr2[i8]) {
                return false;
            }
            i8++;
        }
    }

    /* JADX INFO: renamed from: y */
    private boolean m31064y(byte[] bArr) throws Throwable {
        b bVar = null;
        try {
            b bVar2 = new b(bArr);
            try {
                ByteOrder byteOrderM31032J = m31032J(bVar2);
                this.f27948h = byteOrderM31032J;
                bVar2.m31073m(byteOrderM31032J);
                short s8 = bVar2.readShort();
                boolean z8 = s8 == 20306 || s8 == 21330;
                bVar2.close();
                return z8;
            } catch (Exception unused) {
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                return false;
            } catch (Throwable th) {
                th = th;
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: z */
    private boolean m31065z(byte[] bArr) {
        int i8 = 0;
        while (true) {
            byte[] bArr2 = f27897J;
            if (i8 >= bArr2.length) {
                return true;
            }
            if (bArr[i8] != bArr2[i8]) {
                return false;
            }
            i8++;
        }
    }

    /* JADX INFO: renamed from: f */
    public String m31066f(String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        c cVarM31048h = m31048h(str);
        if (cVarM31048h == null) {
            return null;
        }
        if (!str.equals("GPSTimeStamp")) {
            if (!f27927n0.contains(str)) {
                return cVarM31048h.m31084j(this.f27948h);
            }
            try {
                return Double.toString(cVarM31048h.m31082h(this.f27948h));
            } catch (NumberFormatException unused) {
                return null;
            }
        }
        int i8 = cVarM31048h.f27970a;
        if (i8 != 5 && i8 != 10) {
            Log.w("ExifInterface", "GPS Timestamp format is not rational. format=" + cVarM31048h.f27970a);
            return null;
        }
        e[] eVarArr = (e[]) cVarM31048h.m31085k(this.f27948h);
        if (eVarArr == null || eVarArr.length != 3) {
            Log.w("ExifInterface", "Invalid GPS Timestamp array. array=" + Arrays.toString(eVarArr));
            return null;
        }
        e eVar = eVarArr[0];
        Integer numValueOf = Integer.valueOf((int) (eVar.f27978a / eVar.f27979b));
        e eVar2 = eVarArr[1];
        Integer numValueOf2 = Integer.valueOf((int) (eVar2.f27978a / eVar2.f27979b));
        e eVar3 = eVarArr[2];
        return String.format("%02d:%02d:%02d", numValueOf, numValueOf2, Integer.valueOf((int) (eVar3.f27978a / eVar3.f27979b)));
    }

    /* JADX INFO: renamed from: g */
    public int m31067g(String str, int i8) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        c cVarM31048h = m31048h(str);
        if (cVarM31048h != null) {
            try {
                return cVarM31048h.m31083i(this.f27948h);
            } catch (NumberFormatException unused) {
            }
        }
        return i8;
    }

    /* JADX INFO: renamed from: p */
    public int m31068p() {
        switch (m31067g("Orientation", 1)) {
            case 3:
            case 4:
                return 180;
            case 5:
            case 8:
                return 270;
            case 6:
            case 7:
                return 90;
            default:
                return 0;
        }
    }

    /* JADX INFO: renamed from: h0.a$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class b extends InputStream implements DataInput {

        /* JADX INFO: renamed from: n */
        protected final DataInputStream f27965n;

        /* JADX INFO: renamed from: o */
        protected int f27966o;

        /* JADX INFO: renamed from: p */
        private ByteOrder f27967p;

        /* JADX INFO: renamed from: q */
        private byte[] f27968q;

        /* JADX INFO: renamed from: r */
        private int f27969r;

        b(byte[] bArr) {
            this(new ByteArrayInputStream(bArr), ByteOrder.BIG_ENDIAN);
            this.f27969r = bArr.length;
        }

        /* JADX INFO: renamed from: a */
        public int m31069a() {
            return this.f27969r;
        }

        @Override // java.io.InputStream
        public int available() {
            return this.f27965n.available();
        }

        /* JADX INFO: renamed from: b */
        public int m31070b() {
            return this.f27966o;
        }

        /* JADX INFO: renamed from: c */
        public byte[] m31071c() throws IOException {
            byte[] bArrCopyOf = new byte[1024];
            int i8 = 0;
            while (true) {
                if (i8 == bArrCopyOf.length) {
                    bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length * 2);
                }
                int i9 = this.f27965n.read(bArrCopyOf, i8, bArrCopyOf.length - i8);
                if (i9 == -1) {
                    return Arrays.copyOf(bArrCopyOf, i8);
                }
                i8 += i9;
                this.f27966o += i9;
            }
        }

        /* JADX INFO: renamed from: k */
        public long m31072k() {
            return ((long) readInt()) & 4294967295L;
        }

        /* JADX INFO: renamed from: m */
        public void m31073m(ByteOrder byteOrder) {
            this.f27967p = byteOrder;
        }

        @Override // java.io.InputStream
        public void mark(int i8) {
            throw new UnsupportedOperationException("Mark is currently unsupported");
        }

        /* JADX INFO: renamed from: n */
        public void m31074n(int i8) throws IOException {
            int i9 = 0;
            while (i9 < i8) {
                int i10 = i8 - i9;
                int iSkip = (int) this.f27965n.skip(i10);
                if (iSkip <= 0) {
                    if (this.f27968q == null) {
                        this.f27968q = new byte[8192];
                    }
                    iSkip = this.f27965n.read(this.f27968q, 0, Math.min(8192, i10));
                    if (iSkip == -1) {
                        throw new EOFException("Reached EOF while skipping " + i8 + " bytes.");
                    }
                }
                i9 += iSkip;
            }
            this.f27966o += i9;
        }

        @Override // java.io.InputStream
        public int read() {
            this.f27966o++;
            return this.f27965n.read();
        }

        @Override // java.io.DataInput
        public boolean readBoolean() {
            this.f27966o++;
            return this.f27965n.readBoolean();
        }

        @Override // java.io.DataInput
        public byte readByte() throws IOException {
            this.f27966o++;
            int i8 = this.f27965n.read();
            if (i8 >= 0) {
                return (byte) i8;
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public char readChar() {
            this.f27966o += 2;
            return this.f27965n.readChar();
        }

        @Override // java.io.DataInput
        public double readDouble() {
            return Double.longBitsToDouble(readLong());
        }

        @Override // java.io.DataInput
        public float readFloat() {
            return Float.intBitsToFloat(readInt());
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr, int i8, int i9) throws IOException {
            this.f27966o += i9;
            this.f27965n.readFully(bArr, i8, i9);
        }

        @Override // java.io.DataInput
        public int readInt() throws IOException {
            this.f27966o += 4;
            int i8 = this.f27965n.read();
            int i9 = this.f27965n.read();
            int i10 = this.f27965n.read();
            int i11 = this.f27965n.read();
            if ((i8 | i9 | i10 | i11) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f27967p;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (i11 << 24) + (i10 << 16) + (i9 << 8) + i8;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (i8 << 24) + (i9 << 16) + (i10 << 8) + i11;
            }
            throw new IOException("Invalid byte order: " + this.f27967p);
        }

        @Override // java.io.DataInput
        public String readLine() {
            Log.d("ExifInterface", "Currently unsupported");
            return null;
        }

        @Override // java.io.DataInput
        public long readLong() throws IOException {
            this.f27966o += 8;
            int i8 = this.f27965n.read();
            int i9 = this.f27965n.read();
            int i10 = this.f27965n.read();
            int i11 = this.f27965n.read();
            int i12 = this.f27965n.read();
            int i13 = this.f27965n.read();
            int i14 = this.f27965n.read();
            int i15 = this.f27965n.read();
            if ((i8 | i9 | i10 | i11 | i12 | i13 | i14 | i15) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f27967p;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (((long) i15) << 56) + (((long) i14) << 48) + (((long) i13) << 40) + (((long) i12) << 32) + (((long) i11) << 24) + (((long) i10) << 16) + (((long) i9) << 8) + ((long) i8);
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (((long) i8) << 56) + (((long) i9) << 48) + (((long) i10) << 40) + (((long) i11) << 32) + (((long) i12) << 24) + (((long) i13) << 16) + (((long) i14) << 8) + ((long) i15);
            }
            throw new IOException("Invalid byte order: " + this.f27967p);
        }

        @Override // java.io.DataInput
        public short readShort() throws IOException {
            this.f27966o += 2;
            int i8 = this.f27965n.read();
            int i9 = this.f27965n.read();
            if ((i8 | i9) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f27967p;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (short) ((i9 << 8) + i8);
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (short) ((i8 << 8) + i9);
            }
            throw new IOException("Invalid byte order: " + this.f27967p);
        }

        @Override // java.io.DataInput
        public String readUTF() {
            this.f27966o += 2;
            return this.f27965n.readUTF();
        }

        @Override // java.io.DataInput
        public int readUnsignedByte() {
            this.f27966o++;
            return this.f27965n.readUnsignedByte();
        }

        @Override // java.io.DataInput
        public int readUnsignedShort() throws IOException {
            this.f27966o += 2;
            int i8 = this.f27965n.read();
            int i9 = this.f27965n.read();
            if ((i8 | i9) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f27967p;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (i9 << 8) + i8;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (i8 << 8) + i9;
            }
            throw new IOException("Invalid byte order: " + this.f27967p);
        }

        @Override // java.io.InputStream
        public void reset() {
            throw new UnsupportedOperationException("Reset is currently unsupported");
        }

        @Override // java.io.DataInput
        public int skipBytes(int i8) {
            throw new UnsupportedOperationException("skipBytes is currently unsupported");
        }

        b(InputStream inputStream) {
            this(inputStream, ByteOrder.BIG_ENDIAN);
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i8, int i9) throws IOException {
            int i10 = this.f27965n.read(bArr, i8, i9);
            this.f27966o += i10;
            return i10;
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr) throws IOException {
            this.f27966o += bArr.length;
            this.f27965n.readFully(bArr);
        }

        b(InputStream inputStream, ByteOrder byteOrder) {
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            this.f27965n = dataInputStream;
            dataInputStream.mark(0);
            this.f27966o = 0;
            this.f27967p = byteOrder;
            this.f27969r = inputStream instanceof b ? ((b) inputStream).m31069a() : -1;
        }
    }

    /* JADX INFO: renamed from: h0.a$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class f extends b {
        f(byte[] bArr) {
            super(bArr);
            this.f27965n.mark(Integer.MAX_VALUE);
        }

        /* JADX INFO: renamed from: r */
        public void m31088r(long j8) throws IOException {
            int i8 = this.f27966o;
            if (i8 > j8) {
                this.f27966o = 0;
                this.f27965n.reset();
            } else {
                j8 -= (long) i8;
            }
            m31074n((int) j8);
        }

        f(InputStream inputStream) {
            super(inputStream);
            if (inputStream.markSupported()) {
                this.f27965n.mark(Integer.MAX_VALUE);
                return;
            }
            throw new IllegalArgumentException("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004f  */
    public C6250a(InputStream inputStream, int i8) {
        d[][] dVarArr = f27923j0;
        this.f27946f = new HashMap[dVarArr.length];
        this.f27947g = new HashSet(dVarArr.length);
        this.f27948h = ByteOrder.BIG_ENDIAN;
        if (inputStream == null) {
            throw new NullPointerException("inputStream cannot be null");
        }
        this.f27941a = null;
        boolean z8 = i8 == 1;
        this.f27945e = z8;
        if (z8) {
            this.f27943c = null;
            this.f27942b = null;
        } else if (inputStream instanceof AssetManager.AssetInputStream) {
            this.f27943c = (AssetManager.AssetInputStream) inputStream;
            this.f27942b = null;
        } else if (inputStream instanceof FileInputStream) {
            FileInputStream fileInputStream = (FileInputStream) inputStream;
            if (m31025C(fileInputStream.getFD())) {
                this.f27943c = null;
                this.f27942b = fileInputStream.getFD();
            } else {
                this.f27943c = null;
                this.f27942b = null;
            }
        } else {
            this.f27943c = null;
            this.f27942b = null;
        }
        m31029G(inputStream);
    }

    /* JADX INFO: renamed from: h0.a$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class d {

        /* JADX INFO: renamed from: a */
        public final int f27974a;

        /* JADX INFO: renamed from: b */
        public final String f27975b;

        /* JADX INFO: renamed from: c */
        public final int f27976c;

        /* JADX INFO: renamed from: d */
        public final int f27977d;

        d(String str, int i8, int i9) {
            this.f27975b = str;
            this.f27974a = i8;
            this.f27976c = i9;
            this.f27977d = -1;
        }

        /* JADX INFO: renamed from: a */
        boolean m31086a(int i8) {
            int i9;
            int i10 = this.f27976c;
            if (i10 == 7 || i8 == 7 || i10 == i8 || (i9 = this.f27977d) == i8) {
                return true;
            }
            if ((i10 == 4 || i9 == 4) && i8 == 3) {
                return true;
            }
            if ((i10 == 9 || i9 == 9) && i8 == 8) {
                return true;
            }
            return (i10 == 12 || i9 == 12) && i8 == 11;
        }

        d(String str, int i8, int i9, int i10) {
            this.f27975b = str;
            this.f27974a = i8;
            this.f27976c = i9;
            this.f27977d = i10;
        }
    }

    /* JADX INFO: renamed from: h0.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends MediaDataSource {

        /* JADX INFO: renamed from: n */
        long f27962n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ f f27963o;

        a(f fVar) {
            this.f27963o = fVar;
        }

        @Override // android.media.MediaDataSource
        public long getSize() {
            return -1L;
        }

        @Override // android.media.MediaDataSource
        public int readAt(long j8, byte[] bArr, int i8, int i9) {
            if (i9 == 0) {
                return 0;
            }
            if (j8 < 0) {
                return -1;
            }
            try {
                long j9 = this.f27962n;
                if (j9 != j8) {
                    if (j9 >= 0 && j8 >= j9 + ((long) this.f27963o.available())) {
                        return -1;
                    }
                    this.f27963o.m31088r(j8);
                    this.f27962n = j8;
                }
                if (i9 > this.f27963o.available()) {
                    i9 = this.f27963o.available();
                }
                int i10 = this.f27963o.read(bArr, i8, i9);
                if (i10 >= 0) {
                    this.f27962n += (long) i10;
                    return i10;
                }
            } catch (IOException unused) {
            }
            this.f27962n = -1L;
            return -1;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }
}
