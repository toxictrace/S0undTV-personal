package p391q0;

import android.app.Fragment;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.leanback.widget.VerticalGridView;
import androidx.preference.AbstractFragmentC4029c;
import androidx.recyclerview.widget.RecyclerView;
import p101L1.C1533f;

/* JADX INFO: renamed from: q0.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractFragmentC6936a extends AbstractFragmentC4029c {
    @Override // androidx.preference.AbstractFragmentC4029c
    /* JADX INFO: renamed from: g */
    public Fragment mo20501g() {
        return getParentFragment();
    }

    @Override // androidx.preference.AbstractFragmentC4029c
    /* JADX INFO: renamed from: n */
    public RecyclerView mo20508n(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        VerticalGridView verticalGridView = (VerticalGridView) layoutInflater.inflate(AbstractC6943h.f30054e, viewGroup, false);
        verticalGridView.setWindowAlignment(3);
        verticalGridView.setFocusScrollStrategy(0);
        verticalGridView.setAccessibilityDelegateCompat(new C1533f(verticalGridView));
        return verticalGridView;
    }
}
