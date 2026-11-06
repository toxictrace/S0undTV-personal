package p086J4;

import java.util.Arrays;

/* JADX INFO: renamed from: J4.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1304d implements InterfaceC1316p {

    /* JADX INFO: renamed from: J4.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a extends AbstractC1304d {

        /* JADX INFO: renamed from: n */
        final AbstractC1304d f5162n;

        /* JADX INFO: renamed from: o */
        final AbstractC1304d f5163o;

        a(AbstractC1304d abstractC1304d, AbstractC1304d abstractC1304d2) {
            this.f5162n = (AbstractC1304d) AbstractC1315o.m5662p(abstractC1304d);
            this.f5163o = (AbstractC1304d) AbstractC1315o.m5662p(abstractC1304d2);
        }

        @Override // p086J4.InterfaceC1316p
        public /* bridge */ /* synthetic */ boolean apply(Object obj) {
            return super.m5610e((Character) obj);
        }

        @Override // p086J4.AbstractC1304d
        /* JADX INFO: renamed from: m */
        public boolean mo5613m(char c9) {
            return this.f5162n.mo5613m(c9) && this.f5163o.mo5613m(c9);
        }

        public String toString() {
            return "CharMatcher.and(" + this.f5162n + ", " + this.f5163o + ")";
        }
    }

    /* JADX INFO: renamed from: J4.d$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b extends j {

        /* JADX INFO: renamed from: o */
        static final AbstractC1304d f5164o = new b();

        private b() {
            super("CharMatcher.any()");
        }

        @Override // p086J4.AbstractC1304d
        /* JADX INFO: renamed from: b */
        public AbstractC1304d mo5609b(AbstractC1304d abstractC1304d) {
            return (AbstractC1304d) AbstractC1315o.m5662p(abstractC1304d);
        }

        @Override // p086J4.AbstractC1304d
        /* JADX INFO: renamed from: g */
        public int mo5611g(CharSequence charSequence) {
            return charSequence.length() == 0 ? -1 : 0;
        }

        @Override // p086J4.AbstractC1304d
        /* JADX INFO: renamed from: h */
        public int mo5612h(CharSequence charSequence, int i8) {
            int length = charSequence.length();
            AbstractC1315o.m5664r(i8, length);
            if (i8 == length) {
                return -1;
            }
            return i8;
        }

        @Override // p086J4.AbstractC1304d
        /* JADX INFO: renamed from: m */
        public boolean mo5613m(char c9) {
            return true;
        }

        @Override // p086J4.AbstractC1304d
        /* JADX INFO: renamed from: n */
        public boolean mo5614n(CharSequence charSequence) {
            AbstractC1315o.m5662p(charSequence);
            return true;
        }

        @Override // p086J4.AbstractC1304d
        /* JADX INFO: renamed from: o */
        public boolean mo5615o(CharSequence charSequence) {
            return charSequence.length() == 0;
        }

        @Override // p086J4.AbstractC1304d.e, p086J4.AbstractC1304d
        /* JADX INFO: renamed from: p */
        public AbstractC1304d mo5616p() {
            return AbstractC1304d.m5606q();
        }
    }

    /* JADX INFO: renamed from: J4.d$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class c extends AbstractC1304d {

        /* JADX INFO: renamed from: n */
        private final char[] f5165n;

        public c(CharSequence charSequence) {
            char[] charArray = charSequence.toString().toCharArray();
            this.f5165n = charArray;
            Arrays.sort(charArray);
        }

        @Override // p086J4.InterfaceC1316p
        public /* bridge */ /* synthetic */ boolean apply(Object obj) {
            return super.m5610e((Character) obj);
        }

        @Override // p086J4.AbstractC1304d
        /* JADX INFO: renamed from: m */
        public boolean mo5613m(char c9) {
            return Arrays.binarySearch(this.f5165n, c9) >= 0;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("CharMatcher.anyOf(\"");
            for (char c9 : this.f5165n) {
                sb.append(AbstractC1304d.m5608s(c9));
            }
            sb.append("\")");
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: J4.d$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class d extends j {

        /* JADX INFO: renamed from: o */
        static final AbstractC1304d f5166o = new d();

        d() {
            super("CharMatcher.ascii()");
        }

        @Override // p086J4.AbstractC1304d
        /* JADX INFO: renamed from: m */
        public boolean mo5613m(char c9) {
            return c9 <= 127;
        }
    }

    /* JADX INFO: renamed from: J4.d$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static abstract class e extends AbstractC1304d {
        e() {
        }

        @Override // p086J4.InterfaceC1316p
        public /* bridge */ /* synthetic */ boolean apply(Object obj) {
            return super.m5610e((Character) obj);
        }

        @Override // p086J4.AbstractC1304d
        /* JADX INFO: renamed from: p */
        public AbstractC1304d mo5616p() {
            return new l(this);
        }
    }

    /* JADX INFO: renamed from: J4.d$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class f extends e {

        /* JADX INFO: renamed from: n */
        private final char f5167n;

        f(char c9) {
            this.f5167n = c9;
        }

        @Override // p086J4.AbstractC1304d
        /* JADX INFO: renamed from: b */
        public AbstractC1304d mo5609b(AbstractC1304d abstractC1304d) {
            return abstractC1304d.mo5613m(this.f5167n) ? this : AbstractC1304d.m5606q();
        }

        @Override // p086J4.AbstractC1304d
        /* JADX INFO: renamed from: m */
        public boolean mo5613m(char c9) {
            return c9 == this.f5167n;
        }

        @Override // p086J4.AbstractC1304d.e, p086J4.AbstractC1304d
        /* JADX INFO: renamed from: p */
        public AbstractC1304d mo5616p() {
            return AbstractC1304d.m5604k(this.f5167n);
        }

        public String toString() {
            return "CharMatcher.is('" + AbstractC1304d.m5608s(this.f5167n) + "')";
        }
    }

    /* JADX INFO: renamed from: J4.d$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class g extends e {

        /* JADX INFO: renamed from: n */
        private final char f5168n;

        /* JADX INFO: renamed from: o */
        private final char f5169o;

        g(char c9, char c10) {
            this.f5168n = c9;
            this.f5169o = c10;
        }

        @Override // p086J4.AbstractC1304d
        /* JADX INFO: renamed from: m */
        public boolean mo5613m(char c9) {
            return c9 == this.f5168n || c9 == this.f5169o;
        }

        public String toString() {
            return "CharMatcher.anyOf(\"" + AbstractC1304d.m5608s(this.f5168n) + AbstractC1304d.m5608s(this.f5169o) + "\")";
        }
    }

    /* JADX INFO: renamed from: J4.d$h */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class h extends e {

        /* JADX INFO: renamed from: n */
        private final char f5170n;

        h(char c9) {
            this.f5170n = c9;
        }

        @Override // p086J4.AbstractC1304d
        /* JADX INFO: renamed from: b */
        public AbstractC1304d mo5609b(AbstractC1304d abstractC1304d) {
            return abstractC1304d.mo5613m(this.f5170n) ? super.mo5609b(abstractC1304d) : abstractC1304d;
        }

        @Override // p086J4.AbstractC1304d
        /* JADX INFO: renamed from: m */
        public boolean mo5613m(char c9) {
            return c9 != this.f5170n;
        }

        @Override // p086J4.AbstractC1304d.e, p086J4.AbstractC1304d
        /* JADX INFO: renamed from: p */
        public AbstractC1304d mo5616p() {
            return AbstractC1304d.m5602i(this.f5170n);
        }

        public String toString() {
            return "CharMatcher.isNot('" + AbstractC1304d.m5608s(this.f5170n) + "')";
        }
    }

    /* JADX INFO: renamed from: J4.d$i */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class i extends j {

        /* JADX INFO: renamed from: o */
        static final AbstractC1304d f5171o = new i();

        private i() {
            super("CharMatcher.javaIsoControl()");
        }

        @Override // p086J4.AbstractC1304d
        /* JADX INFO: renamed from: m */
        public boolean mo5613m(char c9) {
            if (c9 > 31) {
                return c9 >= 127 && c9 <= 159;
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: J4.d$j */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static abstract class j extends e {

        /* JADX INFO: renamed from: n */
        private final String f5172n;

        j(String str) {
            this.f5172n = (String) AbstractC1315o.m5662p(str);
        }

        public final String toString() {
            return this.f5172n;
        }
    }

    /* JADX INFO: renamed from: J4.d$k */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class k extends AbstractC1304d {

        /* JADX INFO: renamed from: n */
        final AbstractC1304d f5173n;

        k(AbstractC1304d abstractC1304d) {
            this.f5173n = (AbstractC1304d) AbstractC1315o.m5662p(abstractC1304d);
        }

        @Override // p086J4.InterfaceC1316p
        public /* bridge */ /* synthetic */ boolean apply(Object obj) {
            return super.m5610e((Character) obj);
        }

        @Override // p086J4.AbstractC1304d
        /* JADX INFO: renamed from: m */
        public boolean mo5613m(char c9) {
            return !this.f5173n.mo5613m(c9);
        }

        @Override // p086J4.AbstractC1304d
        /* JADX INFO: renamed from: n */
        public boolean mo5614n(CharSequence charSequence) {
            return this.f5173n.mo5615o(charSequence);
        }

        @Override // p086J4.AbstractC1304d
        /* JADX INFO: renamed from: o */
        public boolean mo5615o(CharSequence charSequence) {
            return this.f5173n.mo5614n(charSequence);
        }

        @Override // p086J4.AbstractC1304d
        /* JADX INFO: renamed from: p */
        public AbstractC1304d mo5616p() {
            return this.f5173n;
        }

        public String toString() {
            return this.f5173n + ".negate()";
        }
    }

    /* JADX INFO: renamed from: J4.d$l */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class l extends k {
        l(AbstractC1304d abstractC1304d) {
            super(abstractC1304d);
        }
    }

    /* JADX INFO: renamed from: J4.d$m */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class m extends j {

        /* JADX INFO: renamed from: o */
        static final AbstractC1304d f5174o = new m();

        private m() {
            super("CharMatcher.none()");
        }

        @Override // p086J4.AbstractC1304d
        /* JADX INFO: renamed from: b */
        public AbstractC1304d mo5609b(AbstractC1304d abstractC1304d) {
            AbstractC1315o.m5662p(abstractC1304d);
            return this;
        }

        @Override // p086J4.AbstractC1304d
        /* JADX INFO: renamed from: g */
        public int mo5611g(CharSequence charSequence) {
            AbstractC1315o.m5662p(charSequence);
            return -1;
        }

        @Override // p086J4.AbstractC1304d
        /* JADX INFO: renamed from: h */
        public int mo5612h(CharSequence charSequence, int i8) {
            AbstractC1315o.m5664r(i8, charSequence.length());
            return -1;
        }

        @Override // p086J4.AbstractC1304d
        /* JADX INFO: renamed from: m */
        public boolean mo5613m(char c9) {
            return false;
        }

        @Override // p086J4.AbstractC1304d
        /* JADX INFO: renamed from: n */
        public boolean mo5614n(CharSequence charSequence) {
            return charSequence.length() == 0;
        }

        @Override // p086J4.AbstractC1304d
        /* JADX INFO: renamed from: o */
        public boolean mo5615o(CharSequence charSequence) {
            AbstractC1315o.m5662p(charSequence);
            return true;
        }

        @Override // p086J4.AbstractC1304d.e, p086J4.AbstractC1304d
        /* JADX INFO: renamed from: p */
        public AbstractC1304d mo5616p() {
            return AbstractC1304d.m5599c();
        }
    }

    protected AbstractC1304d() {
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC1304d m5599c() {
        return b.f5164o;
    }

    /* JADX INFO: renamed from: d */
    public static AbstractC1304d m5600d(CharSequence charSequence) {
        int length = charSequence.length();
        if (length == 0) {
            return m5606q();
        }
        if (length != 1) {
            return length != 2 ? new c(charSequence) : m5603j(charSequence.charAt(0), charSequence.charAt(1));
        }
        return m5602i(charSequence.charAt(0));
    }

    /* JADX INFO: renamed from: f */
    public static AbstractC1304d m5601f() {
        return d.f5166o;
    }

    /* JADX INFO: renamed from: i */
    public static AbstractC1304d m5602i(char c9) {
        return new f(c9);
    }

    /* JADX INFO: renamed from: j */
    private static g m5603j(char c9, char c10) {
        return new g(c9, c10);
    }

    /* JADX INFO: renamed from: k */
    public static AbstractC1304d m5604k(char c9) {
        return new h(c9);
    }

    /* JADX INFO: renamed from: l */
    public static AbstractC1304d m5605l() {
        return i.f5171o;
    }

    /* JADX INFO: renamed from: q */
    public static AbstractC1304d m5606q() {
        return m.f5174o;
    }

    /* JADX INFO: renamed from: r */
    public static AbstractC1304d m5607r(CharSequence charSequence) {
        return m5600d(charSequence).mo5616p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public static String m5608s(char c9) {
        char[] cArr = new char[6];
        cArr[0] = '\\';
        cArr[1] = 'u';
        cArr[2] = 0;
        cArr[3] = 0;
        cArr[4] = 0;
        cArr[5] = 0;
        for (int i8 = 0; i8 < 4; i8++) {
            cArr[5 - i8] = "0123456789ABCDEF".charAt(c9 & 15);
            c9 = (char) (c9 >> 4);
        }
        return String.copyValueOf(cArr);
    }

    /* JADX INFO: renamed from: b */
    public AbstractC1304d mo5609b(AbstractC1304d abstractC1304d) {
        return new a(this, abstractC1304d);
    }

    /* JADX INFO: renamed from: e */
    public boolean m5610e(Character ch) {
        return mo5613m(ch.charValue());
    }

    /* JADX INFO: renamed from: g */
    public int mo5611g(CharSequence charSequence) {
        return mo5612h(charSequence, 0);
    }

    /* JADX INFO: renamed from: h */
    public int mo5612h(CharSequence charSequence, int i8) {
        int length = charSequence.length();
        AbstractC1315o.m5664r(i8, length);
        while (i8 < length) {
            if (mo5613m(charSequence.charAt(i8))) {
                return i8;
            }
            i8++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: m */
    public abstract boolean mo5613m(char c9);

    /* JADX INFO: renamed from: n */
    public boolean mo5614n(CharSequence charSequence) {
        for (int length = charSequence.length() - 1; length >= 0; length--) {
            if (!mo5613m(charSequence.charAt(length))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: o */
    public boolean mo5615o(CharSequence charSequence) {
        return mo5611g(charSequence) == -1;
    }

    /* JADX INFO: renamed from: p */
    public AbstractC1304d mo5616p() {
        return new k(this);
    }
}
