package p423t5;

import java.util.List;

/* JADX INFO: renamed from: t5.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C7335a extends AbstractC7356v {

    /* JADX INFO: renamed from: a */
    private final String f31799a;

    /* JADX INFO: renamed from: b */
    private final List f31800b;

    C7335a(String str, List list) {
        if (str == null) {
            throw new NullPointerException("Null userAgent");
        }
        this.f31799a = str;
        if (list == null) {
            throw new NullPointerException("Null usedDates");
        }
        this.f31800b = list;
    }

    @Override // p423t5.AbstractC7356v
    /* JADX INFO: renamed from: b */
    public List mo34573b() {
        return this.f31800b;
    }

    @Override // p423t5.AbstractC7356v
    /* JADX INFO: renamed from: c */
    public String mo34574c() {
        return this.f31799a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC7356v) {
            AbstractC7356v abstractC7356v = (AbstractC7356v) obj;
            if (this.f31799a.equals(abstractC7356v.mo34574c()) && this.f31800b.equals(abstractC7356v.mo34573b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f31799a.hashCode() ^ 1000003) * 1000003) ^ this.f31800b.hashCode();
    }

    public String toString() {
        return "HeartBeatResult{userAgent=" + this.f31799a + ", usedDates=" + this.f31800b + "}";
    }
}
