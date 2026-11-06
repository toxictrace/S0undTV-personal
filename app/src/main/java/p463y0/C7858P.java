package p463y0;

import java.util.Collections;
import java.util.List;
import p010B0.AbstractC0144e0;
import p095K4.AbstractC1451w;

/* JADX INFO: renamed from: y0.P */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7858P {

    /* JADX INFO: renamed from: c */
    private static final String f34545c = AbstractC0144e0.m337I0(0);

    /* JADX INFO: renamed from: d */
    private static final String f34546d = AbstractC0144e0.m337I0(1);

    /* JADX INFO: renamed from: a */
    public final C7857O f34547a;

    /* JADX INFO: renamed from: b */
    public final AbstractC1451w f34548b;

    public C7858P(C7857O c7857o, List list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= c7857o.f34540a)) {
            throw new IndexOutOfBoundsException();
        }
        this.f34547a = c7857o;
        this.f34548b = AbstractC1451w.m6729x(list);
    }

    /* JADX INFO: renamed from: a */
    public int m36881a() {
        return this.f34547a.f34542c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C7858P.class == obj.getClass()) {
            C7858P c7858p = (C7858P) obj;
            if (this.f34547a.equals(c7858p.f34547a) && this.f34548b.equals(c7858p.f34548b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f34547a.hashCode() + (this.f34548b.hashCode() * 31);
    }
}
