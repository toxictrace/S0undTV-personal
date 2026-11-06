package p219Y2;

import com.bumptech.glide.load.data.C4444j;
import p156R2.C2255h;
import p156R2.C2256i;
import p210X2.C2801h;
import p210X2.C2806m;
import p210X2.C2811r;
import p210X2.InterfaceC2807n;
import p210X2.InterfaceC2808o;

/* JADX INFO: renamed from: Y2.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2947a implements InterfaceC2807n {

    /* JADX INFO: renamed from: b */
    public static final C2255h f12382b = C2255h.m10635f("com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout", 2500);

    /* JADX INFO: renamed from: a */
    private final C2806m f12383a;

    /* JADX INFO: renamed from: Y2.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a implements InterfaceC2808o {

        /* JADX INFO: renamed from: a */
        private final C2806m f12384a = new C2806m(500);

        @Override // p210X2.InterfaceC2808o
        /* JADX INFO: renamed from: c */
        public InterfaceC2807n mo13211c(C2811r c2811r) {
            return new C2947a(this.f12384a);
        }
    }

    public C2947a(C2806m c2806m) {
        this.f12383a = c2806m;
    }

    @Override // p210X2.InterfaceC2807n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC2807n.a mo13207b(C2801h c2801h, int i8, int i9, C2256i c2256i) {
        C2806m c2806m = this.f12383a;
        if (c2806m != null) {
            C2801h c2801h2 = (C2801h) c2806m.m13263a(c2801h, 0, 0);
            if (c2801h2 == null) {
                this.f12383a.m13264b(c2801h, 0, 0, c2801h);
            } else {
                c2801h = c2801h2;
            }
        }
        return new InterfaceC2807n.a(c2801h, new C4444j(c2801h, ((Integer) c2256i.m10640c(f12382b)).intValue()));
    }

    @Override // p210X2.InterfaceC2807n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo13206a(C2801h c2801h) {
        return true;
    }
}
