package p391q0;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

/* JADX INFO: renamed from: q0.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractFragmentC6939d extends AbstractFragmentC6936a {
    public AbstractFragmentC6939d() {
        AbstractC6940e.m32964a(this);
    }

    @Override // androidx.preference.AbstractFragmentC4029c, android.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        View viewInflate = LayoutInflater.from(viewOnCreateView.getContext()).inflate(AbstractC6943h.f30053d, viewGroup, false);
        ((ViewGroup) viewInflate.findViewById(AbstractC6942g.f30048d)).addView(viewOnCreateView);
        return viewInflate;
    }

    @Override // androidx.preference.AbstractFragmentC4029c, android.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        m32963w(m20504j().m20383I());
    }

    /* JADX INFO: renamed from: w */
    public void m32963w(CharSequence charSequence) {
        View view = getView();
        TextView textView = view == null ? null : (TextView) view.findViewById(AbstractC6942g.f30047c);
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
