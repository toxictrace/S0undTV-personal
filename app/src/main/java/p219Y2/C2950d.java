package p219Y2;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.bumptech.glide.EnumC4429j;
import com.bumptech.glide.load.data.InterfaceC4438d;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import p156R2.C2256i;
import p156R2.EnumC2248a;
import p165S2.AbstractC2327c;
import p210X2.C2811r;
import p210X2.InterfaceC2807n;
import p210X2.InterfaceC2808o;
import p357m3.C6626b;

/* JADX INFO: renamed from: Y2.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2950d implements InterfaceC2807n {

    /* JADX INFO: renamed from: a */
    private final Context f12389a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC2807n f12390b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC2807n f12391c;

    /* JADX INFO: renamed from: d */
    private final Class f12392d;

    /* JADX INFO: renamed from: Y2.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static abstract class a implements InterfaceC2808o {

        /* JADX INFO: renamed from: a */
        private final Context f12393a;

        /* JADX INFO: renamed from: b */
        private final Class f12394b;

        a(Context context, Class cls) {
            this.f12393a = context;
            this.f12394b = cls;
        }

        @Override // p210X2.InterfaceC2808o
        /* JADX INFO: renamed from: c */
        public final InterfaceC2807n mo13211c(C2811r c2811r) {
            return new C2950d(this.f12393a, c2811r.m13283d(File.class, this.f12394b), c2811r.m13283d(Uri.class, this.f12394b), this.f12394b);
        }
    }

    /* JADX INFO: renamed from: Y2.d$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b extends a {
        public b(Context context) {
            super(context, ParcelFileDescriptor.class);
        }
    }

    /* JADX INFO: renamed from: Y2.d$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class c extends a {
        public c(Context context) {
            super(context, InputStream.class);
        }
    }

    /* JADX INFO: renamed from: Y2.d$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class d implements InterfaceC4438d {

        /* JADX INFO: renamed from: x */
        private static final String[] f12395x = {"_data"};

        /* JADX INFO: renamed from: n */
        private final Context f12396n;

        /* JADX INFO: renamed from: o */
        private final InterfaceC2807n f12397o;

        /* JADX INFO: renamed from: p */
        private final InterfaceC2807n f12398p;

        /* JADX INFO: renamed from: q */
        private final Uri f12399q;

        /* JADX INFO: renamed from: r */
        private final int f12400r;

        /* JADX INFO: renamed from: s */
        private final int f12401s;

        /* JADX INFO: renamed from: t */
        private final C2256i f12402t;

        /* JADX INFO: renamed from: u */
        private final Class f12403u;

        /* JADX INFO: renamed from: v */
        private volatile boolean f12404v;

        /* JADX INFO: renamed from: w */
        private volatile InterfaceC4438d f12405w;

        d(Context context, InterfaceC2807n interfaceC2807n, InterfaceC2807n interfaceC2807n2, Uri uri, int i8, int i9, C2256i c2256i, Class cls) {
            this.f12396n = context.getApplicationContext();
            this.f12397o = interfaceC2807n;
            this.f12398p = interfaceC2807n2;
            this.f12399q = uri;
            this.f12400r = i8;
            this.f12401s = i9;
            this.f12402t = c2256i;
            this.f12403u = cls;
        }

        /* JADX INFO: renamed from: c */
        private InterfaceC2807n.a m13692c() {
            if (Environment.isExternalStorageLegacy()) {
                return this.f12397o.mo13207b(m13695h(this.f12399q), this.f12400r, this.f12401s, this.f12402t);
            }
            if (Build.VERSION.SDK_INT >= 30 || AbstractC2327c.m10843a(this.f12399q)) {
                return this.f12398p.mo13207b(this.f12399q, this.f12400r, this.f12401s, this.f12402t);
            }
            return this.f12398p.mo13207b(m13694g() ? MediaStore.setRequireOriginal(this.f12399q) : this.f12399q, this.f12400r, this.f12401s, this.f12402t);
        }

        /* JADX INFO: renamed from: f */
        private InterfaceC4438d m13693f() {
            InterfaceC2807n.a aVarM13692c = m13692c();
            if (aVarM13692c != null) {
                return aVarM13692c.f11790c;
            }
            return null;
        }

        /* JADX INFO: renamed from: g */
        private boolean m13694g() {
            return this.f12396n.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0;
        }

        /* JADX INFO: renamed from: h */
        private File m13695h(Uri uri) {
            Cursor cursor = null;
            try {
                Cursor cursorQuery = this.f12396n.getContentResolver().query(uri, f12395x, null, null, null);
                if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                    throw new FileNotFoundException("Failed to media store entry for: " + uri);
                }
                String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                if (!TextUtils.isEmpty(string)) {
                    File file = new File(string);
                    cursorQuery.close();
                    return file;
                }
                throw new FileNotFoundException("File path was empty in media store for: " + uri);
            } catch (Throwable th) {
                if (0 == 0) {
                    throw th;
                }
                cursor.close();
                throw th;
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4438d
        /* JADX INFO: renamed from: a */
        public Class mo10855a() {
            return this.f12403u;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4438d
        /* JADX INFO: renamed from: b */
        public void mo10856b() {
            InterfaceC4438d interfaceC4438d = this.f12405w;
            if (interfaceC4438d != null) {
                interfaceC4438d.mo10856b();
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4438d
        public void cancel() {
            this.f12404v = true;
            InterfaceC4438d interfaceC4438d = this.f12405w;
            if (interfaceC4438d != null) {
                interfaceC4438d.cancel();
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
                InterfaceC4438d interfaceC4438dM13693f = m13693f();
                if (interfaceC4438dM13693f == null) {
                    aVar.mo11392c(new IllegalArgumentException("Failed to build fetcher for: " + this.f12399q));
                    return;
                }
                this.f12405w = interfaceC4438dM13693f;
                if (this.f12404v) {
                    cancel();
                } else {
                    interfaceC4438dM13693f.mo10858e(enumC4429j, aVar);
                }
            } catch (FileNotFoundException e9) {
                aVar.mo11392c(e9);
            }
        }
    }

    C2950d(Context context, InterfaceC2807n interfaceC2807n, InterfaceC2807n interfaceC2807n2, Class cls) {
        this.f12389a = context.getApplicationContext();
        this.f12390b = interfaceC2807n;
        this.f12391c = interfaceC2807n2;
        this.f12392d = cls;
    }

    @Override // p210X2.InterfaceC2807n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC2807n.a mo13207b(Uri uri, int i8, int i9, C2256i c2256i) {
        return new InterfaceC2807n.a(new C6626b(uri), new d(this.f12389a, this.f12390b, this.f12391c, uri, i8, i9, c2256i, this.f12392d));
    }

    @Override // p210X2.InterfaceC2807n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo13206a(Uri uri) {
        return Build.VERSION.SDK_INT >= 29 && AbstractC2327c.m10846d(uri);
    }
}
