package p464y1;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.List;
import p001A0.C0003a;
import p010B0.AbstractC0144e0;
import p010B0.AbstractC0172u;
import p010B0.C0115F;
import p010B0.C0118I;
import p010B0.InterfaceC0157l;
import p095K4.AbstractC1451w;
import p446w1.AbstractC7678s;
import p446w1.C7664e;
import p446w1.InterfaceC7670k;
import p446w1.InterfaceC7679t;

/* JADX INFO: renamed from: y1.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7892a implements InterfaceC7679t {

    /* JADX INFO: renamed from: h */
    private static final byte[] f34956h = {0, 7, 8, 15};

    /* JADX INFO: renamed from: i */
    private static final byte[] f34957i = {0, 119, -120, -1};

    /* JADX INFO: renamed from: j */
    private static final byte[] f34958j = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};

    /* JADX INFO: renamed from: a */
    private final Paint f34959a;

    /* JADX INFO: renamed from: b */
    private final Paint f34960b;

    /* JADX INFO: renamed from: c */
    private final Canvas f34961c;

    /* JADX INFO: renamed from: d */
    private final b f34962d;

    /* JADX INFO: renamed from: e */
    private final a f34963e;

    /* JADX INFO: renamed from: f */
    private final h f34964f;

    /* JADX INFO: renamed from: g */
    private Bitmap f34965g;

    /* JADX INFO: renamed from: y1.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a {

        /* JADX INFO: renamed from: a */
        public final int f34966a;

        /* JADX INFO: renamed from: b */
        public final int[] f34967b;

        /* JADX INFO: renamed from: c */
        public final int[] f34968c;

        /* JADX INFO: renamed from: d */
        public final int[] f34969d;

        public a(int i8, int[] iArr, int[] iArr2, int[] iArr3) {
            this.f34966a = i8;
            this.f34967b = iArr;
            this.f34968c = iArr2;
            this.f34969d = iArr3;
        }
    }

    /* JADX INFO: renamed from: y1.a$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b {

        /* JADX INFO: renamed from: a */
        public final int f34970a;

        /* JADX INFO: renamed from: b */
        public final int f34971b;

        /* JADX INFO: renamed from: c */
        public final int f34972c;

        /* JADX INFO: renamed from: d */
        public final int f34973d;

        /* JADX INFO: renamed from: e */
        public final int f34974e;

        /* JADX INFO: renamed from: f */
        public final int f34975f;

        public b(int i8, int i9, int i10, int i11, int i12, int i13) {
            this.f34970a = i8;
            this.f34971b = i9;
            this.f34972c = i10;
            this.f34973d = i11;
            this.f34974e = i12;
            this.f34975f = i13;
        }
    }

    /* JADX INFO: renamed from: y1.a$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class c {

        /* JADX INFO: renamed from: a */
        public final int f34976a;

        /* JADX INFO: renamed from: b */
        public final boolean f34977b;

        /* JADX INFO: renamed from: c */
        public final byte[] f34978c;

        /* JADX INFO: renamed from: d */
        public final byte[] f34979d;

        public c(int i8, boolean z8, byte[] bArr, byte[] bArr2) {
            this.f34976a = i8;
            this.f34977b = z8;
            this.f34978c = bArr;
            this.f34979d = bArr2;
        }
    }

    /* JADX INFO: renamed from: y1.a$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class d {

        /* JADX INFO: renamed from: a */
        public final int f34980a;

        /* JADX INFO: renamed from: b */
        public final int f34981b;

        /* JADX INFO: renamed from: c */
        public final int f34982c;

        /* JADX INFO: renamed from: d */
        public final SparseArray f34983d;

        public d(int i8, int i9, int i10, SparseArray sparseArray) {
            this.f34980a = i8;
            this.f34981b = i9;
            this.f34982c = i10;
            this.f34983d = sparseArray;
        }
    }

    /* JADX INFO: renamed from: y1.a$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class e {

        /* JADX INFO: renamed from: a */
        public final int f34984a;

        /* JADX INFO: renamed from: b */
        public final int f34985b;

        public e(int i8, int i9) {
            this.f34984a = i8;
            this.f34985b = i9;
        }
    }

    /* JADX INFO: renamed from: y1.a$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class f {

        /* JADX INFO: renamed from: a */
        public final int f34986a;

        /* JADX INFO: renamed from: b */
        public final boolean f34987b;

        /* JADX INFO: renamed from: c */
        public final int f34988c;

        /* JADX INFO: renamed from: d */
        public final int f34989d;

        /* JADX INFO: renamed from: e */
        public final int f34990e;

        /* JADX INFO: renamed from: f */
        public final int f34991f;

        /* JADX INFO: renamed from: g */
        public final int f34992g;

        /* JADX INFO: renamed from: h */
        public final int f34993h;

        /* JADX INFO: renamed from: i */
        public final int f34994i;

        /* JADX INFO: renamed from: j */
        public final int f34995j;

        /* JADX INFO: renamed from: k */
        public final SparseArray f34996k;

        public f(int i8, boolean z8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, SparseArray sparseArray) {
            this.f34986a = i8;
            this.f34987b = z8;
            this.f34988c = i9;
            this.f34989d = i10;
            this.f34990e = i11;
            this.f34991f = i12;
            this.f34992g = i13;
            this.f34993h = i14;
            this.f34994i = i15;
            this.f34995j = i16;
            this.f34996k = sparseArray;
        }

        /* JADX INFO: renamed from: a */
        public void m37153a(f fVar) {
            SparseArray sparseArray = fVar.f34996k;
            for (int i8 = 0; i8 < sparseArray.size(); i8++) {
                this.f34996k.put(sparseArray.keyAt(i8), (g) sparseArray.valueAt(i8));
            }
        }
    }

    /* JADX INFO: renamed from: y1.a$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class g {

        /* JADX INFO: renamed from: a */
        public final int f34997a;

        /* JADX INFO: renamed from: b */
        public final int f34998b;

        /* JADX INFO: renamed from: c */
        public final int f34999c;

        /* JADX INFO: renamed from: d */
        public final int f35000d;

        /* JADX INFO: renamed from: e */
        public final int f35001e;

        /* JADX INFO: renamed from: f */
        public final int f35002f;

        public g(int i8, int i9, int i10, int i11, int i12, int i13) {
            this.f34997a = i8;
            this.f34998b = i9;
            this.f34999c = i10;
            this.f35000d = i11;
            this.f35001e = i12;
            this.f35002f = i13;
        }
    }

    /* JADX INFO: renamed from: y1.a$h */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class h {

        /* JADX INFO: renamed from: a */
        public final int f35003a;

        /* JADX INFO: renamed from: b */
        public final int f35004b;

        /* JADX INFO: renamed from: c */
        public final SparseArray f35005c = new SparseArray();

        /* JADX INFO: renamed from: d */
        public final SparseArray f35006d = new SparseArray();

        /* JADX INFO: renamed from: e */
        public final SparseArray f35007e = new SparseArray();

        /* JADX INFO: renamed from: f */
        public final SparseArray f35008f = new SparseArray();

        /* JADX INFO: renamed from: g */
        public final SparseArray f35009g = new SparseArray();

        /* JADX INFO: renamed from: h */
        public b f35010h;

        /* JADX INFO: renamed from: i */
        public d f35011i;

        public h(int i8, int i9) {
            this.f35003a = i8;
            this.f35004b = i9;
        }

        /* JADX INFO: renamed from: a */
        public void m37154a() {
            this.f35005c.clear();
            this.f35006d.clear();
            this.f35007e.clear();
            this.f35008f.clear();
            this.f35009g.clear();
            this.f35010h = null;
            this.f35011i = null;
        }
    }

    public C7892a(List list) {
        C0118I c0118i = new C0118I((byte[]) list.get(0));
        int iM168b0 = c0118i.m168b0();
        int iM168b1 = c0118i.m168b0();
        Paint paint = new Paint();
        this.f34959a = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        this.f34960b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        this.f34961c = new Canvas();
        this.f34962d = new b(719, 575, 0, 719, 0, 575);
        this.f34963e = new a(0, m37137e(), m37138f(), m37139g());
        this.f34964f = new h(iM168b0, iM168b1);
    }

    /* JADX INFO: renamed from: d */
    private static byte[] m37136d(int i8, int i9, C0115F c0115f) {
        byte[] bArr = new byte[i8];
        for (int i10 = 0; i10 < i8; i10++) {
            bArr[i10] = (byte) c0115f.m115h(i9);
        }
        return bArr;
    }

    /* JADX INFO: renamed from: e */
    private static int[] m37137e() {
        return new int[]{0, -1, -16777216, -8421505};
    }

    /* JADX INFO: renamed from: f */
    private static int[] m37138f() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i8 = 1; i8 < 16; i8++) {
            if (i8 < 8) {
                iArr[i8] = m37140h(255, (i8 & 1) != 0 ? 255 : 0, (i8 & 2) != 0 ? 255 : 0, (i8 & 4) != 0 ? 255 : 0);
            } else {
                iArr[i8] = m37140h(255, (i8 & 1) != 0 ? 127 : 0, (i8 & 2) != 0 ? 127 : 0, (i8 & 4) == 0 ? 0 : 127);
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: g */
    private static int[] m37139g() {
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i8 = 0; i8 < 256; i8++) {
            if (i8 < 8) {
                iArr[i8] = m37140h(63, (i8 & 1) != 0 ? 255 : 0, (i8 & 2) != 0 ? 255 : 0, (i8 & 4) == 0 ? 0 : 255);
            } else {
                int i9 = i8 & 136;
                if (i9 == 0) {
                    iArr[i8] = m37140h(255, ((i8 & 1) != 0 ? 85 : 0) + ((i8 & 16) != 0 ? 170 : 0), ((i8 & 2) != 0 ? 85 : 0) + ((i8 & 32) != 0 ? 170 : 0), ((i8 & 4) == 0 ? 0 : 85) + ((i8 & 64) == 0 ? 0 : 170));
                } else if (i9 == 8) {
                    iArr[i8] = m37140h(127, ((i8 & 1) != 0 ? 85 : 0) + ((i8 & 16) != 0 ? 170 : 0), ((i8 & 2) != 0 ? 85 : 0) + ((i8 & 32) != 0 ? 170 : 0), ((i8 & 4) == 0 ? 0 : 85) + ((i8 & 64) == 0 ? 0 : 170));
                } else if (i9 == 128) {
                    iArr[i8] = m37140h(255, ((i8 & 1) != 0 ? 43 : 0) + 127 + ((i8 & 16) != 0 ? 85 : 0), ((i8 & 2) != 0 ? 43 : 0) + 127 + ((i8 & 32) != 0 ? 85 : 0), ((i8 & 4) == 0 ? 0 : 43) + 127 + ((i8 & 64) == 0 ? 0 : 85));
                } else if (i9 == 136) {
                    iArr[i8] = m37140h(255, ((i8 & 1) != 0 ? 43 : 0) + ((i8 & 16) != 0 ? 85 : 0), ((i8 & 2) != 0 ? 43 : 0) + ((i8 & 32) != 0 ? 85 : 0), ((i8 & 4) == 0 ? 0 : 43) + ((i8 & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: h */
    private static int m37140h(int i8, int i9, int i10, int i11) {
        return (i8 << 24) | (i9 << 16) | (i10 << 8) | i11;
    }

    /* JADX INFO: renamed from: i */
    private static int m37141i(C0115F c0115f, int[] iArr, byte[] bArr, int i8, int i9, Paint paint, Canvas canvas) {
        int i10;
        int iM115h;
        int iM115h2;
        boolean z8 = false;
        while (true) {
            int iM115h3 = c0115f.m115h(2);
            if (iM115h3 != 0) {
                z8 = z8;
                i10 = 1;
            } else {
                if (c0115f.m114g()) {
                    iM115h = c0115f.m115h(3) + 3;
                    iM115h2 = c0115f.m115h(2);
                } else {
                    if (c0115f.m114g()) {
                        i10 = 1;
                    } else {
                        int iM115h4 = c0115f.m115h(2);
                        if (iM115h4 == 0) {
                            z8 = true;
                        } else if (iM115h4 == 1) {
                            i10 = 2;
                        } else if (iM115h4 == 2) {
                            iM115h = c0115f.m115h(4) + 12;
                            iM115h2 = c0115f.m115h(2);
                        } else if (iM115h4 != 3) {
                            z8 = z8;
                        } else {
                            iM115h = c0115f.m115h(8) + 29;
                            iM115h2 = c0115f.m115h(2);
                        }
                        iM115h3 = 0;
                        i10 = 0;
                    }
                    iM115h3 = 0;
                }
                z8 = z8;
                i10 = iM115h;
                iM115h3 = iM115h2;
            }
            if (i10 != 0 && paint != null) {
                if (bArr != null) {
                    iM115h3 = bArr[iM115h3];
                }
                paint.setColor(iArr[iM115h3]);
                canvas.drawRect(i8, i9, i8 + i10, 1 + i9, paint);
            }
            i8 += i10;
            if (z8) {
                return i8;
            }
            z8 = z8;
        }
    }

    /* JADX INFO: renamed from: j */
    private static int m37142j(C0115F c0115f, int[] iArr, byte[] bArr, int i8, int i9, Paint paint, Canvas canvas) {
        int i10;
        int iM115h;
        int iM115h2;
        boolean z8 = false;
        while (true) {
            int iM115h3 = c0115f.m115h(4);
            if (iM115h3 != 0) {
                z8 = z8;
                i10 = 1;
            } else if (c0115f.m114g()) {
                if (c0115f.m114g()) {
                    int iM115h4 = c0115f.m115h(2);
                    if (iM115h4 == 0) {
                        i10 = 1;
                        iM115h3 = 0;
                    } else if (iM115h4 == 1) {
                        iM115h3 = 0;
                        i10 = 2;
                        z8 = z8;
                    } else if (iM115h4 == 2) {
                        iM115h = c0115f.m115h(4) + 9;
                        iM115h2 = c0115f.m115h(4);
                    } else if (iM115h4 != 3) {
                        z8 = z8;
                        iM115h3 = 0;
                        i10 = 0;
                    } else {
                        iM115h = c0115f.m115h(8) + 25;
                        iM115h2 = c0115f.m115h(4);
                    }
                } else {
                    iM115h = c0115f.m115h(2) + 4;
                    iM115h2 = c0115f.m115h(4);
                }
                z8 = z8;
                i10 = iM115h;
                iM115h3 = iM115h2;
            } else {
                int iM115h5 = c0115f.m115h(3);
                if (iM115h5 != 0) {
                    i10 = iM115h5 + 2;
                    iM115h3 = 0;
                } else {
                    z8 = true;
                    iM115h3 = 0;
                    i10 = 0;
                }
            }
            if (i10 != 0 && paint != null) {
                if (bArr != null) {
                    iM115h3 = bArr[iM115h3];
                }
                paint.setColor(iArr[iM115h3]);
                canvas.drawRect(i8, i9, i8 + i10, 1 + i9, paint);
            }
            i8 += i10;
            if (z8) {
                return i8;
            }
            z8 = z8;
        }
    }

    /* JADX INFO: renamed from: k */
    private static int m37143k(C0115F c0115f, int[] iArr, byte[] bArr, int i8, int i9, Paint paint, Canvas canvas) {
        boolean z8;
        int iM115h;
        boolean z9 = false;
        while (true) {
            int iM115h2 = c0115f.m115h(8);
            if (iM115h2 != 0) {
                z8 = z9;
                iM115h = 1;
            } else if (c0115f.m114g()) {
                z8 = z9;
                iM115h = c0115f.m115h(7);
                iM115h2 = c0115f.m115h(8);
            } else {
                int iM115h3 = c0115f.m115h(7);
                if (iM115h3 != 0) {
                    z8 = z9;
                    iM115h = iM115h3;
                    iM115h2 = 0;
                } else {
                    z8 = true;
                    iM115h2 = 0;
                    iM115h = 0;
                }
            }
            if (iM115h != 0 && paint != null) {
                if (bArr != null) {
                    iM115h2 = bArr[iM115h2];
                }
                paint.setColor(iArr[iM115h2]);
                canvas.drawRect(i8, i9, i8 + iM115h, 1 + i9, paint);
            }
            i8 += iM115h;
            if (z8) {
                return i8;
            }
            z9 = z8;
        }
    }

    /* JADX INFO: renamed from: l */
    private static void m37144l(byte[] bArr, int[] iArr, int i8, int i9, int i10, Paint paint, Canvas canvas) {
        int[] iArr2;
        Paint paint2;
        Canvas canvas2;
        byte[] bArr2;
        byte[] bArr3;
        C0115F c0115f = new C0115F(bArr);
        byte[] bArrM37136d = null;
        byte[] bArrM37136d2 = null;
        int iM37141i = i9;
        int i11 = i10;
        byte[] bArrM37136d3 = null;
        while (c0115f.m109b() != 0) {
            int iM115h = c0115f.m115h(8);
            if (iM115h != 240) {
                switch (iM115h) {
                    case 16:
                        iArr2 = iArr;
                        paint2 = paint;
                        canvas2 = canvas;
                        if (i8 != 3) {
                            if (i8 == 2) {
                                bArr3 = bArrM37136d2 == null ? f34956h : bArrM37136d2;
                            } else {
                                bArr2 = null;
                            }
                            iM37141i = m37141i(c0115f, iArr2, bArr2, iM37141i, i11, paint2, canvas2);
                            c0115f.m110c();
                        } else {
                            bArr3 = bArrM37136d3 == null ? f34957i : bArrM37136d3;
                        }
                        bArr2 = bArr3;
                        iM37141i = m37141i(c0115f, iArr2, bArr2, iM37141i, i11, paint2, canvas2);
                        c0115f.m110c();
                        break;
                    case 17:
                        iArr2 = iArr;
                        Paint paint3 = paint;
                        canvas2 = canvas;
                        paint2 = paint3;
                        iM37141i = m37142j(c0115f, iArr2, i8 == 3 ? bArrM37136d == null ? f34958j : bArrM37136d : null, iM37141i, i11, paint2, canvas2);
                        c0115f.m110c();
                        break;
                    case 18:
                        iArr2 = iArr;
                        paint2 = paint;
                        canvas2 = canvas;
                        iM37141i = m37143k(c0115f, iArr2, null, iM37141i, i11, paint2, canvas2);
                        break;
                    default:
                        switch (iM115h) {
                            case 32:
                                bArrM37136d2 = m37136d(4, 4, c0115f);
                                break;
                            case 33:
                                bArrM37136d3 = m37136d(4, 8, c0115f);
                                break;
                            case 34:
                                bArrM37136d = m37136d(16, 8, c0115f);
                                break;
                        }
                        iArr2 = iArr;
                        paint2 = paint;
                        canvas2 = canvas;
                        break;
                }
            } else {
                iArr2 = iArr;
                paint2 = paint;
                canvas2 = canvas;
                i11 += 2;
                iM37141i = i9;
            }
            iArr = iArr2;
            paint = paint2;
            canvas = canvas2;
        }
    }

    /* JADX INFO: renamed from: m */
    private static void m37145m(c cVar, a aVar, int i8, int i9, int i10, Paint paint, Canvas canvas) {
        int[] iArr;
        if (i8 == 3) {
            iArr = aVar.f34969d;
        } else {
            iArr = i8 == 2 ? aVar.f34968c : aVar.f34967b;
        }
        int[] iArr2 = iArr;
        m37144l(cVar.f34978c, iArr2, i8, i9, i10, paint, canvas);
        m37144l(cVar.f34979d, iArr2, i8, i9, i10 + 1, paint, canvas);
    }

    /* JADX INFO: renamed from: n */
    private C7664e m37146n(C0115F c0115f) {
        int i8;
        while (c0115f.m109b() >= 48 && c0115f.m115h(8) == 15) {
            m37152t(c0115f, this.f34964f);
        }
        h hVar = this.f34964f;
        d dVar = hVar.f35011i;
        if (dVar == null) {
            return new C7664e(AbstractC1451w.m6715B(), -9223372036854775807L, -9223372036854775807L);
        }
        b bVar = hVar.f35010h;
        if (bVar == null) {
            bVar = this.f34962d;
        }
        Bitmap bitmap = this.f34965g;
        if (bitmap == null || bVar.f34970a + 1 != bitmap.getWidth() || bVar.f34971b + 1 != this.f34965g.getHeight()) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bVar.f34970a + 1, bVar.f34971b + 1, Bitmap.Config.ARGB_8888);
            this.f34965g = bitmapCreateBitmap;
            this.f34961c.setBitmap(bitmapCreateBitmap);
        }
        ArrayList arrayList = new ArrayList();
        SparseArray sparseArray = dVar.f34983d;
        int i9 = 0;
        while (i9 < sparseArray.size()) {
            this.f34961c.save();
            e eVar = (e) sparseArray.valueAt(i9);
            f fVar = (f) this.f34964f.f35005c.get(sparseArray.keyAt(i9));
            int i10 = eVar.f34984a + bVar.f34972c;
            int i11 = eVar.f34985b + bVar.f34974e;
            this.f34961c.clipRect(i10, i11, Math.min(fVar.f34988c + i10, bVar.f34973d), Math.min(fVar.f34989d + i11, bVar.f34975f));
            a aVar = (a) this.f34964f.f35006d.get(fVar.f34992g);
            if (aVar == null && (aVar = (a) this.f34964f.f35008f.get(fVar.f34992g)) == null) {
                aVar = this.f34963e;
            }
            a aVar2 = aVar;
            SparseArray sparseArray2 = fVar.f34996k;
            int i12 = 0;
            while (i12 < sparseArray2.size()) {
                int iKeyAt = sparseArray2.keyAt(i12);
                g gVar = (g) sparseArray2.valueAt(i12);
                c cVar = (c) this.f34964f.f35007e.get(iKeyAt);
                if (cVar == null) {
                    cVar = (c) this.f34964f.f35009g.get(iKeyAt);
                }
                if (cVar != null) {
                    m37145m(cVar, aVar2, fVar.f34991f, gVar.f34999c + i10, gVar.f35000d + i11, cVar.f34977b ? null : this.f34959a, this.f34961c);
                }
                i12++;
                sparseArray = sparseArray;
            }
            SparseArray sparseArray3 = sparseArray;
            if (fVar.f34987b) {
                int i13 = fVar.f34991f;
                if (i13 == 3) {
                    i8 = aVar2.f34969d[fVar.f34993h];
                } else {
                    i8 = i13 == 2 ? aVar2.f34968c[fVar.f34994i] : aVar2.f34967b[fVar.f34995j];
                }
                this.f34960b.setColor(i8);
                this.f34961c.drawRect(i10, i11, fVar.f34988c + i10, fVar.f34989d + i11, this.f34960b);
            }
            arrayList.add(new C0003a.b().m9f(Bitmap.createBitmap(this.f34965g, i10, i11, fVar.f34988c, fVar.f34989d)).m14k(i10 / bVar.f34970a).m15l(0).m11h(i11 / bVar.f34971b, 0).m12i(0).m17n(fVar.f34988c / bVar.f34970a).m10g(fVar.f34989d / bVar.f34971b).m4a());
            this.f34961c.drawColor(0, PorterDuff.Mode.CLEAR);
            this.f34961c.restore();
            i9++;
            sparseArray = sparseArray3;
        }
        return new C7664e(arrayList, -9223372036854775807L, -9223372036854775807L);
    }

    /* JADX INFO: renamed from: o */
    private static a m37147o(C0115F c0115f, int i8) {
        int[] iArr;
        int iM115h;
        int i9;
        int iM115h2;
        int iM115h3;
        int iM115h4;
        int i10 = 8;
        int iM115h5 = c0115f.m115h(8);
        c0115f.m125r(8);
        int i11 = 2;
        int i12 = i8 - 2;
        int[] iArrM37137e = m37137e();
        int[] iArrM37138f = m37138f();
        int[] iArrM37139g = m37139g();
        while (i12 > 0) {
            int iM115h6 = c0115f.m115h(i10);
            int iM115h7 = c0115f.m115h(i10);
            if ((iM115h7 & 128) != 0) {
                iArr = iArrM37137e;
            } else {
                iArr = (iM115h7 & 64) != 0 ? iArrM37138f : iArrM37139g;
            }
            if ((iM115h7 & 1) != 0) {
                iM115h3 = c0115f.m115h(i10);
                iM115h4 = c0115f.m115h(i10);
                iM115h = c0115f.m115h(i10);
                iM115h2 = c0115f.m115h(i10);
                i9 = i12 - 6;
            } else {
                int iM115h8 = c0115f.m115h(6) << i11;
                int iM115h9 = c0115f.m115h(4) << 4;
                iM115h = c0115f.m115h(4) << 4;
                i9 = i12 - 4;
                iM115h2 = c0115f.m115h(i11) << 6;
                iM115h3 = iM115h8;
                iM115h4 = iM115h9;
            }
            if (iM115h3 == 0) {
                iM115h2 = 255;
                iM115h4 = 0;
                iM115h = 0;
            }
            double d9 = iM115h3;
            double d10 = iM115h4 - 128;
            double d11 = iM115h - 128;
            iArr[iM115h6] = m37140h((byte) (255 - (iM115h2 & 255)), AbstractC0144e0.m417p((int) (d9 + (1.402d * d10)), 0, 255), AbstractC0144e0.m417p((int) ((d9 - (0.34414d * d11)) - (d10 * 0.71414d)), 0, 255), AbstractC0144e0.m417p((int) (d9 + (d11 * 1.772d)), 0, 255));
            i12 = i9;
            iM115h5 = iM115h5;
            i10 = 8;
            i11 = 2;
        }
        return new a(iM115h5, iArrM37137e, iArrM37138f, iArrM37139g);
    }

    /* JADX INFO: renamed from: p */
    private static b m37148p(C0115F c0115f) {
        int i8;
        int i9;
        int i10;
        int iM115h;
        c0115f.m125r(4);
        boolean zM114g = c0115f.m114g();
        c0115f.m125r(3);
        int iM115h2 = c0115f.m115h(16);
        int iM115h3 = c0115f.m115h(16);
        if (zM114g) {
            int iM115h4 = c0115f.m115h(16);
            int iM115h5 = c0115f.m115h(16);
            int iM115h6 = c0115f.m115h(16);
            iM115h = c0115f.m115h(16);
            i10 = iM115h5;
            i9 = iM115h6;
            i8 = iM115h4;
        } else {
            i8 = 0;
            i9 = 0;
            i10 = iM115h2;
            iM115h = iM115h3;
        }
        return new b(iM115h2, iM115h3, i8, i10, i9, iM115h);
    }

    /* JADX INFO: renamed from: q */
    private static c m37149q(C0115F c0115f) {
        byte[] bArr;
        int iM115h = c0115f.m115h(16);
        c0115f.m125r(4);
        int iM115h2 = c0115f.m115h(2);
        boolean zM114g = c0115f.m114g();
        c0115f.m125r(1);
        byte[] bArr2 = AbstractC0144e0.f474f;
        if (iM115h2 != 1) {
            if (iM115h2 == 0) {
                int iM115h3 = c0115f.m115h(16);
                int iM115h4 = c0115f.m115h(16);
                if (iM115h3 > 0) {
                    bArr2 = new byte[iM115h3];
                    c0115f.m118k(bArr2, 0, iM115h3);
                }
                if (iM115h4 > 0) {
                    bArr = new byte[iM115h4];
                    c0115f.m118k(bArr, 0, iM115h4);
                }
            }
            return new c(iM115h, zM114g, bArr2, bArr);
        }
        c0115f.m125r(c0115f.m115h(8) * 16);
        bArr = bArr2;
        return new c(iM115h, zM114g, bArr2, bArr);
    }

    /* JADX INFO: renamed from: r */
    private static d m37150r(C0115F c0115f, int i8) {
        int iM115h = c0115f.m115h(8);
        int iM115h2 = c0115f.m115h(4);
        int iM115h3 = c0115f.m115h(2);
        c0115f.m125r(2);
        int i9 = i8 - 2;
        SparseArray sparseArray = new SparseArray();
        while (i9 > 0) {
            int iM115h4 = c0115f.m115h(8);
            c0115f.m125r(8);
            i9 -= 6;
            sparseArray.put(iM115h4, new e(c0115f.m115h(16), c0115f.m115h(16)));
        }
        return new d(iM115h, iM115h2, iM115h3, sparseArray);
    }

    /* JADX INFO: renamed from: s */
    private static f m37151s(C0115F c0115f, int i8) {
        int i9;
        int iM115h;
        int iM115h2;
        char c9;
        int iM115h3 = c0115f.m115h(8);
        int i10 = 4;
        c0115f.m125r(4);
        boolean zM114g = c0115f.m114g();
        c0115f.m125r(3);
        int i11 = 16;
        int iM115h4 = c0115f.m115h(16);
        int iM115h5 = c0115f.m115h(16);
        int iM115h6 = c0115f.m115h(3);
        int iM115h7 = c0115f.m115h(3);
        int i12 = 2;
        c0115f.m125r(2);
        int iM115h8 = c0115f.m115h(8);
        int iM115h9 = c0115f.m115h(8);
        int iM115h10 = c0115f.m115h(4);
        int iM115h11 = c0115f.m115h(2);
        c0115f.m125r(2);
        int i13 = i8 - 10;
        SparseArray sparseArray = new SparseArray();
        while (i13 > 0) {
            int iM115h12 = c0115f.m115h(i11);
            int iM115h13 = c0115f.m115h(i12);
            int iM115h14 = c0115f.m115h(i12);
            int iM115h15 = c0115f.m115h(12);
            c0115f.m125r(i10);
            int iM115h16 = c0115f.m115h(12);
            int i14 = i13 - 6;
            if (iM115h13 != 1) {
                i9 = 2;
                if (iM115h13 != 2) {
                    iM115h2 = 0;
                    iM115h = 0;
                    i13 = i14;
                    c9 = '\b';
                }
                sparseArray.put(iM115h12, new g(iM115h13, iM115h14, iM115h15, iM115h16, iM115h2, iM115h));
                i11 = 16;
                i12 = i9;
                i10 = 4;
            } else {
                i9 = 2;
            }
            c9 = '\b';
            i13 -= 8;
            iM115h2 = c0115f.m115h(8);
            iM115h = c0115f.m115h(8);
            sparseArray.put(iM115h12, new g(iM115h13, iM115h14, iM115h15, iM115h16, iM115h2, iM115h));
            i11 = 16;
            i12 = i9;
            i10 = 4;
        }
        return new f(iM115h3, zM114g, iM115h4, iM115h5, iM115h6, iM115h7, iM115h8, iM115h9, iM115h10, iM115h11, sparseArray);
    }

    /* JADX INFO: renamed from: t */
    private static void m37152t(C0115F c0115f, h hVar) {
        f fVar;
        int iM115h = c0115f.m115h(8);
        int iM115h2 = c0115f.m115h(16);
        int iM115h3 = c0115f.m115h(16);
        int iM111d = c0115f.m111d() + iM115h3;
        if (iM115h3 * 8 > c0115f.m109b()) {
            AbstractC0172u.m613h("DvbParser", "Data field length exceeds limit");
            c0115f.m125r(c0115f.m109b());
            return;
        }
        switch (iM115h) {
            case 16:
                if (iM115h2 == hVar.f35003a) {
                    d dVar = hVar.f35011i;
                    d dVarM37150r = m37150r(c0115f, iM115h3);
                    if (dVarM37150r.f34982c != 0) {
                        hVar.f35011i = dVarM37150r;
                        hVar.f35005c.clear();
                        hVar.f35006d.clear();
                        hVar.f35007e.clear();
                    } else if (dVar != null && dVar.f34981b != dVarM37150r.f34981b) {
                        hVar.f35011i = dVarM37150r;
                    }
                }
                break;
            case 17:
                d dVar2 = hVar.f35011i;
                if (iM115h2 == hVar.f35003a && dVar2 != null) {
                    f fVarM37151s = m37151s(c0115f, iM115h3);
                    if (dVar2.f34982c == 0 && (fVar = (f) hVar.f35005c.get(fVarM37151s.f34986a)) != null) {
                        fVarM37151s.m37153a(fVar);
                    }
                    hVar.f35005c.put(fVarM37151s.f34986a, fVarM37151s);
                }
                break;
            case 18:
                if (iM115h2 == hVar.f35003a) {
                    a aVarM37147o = m37147o(c0115f, iM115h3);
                    hVar.f35006d.put(aVarM37147o.f34966a, aVarM37147o);
                } else if (iM115h2 == hVar.f35004b) {
                    a aVarM37147o2 = m37147o(c0115f, iM115h3);
                    hVar.f35008f.put(aVarM37147o2.f34966a, aVarM37147o2);
                }
                break;
            case 19:
                if (iM115h2 == hVar.f35003a) {
                    c cVarM37149q = m37149q(c0115f);
                    hVar.f35007e.put(cVarM37149q.f34976a, cVarM37149q);
                } else if (iM115h2 == hVar.f35004b) {
                    c cVarM37149q2 = m37149q(c0115f);
                    hVar.f35009g.put(cVarM37149q2.f34976a, cVarM37149q2);
                }
                break;
            case 20:
                if (iM115h2 == hVar.f35003a) {
                    hVar.f35010h = m37148p(c0115f);
                }
                break;
        }
        c0115f.m126s(iM111d - c0115f.m111d());
    }

    @Override // p446w1.InterfaceC7679t
    /* JADX INFO: renamed from: a */
    public /* synthetic */ InterfaceC7670k mo51a(byte[] bArr, int i8, int i9) {
        return AbstractC7678s.m35355a(this, bArr, i8, i9);
    }

    @Override // p446w1.InterfaceC7679t
    /* JADX INFO: renamed from: b */
    public void mo52b(byte[] bArr, int i8, int i9, InterfaceC7679t.b bVar, InterfaceC0157l interfaceC0157l) {
        C0115F c0115f = new C0115F(bArr, i9 + i8);
        c0115f.m123p(i8);
        interfaceC0157l.accept(m37146n(c0115f));
    }

    @Override // p446w1.InterfaceC7679t
    /* JADX INFO: renamed from: c */
    public int mo53c() {
        return 2;
    }

    @Override // p446w1.InterfaceC7679t
    public void reset() {
        this.f34964f.m37154a();
    }
}
