package p194V4;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: V4.s */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2630s extends C2631t {

    /* JADX INFO: renamed from: n */
    private final List f11116n;

    public C2630s(List list) {
        super("Dependency cycle detected: " + Arrays.toString(list.toArray()));
        this.f11116n = list;
    }
}
