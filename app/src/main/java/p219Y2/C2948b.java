package p219Y2;

import android.content.Context;
import android.net.Uri;
import p156R2.C2256i;
import p165S2.AbstractC2327c;
import p165S2.C2328d;
import p210X2.C2811r;
import p210X2.InterfaceC2807n;
import p210X2.InterfaceC2808o;
import p357m3.C6626b;

/* JADX INFO: renamed from: Y2.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2948b implements InterfaceC2807n {

    /* JADX INFO: renamed from: a */
    private final Context f12385a;

    /* JADX INFO: renamed from: Y2.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a implements InterfaceC2808o {

        /* JADX INFO: renamed from: a */
        private final Context f12386a;

        public a(Context context) {
            this.f12386a = context;
        }

        @Override // p210X2.InterfaceC2808o
        /* JADX INFO: renamed from: c */
        public InterfaceC2807n mo13211c(C2811r c2811r) {
            return new C2948b(this.f12386a);
        }
    }

    public C2948b(Context context) {
        this.f12385a = context.getApplicationContext();
    }

    @Override // p210X2.InterfaceC2807n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC2807n.a mo13207b(Uri uri, int i8, int i9, C2256i c2256i) {
        if (AbstractC2327c.m10848f(i8, i9)) {
            return new InterfaceC2807n.a(new C6626b(uri), C2328d.m10852f(this.f12385a, uri));
        }
        return null;
    }

    @Override // p210X2.InterfaceC2807n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo13206a(Uri uri) {
        return AbstractC2327c.m10844b(uri);
    }
}
