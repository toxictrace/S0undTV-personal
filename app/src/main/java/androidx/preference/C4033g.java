package androidx.preference;

import android.R;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import p101L1.AbstractC1536i;

/* JADX INFO: renamed from: androidx.preference.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C4033g extends RecyclerView.AbstractC4075F {

    /* JADX INFO: renamed from: H */
    private final SparseArray f18675H;

    /* JADX INFO: renamed from: I */
    private boolean f18676I;

    /* JADX INFO: renamed from: J */
    private boolean f18677J;

    C4033g(View view) {
        super(view);
        SparseArray sparseArray = new SparseArray(4);
        this.f18675H = sparseArray;
        sparseArray.put(R.id.title, view.findViewById(R.id.title));
        sparseArray.put(R.id.summary, view.findViewById(R.id.summary));
        sparseArray.put(R.id.icon, view.findViewById(R.id.icon));
        int i8 = AbstractC1536i.f6475a;
        sparseArray.put(i8, view.findViewById(i8));
        sparseArray.put(R.id.icon_frame, view.findViewById(R.id.icon_frame));
    }

    /* JADX INFO: renamed from: O */
    public View m20567O(int i8) {
        View view = (View) this.f18675H.get(i8);
        if (view != null) {
            return view;
        }
        View viewFindViewById = this.f18936n.findViewById(i8);
        if (viewFindViewById != null) {
            this.f18675H.put(i8, viewFindViewById);
        }
        return viewFindViewById;
    }

    /* JADX INFO: renamed from: P */
    public boolean m20568P() {
        return this.f18676I;
    }

    /* JADX INFO: renamed from: Q */
    public boolean m20569Q() {
        return this.f18677J;
    }

    /* JADX INFO: renamed from: R */
    public void m20570R(boolean z8) {
        this.f18676I = z8;
    }

    /* JADX INFO: renamed from: S */
    public void m20571S(boolean z8) {
        this.f18677J = z8;
    }
}
