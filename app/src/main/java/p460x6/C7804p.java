package p460x6;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.ImageSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StyleSpan;
import com.s0und.s0undtv.AbstractC5840l;
import com.s0und.s0undtv.AbstractC5841m;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
import p027D.AbstractC0274b;
import p070H6.C0975q;
import p115M6.AbstractC1618H;
import p115M6.AbstractC1640c;
import p115M6.AbstractC1641d;
import p115M6.AbstractC1642e;
import p115M6.C1635Z;
import pl.droidsonroids.gif.C6927a;

/* JADX INFO: renamed from: x6.p */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C7804p {

    /* JADX INFO: renamed from: a */
    private final int f33974a;

    /* JADX INFO: renamed from: b */
    private WeakReference f33975b;

    /* JADX INFO: renamed from: c */
    private boolean f33976c;

    /* JADX INFO: renamed from: d */
    private ImageSpan f33977d;

    /* JADX INFO: renamed from: e */
    private ImageSpan f33978e;

    /* JADX INFO: renamed from: f */
    private ImageSpan f33979f;

    /* JADX INFO: renamed from: g */
    private ImageSpan f33980g;

    /* JADX INFO: renamed from: h */
    private ImageSpan f33981h;

    /* JADX INFO: renamed from: i */
    private ImageSpan f33982i;

    /* JADX INFO: renamed from: j */
    private int f33983j;

    /* JADX INFO: renamed from: k */
    private int f33984k;

    /* JADX INFO: renamed from: l */
    private final String f33985l = "#FFFFFF";

    /* JADX INFO: renamed from: m */
    private final String f33986m = "#000000";

    /* JADX INFO: renamed from: n */
    private final String f33987n = "";

    /* JADX INFO: renamed from: o */
    private final String f33988o = ": ";

    /* JADX INFO: renamed from: p */
    private final String f33989p = "#ADADB8";

    /* JADX INFO: renamed from: q */
    private HashMap f33990q = new HashMap();

    /* JADX INFO: renamed from: r */
    private ArrayList f33991r = new ArrayList();

    /* JADX INFO: renamed from: s */
    int f33992s = 2;

    /* JADX INFO: renamed from: t */
    int f33993t;

    public C7804p(WeakReference weakReference, int i8, int i9, boolean z8) {
        this.f33975b = weakReference;
        this.f33976c = z8;
        this.f33983j = i8;
        this.f33984k = i9;
        Drawable drawable = ((Context) weakReference.get()).getDrawable(AbstractC5841m.f25767t);
        Drawable drawable2 = ((Context) weakReference.get()).getDrawable(AbstractC5841m.f25746Q);
        Drawable drawable3 = ((Context) weakReference.get()).getDrawable(AbstractC5841m.f25749b);
        Drawable drawable4 = ((Context) weakReference.get()).getDrawable(AbstractC5841m.f25747R);
        Drawable drawable5 = ((Context) weakReference.get()).getDrawable(AbstractC5841m.f25736G);
        int i10 = this.f33983j;
        drawable.setBounds(0, 0, i10, i10);
        int i11 = this.f33983j;
        drawable2.setBounds(0, 0, i11, i11);
        int i12 = this.f33983j;
        drawable3.setBounds(0, 0, i12, i12);
        int i13 = this.f33983j;
        drawable4.setBounds(0, 0, i13, i13);
        int i14 = this.f33983j;
        drawable5.setBounds(0, 0, i14, i14);
        this.f33978e = new C0975q(drawable);
        this.f33977d = new C0975q(drawable2);
        this.f33980g = new C0975q(drawable3);
        this.f33981h = new C0975q(drawable4);
        this.f33982i = new C0975q(drawable5);
        this.f33993t = new C1635Z((Context) weakReference.get()).m7697j(AbstractC1641d.p.DARK);
        this.f33974a = new C1635Z((Context) weakReference.get()).m7697j(AbstractC1641d.p.BRIGHT);
        m36402a();
    }

    /* JADX INFO: renamed from: a */
    private void m36402a() {
        this.f33991r.add("#FF0000");
        this.f33991r.add("#0000FF");
        this.f33991r.add("#00FF00");
        this.f33991r.add("#B22222");
        this.f33991r.add("#FF7F50");
        this.f33991r.add("#9ACD32");
        this.f33991r.add("#FF4500");
        this.f33991r.add("#2E8B57");
        this.f33991r.add("#DAA520");
        this.f33991r.add("#D2691E");
        this.f33991r.add("#5F9EA0");
        this.f33991r.add("#1E90FF");
        this.f33991r.add("#FF69B4");
        this.f33991r.add("#8A2BE2");
        this.f33991r.add("#00FF7F");
    }

    /* JADX INFO: renamed from: b */
    private SpannableStringBuilder m36403b(C7799k c7799k) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        try {
            if (c7799k.m36308f() == null) {
                return spannableStringBuilder;
            }
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(Color.parseColor("#18fbff"));
            ForegroundColorSpan foregroundColorSpan2 = new ForegroundColorSpan(Color.parseColor("#ff5218"));
            SpannableString spannableString = new SpannableString(c7799k.m36308f());
            spannableString.setSpan(new ForegroundColorSpan(AbstractC0274b.m1180c((Context) this.f33975b.get(), AbstractC5840l.f25718o)), 0, spannableString.length(), 33);
            int iIndexOf = c7799k.m36308f().indexOf(c7799k.m36306d());
            if (iIndexOf == -1 && c7799k.m36308f().contains("An anonymous user gifted")) {
                int iIndexOf2 = c7799k.m36308f().indexOf("anonymous");
                spannableString.setSpan(foregroundColorSpan, iIndexOf2, iIndexOf2 + 9, 33);
            } else if (iIndexOf > -1) {
                spannableString.setSpan(foregroundColorSpan, iIndexOf, c7799k.m36306d().length() + iIndexOf, 33);
            }
            if (c7799k.m36307e() != null && c7799k.m36307e().length() > 0) {
                int iIndexOf3 = c7799k.m36308f().indexOf(c7799k.m36307e());
                spannableString.setSpan(foregroundColorSpan2, iIndexOf3, c7799k.m36307e().length() + iIndexOf3, 33);
            }
            return spannableStringBuilder.append((CharSequence) spannableString);
        } catch (Exception e9) {
            AbstractC1642e.m7753b(e9);
            e9.printStackTrace();
            return spannableStringBuilder;
        }
    }

    /* JADX INFO: renamed from: c */
    private SpannableStringBuilder m36404c(C7799k c7799k) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        try {
            if (c7799k.m36308f() == null) {
                return spannableStringBuilder;
            }
            SpannableString spannableString = new SpannableString(c7799k.m36308f());
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(Color.parseColor("#FFFFFF"));
            ForegroundColorSpan foregroundColorSpan2 = new ForegroundColorSpan(Color.parseColor("#FFFFFF"));
            spannableString.setSpan(new ForegroundColorSpan(AbstractC0274b.m1180c((Context) this.f33975b.get(), AbstractC5840l.f25718o)), 0, spannableString.length(), 33);
            int iIndexOf = c7799k.m36308f().indexOf(c7799k.m36306d());
            spannableString.setSpan(foregroundColorSpan, iIndexOf, c7799k.m36306d().length() + iIndexOf, 33);
            int iLastIndexOf = c7799k.m36308f().lastIndexOf(c7799k.m36306d());
            spannableString.setSpan(foregroundColorSpan2, iLastIndexOf, c7799k.m36306d().length() + iLastIndexOf, 33);
            return spannableStringBuilder.append((CharSequence) spannableString);
        } catch (Exception e9) {
            AbstractC1642e.m7753b(e9);
            e9.printStackTrace();
            return spannableStringBuilder;
        }
    }

    /* JADX INFO: renamed from: e */
    private int m36405e(C7799k c7799k) {
        return (!c7799k.m36320r() || c7799k.m36303a() == null || c7799k.m36303a().length() <= 0) ? AbstractC0274b.m1180c((Context) this.f33975b.get(), AbstractC5840l.f25709f0) : Color.parseColor(c7799k.m36303a());
    }

    /* JADX INFO: renamed from: f */
    private int m36406f(C7799k c7799k) {
        if (!c7799k.m36303a().equals("") && !c7799k.m36303a().equals("#000000") && !c7799k.m36303a().equals("#FFFFFF")) {
            return Color.parseColor(c7799k.m36303a());
        }
        Integer num = (Integer) this.f33990q.get(c7799k.m36311i());
        if (num != null) {
            return Color.parseColor((String) this.f33991r.get(num.intValue()));
        }
        int iNextInt = new Random().nextInt(15);
        this.f33990q.put(c7799k.m36311i(), Integer.valueOf(iNextInt));
        return Color.parseColor((String) this.f33991r.get(iNextInt));
    }

    /* JADX INFO: renamed from: g */
    private int m36407g(int i8, int i9, int i10) {
        return (i10 * i8) / i9;
    }

    /* JADX INFO: renamed from: d */
    public C7799k m36408d(C7799k c7799k) {
        if (c7799k.m36316n()) {
            if (c7799k.m36315m() == AbstractC1641d.o.GIFTED_SUB) {
                c7799k.m36302A(m36403b(c7799k));
                return c7799k;
            }
            if (c7799k.m36315m() == AbstractC1641d.o.NORMAL_SUB) {
                c7799k.m36302A(m36404c(c7799k));
                return c7799k;
            }
        }
        if (c7799k.m36326x()) {
            C0975q c0975q = new C0975q(c7799k.m36314l());
            this.f33979f = c0975q;
            Drawable drawable = c0975q.getDrawable();
            int i8 = this.f33983j;
            drawable.setBounds(0, 0, i8, i8);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (c7799k.m36317o() != null && !c7799k.m36317o().isEmpty()) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(c7799k.m36317o() + "  ");
            spannableStringBuilder2.setSpan(new ForegroundColorSpan(Color.parseColor("#ADADB8")), 0, spannableStringBuilder2.length(), 33);
            spannableStringBuilder2.setSpan(new AbsoluteSizeSpan(12, true), 0, spannableStringBuilder2.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableStringBuilder2);
        }
        if (c7799k.m36324v()) {
            spannableStringBuilder.append("  ").setSpan(this.f33977d, spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 0);
        }
        if (c7799k.m36328z()) {
            spannableStringBuilder.append("  ").setSpan(this.f33981h, spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 0);
        }
        if (c7799k.m36323u()) {
            spannableStringBuilder.append("  ").setSpan(this.f33978e, spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 0);
        }
        if (c7799k.m36326x()) {
            spannableStringBuilder.append("  ").setSpan(this.f33979f, spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 0);
        }
        if (c7799k.m36325w() && this.f33976c) {
            spannableStringBuilder.append("  ").setSpan(this.f33982i, spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 0);
        }
        if (c7799k.m36319q()) {
            spannableStringBuilder.append("  ").setSpan(this.f33980g, spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 0);
        }
        if (c7799k.m36311i() == null) {
            return c7799k;
        }
        if (c7799k.m36312j() != null) {
            AbstractC1642e.m7755d("chat_message", c7799k.m36312j());
        }
        String str = c7799k.m36320r() ? " " : ": ";
        int iM36406f = m36406f(c7799k);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(c7799k.m36311i());
        spannableStringBuilder3.setSpan(new ForegroundColorSpan(iM36406f), 0, spannableStringBuilder3.length(), 33);
        spannableStringBuilder3.setSpan(new StyleSpan(1), 0, spannableStringBuilder3.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableStringBuilder3);
        SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(str);
        spannableStringBuilder4.setSpan(new ForegroundColorSpan(iM36406f), 0, str.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableStringBuilder4);
        SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(c7799k.m36308f());
        spannableStringBuilder5.setSpan(new ForegroundColorSpan(m36405e(c7799k)), 0, spannableStringBuilder5.length(), 33);
        try {
            if (c7799k.m36305c() != null && c7799k.m36305c().size() > 0) {
                for (C7805q c7805q : c7799k.m36305c()) {
                    Iterator it = c7805q.m36412d().iterator();
                    while (it.hasNext()) {
                        String[] strArrSplit = ((String) it.next()).split("-");
                        int i9 = Integer.parseInt(strArrSplit[0]);
                        int i10 = Integer.parseInt(strArrSplit[1]);
                        if (c7805q.m36418j()) {
                            C6927a c6927aM36414f = c7805q.m36414f();
                            int iM36407g = m36407g(c6927aM36414f.getIntrinsicWidth(), c6927aM36414f.getIntrinsicHeight(), this.f33984k);
                            C0975q c0975q2 = new C0975q(c6927aM36414f);
                            c0975q2.getDrawable().setBounds(0, 0, iM36407g, this.f33984k);
                            spannableStringBuilder5.setSpan(c0975q2, i9, i10 + 1, 33);
                        } else {
                            Drawable drawableM36410b = c7805q.m36410b();
                            int iM36407g2 = m36407g(drawableM36410b.getIntrinsicWidth(), drawableM36410b.getIntrinsicHeight(), this.f33984k);
                            C0975q c0975q3 = new C0975q(drawableM36410b);
                            c0975q3.getDrawable().setBounds(0, 0, iM36407g2, this.f33984k);
                            spannableStringBuilder5.setSpan(c0975q3, i9, i10 + 1, 33);
                        }
                    }
                }
            }
        } catch (Exception e9) {
            AbstractC1642e.m7753b(e9);
            e9.printStackTrace();
            AbstractC1618H.m7610a((Context) this.f33975b.get(), "ConstructChatMessage", e9.getMessage(), c7799k.m36312j());
        }
        if (AbstractC1640c.f7086g) {
            if (c7799k.m36308f().contains("@" + AbstractC1640c.f7084e)) {
                spannableStringBuilder5.setSpan(new BackgroundColorSpan(this.f33974a), 0, spannableStringBuilder5.length(), 33);
            }
        }
        if (c7799k.m36321s()) {
            spannableStringBuilder5.setSpan(new BackgroundColorSpan(((Context) this.f33975b.get()).getResources().getColor(AbstractC5840l.f25705d0)), 0, spannableStringBuilder5.length(), 33);
        }
        spannableStringBuilder.append((CharSequence) spannableStringBuilder5);
        spannableStringBuilder.setSpan(new RelativeSizeSpan(1.0f), 0, spannableStringBuilder.length(), 33);
        c7799k.m36302A(spannableStringBuilder);
        return c7799k;
    }
}
