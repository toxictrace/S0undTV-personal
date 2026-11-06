package p099L;

import android.os.Build;
import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: renamed from: L.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1501i {

    /* JADX INFO: renamed from: b */
    private static final C1501i f6162b = m6984a(new Locale[0]);

    /* JADX INFO: renamed from: a */
    private final InterfaceC1503k f6163a;

    /* JADX INFO: renamed from: L.i$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a {
        /* JADX INFO: renamed from: a */
        static LocaleList m6988a(Locale... localeArr) {
            return new LocaleList(localeArr);
        }
    }

    private C1501i(InterfaceC1503k interfaceC1503k) {
        this.f6163a = interfaceC1503k;
    }

    /* JADX INFO: renamed from: a */
    public static C1501i m6984a(Locale... localeArr) {
        return Build.VERSION.SDK_INT >= 24 ? m6986d(a.m6988a(localeArr)) : new C1501i(new C1502j(localeArr));
    }

    /* JADX INFO: renamed from: b */
    static Locale m6985b(String str) {
        if (str.contains("-")) {
            String[] strArrSplit = str.split("-", -1);
            if (strArrSplit.length > 2) {
                return new Locale(strArrSplit[0], strArrSplit[1], strArrSplit[2]);
            }
            if (strArrSplit.length > 1) {
                return new Locale(strArrSplit[0], strArrSplit[1]);
            }
            if (strArrSplit.length == 1) {
                return new Locale(strArrSplit[0]);
            }
        } else {
            if (!str.contains("_")) {
                return new Locale(str);
            }
            String[] strArrSplit2 = str.split("_", -1);
            if (strArrSplit2.length > 2) {
                return new Locale(strArrSplit2[0], strArrSplit2[1], strArrSplit2[2]);
            }
            if (strArrSplit2.length > 1) {
                return new Locale(strArrSplit2[0], strArrSplit2[1]);
            }
            if (strArrSplit2.length == 1) {
                return new Locale(strArrSplit2[0]);
            }
        }
        throw new IllegalArgumentException("Can not parse language tag: [" + str + "]");
    }

    /* JADX INFO: renamed from: d */
    public static C1501i m6986d(LocaleList localeList) {
        return new C1501i(new C1509q(localeList));
    }

    /* JADX INFO: renamed from: c */
    public Locale m6987c(int i8) {
        return this.f6163a.get(i8);
    }

    public boolean equals(Object obj) {
        return (obj instanceof C1501i) && this.f6163a.equals(((C1501i) obj).f6163a);
    }

    public int hashCode() {
        return this.f6163a.hashCode();
    }

    public String toString() {
        return this.f6163a.toString();
    }
}
