package p465y2;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import p084J2.AbstractC1287z;

/* JADX INFO: renamed from: y2.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7894b {

    /* JADX INFO: renamed from: a */
    private final List f35030a = new ArrayList();

    /* JADX INFO: renamed from: a */
    void m37159a(C7913u c7913u) {
        this.f35030a.add(c7913u);
    }

    /* JADX INFO: renamed from: b */
    public void m37160b(Path path) {
        for (int size = this.f35030a.size() - 1; size >= 0; size--) {
            AbstractC1287z.m5535b(path, (C7913u) this.f35030a.get(size));
        }
    }
}
