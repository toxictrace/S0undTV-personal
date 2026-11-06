package p300g2;

import android.content.Context;
import android.media.tv.TvContract;
import android.net.Uri;
import android.os.Build;
import android.provider.BaseColumns;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: g2.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6179h {

    /* JADX INFO: renamed from: g2.h$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a implements BaseColumns {

        /* JADX INFO: renamed from: a */
        public static final Uri f27763a = Uri.parse("content://android.media.tv/channel");

        /* JADX INFO: renamed from: b */
        private static final Map f27764b;

        static {
            HashMap map = new HashMap();
            f27764b = map;
            map.put("VIDEO_FORMAT_480I", "VIDEO_RESOLUTION_SD");
            map.put("VIDEO_FORMAT_480P", "VIDEO_RESOLUTION_ED");
            map.put("VIDEO_FORMAT_576I", "VIDEO_RESOLUTION_SD");
            map.put("VIDEO_FORMAT_576P", "VIDEO_RESOLUTION_ED");
            map.put("VIDEO_FORMAT_720P", "VIDEO_RESOLUTION_HD");
            map.put("VIDEO_FORMAT_1080I", "VIDEO_RESOLUTION_HD");
            map.put("VIDEO_FORMAT_1080P", "VIDEO_RESOLUTION_FHD");
            map.put("VIDEO_FORMAT_2160P", "VIDEO_RESOLUTION_UHD");
            map.put("VIDEO_FORMAT_4320P", "VIDEO_RESOLUTION_UHD");
        }
    }

    /* JADX INFO: renamed from: g2.h$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b implements BaseColumns {

        /* JADX INFO: renamed from: a */
        public static final Uri f27765a = Uri.parse("content://android.media.tv/preview_program");
    }

    /* JADX INFO: renamed from: a */
    public static Uri m30864a(long j8) {
        return TvContract.buildChannelUri(j8);
    }

    /* JADX INFO: renamed from: b */
    public static Uri m30865b(long j8) {
        return b.f27765a.buildUpon().appendQueryParameter("channel", String.valueOf(j8)).build();
    }

    /* JADX INFO: renamed from: c */
    public static void m30866c(Context context, long j8) {
        if (Build.VERSION.SDK_INT >= 26) {
            TvContract.requestChannelBrowsable(context, j8);
        }
    }
}
