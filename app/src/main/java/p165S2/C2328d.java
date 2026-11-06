package p165S2;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.Log;
import com.bumptech.glide.ComponentCallbacks2C4420d;
import com.bumptech.glide.EnumC4429j;
import com.bumptech.glide.load.data.C4441g;
import com.bumptech.glide.load.data.InterfaceC4438d;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import p156R2.EnumC2248a;

/* JADX INFO: renamed from: S2.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2328d implements InterfaceC4438d {

    /* JADX INFO: renamed from: n */
    private final Uri f9722n;

    /* JADX INFO: renamed from: o */
    private final C2330f f9723o;

    /* JADX INFO: renamed from: p */
    private InputStream f9724p;

    /* JADX INFO: renamed from: S2.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a implements InterfaceC2329e {

        /* JADX INFO: renamed from: b */
        private static final String[] f9725b = {"_data"};

        /* JADX INFO: renamed from: a */
        private final ContentResolver f9726a;

        a(ContentResolver contentResolver) {
            this.f9726a = contentResolver;
        }

        @Override // p165S2.InterfaceC2329e
        /* JADX INFO: renamed from: a */
        public Cursor mo10859a(Uri uri) {
            return this.f9726a.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, f9725b, "kind = 1 AND image_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    /* JADX INFO: renamed from: S2.d$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class b implements InterfaceC2329e {

        /* JADX INFO: renamed from: b */
        private static final String[] f9727b = {"_data"};

        /* JADX INFO: renamed from: a */
        private final ContentResolver f9728a;

        b(ContentResolver contentResolver) {
            this.f9728a = contentResolver;
        }

        @Override // p165S2.InterfaceC2329e
        /* JADX INFO: renamed from: a */
        public Cursor mo10859a(Uri uri) {
            return this.f9728a.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, f9727b, "kind = 1 AND video_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    C2328d(Uri uri, C2330f c2330f) {
        this.f9722n = uri;
        this.f9723o = c2330f;
    }

    /* JADX INFO: renamed from: c */
    private static C2328d m10851c(Context context, Uri uri, InterfaceC2329e interfaceC2329e) {
        return new C2328d(uri, new C2330f(ComponentCallbacks2C4420d.m23165d(context).m23181k().m23239g(), interfaceC2329e, ComponentCallbacks2C4420d.m23165d(context).m23176f(), context.getContentResolver()));
    }

    /* JADX INFO: renamed from: f */
    public static C2328d m10852f(Context context, Uri uri) {
        return m10851c(context, uri, new a(context.getContentResolver()));
    }

    /* JADX INFO: renamed from: g */
    public static C2328d m10853g(Context context, Uri uri) {
        return m10851c(context, uri, new b(context.getContentResolver()));
    }

    /* JADX INFO: renamed from: h */
    private InputStream m10854h() throws Throwable {
        InputStream inputStreamM10863d = this.f9723o.m10863d(this.f9722n);
        int iM10862a = inputStreamM10863d != null ? this.f9723o.m10862a(this.f9722n) : -1;
        return iM10862a != -1 ? new C4441g(inputStreamM10863d, iM10862a) : inputStreamM10863d;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC4438d
    /* JADX INFO: renamed from: a */
    public Class mo10855a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC4438d
    /* JADX INFO: renamed from: b */
    public void mo10856b() {
        InputStream inputStream = this.f9724p;
        if (inputStream != null) {
            try {
                inputStream.close();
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
    public void mo10858e(EnumC4429j enumC4429j, InterfaceC4438d.a aVar) throws Throwable {
        try {
            InputStream inputStreamM10854h = m10854h();
            this.f9724p = inputStreamM10854h;
            aVar.mo11393f(inputStreamM10854h);
        } catch (FileNotFoundException e9) {
            if (Log.isLoggable("MediaStoreThumbFetcher", 3)) {
                Log.d("MediaStoreThumbFetcher", "Failed to find thumbnail file", e9);
            }
            aVar.mo11392c(e9);
        }
    }

    @Override // com.bumptech.glide.load.data.InterfaceC4438d
    public void cancel() {
    }
}
