package androidx.transition;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: androidx.transition.x */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C4173x {

    /* JADX INFO: renamed from: b */
    public View f19499b;

    /* JADX INFO: renamed from: a */
    public final Map f19498a = new HashMap();

    /* JADX INFO: renamed from: c */
    final ArrayList f19500c = new ArrayList();

    public C4173x(View view) {
        this.f19499b = view;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C4173x)) {
            return false;
        }
        C4173x c4173x = (C4173x) obj;
        return this.f19499b == c4173x.f19499b && this.f19498a.equals(c4173x.f19498a);
    }

    public int hashCode() {
        return (this.f19499b.hashCode() * 31) + this.f19498a.hashCode();
    }

    public String toString() {
        String str = (("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.f19499b + "\n") + "    values:";
        for (String str2 : this.f19498a.keySet()) {
            str = str + "    " + str2 + ": " + this.f19498a.get(str2) + "\n";
        }
        return str;
    }
}
