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
import p034D6.C0357g;
import p135P.AbstractC1883a0;

/* JADX INFO: renamed from: I6.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C1155c extends RecyclerView.AbstractC4083h {

    /* JADX INFO: renamed from: d */
    private ArrayList f4599d = new ArrayList();

    /* JADX INFO: renamed from: e */
    private a f4600e;

    /* JADX INFO: renamed from: f */
    private int f4601f;

    /* JADX INFO: renamed from: I6.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo5154a(C0357g c0357g);
    }

    /* JADX INFO: renamed from: I6.c$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b extends RecyclerView.AbstractC4075F {

        /* JADX INFO: renamed from: H */
        TextView f4602H;

        /* JADX INFO: renamed from: I */
        CardView f4603I;

        b(View view) {
            super(view);
            this.f4602H = (TextView) view.findViewById(AbstractC5842n.f25905n0);
            this.f4603I = (CardView) view.findViewById(AbstractC5842n.f25893k0);
        }
    }

    public C1155c(int i8, a aVar) {
        this.f4601f = i8;
        this.f4600e = aVar;
        m5147P();
    }

    /* JADX INFO: renamed from: N */
    public static /* synthetic */ void m5145N(C1155c c1155c, b bVar, C0357g c0357g, View view, boolean z8) {
        c1155c.getClass();
        if (z8) {
            AbstractC1883a0.m9003j0(view, 1.0f);
            bVar.f4602H.setSelected(true);
            bVar.f4603I.setCardBackgroundColor(Color.parseColor("#FFFFFF"));
            bVar.f4603I.setCardElevation(10.0f);
            bVar.f4602H.setTextColor(Color.parseColor("#000000"));
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(bVar.f4603I.getContext(), AbstractC5837i.f25659c);
            animationLoadAnimation.setFillAfter(true);
            view.startAnimation(animationLoadAnimation);
            return;
        }
        AbstractC1883a0.m9003j0(view, 0.0f);
        bVar.f4602H.setSelected(false);
        bVar.f4603I.setCardBackgroundColor(bVar.f18936n.getContext().getResources().getColor(AbstractC5840l.f25707e0));
        bVar.f4603I.setCardElevation(0.0f);
        if (c0357g.m1468a().equals("1x")) {
            bVar.f4602H.setTextColor(c1155c.f4601f);
        } else {
            bVar.f4602H.setTextColor(Color.parseColor("#FFFFFF"));
        }
        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(bVar.f4603I.getContext(), AbstractC5837i.f25660d);
        animationLoadAnimation2.setFillAfter(true);
        view.startAnimation(animationLoadAnimation2);
    }

    /* JADX INFO: renamed from: P */
    private void m5147P() {
        this.f4599d.add(new C0357g("0.25x", 0.25f));
        this.f4599d.add(new C0357g("0.5x", 0.5f));
        this.f4599d.add(new C0357g("0.75x", 0.75f));
        this.f4599d.add(new C0357g("1x", 1.0f));
        this.f4599d.add(new C0357g("1.25x", 1.25f));
        this.f4599d.add(new C0357g("1.3x", 1.3f));
        this.f4599d.add(new C0357g("1.4x", 1.4f));
        this.f4599d.add(new C0357g("1.5x", 1.5f));
        this.f4599d.add(new C0357g("1.75x", 1.75f));
        this.f4599d.add(new C0357g("2x", 2.0f));
        this.f4599d.add(new C0357g("3x", 3.0f));
        this.f4599d.add(new C0357g("4x", 4.0f));
        this.f4599d.add(new C0357g("8x", 8.0f));
        this.f4599d.add(new C0357g("16x", 16.0f));
    }

    /* JADX INFO: renamed from: Q */
    public int m5150Q(float f9) {
        ArrayList arrayList = this.f4599d;
        if (arrayList == null) {
            return 3;
        }
        int size = arrayList.size();
        int i8 = 0;
        int i9 = 0;
        while (i9 < size) {
            Object obj = arrayList.get(i9);
            i9++;
            if (((C0357g) obj).m1469b() == f9) {
                return i8;
            }
            i8++;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4083h
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public void mo5148C(final b bVar, int i8) {
        final C0357g c0357g = (C0357g) this.f4599d.get(i8);
        bVar.f4602H.setText(c0357g.m1468a());
        bVar.f4603I.setOnClickListener(new View.OnClickListener() { // from class: I6.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f4594n.f4600e.mo5154a(c0357g);
            }
        });
        if (c0357g.m1468a().equals("1x")) {
            bVar.f4602H.setTextSize(20.0f);
            bVar.f4602H.setTextColor(this.f4601f);
        }
        bVar.f4603I.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: I6.b
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z8) {
                C1155c.m5145N(this.f4596a, bVar, c0357g, view, z8);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4083h
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public b mo5149E(ViewGroup viewGroup, int i8) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(AbstractC5843o.f25976J, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4083h
    /* JADX INFO: renamed from: m */
    public int mo5153m() {
        return this.f4599d.size();
    }
}
