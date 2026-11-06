package p460x6;

import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: renamed from: x6.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7803o {

    /* JADX INFO: renamed from: a */
    private static ArrayList f33973a;

    /* JADX INFO: renamed from: a */
    public static ArrayList m36399a() {
        return f33973a;
    }

    /* JADX INFO: renamed from: b */
    public static String m36400b() {
        return f33973a.size() > 0 ? TextUtils.join(", ", f33973a) : "";
    }

    /* JADX INFO: renamed from: c */
    public static void m36401c() {
        ArrayList arrayList = new ArrayList();
        f33973a = arrayList;
        arrayList.add("Nightbot");
        f33973a.add("Moobot");
        f33973a.add("StreamElements");
        f33973a.add("CalvinDotEXE");
        f33973a.add("Streamlabs");
    }
}
