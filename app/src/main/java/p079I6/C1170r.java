package p079I6;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.s0und.s0undtv.AbstractC5837i;
import com.s0und.s0undtv.AbstractC5840l;
import com.s0und.s0undtv.AbstractC5842n;
import com.s0und.s0undtv.AbstractC5843o;
import java.util.ArrayList;
import p034D6.C0362l;
import p135P.AbstractC1883a0;

/* JADX INFO: renamed from: I6.r */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C1170r extends RecyclerView.AbstractC4083h {

    /* JADX INFO: renamed from: d */
    private ArrayList f4666d;

    /* JADX INFO: renamed from: e */
    private a f4667e;

    /* JADX INFO: renamed from: I6.r$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo5208a(C0362l c0362l);
    }

    /* JADX INFO: renamed from: I6.r$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b extends RecyclerView.AbstractC4075F {

        /* JADX INFO: renamed from: H */
        TextView f4668H;

        /* JADX INFO: renamed from: I */
        CardView f4669I;

        b(View view) {
            super(view);
            this.f4668H = (TextView) view.findViewById(AbstractC5842n.f25814N0);
            this.f4669I = (CardView) view.findViewById(AbstractC5842n.f25805K0);
        }
    }

    public C1170r(ArrayList arrayList, a aVar) {
        new ArrayList();
        this.f4666d = arrayList;
        this.f4667e = aVar;
    }

    /* JADX INFO: renamed from: O */
    public static /* synthetic */ void m5205O(b bVar, View view, boolean z8) {
        if (z8) {
            AbstractC1883a0.m9003j0(view, 1.0f);
            bVar.f4668H.setSelected(true);
            bVar.f4669I.setCardBackgroundColor(Color.parseColor("#FFFFFF"));
            bVar.f4669I.setCardElevation(10.0f);
            bVar.f4668H.setTextColor(Color.parseColor("#000000"));
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(bVar.f4669I.getContext(), AbstractC5837i.f25659c);
            animationLoadAnimation.setFillAfter(true);
            view.startAnimation(animationLoadAnimation);
            return;
        }
        AbstractC1883a0.m9003j0(view, 0.0f);
        bVar.f4668H.setSelected(false);
        bVar.f4669I.setCardBackgroundColor(bVar.f18936n.getContext().getResources().getColor(AbstractC5840l.f25707e0));
        bVar.f4669I.setCardElevation(0.0f);
        bVar.f4668H.setTextColor(Color.parseColor("#FFFFFF"));
        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(bVar.f4669I.getContext(), AbstractC5837i.f25660d);
        animationLoadAnimation2.setFillAfter(true);
        view.startAnimation(animationLoadAnimation2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4083h
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public void mo5148C(final b bVar, int i8) {
        final C0362l c0362l = (C0362l) this.f4666d.get(i8);
        bVar.f4668H.setText(c0362l.m1612a());
        bVar.f4669I.setOnClickListener(new View.OnClickListener() { // from class: I6.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f4663n.f4667e.mo5208a(c0362l);
            }
        });
        bVar.f4669I.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: I6.q
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z8) {
                C1170r.m5205O(bVar, view, z8);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4083h
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public b mo5149E(ViewGroup viewGroup, int i8) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(AbstractC5843o.f25977K, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4083h
    /* JADX INFO: renamed from: m */
    public int mo5153m() {
        return this.f4666d.size();
    }
}
