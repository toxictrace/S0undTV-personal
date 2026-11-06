package androidx.leanback.widget;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.List;
import p354m0.AbstractC6596g;
import p354m0.AbstractC6598i;

/* JADX INFO: renamed from: androidx.leanback.widget.x */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3770x {

    /* JADX INFO: renamed from: a */
    private TextView f17143a;

    /* JADX INFO: renamed from: b */
    private TextView f17144b;

    /* JADX INFO: renamed from: c */
    private TextView f17145c;

    /* JADX INFO: renamed from: d */
    private ImageView f17146d;

    /* JADX INFO: renamed from: e */
    private View f17147e;

    /* JADX INFO: renamed from: androidx.leanback.widget.x$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a {

        /* JADX INFO: renamed from: a */
        private final String f17148a;

        /* JADX INFO: renamed from: b */
        private final String f17149b;

        /* JADX INFO: renamed from: c */
        private final String f17150c;

        /* JADX INFO: renamed from: d */
        private final Drawable f17151d;

        public a(String str, String str2, String str3, Drawable drawable) {
            this.f17150c = str3;
            this.f17148a = str;
            this.f17149b = str2;
            this.f17151d = drawable;
        }

        /* JADX INFO: renamed from: a */
        public String m18831a() {
            return this.f17150c;
        }

        /* JADX INFO: renamed from: b */
        public String m18832b() {
            return this.f17149b;
        }

        /* JADX INFO: renamed from: c */
        public Drawable m18833c() {
            return this.f17151d;
        }

        /* JADX INFO: renamed from: d */
        public String m18834d() {
            return this.f17148a;
        }
    }

    /* JADX INFO: renamed from: a */
    public View m18826a(LayoutInflater layoutInflater, ViewGroup viewGroup, a aVar) {
        View viewInflate = layoutInflater.inflate(m18830e(), viewGroup, false);
        this.f17143a = (TextView) viewInflate.findViewById(AbstractC6596g.f29084G);
        this.f17145c = (TextView) viewInflate.findViewById(AbstractC6596g.f29076C);
        this.f17144b = (TextView) viewInflate.findViewById(AbstractC6596g.f29080E);
        this.f17146d = (ImageView) viewInflate.findViewById(AbstractC6596g.f29082F);
        this.f17147e = viewInflate.findViewById(AbstractC6596g.f29078D);
        TextView textView = this.f17143a;
        if (textView != null) {
            textView.setText(aVar.m18834d());
        }
        TextView textView2 = this.f17145c;
        if (textView2 != null) {
            textView2.setText(aVar.m18831a());
        }
        TextView textView3 = this.f17144b;
        if (textView3 != null) {
            textView3.setText(aVar.m18832b());
        }
        if (this.f17146d != null) {
            if (aVar.m18833c() != null) {
                this.f17146d.setImageDrawable(aVar.m18833c());
            } else {
                this.f17146d.setVisibility(8);
            }
        }
        View view = this.f17147e;
        if (view != null && TextUtils.isEmpty(view.getContentDescription())) {
            StringBuilder sb = new StringBuilder();
            if (!TextUtils.isEmpty(aVar.m18831a())) {
                sb.append(aVar.m18831a());
                sb.append('\n');
            }
            if (!TextUtils.isEmpty(aVar.m18834d())) {
                sb.append(aVar.m18834d());
                sb.append('\n');
            }
            if (!TextUtils.isEmpty(aVar.m18832b())) {
                sb.append(aVar.m18832b());
                sb.append('\n');
            }
            this.f17147e.setContentDescription(sb);
        }
        return viewInflate;
    }

    /* JADX INFO: renamed from: b */
    public void m18827b() {
        this.f17145c = null;
        this.f17144b = null;
        this.f17146d = null;
        this.f17143a = null;
        this.f17147e = null;
    }

    /* JADX INFO: renamed from: e */
    public int m18830e() {
        return AbstractC6598i.f29187i;
    }

    /* JADX INFO: renamed from: c */
    public void m18828c(List list) {
    }

    /* JADX INFO: renamed from: d */
    public void m18829d(List list) {
    }
}
