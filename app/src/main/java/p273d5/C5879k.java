package p273d5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p221Y4.C2969g;

/* JADX INFO: renamed from: d5.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C5879k {

    /* JADX INFO: renamed from: a */
    private final List f26346a = new ArrayList();

    /* JADX INFO: renamed from: b */
    private final int f26347b;

    public C5879k(int i8) {
        this.f26347b = i8;
    }

    /* JADX INFO: renamed from: a */
    public List m29517a() {
        List listM29518b = m29518b();
        ArrayList arrayList = new ArrayList();
        for (int i8 = 0; i8 < listM29518b.size(); i8++) {
            arrayList.add(((AbstractC5878j) listM29518b.get(i8)).m29516h());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public synchronized List m29518b() {
        return Collections.unmodifiableList(new ArrayList(this.f26346a));
    }

    /* JADX INFO: renamed from: c */
    public synchronized boolean m29519c(List list) {
        this.f26346a.clear();
        if (list.size() <= this.f26347b) {
            return this.f26346a.addAll(list);
        }
        C2969g.m13753f().m13762k("Ignored 0 entries when adding rollout assignments. Maximum allowable: " + this.f26347b);
        return this.f26346a.addAll(list.subList(0, this.f26347b));
    }
}
