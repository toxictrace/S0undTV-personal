package p135P;

import android.content.ClipData;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.ContentInfo;
import java.util.Objects;
import p126O.AbstractC1770h;

/* JADX INFO: renamed from: P.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1891d {

    /* JADX INFO: renamed from: a */
    private final f f8189a;

    /* JADX INFO: renamed from: P.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final c f8190a;

        public a(ClipData clipData, int i8) {
            if (Build.VERSION.SDK_INT >= 31) {
                this.f8190a = new b(clipData, i8);
            } else {
                this.f8190a = new d(clipData, i8);
            }
        }

        /* JADX INFO: renamed from: a */
        public C1891d m9108a() {
            return this.f8190a.build();
        }

        /* JADX INFO: renamed from: b */
        public a m9109b(Bundle bundle) {
            this.f8190a.setExtras(bundle);
            return this;
        }

        /* JADX INFO: renamed from: c */
        public a m9110c(int i8) {
            this.f8190a.mo9113b(i8);
            return this;
        }

        /* JADX INFO: renamed from: d */
        public a m9111d(Uri uri) {
            this.f8190a.mo9112a(uri);
            return this;
        }
    }

    /* JADX INFO: renamed from: P.d$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b implements c {

        /* JADX INFO: renamed from: a */
        private final ContentInfo.Builder f8191a;

        b(ClipData clipData, int i8) {
            this.f8191a = AbstractC1898g.m9142a(clipData, i8);
        }

        @Override // p135P.C1891d.c
        /* JADX INFO: renamed from: a */
        public void mo9112a(Uri uri) {
            this.f8191a.setLinkUri(uri);
        }

        @Override // p135P.C1891d.c
        /* JADX INFO: renamed from: b */
        public void mo9113b(int i8) {
            this.f8191a.setFlags(i8);
        }

        @Override // p135P.C1891d.c
        public C1891d build() {
            return new C1891d(new e(this.f8191a.build()));
        }

        @Override // p135P.C1891d.c
        public void setExtras(Bundle bundle) {
            this.f8191a.setExtras(bundle);
        }
    }

    /* JADX INFO: renamed from: P.d$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private interface c {
        /* JADX INFO: renamed from: a */
        void mo9112a(Uri uri);

        /* JADX INFO: renamed from: b */
        void mo9113b(int i8);

        C1891d build();

        void setExtras(Bundle bundle);
    }

    /* JADX INFO: renamed from: P.d$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class d implements c {

        /* JADX INFO: renamed from: a */
        ClipData f8192a;

        /* JADX INFO: renamed from: b */
        int f8193b;

        /* JADX INFO: renamed from: c */
        int f8194c;

        /* JADX INFO: renamed from: d */
        Uri f8195d;

        /* JADX INFO: renamed from: e */
        Bundle f8196e;

        d(ClipData clipData, int i8) {
            this.f8192a = clipData;
            this.f8193b = i8;
        }

        @Override // p135P.C1891d.c
        /* JADX INFO: renamed from: a */
        public void mo9112a(Uri uri) {
            this.f8195d = uri;
        }

        @Override // p135P.C1891d.c
        /* JADX INFO: renamed from: b */
        public void mo9113b(int i8) {
            this.f8194c = i8;
        }

        @Override // p135P.C1891d.c
        public C1891d build() {
            return new C1891d(new g(this));
        }

        @Override // p135P.C1891d.c
        public void setExtras(Bundle bundle) {
            this.f8196e = bundle;
        }
    }

    /* JADX INFO: renamed from: P.d$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class e implements f {

        /* JADX INFO: renamed from: a */
        private final ContentInfo f8197a;

        e(ContentInfo contentInfo) {
            this.f8197a = AbstractC1888c.m9099a(AbstractC1770h.m8443g(contentInfo));
        }

        @Override // p135P.C1891d.f
        /* JADX INFO: renamed from: a */
        public int mo9114a() {
            return this.f8197a.getSource();
        }

        @Override // p135P.C1891d.f
        /* JADX INFO: renamed from: b */
        public int mo9115b() {
            return this.f8197a.getFlags();
        }

        @Override // p135P.C1891d.f
        /* JADX INFO: renamed from: c */
        public ClipData mo9116c() {
            return this.f8197a.getClip();
        }

        @Override // p135P.C1891d.f
        /* JADX INFO: renamed from: d */
        public ContentInfo mo9117d() {
            return this.f8197a;
        }

        public String toString() {
            return "ContentInfoCompat{" + this.f8197a + "}";
        }
    }

    /* JADX INFO: renamed from: P.d$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private interface f {
        /* JADX INFO: renamed from: a */
        int mo9114a();

        /* JADX INFO: renamed from: b */
        int mo9115b();

        /* JADX INFO: renamed from: c */
        ClipData mo9116c();

        /* JADX INFO: renamed from: d */
        ContentInfo mo9117d();
    }

    /* JADX INFO: renamed from: P.d$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class g implements f {

        /* JADX INFO: renamed from: a */
        private final ClipData f8198a;

        /* JADX INFO: renamed from: b */
        private final int f8199b;

        /* JADX INFO: renamed from: c */
        private final int f8200c;

        /* JADX INFO: renamed from: d */
        private final Uri f8201d;

        /* JADX INFO: renamed from: e */
        private final Bundle f8202e;

        g(d dVar) {
            this.f8198a = (ClipData) AbstractC1770h.m8443g(dVar.f8192a);
            this.f8199b = AbstractC1770h.m8439c(dVar.f8193b, 0, 5, "source");
            this.f8200c = AbstractC1770h.m8442f(dVar.f8194c, 1);
            this.f8201d = dVar.f8195d;
            this.f8202e = dVar.f8196e;
        }

        @Override // p135P.C1891d.f
        /* JADX INFO: renamed from: a */
        public int mo9114a() {
            return this.f8199b;
        }

        @Override // p135P.C1891d.f
        /* JADX INFO: renamed from: b */
        public int mo9115b() {
            return this.f8200c;
        }

        @Override // p135P.C1891d.f
        /* JADX INFO: renamed from: c */
        public ClipData mo9116c() {
            return this.f8198a;
        }

        @Override // p135P.C1891d.f
        /* JADX INFO: renamed from: d */
        public ContentInfo mo9117d() {
            return null;
        }

        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("ContentInfoCompat{clip=");
            sb.append(this.f8198a.getDescription());
            sb.append(", source=");
            sb.append(C1891d.m9102e(this.f8199b));
            sb.append(", flags=");
            sb.append(C1891d.m9101a(this.f8200c));
            if (this.f8201d == null) {
                str = "";
            } else {
                str = ", hasLinkUri(" + this.f8201d.toString().length() + ")";
            }
            sb.append(str);
            sb.append(this.f8202e != null ? ", hasExtras" : "");
            sb.append("}");
            return sb.toString();
        }
    }

    C1891d(f fVar) {
        this.f8189a = fVar;
    }

    /* JADX INFO: renamed from: a */
    static String m9101a(int i8) {
        return (i8 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i8);
    }

    /* JADX INFO: renamed from: e */
    static String m9102e(int i8) {
        if (i8 == 0) {
            return "SOURCE_APP";
        }
        if (i8 == 1) {
            return "SOURCE_CLIPBOARD";
        }
        if (i8 == 2) {
            return "SOURCE_INPUT_METHOD";
        }
        if (i8 == 3) {
            return "SOURCE_DRAG_AND_DROP";
        }
        if (i8 != 4) {
            return i8 != 5 ? String.valueOf(i8) : "SOURCE_PROCESS_TEXT";
        }
        return "SOURCE_AUTOFILL";
    }

    /* JADX INFO: renamed from: g */
    public static C1891d m9103g(ContentInfo contentInfo) {
        return new C1891d(new e(contentInfo));
    }

    /* JADX INFO: renamed from: b */
    public ClipData m9104b() {
        return this.f8189a.mo9116c();
    }

    /* JADX INFO: renamed from: c */
    public int m9105c() {
        return this.f8189a.mo9115b();
    }

    /* JADX INFO: renamed from: d */
    public int m9106d() {
        return this.f8189a.mo9114a();
    }

    /* JADX INFO: renamed from: f */
    public ContentInfo m9107f() {
        ContentInfo contentInfoMo9117d = this.f8189a.mo9117d();
        Objects.requireNonNull(contentInfoMo9117d);
        return AbstractC1888c.m9099a(contentInfoMo9117d);
    }

    public String toString() {
        return this.f8189a.toString();
    }
}
