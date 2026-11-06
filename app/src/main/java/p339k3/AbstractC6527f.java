package p339k3;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import p348l3.InterfaceC6572b;

/* JADX INFO: renamed from: k3.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6527f extends AbstractC6532k implements InterfaceC6572b.a {

    /* JADX INFO: renamed from: u */
    private Animatable f28781u;

    public AbstractC6527f(ImageView imageView) {
        super(imageView);
    }

    /* JADX INFO: renamed from: p */
    private void m31899p(Object obj) {
        if (!(obj instanceof Animatable)) {
            this.f28781u = null;
            return;
        }
        Animatable animatable = (Animatable) obj;
        this.f28781u = animatable;
        animatable.start();
    }

    /* JADX INFO: renamed from: s */
    private void m31900s(Object obj) {
        mo31880r(obj);
        m31899p(obj);
    }

    @Override // p301g3.InterfaceC6191l
    /* JADX INFO: renamed from: b */
    public void mo23210b() {
        Animatable animatable = this.f28781u;
        if (animatable != null) {
            animatable.start();
        }
    }

    @Override // p339k3.AbstractC6522a, p339k3.InterfaceC6531j
    /* JADX INFO: renamed from: h */
    public void mo23215h(Drawable drawable) {
        super.mo23215h(drawable);
        m31900s(null);
        m31901q(drawable);
    }

    @Override // p301g3.InterfaceC6191l
    /* JADX INFO: renamed from: i */
    public void mo23216i() {
        Animatable animatable = this.f28781u;
        if (animatable != null) {
            animatable.stop();
        }
    }

    @Override // p339k3.InterfaceC6531j
    /* JADX INFO: renamed from: j */
    public void mo4256j(Object obj, InterfaceC6572b interfaceC6572b) {
        if (interfaceC6572b == null || !interfaceC6572b.mo32036a(obj, this)) {
            m31900s(obj);
        } else {
            m31899p(obj);
        }
    }

    @Override // p339k3.AbstractC6532k, p339k3.AbstractC6522a, p339k3.InterfaceC6531j
    /* JADX INFO: renamed from: k */
    public void mo23217k(Drawable drawable) {
        super.mo23217k(drawable);
        m31900s(null);
        m31901q(drawable);
    }

    @Override // p339k3.AbstractC6532k, p339k3.AbstractC6522a, p339k3.InterfaceC6531j
    /* JADX INFO: renamed from: n */
    public void mo4257n(Drawable drawable) {
        super.mo4257n(drawable);
        Animatable animatable = this.f28781u;
        if (animatable != null) {
            animatable.stop();
        }
        m31900s(null);
        m31901q(drawable);
    }

    /* JADX INFO: renamed from: q */
    public void m31901q(Drawable drawable) {
        ((ImageView) this.f28786n).setImageDrawable(drawable);
    }

    /* JADX INFO: renamed from: r */
    protected abstract void mo31880r(Object obj);
}
