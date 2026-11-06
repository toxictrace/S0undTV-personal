package p210X2;

import com.bumptech.glide.EnumC4429j;
import com.bumptech.glide.load.data.InterfaceC4438d;
import p156R2.C2256i;
import p156R2.EnumC2248a;
import p357m3.C6626b;

/* JADX INFO: renamed from: X2.w */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2816w implements InterfaceC2807n {

    /* JADX INFO: renamed from: a */
    private static final C2816w f11824a = new C2816w();

    /* JADX INFO: renamed from: X2.w$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a implements InterfaceC2808o {

        /* JADX INFO: renamed from: a */
        private static final a f11825a = new a();

        /* JADX INFO: renamed from: a */
        public static a m13305a() {
            return f11825a;
        }

        @Override // p210X2.InterfaceC2808o
        /* JADX INFO: renamed from: c */
        public InterfaceC2807n mo13211c(C2811r c2811r) {
            return C2816w.m13304c();
        }
    }

    /* JADX INFO: renamed from: c */
    public static C2816w m13304c() {
        return f11824a;
    }

    @Override // p210X2.InterfaceC2807n
    /* JADX INFO: renamed from: a */
    public boolean mo13206a(Object obj) {
        return true;
    }

    @Override // p210X2.InterfaceC2807n
    /* JADX INFO: renamed from: b */
    public InterfaceC2807n.a mo13207b(Object obj, int i8, int i9, C2256i c2256i) {
        return new InterfaceC2807n.a(new C6626b(obj), new b(obj));
    }

    /* JADX INFO: renamed from: X2.w$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class b implements InterfaceC4438d {

        /* JADX INFO: renamed from: n */
        private final Object f11826n;

        b(Object obj) {
            this.f11826n = obj;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4438d
        /* JADX INFO: renamed from: a */
        public Class mo10855a() {
            return this.f11826n.getClass();
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4438d
        /* JADX INFO: renamed from: d */
        public EnumC2248a mo10857d() {
            return EnumC2248a.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4438d
        /* JADX INFO: renamed from: e */
        public void mo10858e(EnumC4429j enumC4429j, InterfaceC4438d.a aVar) {
            aVar.mo11393f(this.f11826n);
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4438d
        /* JADX INFO: renamed from: b */
        public void mo10856b() {
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4438d
        public void cancel() {
        }
    }
}
