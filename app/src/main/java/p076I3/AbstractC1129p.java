package p076I3;

import android.util.Base64;
import p058G3.EnumC0705e;

/* JADX INFO: renamed from: I3.p */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1129p {

    /* JADX INFO: renamed from: I3.p$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class a {
        /* JADX INFO: renamed from: a */
        public abstract AbstractC1129p mo5034a();

        /* JADX INFO: renamed from: b */
        public abstract a mo5035b(String str);

        /* JADX INFO: renamed from: c */
        public abstract a mo5036c(byte[] bArr);

        /* JADX INFO: renamed from: d */
        public abstract a mo5037d(EnumC0705e enumC0705e);
    }

    /* JADX INFO: renamed from: a */
    public static a m5065a() {
        return new C1117d.b().mo5037d(EnumC0705e.DEFAULT);
    }

    /* JADX INFO: renamed from: b */
    public abstract String mo5031b();

    /* JADX INFO: renamed from: c */
    public abstract byte[] mo5032c();

    /* JADX INFO: renamed from: d */
    public abstract EnumC0705e mo5033d();

    /* JADX INFO: renamed from: e */
    public boolean m5066e() {
        return mo5032c() != null;
    }

    /* JADX INFO: renamed from: f */
    public AbstractC1129p m5067f(EnumC0705e enumC0705e) {
        return m5065a().mo5035b(mo5031b()).mo5037d(enumC0705e).mo5036c(mo5032c()).mo5034a();
    }

    public final String toString() {
        return String.format("TransportContext(%s, %s, %s)", mo5031b(), mo5033d(), mo5032c() == null ? "" : Base64.encodeToString(mo5032c(), 2));
    }
}
