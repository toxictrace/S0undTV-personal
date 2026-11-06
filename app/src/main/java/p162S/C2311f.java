package p162S;

import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: renamed from: S.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2311f {

    /* JADX INFO: renamed from: a */
    private final c f9681a;

    /* JADX INFO: renamed from: S.f$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private interface c {
        /* JADX INFO: renamed from: a */
        Uri mo10790a();

        /* JADX INFO: renamed from: b */
        void mo10791b();

        /* JADX INFO: renamed from: c */
        Uri mo10792c();

        /* JADX INFO: renamed from: d */
        ClipDescription mo10793d();

        /* JADX INFO: renamed from: e */
        Object mo10794e();
    }

    public C2311f(Uri uri, ClipDescription clipDescription, Uri uri2) {
        if (Build.VERSION.SDK_INT >= 25) {
            this.f9681a = new a(uri, clipDescription, uri2);
        } else {
            this.f9681a = new b(uri, clipDescription, uri2);
        }
    }

    /* JADX INFO: renamed from: f */
    public static C2311f m10784f(Object obj) {
        if (obj != null && Build.VERSION.SDK_INT >= 25) {
            return new C2311f(new a(obj));
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public Uri m10785a() {
        return this.f9681a.mo10790a();
    }

    /* JADX INFO: renamed from: b */
    public ClipDescription m10786b() {
        return this.f9681a.mo10793d();
    }

    /* JADX INFO: renamed from: c */
    public Uri m10787c() {
        return this.f9681a.mo10792c();
    }

    /* JADX INFO: renamed from: d */
    public void m10788d() {
        this.f9681a.mo10791b();
    }

    /* JADX INFO: renamed from: e */
    public Object m10789e() {
        return this.f9681a.mo10794e();
    }

    /* JADX INFO: renamed from: S.f$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a implements c {

        /* JADX INFO: renamed from: a */
        final InputContentInfo f9682a;

        a(Object obj) {
            this.f9682a = (InputContentInfo) obj;
        }

        @Override // p162S.C2311f.c
        /* JADX INFO: renamed from: a */
        public Uri mo10790a() {
            return this.f9682a.getContentUri();
        }

        @Override // p162S.C2311f.c
        /* JADX INFO: renamed from: b */
        public void mo10791b() {
            this.f9682a.requestPermission();
        }

        @Override // p162S.C2311f.c
        /* JADX INFO: renamed from: c */
        public Uri mo10792c() {
            return this.f9682a.getLinkUri();
        }

        @Override // p162S.C2311f.c
        /* JADX INFO: renamed from: d */
        public ClipDescription mo10793d() {
            return this.f9682a.getDescription();
        }

        @Override // p162S.C2311f.c
        /* JADX INFO: renamed from: e */
        public Object mo10794e() {
            return this.f9682a;
        }

        a(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.f9682a = new InputContentInfo(uri, clipDescription, uri2);
        }
    }

    private C2311f(c cVar) {
        this.f9681a = cVar;
    }

    /* JADX INFO: renamed from: S.f$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b implements c {

        /* JADX INFO: renamed from: a */
        private final Uri f9683a;

        /* JADX INFO: renamed from: b */
        private final ClipDescription f9684b;

        /* JADX INFO: renamed from: c */
        private final Uri f9685c;

        b(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.f9683a = uri;
            this.f9684b = clipDescription;
            this.f9685c = uri2;
        }

        @Override // p162S.C2311f.c
        /* JADX INFO: renamed from: a */
        public Uri mo10790a() {
            return this.f9683a;
        }

        @Override // p162S.C2311f.c
        /* JADX INFO: renamed from: c */
        public Uri mo10792c() {
            return this.f9685c;
        }

        @Override // p162S.C2311f.c
        /* JADX INFO: renamed from: d */
        public ClipDescription mo10793d() {
            return this.f9684b;
        }

        @Override // p162S.C2311f.c
        /* JADX INFO: renamed from: e */
        public Object mo10794e() {
            return null;
        }

        @Override // p162S.C2311f.c
        /* JADX INFO: renamed from: b */
        public void mo10791b() {
        }
    }
}
