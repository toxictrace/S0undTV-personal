package p043E6;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.s0und.s0undtv.AbstractC5842n;
import com.s0und.s0undtv.AbstractC5843o;
import java.lang.ref.WeakReference;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: E6.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0419e extends AbstractC0417c {
    public C0419e(Context context, String str, C0428n c0428n) {
        AbstractC6232n.m31003e(context, "context");
        AbstractC6232n.m31003e(str, "message");
        AbstractC6232n.m31003e(c0428n, "settings");
        m1928n(new WeakReference(context));
        m1929o(str);
        m1931q(c0428n);
        m1930p(0);
        m1924j();
        m1936t();
        m1937u();
        m1933s();
        m1915a();
    }

    /* JADX INFO: renamed from: t */
    public void m1936t() {
        Context context = (Context) m1920f().get();
        LayoutInflater layoutInflater = (LayoutInflater) (context != null ? context.getSystemService("layout_inflater") : null);
        if (layoutInflater == null) {
            return;
        }
        View viewInflate = layoutInflater.inflate(AbstractC5843o.f25973G, (ViewGroup) null);
        AbstractC6232n.m31002d(viewInflate, "inflate(...)");
        m1932r(viewInflate);
    }

    /* JADX INFO: renamed from: u */
    public void m1937u() {
        View viewFindViewById = m1923i().findViewById(AbstractC5842n.f25939w1);
        AbstractC6232n.m31001c(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) viewFindViewById;
        textView.setText(m1916b(m1921g()));
        textView.setTextSize(m1922h().m1942c());
    }
}
