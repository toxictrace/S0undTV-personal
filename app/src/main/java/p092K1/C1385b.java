package p092K1;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import p054G.AbstractC0577c;
import p408s.C7161a;

/* JADX INFO: renamed from: K1.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1385b {

    /* JADX INFO: renamed from: f */
    static final c f5745f = new a();

    /* JADX INFO: renamed from: a */
    private final List f5746a;

    /* JADX INFO: renamed from: b */
    private final List f5747b;

    /* JADX INFO: renamed from: d */
    private final SparseBooleanArray f5749d = new SparseBooleanArray();

    /* JADX INFO: renamed from: c */
    private final Map f5748c = new C7161a();

    /* JADX INFO: renamed from: e */
    private final d f5750e = m6269a();

    /* JADX INFO: renamed from: K1.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a implements c {
        a() {
        }

        /* JADX INFO: renamed from: b */
        private boolean m6282b(float[] fArr) {
            return fArr[2] <= 0.05f;
        }

        /* JADX INFO: renamed from: c */
        private boolean m6283c(float[] fArr) {
            float f9 = fArr[0];
            return f9 >= 10.0f && f9 <= 37.0f && fArr[1] <= 0.82f;
        }

        /* JADX INFO: renamed from: d */
        private boolean m6284d(float[] fArr) {
            return fArr[2] >= 0.95f;
        }

        @Override // p092K1.C1385b.c
        /* JADX INFO: renamed from: a */
        public boolean mo6285a(int i8, float[] fArr) {
            return (m6284d(fArr) || m6282b(fArr) || m6283c(fArr)) ? false : true;
        }
    }

    /* JADX INFO: renamed from: K1.b$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private final List f5751a;

        /* JADX INFO: renamed from: b */
        private final Bitmap f5752b;

        /* JADX INFO: renamed from: c */
        private final List f5753c;

        /* JADX INFO: renamed from: d */
        private int f5754d;

        /* JADX INFO: renamed from: e */
        private int f5755e;

        /* JADX INFO: renamed from: f */
        private int f5756f;

        /* JADX INFO: renamed from: g */
        private final List f5757g;

        /* JADX INFO: renamed from: h */
        private Rect f5758h;

        public b(Bitmap bitmap) {
            ArrayList arrayList = new ArrayList();
            this.f5753c = arrayList;
            this.f5754d = 16;
            this.f5755e = 12544;
            this.f5756f = -1;
            ArrayList arrayList2 = new ArrayList();
            this.f5757g = arrayList2;
            if (bitmap == null || bitmap.isRecycled()) {
                throw new IllegalArgumentException("Bitmap is not valid");
            }
            arrayList2.add(C1385b.f5745f);
            this.f5752b = bitmap;
            this.f5751a = null;
            arrayList.add(C1386c.f5768e);
            arrayList.add(C1386c.f5769f);
            arrayList.add(C1386c.f5770g);
            arrayList.add(C1386c.f5771h);
            arrayList.add(C1386c.f5772i);
            arrayList.add(C1386c.f5773j);
        }

        /* JADX INFO: renamed from: b */
        private int[] m6286b(Bitmap bitmap) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int[] iArr = new int[width * height];
            bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
            Rect rect = this.f5758h;
            if (rect == null) {
                return iArr;
            }
            int iWidth = rect.width();
            int iHeight = this.f5758h.height();
            int[] iArr2 = new int[iWidth * iHeight];
            for (int i8 = 0; i8 < iHeight; i8++) {
                Rect rect2 = this.f5758h;
                System.arraycopy(iArr, ((rect2.top + i8) * width) + rect2.left, iArr2, i8 * iWidth, iWidth);
            }
            return iArr2;
        }

        /* JADX INFO: renamed from: c */
        private Bitmap m6287c(Bitmap bitmap) {
            int iMax;
            int i8;
            double dSqrt = -1.0d;
            if (this.f5755e > 0) {
                int width = bitmap.getWidth() * bitmap.getHeight();
                int i9 = this.f5755e;
                if (width > i9) {
                    dSqrt = Math.sqrt(((double) i9) / ((double) width));
                }
            } else if (this.f5756f > 0 && (iMax = Math.max(bitmap.getWidth(), bitmap.getHeight())) > (i8 = this.f5756f)) {
                dSqrt = ((double) i8) / ((double) iMax);
            }
            return dSqrt <= 0.0d ? bitmap : Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(((double) bitmap.getWidth()) * dSqrt), (int) Math.ceil(((double) bitmap.getHeight()) * dSqrt), false);
        }

        /* JADX INFO: renamed from: a */
        public C1385b m6288a() {
            List listM6259d;
            c[] cVarArr;
            Bitmap bitmap = this.f5752b;
            if (bitmap != null) {
                Bitmap bitmapM6287c = m6287c(bitmap);
                Rect rect = this.f5758h;
                if (bitmapM6287c != this.f5752b && rect != null) {
                    double width = ((double) bitmapM6287c.getWidth()) / ((double) this.f5752b.getWidth());
                    rect.left = (int) Math.floor(((double) rect.left) * width);
                    rect.top = (int) Math.floor(((double) rect.top) * width);
                    rect.right = Math.min((int) Math.ceil(((double) rect.right) * width), bitmapM6287c.getWidth());
                    rect.bottom = Math.min((int) Math.ceil(((double) rect.bottom) * width), bitmapM6287c.getHeight());
                }
                int[] iArrM6286b = m6286b(bitmapM6287c);
                int i8 = this.f5754d;
                if (this.f5757g.isEmpty()) {
                    cVarArr = null;
                } else {
                    List list = this.f5757g;
                    cVarArr = (c[]) list.toArray(new c[list.size()]);
                }
                C1384a c1384a = new C1384a(iArrM6286b, i8, cVarArr);
                if (bitmapM6287c != this.f5752b) {
                    bitmapM6287c.recycle();
                }
                listM6259d = c1384a.m6259d();
            } else {
                listM6259d = this.f5751a;
                if (listM6259d == null) {
                    throw new AssertionError();
                }
            }
            C1385b c1385b = new C1385b(listM6259d, this.f5753c);
            c1385b.m6275c();
            return c1385b;
        }
    }

    /* JADX INFO: renamed from: K1.b$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface c {
        /* JADX INFO: renamed from: a */
        boolean mo6285a(int i8, float[] fArr);
    }

    /* JADX INFO: renamed from: K1.b$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class d {

        /* JADX INFO: renamed from: a */
        private final int f5759a;

        /* JADX INFO: renamed from: b */
        private final int f5760b;

        /* JADX INFO: renamed from: c */
        private final int f5761c;

        /* JADX INFO: renamed from: d */
        private final int f5762d;

        /* JADX INFO: renamed from: e */
        private final int f5763e;

        /* JADX INFO: renamed from: f */
        private boolean f5764f;

        /* JADX INFO: renamed from: g */
        private int f5765g;

        /* JADX INFO: renamed from: h */
        private int f5766h;

        /* JADX INFO: renamed from: i */
        private float[] f5767i;

        public d(int i8, int i9) {
            this.f5759a = Color.red(i8);
            this.f5760b = Color.green(i8);
            this.f5761c = Color.blue(i8);
            this.f5762d = i8;
            this.f5763e = i9;
        }

        /* JADX INFO: renamed from: a */
        private void m6289a() {
            if (this.f5764f) {
                return;
            }
            int iM2708g = AbstractC0577c.m2708g(-1, this.f5762d, 4.5f);
            int iM2708g2 = AbstractC0577c.m2708g(-1, this.f5762d, 3.0f);
            if (iM2708g != -1 && iM2708g2 != -1) {
                this.f5766h = AbstractC0577c.m2717p(-1, iM2708g);
                this.f5765g = AbstractC0577c.m2717p(-1, iM2708g2);
                this.f5764f = true;
                return;
            }
            int iM2708g3 = AbstractC0577c.m2708g(-16777216, this.f5762d, 4.5f);
            int iM2708g4 = AbstractC0577c.m2708g(-16777216, this.f5762d, 3.0f);
            if (iM2708g3 == -1 || iM2708g4 == -1) {
                this.f5766h = iM2708g != -1 ? AbstractC0577c.m2717p(-1, iM2708g) : AbstractC0577c.m2717p(-16777216, iM2708g3);
                this.f5765g = iM2708g2 != -1 ? AbstractC0577c.m2717p(-1, iM2708g2) : AbstractC0577c.m2717p(-16777216, iM2708g4);
                this.f5764f = true;
            } else {
                this.f5766h = AbstractC0577c.m2717p(-16777216, iM2708g3);
                this.f5765g = AbstractC0577c.m2717p(-16777216, iM2708g4);
                this.f5764f = true;
            }
        }

        /* JADX INFO: renamed from: b */
        public int m6290b() {
            m6289a();
            return this.f5766h;
        }

        /* JADX INFO: renamed from: c */
        public float[] m6291c() {
            if (this.f5767i == null) {
                this.f5767i = new float[3];
            }
            AbstractC0577c.m2702a(this.f5759a, this.f5760b, this.f5761c, this.f5767i);
            return this.f5767i;
        }

        /* JADX INFO: renamed from: d */
        public int m6292d() {
            return this.f5763e;
        }

        /* JADX INFO: renamed from: e */
        public int m6293e() {
            return this.f5762d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && d.class == obj.getClass()) {
                d dVar = (d) obj;
                if (this.f5763e == dVar.f5763e && this.f5762d == dVar.f5762d) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: f */
        public int m6294f() {
            m6289a();
            return this.f5765g;
        }

        public int hashCode() {
            return (this.f5762d * 31) + this.f5763e;
        }

        public String toString() {
            return d.class.getSimpleName() + " [RGB: #" + Integer.toHexString(m6293e()) + "] [HSL: " + Arrays.toString(m6291c()) + "] [Population: " + this.f5763e + "] [Title Text: #" + Integer.toHexString(m6294f()) + "] [Body Text: #" + Integer.toHexString(m6290b()) + ']';
        }
    }

    C1385b(List list, List list2) {
        this.f5746a = list;
        this.f5747b = list2;
    }

    /* JADX INFO: renamed from: a */
    private d m6269a() {
        int size = this.f5746a.size();
        int iM6292d = Integer.MIN_VALUE;
        d dVar = null;
        for (int i8 = 0; i8 < size; i8++) {
            d dVar2 = (d) this.f5746a.get(i8);
            if (dVar2.m6292d() > iM6292d) {
                iM6292d = dVar2.m6292d();
                dVar = dVar2;
            }
        }
        return dVar;
    }

    /* JADX INFO: renamed from: b */
    public static b m6270b(Bitmap bitmap) {
        return new b(bitmap);
    }

    /* JADX INFO: renamed from: d */
    private float m6271d(d dVar, C1386c c1386c) {
        float[] fArrM6291c = dVar.m6291c();
        d dVar2 = this.f5750e;
        return (c1386c.m6308g() > 0.0f ? c1386c.m6308g() * (1.0f - Math.abs(fArrM6291c[1] - c1386c.m6310i())) : 0.0f) + (c1386c.m6302a() > 0.0f ? c1386c.m6302a() * (1.0f - Math.abs(fArrM6291c[2] - c1386c.m6309h())) : 0.0f) + (c1386c.m6307f() > 0.0f ? c1386c.m6307f() * (dVar.m6292d() / (dVar2 != null ? dVar2.m6292d() : 1)) : 0.0f);
    }

    /* JADX INFO: renamed from: e */
    private d m6272e(C1386c c1386c) {
        d dVarM6273i = m6273i(c1386c);
        if (dVarM6273i != null && c1386c.m6311j()) {
            this.f5749d.append(dVarM6273i.m6293e(), true);
        }
        return dVarM6273i;
    }

    /* JADX INFO: renamed from: i */
    private d m6273i(C1386c c1386c) {
        int size = this.f5746a.size();
        float f9 = 0.0f;
        d dVar = null;
        for (int i8 = 0; i8 < size; i8++) {
            d dVar2 = (d) this.f5746a.get(i8);
            if (m6274m(dVar2, c1386c)) {
                float fM6271d = m6271d(dVar2, c1386c);
                if (dVar == null || fM6271d > f9) {
                    dVar = dVar2;
                    f9 = fM6271d;
                }
            }
        }
        return dVar;
    }

    /* JADX INFO: renamed from: m */
    private boolean m6274m(d dVar, C1386c c1386c) {
        float[] fArrM6291c = dVar.m6291c();
        return fArrM6291c[1] >= c1386c.m6306e() && fArrM6291c[1] <= c1386c.m6304c() && fArrM6291c[2] >= c1386c.m6305d() && fArrM6291c[2] <= c1386c.m6303b() && !this.f5749d.get(dVar.m6293e());
    }

    /* JADX INFO: renamed from: c */
    void m6275c() {
        int size = this.f5747b.size();
        for (int i8 = 0; i8 < size; i8++) {
            C1386c c1386c = (C1386c) this.f5747b.get(i8);
            c1386c.m6312k();
            this.f5748c.put(c1386c, m6272e(c1386c));
        }
        this.f5749d.clear();
    }

    /* JADX INFO: renamed from: f */
    public d m6276f() {
        return m6280k(C1386c.f5773j);
    }

    /* JADX INFO: renamed from: g */
    public d m6277g() {
        return m6280k(C1386c.f5770g);
    }

    /* JADX INFO: renamed from: h */
    public d m6278h() {
        return m6280k(C1386c.f5771h);
    }

    /* JADX INFO: renamed from: j */
    public d m6279j() {
        return m6280k(C1386c.f5772i);
    }

    /* JADX INFO: renamed from: k */
    public d m6280k(C1386c c1386c) {
        return (d) this.f5748c.get(c1386c);
    }

    /* JADX INFO: renamed from: l */
    public d m6281l() {
        return m6280k(C1386c.f5769f);
    }
}
