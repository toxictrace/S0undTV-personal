package p210X2;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bumptech.glide.EnumC4429j;
import com.bumptech.glide.load.data.InterfaceC4438d;
import java.io.File;
import java.io.FileNotFoundException;
import p156R2.C2256i;
import p156R2.EnumC2248a;
import p165S2.AbstractC2327c;
import p357m3.C6626b;

/* JADX INFO: renamed from: X2.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2805l implements InterfaceC2807n {

    /* JADX INFO: renamed from: a */
    private final Context f11777a;

    /* JADX INFO: renamed from: X2.l$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a implements InterfaceC2808o {

        /* JADX INFO: renamed from: a */
        private final Context f11778a;

        public a(Context context) {
            this.f11778a = context;
        }

        @Override // p210X2.InterfaceC2808o
        /* JADX INFO: renamed from: c */
        public InterfaceC2807n mo13211c(C2811r c2811r) {
            return new C2805l(this.f11778a);
        }
    }

    public C2805l(Context context) {
        this.f11777a = context;
    }

    @Override // p210X2.InterfaceC2807n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC2807n.a mo13207b(Uri uri, int i8, int i9, C2256i c2256i) {
        return new InterfaceC2807n.a(new C6626b(uri), new b(this.f11777a, uri));
    }

    @Override // p210X2.InterfaceC2807n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo13206a(Uri uri) {
        return AbstractC2327c.m10846d(uri);
    }

    /* JADX INFO: renamed from: X2.l$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class b implements InterfaceC4438d {

        /* JADX INFO: renamed from: p */
        private static final String[] f11779p = {"_data"};

        /* JADX INFO: renamed from: n */
        private final Context f11780n;

        /* JADX INFO: renamed from: o */
        private final Uri f11781o;

        b(Context context, Uri uri) {
            this.f11780n = context;
            this.f11781o = uri;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4438d
        /* JADX INFO: renamed from: a */
        public Class mo10855a() {
            return File.class;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4438d
        /* JADX INFO: renamed from: d */
        public EnumC2248a mo10857d() {
            return EnumC2248a.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4438d
        /* JADX INFO: renamed from: e */
        public void mo10858e(EnumC4429j enumC4429j, InterfaceC4438d.a aVar) {
            Cursor cursorQuery = this.f11780n.getContentResolver().query(this.f11781o, f11779p, null, null, null);
            String string = null;
            if (cursorQuery != null) {
                try {
                    string = cursorQuery.moveToFirst() ? cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data")) : null;
                    cursorQuery.close();
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
                }
            }
            if (!TextUtils.isEmpty(string)) {
                aVar.mo11393f(new File(string));
                return;
            }
            aVar.mo11392c(new FileNotFoundException("Failed to find file path for: " + this.f11781o));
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
