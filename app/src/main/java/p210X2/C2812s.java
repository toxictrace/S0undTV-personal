package p210X2;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.util.Log;
import java.io.InputStream;
import p156R2.C2256i;

/* JADX INFO: renamed from: X2.s */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2812s implements InterfaceC2807n {

    /* JADX INFO: renamed from: a */
    private final InterfaceC2807n f11813a;

    /* JADX INFO: renamed from: b */
    private final Resources f11814b;

    /* JADX INFO: renamed from: X2.s$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a implements InterfaceC2808o {

        /* JADX INFO: renamed from: a */
        private final Resources f11815a;

        public a(Resources resources) {
            this.f11815a = resources;
        }

        @Override // p210X2.InterfaceC2808o
        /* JADX INFO: renamed from: c */
        public InterfaceC2807n mo13211c(C2811r c2811r) {
            return new C2812s(this.f11815a, c2811r.m13283d(Uri.class, AssetFileDescriptor.class));
        }
    }

    /* JADX INFO: renamed from: X2.s$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class b implements InterfaceC2808o {

        /* JADX INFO: renamed from: a */
        private final Resources f11816a;

        public b(Resources resources) {
            this.f11816a = resources;
        }

        @Override // p210X2.InterfaceC2808o
        /* JADX INFO: renamed from: c */
        public InterfaceC2807n mo13211c(C2811r c2811r) {
            return new C2812s(this.f11816a, c2811r.m13283d(Uri.class, InputStream.class));
        }
    }

    /* JADX INFO: renamed from: X2.s$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class c implements InterfaceC2808o {

        /* JADX INFO: renamed from: a */
        private final Resources f11817a;

        public c(Resources resources) {
            this.f11817a = resources;
        }

        @Override // p210X2.InterfaceC2808o
        /* JADX INFO: renamed from: c */
        public InterfaceC2807n mo13211c(C2811r c2811r) {
            return new C2812s(this.f11817a, C2816w.m13304c());
        }
    }

    public C2812s(Resources resources, InterfaceC2807n interfaceC2807n) {
        this.f11814b = resources;
        this.f11813a = interfaceC2807n;
    }

    /* JADX INFO: renamed from: d */
    private Uri m13290d(Integer num) {
        try {
            return Uri.parse("android.resource://" + this.f11814b.getResourcePackageName(num.intValue()) + '/' + num);
        } catch (Resources.NotFoundException e9) {
            if (!Log.isLoggable("ResourceLoader", 5)) {
                return null;
            }
            Log.w("ResourceLoader", "Received invalid resource id: " + num, e9);
            return null;
        }
    }

    @Override // p210X2.InterfaceC2807n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC2807n.a mo13207b(Integer num, int i8, int i9, C2256i c2256i) {
        Uri uriM13290d = m13290d(num);
        if (uriM13290d == null) {
            return null;
        }
        return this.f11813a.mo13207b(uriM13290d, i8, i9, c2256i);
    }

    @Override // p210X2.InterfaceC2807n
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public boolean mo13206a(Integer num) {
        return true;
    }
}
