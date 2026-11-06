package pl.droidsonroids.gif;

import android.graphics.drawable.Drawable;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: pl.droidsonroids.gif.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C6932f implements Drawable.Callback {

    /* JADX INFO: renamed from: n */
    private final CopyOnWriteArrayList f30020n = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: o */
    private final boolean f30021o;

    /* JADX INFO: renamed from: pl.droidsonroids.gif.f$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a extends WeakReference {
        a(Drawable.Callback callback) {
            super(callback);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && a.class == obj.getClass() && get() == ((a) obj).get();
        }

        public int hashCode() {
            Drawable.Callback callback = (Drawable.Callback) get();
            if (callback != null) {
                return callback.hashCode();
            }
            return 0;
        }
    }

    public C6932f(boolean z8) {
        this.f30021o = z8;
    }

    /* JADX INFO: renamed from: a */
    public void m32950a(Drawable.Callback callback) {
        for (int i8 = 0; i8 < this.f30020n.size(); i8++) {
            a aVar = (a) this.f30020n.get(i8);
            if (((Drawable.Callback) aVar.get()) == null) {
                this.f30020n.remove(aVar);
            }
        }
        this.f30020n.addIfAbsent(new a(callback));
    }

    /* JADX INFO: renamed from: b */
    public void m32951b(Drawable.Callback callback) {
        for (int i8 = 0; i8 < this.f30020n.size(); i8++) {
            a aVar = (a) this.f30020n.get(i8);
            Drawable.Callback callback2 = (Drawable.Callback) aVar.get();
            if (callback2 == null || callback2 == callback) {
                this.f30020n.remove(aVar);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        for (int i8 = 0; i8 < this.f30020n.size(); i8++) {
            a aVar = (a) this.f30020n.get(i8);
            Drawable.Callback callback = (Drawable.Callback) aVar.get();
            if (callback == null) {
                this.f30020n.remove(aVar);
            } else if (this.f30021o && (callback instanceof View)) {
                ((View) callback).invalidate();
            } else {
                callback.invalidateDrawable(drawable);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j8) {
        for (int i8 = 0; i8 < this.f30020n.size(); i8++) {
            a aVar = (a) this.f30020n.get(i8);
            Drawable.Callback callback = (Drawable.Callback) aVar.get();
            if (callback != null) {
                callback.scheduleDrawable(drawable, runnable, j8);
            } else {
                this.f30020n.remove(aVar);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        for (int i8 = 0; i8 < this.f30020n.size(); i8++) {
            a aVar = (a) this.f30020n.get(i8);
            Drawable.Callback callback = (Drawable.Callback) aVar.get();
            if (callback != null) {
                callback.unscheduleDrawable(drawable, runnable);
            } else {
                this.f30020n.remove(aVar);
            }
        }
    }
}
