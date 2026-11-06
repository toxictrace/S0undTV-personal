package pl.droidsonroids.gif;

import android.os.SystemClock;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: pl.droidsonroids.gif.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
class C6933g extends AbstractRunnableC6934h {
    C6933g(C6927a c6927a) {
        super(c6927a);
    }

    @Override // pl.droidsonroids.gif.AbstractRunnableC6934h
    /* JADX INFO: renamed from: a */
    public void mo32942a() {
        C6927a c6927a = this.f30022n;
        long jM32925m = c6927a.f29983t.m32925m(c6927a.f29982s);
        if (jM32925m >= 0) {
            this.f30022n.f29979p = SystemClock.uptimeMillis() + jM32925m;
            if (this.f30022n.isVisible() && this.f30022n.f29978o) {
                C6927a c6927a2 = this.f30022n;
                if (!c6927a2.f29988y) {
                    c6927a2.f29977n.remove(this);
                    C6927a c6927a3 = this.f30022n;
                    c6927a3.f29974C = c6927a3.f29977n.schedule(this, jM32925m, TimeUnit.MILLISECONDS);
                }
            }
            if (!this.f30022n.f29984u.isEmpty() && this.f30022n.m32935b() == this.f30022n.f29983t.m32920h() - 1) {
                C6927a c6927a4 = this.f30022n;
                c6927a4.f29989z.sendEmptyMessageAtTime(c6927a4.m32936c(), this.f30022n.f29979p);
            }
        } else {
            C6927a c6927a5 = this.f30022n;
            c6927a5.f29979p = Long.MIN_VALUE;
            c6927a5.f29978o = false;
        }
        if (!this.f30022n.isVisible() || this.f30022n.f29989z.hasMessages(-1)) {
            return;
        }
        this.f30022n.f29989z.sendEmptyMessageAtTime(-1, 0L);
    }
}
