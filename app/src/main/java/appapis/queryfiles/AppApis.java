package appapis.queryfiles;

import android.content.Context;
import android.text.TextUtils;
import com.s0und.s0undtv.AbstractC5844p;
import java.util.HashMap;
import java.util.Locale;
import p256c.C4315a;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class AppApis {
    static final String REPLACE_LOGIN_URL = "LOGIN_URL";
    static final String REPLACE_REFERENCE = "API_TOKEN_LINK";
    private static final String TAG = "AppApis";

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f19820a = 0;
    static String mHTML = "";
    static final String mOriginalHTML = "<!DOCTYPE html>\n<html lang=\"{{LANG}}\" dir=\"{{DIR}}\">\n<head>\n<meta charset=\"utf-8\">\n<title>{{TITLE}}</title>\n<meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n<style>\n    a {\n        font-weight: bold;\n        font-size: 25px;\n        color: black;\n    }\n\n    body {\n        text-align: center;\n    }\n\n    input {\n        width: 25%;\n    }\n\n    #btn_Submit {\n        background-color: #d6173e; \n        border:0.1em solid #000000;\n        color: black;\n        padding: 15px 32px;\n        text-align: center;\n        text-decoration: none;\n        display: inline-block;\n        font-size: 16px;\n        font-weight: bold;\n    }\n    code {\n        font-family: Consolas,\"courier new\";\n        background-color: #a0a0a0;\n        color: #000;\n    }\n\n    html {\n            font-family: 'Segoe UI';\n            background-color: #a30f2d;\n            color: white;\n    }\n\n    @media (min-width: 320px) and (max-width: 800px) \n    {\n        body {\n            font-size: small;\n        }\n        input {\n            width: 75%;\n            height: 30px;\n        }\n    }\n\n    @media (min-width: 1000px) {\n        body {\n            font-size:large;\n        }\n    }\n    </style>\n</head>\n<body>\n    <h1>{{HEADING}}</h1>\n    <ol>\n        <li><b>{{STEP_READ_FIRST}}</b></li>\n        <br><li>{{STEP_OPEN_LINK}}\n        <br><br><a href=\"LOGIN_URL\" target=\"_blank\">{{LINK}}</a></li>\n        <br><li>{{STEP_REDIRECT}}\n        <br><code dir=\"ltr\">https://localhost/#access_token=******************************&scope=user_read+chat_login+user_follows_edit... </code></li>\n        <br><li>{{STEP_COPY}}</li>\n        <br><li>{{STEP_SUBMIT}}</li>\n        <br><li>{{STEP_DONE}}</li>\n\n    </ol>\n\n    <form>\n        <b>{{TOKEN_LABEL}}: </b>\n        <input type=\"text\" id=\"txt_token\" dir=\"ltr\"><br>\n    </form>\n\n    <br>\n    <button id=\"btn_Submit\" onclick=\"callREST();\">{{SUBMIT}}</button>\n    <script>\n        function callREST() {\n            var xhttp = new XMLHttpRequest();\n            xhttp.open(\"POST\", \"API_TOKEN_LINK\", true);\n            xhttp.setRequestHeader(\"Content-Type\", \"application/x-www-form-urlencoded\");\n            xhttp.send(document.getElementById('txt_token').value);\n        }\n    </script>\n</body>\n</html>\n";

    private static Locale locale(Context context) {
        return context.getResources().getConfiguration().locale;
    }

    public static void setIPandPort(Context context, String str, int i8) {
        String str2 = "http://" + str + ":" + i8 + "/token";
        Locale locale = locale(context);
        boolean z8 = TextUtils.getLayoutDirectionFromLocale(locale) == 1;
        String string = context.getString(AbstractC5844p.f26167u2);
        String string2 = context.getString(AbstractC5844p.f26163t2);
        mHTML = mOriginalHTML.replace("{{LANG}}", locale.toLanguageTag()).replace("{{DIR}}", z8 ? "rtl" : "ltr").replace("{{TITLE}}", text(context, AbstractC5844p.f26135m2, new String[0])).replace("{{HEADING}}", text(context, AbstractC5844p.f26127k2, new String[0])).replace("{{STEP_READ_FIRST}}", text(context, AbstractC5844p.f26151q2, new String[0])).replace("{{STEP_OPEN_LINK}}", text(context, AbstractC5844p.f26147p2, new String[0])).replace("{{LINK}}", text(context, AbstractC5844p.f26131l2, new String[0])).replace("{{STEP_REDIRECT}}", text(context, AbstractC5844p.f26155r2, new String[0])).replace("{{STEP_COPY}}", text(context, AbstractC5844p.f26139n2, string)).replace("{{STEP_SUBMIT}}", text(context, AbstractC5844p.f26159s2, string2)).replace("{{STEP_DONE}}", text(context, AbstractC5844p.f26143o2, new String[0])).replace("{{TOKEN_LABEL}}", TextUtils.htmlEncode(string)).replace("{{SUBMIT}}", TextUtils.htmlEncode(string2)).replace(REPLACE_REFERENCE, str2).replace(REPLACE_LOGIN_URL, "https://id.twitch.tv/oauth2/authorize?client_id=l2wx7tow5m77hvmg883p3a985618os&redirect_uri=http://localhost&response_type=token&scope=chat:read+chat:edit+user:read:follows");
    }

    private static String text(Context context, int i8, String... strArr) {
        String strHtmlEncode = TextUtils.htmlEncode(context.getString(i8));
        if (strArr.length == 0) {
            return strHtmlEncode;
        }
        Object[] objArr = new Object[strArr.length];
        for (int i9 = 0; i9 < strArr.length; i9++) {
            objArr[i9] = "<b>" + TextUtils.htmlEncode(strArr[i9]) + "</b>";
        }
        return String.format(locale(context), strHtmlEncode, objArr);
    }

    public String login(HashMap map) {
        C4315a.f20153z = "text/html";
        return mHTML;
    }

    public static void loadhtml(Context context, String str) {
    }
}
