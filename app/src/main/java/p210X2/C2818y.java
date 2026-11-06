package p210X2;

import android.net.Uri;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p156R2.C2256i;

/* JADX INFO: renamed from: X2.y */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2818y implements InterfaceC2807n {

    /* JADX INFO: renamed from: b */
    private static final Set f11835b = Collections.unmodifiableSet(new HashSet(Arrays.asList("http", "https")));

    /* JADX INFO: renamed from: a */
    private final InterfaceC2807n f11836a;

    /* JADX INFO: renamed from: X2.y$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a implements InterfaceC2808o {
        @Override // p210X2.InterfaceC2808o
        /* JADX INFO: renamed from: c */
        public InterfaceC2807n mo13211c(C2811r c2811r) {
            return new C2818y(c2811r.m13283d(C2801h.class, InputStream.class));
        }
    }

    public C2818y(InterfaceC2807n interfaceC2807n) {
        this.f11836a = interfaceC2807n;
    }

    @Override // p210X2.InterfaceC2807n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC2807n.a mo13207b(Uri uri, int i8, int i9, C2256i c2256i) {
        return this.f11836a.mo13207b(new C2801h(uri.toString()), i8, i9, c2256i);
    }

    @Override // p210X2.InterfaceC2807n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo13206a(Uri uri) {
        return f11835b.contains(uri.getScheme());
    }
}
