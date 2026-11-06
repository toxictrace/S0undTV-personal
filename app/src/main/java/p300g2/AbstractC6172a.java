package p300g2;

import android.content.ContentValues;
import android.net.Uri;
import android.os.Build;
import java.text.SimpleDateFormat;
import java.util.TimeZone;

/* JADX INFO: renamed from: g2.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6172a extends AbstractC6173b {

    /* JADX INFO: renamed from: c */
    public static final String[] f27754c = m30806a();

    /* JADX INFO: renamed from: g2.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class a extends AbstractC6173b.a {

        /* JADX INFO: renamed from: b */
        private static final SimpleDateFormat f27755b;

        static {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'");
            f27755b = simpleDateFormat;
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT-0"));
        }

        /* JADX INFO: renamed from: d */
        public a m30808d(String str) {
            this.f27758a.put("genre", str);
            return this;
        }

        /* JADX INFO: renamed from: e */
        public a m30809e(Uri uri) {
            this.f27758a.put("intent_uri", uri == null ? null : uri.toString());
            return this;
        }

        /* JADX INFO: renamed from: f */
        public a m30810f(int i8) {
            this.f27758a.put("type", Integer.valueOf(i8));
            return this;
        }
    }

    AbstractC6172a(a aVar) {
        super(aVar);
    }

    /* JADX INFO: renamed from: a */
    private static String[] m30806a() {
        return (String[]) AbstractC6176e.m30858a(AbstractC6173b.f27756b, new String[]{"internal_provider_id", "preview_video_uri", "last_playback_position_millis", "duration_millis", "intent_uri", "transient", "type", "poster_art_aspect_ratio", "poster_thumbnail_aspect_ratio", "logo_uri", "availability", "starting_price", "offer_price", "release_date", "item_count", "live", "interaction_type", "interaction_count", "author", "browsable", "content_id", "logo_content_description", "genre", "start_time_utc_millis", "end_time_utc_millis", "preview_audio_uri", "tv_series_item_type"});
    }

    /* JADX INFO: renamed from: c */
    public ContentValues mo30807c(boolean z8) {
        ContentValues contentValuesMo30812b = super.mo30812b();
        int i8 = Build.VERSION.SDK_INT;
        if (i8 < 26) {
            contentValuesMo30812b.remove("internal_provider_id");
            contentValuesMo30812b.remove("preview_video_uri");
            contentValuesMo30812b.remove("last_playback_position_millis");
            contentValuesMo30812b.remove("duration_millis");
            contentValuesMo30812b.remove("intent_uri");
            contentValuesMo30812b.remove("transient");
            contentValuesMo30812b.remove("type");
            contentValuesMo30812b.remove("poster_art_aspect_ratio");
            contentValuesMo30812b.remove("poster_thumbnail_aspect_ratio");
            contentValuesMo30812b.remove("logo_uri");
            contentValuesMo30812b.remove("availability");
            contentValuesMo30812b.remove("starting_price");
            contentValuesMo30812b.remove("offer_price");
            contentValuesMo30812b.remove("release_date");
            contentValuesMo30812b.remove("item_count");
            contentValuesMo30812b.remove("live");
            contentValuesMo30812b.remove("interaction_count");
            contentValuesMo30812b.remove("author");
            contentValuesMo30812b.remove("content_id");
            contentValuesMo30812b.remove("logo_content_description");
            contentValuesMo30812b.remove("genre");
            contentValuesMo30812b.remove("start_time_utc_millis");
            contentValuesMo30812b.remove("end_time_utc_millis");
            contentValuesMo30812b.remove("preview_audio_uri");
            contentValuesMo30812b.remove("tv_series_item_type");
        }
        if (i8 >= 26 && z8) {
            return contentValuesMo30812b;
        }
        contentValuesMo30812b.remove("browsable");
        return contentValuesMo30812b;
    }
}
