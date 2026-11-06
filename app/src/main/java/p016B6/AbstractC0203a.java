package p016B6;

import android.content.Context;
import com.google.gson.C5675j;
import p115M6.AbstractC1640c;
import p115M6.AbstractC1642e;
import p115M6.C1612B;
import p115M6.InterfaceC1613C;

/* JADX INFO: renamed from: B6.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0203a {

    /* JADX INFO: renamed from: a */
    private static int f652a = 3000;

    /* JADX INFO: renamed from: a */
    public static C5675j m745a(Context context, String str) {
        try {
            return m752h(context, str).m7597p();
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    private static String m746b(String str) {
        String str2;
        if (str.isEmpty()) {
            str2 = "";
        } else {
            str2 = ", after: \\\"" + str + "\\\"";
        }
        return "{\"query\":\"query {\\r\\n    games(first:100" + str2 + "){    \\r\\n        edges {\\r\\n            node {\\r\\n                id\\r\\n                displayName\\r\\n                viewersCount\\r\\n            boxArtURL(width:245, height:342)\\r\\n            }\\r\\n            cursor\\r\\n        }\\r\\n    }\\r\\n}\",\"variables\":{}}";
    }

    /* JADX INFO: renamed from: c */
    public static void m747c(Context context, int i8, InterfaceC1613C interfaceC1613C) {
        m752h(context, String.format("{\"query\":\"query {\\r\\n  user(id: %s) {\\r\\n    description\\r\\n    profileImageURL(width:300)\\r\\n    bannerImageURL\\r\\n    followers {\\r\\n      totalCount\\r\\n    }\\r\\n  }\\r\\n}\",\"variables\":{}}", Integer.valueOf(i8))).m7598q(interfaceC1613C);
    }

    /* JADX INFO: renamed from: d */
    public static C5675j m748d(Context context) {
        try {
            return m752h(context, String.format("{\"query\":\"query {\\r\\n  user(login: \\\"%s\\\") {\\r\\n    followedGames(first: 100)\\r\\n    {\\r\\n        nodes\\r\\n        {\\r\\n            id\\r\\n            displayName\\r\\n            boxArtURL\\r\\n            viewersCount \\r\\n        }\\r\\n    }\\r\\n  }\\r\\n}\"}", AbstractC1640c.f7083d)).m7597p();
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m749e(Context context, long j8, InterfaceC1613C interfaceC1613C) {
        m752h(context, String.format("{\"query\":\"query {\\r\\n  video(id: \\\"%s\\\") {\\r\\n    seekPreviewsURL\\r\\n  }\\r\\n}\",\"variables\":{}}", Long.valueOf(j8))).m7598q(interfaceC1613C);
    }

    /* JADX INFO: renamed from: f */
    public static C5675j m750f(Context context, String str) {
        try {
            return m752h(context, m746b(str)).m7597p();
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    public static C5675j m751g(Context context, long j8) {
        try {
            return m752h(context, String.format("{\"query\":\"query {\\r\\n  video(id: \\\"%s\\\"){\\r\\n    moments(first: 100, after: \\\"\\\", sort: ASC, types: GAME_CHANGE,  momentRequestType: VIDEO_CHAPTER_MARKERS){\\r\\n      edges {\\r\\n        node {\\r\\n          description \\r\\n          type\\r\\n          positionMilliseconds\\r\\n          durationMilliseconds\\r\\n          details{\\r\\n            ... on GameChangeMomentDetails {\\r\\n              game {\\r\\n                boxArtURL(width:245, height:342)\\r\\n              }\\r\\n            }\\r\\n          }\\r\\n        }\\r\\n      }\\r\\n    }\\r\\n  }\\r\\n}\",\"variables\":{}}", Long.valueOf(j8))).m7597p();
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
            return null;
        }
    }

    /* JADX INFO: renamed from: h */
    private static C1612B.a m752h(Context context, String str) {
        return C1612B.m7564l(context, "https://gql.twitch.tv/gql").m7592F("Client-ID", "kd1unb4b3q4t58fwlpcbzcbnm76a8fp").m7592F("Content-Type", "application/json").m7594L(f652a).m7602z(str);
    }
}
