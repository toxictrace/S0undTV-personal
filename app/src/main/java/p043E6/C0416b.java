package p043E6;

import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.os.CountDownTimer;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.bumptech.glide.C4450n;
import com.bumptech.glide.ComponentCallbacks2C4420d;
import com.s0und.s0undtv.AbstractC5842n;
import com.s0und.s0undtv.AbstractC5843o;
import com.s0und.s0undtv.AbstractC5844p;
import org.joda.time.DateTime;
import p034D6.C0358h;
import p115M6.AbstractC1639b0;
import p115M6.AbstractC1641d;
import p115M6.AbstractC1642e;
import p115M6.C1635Z;
import p174T2.AbstractC2441l;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p330j3.C6471h;
import p357m3.C6626b;

/* JADX INFO: renamed from: E6.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0416b {

    /* JADX INFO: renamed from: g */
    public static final a f1739g = new a(null);

    /* JADX INFO: renamed from: a */
    public Toast f1740a;

    /* JADX INFO: renamed from: b */
    private Context f1741b;

    /* JADX INFO: renamed from: c */
    public C0358h f1742c;

    /* JADX INFO: renamed from: d */
    private C0429o f1743d;

    /* JADX INFO: renamed from: e */
    private int f1744e;

    /* JADX INFO: renamed from: f */
    public String f1745f;

    /* JADX INFO: renamed from: E6.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: E6.b$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b extends CountDownTimer {
        b(long j8) {
            super(j8, 1000L);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            C0416b.this.m1908e().cancel();
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j8) {
            if (Build.VERSION.SDK_INT < 26) {
                C0416b.this.m1908e().show();
            }
        }
    }

    public C0416b(Context context, C0358h c0358h, C0429o c0429o) {
        AbstractC6232n.m31003e(context, "context");
        AbstractC6232n.m31003e(c0358h, "channelInfo");
        AbstractC6232n.m31003e(c0429o, "settings");
        this.f1744e = -1;
        this.f1741b = context;
        m1913j(c0358h);
        this.f1743d = c0429o;
        this.f1744e = 3;
        m1911h();
    }

    /* JADX INFO: renamed from: b */
    private final SpannableStringBuilder m1904b(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        try {
            int iM7697j = new C1635Z(this.f1741b).m7697j(AbstractC1641d.p.BRIGHT);
            spannableStringBuilder.append((CharSequence) str);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(iM7697j), 0, spannableStringBuilder.length(), 33);
            SpannableString spannableString = new SpannableString(" " + this.f1741b.getString(AbstractC5844p.f26060S));
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#ffffff")), 0, spannableString.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableString);
            return spannableStringBuilder;
        } catch (Exception e9) {
            e9.printStackTrace();
            return spannableStringBuilder;
        }
    }

    /* JADX INFO: renamed from: c */
    private final SpannableStringBuilder m1905c(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        try {
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(Color.parseColor("#18fbff"));
            ForegroundColorSpan foregroundColorSpan2 = new ForegroundColorSpan(Color.parseColor("#ff5218"));
            spannableStringBuilder.append((CharSequence) str).setSpan(foregroundColorSpan, spannableStringBuilder.length() - str.length(), spannableStringBuilder.length(), 0);
            spannableStringBuilder.append((CharSequence) " gifted ");
            spannableStringBuilder.append((CharSequence) "YOU").setSpan(foregroundColorSpan2, spannableStringBuilder.length() - 3, spannableStringBuilder.length(), 0);
            spannableStringBuilder.append((CharSequence) " a sub!");
            return spannableStringBuilder;
        } catch (Exception e9) {
            e9.printStackTrace();
            return spannableStringBuilder;
        }
    }

    /* JADX INFO: renamed from: d */
    private final SpannableStringBuilder m1906d(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        try {
            spannableStringBuilder.append((CharSequence) str);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#ffffff")), 0, spannableStringBuilder.length(), 33);
            return spannableStringBuilder;
        } catch (Exception e9) {
            e9.printStackTrace();
            return spannableStringBuilder;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m1907a() {
        if (m1908e() != null) {
            m1908e().cancel();
        }
    }

    /* JADX INFO: renamed from: e */
    public final Toast m1908e() {
        Toast toast = this.f1740a;
        if (toast != null) {
            return toast;
        }
        AbstractC6232n.m31013o("toast");
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final C0358h m1909f() {
        C0358h c0358h = this.f1742c;
        if (c0358h != null) {
            return c0358h;
        }
        AbstractC6232n.m31013o("_channelInfo");
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final String m1910g() {
        String str = this.f1745f;
        if (str != null) {
            return str;
        }
        AbstractC6232n.m31013o("_message");
        return null;
    }

    /* JADX INFO: renamed from: h */
    public final void m1911h() {
        View viewInflate;
        try {
            m1912i(new Toast(this.f1741b));
            Object systemService = this.f1741b.getSystemService("layout_inflater");
            AbstractC6232n.m31001c(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
            LayoutInflater layoutInflater = (LayoutInflater) systemService;
            int i8 = this.f1744e;
            if (i8 == 2) {
                viewInflate = layoutInflater.inflate(AbstractC5843o.f25975I, (ViewGroup) null);
                AbstractC6232n.m31002d(viewInflate, "inflate(...)");
            } else if (i8 == 3) {
                viewInflate = layoutInflater.inflate(AbstractC5843o.f25974H, (ViewGroup) null);
                AbstractC6232n.m31002d(viewInflate, "inflate(...)");
            } else {
                viewInflate = layoutInflater.inflate(AbstractC5843o.f25973G, (ViewGroup) null);
                AbstractC6232n.m31002d(viewInflate, "inflate(...)");
            }
            View viewFindViewById = viewInflate.findViewById(AbstractC5842n.f25939w1);
            AbstractC6232n.m31001c(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
            TextView textView = (TextView) viewFindViewById;
            textView.setTextSize(this.f1743d.m1942c());
            if (this.f1744e == 3) {
                C6626b c6626b = new C6626b(Integer.valueOf(DateTime.now().getDayOfYear()));
                View viewFindViewById2 = viewInflate.findViewById(AbstractC5842n.f25898l1);
                AbstractC6232n.m31001c(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
                View viewFindViewById3 = viewInflate.findViewById(AbstractC5842n.f25864d);
                AbstractC6232n.m31001c(viewFindViewById3, "null cannot be cast to non-null type android.widget.ImageView");
                ImageView imageView = (ImageView) viewFindViewById3;
                ((TextView) viewFindViewById2).setText(m1909f().m1488J());
                if (m1909f().m1517c() != null) {
                    ((C4450n) ((C4450n) ComponentCallbacks2C4420d.m23174z(this.f1741b).mo7843u(m1909f().m1517c()).mo7794h(AbstractC2441l.f10268d)).mo7800k0(true)).mo7785a(C6471h.m31734t0()).mo7785a(C6471h.m31737w0(c6626b)).m23322B0(imageView);
                }
            }
            int i9 = this.f1744e;
            if (i9 == 0) {
                textView.setText(m1904b(m1910g()));
            } else if (i9 == 1) {
                textView.setText(m1906d(m1910g()));
            } else if (i9 == 2) {
                textView.setText(m1905c(m1910g()));
            } else if (i9 == 3) {
                String strM1533k = m1909f().m1533k();
                AbstractC6232n.m31002d(strM1533k, "getChannelNameEnglish(...)");
                textView.setText(m1904b(strM1533k));
            }
            CharSequence text = textView.getText();
            AbstractC6232n.m31002d(text, "getText(...)");
            if (text.length() == 0) {
                return;
            }
            int iM7723d = AbstractC1639b0.m7723d(30, this.f1741b);
            switch (this.f1743d.m1941b()) {
                case 0:
                    m1908e().setGravity(51, iM7723d, iM7723d);
                    break;
                case 1:
                    m1908e().setGravity(48, 0, iM7723d);
                    break;
                case 2:
                    m1908e().setGravity(53, iM7723d, iM7723d);
                    break;
                case 3:
                    m1908e().setGravity(17, 0, 0);
                    break;
                case 4:
                    m1908e().setGravity(83, iM7723d, iM7723d);
                    break;
                case 5:
                    m1908e().setGravity(80, 0, iM7723d);
                    break;
                case 6:
                    m1908e().setGravity(85, iM7723d, iM7723d);
                    break;
            }
            m1908e().setDuration(1);
            m1908e().setView(viewInflate);
            m1908e().show();
            new b(this.f1743d.m1940a()).start();
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m1912i(Toast toast) {
        AbstractC6232n.m31003e(toast, "<set-?>");
        this.f1740a = toast;
    }

    /* JADX INFO: renamed from: j */
    public final void m1913j(C0358h c0358h) {
        AbstractC6232n.m31003e(c0358h, "<set-?>");
        this.f1742c = c0358h;
    }

    /* JADX INFO: renamed from: k */
    public final void m1914k(String str) {
        AbstractC6232n.m31003e(str, "<set-?>");
        this.f1745f = str;
    }

    public C0416b(Context context, String str, C0429o c0429o, int i8) {
        AbstractC6232n.m31003e(context, "context");
        AbstractC6232n.m31003e(str, "message");
        AbstractC6232n.m31003e(c0429o, "settings");
        this.f1744e = -1;
        this.f1741b = context;
        m1914k(str);
        this.f1743d = c0429o;
        this.f1744e = i8;
        m1911h();
    }
}
