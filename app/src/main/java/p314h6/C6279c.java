package p314h6;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: h6.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6279c {

    /* JADX INFO: renamed from: a */
    private final List f28029a;

    /* JADX INFO: renamed from: b */
    private final int f28030b;

    C6279c(List list, int i8) {
        this.f28029a = new ArrayList(list);
        this.f28030b = i8;
    }

    /* JADX INFO: renamed from: a */
    List m31185a() {
        return this.f28029a;
    }

    /* JADX INFO: renamed from: b */
    int m31186b() {
        return this.f28030b;
    }

    /* JADX INFO: renamed from: c */
    boolean m31187c(List list) {
        return this.f28029a.equals(list);
    }

    public boolean equals(Object obj) {
        if (obj instanceof C6279c) {
            return this.f28029a.equals(((C6279c) obj).f28029a);
        }
        return false;
    }

    public int hashCode() {
        return this.f28029a.hashCode();
    }

    public String toString() {
        return "{ " + this.f28029a + " }";
    }
}
