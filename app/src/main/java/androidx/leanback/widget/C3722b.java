package androidx.leanback.widget;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import p354m0.AbstractC6593d;
import p354m0.AbstractC6596g;
import p354m0.AbstractC6598i;

/* JADX INFO: renamed from: androidx.leanback.widget.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C3722b extends AbstractC3729e0 {

    /* JADX INFO: renamed from: a */
    private final AbstractC3727d0 f16841a;

    /* JADX INFO: renamed from: b */
    private final AbstractC3727d0 f16842b;

    /* JADX INFO: renamed from: c */
    private final AbstractC3727d0[] f16843c;

    /* JADX INFO: renamed from: androidx.leanback.widget.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static abstract class a extends AbstractC3727d0 {
        a() {
        }

        @Override // androidx.leanback.widget.AbstractC3727d0
        /* JADX INFO: renamed from: c */
        public void mo4192c(AbstractC3727d0.a aVar, Object obj) {
            C3720a c3720a = (C3720a) obj;
            b bVar = (b) aVar;
            bVar.f16844p = c3720a;
            Drawable drawableM18526a = c3720a.m18526a();
            if (drawableM18526a != null) {
                bVar.f16892n.setPaddingRelative(bVar.f16892n.getResources().getDimensionPixelSize(AbstractC6593d.f29031c), 0, bVar.f16892n.getResources().getDimensionPixelSize(AbstractC6593d.f29030b), 0);
            } else {
                int dimensionPixelSize = bVar.f16892n.getResources().getDimensionPixelSize(AbstractC6593d.f29029a);
                bVar.f16892n.setPaddingRelative(dimensionPixelSize, 0, dimensionPixelSize, 0);
            }
            if (bVar.f16846r == 1) {
                bVar.f16845q.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, drawableM18526a, (Drawable) null);
            } else {
                bVar.f16845q.setCompoundDrawablesWithIntrinsicBounds(drawableM18526a, (Drawable) null, (Drawable) null, (Drawable) null);
            }
        }

        @Override // androidx.leanback.widget.AbstractC3727d0
        /* JADX INFO: renamed from: f */
        public void mo4195f(AbstractC3727d0.a aVar) {
            b bVar = (b) aVar;
            bVar.f16845q.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            bVar.f16892n.setPadding(0, 0, 0, 0);
            bVar.f16844p = null;
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.b$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class b extends AbstractC3727d0.a {

        /* JADX INFO: renamed from: p */
        C3720a f16844p;

        /* JADX INFO: renamed from: q */
        Button f16845q;

        /* JADX INFO: renamed from: r */
        int f16846r;

        public b(View view, int i8) {
            super(view);
            this.f16845q = (Button) view.findViewById(AbstractC6596g.f29103Y);
            this.f16846r = i8;
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.b$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class c extends a {
        c() {
        }

        @Override // androidx.leanback.widget.C3722b.a, androidx.leanback.widget.AbstractC3727d0
        /* JADX INFO: renamed from: c */
        public void mo4192c(AbstractC3727d0.a aVar, Object obj) {
            super.mo4192c(aVar, obj);
            ((b) aVar).f16845q.setText(((C3720a) obj).m18528c());
        }

        @Override // androidx.leanback.widget.AbstractC3727d0
        /* JADX INFO: renamed from: e */
        public AbstractC3727d0.a mo4194e(ViewGroup viewGroup) {
            return new b(LayoutInflater.from(viewGroup.getContext()).inflate(AbstractC6598i.f29179a, viewGroup, false), viewGroup.getLayoutDirection());
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.b$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class d extends a {
        d() {
        }

        @Override // androidx.leanback.widget.C3722b.a, androidx.leanback.widget.AbstractC3727d0
        /* JADX INFO: renamed from: c */
        public void mo4192c(AbstractC3727d0.a aVar, Object obj) {
            super.mo4192c(aVar, obj);
            C3720a c3720a = (C3720a) obj;
            b bVar = (b) aVar;
            CharSequence charSequenceM18528c = c3720a.m18528c();
            CharSequence charSequenceM18529d = c3720a.m18529d();
            if (TextUtils.isEmpty(charSequenceM18528c)) {
                bVar.f16845q.setText(charSequenceM18529d);
                return;
            }
            if (TextUtils.isEmpty(charSequenceM18529d)) {
                bVar.f16845q.setText(charSequenceM18528c);
                return;
            }
            bVar.f16845q.setText(((Object) charSequenceM18528c) + "\n" + ((Object) charSequenceM18529d));
        }

        @Override // androidx.leanback.widget.AbstractC3727d0
        /* JADX INFO: renamed from: e */
        public AbstractC3727d0.a mo4194e(ViewGroup viewGroup) {
            return new b(LayoutInflater.from(viewGroup.getContext()).inflate(AbstractC6598i.f29180b, viewGroup, false), viewGroup.getLayoutDirection());
        }
    }

    C3722b() {
        c cVar = new c();
        this.f16841a = cVar;
        d dVar = new d();
        this.f16842b = dVar;
        this.f16843c = new AbstractC3727d0[]{cVar, dVar};
    }

    @Override // androidx.leanback.widget.AbstractC3729e0
    /* JADX INFO: renamed from: a */
    public AbstractC3727d0 mo17673a(Object obj) {
        return TextUtils.isEmpty(((C3720a) obj).m18529d()) ? this.f16841a : this.f16842b;
    }

    @Override // androidx.leanback.widget.AbstractC3729e0
    /* JADX INFO: renamed from: b */
    public AbstractC3727d0[] mo17674b() {
        return this.f16843c;
    }
}
