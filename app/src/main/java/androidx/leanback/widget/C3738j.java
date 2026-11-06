package androidx.leanback.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.leanback.widget.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3738j extends AbstractC3741k0 {

    /* JADX INFO: renamed from: d */
    private Object f16942d;

    /* JADX INFO: renamed from: e */
    private Drawable f16943e;

    /* JADX INFO: renamed from: f */
    private boolean f16944f;

    /* JADX INFO: renamed from: g */
    private ArrayList f16945g;

    /* JADX INFO: renamed from: h */
    private AbstractC3729e0 f16946h;

    /* JADX INFO: renamed from: i */
    private AbstractC3712T f16947i;

    /* JADX INFO: renamed from: androidx.leanback.widget.j$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a {
        /* JADX INFO: renamed from: a */
        public abstract void mo18618a(C3738j c3738j);

        /* JADX INFO: renamed from: b */
        public abstract void mo18619b(C3738j c3738j);
    }

    public C3738j(Object obj) {
        super(null);
        this.f16944f = true;
        this.f16946h = new C3722b();
        this.f16947i = new C3724c(this.f16946h);
        this.f16942d = obj;
        m18608p();
    }

    /* JADX INFO: renamed from: p */
    private void m18608p() {
        if (this.f16942d == null) {
            throw new IllegalArgumentException("Object cannot be null");
        }
    }

    /* JADX INFO: renamed from: g */
    final void m18609g(a aVar) {
        if (this.f16945g == null) {
            this.f16945g = new ArrayList();
        } else {
            int i8 = 0;
            while (i8 < this.f16945g.size()) {
                a aVar2 = (a) ((WeakReference) this.f16945g.get(i8)).get();
                if (aVar2 == null) {
                    this.f16945g.remove(i8);
                } else if (aVar2 == aVar) {
                    return;
                } else {
                    i8++;
                }
            }
        }
        this.f16945g.add(new WeakReference(aVar));
    }

    /* JADX INFO: renamed from: h */
    public final AbstractC3712T m18610h() {
        return this.f16947i;
    }

    /* JADX INFO: renamed from: i */
    public final Drawable m18611i() {
        return this.f16943e;
    }

    /* JADX INFO: renamed from: j */
    public final Object m18612j() {
        return this.f16942d;
    }

    /* JADX INFO: renamed from: k */
    final void m18613k() {
        if (this.f16945g != null) {
            int i8 = 0;
            while (i8 < this.f16945g.size()) {
                a aVar = (a) ((WeakReference) this.f16945g.get(i8)).get();
                if (aVar == null) {
                    this.f16945g.remove(i8);
                } else {
                    aVar.mo18618a(this);
                    i8++;
                }
            }
        }
    }

    /* JADX INFO: renamed from: l */
    final void m18614l() {
        if (this.f16945g != null) {
            int i8 = 0;
            while (i8 < this.f16945g.size()) {
                a aVar = (a) ((WeakReference) this.f16945g.get(i8)).get();
                if (aVar == null) {
                    this.f16945g.remove(i8);
                } else {
                    aVar.mo18619b(this);
                    i8++;
                }
            }
        }
    }

    /* JADX INFO: renamed from: m */
    final void m18615m(a aVar) {
        if (this.f16945g != null) {
            int i8 = 0;
            while (i8 < this.f16945g.size()) {
                a aVar2 = (a) ((WeakReference) this.f16945g.get(i8)).get();
                if (aVar2 == null) {
                    this.f16945g.remove(i8);
                } else {
                    if (aVar2 == aVar) {
                        this.f16945g.remove(i8);
                        return;
                    }
                    i8++;
                }
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m18616n(AbstractC3712T abstractC3712T) {
        if (abstractC3712T != this.f16947i) {
            this.f16947i = abstractC3712T;
            if (abstractC3712T.m18477d() == null) {
                this.f16947i.m18487o(this.f16946h);
            }
            m18613k();
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m18617o(Context context, Bitmap bitmap) {
        this.f16943e = new BitmapDrawable(context.getResources(), bitmap);
        m18614l();
    }
}
