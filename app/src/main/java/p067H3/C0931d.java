package p067H3;

import java.util.List;

/* JADX INFO: renamed from: H3.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C0931d extends AbstractC0941n {

    /* JADX INFO: renamed from: a */
    private final List f3673a;

    C0931d(List list) {
        if (list == null) {
            throw new NullPointerException("Null logRequests");
        }
        this.f3673a = list;
    }

    @Override // p067H3.AbstractC0941n
    /* JADX INFO: renamed from: c */
    public List mo4084c() {
        return this.f3673a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC0941n) {
            return this.f3673a.equals(((AbstractC0941n) obj).mo4084c());
        }
        return false;
    }

    public int hashCode() {
        return this.f3673a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "BatchedLogRequest{logRequests=" + this.f3673a + "}";
    }
}
