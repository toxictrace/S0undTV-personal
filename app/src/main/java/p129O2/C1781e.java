package p129O2;

import android.graphics.Bitmap;
import android.util.Log;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: renamed from: O2.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1781e implements InterfaceC1777a {

    /* JADX INFO: renamed from: u */
    private static final String f7870u = "e";

    /* JADX INFO: renamed from: a */
    private int[] f7871a;

    /* JADX INFO: renamed from: b */
    private final int[] f7872b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC1777a.a f7873c;

    /* JADX INFO: renamed from: d */
    private ByteBuffer f7874d;

    /* JADX INFO: renamed from: e */
    private byte[] f7875e;

    /* JADX INFO: renamed from: f */
    private short[] f7876f;

    /* JADX INFO: renamed from: g */
    private byte[] f7877g;

    /* JADX INFO: renamed from: h */
    private byte[] f7878h;

    /* JADX INFO: renamed from: i */
    private byte[] f7879i;

    /* JADX INFO: renamed from: j */
    private int[] f7880j;

    /* JADX INFO: renamed from: k */
    private int f7881k;

    /* JADX INFO: renamed from: l */
    private C1779c f7882l;

    /* JADX INFO: renamed from: m */
    private Bitmap f7883m;

    /* JADX INFO: renamed from: n */
    private boolean f7884n;

    /* JADX INFO: renamed from: o */
    private int f7885o;

    /* JADX INFO: renamed from: p */
    private int f7886p;

    /* JADX INFO: renamed from: q */
    private int f7887q;

    /* JADX INFO: renamed from: r */
    private int f7888r;

    /* JADX INFO: renamed from: s */
    private Boolean f7889s;

    /* JADX INFO: renamed from: t */
    private Bitmap.Config f7890t;

    public C1781e(InterfaceC1777a.a aVar, C1779c c1779c, ByteBuffer byteBuffer, int i8) {
        this(aVar);
        m8511q(c1779c, byteBuffer, i8);
    }

    /* JADX INFO: renamed from: i */
    private int m8502i(int i8, int i9, int i10) {
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        for (int i16 = i8; i16 < this.f7886p + i8; i16++) {
            byte[] bArr = this.f7879i;
            if (i16 >= bArr.length || i16 >= i9) {
                break;
            }
            int i17 = this.f7871a[bArr[i16] & 255];
            if (i17 != 0) {
                i11 += (i17 >> 24) & 255;
                i12 += (i17 >> 16) & 255;
                i13 += (i17 >> 8) & 255;
                i14 += i17 & 255;
                i15++;
            }
        }
        int i18 = i8 + i10;
        for (int i19 = i18; i19 < this.f7886p + i18; i19++) {
            byte[] bArr2 = this.f7879i;
            if (i19 >= bArr2.length || i19 >= i9) {
                break;
            }
            int i20 = this.f7871a[bArr2[i19] & 255];
            if (i20 != 0) {
                i11 += (i20 >> 24) & 255;
                i12 += (i20 >> 16) & 255;
                i13 += (i20 >> 8) & 255;
                i14 += i20 & 255;
                i15++;
            }
        }
        if (i15 == 0) {
            return 0;
        }
        return ((i11 / i15) << 24) | ((i12 / i15) << 16) | ((i13 / i15) << 8) | (i14 / i15);
    }

    /* JADX INFO: renamed from: j */
    private void m8503j(C1778b c1778b) {
        int i8;
        int i9;
        int i10;
        int i11;
        int[] iArr = this.f7880j;
        int i12 = c1778b.f7845d;
        int i13 = this.f7886p;
        int i14 = i12 / i13;
        int i15 = c1778b.f7843b / i13;
        int i16 = c1778b.f7844c / i13;
        int i17 = c1778b.f7842a / i13;
        boolean z8 = this.f7881k == 0;
        int i18 = this.f7888r;
        int i19 = this.f7887q;
        byte[] bArr = this.f7879i;
        int[] iArr2 = this.f7871a;
        Boolean bool = this.f7889s;
        int i20 = 8;
        int i21 = 0;
        int i22 = 0;
        int i23 = 1;
        while (i22 < i14) {
            int[] iArr3 = iArr;
            if (c1778b.f7846e) {
                if (i21 >= i14) {
                    int i24 = i23 + 1;
                    i8 = i14;
                    if (i24 == 2) {
                        i23 = i24;
                        i21 = 4;
                    } else if (i24 == 3) {
                        i23 = i24;
                        i20 = 4;
                        i21 = 2;
                    } else if (i24 != 4) {
                        i23 = i24;
                    } else {
                        i23 = i24;
                        i21 = 1;
                        i20 = 2;
                    }
                } else {
                    i8 = i14;
                }
                i9 = i21 + i20;
            } else {
                i8 = i14;
                i9 = i21;
                i21 = i22;
            }
            int i25 = i21 + i15;
            boolean z9 = i13 == 1;
            if (i25 < i19) {
                int i26 = i25 * i18;
                int i27 = i26 + i17;
                int i28 = i27 + i16;
                int i29 = i26 + i18;
                if (i29 < i28) {
                    i28 = i29;
                }
                i10 = i9;
                int i30 = i22 * i13 * c1778b.f7844c;
                if (z9) {
                    int i31 = i27;
                    while (i31 < i28) {
                        int i32 = i31;
                        int i33 = iArr2[bArr[i30] & 255];
                        if (i33 != 0) {
                            iArr3[i32] = i33;
                        } else if (z8 && bool == null) {
                            bool = Boolean.TRUE;
                        }
                        i30 += i13;
                        i31 = i32 + 1;
                    }
                } else {
                    int i34 = ((i28 - i27) * i13) + i30;
                    i11 = i13;
                    int i35 = i27;
                    while (i35 < i28) {
                        int i36 = i28;
                        int iM8502i = m8502i(i30, i34, c1778b.f7844c);
                        if (iM8502i != 0) {
                            iArr3[i35] = iM8502i;
                        } else if (z8 && bool == null) {
                            bool = Boolean.TRUE;
                        }
                        i30 += i11;
                        i35++;
                        i28 = i36;
                    }
                }
                i22++;
                i13 = i11;
                iArr = iArr3;
                i14 = i8;
                i21 = i10;
            } else {
                i10 = i9;
            }
            i11 = i13;
            i22++;
            i13 = i11;
            iArr = iArr3;
            i14 = i8;
            i21 = i10;
        }
        if (this.f7889s == null) {
            this.f7889s = Boolean.valueOf(bool == null ? false : bool.booleanValue());
        }
    }

    /* JADX INFO: renamed from: k */
    private void m8504k(C1778b c1778b) {
        C1778b c1778b2 = c1778b;
        int[] iArr = this.f7880j;
        int i8 = c1778b2.f7845d;
        int i9 = c1778b2.f7843b;
        int i10 = c1778b2.f7844c;
        int i11 = c1778b2.f7842a;
        boolean z8 = this.f7881k == 0;
        int i12 = this.f7888r;
        byte[] bArr = this.f7879i;
        int[] iArr2 = this.f7871a;
        int i13 = 0;
        byte b9 = -1;
        while (i13 < i8) {
            int i14 = (i13 + i9) * i12;
            int i15 = i14 + i11;
            int i16 = i15 + i10;
            int i17 = i14 + i12;
            if (i17 < i16) {
                i16 = i17;
            }
            int i18 = c1778b2.f7844c * i13;
            int i19 = i15;
            while (i19 < i16) {
                byte b10 = bArr[i18];
                int[] iArr3 = iArr;
                int i20 = b10 & 255;
                if (i20 != b9) {
                    int i21 = iArr2[i20];
                    if (i21 != 0) {
                        iArr3[i19] = i21;
                    } else {
                        b9 = b10;
                    }
                }
                i18++;
                i19++;
                iArr = iArr3;
            }
            i13++;
            c1778b2 = c1778b;
        }
        Boolean bool = this.f7889s;
        this.f7889s = Boolean.valueOf((bool != null && bool.booleanValue()) || (this.f7889s == null && z8 && b9 != -1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v15, types: [short] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX INFO: renamed from: l */
    private void m8505l(C1778b c1778b) {
        int i8;
        int i9;
        short s8;
        C1781e c1781e = this;
        if (c1778b != null) {
            c1781e.f7874d.position(c1778b.f7851j);
        }
        if (c1778b == null) {
            C1779c c1779c = c1781e.f7882l;
            i8 = c1779c.f7858f;
            i9 = c1779c.f7859g;
        } else {
            i8 = c1778b.f7844c;
            i9 = c1778b.f7845d;
        }
        int i10 = i8 * i9;
        byte[] bArr = c1781e.f7879i;
        if (bArr == null || bArr.length < i10) {
            c1781e.f7879i = c1781e.f7873c.mo8478e(i10);
        }
        byte[] bArr2 = c1781e.f7879i;
        if (c1781e.f7876f == null) {
            c1781e.f7876f = new short[4096];
        }
        short[] sArr = c1781e.f7876f;
        if (c1781e.f7877g == null) {
            c1781e.f7877g = new byte[4096];
        }
        byte[] bArr3 = c1781e.f7877g;
        if (c1781e.f7878h == null) {
            c1781e.f7878h = new byte[4097];
        }
        byte[] bArr4 = c1781e.f7878h;
        int iM8508p = c1781e.m8508p();
        int i11 = 1 << iM8508p;
        int i12 = i11 + 1;
        int i13 = i11 + 2;
        int i14 = iM8508p + 1;
        int i15 = (1 << i14) - 1;
        byte b9 = 0;
        for (int i16 = 0; i16 < i11; i16++) {
            sArr[i16] = 0;
            bArr3[i16] = (byte) i16;
        }
        byte[] bArr5 = c1781e.f7875e;
        int i17 = i14;
        int i18 = i13;
        int i19 = i15;
        int i20 = 0;
        int iM8507o = 0;
        int i21 = 0;
        int i22 = 0;
        int i23 = 0;
        int i24 = 0;
        int i25 = 0;
        int i26 = 0;
        int i27 = -1;
        while (i20 < i10) {
            if (iM8507o == 0) {
                iM8507o = c1781e.m8507o();
                if (iM8507o <= 0) {
                    c1781e.f7885o = 3;
                    break;
                }
                i21 = b9;
            }
            i23 += (bArr5[i21] & 255) << i22;
            i21++;
            iM8507o--;
            int i28 = i22 + 8;
            i18 = i18;
            int i29 = i17;
            int i30 = i27;
            short[] sArr2 = sArr;
            int i31 = i25;
            while (true) {
                bArr3 = bArr3;
                if (i28 < i29) {
                    i25 = i31;
                    break;
                }
                int i32 = i23 & i19;
                i23 >>= i29;
                i28 -= i29;
                if (i32 == i11) {
                    i29 = i14;
                    i18 = i13;
                    i19 = i15;
                    i30 = -1;
                } else {
                    if (i32 == i12) {
                        i25 = i31;
                        break;
                    }
                    byte[] bArr6 = bArr4;
                    if (i30 == -1) {
                        bArr2[i24] = bArr3[i32];
                        i24++;
                        i20++;
                        i30 = i32;
                        i31 = i30;
                        bArr4 = bArr6;
                    } else {
                        if (i32 >= i18) {
                            bArr6[i26] = (byte) i31;
                            i26++;
                            s8 = i30;
                        } else {
                            s8 = i32;
                        }
                        while (s8 >= i11) {
                            bArr6[i26] = bArr3[s8];
                            i26++;
                            s8 = sArr2[s8];
                        }
                        int i33 = bArr3[s8] & 255;
                        byte b10 = (byte) i33;
                        bArr2[i24] = b10;
                        while (true) {
                            i24++;
                            i20++;
                            if (i26 <= 0) {
                                break;
                            }
                            i26--;
                            bArr2[i24] = bArr6[i26];
                        }
                        if (i18 < 4096) {
                            sArr2[i18] = (short) i30;
                            bArr3[i18] = b10;
                            i18++;
                            if ((i18 & i19) == 0 && i18 < 4096) {
                                i29++;
                                i19 += i18;
                            }
                        }
                        i30 = i32;
                        bArr4 = bArr6;
                        i31 = i33;
                    }
                }
            }
            i22 = i28;
            sArr = sArr2;
            bArr3 = bArr3;
            b9 = 0;
            i27 = i30;
            i17 = i29;
            c1781e = this;
        }
        Arrays.fill(bArr2, i24, i10, b9);
    }

    /* JADX INFO: renamed from: n */
    private Bitmap m8506n() {
        Boolean bool = this.f7889s;
        Bitmap bitmapMo8474a = this.f7873c.mo8474a(this.f7888r, this.f7887q, (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.f7890t);
        bitmapMo8474a.setHasAlpha(true);
        return bitmapMo8474a;
    }

    /* JADX INFO: renamed from: o */
    private int m8507o() {
        int iM8508p = m8508p();
        if (iM8508p <= 0) {
            return iM8508p;
        }
        ByteBuffer byteBuffer = this.f7874d;
        byteBuffer.get(this.f7875e, 0, Math.min(iM8508p, byteBuffer.remaining()));
        return iM8508p;
    }

    /* JADX INFO: renamed from: p */
    private int m8508p() {
        return this.f7874d.get() & 255;
    }

    /* JADX INFO: renamed from: r */
    private Bitmap m8509r(C1778b c1778b, C1778b c1778b2) {
        int i8;
        int i9;
        Bitmap bitmap;
        int[] iArr = this.f7880j;
        int i10 = 0;
        if (c1778b2 == null) {
            Bitmap bitmap2 = this.f7883m;
            if (bitmap2 != null) {
                this.f7873c.mo8476c(bitmap2);
            }
            this.f7883m = null;
            Arrays.fill(iArr, 0);
        }
        if (c1778b2 != null && c1778b2.f7848g == 3 && this.f7883m == null) {
            Arrays.fill(iArr, 0);
        }
        if (c1778b2 != null && (i9 = c1778b2.f7848g) > 0) {
            if (i9 == 2) {
                if (!c1778b.f7847f) {
                    C1779c c1779c = this.f7882l;
                    int i11 = c1779c.f7864l;
                    if (c1778b.f7852k == null || c1779c.f7862j != c1778b.f7849h) {
                        i10 = i11;
                    }
                }
                int i12 = c1778b2.f7845d;
                int i13 = this.f7886p;
                int i14 = i12 / i13;
                int i15 = c1778b2.f7843b / i13;
                int i16 = c1778b2.f7844c / i13;
                int i17 = c1778b2.f7842a / i13;
                int i18 = this.f7888r;
                int i19 = (i15 * i18) + i17;
                int i20 = (i14 * i18) + i19;
                while (i19 < i20) {
                    int i21 = i19 + i16;
                    for (int i22 = i19; i22 < i21; i22++) {
                        iArr[i22] = i10;
                    }
                    i19 += this.f7888r;
                }
            } else if (i9 == 3 && (bitmap = this.f7883m) != null) {
                int i23 = this.f7888r;
                bitmap.getPixels(iArr, 0, i23, 0, 0, i23, this.f7887q);
            }
        }
        m8505l(c1778b);
        if (c1778b.f7846e || this.f7886p != 1) {
            m8503j(c1778b);
        } else {
            m8504k(c1778b);
        }
        if (this.f7884n && ((i8 = c1778b.f7848g) == 0 || i8 == 1)) {
            if (this.f7883m == null) {
                this.f7883m = m8506n();
            }
            Bitmap bitmap3 = this.f7883m;
            int i24 = this.f7888r;
            bitmap3.setPixels(iArr, 0, i24, 0, 0, i24, this.f7887q);
        }
        Bitmap bitmapM8506n = m8506n();
        int i25 = this.f7888r;
        bitmapM8506n.setPixels(iArr, 0, i25, 0, 0, i25, this.f7887q);
        return bitmapM8506n;
    }

    @Override // p129O2.InterfaceC1777a
    /* JADX INFO: renamed from: a */
    public synchronized Bitmap mo8466a() {
        try {
            if (this.f7882l.f7855c <= 0 || this.f7881k < 0) {
                String str = f7870u;
                if (Log.isLoggable(str, 3)) {
                    Log.d(str, "Unable to decode frame, frameCount=" + this.f7882l.f7855c + ", framePointer=" + this.f7881k);
                }
                this.f7885o = 1;
            }
            int i8 = this.f7885o;
            if (i8 != 1 && i8 != 2) {
                this.f7885o = 0;
                if (this.f7875e == null) {
                    this.f7875e = this.f7873c.mo8478e(255);
                }
                C1778b c1778b = (C1778b) this.f7882l.f7857e.get(this.f7881k);
                int i9 = this.f7881k - 1;
                C1778b c1778b2 = i9 >= 0 ? (C1778b) this.f7882l.f7857e.get(i9) : null;
                int[] iArr = c1778b.f7852k;
                if (iArr == null) {
                    iArr = this.f7882l.f7853a;
                }
                this.f7871a = iArr;
                if (iArr == null) {
                    String str2 = f7870u;
                    if (Log.isLoggable(str2, 3)) {
                        Log.d(str2, "No valid color table found for frame #" + this.f7881k);
                    }
                    this.f7885o = 1;
                    return null;
                }
                if (c1778b.f7847f) {
                    System.arraycopy(iArr, 0, this.f7872b, 0, iArr.length);
                    int[] iArr2 = this.f7872b;
                    this.f7871a = iArr2;
                    iArr2[c1778b.f7849h] = 0;
                    if (c1778b.f7848g == 2 && this.f7881k == 0) {
                        this.f7889s = Boolean.TRUE;
                    }
                }
                return m8509r(c1778b, c1778b2);
            }
            String str3 = f7870u;
            if (Log.isLoggable(str3, 3)) {
                Log.d(str3, "Unable to decode frame, status=" + this.f7885o);
            }
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p129O2.InterfaceC1777a
    /* JADX INFO: renamed from: b */
    public void mo8467b() {
        this.f7881k = (this.f7881k + 1) % this.f7882l.f7855c;
    }

    @Override // p129O2.InterfaceC1777a
    /* JADX INFO: renamed from: c */
    public int mo8468c() {
        return this.f7882l.f7855c;
    }

    @Override // p129O2.InterfaceC1777a
    public void clear() {
        this.f7882l = null;
        byte[] bArr = this.f7879i;
        if (bArr != null) {
            this.f7873c.mo8477d(bArr);
        }
        int[] iArr = this.f7880j;
        if (iArr != null) {
            this.f7873c.mo8479f(iArr);
        }
        Bitmap bitmap = this.f7883m;
        if (bitmap != null) {
            this.f7873c.mo8476c(bitmap);
        }
        this.f7883m = null;
        this.f7874d = null;
        this.f7889s = null;
        byte[] bArr2 = this.f7875e;
        if (bArr2 != null) {
            this.f7873c.mo8477d(bArr2);
        }
    }

    @Override // p129O2.InterfaceC1777a
    /* JADX INFO: renamed from: d */
    public int mo8469d() {
        int i8;
        if (this.f7882l.f7855c <= 0 || (i8 = this.f7881k) < 0) {
            return 0;
        }
        return m8510m(i8);
    }

    @Override // p129O2.InterfaceC1777a
    /* JADX INFO: renamed from: e */
    public void mo8470e(Bitmap.Config config) {
        Bitmap.Config config2;
        Bitmap.Config config3 = Bitmap.Config.ARGB_8888;
        if (config == config3 || config == (config2 = Bitmap.Config.RGB_565)) {
            this.f7890t = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + config3 + " or " + config2);
    }

    @Override // p129O2.InterfaceC1777a
    /* JADX INFO: renamed from: f */
    public void mo8471f() {
        this.f7881k = -1;
    }

    @Override // p129O2.InterfaceC1777a
    /* JADX INFO: renamed from: g */
    public int mo8472g() {
        return this.f7881k;
    }

    @Override // p129O2.InterfaceC1777a
    public ByteBuffer getData() {
        return this.f7874d;
    }

    @Override // p129O2.InterfaceC1777a
    /* JADX INFO: renamed from: h */
    public int mo8473h() {
        return this.f7874d.limit() + this.f7879i.length + (this.f7880j.length * 4);
    }

    /* JADX INFO: renamed from: m */
    public int m8510m(int i8) {
        if (i8 < 0) {
            return -1;
        }
        C1779c c1779c = this.f7882l;
        if (i8 < c1779c.f7855c) {
            return ((C1778b) c1779c.f7857e.get(i8)).f7850i;
        }
        return -1;
    }

    /* JADX INFO: renamed from: q */
    public synchronized void m8511q(C1779c c1779c, ByteBuffer byteBuffer, int i8) {
        try {
            if (i8 <= 0) {
                throw new IllegalArgumentException("Sample size must be >=0, not: " + i8);
            }
            int iHighestOneBit = Integer.highestOneBit(i8);
            this.f7885o = 0;
            this.f7882l = c1779c;
            this.f7881k = -1;
            ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
            this.f7874d = byteBufferAsReadOnlyBuffer;
            byteBufferAsReadOnlyBuffer.position(0);
            this.f7874d.order(ByteOrder.LITTLE_ENDIAN);
            this.f7884n = false;
            Iterator it = c1779c.f7857e.iterator();
            while (it.hasNext()) {
                if (((C1778b) it.next()).f7848g == 3) {
                    this.f7884n = true;
                    break;
                }
            }
            this.f7886p = iHighestOneBit;
            int i9 = c1779c.f7858f;
            this.f7888r = i9 / iHighestOneBit;
            int i10 = c1779c.f7859g;
            this.f7887q = i10 / iHighestOneBit;
            this.f7879i = this.f7873c.mo8478e(i9 * i10);
            this.f7880j = this.f7873c.mo8475b(this.f7888r * this.f7887q);
        } catch (Throwable th) {
            throw th;
        }
    }

    public C1781e(InterfaceC1777a.a aVar) {
        this.f7872b = new int[256];
        this.f7890t = Bitmap.Config.ARGB_8888;
        this.f7873c = aVar;
        this.f7882l = new C1779c();
    }
}
