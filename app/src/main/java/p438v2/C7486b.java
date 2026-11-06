package p438v2;

/* JADX INFO: renamed from: v2.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7486b {

    /* JADX INFO: renamed from: a */
    private String f32563a;

    /* JADX INFO: renamed from: b */
    private String f32564b;

    /* JADX INFO: renamed from: c */
    private String f32565c;

    /* JADX INFO: renamed from: d */
    private String f32566d;

    /* JADX INFO: renamed from: e */
    private String f32567e;

    /* JADX INFO: renamed from: f */
    private long f32568f;

    /* JADX INFO: renamed from: g */
    private long f32569g;

    /* JADX INFO: renamed from: h */
    private boolean f32570h;

    protected C7486b(String str, String str2, String str3, String str4, long j8, long j9, boolean z8, String str5) {
        this.f32563a = str;
        this.f32564b = str2;
        this.f32566d = str3;
        this.f32567e = str4;
        this.f32568f = j8;
        this.f32569g = j9;
        this.f32570h = z8;
        this.f32565c = str5;
    }

    /* JADX INFO: renamed from: a */
    public boolean m35151a() {
        return this.f32570h;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C7486b c7486b = (C7486b) obj;
            if (this.f32568f != c7486b.f32568f || this.f32569g != c7486b.f32569g || this.f32570h != c7486b.f32570h) {
                return false;
            }
            String str = this.f32563a;
            if (str == null ? c7486b.f32563a != null : !str.equals(c7486b.f32563a)) {
                return false;
            }
            String str2 = this.f32564b;
            if (str2 == null ? c7486b.f32564b != null : !str2.equals(c7486b.f32564b)) {
                return false;
            }
            String str3 = this.f32566d;
            if (str3 == null ? c7486b.f32566d != null : !str3.equals(c7486b.f32566d)) {
                return false;
            }
            String str4 = this.f32567e;
            String str5 = c7486b.f32567e;
            if (str4 != null) {
                return str4.equals(str5);
            }
            if (str5 == null) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f32563a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f32564b;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f32566d;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f32567e;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        long j8 = this.f32568f;
        int i8 = (iHashCode4 + ((int) (j8 ^ (j8 >>> 32)))) * 31;
        long j9 = this.f32569g;
        return ((i8 + ((int) (j9 ^ (j9 >>> 32)))) * 31) + (this.f32570h ? 1 : 0);
    }

    public String toString() {
        return "VideoMeta{videoId='" + this.f32563a + "', title='" + this.f32564b + "', author='" + this.f32566d + "', channelId='" + this.f32567e + "', videoLength=" + this.f32568f + ", viewCount=" + this.f32569g + ", isLiveStream=" + this.f32570h + '}';
    }
}
