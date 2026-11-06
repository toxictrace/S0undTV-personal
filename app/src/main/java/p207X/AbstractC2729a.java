package p207X;

import android.content.Context;
import java.io.File;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: X.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2729a {
    /* JADX INFO: renamed from: a */
    public static final File m12814a(Context context, String str) {
        AbstractC6232n.m31003e(context, "<this>");
        AbstractC6232n.m31003e(str, "fileName");
        return new File(context.getApplicationContext().getFilesDir(), "datastore/" + str);
    }
}
