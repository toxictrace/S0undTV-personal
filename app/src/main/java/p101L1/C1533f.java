package p101L1;

import android.os.Bundle;
import android.view.View;
import androidx.preference.C4030d;
import androidx.preference.Preference;
import androidx.recyclerview.widget.C4122o;
import androidx.recyclerview.widget.RecyclerView;
import p135P.C1882a;
import p144Q.C2031y;

/* JADX INFO: renamed from: L1.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C1533f extends C4122o {

    /* JADX INFO: renamed from: f */
    final RecyclerView f6458f;

    /* JADX INFO: renamed from: g */
    final C1882a f6459g;

    /* JADX INFO: renamed from: h */
    final C1882a f6460h;

    /* JADX INFO: renamed from: L1.f$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends C1882a {
        a() {
        }

        @Override // p135P.C1882a
        /* JADX INFO: renamed from: g */
        public void mo7233g(View view, C2031y c2031y) {
            Preference preferenceM20527Q;
            C1533f.this.f6459g.mo7233g(view, c2031y);
            int iM20946l0 = C1533f.this.f6458f.m20946l0(view);
            RecyclerView.AbstractC4083h adapter = C1533f.this.f6458f.getAdapter();
            if ((adapter instanceof C4030d) && (preferenceM20527Q = ((C4030d) adapter).m20527Q(iM20946l0)) != null) {
                preferenceM20527Q.mo20403b0(c2031y);
            }
        }

        @Override // p135P.C1882a
        /* JADX INFO: renamed from: j */
        public boolean mo7234j(View view, int i8, Bundle bundle) {
            return C1533f.this.f6459g.mo7234j(view, i8, bundle);
        }
    }

    public C1533f(RecyclerView recyclerView) {
        super(recyclerView);
        this.f6459g = super.mo7232n();
        this.f6460h = new a();
        this.f6458f = recyclerView;
    }

    @Override // androidx.recyclerview.widget.C4122o
    /* JADX INFO: renamed from: n */
    public C1882a mo7232n() {
        return this.f6460h;
    }
}
