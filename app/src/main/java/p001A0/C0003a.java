package p001A0;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Objects;
import p010B0.AbstractC0144e0;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: A0.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0003a {

    /* JADX INFO: renamed from: a */
    public final CharSequence f39a;

    /* JADX INFO: renamed from: b */
    public final Layout.Alignment f40b;

    /* JADX INFO: renamed from: c */
    public final Layout.Alignment f41c;

    /* JADX INFO: renamed from: d */
    public final Bitmap f42d;

    /* JADX INFO: renamed from: e */
    public final float f43e;

    /* JADX INFO: renamed from: f */
    public final int f44f;

    /* JADX INFO: renamed from: g */
    public final int f45g;

    /* JADX INFO: renamed from: h */
    public final float f46h;

    /* JADX INFO: renamed from: i */
    public final int f47i;

    /* JADX INFO: renamed from: j */
    public final float f48j;

    /* JADX INFO: renamed from: k */
    public final float f49k;

    /* JADX INFO: renamed from: l */
    public final boolean f50l;

    /* JADX INFO: renamed from: m */
    public final int f51m;

    /* JADX INFO: renamed from: n */
    public final int f52n;

    /* JADX INFO: renamed from: o */
    public final float f53o;

    /* JADX INFO: renamed from: p */
    public final int f54p;

    /* JADX INFO: renamed from: q */
    public final float f55q;

    /* JADX INFO: renamed from: r */
    public final int f56r;

    /* JADX INFO: renamed from: s */
    public static final C0003a f31s = new b().m18o("").m4a();

    /* JADX INFO: renamed from: t */
    private static final String f32t = AbstractC0144e0.m337I0(0);

    /* JADX INFO: renamed from: u */
    private static final String f33u = AbstractC0144e0.m337I0(17);

    /* JADX INFO: renamed from: v */
    private static final String f34v = AbstractC0144e0.m337I0(1);

    /* JADX INFO: renamed from: w */
    private static final String f35w = AbstractC0144e0.m337I0(2);

    /* JADX INFO: renamed from: x */
    private static final String f36x = AbstractC0144e0.m337I0(3);

    /* JADX INFO: renamed from: y */
    private static final String f37y = AbstractC0144e0.m337I0(18);

    /* JADX INFO: renamed from: z */
    private static final String f38z = AbstractC0144e0.m337I0(4);

    /* JADX INFO: renamed from: A */
    private static final String f18A = AbstractC0144e0.m337I0(5);

    /* JADX INFO: renamed from: B */
    private static final String f19B = AbstractC0144e0.m337I0(6);

    /* JADX INFO: renamed from: C */
    private static final String f20C = AbstractC0144e0.m337I0(7);

    /* JADX INFO: renamed from: D */
    private static final String f21D = AbstractC0144e0.m337I0(8);

    /* JADX INFO: renamed from: E */
    private static final String f22E = AbstractC0144e0.m337I0(9);

    /* JADX INFO: renamed from: F */
    private static final String f23F = AbstractC0144e0.m337I0(10);

    /* JADX INFO: renamed from: G */
    private static final String f24G = AbstractC0144e0.m337I0(11);

    /* JADX INFO: renamed from: H */
    private static final String f25H = AbstractC0144e0.m337I0(12);

    /* JADX INFO: renamed from: I */
    private static final String f26I = AbstractC0144e0.m337I0(13);

    /* JADX INFO: renamed from: J */
    private static final String f27J = AbstractC0144e0.m337I0(14);

    /* JADX INFO: renamed from: K */
    private static final String f28K = AbstractC0144e0.m337I0(15);

    /* JADX INFO: renamed from: L */
    private static final String f29L = AbstractC0144e0.m337I0(16);

    /* JADX INFO: renamed from: M */
    private static final String f30M = AbstractC0144e0.m337I0(19);

    /* JADX INFO: renamed from: A0.a$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private CharSequence f57a;

        /* JADX INFO: renamed from: b */
        private Bitmap f58b;

        /* JADX INFO: renamed from: c */
        private Layout.Alignment f59c;

        /* JADX INFO: renamed from: d */
        private Layout.Alignment f60d;

        /* JADX INFO: renamed from: e */
        private float f61e;

        /* JADX INFO: renamed from: f */
        private int f62f;

        /* JADX INFO: renamed from: g */
        private int f63g;

        /* JADX INFO: renamed from: h */
        private float f64h;

        /* JADX INFO: renamed from: i */
        private int f65i;

        /* JADX INFO: renamed from: j */
        private int f66j;

        /* JADX INFO: renamed from: k */
        private float f67k;

        /* JADX INFO: renamed from: l */
        private float f68l;

        /* JADX INFO: renamed from: m */
        private float f69m;

        /* JADX INFO: renamed from: n */
        private boolean f70n;

        /* JADX INFO: renamed from: o */
        private int f71o;

        /* JADX INFO: renamed from: p */
        private int f72p;

        /* JADX INFO: renamed from: q */
        private float f73q;

        /* JADX INFO: renamed from: r */
        private int f74r;

        /* JADX INFO: renamed from: a */
        public C0003a m4a() {
            return new C0003a(this.f57a, this.f59c, this.f60d, this.f58b, this.f61e, this.f62f, this.f63g, this.f64h, this.f65i, this.f66j, this.f67k, this.f68l, this.f69m, this.f70n, this.f71o, this.f72p, this.f73q, this.f74r);
        }

        /* JADX INFO: renamed from: b */
        public b m5b() {
            this.f70n = false;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public int m6c() {
            return this.f63g;
        }

        /* JADX INFO: renamed from: d */
        public int m7d() {
            return this.f65i;
        }

        /* JADX INFO: renamed from: e */
        public CharSequence m8e() {
            return this.f57a;
        }

        /* JADX INFO: renamed from: f */
        public b m9f(Bitmap bitmap) {
            this.f58b = bitmap;
            this.f57a = null;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public b m10g(float f9) {
            this.f69m = f9;
            return this;
        }

        /* JADX INFO: renamed from: h */
        public b m11h(float f9, int i8) {
            this.f61e = f9;
            this.f62f = i8;
            return this;
        }

        /* JADX INFO: renamed from: i */
        public b m12i(int i8) {
            this.f63g = i8;
            return this;
        }

        /* JADX INFO: renamed from: j */
        public b m13j(Layout.Alignment alignment) {
            this.f60d = alignment;
            return this;
        }

        /* JADX INFO: renamed from: k */
        public b m14k(float f9) {
            this.f64h = f9;
            return this;
        }

        /* JADX INFO: renamed from: l */
        public b m15l(int i8) {
            this.f65i = i8;
            return this;
        }

        /* JADX INFO: renamed from: m */
        public b m16m(float f9) {
            this.f73q = f9;
            return this;
        }

        /* JADX INFO: renamed from: n */
        public b m17n(float f9) {
            this.f68l = f9;
            return this;
        }

        /* JADX INFO: renamed from: o */
        public b m18o(CharSequence charSequence) {
            this.f57a = charSequence;
            this.f58b = null;
            return this;
        }

        /* JADX INFO: renamed from: p */
        public b m19p(Layout.Alignment alignment) {
            this.f59c = alignment;
            return this;
        }

        /* JADX INFO: renamed from: q */
        public b m20q(float f9, int i8) {
            this.f67k = f9;
            this.f66j = i8;
            return this;
        }

        /* JADX INFO: renamed from: r */
        public b m21r(int i8) {
            this.f72p = i8;
            return this;
        }

        /* JADX INFO: renamed from: s */
        public b m22s(int i8) {
            this.f71o = i8;
            this.f70n = true;
            return this;
        }

        /* JADX INFO: renamed from: t */
        public b m23t(int i8) {
            this.f74r = i8;
            return this;
        }

        public b() {
            this.f57a = null;
            this.f58b = null;
            this.f59c = null;
            this.f60d = null;
            this.f61e = -3.4028235E38f;
            this.f62f = Integer.MIN_VALUE;
            this.f63g = Integer.MIN_VALUE;
            this.f64h = -3.4028235E38f;
            this.f65i = Integer.MIN_VALUE;
            this.f66j = Integer.MIN_VALUE;
            this.f67k = -3.4028235E38f;
            this.f68l = -3.4028235E38f;
            this.f69m = -3.4028235E38f;
            this.f70n = false;
            this.f71o = -16777216;
            this.f72p = Integer.MIN_VALUE;
        }

        private b(C0003a c0003a) {
            this.f57a = c0003a.f39a;
            this.f58b = c0003a.f42d;
            this.f59c = c0003a.f40b;
            this.f60d = c0003a.f41c;
            this.f61e = c0003a.f43e;
            this.f62f = c0003a.f44f;
            this.f63g = c0003a.f45g;
            this.f64h = c0003a.f46h;
            this.f65i = c0003a.f47i;
            this.f66j = c0003a.f52n;
            this.f67k = c0003a.f53o;
            this.f68l = c0003a.f48j;
            this.f69m = c0003a.f49k;
            this.f70n = c0003a.f50l;
            this.f71o = c0003a.f51m;
            this.f72p = c0003a.f54p;
            this.f73q = c0003a.f55q;
            this.f74r = c0003a.f56r;
        }
    }

    /* JADX INFO: renamed from: b */
    public static C0003a m0b(Bundle bundle) {
        b bVar = new b();
        CharSequence charSequence = bundle.getCharSequence(f32t);
        if (charSequence != null) {
            bVar.m18o(charSequence);
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(f33u);
            if (parcelableArrayList != null) {
                SpannableString spannableStringValueOf = SpannableString.valueOf(charSequence);
                int size = parcelableArrayList.size();
                int i8 = 0;
                while (i8 < size) {
                    Object obj = parcelableArrayList.get(i8);
                    i8++;
                    AbstractC0006d.m27c((Bundle) obj, spannableStringValueOf);
                }
                bVar.m18o(spannableStringValueOf);
            }
        }
        Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(f34v);
        if (alignment != null) {
            bVar.m19p(alignment);
        }
        Layout.Alignment alignment2 = (Layout.Alignment) bundle.getSerializable(f35w);
        if (alignment2 != null) {
            bVar.m13j(alignment2);
        }
        Bitmap bitmap = (Bitmap) bundle.getParcelable(f36x);
        if (bitmap != null) {
            bVar.m9f(bitmap);
        } else {
            byte[] byteArray = bundle.getByteArray(f37y);
            if (byteArray != null) {
                bVar.m9f(BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length));
            }
        }
        String str = f38z;
        if (bundle.containsKey(str)) {
            String str2 = f18A;
            if (bundle.containsKey(str2)) {
                bVar.m11h(bundle.getFloat(str), bundle.getInt(str2));
            }
        }
        String str3 = f19B;
        if (bundle.containsKey(str3)) {
            bVar.m12i(bundle.getInt(str3));
        }
        String str4 = f20C;
        if (bundle.containsKey(str4)) {
            bVar.m14k(bundle.getFloat(str4));
        }
        String str5 = f21D;
        if (bundle.containsKey(str5)) {
            bVar.m15l(bundle.getInt(str5));
        }
        String str6 = f23F;
        if (bundle.containsKey(str6)) {
            String str7 = f22E;
            if (bundle.containsKey(str7)) {
                bVar.m20q(bundle.getFloat(str6), bundle.getInt(str7));
            }
        }
        String str8 = f24G;
        if (bundle.containsKey(str8)) {
            bVar.m17n(bundle.getFloat(str8));
        }
        String str9 = f25H;
        if (bundle.containsKey(str9)) {
            bVar.m10g(bundle.getFloat(str9));
        }
        String str10 = f26I;
        if (bundle.containsKey(str10)) {
            bVar.m22s(bundle.getInt(str10));
        }
        if (!bundle.getBoolean(f27J, false)) {
            bVar.m5b();
        }
        String str11 = f28K;
        if (bundle.containsKey(str11)) {
            bVar.m21r(bundle.getInt(str11));
        }
        String str12 = f29L;
        if (bundle.containsKey(str12)) {
            bVar.m16m(bundle.getFloat(str12));
        }
        String str13 = f30M;
        if (bundle.containsKey(str13)) {
            bVar.m23t(bundle.getInt(str13));
        }
        return bVar.m4a();
    }

    /* JADX INFO: renamed from: c */
    private Bundle m1c() {
        Bundle bundle = new Bundle();
        CharSequence charSequence = this.f39a;
        if (charSequence != null) {
            bundle.putCharSequence(f32t, charSequence);
            CharSequence charSequence2 = this.f39a;
            if (charSequence2 instanceof Spanned) {
                ArrayList<? extends Parcelable> arrayListM25a = AbstractC0006d.m25a((Spanned) charSequence2);
                if (!arrayListM25a.isEmpty()) {
                    bundle.putParcelableArrayList(f33u, arrayListM25a);
                }
            }
        }
        bundle.putSerializable(f34v, this.f40b);
        bundle.putSerializable(f35w, this.f41c);
        bundle.putFloat(f38z, this.f43e);
        bundle.putInt(f18A, this.f44f);
        bundle.putInt(f19B, this.f45g);
        bundle.putFloat(f20C, this.f46h);
        bundle.putInt(f21D, this.f47i);
        bundle.putInt(f22E, this.f52n);
        bundle.putFloat(f23F, this.f53o);
        bundle.putFloat(f24G, this.f48j);
        bundle.putFloat(f25H, this.f49k);
        bundle.putBoolean(f27J, this.f50l);
        bundle.putInt(f26I, this.f51m);
        bundle.putInt(f28K, this.f54p);
        bundle.putFloat(f29L, this.f55q);
        bundle.putInt(f30M, this.f56r);
        return bundle;
    }

    /* JADX INFO: renamed from: a */
    public b m2a() {
        return new b();
    }

    /* JADX INFO: renamed from: d */
    public Bundle m3d() {
        Bundle bundleM1c = m1c();
        if (this.f42d != null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            AbstractC1315o.m5667u(this.f42d.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
            bundleM1c.putByteArray(f37y, byteArrayOutputStream.toByteArray());
        }
        return bundleM1c;
    }

    public boolean equals(Object obj) {
        Bitmap bitmap;
        Bitmap bitmap2;
        if (this == obj) {
            return true;
        }
        if (obj != null && C0003a.class == obj.getClass()) {
            C0003a c0003a = (C0003a) obj;
            if (TextUtils.equals(this.f39a, c0003a.f39a) && this.f40b == c0003a.f40b && this.f41c == c0003a.f41c && ((bitmap = this.f42d) != null ? !((bitmap2 = c0003a.f42d) == null || !bitmap.sameAs(bitmap2)) : c0003a.f42d == null) && this.f43e == c0003a.f43e && this.f44f == c0003a.f44f && this.f45g == c0003a.f45g && this.f46h == c0003a.f46h && this.f47i == c0003a.f47i && this.f48j == c0003a.f48j && this.f49k == c0003a.f49k && this.f50l == c0003a.f50l && this.f51m == c0003a.f51m && this.f52n == c0003a.f52n && this.f53o == c0003a.f53o && this.f54p == c0003a.f54p && this.f55q == c0003a.f55q && this.f56r == c0003a.f56r) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.f39a, this.f40b, this.f41c, this.f42d, Float.valueOf(this.f43e), Integer.valueOf(this.f44f), Integer.valueOf(this.f45g), Float.valueOf(this.f46h), Integer.valueOf(this.f47i), Float.valueOf(this.f48j), Float.valueOf(this.f49k), Boolean.valueOf(this.f50l), Integer.valueOf(this.f51m), Integer.valueOf(this.f52n), Float.valueOf(this.f53o), Integer.valueOf(this.f54p), Float.valueOf(this.f55q), Integer.valueOf(this.f56r));
    }

    private C0003a(CharSequence charSequence, Layout.Alignment alignment, Layout.Alignment alignment2, Bitmap bitmap, float f9, int i8, int i9, float f10, int i10, int i11, float f11, float f12, float f13, boolean z8, int i12, int i13, float f14, int i14) {
        if (charSequence == null) {
            AbstractC1315o.m5662p(bitmap);
        } else {
            AbstractC1315o.m5650d(bitmap == null);
        }
        if (charSequence instanceof Spanned) {
            this.f39a = SpannedString.valueOf(charSequence);
        } else if (charSequence != null) {
            this.f39a = charSequence.toString();
        } else {
            this.f39a = null;
        }
        this.f40b = alignment;
        this.f41c = alignment2;
        this.f42d = bitmap;
        this.f43e = f9;
        this.f44f = i8;
        this.f45g = i9;
        this.f46h = f10;
        this.f47i = i10;
        this.f48j = f12;
        this.f49k = f13;
        this.f50l = z8;
        this.f51m = i12;
        this.f52n = i11;
        this.f53o = f11;
        this.f54p = i13;
        this.f55q = f14;
        this.f56r = i14;
    }
}
