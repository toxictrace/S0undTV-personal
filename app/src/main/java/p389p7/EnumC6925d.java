package p389p7;

import java.util.concurrent.TimeUnit;
import p223Y6.AbstractC2981b;
import p223Y6.InterfaceC2980a;

/* JADX INFO: renamed from: p7.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC6925d {
    NANOSECONDS(TimeUnit.NANOSECONDS),
    MICROSECONDS(TimeUnit.MICROSECONDS),
    MILLISECONDS(TimeUnit.MILLISECONDS),
    SECONDS(TimeUnit.SECONDS),
    MINUTES(TimeUnit.MINUTES),
    HOURS(TimeUnit.HOURS),
    DAYS(TimeUnit.DAYS);


    /* JADX INFO: renamed from: w */
    private static final /* synthetic */ InterfaceC2980a f29967w = AbstractC2981b.m13799a(m32909b());

    /* JADX INFO: renamed from: n */
    private final TimeUnit f29968n;

    EnumC6925d(TimeUnit timeUnit) {
        this.f29968n = timeUnit;
    }

    /* JADX INFO: renamed from: f */
    public final TimeUnit m32910f() {
        return this.f29968n;
    }
}
