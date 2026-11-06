package androidx.leanback.widget;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import p354m0.AbstractC6598i;

/* JADX INFO: renamed from: androidx.leanback.widget.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3736i extends AbstractC3727d0 {

    /* JADX INFO: renamed from: androidx.leanback.widget.i$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a extends AbstractC3727d0.a {

        /* JADX INFO: renamed from: p */
        protected AbstractC3764u f16939p;

        /* JADX INFO: renamed from: q */
        protected AbstractC3764u.d f16940q;

        /* JADX INFO: renamed from: r */
        private boolean f16941r;

        public a(View view) {
            super(view);
        }

        /* JADX INFO: renamed from: b */
        public boolean m18603b() {
            return this.f16941r;
        }

        /* JADX INFO: renamed from: c */
        public void m18604c(boolean z8) {
            this.f16941r = z8;
        }
    }

    @Override // androidx.leanback.widget.AbstractC3727d0
    /* JADX INFO: renamed from: c */
    public void mo4192c(AbstractC3727d0.a aVar, Object obj) {
        C3738j c3738j = (C3738j) obj;
        ImageView imageView = (ImageView) aVar.f16892n;
        imageView.setImageDrawable(c3738j.m18611i());
        a aVar2 = (a) aVar;
        if (m18600k(aVar2, c3738j)) {
            if (aVar2.m18603b()) {
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                layoutParams.width = c3738j.m18611i().getIntrinsicWidth();
                layoutParams.height = c3738j.m18611i().getIntrinsicHeight();
                if (imageView.getMaxWidth() > 0 || imageView.getMaxHeight() > 0) {
                    float maxHeight = 1.0f;
                    float maxWidth = (imageView.getMaxWidth() <= 0 || layoutParams.width <= imageView.getMaxWidth()) ? 1.0f : imageView.getMaxWidth() / layoutParams.width;
                    if (imageView.getMaxHeight() > 0 && layoutParams.height > imageView.getMaxHeight()) {
                        maxHeight = imageView.getMaxHeight() / layoutParams.height;
                    }
                    float fMin = Math.min(maxWidth, maxHeight);
                    layoutParams.width = (int) (layoutParams.width * fMin);
                    layoutParams.height = (int) (layoutParams.height * fMin);
                }
                imageView.setLayoutParams(layoutParams);
            }
            aVar2.f16939p.m18740O(aVar2.f16940q);
        }
    }

    @Override // androidx.leanback.widget.AbstractC3727d0
    /* JADX INFO: renamed from: e */
    public AbstractC3727d0.a mo4194e(ViewGroup viewGroup) {
        View viewM18601l = m18601l(viewGroup);
        a aVar = new a(viewM18601l);
        ViewGroup.LayoutParams layoutParams = viewM18601l.getLayoutParams();
        aVar.m18604c(layoutParams.width == -2 && layoutParams.height == -2);
        return aVar;
    }

    /* JADX INFO: renamed from: k */
    public boolean m18600k(a aVar, C3738j c3738j) {
        return (c3738j == null || c3738j.m18611i() == null) ? false : true;
    }

    /* JADX INFO: renamed from: l */
    public View m18601l(ViewGroup viewGroup) {
        return LayoutInflater.from(viewGroup.getContext()).inflate(AbstractC6598i.f29186h, viewGroup, false);
    }

    /* JADX INFO: renamed from: m */
    public void m18602m(a aVar, AbstractC3764u.d dVar, AbstractC3764u abstractC3764u) {
        aVar.f16940q = dVar;
        aVar.f16939p = abstractC3764u;
    }

    @Override // androidx.leanback.widget.AbstractC3727d0
    /* JADX INFO: renamed from: f */
    public void mo4195f(AbstractC3727d0.a aVar) {
    }
}
