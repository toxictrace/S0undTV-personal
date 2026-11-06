package p239a4;

import android.util.Log;

/* JADX INFO: renamed from: a4.X */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3232X {

    /* JADX INFO: renamed from: a */
    private Object f13097a;

    /* JADX INFO: renamed from: b */
    private boolean f13098b = false;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ AbstractC3239c f13099c;

    public AbstractC3232X(AbstractC3239c abstractC3239c, Object obj) {
        this.f13099c = abstractC3239c;
        this.f13097a = obj;
    }

    /* JADX INFO: renamed from: a */
    protected abstract void mo14502a(Object obj);

    /* JADX INFO: renamed from: b */
    protected abstract void mo14503b();

    /* JADX INFO: renamed from: c */
    public final void m14517c() {
        Object obj;
        synchronized (this) {
            try {
                obj = this.f13097a;
                if (this.f13098b) {
                    Log.w("GmsClient", "Callback proxy " + toString() + " being reused. This is not safe.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (obj != null) {
            mo14502a(obj);
        }
        synchronized (this) {
            this.f13098b = true;
        }
        m14519e();
    }

    /* JADX INFO: renamed from: d */
    public final void m14518d() {
        synchronized (this) {
            this.f13097a = null;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m14519e() {
        m14518d();
        synchronized (this.f13099c.f13129r) {
            this.f13099c.f13129r.remove(this);
        }
    }
}
