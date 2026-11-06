package p019C0;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p010B0.AbstractC0144e0;
import p010B0.C0118I;
import p086J4.AbstractC1315o;
import p086J4.C1308h;
import p131O4.AbstractC1798h;
import p463y0.AbstractC7846D;
import p463y0.C7845C;
import p463y0.C7847E;
import p463y0.C7889x;

/* JADX INFO: renamed from: C0.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0230c implements C7847E.a {

    /* JADX INFO: renamed from: a */
    public final String f745a;

    /* JADX INFO: renamed from: b */
    public final byte[] f746b;

    /* JADX INFO: renamed from: c */
    public final int f747c;

    /* JADX INFO: renamed from: d */
    public final int f748d;

    public C0230c(String str, byte[] bArr, int i8, int i9) {
        m862f(str, bArr, i9);
        this.f745a = str;
        this.f746b = bArr;
        this.f747c = i8;
        this.f748d = i9;
    }

    /* JADX INFO: renamed from: e */
    private static String m861e(List list) {
        StringBuilder sb = new StringBuilder();
        sb.append("track types = ");
        C1308h.m5618g(',').m5621c(sb, list);
        return sb.toString();
    }

    /* JADX INFO: renamed from: f */
    private static void m862f(String str, byte[] bArr, int i8) {
        byte b9;
        str.getClass();
        boolean z8 = false;
        switch (str) {
            case "com.android.capture.fps":
                if (i8 == 23 && bArr.length == 4) {
                    z8 = true;
                }
                AbstractC1315o.m5650d(z8);
                break;
            case "auxiliary.tracks.interleaved":
                if (i8 == 75 && bArr.length == 1 && ((b9 = bArr[0]) == 0 || b9 == 1)) {
                    z8 = true;
                }
                AbstractC1315o.m5650d(z8);
                break;
            case "auxiliary.tracks.length":
            case "auxiliary.tracks.offset":
                if (i8 == 78 && bArr.length == 8) {
                    z8 = true;
                }
                AbstractC1315o.m5650d(z8);
                break;
            case "auxiliary.tracks.map":
                AbstractC1315o.m5650d(i8 == 0);
                break;
        }
    }

    @Override // p463y0.C7847E.a
    /* JADX INFO: renamed from: a */
    public /* synthetic */ C7889x mo863a() {
        return AbstractC7846D.m36737b(this);
    }

    @Override // p463y0.C7847E.a
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void mo864b(C7845C.b bVar) {
        AbstractC7846D.m36738c(this, bVar);
    }

    @Override // p463y0.C7847E.a
    /* JADX INFO: renamed from: c */
    public /* synthetic */ byte[] mo865c() {
        return AbstractC7846D.m36736a(this);
    }

    /* JADX INFO: renamed from: d */
    public List m866d() {
        AbstractC1315o.m5668v(this.f745a.equals("auxiliary.tracks.map"), "Metadata is not an auxiliary tracks map");
        byte b9 = this.f746b[1];
        ArrayList arrayList = new ArrayList();
        for (int i8 = 0; i8 < b9; i8++) {
            arrayList.add(Integer.valueOf(this.f746b[i8 + 2] & 255));
        }
        return arrayList;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0230c.class == obj.getClass()) {
            C0230c c0230c = (C0230c) obj;
            if (this.f745a.equals(c0230c.f745a) && Arrays.equals(this.f746b, c0230c.f746b) && this.f747c == c0230c.f747c && this.f748d == c0230c.f748d) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((527 + this.f745a.hashCode()) * 31) + Arrays.hashCode(this.f746b)) * 31) + this.f747c) * 31) + this.f748d;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006a  */
    public String toString() {
        String strM861e;
        int i8 = this.f748d;
        if (i8 != 0) {
            if (i8 == 1) {
                strM861e = AbstractC0144e0.m334H(this.f746b);
            } else if (i8 == 23) {
                strM861e = String.valueOf(Float.intBitsToFloat(AbstractC1798h.m8565h(this.f746b)));
            } else if (i8 == 67) {
                strM861e = String.valueOf(AbstractC1798h.m8565h(this.f746b));
            } else if (i8 == 75) {
                strM861e = String.valueOf(AbstractC0229b.m860a(this.f746b[0]));
            } else if (i8 != 78) {
                strM861e = AbstractC0144e0.m443x1(this.f746b);
            } else {
                strM861e = String.valueOf(new C0118I(this.f746b).m166a0());
            }
        } else if (this.f745a.equals("auxiliary.tracks.map")) {
            strM861e = m861e(m866d());
        } else {
            strM861e = AbstractC0144e0.m443x1(this.f746b);
        }
        return "mdta: key=" + this.f745a + ", value=" + strM861e;
    }
}
