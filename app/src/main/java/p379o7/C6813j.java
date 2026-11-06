package p379o7;

import java.util.Iterator;
import java.util.List;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import p169S6.AbstractC2356b;
import p169S6.AbstractC2358d;
import p169S6.AbstractC2370p;
import p295f7.InterfaceC6123l;
import p305g7.AbstractC6232n;
import p352l7.C6583c;
import p370n7.AbstractC6746g;

/* JADX INFO: renamed from: o7.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
final class C6813j implements InterfaceC6812i {

    /* JADX INFO: renamed from: a */
    private final Matcher f29700a;

    /* JADX INFO: renamed from: b */
    private final CharSequence f29701b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC6811h f29702c;

    /* JADX INFO: renamed from: d */
    private List f29703d;

    /* JADX INFO: renamed from: o7.j$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a extends AbstractC2358d {
        a() {
        }

        @Override // p169S6.AbstractC2356b, java.util.Collection
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof String) {
                return m32584f((String) obj);
            }
            return false;
        }

        @Override // p169S6.AbstractC2356b
        /* JADX INFO: renamed from: d */
        public int mo10946d() {
            return C6813j.this.m32583e().groupCount() + 1;
        }

        /* JADX INFO: renamed from: f */
        public /* bridge */ boolean m32584f(String str) {
            return super.contains(str);
        }

        @Override // p169S6.AbstractC2358d, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof String) {
                return m32586m((String) obj);
            }
            return -1;
        }

        @Override // p169S6.AbstractC2358d, java.util.List
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public String get(int i8) {
            String strGroup = C6813j.this.m32583e().group(i8);
            return strGroup == null ? "" : strGroup;
        }

        @Override // p169S6.AbstractC2358d, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof String) {
                return m32587n((String) obj);
            }
            return -1;
        }

        /* JADX INFO: renamed from: m */
        public /* bridge */ int m32586m(String str) {
            return super.indexOf(str);
        }

        /* JADX INFO: renamed from: n */
        public /* bridge */ int m32587n(String str) {
            return super.lastIndexOf(str);
        }
    }

    /* JADX INFO: renamed from: o7.j$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b extends AbstractC2356b implements InterfaceC6811h {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: m */
        public static final C6810g m32589m(b bVar, int i8) {
            return bVar.get(i8);
        }

        @Override // p169S6.AbstractC2356b, java.util.Collection
        public final /* bridge */ boolean contains(Object obj) {
            if (obj == null ? true : obj instanceof C6810g) {
                return m32590l((C6810g) obj);
            }
            return false;
        }

        @Override // p169S6.AbstractC2356b
        /* JADX INFO: renamed from: d */
        public int mo10946d() {
            return C6813j.this.m32583e().groupCount() + 1;
        }

        @Override // p379o7.InterfaceC6811h
        public C6810g get(int i8) {
            C6583c c6583cM32597d = AbstractC6816m.m32597d(C6813j.this.m32583e(), i8);
            if (c6583cM32597d.m32085n().intValue() < 0) {
                return null;
            }
            String strGroup = C6813j.this.m32583e().group(i8);
            AbstractC6232n.m31002d(strGroup, "group(...)");
            return new C6810g(strGroup, c6583cM32597d);
        }

        @Override // p169S6.AbstractC2356b, java.util.Collection
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return AbstractC6746g.m32387j(AbstractC2370p.m11058F(AbstractC2370p.m11037k(this)), new InterfaceC6123l() { // from class: o7.k
                @Override // p295f7.InterfaceC6123l
                /* JADX INFO: renamed from: a */
                public final Object mo103a(Object obj) {
                    return C6813j.b.m32589m(this.f29706n, ((Integer) obj).intValue());
                }
            }).iterator();
        }

        /* JADX INFO: renamed from: l */
        public /* bridge */ boolean m32590l(C6810g c6810g) {
            return super.contains(c6810g);
        }
    }

    public C6813j(Matcher matcher, CharSequence charSequence) {
        AbstractC6232n.m31003e(matcher, "matcher");
        AbstractC6232n.m31003e(charSequence, "input");
        this.f29700a = matcher;
        this.f29701b = charSequence;
        this.f29702c = new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public final MatchResult m32583e() {
        return this.f29700a;
    }

    @Override // p379o7.InterfaceC6812i
    /* JADX INFO: renamed from: a */
    public List mo32579a() {
        if (this.f29703d == null) {
            this.f29703d = new a();
        }
        List list = this.f29703d;
        AbstractC6232n.m31000b(list);
        return list;
    }

    @Override // p379o7.InterfaceC6812i
    /* JADX INFO: renamed from: b */
    public InterfaceC6811h mo32580b() {
        return this.f29702c;
    }

    @Override // p379o7.InterfaceC6812i
    /* JADX INFO: renamed from: c */
    public C6583c mo32581c() {
        return AbstractC6816m.m32596c(m32583e());
    }
}
