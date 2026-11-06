package p070H6;

import android.content.Context;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.leanback.widget.AbstractC3727d0;
import androidx.leanback.widget.C3667G;
import com.s0und.s0undtv.AbstractC5839k;
import com.s0und.s0undtv.AbstractC5842n;
import com.s0und.s0undtv.AbstractC5844p;
import com.s0und.s0undtv.AbstractC5845q;
import org.joda.time.DateTimeConstants;
import p115M6.AbstractC1640c;

/* JADX INFO: renamed from: H6.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C0972n extends AbstractC3727d0 {

    /* JADX INFO: renamed from: H6.n$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends C3667G {

        /* JADX INFO: renamed from: M */
        final /* synthetic */ int f3863M;

        /* JADX INFO: renamed from: N */
        final /* synthetic */ int f3864N;

        /* JADX INFO: renamed from: O */
        final /* synthetic */ C0972n f3865O;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(C0972n c0972n, Context context, int i8, int i9) {
            super(context);
            this.f3863M = i8;
            this.f3864N = i9;
            this.f3865O = c0972n;
        }

        @Override // androidx.leanback.widget.AbstractC3726d, android.view.View
        public void setSelected(boolean z8) {
            super.setSelected(z8);
            TextView textView = (TextView) findViewById(AbstractC5842n.f25871e2);
            ImageView imageView = (ImageView) findViewById(AbstractC5842n.f25936v1);
            ViewGroup viewGroup = (ViewGroup) findViewById(AbstractC5842n.f25918q1);
            if (z8) {
                setBackgroundColor(this.f3863M);
                textView.setBackgroundColor(this.f3863M);
                imageView.setBackgroundColor(this.f3863M);
                viewGroup.setBackgroundColor(this.f3863M);
                return;
            }
            setBackgroundColor(this.f3864N);
            textView.setBackgroundColor(this.f3864N);
            imageView.setBackgroundColor(this.f3864N);
            viewGroup.setBackgroundColor(this.f3864N);
        }
    }

    /* JADX INFO: renamed from: H6.n$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class b extends AbstractC3727d0.a {

        /* JADX INFO: renamed from: p */
        private C0971m f3866p;

        /* JADX INFO: renamed from: q */
        private C3667G f3867q;

        public b(View view) {
            super(view);
            this.f3867q = (C3667G) view;
        }

        /* JADX INFO: renamed from: c */
        public void m4221c(C0971m c0971m) {
            this.f3866p = c0971m;
        }
    }

    /* JADX INFO: renamed from: k */
    private static String m4217k(Context context, String str) {
        if (str == null) {
            return null;
        }
        switch (str) {
            case "Logout":
                return context.getString(AbstractC5844p.f26110g1);
            case "Refresh":
                return context.getString(AbstractC5844p.f26122j1);
            case "Login with Turbo":
                return context.getString(AbstractC5844p.f26106f1);
            case "Changelog":
                return context.getString(AbstractC5844p.f26094c1);
            case "Unfollow":
                return context.getString(AbstractC5844p.f26130l1);
            case "Preview audio":
                return context.getString(AbstractC5844p.f26114h1);
            case "Privacy policy":
                return context.getString(AbstractC5844p.f26118i1);
            case "About":
                return context.getString(AbstractC5844p.f26082Z0);
            case "Login (LAN)":
                return context.getString(AbstractC5844p.f26090b1);
            case "Login (Web)":
                return context.getString(AbstractC5844p.f26102e1);
            case "Settings":
                return context.getString(AbstractC5844p.f26126k1);
            case "Login (Preferred)":
                return context.getString(AbstractC5844p.f26086a1);
            case "Follow":
                return context.getString(AbstractC5844p.f26098d1);
            default:
                return str;
        }
    }

    @Override // androidx.leanback.widget.AbstractC3727d0
    /* JADX INFO: renamed from: c */
    public void mo4192c(AbstractC3727d0.a aVar, Object obj) {
        C0971m c0971m = (C0971m) obj;
        b bVar = (b) aVar;
        bVar.m4221c(c0971m);
        bVar.f3867q.setTitleText(m4217k(aVar.f16892n.getContext(), c0971m.m4213a()));
        b bVar2 = (b) aVar;
        bVar2.f3867q.setMainImage(c0971m.m4214b());
        bVar2.f3867q.m18056r(175, 175);
    }

    @Override // androidx.leanback.widget.AbstractC3727d0
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public b mo4194e(ViewGroup viewGroup) {
        int i8;
        Context context = viewGroup.getContext();
        switch (AbstractC1640c.f7064N) {
            case 0:
                i8 = AbstractC5845q.f26208Z;
                break;
            case 1:
                i8 = AbstractC5845q.f26200R;
                break;
            case 2:
                i8 = AbstractC5845q.f26207Y;
                break;
            case 3:
                i8 = AbstractC5845q.f26202T;
                break;
            case 4:
                i8 = AbstractC5845q.f26206X;
                break;
            case 5:
                i8 = AbstractC5845q.f26205W;
                break;
            case 6:
                i8 = AbstractC5845q.f26210a0;
                break;
            case 7:
                i8 = AbstractC5845q.f26203U;
                break;
            case 8:
                i8 = AbstractC5845q.f26201S;
                break;
            case DateTimeConstants.SEPTEMBER /* 9 */:
                i8 = AbstractC5845q.f26204V;
                break;
            default:
                i8 = 0;
                break;
        }
        TypedValue typedValue = new TypedValue();
        viewGroup.getContext().getTheme().resolveAttribute(AbstractC5839k.f25669h, typedValue, true);
        int i9 = typedValue.data;
        TypedValue typedValue2 = new TypedValue();
        viewGroup.getContext().getTheme().resolveAttribute(AbstractC5839k.f25665d, typedValue2, true);
        int i10 = typedValue2.data;
        int i11 = AbstractC1640c.f7064N;
        C3667G aVar = (i11 == 8 || i11 == 9) ? new a(this, new ContextThemeWrapper(context, i8), i9, i10) : new C3667G(new ContextThemeWrapper(context, i8));
        aVar.setFocusable(true);
        aVar.setFocusableInTouchMode(true);
        return new b(aVar);
    }

    @Override // androidx.leanback.widget.AbstractC3727d0
    /* JADX INFO: renamed from: f */
    public void mo4195f(AbstractC3727d0.a aVar) {
    }

    @Override // androidx.leanback.widget.AbstractC3727d0
    /* JADX INFO: renamed from: g */
    public void mo4218g(AbstractC3727d0.a aVar) {
    }
}
