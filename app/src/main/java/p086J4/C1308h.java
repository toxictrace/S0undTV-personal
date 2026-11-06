package p086J4;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: J4.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C1308h {

    /* JADX INFO: renamed from: a */
    private final String f5175a;

    /* JADX INFO: renamed from: J4.h$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final C1308h f5176a;

        /* JADX INFO: renamed from: b */
        private final String f5177b;

        /* synthetic */ a(C1308h c1308h, String str, AbstractC1307g abstractC1307g) {
            this(c1308h, str);
        }

        /* JADX INFO: renamed from: a */
        public Appendable m5627a(Appendable appendable, Iterator it) throws IOException {
            AbstractC1315o.m5662p(appendable);
            if (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                appendable.append(this.f5176a.m5625i(entry.getKey()));
                appendable.append(this.f5177b);
                appendable.append(this.f5176a.m5625i(entry.getValue()));
                while (it.hasNext()) {
                    appendable.append(this.f5176a.f5175a);
                    Map.Entry entry2 = (Map.Entry) it.next();
                    appendable.append(this.f5176a.m5625i(entry2.getKey()));
                    appendable.append(this.f5177b);
                    appendable.append(this.f5176a.m5625i(entry2.getValue()));
                }
            }
            return appendable;
        }

        /* JADX INFO: renamed from: b */
        public StringBuilder m5628b(StringBuilder sb, Iterable iterable) {
            return m5629c(sb, iterable.iterator());
        }

        /* JADX INFO: renamed from: c */
        public StringBuilder m5629c(StringBuilder sb, Iterator it) {
            try {
                m5627a(sb, it);
                return sb;
            } catch (IOException e9) {
                throw new AssertionError(e9);
            }
        }

        private a(C1308h c1308h, String str) {
            this.f5176a = c1308h;
            this.f5177b = (String) AbstractC1315o.m5662p(str);
        }
    }

    private C1308h(String str) {
        this.f5175a = (String) AbstractC1315o.m5662p(str);
    }

    /* JADX INFO: renamed from: g */
    public static C1308h m5618g(char c9) {
        return new C1308h(String.valueOf(c9));
    }

    /* JADX INFO: renamed from: h */
    public static C1308h m5619h(String str) {
        return new C1308h(str);
    }

    /* JADX INFO: renamed from: b */
    public Appendable m5620b(Appendable appendable, Iterator it) throws IOException {
        AbstractC1315o.m5662p(appendable);
        if (it.hasNext()) {
            appendable.append(m5625i(it.next()));
            while (it.hasNext()) {
                appendable.append(this.f5175a);
                appendable.append(m5625i(it.next()));
            }
        }
        return appendable;
    }

    /* JADX INFO: renamed from: c */
    public final StringBuilder m5621c(StringBuilder sb, Iterable iterable) {
        return m5622d(sb, iterable.iterator());
    }

    /* JADX INFO: renamed from: d */
    public final StringBuilder m5622d(StringBuilder sb, Iterator it) {
        try {
            m5620b(sb, it);
            return sb;
        } catch (IOException e9) {
            throw new AssertionError(e9);
        }
    }

    /* JADX INFO: renamed from: e */
    public final String m5623e(Iterable iterable) {
        return m5624f(iterable.iterator());
    }

    /* JADX INFO: renamed from: f */
    public final String m5624f(Iterator it) {
        return m5622d(new StringBuilder(), it).toString();
    }

    /* JADX INFO: renamed from: i */
    CharSequence m5625i(Object obj) {
        Objects.requireNonNull(obj);
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }

    /* JADX INFO: renamed from: j */
    public a m5626j(String str) {
        return new a(this, str, null);
    }
}
