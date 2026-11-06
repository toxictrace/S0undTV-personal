package p300g2;

import android.content.ContentValues;
import android.net.Uri;
import android.os.Build;

/* JADX INFO: renamed from: g2.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6173b {

    /* JADX INFO: renamed from: b */
    public static final String[] f27756b = m30811a();

    /* JADX INFO: renamed from: a */
    protected ContentValues f27757a;

    /* JADX INFO: renamed from: g2.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class a {

        /* JADX INFO: renamed from: a */
        protected ContentValues f27758a = new ContentValues();

        /* JADX INFO: renamed from: a */
        public a m30813a(String str) {
            this.f27758a.put("short_description", str);
            return this;
        }

        /* JADX INFO: renamed from: b */
        public a m30814b(Uri uri) {
            this.f27758a.put("poster_art_uri", uri == null ? null : uri.toString());
            return this;
        }

        /* JADX INFO: renamed from: c */
        public a m30815c(String str) {
            this.f27758a.put("title", str);
            return this;
        }
    }

    AbstractC6173b(a aVar) {
        this.f27757a = aVar.f27758a;
    }

    /* JADX INFO: renamed from: a */
    private static String[] m30811a() {
        int i8 = Build.VERSION.SDK_INT;
        String[] strArr = {"_id", "package_name", "title", "episode_title", i8 >= 24 ? "season_display_number" : "season_number", i8 >= 24 ? "episode_display_number" : "episode_number", "short_description", "long_description", "poster_art_uri", "thumbnail_uri", "audio_language", "canonical_genre", "content_rating", "video_width", "video_height", "internal_provider_data", "series_id"};
        String[] strArr2 = {"searchable", "internal_provider_flag1", "internal_provider_flag2", "internal_provider_flag3", "internal_provider_flag4"};
        String[] strArr3 = {"season_title"};
        if (i8 >= 26) {
            return (String[]) AbstractC6176e.m30858a(strArr, strArr2, strArr3, new String[]{"review_rating", "review_rating_style"});
        }
        return i8 >= 24 ? (String[]) AbstractC6176e.m30858a(strArr, strArr2, strArr3) : (String[]) AbstractC6176e.m30858a(strArr, strArr2);
    }

    /* JADX INFO: renamed from: b */
    public ContentValues mo30812b() {
        ContentValues contentValues = new ContentValues(this.f27757a);
        int i8 = Build.VERSION.SDK_INT;
        if (i8 < 24) {
            contentValues.remove("season_title");
        }
        if (i8 < 26) {
            contentValues.remove("review_rating_style");
            contentValues.remove("review_rating");
        }
        return contentValues;
    }

    public int hashCode() {
        return this.f27757a.hashCode();
    }
}
