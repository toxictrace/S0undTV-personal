package p083J1;

import android.content.res.Resources;
import android.text.TextUtils;
import java.util.Locale;
import p010B0.AbstractC0144e0;
import p086J4.AbstractC1315o;
import p463y0.AbstractC7848F;
import p463y0.C7889x;

/* JADX INFO: renamed from: J1.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C1240e implements InterfaceC1235E {

    /* JADX INFO: renamed from: a */
    private final Resources f4960a;

    public C1240e(Resources resources) {
        this.f4960a = (Resources) AbstractC1315o.m5662p(resources);
    }

    /* JADX INFO: renamed from: b */
    private String m5415b(C7889x c7889x) {
        int i8 = c7889x.f34865K;
        if (i8 == -1 || i8 < 1) {
            return "";
        }
        if (i8 == 1) {
            return this.f4960a.getString(AbstractC1232B.f4876q);
        }
        if (i8 == 2) {
            return this.f4960a.getString(AbstractC1232B.f4885z);
        }
        if (i8 == 6 || i8 == 7) {
            return this.f4960a.getString(AbstractC1232B.f4856B);
        }
        return i8 != 8 ? this.f4960a.getString(AbstractC1232B.f4855A) : this.f4960a.getString(AbstractC1232B.f4857C);
    }

    /* JADX INFO: renamed from: c */
    private String m5416c(C7889x c7889x) {
        int i8 = c7889x.f34887k;
        return i8 == -1 ? "" : this.f4960a.getString(AbstractC1232B.f4875p, Float.valueOf(i8 / 1000000.0f));
    }

    /* JADX INFO: renamed from: d */
    private String m5417d(C7889x c7889x) {
        return TextUtils.isEmpty(c7889x.f34878b) ? "" : c7889x.f34878b;
    }

    /* JADX INFO: renamed from: e */
    private String m5418e(C7889x c7889x) {
        String strM5423j = m5423j(m5419f(c7889x), m5421h(c7889x));
        return TextUtils.isEmpty(strM5423j) ? m5417d(c7889x) : strM5423j;
    }

    /* JADX INFO: renamed from: f */
    private String m5419f(C7889x c7889x) {
        String str = c7889x.f34880d;
        if (TextUtils.isEmpty(str) || "und".equals(str)) {
            return "";
        }
        Locale localeForLanguageTag = Locale.forLanguageTag(str);
        Locale localeM373a0 = AbstractC0144e0.m373a0();
        String displayName = localeForLanguageTag.getDisplayName(localeM373a0);
        if (TextUtils.isEmpty(displayName)) {
            return "";
        }
        try {
            int iOffsetByCodePoints = displayName.offsetByCodePoints(0, 1);
            return displayName.substring(0, iOffsetByCodePoints).toUpperCase(localeM373a0) + displayName.substring(iOffsetByCodePoints);
        } catch (IndexOutOfBoundsException unused) {
            return displayName;
        }
    }

    /* JADX INFO: renamed from: g */
    private String m5420g(C7889x c7889x) {
        int i8 = c7889x.f34900x;
        int i9 = c7889x.f34901y;
        return (i8 == -1 || i9 == -1) ? "" : this.f4960a.getString(AbstractC1232B.f4877r, Integer.valueOf(i8), Integer.valueOf(i9));
    }

    /* JADX INFO: renamed from: h */
    private String m5421h(C7889x c7889x) {
        String string = (c7889x.f34882f & 2) != 0 ? this.f4960a.getString(AbstractC1232B.f4878s) : "";
        if ((c7889x.f34882f & 4) != 0) {
            string = m5423j(string, this.f4960a.getString(AbstractC1232B.f4881v));
        }
        if ((c7889x.f34882f & 8) != 0) {
            string = m5423j(string, this.f4960a.getString(AbstractC1232B.f4880u));
        }
        return (c7889x.f34882f & 1088) != 0 ? m5423j(string, this.f4960a.getString(AbstractC1232B.f4879t)) : string;
    }

    /* JADX INFO: renamed from: i */
    private static int m5422i(C7889x c7889x) {
        int iM36759k = AbstractC7848F.m36759k(c7889x.f34893q);
        if (iM36759k != -1) {
            return iM36759k;
        }
        if (AbstractC7848F.m36762n(c7889x.f34888l) != null) {
            return 2;
        }
        if (AbstractC7848F.m36751c(c7889x.f34888l) != null) {
            return 1;
        }
        if (c7889x.f34900x == -1 && c7889x.f34901y == -1) {
            return (c7889x.f34865K == -1 && c7889x.f34867M == -1) ? -1 : 1;
        }
        return 2;
    }

    /* JADX INFO: renamed from: j */
    private String m5423j(String... strArr) {
        String string = "";
        for (String str : strArr) {
            if (!str.isEmpty()) {
                string = TextUtils.isEmpty(string) ? str : this.f4960a.getString(AbstractC1232B.f4874o, string, str);
            }
        }
        return string;
    }

    @Override // p083J1.InterfaceC1235E
    /* JADX INFO: renamed from: a */
    public String mo5412a(C7889x c7889x) {
        String strM5423j;
        int iM5422i = m5422i(c7889x);
        if (iM5422i == 2) {
            strM5423j = m5423j(m5421h(c7889x), m5420g(c7889x), m5416c(c7889x));
        } else {
            strM5423j = iM5422i == 1 ? m5423j(m5418e(c7889x), m5415b(c7889x), m5416c(c7889x)) : m5418e(c7889x);
        }
        if (!strM5423j.isEmpty()) {
            return strM5423j;
        }
        String str = c7889x.f34880d;
        return (str == null || str.trim().isEmpty()) ? this.f4960a.getString(AbstractC1232B.f4858D) : this.f4960a.getString(AbstractC1232B.f4859E, str);
    }
}
