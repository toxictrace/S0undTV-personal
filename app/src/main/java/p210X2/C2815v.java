package p210X2;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import java.io.File;
import java.io.InputStream;
import p156R2.C2256i;

/* JADX INFO: renamed from: X2.v */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2815v implements InterfaceC2807n {

    /* JADX INFO: renamed from: a */
    private final InterfaceC2807n f11823a;

    /* JADX INFO: renamed from: X2.v$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a implements InterfaceC2808o {
        @Override // p210X2.InterfaceC2808o
        /* JADX INFO: renamed from: c */
        public InterfaceC2807n mo13211c(C2811r c2811r) {
            return new C2815v(c2811r.m13283d(Uri.class, AssetFileDescriptor.class));
        }
    }

    /* JADX INFO: renamed from: X2.v$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class b implements InterfaceC2808o {
        @Override // p210X2.InterfaceC2808o
        /* JADX INFO: renamed from: c */
        public InterfaceC2807n mo13211c(C2811r c2811r) {
            return new C2815v(c2811r.m13283d(Uri.class, ParcelFileDescriptor.class));
        }
    }

    /* JADX INFO: renamed from: X2.v$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class c implements InterfaceC2808o {
        @Override // p210X2.InterfaceC2808o
        /* JADX INFO: renamed from: c */
        public InterfaceC2807n mo13211c(C2811r c2811r) {
            return new C2815v(c2811r.m13283d(Uri.class, InputStream.class));
        }
    }

    public C2815v(InterfaceC2807n interfaceC2807n) {
        this.f11823a = interfaceC2807n;
    }

    /* JADX INFO: renamed from: e */
    private static Uri m13300e(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.charAt(0) == '/') {
            return m13301f(str);
        }
        Uri uri = Uri.parse(str);
        return uri.getScheme() == null ? m13301f(str) : uri;
    }

    /* JADX INFO: renamed from: f */
    private static Uri m13301f(String str) {
        return Uri.fromFile(new File(str));
    }

    @Override // p210X2.InterfaceC2807n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC2807n.a mo13207b(String str, int i8, int i9, C2256i c2256i) {
        Uri uriM13300e = m13300e(str);
        if (uriM13300e == null || !this.f11823a.mo13206a(uriM13300e)) {
            return null;
        }
        return this.f11823a.mo13207b(uriM13300e, i8, i9, c2256i);
    }

    @Override // p210X2.InterfaceC2807n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo13206a(String str) {
        return true;
    }
}
