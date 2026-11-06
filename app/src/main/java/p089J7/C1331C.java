package p089J7;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Locale;
import p232Z6.AbstractC3123c;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p379o7.AbstractC6817n;
import p379o7.C6810g;
import p379o7.C6815l;
import p379o7.InterfaceC6812i;

/* JADX INFO: renamed from: J7.C */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1331C {

    /* JADX INFO: renamed from: e */
    public static final a f5239e = new a(null);

    /* JADX INFO: renamed from: f */
    private static final C6815l f5240f = new C6815l("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");

    /* JADX INFO: renamed from: g */
    private static final C6815l f5241g = new C6815l(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");

    /* JADX INFO: renamed from: a */
    private final String f5242a;

    /* JADX INFO: renamed from: b */
    private final String f5243b;

    /* JADX INFO: renamed from: c */
    private final String f5244c;

    /* JADX INFO: renamed from: d */
    private final String[] f5245d;

    /* JADX INFO: renamed from: J7.C$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C1331C m5776a(String str) {
            AbstractC6232n.m31003e(str, "<this>");
            InterfaceC6812i interfaceC6812iM32591a = C1331C.f5240f.m32591a(str, 0);
            if (interfaceC6812iM32591a == null) {
                throw new IllegalArgumentException("No subtype found for: \"" + str + '\"');
            }
            String str2 = (String) interfaceC6812iM32591a.mo32579a().get(1);
            Locale locale = Locale.ROOT;
            String lowerCase = str2.toLowerCase(locale);
            AbstractC6232n.m31002d(lowerCase, "toLowerCase(...)");
            String lowerCase2 = ((String) interfaceC6812iM32591a.mo32579a().get(2)).toLowerCase(locale);
            AbstractC6232n.m31002d(lowerCase2, "toLowerCase(...)");
            ArrayList arrayList = new ArrayList();
            int iM32079d = interfaceC6812iM32591a.mo32581c().m32079d();
            while (true) {
                int i8 = iM32079d + 1;
                if (i8 >= str.length()) {
                    return new C1331C(str, lowerCase, lowerCase2, (String[]) arrayList.toArray(new String[0]));
                }
                InterfaceC6812i interfaceC6812iM32591a2 = C1331C.f5241g.m32591a(str, i8);
                if (interfaceC6812iM32591a2 == null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Parameter is not formatted correctly: \"");
                    String strSubstring = str.substring(i8);
                    AbstractC6232n.m31002d(strSubstring, "substring(...)");
                    sb.append(strSubstring);
                    sb.append("\" for: \"");
                    sb.append(str);
                    sb.append('\"');
                    throw new IllegalArgumentException(sb.toString().toString());
                }
                C6810g c6810g = interfaceC6812iM32591a2.mo32580b().get(1);
                String strM32578a = c6810g != null ? c6810g.m32578a() : null;
                if (strM32578a == null) {
                    iM32079d = interfaceC6812iM32591a2.mo32581c().m32079d();
                } else {
                    C6810g c6810g2 = interfaceC6812iM32591a2.mo32580b().get(2);
                    String strM32578a2 = c6810g2 != null ? c6810g2.m32578a() : null;
                    if (strM32578a2 == null) {
                        C6810g c6810g3 = interfaceC6812iM32591a2.mo32580b().get(3);
                        AbstractC6232n.m31000b(c6810g3);
                        strM32578a2 = c6810g3.m32578a();
                    } else if (AbstractC6817n.m32509K0(strM32578a2, '\'', false, 2, null) && AbstractC6817n.m32529W(strM32578a2, '\'', false, 2, null) && strM32578a2.length() > 2) {
                        strM32578a2 = strM32578a2.substring(1, strM32578a2.length() - 1);
                        AbstractC6232n.m31002d(strM32578a2, "substring(...)");
                    }
                    arrayList.add(strM32578a);
                    arrayList.add(strM32578a2);
                    iM32079d = interfaceC6812iM32591a2.mo32581c().m32079d();
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public final C1331C m5777b(String str) {
            AbstractC6232n.m31003e(str, "<this>");
            try {
                return m5776a(str);
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        private a() {
        }
    }

    public C1331C(String str, String str2, String str3, String[] strArr) {
        AbstractC6232n.m31003e(str, "mediaType");
        AbstractC6232n.m31003e(str2, "type");
        AbstractC6232n.m31003e(str3, "subtype");
        AbstractC6232n.m31003e(strArr, "parameterNamesAndValues");
        this.f5242a = str;
        this.f5243b = str2;
        this.f5244c = str3;
        this.f5245d = strArr;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ Charset m5772d(C1331C c1331c, Charset charset, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            charset = null;
        }
        return c1331c.m5774c(charset);
    }

    /* JADX INFO: renamed from: e */
    public static final C1331C m5773e(String str) {
        return f5239e.m5776a(str);
    }

    /* JADX INFO: renamed from: c */
    public final Charset m5774c(Charset charset) {
        String strM5775f = m5775f("charset");
        if (strM5775f == null) {
            return charset;
        }
        try {
            return Charset.forName(strM5775f);
        } catch (IllegalArgumentException unused) {
            return charset;
        }
    }

    public boolean equals(Object obj) {
        return (obj instanceof C1331C) && AbstractC6232n.m30999a(((C1331C) obj).f5242a, this.f5242a);
    }

    /* JADX INFO: renamed from: f */
    public final String m5775f(String str) {
        AbstractC6232n.m31003e(str, "name");
        int i8 = 0;
        int iM14228b = AbstractC3123c.m14228b(0, this.f5245d.length - 1, 2);
        if (iM14228b < 0) {
            return null;
        }
        while (!AbstractC6817n.m32622C(this.f5245d[i8], str, true)) {
            if (i8 == iM14228b) {
                return null;
            }
            i8 += 2;
        }
        return this.f5245d[i8 + 1];
    }

    public int hashCode() {
        return this.f5242a.hashCode();
    }

    public String toString() {
        return this.f5242a;
    }
}
