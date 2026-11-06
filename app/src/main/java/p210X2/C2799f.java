package p210X2;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.EnumC4429j;
import com.bumptech.glide.load.data.InterfaceC4438d;
import java.io.IOException;
import java.io.InputStream;
import p156R2.C2256i;
import p156R2.EnumC2248a;
import p260c3.AbstractC4337i;
import p260c3.C4340l;
import p357m3.C6626b;

/* JADX INFO: renamed from: X2.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2799f implements InterfaceC2807n {

    /* JADX INFO: renamed from: a */
    private final Context f11745a;

    /* JADX INFO: renamed from: b */
    private final e f11746b;

    /* JADX INFO: renamed from: X2.f$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a implements InterfaceC2808o, e {

        /* JADX INFO: renamed from: a */
        private final Context f11747a;

        a(Context context) {
            this.f11747a = context;
        }

        @Override // p210X2.C2799f.e
        /* JADX INFO: renamed from: a */
        public Class mo13231a() {
            return AssetFileDescriptor.class;
        }

        @Override // p210X2.InterfaceC2808o
        /* JADX INFO: renamed from: c */
        public InterfaceC2807n mo13211c(C2811r c2811r) {
            return new C2799f(this.f11747a, this);
        }

        @Override // p210X2.C2799f.e
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo13232b(AssetFileDescriptor assetFileDescriptor) throws IOException {
            assetFileDescriptor.close();
        }

        @Override // p210X2.C2799f.e
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public AssetFileDescriptor mo13233d(Resources.Theme theme, Resources resources, int i8) {
            return resources.openRawResourceFd(i8);
        }
    }

    /* JADX INFO: renamed from: X2.f$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class c implements InterfaceC2808o, e {

        /* JADX INFO: renamed from: a */
        private final Context f11749a;

        c(Context context) {
            this.f11749a = context;
        }

        @Override // p210X2.C2799f.e
        /* JADX INFO: renamed from: a */
        public Class mo13231a() {
            return InputStream.class;
        }

        @Override // p210X2.InterfaceC2808o
        /* JADX INFO: renamed from: c */
        public InterfaceC2807n mo13211c(C2811r c2811r) {
            return new C2799f(this.f11749a, this);
        }

        @Override // p210X2.C2799f.e
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo13232b(InputStream inputStream) throws IOException {
            inputStream.close();
        }

        @Override // p210X2.C2799f.e
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public InputStream mo13233d(Resources.Theme theme, Resources resources, int i8) {
            return resources.openRawResource(i8);
        }
    }

    /* JADX INFO: renamed from: X2.f$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private interface e {
        /* JADX INFO: renamed from: a */
        Class mo13231a();

        /* JADX INFO: renamed from: b */
        void mo13232b(Object obj);

        /* JADX INFO: renamed from: d */
        Object mo13233d(Resources.Theme theme, Resources resources, int i8);
    }

    C2799f(Context context, e eVar) {
        this.f11745a = context.getApplicationContext();
        this.f11746b = eVar;
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC2808o m13226c(Context context) {
        return new a(context);
    }

    /* JADX INFO: renamed from: e */
    public static InterfaceC2808o m13227e(Context context) {
        return new b(context);
    }

    /* JADX INFO: renamed from: g */
    public static InterfaceC2808o m13228g(Context context) {
        return new c(context);
    }

    @Override // p210X2.InterfaceC2807n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public InterfaceC2807n.a mo13207b(Integer num, int i8, int i9, C2256i c2256i) {
        Resources.Theme theme = (Resources.Theme) c2256i.m10640c(C4340l.f20233b);
        return new InterfaceC2807n.a(new C6626b(num), new d(theme, theme != null ? theme.getResources() : this.f11745a.getResources(), this.f11746b, num.intValue()));
    }

    @Override // p210X2.InterfaceC2807n
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean mo13206a(Integer num) {
        return true;
    }

    /* JADX INFO: renamed from: X2.f$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class d implements InterfaceC4438d {

        /* JADX INFO: renamed from: n */
        private final Resources.Theme f11750n;

        /* JADX INFO: renamed from: o */
        private final Resources f11751o;

        /* JADX INFO: renamed from: p */
        private final e f11752p;

        /* JADX INFO: renamed from: q */
        private final int f11753q;

        /* JADX INFO: renamed from: r */
        private Object f11754r;

        d(Resources.Theme theme, Resources resources, e eVar, int i8) {
            this.f11750n = theme;
            this.f11751o = resources;
            this.f11752p = eVar;
            this.f11753q = i8;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4438d
        /* JADX INFO: renamed from: a */
        public Class mo10855a() {
            return this.f11752p.mo13231a();
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4438d
        /* JADX INFO: renamed from: b */
        public void mo10856b() {
            Object obj = this.f11754r;
            if (obj != null) {
                try {
                    this.f11752p.mo13232b(obj);
                } catch (IOException unused) {
                }
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4438d
        /* JADX INFO: renamed from: d */
        public EnumC2248a mo10857d() {
            return EnumC2248a.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4438d
        /* JADX INFO: renamed from: e */
        public void mo10858e(EnumC4429j enumC4429j, InterfaceC4438d.a aVar) {
            try {
                Object objMo13233d = this.f11752p.mo13233d(this.f11750n, this.f11751o, this.f11753q);
                this.f11754r = objMo13233d;
                aVar.mo11393f(objMo13233d);
            } catch (Resources.NotFoundException e9) {
                aVar.mo11392c(e9);
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4438d
        public void cancel() {
        }
    }

    /* JADX INFO: renamed from: X2.f$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b implements InterfaceC2808o, e {

        /* JADX INFO: renamed from: a */
        private final Context f11748a;

        b(Context context) {
            this.f11748a = context;
        }

        @Override // p210X2.C2799f.e
        /* JADX INFO: renamed from: a */
        public Class mo13231a() {
            return Drawable.class;
        }

        @Override // p210X2.InterfaceC2808o
        /* JADX INFO: renamed from: c */
        public InterfaceC2807n mo13211c(C2811r c2811r) {
            return new C2799f(this.f11748a, this);
        }

        @Override // p210X2.C2799f.e
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Drawable mo13233d(Resources.Theme theme, Resources resources, int i8) {
            return AbstractC4337i.m22756a(this.f11748a, i8, theme);
        }

        @Override // p210X2.C2799f.e
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo13232b(Drawable drawable) {
        }
    }
}
