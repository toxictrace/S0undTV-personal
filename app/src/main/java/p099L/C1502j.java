package p099L;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;

/* JADX INFO: renamed from: L.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C1502j implements InterfaceC1503k {

    /* JADX INFO: renamed from: c */
    private static final Locale[] f6164c = new Locale[0];

    /* JADX INFO: renamed from: d */
    private static final Locale f6165d = new Locale("en", "XA");

    /* JADX INFO: renamed from: e */
    private static final Locale f6166e = new Locale("ar", "XB");

    /* JADX INFO: renamed from: f */
    private static final Locale f6167f = C1501i.m6985b("en-Latn");

    /* JADX INFO: renamed from: a */
    private final Locale[] f6168a;

    /* JADX INFO: renamed from: b */
    private final String f6169b;

    C1502j(Locale... localeArr) {
        if (localeArr.length == 0) {
            this.f6168a = f6164c;
            this.f6169b = "";
            return;
        }
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        StringBuilder sb = new StringBuilder();
        for (int i8 = 0; i8 < localeArr.length; i8++) {
            Locale locale = localeArr[i8];
            if (locale == null) {
                throw new NullPointerException("list[" + i8 + "] is null");
            }
            if (!hashSet.contains(locale)) {
                Locale locale2 = (Locale) locale.clone();
                arrayList.add(locale2);
                m6989b(sb, locale2);
                if (i8 < localeArr.length - 1) {
                    sb.append(',');
                }
                hashSet.add(locale2);
            }
        }
        this.f6168a = (Locale[]) arrayList.toArray(new Locale[0]);
        this.f6169b = sb.toString();
    }

    /* JADX INFO: renamed from: b */
    static void m6989b(StringBuilder sb, Locale locale) {
        sb.append(locale.getLanguage());
        String country = locale.getCountry();
        if (country == null || country.isEmpty()) {
            return;
        }
        sb.append('-');
        sb.append(locale.getCountry());
    }

    @Override // p099L.InterfaceC1503k
    /* JADX INFO: renamed from: a */
    public Object mo6990a() {
        return null;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1502j)) {
            return false;
        }
        Locale[] localeArr = ((C1502j) obj).f6168a;
        if (this.f6168a.length != localeArr.length) {
            return false;
        }
        int i8 = 0;
        while (true) {
            Locale[] localeArr2 = this.f6168a;
            if (i8 >= localeArr2.length) {
                return true;
            }
            if (!localeArr2[i8].equals(localeArr[i8])) {
                return false;
            }
            i8++;
        }
    }

    @Override // p099L.InterfaceC1503k
    public Locale get(int i8) {
        if (i8 < 0) {
            return null;
        }
        Locale[] localeArr = this.f6168a;
        if (i8 < localeArr.length) {
            return localeArr[i8];
        }
        return null;
    }

    public int hashCode() {
        int iHashCode = 1;
        for (Locale locale : this.f6168a) {
            iHashCode = (iHashCode * 31) + locale.hashCode();
        }
        return iHashCode;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        int i8 = 0;
        while (true) {
            Locale[] localeArr = this.f6168a;
            if (i8 >= localeArr.length) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(localeArr[i8]);
            if (i8 < this.f6168a.length - 1) {
                sb.append(',');
            }
            i8++;
        }
    }
}
