package p139P3;

import android.app.job.JobInfo;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import p058G3.EnumC0705e;
import p166S3.InterfaceC2331a;

/* JADX INFO: renamed from: P3.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1953f {

    /* JADX INFO: renamed from: P3.f$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a {

        /* JADX INFO: renamed from: a */
        private InterfaceC2331a f8350a;

        /* JADX INFO: renamed from: b */
        private Map f8351b = new HashMap();

        /* JADX INFO: renamed from: a */
        public a m9376a(EnumC0705e enumC0705e, b bVar) {
            this.f8351b.put(enumC0705e, bVar);
            return this;
        }

        /* JADX INFO: renamed from: b */
        public AbstractC1953f m9377b() {
            if (this.f8350a == null) {
                throw new NullPointerException("missing required property: clock");
            }
            if (this.f8351b.keySet().size() < EnumC0705e.values().length) {
                throw new IllegalStateException("Not all priorities have been configured");
            }
            Map map = this.f8351b;
            this.f8351b = new HashMap();
            return AbstractC1953f.m9370d(this.f8350a, map);
        }

        /* JADX INFO: renamed from: c */
        public a m9378c(InterfaceC2331a interfaceC2331a) {
            this.f8350a = interfaceC2331a;
            return this;
        }
    }

    /* JADX INFO: renamed from: P3.f$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class b {

        /* JADX INFO: renamed from: P3.f$b$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static abstract class a {
            /* JADX INFO: renamed from: a */
            public abstract b mo9360a();

            /* JADX INFO: renamed from: b */
            public abstract a mo9361b(long j8);

            /* JADX INFO: renamed from: c */
            public abstract a mo9362c(Set set);

            /* JADX INFO: renamed from: d */
            public abstract a mo9363d(long j8);
        }

        /* JADX INFO: renamed from: a */
        public static a m9379a() {
            return new C1950c.b().mo9362c(Collections.EMPTY_SET);
        }

        /* JADX INFO: renamed from: b */
        abstract long mo9357b();

        /* JADX INFO: renamed from: c */
        abstract Set mo9358c();

        /* JADX INFO: renamed from: d */
        abstract long mo9359d();
    }

    /* JADX INFO: renamed from: P3.f$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum c {
        NETWORK_UNMETERED,
        DEVICE_IDLE,
        DEVICE_CHARGING
    }

    /* JADX INFO: renamed from: a */
    private long m9368a(int i8, long j8) {
        int i9 = i8 - 1;
        return (long) (Math.pow(3.0d, i9) * j8 * Math.max(1.0d, Math.log(10000.0d) / Math.log((j8 > 1 ? j8 : 2L) * ((long) i9))));
    }

    /* JADX INFO: renamed from: b */
    public static a m9369b() {
        return new a();
    }

    /* JADX INFO: renamed from: d */
    static AbstractC1953f m9370d(InterfaceC2331a interfaceC2331a, Map map) {
        return new C1949b(interfaceC2331a, map);
    }

    /* JADX INFO: renamed from: f */
    public static AbstractC1953f m9371f(InterfaceC2331a interfaceC2331a) {
        return m9369b().m9376a(EnumC0705e.DEFAULT, b.m9379a().mo9361b(30000L).mo9363d(86400000L).mo9360a()).m9376a(EnumC0705e.HIGHEST, b.m9379a().mo9361b(1000L).mo9363d(86400000L).mo9360a()).m9376a(EnumC0705e.VERY_LOW, b.m9379a().mo9361b(86400000L).mo9363d(86400000L).mo9362c(m9372i(c.DEVICE_IDLE)).mo9360a()).m9378c(interfaceC2331a).m9377b();
    }

    /* JADX INFO: renamed from: i */
    private static Set m9372i(Object... objArr) {
        return Collections.unmodifiableSet(new HashSet(Arrays.asList(objArr)));
    }

    /* JADX INFO: renamed from: j */
    private void m9373j(JobInfo.Builder builder, Set set) {
        if (set.contains(c.NETWORK_UNMETERED)) {
            builder.setRequiredNetworkType(2);
        } else {
            builder.setRequiredNetworkType(1);
        }
        if (set.contains(c.DEVICE_CHARGING)) {
            builder.setRequiresCharging(true);
        }
        if (set.contains(c.DEVICE_IDLE)) {
            builder.setRequiresDeviceIdle(true);
        }
    }

    /* JADX INFO: renamed from: c */
    public JobInfo.Builder m9374c(JobInfo.Builder builder, EnumC0705e enumC0705e, long j8, int i8) {
        builder.setMinimumLatency(m9375g(enumC0705e, j8, i8));
        m9373j(builder, ((b) mo9356h().get(enumC0705e)).mo9358c());
        return builder;
    }

    /* JADX INFO: renamed from: e */
    abstract InterfaceC2331a mo9355e();

    /* JADX INFO: renamed from: g */
    public long m9375g(EnumC0705e enumC0705e, long j8, int i8) {
        long jMo10864a = j8 - mo9355e().mo10864a();
        b bVar = (b) mo9356h().get(enumC0705e);
        return Math.min(Math.max(m9368a(i8, bVar.mo9357b()), jMo10864a), bVar.mo9359d());
    }

    /* JADX INFO: renamed from: h */
    abstract Map mo9356h();
}
