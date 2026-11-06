package p320i2;

import android.net.NetworkRequest;
import android.net.Uri;
import android.os.Build;
import java.util.Set;
import p169S6.AbstractC2351M;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p411s2.C7228x;

/* JADX INFO: renamed from: i2.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6322d {

    /* JADX INFO: renamed from: j */
    public static final a f28125j = new a(null);

    /* JADX INFO: renamed from: k */
    public static final C6322d f28126k = new C6322d(null, false, false, false, 15, null);

    /* JADX INFO: renamed from: a */
    private final EnumC6341w f28127a;

    /* JADX INFO: renamed from: b */
    private final C7228x f28128b;

    /* JADX INFO: renamed from: c */
    private final boolean f28129c;

    /* JADX INFO: renamed from: d */
    private final boolean f28130d;

    /* JADX INFO: renamed from: e */
    private final boolean f28131e;

    /* JADX INFO: renamed from: f */
    private final boolean f28132f;

    /* JADX INFO: renamed from: g */
    private final long f28133g;

    /* JADX INFO: renamed from: h */
    private final long f28134h;

    /* JADX INFO: renamed from: i */
    private final Set f28135i;

    /* JADX INFO: renamed from: i2.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: i2.d$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private final Uri f28136a;

        /* JADX INFO: renamed from: b */
        private final boolean f28137b;

        public b(Uri uri, boolean z8) {
            AbstractC6232n.m31003e(uri, "uri");
            this.f28136a = uri;
            this.f28137b = z8;
        }

        /* JADX INFO: renamed from: a */
        public final Uri m31289a() {
            return this.f28136a;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m31290b() {
            return this.f28137b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!AbstractC6232n.m30999a(b.class, obj != null ? obj.getClass() : null)) {
                return false;
            }
            AbstractC6232n.m31001c(obj, "null cannot be cast to non-null type androidx.work.Constraints.ContentUriTrigger");
            b bVar = (b) obj;
            return AbstractC6232n.m30999a(this.f28136a, bVar.f28136a) && this.f28137b == bVar.f28137b;
        }

        public int hashCode() {
            return (this.f28136a.hashCode() * 31) + AbstractC6323e.m31291a(this.f28137b);
        }
    }

    public /* synthetic */ C6322d(EnumC6341w enumC6341w, boolean z8, boolean z9, boolean z10, int i8, AbstractC6226h abstractC6226h) {
        this((i8 & 1) != 0 ? EnumC6341w.NOT_REQUIRED : enumC6341w, (i8 & 2) != 0 ? false : z8, (i8 & 4) != 0 ? false : z9, (i8 & 8) != 0 ? false : z10);
    }

    /* JADX INFO: renamed from: a */
    public final long m31278a() {
        return this.f28134h;
    }

    /* JADX INFO: renamed from: b */
    public final long m31279b() {
        return this.f28133g;
    }

    /* JADX INFO: renamed from: c */
    public final Set m31280c() {
        return this.f28135i;
    }

    /* JADX INFO: renamed from: d */
    public final NetworkRequest m31281d() {
        return this.f28128b.m34020b();
    }

    /* JADX INFO: renamed from: e */
    public final C7228x m31282e() {
        return this.f28128b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !AbstractC6232n.m30999a(C6322d.class, obj.getClass())) {
            return false;
        }
        C6322d c6322d = (C6322d) obj;
        if (this.f28129c == c6322d.f28129c && this.f28130d == c6322d.f28130d && this.f28131e == c6322d.f28131e && this.f28132f == c6322d.f28132f && this.f28133g == c6322d.f28133g && this.f28134h == c6322d.f28134h && AbstractC6232n.m30999a(m31281d(), c6322d.m31281d()) && this.f28127a == c6322d.f28127a) {
            return AbstractC6232n.m30999a(this.f28135i, c6322d.f28135i);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final EnumC6341w m31283f() {
        return this.f28127a;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m31284g() {
        return Build.VERSION.SDK_INT < 24 || !this.f28135i.isEmpty();
    }

    /* JADX INFO: renamed from: h */
    public final boolean m31285h() {
        return this.f28131e;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.f28127a.hashCode() * 31) + (this.f28129c ? 1 : 0)) * 31) + (this.f28130d ? 1 : 0)) * 31) + (this.f28131e ? 1 : 0)) * 31) + (this.f28132f ? 1 : 0)) * 31;
        long j8 = this.f28133g;
        int i8 = (iHashCode + ((int) (j8 ^ (j8 >>> 32)))) * 31;
        long j9 = this.f28134h;
        int iHashCode2 = (((i8 + ((int) (j9 ^ (j9 >>> 32)))) * 31) + this.f28135i.hashCode()) * 31;
        NetworkRequest networkRequestM31281d = m31281d();
        return iHashCode2 + (networkRequestM31281d != null ? networkRequestM31281d.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i */
    public final boolean m31286i() {
        return this.f28129c;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m31287j() {
        return this.f28130d;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m31288k() {
        return this.f28132f;
    }

    public String toString() {
        return "Constraints{requiredNetworkType=" + this.f28127a + ", requiresCharging=" + this.f28129c + ", requiresDeviceIdle=" + this.f28130d + ", requiresBatteryNotLow=" + this.f28131e + ", requiresStorageNotLow=" + this.f28132f + ", contentTriggerUpdateDelayMillis=" + this.f28133g + ", contentTriggerMaxDelayMillis=" + this.f28134h + ", contentUriTriggers=" + this.f28135i + ", }";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C6322d(EnumC6341w enumC6341w, boolean z8, boolean z9, boolean z10) {
        this(enumC6341w, z8, false, z9, z10);
        AbstractC6232n.m31003e(enumC6341w, "requiredNetworkType");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C6322d(EnumC6341w enumC6341w, boolean z8, boolean z9, boolean z10, boolean z11) {
        this(enumC6341w, z8, z9, z10, z11, -1L, 0L, null, 192, null);
        AbstractC6232n.m31003e(enumC6341w, "requiredNetworkType");
    }

    public /* synthetic */ C6322d(EnumC6341w enumC6341w, boolean z8, boolean z9, boolean z10, boolean z11, long j8, long j9, Set set, int i8, AbstractC6226h abstractC6226h) {
        this((i8 & 1) != 0 ? EnumC6341w.NOT_REQUIRED : enumC6341w, (i8 & 2) != 0 ? false : z8, (i8 & 4) != 0 ? false : z9, (i8 & 8) != 0 ? false : z10, (i8 & 16) != 0 ? false : z11, (i8 & 32) != 0 ? -1L : j8, (i8 & 64) != 0 ? -1L : j9, (i8 & 128) != 0 ? AbstractC2351M.m10940d() : set);
    }

    public C6322d(EnumC6341w enumC6341w, boolean z8, boolean z9, boolean z10, boolean z11, long j8, long j9, Set set) {
        AbstractC6232n.m31003e(enumC6341w, "requiredNetworkType");
        AbstractC6232n.m31003e(set, "contentUriTriggers");
        this.f28128b = new C7228x(null, 1, null);
        this.f28127a = enumC6341w;
        this.f28129c = z8;
        this.f28130d = z9;
        this.f28131e = z10;
        this.f28132f = z11;
        this.f28133g = j8;
        this.f28134h = j9;
        this.f28135i = set;
    }

    public C6322d(C7228x c7228x, EnumC6341w enumC6341w, boolean z8, boolean z9, boolean z10, boolean z11, long j8, long j9, Set set) {
        AbstractC6232n.m31003e(c7228x, "requiredNetworkRequestCompat");
        AbstractC6232n.m31003e(enumC6341w, "requiredNetworkType");
        AbstractC6232n.m31003e(set, "contentUriTriggers");
        this.f28128b = c7228x;
        this.f28127a = enumC6341w;
        this.f28129c = z8;
        this.f28130d = z9;
        this.f28131e = z10;
        this.f28132f = z11;
        this.f28133g = j8;
        this.f28134h = j9;
        this.f28135i = set;
    }

    public C6322d(C6322d c6322d) {
        AbstractC6232n.m31003e(c6322d, "other");
        this.f28129c = c6322d.f28129c;
        this.f28130d = c6322d.f28130d;
        this.f28128b = c6322d.f28128b;
        this.f28127a = c6322d.f28127a;
        this.f28131e = c6322d.f28131e;
        this.f28132f = c6322d.f28132f;
        this.f28135i = c6322d.f28135i;
        this.f28133g = c6322d.f28133g;
        this.f28134h = c6322d.f28134h;
    }
}
