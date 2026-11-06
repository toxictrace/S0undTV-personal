package p447w2;

import android.graphics.Bitmap;

/* JADX INFO: renamed from: w2.v */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7711v {

    /* JADX INFO: renamed from: a */
    private final int f33086a;

    /* JADX INFO: renamed from: b */
    private final int f33087b;

    /* JADX INFO: renamed from: c */
    private final String f33088c;

    /* JADX INFO: renamed from: d */
    private final String f33089d;

    /* JADX INFO: renamed from: e */
    private final String f33090e;

    /* JADX INFO: renamed from: f */
    private Bitmap f33091f;

    public C7711v(int i8, int i9, String str, String str2, String str3) {
        this.f33086a = i8;
        this.f33087b = i9;
        this.f33088c = str;
        this.f33089d = str2;
        this.f33090e = str3;
    }

    /* JADX INFO: renamed from: a */
    public C7711v m35439a(float f9) {
        C7711v c7711v = new C7711v((int) (this.f33086a * f9), (int) (this.f33087b * f9), this.f33088c, this.f33089d, this.f33090e);
        Bitmap bitmap = this.f33091f;
        if (bitmap != null) {
            c7711v.m35445g(Bitmap.createScaledBitmap(bitmap, c7711v.f33086a, c7711v.f33087b, true));
        }
        return c7711v;
    }

    /* JADX INFO: renamed from: b */
    public Bitmap m35440b() {
        return this.f33091f;
    }

    /* JADX INFO: renamed from: c */
    public String m35441c() {
        return this.f33089d;
    }

    /* JADX INFO: renamed from: d */
    public int m35442d() {
        return this.f33087b;
    }

    /* JADX INFO: renamed from: e */
    public String m35443e() {
        return this.f33088c;
    }

    /* JADX INFO: renamed from: f */
    public int m35444f() {
        return this.f33086a;
    }

    /* JADX INFO: renamed from: g */
    public void m35445g(Bitmap bitmap) {
        this.f33091f = bitmap;
    }
}
