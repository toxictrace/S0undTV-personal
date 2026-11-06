package p115M6;

import com.s0und.s0undtv.AbstractC5840l;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.joda.time.DateTimeConstants;

/* JADX INFO: renamed from: M6.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1641d {

    /* JADX INFO: renamed from: M6.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum a {
        google_play,
        standalone,
        experimental
    }

    /* JADX INFO: renamed from: M6.d$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum b {
        STREAM,
        GAME,
        CHANNEL,
        VOD,
        CLIP
    }

    /* JADX INFO: renamed from: M6.d$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum c {
        PERC_0,
        PERC_10,
        PERC_20,
        PERC_30,
        PERC_40,
        PERC_50,
        PERC_60,
        PERC_70,
        PERC_80,
        PERC_90,
        PERC_100
    }

    /* JADX INFO: renamed from: M6.d$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum d {
        PERC_25,
        PERC_33,
        PERC_50,
        PERC_66,
        PERC_75,
        PERC_100,
        PERC_5,
        PERC_10,
        PERC_15
    }

    /* JADX INFO: renamed from: M6.d$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum e {
        None,
        Chat,
        MultiView
    }

    /* JADX INFO: renamed from: M6.d$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum f {
        CHANNEL,
        GLOBAL
    }

    /* JADX INFO: renamed from: M6.d$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum g {
        LIVE,
        VOD,
        CLIP
    }

    /* JADX INFO: renamed from: M6.d$h */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum h {
        DO_NOTHING,
        GREY_IT_OUT,
        REPLACE_IT
    }

    /* JADX INFO: renamed from: M6.d$i */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum i {
        SIZE1,
        SIZE2,
        SIZE3,
        SIZE4,
        SIZE5
    }

    /* JADX INFO: renamed from: M6.d$j */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum j {
        Q_720P,
        Q_480P,
        Q_360P
    }

    /* JADX INFO: renamed from: M6.d$k */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum k {
        NONE,
        CUSTOM1,
        CUSTOM2,
        CUSTOM3
    }

    /* JADX INFO: renamed from: M6.d$l */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum l {
        NONE,
        SHOW_HIDE_CHAT,
        MODIFY_CHAT,
        MODIFY_MULTIVIEW,
        VIDEO_SIZE,
        FAST_FORWARD,
        PLAYER_INFO,
        SEND_MESSAGE,
        VIDEO_QUALITY,
        EXTERNAL_PLAYER,
        SAVE_POSITION_FOR_VOD,
        PAUSE_CHAT,
        CHANGE_CHAT_BACKGROUND,
        SWAP_CHAT,
        PLAY_PAUSE,
        VOLUME_CONTROL,
        SEARCH,
        STREAM_NAVIGATION_PREV,
        STREAM_NAVIGATION_PREV_MV,
        STREAM_NAVIGATION_NEXT,
        STREAM_NAVIGATION_NEXT_MV,
        SWAP_MULTIVIEW,
        SWAP_MV_AUDIO,
        CHAT_BACKGROUND_OPACITY
    }

    /* JADX INFO: renamed from: M6.d$m */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum m {
        NORMAL,
        MULTIWATCH_NORMAL,
        MULTIWATCH_BOTTOMBAR
    }

    /* JADX INFO: renamed from: M6.d$n */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum n {
        NULL,
        TOP_GAMES,
        FEATURED,
        LANGUAGE,
        FOLLOWED_GAMES,
        FOLLOWED,
        FOLLOWED_CHANNELS,
        SEARCH_STREAM,
        GAME,
        GAME_LANGUAGE,
        TOP_STREAMS,
        SETTINGS,
        VOD_CHANNEL_ARCHIVED,
        VOD_CHANNEL_HIGHLIGHTS,
        VOD_CHANNEL_UPLOADED,
        PAST_BROADCAST,
        SEARCH_CHANNEL,
        SEARCH_GAME,
        VOD_HISTORY,
        LIVE_CHANNEL_HISTORY,
        VOD_CHANNEL_CLIPS,
        GAME_CLIPS
    }

    /* JADX INFO: renamed from: M6.d$o */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum o {
        NULL,
        NORMAL_SUB,
        GIFTED_SUB
    }

    /* JADX INFO: renamed from: M6.d$p */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum p {
        NORMAL,
        BRIGHT,
        DARK,
        MAIN_BACKGROUND
    }

    /* JADX INFO: renamed from: M6.d$q */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum q {
        AUTO,
        AUTO_1080P,
        AUTO_720P,
        AUTO_480P,
        SOURCE
    }

    /* JADX INFO: renamed from: M6.d$r */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum r {
        NORMAL,
        FIT_TO_SCREEN,
        CENTER_CROP
    }

    /* JADX INFO: renamed from: M6.d$s */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum s {
        RIGHT_TOP,
        RIGHT_MIDDLE,
        RIGHT_BOTTOM,
        BOTTOM_CENTER,
        LEFT_BOTTOM,
        LEFT_MIDDLE,
        LEFT_TOP,
        TOP_CENTER
    }

    /* JADX INFO: renamed from: a */
    public static String m7730a(String str) {
        try {
            HashMap map = new HashMap();
            map.put("euc1", "Frankfurt");
            map.put("euw1", "Ireland");
            map.put("eun1", "Stockholm");
            map.put("eus2", "Spain");
            map.put("use1", "N. Virginia");
            map.put("use2", "Ohio");
            map.put("usw2", "Oregon");
            map.put("aps1", "Singapore");
            map.put("aps2", "Sydney");
            map.put("apn1", "Tokyo");
            map.put("apn2", "Seoul");
            map.put("sae1", "Sao Paulo");
            Matcher matcher = Pattern.compile("^([a-zA-Z]+\\d)\\d*$").matcher(str);
            if (matcher.find() && map.containsKey(matcher.group(1).toLowerCase())) {
                return (String) map.get(matcher.group(1).toLowerCase());
            }
            Matcher matcher2 = Pattern.compile("[a-zA-Z]+").matcher(str);
            String strGroup = "";
            while (matcher2.find()) {
                strGroup = matcher2.group();
            }
            HashMap map2 = new HashMap();
            map2.put("hkg", "Hong Kong");
            map2.put("tyo", "Tokyo");
            map2.put("sin", "Singapore");
            map2.put("sel", "Seoul");
            map2.put("tpe", "Taipei");
            map2.put("bkk", "Bangkok");
            map2.put("syd", "Sydney");
            map2.put("vie", "Vienna");
            map2.put("prg", "Prague");
            map2.put("cph", "Copenhagen");
            map2.put("hel", "Helsinki");
            map2.put("mrs", "Marseille");
            map2.put("cdg", "Paris");
            map2.put("ber", "Berlin");
            map2.put("fra", "Frankfurt");
            map2.put("mil", "Milan");
            map2.put("ams", "Amsterdam");
            map2.put("osl", "Oslo");
            map2.put("waw", "Warsaw");
            map2.put("mad", "Madrid");
            map2.put("arn", "Stockholm");
            map2.put("lhr", "London");
            map2.put("ymq", "Quebec");
            map2.put("yto", "Toronto");
            map2.put("qro", "Queretaro");
            map2.put("rio", "Rio de Janeiro");
            map2.put("sao", "Sao Paulo");
            map2.put("dfw", "Dallas");
            map2.put("den", "Denver");
            map2.put("hou", "Houston");
            map2.put("iad", "Ashburn");
            map2.put("atl", "Atlanta");
            map2.put("ord", "Chicago");
            map2.put("mia", "Miami");
            map2.put("jfk", "New York");
            map2.put("lax", "Los Angeles");
            map2.put("phx", "Phoenix");
            map2.put("pdx", "Portland");
            map2.put("slc", "Salt Lake City");
            map2.put("sfo", "San Francisco");
            map2.put("sjc", "San Jose");
            map2.put("sea", "Seattle");
            String str2 = (String) map2.get(strGroup);
            return str2 == null ? "" : str2;
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    public static int[] m7731b(c cVar) {
        switch (cVar.ordinal()) {
            case 0:
                int i8 = AbstractC5840l.f25700b;
                return new int[]{i8, i8};
            case 1:
                return new int[]{AbstractC5840l.f25700b, AbstractC5840l.f25704d};
            case 2:
                int i9 = AbstractC5840l.f25704d;
                return new int[]{i9, i9};
            case 3:
                int i10 = AbstractC5840l.f25706e;
                return new int[]{i10, i10};
            case 4:
                int i11 = AbstractC5840l.f25708f;
                return new int[]{i11, i11};
            case 5:
                int i12 = AbstractC5840l.f25710g;
                return new int[]{i12, i12};
            case 6:
                int i13 = AbstractC5840l.f25711h;
                return new int[]{i13, i13};
            case 7:
                int i14 = AbstractC5840l.f25712i;
                return new int[]{i14, i14};
            case 8:
                int i15 = AbstractC5840l.f25713j;
                return new int[]{i15, i15};
            case DateTimeConstants.SEPTEMBER /* 9 */:
                int i16 = AbstractC5840l.f25714k;
                return new int[]{i16, i16};
            case DateTimeConstants.OCTOBER /* 10 */:
                int i17 = AbstractC5840l.f25702c;
                return new int[]{i17, i17};
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static int[] m7732c(j jVar) {
        int iOrdinal = jVar.ordinal();
        if (iOrdinal != 1) {
            return iOrdinal != 2 ? new int[]{1280, 720} : new int[]{640, 360};
        }
        return new int[]{852, 480};
    }
}
