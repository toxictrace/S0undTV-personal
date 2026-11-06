package p320i2;

import android.app.Notification;

/* JADX INFO: renamed from: i2.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6329k {

    /* JADX INFO: renamed from: a */
    private final int f28152a;

    /* JADX INFO: renamed from: b */
    private final int f28153b;

    /* JADX INFO: renamed from: c */
    private final Notification f28154c;

    public C6329k(int i8, Notification notification, int i9) {
        this.f28152a = i8;
        this.f28154c = notification;
        this.f28153b = i9;
    }

    /* JADX INFO: renamed from: a */
    public int m31309a() {
        return this.f28153b;
    }

    /* JADX INFO: renamed from: b */
    public Notification m31310b() {
        return this.f28154c;
    }

    /* JADX INFO: renamed from: c */
    public int m31311c() {
        return this.f28152a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C6329k.class != obj.getClass()) {
            return false;
        }
        C6329k c6329k = (C6329k) obj;
        if (this.f28152a == c6329k.f28152a && this.f28153b == c6329k.f28153b) {
            return this.f28154c.equals(c6329k.f28154c);
        }
        return false;
    }

    public int hashCode() {
        return (((this.f28152a * 31) + this.f28153b) * 31) + this.f28154c.hashCode();
    }

    public String toString() {
        return "ForegroundInfo{mNotificationId=" + this.f28152a + ", mForegroundServiceType=" + this.f28153b + ", mNotification=" + this.f28154c + '}';
    }
}
