package p210X2;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.util.Log;
import java.io.InputStream;
import java.util.List;
import p156R2.C2256i;

/* JADX INFO: renamed from: X2.t */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2813t implements InterfaceC2807n {

    /* JADX INFO: renamed from: a */
    private final Context f11818a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC2807n f11819b;

    /* JADX INFO: renamed from: X2.t$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a implements InterfaceC2808o {

        /* JADX INFO: renamed from: a */
        private final Context f11820a;

        a(Context context) {
            this.f11820a = context;
        }

        @Override // p210X2.InterfaceC2808o
        /* JADX INFO: renamed from: c */
        public InterfaceC2807n mo13211c(C2811r c2811r) {
            return new C2813t(this.f11820a, c2811r.m13283d(Integer.class, AssetFileDescriptor.class));
        }
    }

    /* JADX INFO: renamed from: X2.t$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b implements InterfaceC2808o {

        /* JADX INFO: renamed from: a */
        private final Context f11821a;

        b(Context context) {
            this.f11821a = context;
        }

        @Override // p210X2.InterfaceC2808o
        /* JADX INFO: renamed from: c */
        public InterfaceC2807n mo13211c(C2811r c2811r) {
            return new C2813t(this.f11821a, c2811r.m13283d(Integer.class, InputStream.class));
        }
    }

    C2813t(Context context, InterfaceC2807n interfaceC2807n) {
        this.f11818a = context.getApplicationContext();
        this.f11819b = interfaceC2807n;
    }

    /* JADX INFO: renamed from: e */
    public static InterfaceC2808o m13293e(Context context) {
        return new a(context);
    }

    /* JADX INFO: renamed from: f */
    public static InterfaceC2808o m13294f(Context context) {
        return new b(context);
    }

    /* JADX INFO: renamed from: g */
    private InterfaceC2807n.a m13295g(Uri uri, int i8, int i9, C2256i c2256i) {
        try {
            int i10 = Integer.parseInt(uri.getPathSegments().get(0));
            if (i10 != 0) {
                return this.f11819b.mo13207b(Integer.valueOf(i10), i8, i9, c2256i);
            }
            if (Log.isLoggable("ResourceUriLoader", 5)) {
                Log.w("ResourceUriLoader", "Failed to parse a valid non-0 resource id from: " + uri);
            }
            return null;
        } catch (NumberFormatException e9) {
            if (Log.isLoggable("ResourceUriLoader", 5)) {
                Log.w("ResourceUriLoader", "Failed to parse resource id from: " + uri, e9);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: h */
    private InterfaceC2807n.a m13296h(Uri uri, int i8, int i9, C2256i c2256i) {
        List<String> pathSegments = uri.getPathSegments();
        int identifier = this.f11818a.getResources().getIdentifier(pathSegments.get(1), pathSegments.get(0), this.f11818a.getPackageName());
        if (identifier != 0) {
            return this.f11819b.mo13207b(Integer.valueOf(identifier), i8, i9, c2256i);
        }
        if (!Log.isLoggable("ResourceUriLoader", 5)) {
            return null;
        }
        Log.w("ResourceUriLoader", "Failed to find resource id for: " + uri);
        return null;
    }

    @Override // p210X2.InterfaceC2807n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC2807n.a mo13207b(Uri uri, int i8, int i9, C2256i c2256i) {
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 1) {
            return m13295g(uri, i8, i9, c2256i);
        }
        if (pathSegments.size() == 2) {
            return m13296h(uri, i8, i9, c2256i);
        }
        if (!Log.isLoggable("ResourceUriLoader", 5)) {
            return null;
        }
        Log.w("ResourceUriLoader", "Failed to parse resource uri: " + uri);
        return null;
    }

    @Override // p210X2.InterfaceC2807n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo13206a(Uri uri) {
        return "android.resource".equals(uri.getScheme()) && this.f11818a.getPackageName().equals(uri.getAuthority());
    }
}
