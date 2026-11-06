package p025C6;

import android.content.Context;
import android.util.Log;
import com.google.gson.C5675j;
import java.net.URLEncoder;
import org.joda.time.DateTime;
import org.joda.time.DateTimeZone;
import org.joda.time.format.ISODateTimeFormat;
import p115M6.AbstractC1640c;
import p115M6.AbstractC1642e;
import p115M6.C1612B;
import p115M6.InterfaceC1613C;

/* JADX INFO: renamed from: C6.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0270a {

    /* JADX INFO: renamed from: a */
    private static String f1044a = "application/vnd.twitchtv.v5+json";

    /* JADX INFO: renamed from: b */
    private static String f1045b = "application/json";

    /* JADX INFO: renamed from: c */
    private static int f1046c = 3000;

    /* JADX INFO: renamed from: A */
    public static C5675j m1129A(Context context, String str) {
        try {
            return m1132D(context, "https://api.twitch.tv/helix/users" + str).m7597p();
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
            return null;
        }
    }

    /* JADX INFO: renamed from: B */
    public static void m1130B(Context context, String str, String str2, String str3, InterfaceC1613C interfaceC1613C) {
        m1132D(context, "https://api.twitch.tv/helix/videos?user_id=" + str + m1144l() + "&type=" + str3 + m1141i(str2)).m7598q(interfaceC1613C);
    }

    /* JADX INFO: renamed from: C */
    public static C5675j m1131C(Context context, long j8) {
        try {
            return m1132D(context, "https://api.twitch.tv/helix/videos?id=" + j8).m7597p();
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
            return null;
        }
    }

    /* JADX INFO: renamed from: D */
    private static C1612B.a m1132D(Context context, String str) {
        return C1612B.m7560h(context, str).m7592F("Authorization", "Bearer " + AbstractC1640c.f7079b).m7592F("Accept", f1044a).m7592F("Client-ID", AbstractC1640c.f7077a).m7594L(f1046c);
    }

    /* JADX INFO: renamed from: a */
    public static void m1133a(Context context, String str) {
        C1612B.m7559g(context, "https://api.twitch.tv/helix/eventsub/subscriptions?id=" + str).m7592F("Authorization", "Bearer " + AbstractC1640c.f7079b).m7592F("Client-ID", AbstractC1640c.f7077a).m7594L(f1046c).m7600u(null);
    }

    /* JADX INFO: renamed from: b */
    public static C5675j m1134b(Context context, String str) {
        try {
            return m1132D(context, "https://api.twitch.tv/helix/search/categories?query=" + str + "&first=5").m7597p();
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static C5675j m1135c(Context context, String str, boolean z8) {
        try {
            return m1132D(context, "https://api.twitch.tv/helix/search/channels?query=" + str + "&first=5&live_only=" + z8).m7597p();
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m1136d(Context context, String str, InterfaceC1613C interfaceC1613C) {
        C1612B.m7564l(context, "https://api.twitch.tv/helix/eventsub/subscriptions").m7592F("Authorization", "Bearer " + AbstractC1640c.f7079b).m7592F("Content-Type", f1045b).m7592F("Client-ID", AbstractC1640c.f7077a).m7594L(f1046c).m7602z(str).m7598q(interfaceC1613C);
    }

    /* JADX INFO: renamed from: e */
    public static void m1137e(Context context, InterfaceC1613C interfaceC1613C) {
        m1132D(context, "https://api.twitch.tv/helix/users").m7598q(interfaceC1613C);
    }

    /* JADX INFO: renamed from: f */
    public static void m1138f(Context context, String str, String str2, InterfaceC1613C interfaceC1613C) {
        m1140h(context, "broadcaster_id", str, 30, str2, interfaceC1613C);
    }

    /* JADX INFO: renamed from: g */
    public static C5675j m1139g(Context context, int i8) {
        try {
            return m1132D(context, "https://api.twitch.tv/helix/chat/badges?broadcaster_id=" + i8).m7597p();
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
            return null;
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m1140h(Context context, String str, String str2, int i8, String str3, InterfaceC1613C interfaceC1613C) {
        String str4;
        if (i8 > 0) {
            try {
                DateTime dateTime = new DateTime(DateTimeZone.UTC);
                str4 = "&started_at=" + URLEncoder.encode(ISODateTimeFormat.dateTimeNoMillis().print(dateTime.minusDays(i8)), "UTF-8") + "&ended_at=" + URLEncoder.encode(ISODateTimeFormat.dateTimeNoMillis().print(dateTime), "UTF-8");
            } catch (Exception e9) {
                AbstractC1642e.m7753b(e9);
                str4 = "";
            }
        } else {
            str4 = "";
        }
        String str5 = "https://api.twitch.tv/helix/clips?" + str + "=" + str2 + m1144l() + str4 + m1141i(str3);
        Log.d("HelixAPI", "getClips URL: " + str5);
        m1132D(context, str5).m7598q(interfaceC1613C);
    }

    /* JADX INFO: renamed from: i */
    public static String m1141i(String str) {
        if (str.isEmpty()) {
            return "";
        }
        return "&after=" + str;
    }

    /* JADX INFO: renamed from: j */
    public static C5675j m1142j(Context context) {
        try {
            return m1132D(context, "https://api.twitch.tv/helix/eventsub/subscriptions").m7597p();
        } catch (Exception e9) {
            e9.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: k */
    public static String m1143k() {
        return "&first=100";
    }

    /* JADX INFO: renamed from: l */
    public static String m1144l() {
        return "&first=50";
    }

    /* JADX INFO: renamed from: m */
    public static void m1145m(Context context, String str, InterfaceC1613C interfaceC1613C) {
        m1132D(context, "https://api.twitch.tv/helix/channels/followed?user_id=" + AbstractC1640c.f7081c + "&broadcaster_id=" + str).m7598q(interfaceC1613C);
    }

    /* JADX INFO: renamed from: n */
    public static void m1146n(Context context, InterfaceC1613C interfaceC1613C) {
        m1132D(context, "https://api.twitch.tv/helix/streams/followed?user_id=" + AbstractC1640c.f7081c + m1143k()).m7598q(interfaceC1613C);
    }

    /* JADX INFO: renamed from: o */
    public static C5675j m1147o(Context context, String str) {
        String str2;
        if (str.isEmpty()) {
            str2 = "";
        } else {
            str2 = "&after=" + str;
        }
        try {
            return m1132D(context, "https://api.twitch.tv/helix/channels/followed?first=100&user_id=" + AbstractC1640c.f7081c + str2).m7597p();
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
            return null;
        }
    }

    /* JADX INFO: renamed from: p */
    public static void m1148p(Context context, long j8, String str, InterfaceC1613C interfaceC1613C) {
        m1140h(context, "game_id", j8 + "", 7, str, interfaceC1613C);
    }

    /* JADX INFO: renamed from: q */
    public static void m1149q(Context context, long j8, String str, InterfaceC1613C interfaceC1613C) {
        m1132D(context, "https://api.twitch.tv/helix/streams?" + m1143k() + "&game_id=" + j8 + "&language=" + AbstractC1640c.f7093n + m1141i(str)).m7598q(interfaceC1613C);
    }

    /* JADX INFO: renamed from: r */
    public static C5675j m1150r(Context context, long j8, String str) {
        try {
            return m1132D(context, "https://api.twitch.tv/helix/streams?" + m1143k() + "&game_id=" + j8 + "&language=" + AbstractC1640c.f7093n + m1141i(str)).m7597p();
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
            return null;
        }
    }

    /* JADX INFO: renamed from: s */
    public static void m1151s(Context context, long j8, String str, InterfaceC1613C interfaceC1613C) {
        m1132D(context, "https://api.twitch.tv/helix/streams?" + m1143k() + "&game_id=" + j8 + m1141i(str)).m7598q(interfaceC1613C);
    }

    /* JADX INFO: renamed from: t */
    public static void m1152t(Context context, String str, InterfaceC1613C interfaceC1613C) {
        m1132D(context, "https://api.twitch.tv/helix/streams?" + m1143k() + "&language=" + AbstractC1640c.f7093n + m1141i(str)).m7598q(interfaceC1613C);
    }

    /* JADX INFO: renamed from: u */
    public static C5675j m1153u(Context context, String str) {
        try {
            return m1132D(context, "https://api.twitch.tv/helix/streams?" + str).m7597p();
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
            return null;
        }
    }

    /* JADX INFO: renamed from: v */
    public static C5675j m1154v(Context context, String str) {
        try {
            return m1132D(context, "https://api.twitch.tv/helix/videos?user_id=" + str + "&first=5&type=archive").m7597p();
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
            return null;
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m1155w(Context context, long j8, InterfaceC1613C interfaceC1613C) {
        m1132D(context, "https://api.twitch.tv/helix/streams?user_id=" + j8).m7598q(interfaceC1613C);
    }

    /* JADX INFO: renamed from: x */
    public static C5675j m1156x(Context context, String str) {
        try {
            return m1132D(context, "https://api.twitch.tv/helix/streams?" + str).m7597p();
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
            return null;
        }
    }

    /* JADX INFO: renamed from: y */
    public static void m1157y(Context context, String str, InterfaceC1613C interfaceC1613C) {
        m1132D(context, "https://api.twitch.tv/helix/streams?" + m1143k() + m1141i(str)).m7598q(interfaceC1613C);
    }

    /* JADX INFO: renamed from: z */
    public static void m1158z(Context context, String str, InterfaceC1613C interfaceC1613C) {
        m1132D(context, "https://api.twitch.tv/helix/users?id=" + str).m7598q(interfaceC1613C);
    }
}
