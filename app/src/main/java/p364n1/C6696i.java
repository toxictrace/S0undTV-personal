package p364n1;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import p010B0.AbstractC0144e0;
import p010B0.AbstractC0172u;
import p010B0.C0115F;
import p010B0.C0118I;
import p086J4.AbstractC1303c;
import p095K4.AbstractC1451w;
import p319i1.AbstractC6294f;
import p319i1.C6292d;
import p463y0.AbstractC7848F;
import p463y0.C7847E;

/* JADX INFO: renamed from: n1.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6696i extends AbstractC6294f {

    /* JADX INFO: renamed from: b */
    public static final a f29409b = new a() { // from class: n1.g
        @Override // p364n1.C6696i.a
        /* JADX INFO: renamed from: a */
        public final boolean mo32196a(int i8, int i9, int i10, int i11, int i12) {
            return C6696i.m32201c(i8, i9, i10, i11, i12);
        }
    };

    /* JADX INFO: renamed from: c */
    public static final a f29410c = new a() { // from class: n1.h
        @Override // p364n1.C6696i.a
        /* JADX INFO: renamed from: a */
        public final boolean mo32196a(int i8, int i9, int i10, int i11, int i12) {
            return C6696i.m32202d(i8, i9, i10, i11, i12);
        }
    };

    /* JADX INFO: renamed from: a */
    private final a f29411a;

    /* JADX INFO: renamed from: n1.i$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface a {
        /* JADX INFO: renamed from: a */
        boolean mo32196a(int i8, int i9, int i10, int i11, int i12);
    }

    /* JADX INFO: renamed from: n1.i$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b {

        /* JADX INFO: renamed from: a */
        private final int f29412a;

        /* JADX INFO: renamed from: b */
        private final boolean f29413b;

        /* JADX INFO: renamed from: c */
        private final int f29414c;

        public b(int i8, boolean z8, int i9) {
            this.f29412a = i8;
            this.f29413b = z8;
            this.f29414c = i9;
        }
    }

    public C6696i() {
        this(null);
    }

    /* JADX INFO: renamed from: A */
    private static int m32197A(byte[] bArr, int i8) {
        while (i8 < bArr.length) {
            if (bArr[i8] == 0) {
                return i8;
            }
            i8++;
        }
        return bArr.length;
    }

    /* JADX INFO: renamed from: B */
    public static boolean m32198B(int i8) {
        return i8 >= 2 && i8 <= 4;
    }

    /* JADX INFO: renamed from: C */
    private static int m32199C(C0118I c0118i, int i8) {
        byte[] bArrM175g = c0118i.m175g();
        int iM177h = c0118i.m177h();
        int i9 = iM177h;
        while (true) {
            int i10 = i9 + 1;
            if (i10 >= iM177h + i8) {
                return i8;
            }
            if ((bArrM175g[i9] & 255) == 255 && bArrM175g[i10] == 0) {
                System.arraycopy(bArrM175g, i9 + 2, bArrM175g, i10, (i8 - (i9 - iM177h)) - 2);
                i8--;
            }
            i9 = i10;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007c A[PHI: r3
      0x007c: PHI (r3v16 int) = (r3v5 int), (r3v19 int) binds: [B:42:0x0089, B:33:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: D */
    private static boolean m32200D(C0118I c0118i, int i8, int i9, boolean z8) {
        int iM162W;
        long jM162W;
        int iM168b0;
        int i10;
        int iM177h = c0118i.m177h();
        while (true) {
            try {
                boolean z9 = true;
                if (c0118i.m167b() < i9) {
                    c0118i.m179i0(iM177h);
                    return true;
                }
                if (i8 >= 3) {
                    iM162W = c0118i.m142C();
                    jM162W = c0118i.m161V();
                    iM168b0 = c0118i.m168b0();
                } else {
                    iM162W = c0118i.m162W();
                    jM162W = c0118i.m162W();
                    iM168b0 = 0;
                }
                if (iM162W == 0 && jM162W == 0 && iM168b0 == 0) {
                    c0118i.m179i0(iM177h);
                    return true;
                }
                if (i8 == 4 && !z8) {
                    if ((8421504 & jM162W) != 0) {
                        c0118i.m179i0(iM177h);
                        return false;
                    }
                    jM162W = (((jM162W >> 24) & 255) << 21) | (jM162W & 255) | (((jM162W >> 8) & 255) << 7) | (((jM162W >> 16) & 255) << 14);
                }
                if (i8 == 4) {
                    i10 = (iM168b0 & 64) != 0 ? 1 : 0;
                    if ((iM168b0 & 1) == 0) {
                        z9 = false;
                    }
                } else if (i8 == 3) {
                    i10 = (iM168b0 & 32) != 0 ? 1 : 0;
                    if ((iM168b0 & 128) == 0) {
                        z9 = false;
                    }
                } else {
                    i10 = 0;
                    z9 = false;
                }
                if (z9) {
                    i10 += 4;
                }
                if (jM162W < i10) {
                    c0118i.m179i0(iM177h);
                    return false;
                }
                if (c0118i.m167b() < jM162W) {
                    c0118i.m179i0(iM177h);
                    return false;
                }
                c0118i.m180j0((int) jM162W);
            } catch (Throwable th) {
                c0118i.m179i0(iM177h);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ boolean m32201c(int i8, int i9, int i10, int i11, int i12) {
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ boolean m32202d(int i8, int i9, int i10, int i11, int i12) {
        if (i8 == 2) {
            return (i9 == 80 && i10 == 73 && i11 == 67) ? false : true;
        }
        return (i9 == 65 && i10 == 80 && i11 == 73 && i12 == 67) ? false : true;
    }

    /* JADX INFO: renamed from: e */
    private static byte[] m32203e(byte[] bArr, int i8, int i9) {
        return i9 <= i8 ? AbstractC0144e0.f474f : Arrays.copyOfRange(bArr, i8, i9);
    }

    /* JADX INFO: renamed from: g */
    private static C6688a m32204g(C0118I c0118i, int i8, int i9) {
        int iM32197A;
        String str;
        int iM159T = c0118i.m159T();
        Charset charsetM32221x = m32221x(iM159T);
        int i10 = i8 - 1;
        byte[] bArr = new byte[i10];
        c0118i.m189x(bArr, 0, i10);
        if (i9 == 2) {
            str = "image/" + AbstractC1303c.m5596f(new String(bArr, 0, 3, StandardCharsets.ISO_8859_1));
            if ("image/jpg".equals(str)) {
                str = "image/jpeg";
            }
            iM32197A = 2;
        } else {
            iM32197A = m32197A(bArr, 0);
            String strM5596f = AbstractC1303c.m5596f(new String(bArr, 0, iM32197A, StandardCharsets.ISO_8859_1));
            if (strM5596f.indexOf(47) == -1) {
                str = "image/" + strM5596f;
            } else {
                str = strM5596f;
            }
        }
        int i11 = bArr[iM32197A + 1] & 255;
        int i12 = iM32197A + 2;
        int iM32223z = m32223z(bArr, i12, iM159T);
        return new C6688a(str, new String(bArr, i12, iM32223z - i12, charsetM32221x), i11, m32203e(bArr, iM32223z + m32220w(iM159T), i10));
    }

    /* JADX INFO: renamed from: h */
    private static C6689b m32205h(C0118I c0118i, int i8, String str) {
        byte[] bArr = new byte[i8];
        c0118i.m189x(bArr, 0, i8);
        return new C6689b(str, bArr);
    }

    /* JADX INFO: renamed from: i */
    private static C6690c m32206i(C0118I c0118i, int i8, int i9, boolean z8, int i10, a aVar) throws Throwable {
        int iM177h = c0118i.m177h();
        int iM32197A = m32197A(c0118i.m175g(), iM177h);
        String str = new String(c0118i.m175g(), iM177h, iM32197A - iM177h, StandardCharsets.ISO_8859_1);
        c0118i.m179i0(iM32197A + 1);
        int iM142C = c0118i.m142C();
        int iM142C2 = c0118i.m142C();
        if (iM142C > iM142C2) {
            return null;
        }
        long jM161V = c0118i.m161V();
        if (jM161V == 4294967295L) {
            jM161V = -1;
        }
        long jM161V2 = c0118i.m161V();
        long j8 = jM161V2 == 4294967295L ? -1L : jM161V2;
        ArrayList arrayList = new ArrayList();
        int i11 = iM177h + i8;
        while (c0118i.m177h() < i11) {
            AbstractC6697j abstractC6697jM32209l = m32209l(i9, c0118i, z8, i10, aVar);
            if (abstractC6697jM32209l != null) {
                arrayList.add(abstractC6697jM32209l);
            }
        }
        return new C6690c(str, iM142C, iM142C2, jM161V, j8, (AbstractC6697j[]) arrayList.toArray(new AbstractC6697j[0]));
    }

    /* JADX INFO: renamed from: j */
    private static C6691d m32207j(C0118I c0118i, int i8, int i9, boolean z8, int i10, a aVar) throws Throwable {
        int iM177h = c0118i.m177h();
        int iM32197A = m32197A(c0118i.m175g(), iM177h);
        String str = new String(c0118i.m175g(), iM177h, iM32197A - iM177h, StandardCharsets.ISO_8859_1);
        c0118i.m179i0(iM32197A + 1);
        int iM159T = c0118i.m159T();
        boolean z9 = (iM159T & 2) != 0;
        boolean z10 = (iM159T & 1) != 0;
        int iM159T2 = c0118i.m159T();
        String[] strArr = new String[iM159T2];
        for (int i11 = 0; i11 < iM159T2; i11++) {
            int iM177h2 = c0118i.m177h();
            int iM32197A2 = m32197A(c0118i.m175g(), iM177h2);
            strArr[i11] = new String(c0118i.m175g(), iM177h2, iM32197A2 - iM177h2, StandardCharsets.ISO_8859_1);
            c0118i.m179i0(iM32197A2 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i12 = iM177h + i8;
        while (c0118i.m177h() < i12) {
            AbstractC6697j abstractC6697jM32209l = m32209l(i9, c0118i, z8, i10, aVar);
            if (abstractC6697jM32209l != null) {
                arrayList.add(abstractC6697jM32209l);
            }
        }
        return new C6691d(str, z9, z10, strArr, (AbstractC6697j[]) arrayList.toArray(new AbstractC6697j[0]));
    }

    /* JADX INFO: renamed from: k */
    private static C6692e m32208k(C0118I c0118i, int i8) {
        if (i8 < 4) {
            return null;
        }
        int iM159T = c0118i.m159T();
        Charset charsetM32221x = m32221x(iM159T);
        byte[] bArr = new byte[3];
        c0118i.m189x(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i9 = i8 - 4;
        byte[] bArr2 = new byte[i9];
        c0118i.m189x(bArr2, 0, i9);
        int iM32223z = m32223z(bArr2, 0, iM159T);
        String str2 = new String(bArr2, 0, iM32223z, charsetM32221x);
        int iM32220w = iM32223z + m32220w(iM159T);
        return new C6692e(str, str2, m32214q(bArr2, iM32220w, m32223z(bArr2, iM32220w, iM159T), charsetM32221x));
    }

    /* JADX WARN: Code duplicated, block: B:192:0x0240  */
    /* JADX WARN: Instruction removed from duplicated block: B:192:0x0240, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [n1.j] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10, types: [B0.I] */
    /* JADX WARN: Type inference failed for: r1v11, types: [B0.I] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29, types: [B0.I] */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r1v41 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12, types: [int] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14, types: [int] */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX INFO: renamed from: l */
    private static AbstractC6697j m32209l(
            int majorVersion,
            C0118I data,
            boolean unsignedIntFrameSizeHack,
            int frameHeaderSize,
            a framePredicate) throws Throwable {
        int frameId0 = data.m159T();
        int frameId1 = data.m159T();
        int frameId2 = data.m159T();
        int frameId3 = majorVersion >= 3 ? data.m159T() : 0;

        int frameSize;
        if (majorVersion == 4) {
            frameSize = data.m163X();
            if (!unsignedIntFrameSizeHack) {
                frameSize = (frameSize & 255)
                        | (((frameSize >> 8) & 255) << 7)
                        | (((frameSize >> 16) & 255) << 14)
                        | (((frameSize >> 24) & 255) << 21);
            }
        } else if (majorVersion == 3) {
            frameSize = data.m163X();
        } else {
            frameSize = data.m162W();
        }

        int flags = majorVersion >= 3 ? data.m168b0() : 0;
        if (frameId0 == 0 && frameId1 == 0 && frameId2 == 0
                && frameId3 == 0 && frameSize == 0 && flags == 0) {
            data.m179i0(data.m182l());
            return null;
        }

        int nextFramePosition = data.m177h() + frameSize;
        if (nextFramePosition > data.m182l()) {
            AbstractC0172u.m613h("Id3Decoder", "Frame size exceeds remaining tag data");
            data.m179i0(data.m182l());
            return null;
        }

        if (framePredicate != null && !framePredicate.mo32196a(
                majorVersion, frameId0, frameId1, frameId2, frameId3)) {
            data.m179i0(nextFramePosition);
            return null;
        }

        boolean isCompressed = false;
        boolean isEncrypted = false;
        boolean isUnsynchronized = false;
        boolean hasDataLength = false;
        boolean hasGroupIdentifier = false;
        if (majorVersion == 3) {
            isCompressed = (flags & 128) != 0;
            isEncrypted = (flags & 64) != 0;
            hasGroupIdentifier = (flags & 32) != 0;
            hasDataLength = isCompressed;
        } else if (majorVersion == 4) {
            hasGroupIdentifier = (flags & 64) != 0;
            isCompressed = (flags & 8) != 0;
            isEncrypted = (flags & 4) != 0;
            isUnsynchronized = (flags & 2) != 0;
            hasDataLength = (flags & 1) != 0;
        }

        if (isCompressed || isEncrypted) {
            AbstractC0172u.m613h("Id3Decoder", "Skipping unsupported compressed or encrypted frame");
            data.m179i0(nextFramePosition);
            return null;
        }

        if (hasGroupIdentifier) {
            frameSize--;
            data.m180j0(1);
        }
        if (hasDataLength) {
            frameSize -= 4;
            data.m180j0(4);
        }
        if (isUnsynchronized) {
            frameSize = m32199C(data, frameSize);
        }

        try {
            AbstractC6697j frame;
            if (frameId0 == 'T' && frameId1 == 'X' && frameId2 == 'X'
                    && (majorVersion == 2 || frameId3 == 'X')) {
                frame = m32217t(data, frameSize);
            } else if (frameId0 == 'T') {
                frame = m32215r(data, frameSize,
                        m32222y(majorVersion, frameId0, frameId1, frameId2, frameId3));
            } else if (frameId0 == 'W' && frameId1 == 'X' && frameId2 == 'X'
                    && (majorVersion == 2 || frameId3 == 'X')) {
                frame = m32219v(data, frameSize);
            } else if (frameId0 == 'W') {
                frame = m32218u(data, frameSize,
                        m32222y(majorVersion, frameId0, frameId1, frameId2, frameId3));
            } else if (frameId0 == 'P' && frameId1 == 'R'
                    && frameId2 == 'I' && frameId3 == 'V') {
                frame = m32213p(data, frameSize);
            } else if (frameId0 == 'G' && frameId1 == 'E' && frameId2 == 'O'
                    && (frameId3 == 'B' || majorVersion == 2)) {
                frame = m32210m(data, frameSize);
            } else if (majorVersion == 2
                    ? frameId0 == 'P' && frameId1 == 'I' && frameId2 == 'C'
                    : frameId0 == 'A' && frameId1 == 'P' && frameId2 == 'I' && frameId3 == 'C') {
                frame = m32204g(data, frameSize, majorVersion);
            } else if (frameId0 == 'C' && frameId1 == 'O' && frameId2 == 'M'
                    && (frameId3 == 'M' || majorVersion == 2)) {
                frame = m32208k(data, frameSize);
            } else if (frameId0 == 'C' && frameId1 == 'H'
                    && frameId2 == 'A' && frameId3 == 'P') {
                frame = m32206i(data, frameSize, majorVersion,
                        unsignedIntFrameSizeHack, frameHeaderSize, framePredicate);
            } else if (frameId0 == 'C' && frameId1 == 'T'
                    && frameId2 == 'O' && frameId3 == 'C') {
                frame = m32207j(data, frameSize, majorVersion,
                        unsignedIntFrameSizeHack, frameHeaderSize, framePredicate);
            } else if (frameId0 == 'M' && frameId1 == 'L'
                    && frameId2 == 'L' && frameId3 == 'T') {
                frame = m32212o(data, frameSize);
            } else {
                frame = m32205h(data, frameSize,
                        m32222y(majorVersion, frameId0, frameId1, frameId2, frameId3));
            }

            if (frame == null) {
                AbstractC0172u.m614i("Id3Decoder",
                        "Failed to decode frame: id="
                                + m32222y(majorVersion, frameId0, frameId1, frameId2, frameId3)
                                + ", frameSize=" + frameSize, null);
            }
            return frame;
        } catch (Exception e) {
            AbstractC0172u.m614i("Id3Decoder",
                    "Failed to decode frame: id="
                            + m32222y(majorVersion, frameId0, frameId1, frameId2, frameId3)
                            + ", frameSize=" + frameSize, e);
            return null;
        } catch (OutOfMemoryError e) {
            AbstractC0172u.m614i("Id3Decoder",
                    "Failed to decode frame: id="
                            + m32222y(majorVersion, frameId0, frameId1, frameId2, frameId3)
                            + ", frameSize=" + frameSize, e);
            return null;
        } finally {
            data.m179i0(nextFramePosition);
        }
    }

    /* JADX INFO: renamed from: m */
    private static C6693f m32210m(C0118I c0118i, int i8) {
        int iM159T = c0118i.m159T();
        Charset charsetM32221x = m32221x(iM159T);
        int i9 = i8 - 1;
        byte[] bArr = new byte[i9];
        c0118i.m189x(bArr, 0, i9);
        int iM32197A = m32197A(bArr, 0);
        String strM36768t = AbstractC7848F.m36768t(new String(bArr, 0, iM32197A, StandardCharsets.ISO_8859_1));
        int i10 = iM32197A + 1;
        int iM32223z = m32223z(bArr, i10, iM159T);
        String strM32214q = m32214q(bArr, i10, iM32223z, charsetM32221x);
        int iM32220w = iM32223z + m32220w(iM159T);
        int iM32223z2 = m32223z(bArr, iM32220w, iM159T);
        return new C6693f(strM36768t, strM32214q, m32214q(bArr, iM32220w, iM32223z2, charsetM32221x), m32203e(bArr, iM32223z2 + m32220w(iM159T), i9));
    }

    /* JADX INFO: renamed from: n */
    private static b m32211n(C0118I c0118i) {
        if (c0118i.m167b() < 10) {
            AbstractC0172u.m613h("Id3Decoder", "Data too short to be an ID3 tag");
            return null;
        }
        int iM162W = c0118i.m162W();
        boolean z8 = false;
        if (iM162W != 4801587) {
            AbstractC0172u.m613h("Id3Decoder", "Unexpected first three bytes of ID3 tag header: 0x" + String.format("%06X", Integer.valueOf(iM162W)));
            return null;
        }
        int iM159T = c0118i.m159T();
        if (!m32198B(iM159T)) {
            AbstractC0172u.m613h("Id3Decoder", "Skipped ID3 tag with unsupported majorVersion=" + iM159T);
            return null;
        }
        c0118i.m180j0(1);
        int iM159T2 = c0118i.m159T();
        int iM158S = c0118i.m158S();
        if (iM159T == 2) {
            if ((iM159T2 & 64) != 0) {
                AbstractC0172u.m613h("Id3Decoder", "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                return null;
            }
        } else if (iM159T == 3) {
            if ((iM159T2 & 64) != 0) {
                int iM142C = c0118i.m142C();
                c0118i.m180j0(iM142C);
                iM158S -= iM142C + 4;
            }
        } else if (iM159T == 4) {
            if ((iM159T2 & 64) != 0) {
                int iM158S2 = c0118i.m158S();
                c0118i.m180j0(iM158S2 - 4);
                iM158S -= iM158S2;
            }
            if ((iM159T2 & 16) != 0) {
                iM158S -= 10;
            }
        }
        if (iM159T < 4 && (iM159T2 & 128) != 0) {
            z8 = true;
        }
        return new b(iM159T, z8, iM158S);
    }

    /* JADX INFO: renamed from: o */
    private static C6700m m32212o(C0118I c0118i, int i8) {
        int iM168b0 = c0118i.m168b0();
        int iM162W = c0118i.m162W();
        int iM162W2 = c0118i.m162W();
        int iM159T = c0118i.m159T();
        int iM159T2 = c0118i.m159T();
        C0115F c0115f = new C0115F();
        c0115f.m120m(c0118i);
        int i9 = ((i8 - 10) * 8) / (iM159T + iM159T2);
        int[] iArr = new int[i9];
        int[] iArr2 = new int[i9];
        for (int i10 = 0; i10 < i9; i10++) {
            int iM115h = c0115f.m115h(iM159T);
            int iM115h2 = c0115f.m115h(iM159T2);
            iArr[i10] = iM115h;
            iArr2[i10] = iM115h2;
        }
        return new C6700m(iM168b0, iM162W, iM162W2, iArr, iArr2);
    }

    /* JADX INFO: renamed from: p */
    private static C6701n m32213p(C0118I c0118i, int i8) {
        byte[] bArr = new byte[i8];
        c0118i.m189x(bArr, 0, i8);
        int iM32197A = m32197A(bArr, 0);
        return new C6701n(new String(bArr, 0, iM32197A, StandardCharsets.ISO_8859_1), m32203e(bArr, iM32197A + 1, i8));
    }

    /* JADX INFO: renamed from: q */
    private static String m32214q(byte[] bArr, int i8, int i9, Charset charset) {
        return (i9 <= i8 || i9 > bArr.length) ? "" : new String(bArr, i8, i9 - i8, charset);
    }

    /* JADX INFO: renamed from: r */
    private static C6702o m32215r(C0118I c0118i, int i8, String str) {
        if (i8 < 1) {
            return null;
        }
        int iM159T = c0118i.m159T();
        int i9 = i8 - 1;
        byte[] bArr = new byte[i9];
        c0118i.m189x(bArr, 0, i9);
        return new C6702o(str, null, m32216s(bArr, iM159T, 0));
    }

    /* JADX INFO: renamed from: s */
    private static AbstractC1451w m32216s(byte[] bArr, int i8, int i9) {
        if (i9 >= bArr.length) {
            return AbstractC1451w.m6716C("");
        }
        AbstractC1451w.a aVarM6726u = AbstractC1451w.m6726u();
        int iM32223z = m32223z(bArr, i9, i8);
        while (i9 < iM32223z) {
            aVarM6726u.mo6354a(new String(bArr, i9, iM32223z - i9, m32221x(i8)));
            i9 = m32220w(i8) + iM32223z;
            iM32223z = m32223z(bArr, i9, i8);
        }
        AbstractC1451w abstractC1451wM6738k = aVarM6726u.m6738k();
        return abstractC1451wM6738k.isEmpty() ? AbstractC1451w.m6716C("") : abstractC1451wM6738k;
    }

    /* JADX INFO: renamed from: t */
    private static C6702o m32217t(C0118I c0118i, int i8) {
        if (i8 < 1) {
            return null;
        }
        int iM159T = c0118i.m159T();
        int i9 = i8 - 1;
        byte[] bArr = new byte[i9];
        c0118i.m189x(bArr, 0, i9);
        int iM32223z = m32223z(bArr, 0, iM159T);
        return new C6702o("TXXX", new String(bArr, 0, iM32223z, m32221x(iM159T)), m32216s(bArr, iM159T, iM32223z + m32220w(iM159T)));
    }

    /* JADX INFO: renamed from: u */
    private static C6703p m32218u(C0118I c0118i, int i8, String str) {
        byte[] bArr = new byte[i8];
        c0118i.m189x(bArr, 0, i8);
        return new C6703p(str, null, new String(bArr, 0, m32197A(bArr, 0), StandardCharsets.ISO_8859_1));
    }

    /* JADX INFO: renamed from: v */
    private static C6703p m32219v(C0118I c0118i, int i8) {
        if (i8 < 1) {
            return null;
        }
        int iM159T = c0118i.m159T();
        int i9 = i8 - 1;
        byte[] bArr = new byte[i9];
        c0118i.m189x(bArr, 0, i9);
        int iM32223z = m32223z(bArr, 0, iM159T);
        String str = new String(bArr, 0, iM32223z, m32221x(iM159T));
        int iM32220w = iM32223z + m32220w(iM159T);
        return new C6703p("WXXX", str, m32214q(bArr, iM32220w, m32197A(bArr, iM32220w), StandardCharsets.ISO_8859_1));
    }

    /* JADX INFO: renamed from: w */
    private static int m32220w(int i8) {
        return (i8 == 0 || i8 == 3) ? 1 : 2;
    }

    /* JADX INFO: renamed from: x */
    private static Charset m32221x(int i8) {
        if (i8 == 1) {
            return StandardCharsets.UTF_16;
        }
        if (i8 != 2) {
            return i8 != 3 ? StandardCharsets.ISO_8859_1 : StandardCharsets.UTF_8;
        }
        return StandardCharsets.UTF_16BE;
    }

    /* JADX INFO: renamed from: y */
    private static String m32222y(int i8, int i9, int i10, int i11, int i12) {
        return i8 == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i9), Integer.valueOf(i10), Integer.valueOf(i11)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i9), Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12));
    }

    /* JADX INFO: renamed from: z */
    private static int m32223z(byte[] bArr, int i8, int i9) {
        int iM32197A = m32197A(bArr, i8);
        if (i9 == 0 || i9 == 3) {
            return iM32197A;
        }
        while (iM32197A < bArr.length - 1) {
            if ((iM32197A - i8) % 2 == 0 && bArr[iM32197A + 1] == 0) {
                return iM32197A;
            }
            iM32197A = m32197A(bArr, iM32197A + 1);
        }
        return bArr.length;
    }

    @Override // p319i1.AbstractC6294f
    /* JADX INFO: renamed from: b */
    protected C7847E mo31217b(C6292d c6292d, ByteBuffer byteBuffer) {
        return m32224f(byteBuffer.array(), byteBuffer.limit());
    }

    /* JADX INFO: renamed from: f */
    public C7847E m32224f(byte[] bArr, int i8) throws Throwable {
        ArrayList arrayList = new ArrayList();
        C0118I c0118i = new C0118I(bArr, i8);
        b bVarM32211n = m32211n(c0118i);
        if (bVarM32211n == null) {
            return null;
        }
        int iM177h = c0118i.m177h();
        int i9 = bVarM32211n.f29412a == 2 ? 6 : 10;
        int iM32199C = bVarM32211n.f29414c;
        if (bVarM32211n.f29413b) {
            iM32199C = m32199C(c0118i, bVarM32211n.f29414c);
        }
        c0118i.m178h0(iM177h + iM32199C);
        boolean z8 = false;
        if (!m32200D(c0118i, bVarM32211n.f29412a, i9, false)) {
            if (bVarM32211n.f29412a != 4 || !m32200D(c0118i, 4, i9, true)) {
                AbstractC0172u.m613h("Id3Decoder", "Failed to validate ID3 tag with majorVersion=" + bVarM32211n.f29412a);
                return null;
            }
            z8 = true;
        }
        while (c0118i.m167b() >= i9) {
            AbstractC6697j abstractC6697jM32209l = m32209l(bVarM32211n.f29412a, c0118i, z8, i9, this.f29411a);
            if (abstractC6697jM32209l != null) {
                arrayList.add(abstractC6697jM32209l);
            }
        }
        return new C7847E(arrayList);
    }

    public C6696i(a aVar) {
        this.f29411a = aVar;
    }
}
