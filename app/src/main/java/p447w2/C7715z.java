package p447w2;

import java.util.Arrays;

/* JADX INFO: renamed from: w2.z */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7715z {

    /* JADX INFO: renamed from: a */
    private final Object f33137a;

    /* JADX INFO: renamed from: b */
    private final Throwable f33138b;

    public C7715z(Object obj) {
        this.f33137a = obj;
        this.f33138b = null;
    }

    /* JADX INFO: renamed from: a */
    public Throwable m35446a() {
        return this.f33138b;
    }

    /* JADX INFO: renamed from: b */
    public Object m35447b() {
        return this.f33137a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7715z)) {
            return false;
        }
        C7715z c7715z = (C7715z) obj;
        if (m35447b() != null && m35447b().equals(c7715z.m35447b())) {
            return true;
        }
        if (m35446a() == null || c7715z.m35446a() == null) {
            return false;
        }
        return m35446a().toString().equals(m35446a().toString());
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{m35447b(), m35446a()});
    }

    public C7715z(Throwable th) {
        this.f33138b = th;
        this.f33137a = null;
    }
}
