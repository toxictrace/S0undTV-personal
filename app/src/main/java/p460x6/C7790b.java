package p460x6;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.text.style.ImageSpan;
import android.text.style.StyleSpan;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.s0und.s0undtv.AbstractC5840l;
import com.s0und.s0undtv.AbstractC5842n;
import com.s0und.s0undtv.AbstractC5843o;
import com.s0und.s0undtv.AbstractC5844p;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p027D.AbstractC0274b;
import p115M6.AbstractC1641d;
import p115M6.AbstractC1642e;
import p115M6.C1635Z;
import p147Q2.C2119m;
import pl.droidsonroids.gif.C6927a;

/* JADX INFO: renamed from: x6.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C7790b extends RecyclerView.AbstractC4083h {

    /* JADX INFO: renamed from: k */
    private static int f33785k;

    /* JADX INFO: renamed from: f */
    private Context f33788f;

    /* JADX INFO: renamed from: g */
    private float f33789g;

    /* JADX INFO: renamed from: h */
    private b f33790h;

    /* JADX INFO: renamed from: e */
    private int f33787e = 35;

    /* JADX INFO: renamed from: i */
    private boolean f33791i = false;

    /* JADX INFO: renamed from: j */
    private final Map f33792j = new IdentityHashMap();

    /* JADX INFO: renamed from: d */
    private List f33786d = new ArrayList();

    /* JADX INFO: renamed from: x6.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends RecyclerView.AbstractC4075F {

        /* JADX INFO: renamed from: H */
        private TextView f33793H;

        /* JADX INFO: renamed from: I */
        private final List f33794I;

        a(View view, float f9) {
            super(view);
            this.f33794I = new ArrayList();
            TextView textView = (TextView) view.findViewById(AbstractC5842n.f25903m2);
            this.f33793H = textView;
            textView.setTextSize(2, f9);
        }

        /* JADX INFO: renamed from: Q */
        void m36193Q() {
            Iterator it = this.f33794I.iterator();
            while (it.hasNext()) {
                C7808t.m36446d((Drawable) it.next(), this.f33793H);
            }
            this.f33794I.clear();
        }
    }

    /* JADX INFO: renamed from: x6.b$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo28828a(C7799k c7799k);
    }

    public C7790b(Context context, float f9, int i8, b bVar) {
        this.f33788f = context;
        this.f33789g = f9;
        f33785k = i8;
        this.f33790h = bVar;
    }

    /* JADX INFO: renamed from: N */
    public static /* synthetic */ boolean m36179N(C7790b c7790b, C7799k c7799k, View view) {
        b bVar = c7790b.f33790h;
        if (bVar == null) {
            return false;
        }
        bVar.mo28828a(c7799k);
        return false;
    }

    /* JADX INFO: renamed from: R */
    private void m36180R() {
        if (this.f33786d.size() > this.f33787e) {
            int size = this.f33786d.size() - this.f33787e;
            for (int i8 = 0; i8 < size; i8++) {
                m36182X((C7799k) this.f33786d.get(0));
                this.f33786d.remove(0);
                m21071A(0);
            }
        }
    }

    /* JADX INFO: renamed from: S */
    private List m36181S(C7799k c7799k) {
        ArrayList arrayList = new ArrayList();
        List<C7805q> listM36305c = c7799k.m36305c();
        if (listM36305c != null) {
            for (C7805q c7805q : listM36305c) {
                if (c7805q != null) {
                    Drawable drawableM36414f = c7805q.m36414f() != null ? c7805q.m36414f() : c7805q.m36410b() instanceof C2119m ? c7805q.m36410b() : null;
                    if (drawableM36414f != null && !arrayList.contains(drawableM36414f)) {
                        arrayList.add(drawableM36414f);
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: X */
    private void m36182X(C7799k c7799k) {
        try {
            for (Drawable drawable : m36181S(c7799k)) {
                Integer num = (Integer) this.f33792j.get(drawable);
                if (num != null) {
                    if (num.intValue() > 1) {
                        this.f33792j.put(drawable, Integer.valueOf(num.intValue() - 1));
                    } else {
                        this.f33792j.remove(drawable);
                        if (drawable instanceof C6927a) {
                            ((C6927a) drawable).stop();
                        } else if (drawable instanceof C2119m) {
                            ((C2119m) drawable).stop();
                        }
                    }
                }
            }
            List<C7805q> listM36305c = c7799k.m36305c();
            if (listM36305c != null) {
                for (C7805q c7805q : listM36305c) {
                    if (c7805q != null) {
                        c7805q.m36421m(null);
                        c7805q.m36420l(null);
                    }
                }
            }
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }

    /* JADX INFO: renamed from: Y */
    public static void m36183Y(int i8) {
        f33785k = i8;
    }

    /* JADX INFO: renamed from: O */
    public void m36184O() {
        Iterator it = this.f33786d.iterator();
        while (it.hasNext()) {
            m36182X((C7799k) it.next());
        }
        this.f33786d = new ArrayList();
        this.f33792j.clear();
        m21083r();
    }

    /* JADX INFO: renamed from: P */
    public void m36185P(String str, AbstractC1641d.h hVar) {
        C7799k c7799k;
        try {
            Iterator it = this.f33786d.iterator();
            while (true) {
                if (!it.hasNext()) {
                    c7799k = null;
                    break;
                }
                c7799k = (C7799k) it.next();
                if (c7799k.m36309g() != null && !c7799k.m36316n() && c7799k.m36309g().equals(str)) {
                    break;
                }
            }
            if (c7799k != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (hVar == AbstractC1641d.h.GREY_IT_OUT) {
                    spannableStringBuilder = c7799k.m36304b();
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(-7829368), 0, spannableStringBuilder.length(), 33);
                    spannableStringBuilder.setSpan(new StyleSpan(2), 0, spannableStringBuilder.length(), 33);
                } else if (hVar == AbstractC1641d.h.REPLACE_IT) {
                    spannableStringBuilder.append((CharSequence) this.f33788f.getString(AbstractC5844p.f26112h));
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(-7829368), 0, spannableStringBuilder.length(), 33);
                    spannableStringBuilder.setSpan(new StyleSpan(2), 0, spannableStringBuilder.length(), 33);
                }
                c7799k.m36302A(spannableStringBuilder);
                m21083r();
            }
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }

    /* JADX INFO: renamed from: Q */
    public void m36186Q(C7799k c7799k) {
        Iterator it = m36181S(c7799k).iterator();
        while (true) {
            int iIntValue = 1;
            if (!it.hasNext()) {
                this.f33786d.add(c7799k);
                m21086u(this.f33786d.size() - 1);
                m36180R();
                return;
            } else {
                Drawable drawable = (Drawable) it.next();
                Integer num = (Integer) this.f33792j.get(drawable);
                Map map = this.f33792j;
                if (num != null) {
                    iIntValue = 1 + num.intValue();
                }
                map.put(drawable, Integer.valueOf(iIntValue));
            }
        }
    }

    /* JADX INFO: renamed from: T */
    public void m36187T(boolean z8) {
        this.f33791i = z8;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4083h
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public void mo5148C(a aVar, int i8) {
        try {
            final C7799k c7799k = (C7799k) this.f33786d.get(i8);
            aVar.m36193Q();
            aVar.f33793H.setBackgroundColor(this.f33788f.getApplicationContext().getResources().getColor(f33785k));
            aVar.f33793H.getBackground().setAlpha(255);
            aVar.f33793H.setOnLongClickListener(new View.OnLongClickListener() { // from class: x6.a
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return C7790b.m36179N(this.f33783n, c7799k, view);
                }
            });
            if (c7799k.m36316n()) {
                if (c7799k.m36315m() != AbstractC1641d.o.GIFTED_SUB && c7799k.m36315m() != AbstractC1641d.o.NORMAL_SUB) {
                    if (c7799k.m36304b() != null) {
                        aVar.f33793H.setText(c7799k.m36304b());
                        aVar.f33793H.setMovementMethod(LinkMovementMethod.getInstance());
                        return;
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) c7799k.m36308f());
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(AbstractC0274b.m1180c(this.f33788f, AbstractC5840l.f25718o)), 0, spannableStringBuilder.length(), 33);
                    aVar.f33793H.setText(spannableStringBuilder);
                    aVar.f33793H.setMovementMethod(LinkMovementMethod.getInstance());
                    return;
                }
                aVar.f33793H.setText(c7799k.m36304b());
                aVar.f33793H.setMovementMethod(LinkMovementMethod.getInstance());
                aVar.f33793H.setBackgroundColor(new C1635Z(this.f33788f).m7697j(AbstractC1641d.p.DARK));
                aVar.f33793H.getBackground().setAlpha(150);
            }
            if (c7799k.m36311i() == null) {
                return;
            }
            SpannableStringBuilder spannableStringBuilderM36304b = c7799k.m36304b();
            for (ImageSpan imageSpan : (ImageSpan[]) spannableStringBuilderM36304b.getSpans(0, spannableStringBuilderM36304b.length(), ImageSpan.class)) {
                Drawable drawable = imageSpan.getDrawable();
                if (drawable instanceof C6927a) {
                    C6927a c6927a = (C6927a) drawable;
                    c6927a.m32940h(0);
                    c6927a.start();
                } else {
                    if (drawable instanceof C2119m) {
                        C2119m c2119m = (C2119m) drawable;
                        c2119m.m10134n(0);
                        c2119m.start();
                    }
                }
                C7808t.m36445c(drawable, aVar.f33793H);
                aVar.f33794I.add(drawable);
            }
            aVar.f33793H.setText(c7799k.m36304b());
        } catch (Exception e9) {
            Log.d("ChatAdapter", e9.getMessage());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4083h
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public a mo5149E(ViewGroup viewGroup, int i8) {
        return new a(this.f33791i ? LayoutInflater.from(viewGroup.getContext()).inflate(AbstractC5843o.f25996q, viewGroup, false) : LayoutInflater.from(viewGroup.getContext()).inflate(AbstractC5843o.f25997r, viewGroup, false), this.f33789g);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4083h
    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public void mo6817J(a aVar) {
        aVar.m36193Q();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4083h
    /* JADX INFO: renamed from: m */
    public int mo5153m() {
        return this.f33786d.size();
    }
}
