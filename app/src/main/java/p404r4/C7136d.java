package p404r4;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;

/* JADX INFO: renamed from: r4.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7136d {

    /* JADX INFO: renamed from: a */
    private long f31098a;

    /* JADX INFO: renamed from: b */
    private long f31099b;

    /* JADX INFO: renamed from: c */
    private TimeInterpolator f31100c;

    /* JADX INFO: renamed from: d */
    private int f31101d;

    /* JADX INFO: renamed from: e */
    private int f31102e;

    public C7136d(long j8, long j9) {
        this.f31100c = null;
        this.f31101d = 0;
        this.f31102e = 1;
        this.f31098a = j8;
        this.f31099b = j9;
    }

    /* JADX INFO: renamed from: a */
    static C7136d m33639a(ValueAnimator valueAnimator) {
        C7136d c7136d = new C7136d(valueAnimator.getStartDelay(), valueAnimator.getDuration(), valueAnimator.getInterpolator());
        c7136d.f31101d = valueAnimator.getRepeatCount();
        c7136d.f31102e = valueAnimator.getRepeatMode();
        return c7136d;
    }

    /* JADX INFO: renamed from: b */
    public long m33640b() {
        return this.f31098a;
    }

    /* JADX INFO: renamed from: c */
    public long m33641c() {
        return this.f31099b;
    }

    /* JADX INFO: renamed from: d */
    public TimeInterpolator m33642d() {
        TimeInterpolator timeInterpolator = this.f31100c;
        return timeInterpolator != null ? timeInterpolator : AbstractC7133a.f31092b;
    }

    /* JADX INFO: renamed from: e */
    public int m33643e() {
        return this.f31101d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7136d)) {
            return false;
        }
        C7136d c7136d = (C7136d) obj;
        if (m33640b() == c7136d.m33640b() && m33641c() == c7136d.m33641c() && m33643e() == c7136d.m33643e() && m33644f() == c7136d.m33644f()) {
            return m33642d().getClass().equals(c7136d.m33642d().getClass());
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public int m33644f() {
        return this.f31102e;
    }

    public int hashCode() {
        return (((((((((int) (m33640b() ^ (m33640b() >>> 32))) * 31) + ((int) (m33641c() ^ (m33641c() >>> 32)))) * 31) + m33642d().getClass().hashCode()) * 31) + m33643e()) * 31) + m33644f();
    }

    public String toString() {
        return '\n' + getClass().getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " delay: " + m33640b() + " duration: " + m33641c() + " interpolator: " + m33642d().getClass() + " repeatCount: " + m33643e() + " repeatMode: " + m33644f() + "}\n";
    }

    public C7136d(long j8, long j9, TimeInterpolator timeInterpolator) {
        this.f31101d = 0;
        this.f31102e = 1;
        this.f31098a = j8;
        this.f31099b = j9;
        this.f31100c = timeInterpolator;
    }
}
