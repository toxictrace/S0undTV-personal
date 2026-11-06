package p314h6;

import java.util.Objects;
import p304g6.C6208b;
import p304g6.C6209c;

/* JADX INFO: renamed from: h6.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6278b {

    /* JADX INFO: renamed from: a */
    private final C6208b f28026a;

    /* JADX INFO: renamed from: b */
    private final C6208b f28027b;

    /* JADX INFO: renamed from: c */
    private final C6209c f28028c;

    C6278b(C6208b c6208b, C6208b c6208b2, C6209c c6209c) {
        this.f28026a = c6208b;
        this.f28027b = c6208b2;
        this.f28028c = c6209c;
    }

    /* JADX INFO: renamed from: a */
    C6209c m31181a() {
        return this.f28028c;
    }

    /* JADX INFO: renamed from: b */
    C6208b m31182b() {
        return this.f28026a;
    }

    /* JADX INFO: renamed from: c */
    C6208b m31183c() {
        return this.f28027b;
    }

    /* JADX INFO: renamed from: d */
    boolean m31184d() {
        return this.f28027b == null;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C6278b)) {
            return false;
        }
        C6278b c6278b = (C6278b) obj;
        return Objects.equals(this.f28026a, c6278b.f28026a) && Objects.equals(this.f28027b, c6278b.f28027b) && Objects.equals(this.f28028c, c6278b.f28028c);
    }

    public int hashCode() {
        return (Objects.hashCode(this.f28026a) ^ Objects.hashCode(this.f28027b)) ^ Objects.hashCode(this.f28028c);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[ ");
        sb.append(this.f28026a);
        sb.append(" , ");
        sb.append(this.f28027b);
        sb.append(" : ");
        C6209c c6209c = this.f28028c;
        sb.append(c6209c == null ? "null" : Integer.valueOf(c6209c.m30938c()));
        sb.append(" ]");
        return sb.toString();
    }
}
