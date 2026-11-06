package androidx.leanback.widget.picker;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import p135P.AbstractC1883a0;
import p354m0.AbstractC6591b;
import p354m0.AbstractC6602m;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class DatePicker extends AbstractC3753a {

    /* JADX INFO: renamed from: R */
    private static final int[] f16988R = {5, 2, 1};

    /* JADX INFO: renamed from: E */
    private String f16989E;

    /* JADX INFO: renamed from: F */
    private C3754b f16990F;

    /* JADX INFO: renamed from: G */
    private C3754b f16991G;

    /* JADX INFO: renamed from: H */
    private C3754b f16992H;

    /* JADX INFO: renamed from: I */
    private int f16993I;

    /* JADX INFO: renamed from: J */
    private int f16994J;

    /* JADX INFO: renamed from: K */
    private int f16995K;

    /* JADX INFO: renamed from: L */
    private final DateFormat f16996L;

    /* JADX INFO: renamed from: M */
    private AbstractC3755c.a f16997M;

    /* JADX INFO: renamed from: N */
    private Calendar f16998N;

    /* JADX INFO: renamed from: O */
    private Calendar f16999O;

    /* JADX INFO: renamed from: P */
    private Calendar f17000P;

    /* JADX INFO: renamed from: Q */
    private Calendar f17001Q;

    /* JADX INFO: renamed from: androidx.leanback.widget.picker.DatePicker$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class RunnableC3752a implements Runnable {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ boolean f17002n;

        RunnableC3752a(boolean z8) {
            this.f17002n = z8;
        }

        @Override // java.lang.Runnable
        public void run() {
            DatePicker.this.m18685w(this.f17002n);
        }
    }

    public DatePicker(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC6591b.f28969c);
    }

    /* JADX INFO: renamed from: n */
    private static boolean m18673n(char c9, char[] cArr) {
        for (char c10 : cArr) {
            if (c9 == c10) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: o */
    private boolean m18674o(int i8, int i9, int i10) {
        return (this.f17000P.get(1) == i8 && this.f17000P.get(2) == i10 && this.f17000P.get(5) == i9) ? false : true;
    }

    /* JADX INFO: renamed from: p */
    private boolean m18675p(String str, Calendar calendar) {
        try {
            calendar.setTime(this.f16996L.parse(str));
            return true;
        } catch (ParseException unused) {
            Log.w("DatePicker", "Date: " + str + " not in format: MM/dd/yyyy");
            return false;
        }
    }

    /* JADX INFO: renamed from: q */
    private void m18676q(int i8, int i9, int i10) {
        m18684r(i8, i9, i10, false);
    }

    /* JADX INFO: renamed from: s */
    private void m18677s() {
        AbstractC3755c.a aVarM18711c = AbstractC3755c.m18711c(Locale.getDefault(), getContext().getResources());
        this.f16997M = aVarM18711c;
        this.f17001Q = AbstractC3755c.m18710b(this.f17001Q, aVarM18711c.f17033a);
        this.f16998N = AbstractC3755c.m18710b(this.f16998N, this.f16997M.f17033a);
        this.f16999O = AbstractC3755c.m18710b(this.f16999O, this.f16997M.f17033a);
        this.f17000P = AbstractC3755c.m18710b(this.f17000P, this.f16997M.f17033a);
        C3754b c3754b = this.f16990F;
        if (c3754b != null) {
            c3754b.m18708j(this.f16997M.f17034b);
            m18692d(this.f16993I, this.f16990F);
        }
    }

    /* JADX INFO: renamed from: t */
    private static boolean m18678t(C3754b c3754b, int i8) {
        if (i8 == c3754b.m18702d()) {
            return false;
        }
        c3754b.m18706h(i8);
        return true;
    }

    /* JADX INFO: renamed from: u */
    private static boolean m18679u(C3754b c3754b, int i8) {
        if (i8 == c3754b.m18703e()) {
            return false;
        }
        c3754b.m18707i(i8);
        return true;
    }

    /* JADX INFO: renamed from: v */
    private void m18680v(boolean z8) {
        post(new RunnableC3752a(z8));
    }

    @Override // androidx.leanback.widget.picker.AbstractC3753a
    /* JADX INFO: renamed from: c */
    public final void mo18681c(int i8, int i9) {
        this.f17001Q.setTimeInMillis(this.f17000P.getTimeInMillis());
        int iM18700b = m18691a(i8).m18700b();
        if (i8 == this.f16994J) {
            this.f17001Q.add(5, i9 - iM18700b);
        } else if (i8 == this.f16993I) {
            this.f17001Q.add(2, i9 - iM18700b);
        } else {
            if (i8 != this.f16995K) {
                throw new IllegalArgumentException();
            }
            this.f17001Q.add(1, i9 - iM18700b);
        }
        m18676q(this.f17001Q.get(1), this.f17001Q.get(2), this.f17001Q.get(5));
    }

    public long getDate() {
        return this.f17000P.getTimeInMillis();
    }

    public String getDatePickerFormat() {
        return this.f16989E;
    }

    public long getMaxDate() {
        return this.f16999O.getTimeInMillis();
    }

    public long getMinDate() {
        return this.f16998N.getTimeInMillis();
    }

    /* JADX INFO: renamed from: l */
    List m18682l() {
        String strM18683m = m18683m(this.f16989E);
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        char[] cArr = {'Y', 'y', 'M', 'm', 'D', 'd'};
        boolean z8 = false;
        char c9 = 0;
        for (int i8 = 0; i8 < strM18683m.length(); i8++) {
            char cCharAt = strM18683m.charAt(i8);
            if (cCharAt != ' ') {
                if (cCharAt != '\'') {
                    if (z8 || !m18673n(cCharAt, cArr)) {
                        sb.append(cCharAt);
                    } else if (cCharAt != c9) {
                        arrayList.add(sb.toString());
                        sb.setLength(0);
                    }
                    c9 = cCharAt;
                } else if (z8) {
                    z8 = false;
                } else {
                    sb.setLength(0);
                    z8 = true;
                }
            }
        }
        arrayList.add(sb.toString());
        return arrayList;
    }

    /* JADX INFO: renamed from: m */
    String m18683m(String str) {
        String bestDateTimePattern = android.text.format.DateFormat.getBestDateTimePattern(this.f16997M.f17033a, str);
        return TextUtils.isEmpty(bestDateTimePattern) ? "MM/dd/yyyy" : bestDateTimePattern;
    }

    /* JADX INFO: renamed from: r */
    public void m18684r(int i8, int i9, int i10, boolean z8) {
        if (m18674o(i8, i9, i10)) {
            this.f17000P.set(i8, i9, i10);
            if (this.f17000P.before(this.f16998N)) {
                this.f17000P.setTimeInMillis(this.f16998N.getTimeInMillis());
            } else if (this.f17000P.after(this.f16999O)) {
                this.f17000P.setTimeInMillis(this.f16999O.getTimeInMillis());
            }
            m18680v(z8);
        }
    }

    public void setDate(long j8) {
        this.f17001Q.setTimeInMillis(j8);
        m18684r(this.f17001Q.get(1), this.f17001Q.get(2), this.f17001Q.get(5), false);
    }

    public void setDatePickerFormat(String str) {
        if (TextUtils.isEmpty(str)) {
            str = new String(android.text.format.DateFormat.getDateFormatOrder(getContext()));
        }
        if (TextUtils.equals(this.f16989E, str)) {
            return;
        }
        this.f16989E = str;
        List listM18682l = m18682l();
        if (listM18682l.size() != str.length() + 1) {
            throw new IllegalStateException("Separators size: " + listM18682l.size() + " must equal the size of datePickerFormat: " + str.length() + " + 1");
        }
        setSeparators(listM18682l);
        this.f16991G = null;
        this.f16990F = null;
        this.f16992H = null;
        this.f16993I = -1;
        this.f16994J = -1;
        this.f16995K = -1;
        String upperCase = str.toUpperCase(this.f16997M.f17033a);
        ArrayList arrayList = new ArrayList(3);
        for (int i8 = 0; i8 < upperCase.length(); i8++) {
            char cCharAt = upperCase.charAt(i8);
            if (cCharAt == 'D') {
                if (this.f16991G != null) {
                    throw new IllegalArgumentException("datePicker format error");
                }
                C3754b c3754b = new C3754b();
                this.f16991G = c3754b;
                arrayList.add(c3754b);
                this.f16991G.m18705g("%02d");
                this.f16994J = i8;
            } else if (cCharAt != 'M') {
                if (cCharAt != 'Y') {
                    throw new IllegalArgumentException("datePicker format error");
                }
                if (this.f16992H != null) {
                    throw new IllegalArgumentException("datePicker format error");
                }
                C3754b c3754b2 = new C3754b();
                this.f16992H = c3754b2;
                arrayList.add(c3754b2);
                this.f16995K = i8;
                this.f16992H.m18705g("%d");
            } else {
                if (this.f16990F != null) {
                    throw new IllegalArgumentException("datePicker format error");
                }
                C3754b c3754b3 = new C3754b();
                this.f16990F = c3754b3;
                arrayList.add(c3754b3);
                this.f16990F.m18708j(this.f16997M.f17034b);
                this.f16993I = i8;
            }
        }
        setColumns(arrayList);
        m18680v(false);
    }

    public void setMaxDate(long j8) {
        this.f17001Q.setTimeInMillis(j8);
        if (this.f17001Q.get(1) != this.f16999O.get(1) || this.f17001Q.get(6) == this.f16999O.get(6)) {
            this.f16999O.setTimeInMillis(j8);
            if (this.f17000P.after(this.f16999O)) {
                this.f17000P.setTimeInMillis(this.f16999O.getTimeInMillis());
            }
            m18680v(false);
        }
    }

    public void setMinDate(long j8) {
        this.f17001Q.setTimeInMillis(j8);
        if (this.f17001Q.get(1) != this.f16998N.get(1) || this.f17001Q.get(6) == this.f16998N.get(6)) {
            this.f16998N.setTimeInMillis(j8);
            if (this.f17000P.before(this.f16998N)) {
                this.f17000P.setTimeInMillis(this.f16998N.getTimeInMillis());
            }
            m18680v(false);
        }
    }

    /* JADX INFO: renamed from: w */
    void m18685w(boolean z8) {
        int[] iArr = {this.f16994J, this.f16993I, this.f16995K};
        boolean z9 = true;
        boolean z10 = true;
        for (int length = f16988R.length - 1; length >= 0; length--) {
            int i8 = iArr[length];
            if (i8 >= 0) {
                int i9 = f16988R[length];
                C3754b c3754bM18691a = m18691a(i8);
                boolean zM18679u = (z9 ? m18679u(c3754bM18691a, this.f16998N.get(i9)) : m18679u(c3754bM18691a, this.f17000P.getActualMinimum(i9))) | (z10 ? m18678t(c3754bM18691a, this.f16999O.get(i9)) : m18678t(c3754bM18691a, this.f17000P.getActualMaximum(i9)));
                z9 &= this.f17000P.get(i9) == this.f16998N.get(i9);
                z10 &= this.f17000P.get(i9) == this.f16999O.get(i9);
                if (zM18679u) {
                    m18692d(iArr[length], c3754bM18691a);
                }
                m18693e(iArr[length], this.f17000P.get(i9), z8);
            }
        }
    }

    public DatePicker(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.f16996L = new SimpleDateFormat("MM/dd/yyyy", Locale.getDefault());
        m18677s();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC6602m.f29220D);
        AbstractC1883a0.m8987b0(this, context, AbstractC6602m.f29220D, attributeSet, typedArrayObtainStyledAttributes, 0, 0);
        try {
            String string = typedArrayObtainStyledAttributes.getString(AbstractC6602m.f29221E);
            String string2 = typedArrayObtainStyledAttributes.getString(AbstractC6602m.f29222F);
            String string3 = typedArrayObtainStyledAttributes.getString(AbstractC6602m.f29223G);
            typedArrayObtainStyledAttributes.recycle();
            this.f17001Q.clear();
            if (TextUtils.isEmpty(string) || !m18675p(string, this.f17001Q)) {
                this.f17001Q.set(1900, 0, 1);
            }
            this.f16998N.setTimeInMillis(this.f17001Q.getTimeInMillis());
            this.f17001Q.clear();
            if (TextUtils.isEmpty(string2) || !m18675p(string2, this.f17001Q)) {
                this.f17001Q.set(2100, 0, 1);
            }
            this.f16999O.setTimeInMillis(this.f17001Q.getTimeInMillis());
            setDatePickerFormat(TextUtils.isEmpty(string3) ? new String(android.text.format.DateFormat.getDateFormatOrder(context)) : string3);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }
}
