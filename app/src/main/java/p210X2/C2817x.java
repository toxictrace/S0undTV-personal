package p210X2;

import android.content.ContentResolver;
import android.net.Uri;
import com.bumptech.glide.load.data.C4435a;
import com.bumptech.glide.load.data.C4443i;
import com.bumptech.glide.load.data.C4448n;
import com.bumptech.glide.load.data.InterfaceC4438d;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p156R2.C2256i;
import p357m3.C6626b;

/* JADX INFO: renamed from: X2.x */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2817x implements InterfaceC2807n {

    /* JADX INFO: renamed from: b */
    private static final Set f11827b = Collections.unmodifiableSet(new HashSet(Arrays.asList("file", "content", "android.resource")));

    /* JADX INFO: renamed from: a */
    private final c f11828a;

    /* JADX INFO: renamed from: X2.x$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a implements InterfaceC2808o, c {

        /* JADX INFO: renamed from: a */
        private final ContentResolver f11829a;

        /* JADX INFO: renamed from: b */
        private final boolean f11830b;

        public a(ContentResolver contentResolver, boolean z8) {
            this.f11829a = contentResolver;
            this.f11830b = z8;
        }

        @Override // p210X2.C2817x.c
        /* JADX INFO: renamed from: a */
        public InterfaceC4438d mo13308a(Uri uri) {
            return new C4435a(this.f11829a, uri, this.f11830b);
        }

        @Override // p210X2.InterfaceC2808o
        /* JADX INFO: renamed from: c */
        public InterfaceC2807n mo13211c(C2811r c2811r) {
            return new C2817x(this);
        }
    }

    /* JADX INFO: renamed from: X2.x$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class b implements InterfaceC2808o, c {

        /* JADX INFO: renamed from: a */
        private final ContentResolver f11831a;

        /* JADX INFO: renamed from: b */
        private final boolean f11832b;

        public b(ContentResolver contentResolver, boolean z8) {
            this.f11831a = contentResolver;
            this.f11832b = z8;
        }

        @Override // p210X2.C2817x.c
        /* JADX INFO: renamed from: a */
        public InterfaceC4438d mo13308a(Uri uri) {
            return new C4443i(this.f11831a, uri, this.f11832b);
        }

        @Override // p210X2.InterfaceC2808o
        /* JADX INFO: renamed from: c */
        public InterfaceC2807n mo13211c(C2811r c2811r) {
            return new C2817x(this);
        }
    }

    /* JADX INFO: renamed from: X2.x$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface c {
        /* JADX INFO: renamed from: a */
        InterfaceC4438d mo13308a(Uri uri);
    }

    /* JADX INFO: renamed from: X2.x$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class d implements InterfaceC2808o, c {

        /* JADX INFO: renamed from: a */
        private final ContentResolver f11833a;

        /* JADX INFO: renamed from: b */
        private final boolean f11834b;

        public d(ContentResolver contentResolver, boolean z8) {
            this.f11833a = contentResolver;
            this.f11834b = z8;
        }

        @Override // p210X2.C2817x.c
        /* JADX INFO: renamed from: a */
        public InterfaceC4438d mo13308a(Uri uri) {
            return new C4448n(this.f11833a, uri, this.f11834b);
        }

        @Override // p210X2.InterfaceC2808o
        /* JADX INFO: renamed from: c */
        public InterfaceC2807n mo13211c(C2811r c2811r) {
            return new C2817x(this);
        }
    }

    public C2817x(c cVar) {
        this.f11828a = cVar;
    }

    @Override // p210X2.InterfaceC2807n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC2807n.a mo13207b(Uri uri, int i8, int i9, C2256i c2256i) {
        return new InterfaceC2807n.a(new C6626b(uri), this.f11828a.mo13308a(uri));
    }

    @Override // p210X2.InterfaceC2807n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo13206a(Uri uri) {
        return f11827b.contains(uri.getScheme());
    }
}
