package p215X7;

import android.util.Log;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.logging.Level;
import java.util.logging.Logger;
import p089J7.C1332D;
import p125N7.C1762d;
import p169S6.AbstractC2345G;
import p179T7.C2482f;
import p305g7.AbstractC6232n;
import p379o7.AbstractC6817n;

/* JADX INFO: renamed from: X7.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2880h {

    /* JADX INFO: renamed from: a */
    public static final C2880h f11940a = new C2880h();

    /* JADX INFO: renamed from: b */
    private static final CopyOnWriteArraySet f11941b = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: c */
    private static final Map f11942c;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Package r8 = C1332D.class.getPackage();
        String name = r8 != null ? r8.getName() : null;
        if (name != null) {
            linkedHashMap.put(name, "OkHttp");
        }
        linkedHashMap.put(C1332D.class.getName(), "okhttp.OkHttpClient");
        linkedHashMap.put(C2482f.class.getName(), "okhttp.Http2");
        linkedHashMap.put(C1762d.class.getName(), "okhttp.TaskRunner");
        linkedHashMap.put("okhttp3.mockwebserver.MockWebServer", "okhttp.MockWebServer");
        f11942c = AbstractC2345G.m10934s(linkedHashMap);
    }

    private C2880h() {
    }

    /* JADX INFO: renamed from: c */
    private final void m13437c(String str, String str2) {
        Level level;
        Logger logger = Logger.getLogger(str);
        if (f11941b.add(logger)) {
            logger.setUseParentHandlers(false);
            if (Log.isLoggable(str2, 3)) {
                level = Level.FINE;
            } else {
                level = Log.isLoggable(str2, 4) ? Level.INFO : Level.WARNING;
            }
            logger.setLevel(level);
            logger.addHandler(C2881i.f11943a);
        }
    }

    /* JADX INFO: renamed from: d */
    private final String m13438d(String str) {
        String str2 = (String) f11942c.get(str);
        return str2 == null ? AbstractC6817n.m32563a1(str, 23) : str2;
    }

    /* JADX INFO: renamed from: a */
    public final void m13439a(String str, int i8, String str2, Throwable th) {
        int iMin;
        AbstractC6232n.m31003e(str, "loggerName");
        AbstractC6232n.m31003e(str2, "message");
        String strM13438d = m13438d(str);
        if (Log.isLoggable(strM13438d, i8)) {
            if (th != null) {
                str2 = str2 + '\n' + Log.getStackTraceString(th);
            }
            String str3 = str2;
            int length = str3.length();
            int i9 = 0;
            while (i9 < length) {
                int iE0 = AbstractC6817n.m32539e0(str3, '\n', i9, false, 4, null);
                if (iE0 == -1) {
                    iE0 = length;
                }
                while (true) {
                    iMin = Math.min(iE0, i9 + 4000);
                    String strSubstring = str3.substring(i9, iMin);
                    AbstractC6232n.m31002d(strSubstring, "substring(...)");
                    Log.println(i8, strM13438d, strSubstring);
                    if (iMin >= iE0) {
                        break;
                    } else {
                        i9 = iMin;
                    }
                }
                i9 = iMin + 1;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m13440b() {
        try {
            for (Map.Entry entry : f11942c.entrySet()) {
                m13437c((String) entry.getKey(), (String) entry.getValue());
            }
        } catch (RuntimeException e9) {
            System.err.println("Possibly running android unit test without robolectric");
            e9.printStackTrace();
        } catch (UnsatisfiedLinkError e10) {
            System.err.println("Possibly running android unit test without robolectric");
            e10.printStackTrace();
        }
    }
}
