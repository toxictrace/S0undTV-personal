package p135P;

import java.util.Objects;

/* JADX INFO: renamed from: P.u */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1926u {

    /* JADX INFO: renamed from: b */
    static final C1926u f8262b = new C1926u("", 0, 0, 1.0f, 0, 0, 0, 1.0f);

    /* JADX INFO: renamed from: a */
    private final a f8263a;

    /* JADX INFO: renamed from: P.u$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private interface a {
    }

    /* JADX INFO: renamed from: P.u$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class b implements a {

        /* JADX INFO: renamed from: a */
        private final String f8264a;

        /* JADX INFO: renamed from: b */
        private final float f8265b;

        /* JADX INFO: renamed from: c */
        private final int f8266c;

        /* JADX INFO: renamed from: d */
        private final int f8267d;

        /* JADX INFO: renamed from: e */
        private final int f8268e;

        /* JADX INFO: renamed from: f */
        private final int f8269f;

        /* JADX INFO: renamed from: g */
        private final int f8270g;

        /* JADX INFO: renamed from: h */
        private final float f8271h;

        b(String str, int i8, int i9, float f9, int i10, int i11, int i12, float f10) {
            this.f8264a = str;
            this.f8266c = i8;
            this.f8267d = i9;
            this.f8265b = f9;
            this.f8268e = i10;
            this.f8269f = i11;
            this.f8270g = i12;
            this.f8271h = f10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Objects.equals(this.f8264a, bVar.f8264a) && this.f8266c == bVar.f8266c && this.f8267d == bVar.f8267d && this.f8265b == bVar.f8265b && this.f8268e == bVar.f8268e && this.f8269f == bVar.f8269f && this.f8270g == bVar.f8270g && this.f8271h == bVar.f8271h;
        }

        public int hashCode() {
            return Objects.hash(this.f8264a, Integer.valueOf(this.f8266c), Integer.valueOf(this.f8267d), Float.valueOf(this.f8265b), Integer.valueOf(this.f8268e), Integer.valueOf(this.f8269f), Integer.valueOf(this.f8270g), Float.valueOf(this.f8271h));
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("DisplayShapeCompat{ spec=");
            String str = this.f8264a;
            sb.append(str != null ? Integer.valueOf(str.hashCode()) : "null");
            sb.append(" displayWidth=");
            sb.append(this.f8266c);
            sb.append(" displayHeight=");
            sb.append(this.f8267d);
            sb.append(" physicalPixelDisplaySizeRatio=");
            sb.append(this.f8265b);
            sb.append(" rotation=");
            sb.append(this.f8268e);
            sb.append(" offsetX=");
            sb.append(this.f8269f);
            sb.append(" offsetY=");
            sb.append(this.f8270g);
            sb.append(" scale=");
            sb.append(this.f8271h);
            sb.append("}");
            return sb.toString();
        }
    }

    private C1926u(String str, int i8, int i9, float f9, int i10, int i11, int i12, float f10) {
        this.f8263a = new b(str, i8, i9, f9, i10, i11, i12, f10);
    }

    /* JADX INFO: renamed from: a */
    public static C1926u m9238a(int i8, int i9, boolean z8, int i10, int i11, int i12, int i13) {
        return new C1926u(m9239b(i8, i9, z8, i10, i11, i12, i13), i8, i9, 1.0f, 0, 0, 0, 1.0f);
    }

    /* JADX INFO: renamed from: b */
    private static String m9239b(int i8, int i9, boolean z8, int i10, int i11, int i12, int i13) {
        if (z8) {
            int i14 = i8 / 2;
            int i15 = i9 / 2;
            return "M0," + i15 + " A" + i14 + "," + i15 + " 0 1,1 " + i8 + "," + i15 + " A" + i14 + "," + i15 + " 0 1,1 0," + i15 + " Z";
        }
        StringBuilder sb = new StringBuilder();
        int iMin = Math.min(i8 / 2, i9 / 2);
        int iMin2 = Math.min(iMin, i10);
        int iMin3 = Math.min(iMin, i11);
        int iMin4 = Math.min(iMin, i12);
        int iMin5 = Math.min(iMin, i13);
        sb.append("M ");
        sb.append(iMin2);
        sb.append(",0");
        sb.append(" L ");
        sb.append(i8 - iMin3);
        sb.append(",0");
        if (iMin3 > 0) {
            sb.append(" A ");
            sb.append(iMin3);
            sb.append(",");
            sb.append(iMin3);
            sb.append(" 0 0,1 ");
            sb.append(i8);
            sb.append(",");
            sb.append(iMin3);
        }
        sb.append(" L ");
        sb.append(i8);
        sb.append(",");
        sb.append(i9 - iMin4);
        if (iMin4 > 0) {
            sb.append(" A ");
            sb.append(iMin4);
            sb.append(",");
            sb.append(iMin4);
            sb.append(" 0 0,1 ");
            sb.append(i8 - iMin4);
            sb.append(",");
            sb.append(i9);
        }
        sb.append(" L ");
        sb.append(iMin5);
        sb.append(",");
        sb.append(i9);
        if (iMin5 > 0) {
            sb.append(" A ");
            sb.append(iMin5);
            sb.append(",");
            sb.append(iMin5);
            sb.append(" 0 0,1 ");
            sb.append(0);
            sb.append(",");
            sb.append(i9 - iMin5);
        }
        if (iMin2 > 0) {
            sb.append(" L ");
            sb.append(0);
            sb.append(",");
            sb.append(iMin2);
            sb.append(" A ");
            sb.append(iMin2);
            sb.append(",");
            sb.append(iMin2);
            sb.append(" 0 0,1 ");
            sb.append(iMin2);
            sb.append(",");
            sb.append(0);
        }
        sb.append(" Z");
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1926u) {
            return Objects.equals(this.f8263a, ((C1926u) obj).f8263a);
        }
        return false;
    }

    public int hashCode() {
        return Objects.hashCode(this.f8263a);
    }

    public String toString() {
        return this.f8263a.toString();
    }
}
