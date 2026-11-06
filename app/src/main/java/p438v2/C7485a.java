package p438v2;

/* JADX INFO: renamed from: v2.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7485a {

    /* JADX INFO: renamed from: a */
    private int f32541a;

    /* JADX INFO: renamed from: b */
    private String f32542b;

    /* JADX INFO: renamed from: c */
    private int f32543c;

    /* JADX INFO: renamed from: d */
    private int f32544d;

    /* JADX INFO: renamed from: e */
    private b f32545e;

    /* JADX INFO: renamed from: f */
    private a f32546f;

    /* JADX INFO: renamed from: g */
    private int f32547g;

    /* JADX INFO: renamed from: h */
    private boolean f32548h;

    /* JADX INFO: renamed from: i */
    private boolean f32549i;

    /* JADX INFO: renamed from: v2.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum a {
        MP3,
        AAC,
        VORBIS,
        OPUS,
        NONE
    }

    /* JADX INFO: renamed from: v2.a$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum b {
        H263,
        H264,
        MPEG4,
        VP8,
        VP9,
        NONE
    }

    C7485a(int i8, String str, int i9, b bVar, a aVar, boolean z8) {
        this.f32541a = i8;
        this.f32542b = str;
        this.f32543c = i9;
        this.f32544d = 30;
        this.f32547g = -1;
        this.f32548h = z8;
        this.f32549i = false;
    }

    /* JADX INFO: renamed from: a */
    public String m35150a() {
        return this.f32542b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C7485a c7485a = (C7485a) obj;
            if (this.f32541a != c7485a.f32541a || this.f32543c != c7485a.f32543c || this.f32544d != c7485a.f32544d || this.f32547g != c7485a.f32547g || this.f32548h != c7485a.f32548h || this.f32549i != c7485a.f32549i) {
                return false;
            }
            String str = this.f32542b;
            if (str == null ? c7485a.f32542b != null : !str.equals(c7485a.f32542b)) {
                return false;
            }
            if (this.f32545e == c7485a.f32545e && this.f32546f == c7485a.f32546f) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i8 = this.f32541a * 31;
        String str = this.f32542b;
        int iHashCode = (((((i8 + (str != null ? str.hashCode() : 0)) * 31) + this.f32543c) * 31) + this.f32544d) * 31;
        b bVar = this.f32545e;
        int iHashCode2 = (iHashCode + (bVar != null ? bVar.hashCode() : 0)) * 31;
        a aVar = this.f32546f;
        return ((((((iHashCode2 + (aVar != null ? aVar.hashCode() : 0)) * 31) + this.f32547g) * 31) + (this.f32548h ? 1 : 0)) * 31) + (this.f32549i ? 1 : 0);
    }

    public String toString() {
        return "Format{itag=" + this.f32541a + ", ext='" + this.f32542b + "', height=" + this.f32543c + ", fps=" + this.f32544d + ", vCodec=" + this.f32545e + ", aCodec=" + this.f32546f + ", audioBitrate=" + this.f32547g + ", isDashContainer=" + this.f32548h + ", isHlsContent=" + this.f32549i + '}';
    }

    C7485a(int i8, String str, b bVar, a aVar, int i9, boolean z8) {
        this.f32541a = i8;
        this.f32542b = str;
        this.f32543c = -1;
        this.f32544d = 30;
        this.f32547g = i9;
        this.f32548h = z8;
        this.f32549i = false;
    }

    C7485a(int i8, String str, int i9, b bVar, a aVar, int i10, boolean z8) {
        this.f32541a = i8;
        this.f32542b = str;
        this.f32543c = i9;
        this.f32544d = 30;
        this.f32547g = i10;
        this.f32548h = z8;
        this.f32549i = false;
    }

    C7485a(int i8, String str, int i9, b bVar, a aVar, int i10, boolean z8, boolean z9) {
        this.f32541a = i8;
        this.f32542b = str;
        this.f32543c = i9;
        this.f32544d = 30;
        this.f32547g = i10;
        this.f32548h = z8;
        this.f32549i = z9;
    }

    C7485a(int i8, String str, int i9, b bVar, int i10, a aVar, boolean z8) {
        this.f32541a = i8;
        this.f32542b = str;
        this.f32543c = i9;
        this.f32547g = -1;
        this.f32544d = i10;
        this.f32548h = z8;
        this.f32549i = false;
    }
}
