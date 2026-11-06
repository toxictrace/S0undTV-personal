package p210X2;

import android.content.res.AssetManager;
import android.net.Uri;
import com.bumptech.glide.load.data.C4442h;
import com.bumptech.glide.load.data.C4447m;
import com.bumptech.glide.load.data.InterfaceC4438d;
import p156R2.C2256i;
import p357m3.C6626b;

/* JADX INFO: renamed from: X2.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2794a implements InterfaceC2807n {

    /* JADX INFO: renamed from: c */
    private static final int f11728c = 22;

    /* JADX INFO: renamed from: a */
    private final AssetManager f11729a;

    /* JADX INFO: renamed from: b */
    private final a f11730b;

    /* JADX INFO: renamed from: X2.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface a {
        /* JADX INFO: renamed from: a */
        InterfaceC4438d mo13210a(AssetManager assetManager, String str);
    }

    /* JADX INFO: renamed from: X2.a$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class b implements InterfaceC2808o, a {

        /* JADX INFO: renamed from: a */
        private final AssetManager f11731a;

        public b(AssetManager assetManager) {
            this.f11731a = assetManager;
        }

        @Override // p210X2.C2794a.a
        /* JADX INFO: renamed from: a */
        public InterfaceC4438d mo13210a(AssetManager assetManager, String str) {
            return new C4442h(assetManager, str);
        }

        @Override // p210X2.InterfaceC2808o
        /* JADX INFO: renamed from: c */
        public InterfaceC2807n mo13211c(C2811r c2811r) {
            return new C2794a(this.f11731a, this);
        }
    }

    /* JADX INFO: renamed from: X2.a$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class c implements InterfaceC2808o, a {

        /* JADX INFO: renamed from: a */
        private final AssetManager f11732a;

        public c(AssetManager assetManager) {
            this.f11732a = assetManager;
        }

        @Override // p210X2.C2794a.a
        /* JADX INFO: renamed from: a */
        public InterfaceC4438d mo13210a(AssetManager assetManager, String str) {
            return new C4447m(assetManager, str);
        }

        @Override // p210X2.InterfaceC2808o
        /* JADX INFO: renamed from: c */
        public InterfaceC2807n mo13211c(C2811r c2811r) {
            return new C2794a(this.f11732a, this);
        }
    }

    public C2794a(AssetManager assetManager, a aVar) {
        this.f11729a = assetManager;
        this.f11730b = aVar;
    }

    @Override // p210X2.InterfaceC2807n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC2807n.a mo13207b(Uri uri, int i8, int i9, C2256i c2256i) {
        return new InterfaceC2807n.a(new C6626b(uri), this.f11730b.mo13210a(this.f11729a, uri.toString().substring(f11728c)));
    }

    @Override // p210X2.InterfaceC2807n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo13206a(Uri uri) {
        return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && "android_asset".equals(uri.getPathSegments().get(0));
    }
}
