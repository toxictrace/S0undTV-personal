package p273d5;

import java.util.Map;
import p169S6.AbstractC2345G;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p402r2.AbstractC7121u;

/* JADX INFO: renamed from: d5.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5871c {

    /* JADX INFO: renamed from: a */
    private final String f26308a;

    /* JADX INFO: renamed from: b */
    private final long f26309b;

    /* JADX INFO: renamed from: c */
    private final Map f26310c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C5871c(String str, long j8) {
        this(str, j8, null, 4, null);
        AbstractC6232n.m31003e(str, "sessionId");
    }

    /* JADX INFO: renamed from: a */
    public final Map m29443a() {
        return this.f26310c;
    }

    /* JADX INFO: renamed from: b */
    public final String m29444b() {
        return this.f26308a;
    }

    /* JADX INFO: renamed from: c */
    public final long m29445c() {
        return this.f26309b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5871c)) {
            return false;
        }
        C5871c c5871c = (C5871c) obj;
        return AbstractC6232n.m30999a(this.f26308a, c5871c.f26308a) && this.f26309b == c5871c.f26309b && AbstractC6232n.m30999a(this.f26310c, c5871c.f26310c);
    }

    public int hashCode() {
        return (((this.f26308a.hashCode() * 31) + AbstractC7121u.m33552a(this.f26309b)) * 31) + this.f26310c.hashCode();
    }

    public String toString() {
        return "EventMetadata(sessionId=" + this.f26308a + ", timestamp=" + this.f26309b + ", additionalCustomKeys=" + this.f26310c + ')';
    }

    public C5871c(String str, long j8, Map map) {
        AbstractC6232n.m31003e(str, "sessionId");
        AbstractC6232n.m31003e(map, "additionalCustomKeys");
        this.f26308a = str;
        this.f26309b = j8;
        this.f26310c = map;
    }

    public /* synthetic */ C5871c(String str, long j8, Map map, int i8, AbstractC6226h abstractC6226h) {
        this(str, j8, (i8 & 4) != 0 ? AbstractC2345G.m10924i() : map);
    }
}
