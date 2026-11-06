package p329j2;

import android.content.Context;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import p160R6.AbstractC2287s;
import p160R6.C2282n;
import p169S6.AbstractC2345G;
import p305g7.AbstractC6232n;
import p320i2.AbstractC6340v;
import p352l7.AbstractC6584d;

/* JADX INFO: renamed from: j2.J */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6420J {

    /* JADX INFO: renamed from: a */
    public static final C6420J f28386a = new C6420J();

    private C6420J() {
    }

    /* JADX INFO: renamed from: c */
    private final File m31545c(Context context) {
        return new File(C6436a.f28472a.m31635a(context), "androidx.work.workdb");
    }

    /* JADX INFO: renamed from: d */
    public static final void m31546d(Context context) {
        AbstractC6232n.m31003e(context, "context");
        C6420J c6420j = f28386a;
        if (c6420j.m31548b(context).exists()) {
            AbstractC6340v.m31329e().mo31332a(AbstractC6421K.f28387a, "Migrating WorkDatabase to the no-backup directory");
            for (Map.Entry entry : c6420j.m31549e(context).entrySet()) {
                File file = (File) entry.getKey();
                File file2 = (File) entry.getValue();
                if (file.exists()) {
                    if (file2.exists()) {
                        AbstractC6340v.m31329e().mo31339k(AbstractC6421K.f28387a, "Over-writing contents of " + file2);
                    }
                    AbstractC6340v.m31329e().mo31332a(AbstractC6421K.f28387a, file.renameTo(file2) ? "Migrated " + file + "to " + file2 : "Renaming " + file + " to " + file2 + " failed");
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final File m31547a(Context context) {
        AbstractC6232n.m31003e(context, "context");
        return m31545c(context);
    }

    /* JADX INFO: renamed from: b */
    public final File m31548b(Context context) {
        AbstractC6232n.m31003e(context, "context");
        File databasePath = context.getDatabasePath("androidx.work.workdb");
        AbstractC6232n.m31002d(databasePath, "context.getDatabasePath(WORK_DATABASE_NAME)");
        return databasePath;
    }

    /* JADX INFO: renamed from: e */
    public final Map m31549e(Context context) {
        AbstractC6232n.m31003e(context, "context");
        File fileM31548b = m31548b(context);
        File fileM31547a = m31547a(context);
        String[] strArr = AbstractC6421K.f28388b;
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC6584d.m32088b(AbstractC2345G.m10920e(strArr.length), 16));
        for (String str : strArr) {
            C2282n c2282nM10704a = AbstractC2287s.m10704a(new File(fileM31548b.getPath() + str), new File(fileM31547a.getPath() + str));
            linkedHashMap.put(c2282nM10704a.m10691c(), c2282nM10704a.m10692d());
        }
        return AbstractC2345G.m10929n(linkedHashMap, AbstractC2287s.m10704a(fileM31548b, fileM31547a));
    }
}
