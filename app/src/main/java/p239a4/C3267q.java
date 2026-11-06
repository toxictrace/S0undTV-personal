package p239a4;

import android.content.Context;
import android.content.res.Resources;
import p211X3.AbstractC2849p;

/* JADX INFO: renamed from: a4.q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3267q {

    /* JADX INFO: renamed from: a */
    private final Resources f13236a;

    /* JADX INFO: renamed from: b */
    private final String f13237b;

    public C3267q(Context context) {
        AbstractC3261n.m14643j(context);
        Resources resources = context.getResources();
        this.f13236a = resources;
        this.f13237b = resources.getResourcePackageName(AbstractC2849p.f11898a);
    }

    /* JADX INFO: renamed from: a */
    public String m14659a(String str) {
        int identifier = this.f13236a.getIdentifier(str, "string", this.f13237b);
        if (identifier == 0) {
            return null;
        }
        return this.f13236a.getString(identifier);
    }
}
