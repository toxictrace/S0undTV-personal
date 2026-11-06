package p086J4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: J4.s */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1319s {

    /* JADX INFO: renamed from: a */
    private final AbstractC1304d f5194a;

    /* JADX INFO: renamed from: b */
    private final boolean f5195b;

    /* JADX INFO: renamed from: c */
    private final d f5196c;

    /* JADX INFO: renamed from: d */
    private final int f5197d;

    /* JADX INFO: renamed from: J4.s$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements d {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AbstractC1304d f5198a;

        /* JADX INFO: renamed from: J4.s$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class C8031a extends c {
            C8031a(C1319s c1319s, CharSequence charSequence) {
                super(c1319s, charSequence);
            }

            @Override // p086J4.C1319s.c
            /* JADX INFO: renamed from: g */
            int mo5690g(int i8) {
                return i8 + 1;
            }

            @Override // p086J4.C1319s.c
            /* JADX INFO: renamed from: h */
            int mo5691h(int i8) {
                return a.this.f5198a.mo5612h(this.f5202p, i8);
            }
        }

        a(AbstractC1304d abstractC1304d) {
            this.f5198a = abstractC1304d;
        }

        @Override // p086J4.C1319s.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public c mo5688a(C1319s c1319s, CharSequence charSequence) {
            return new C8031a(c1319s, charSequence);
        }
    }

    /* JADX INFO: renamed from: J4.s$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b implements d {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f5200a;

        /* JADX INFO: renamed from: J4.s$b$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class a extends c {
            a(C1319s c1319s, CharSequence charSequence) {
                super(c1319s, charSequence);
            }

            @Override // p086J4.C1319s.c
            /* JADX INFO: renamed from: g */
            public int mo5690g(int i8) {
                return i8 + b.this.f5200a.length();
            }

            @Override // p086J4.C1319s.c
            /* JADX INFO: renamed from: h */
            public int mo5691h(int i8) {
                int length = b.this.f5200a.length();
                int length2 = this.f5202p.length() - length;
                while (i8 <= length2) {
                    for (int i9 = 0; i9 < length; i9++) {
                        if (this.f5202p.charAt(i9 + i8) != b.this.f5200a.charAt(i9)) {
                            i8++;
                        }
                    }
                    return i8;
                }
                return -1;
            }
        }

        b(String str) {
            this.f5200a = str;
        }

        @Override // p086J4.C1319s.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public c mo5688a(C1319s c1319s, CharSequence charSequence) {
            return new a(c1319s, charSequence);
        }
    }

    /* JADX INFO: renamed from: J4.s$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static abstract class c extends AbstractC1302b {

        /* JADX INFO: renamed from: p */
        final CharSequence f5202p;

        /* JADX INFO: renamed from: q */
        final AbstractC1304d f5203q;

        /* JADX INFO: renamed from: r */
        final boolean f5204r;

        /* JADX INFO: renamed from: s */
        int f5205s = 0;

        /* JADX INFO: renamed from: t */
        int f5206t;

        protected c(C1319s c1319s, CharSequence charSequence) {
            this.f5203q = c1319s.f5194a;
            this.f5204r = c1319s.f5195b;
            this.f5206t = c1319s.f5197d;
            this.f5202p = charSequence;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p086J4.AbstractC1302b
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public String mo5588c() {
            int i8 = this.f5205s;
            while (true) {
                int i9 = this.f5205s;
                if (i9 == -1) {
                    return (String) m5589d();
                }
                int iMo5691h = mo5691h(i9);
                if (iMo5691h == -1) {
                    iMo5691h = this.f5202p.length();
                    this.f5205s = -1;
                } else {
                    this.f5205s = mo5690g(iMo5691h);
                }
                int i10 = this.f5205s;
                if (i10 == i8) {
                    int i11 = i10 + 1;
                    this.f5205s = i11;
                    if (i11 > this.f5202p.length()) {
                        this.f5205s = -1;
                    }
                } else {
                    while (i8 < iMo5691h && this.f5203q.mo5613m(this.f5202p.charAt(i8))) {
                        i8++;
                    }
                    while (iMo5691h > i8 && this.f5203q.mo5613m(this.f5202p.charAt(iMo5691h - 1))) {
                        iMo5691h--;
                    }
                    if (!this.f5204r || i8 != iMo5691h) {
                        int i12 = this.f5206t;
                        if (i12 == 1) {
                            iMo5691h = this.f5202p.length();
                            this.f5205s = -1;
                            while (iMo5691h > i8 && this.f5203q.mo5613m(this.f5202p.charAt(iMo5691h - 1))) {
                                iMo5691h--;
                            }
                        } else {
                            this.f5206t = i12 - 1;
                        }
                        return this.f5202p.subSequence(i8, iMo5691h).toString();
                    }
                    i8 = this.f5205s;
                }
            }
        }

        /* JADX INFO: renamed from: g */
        abstract int mo5690g(int i8);

        /* JADX INFO: renamed from: h */
        abstract int mo5691h(int i8);
    }

    /* JADX INFO: renamed from: J4.s$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private interface d {
        /* JADX INFO: renamed from: a */
        Iterator mo5688a(C1319s c1319s, CharSequence charSequence);
    }

    private C1319s(d dVar) {
        this(dVar, false, AbstractC1304d.m5606q(), Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: d */
    public static C1319s m5683d(char c9) {
        return m5684e(AbstractC1304d.m5602i(c9));
    }

    /* JADX INFO: renamed from: e */
    public static C1319s m5684e(AbstractC1304d abstractC1304d) {
        AbstractC1315o.m5662p(abstractC1304d);
        return new C1319s(new a(abstractC1304d));
    }

    /* JADX INFO: renamed from: f */
    public static C1319s m5685f(String str) {
        AbstractC1315o.m5651e(str.length() != 0, "The separator may not be the empty string.");
        return str.length() == 1 ? m5683d(str.charAt(0)) : new C1319s(new b(str));
    }

    /* JADX INFO: renamed from: h */
    private Iterator m5686h(CharSequence charSequence) {
        return this.f5196c.mo5688a(this, charSequence);
    }

    /* JADX INFO: renamed from: g */
    public List m5687g(CharSequence charSequence) {
        AbstractC1315o.m5662p(charSequence);
        Iterator itM5686h = m5686h(charSequence);
        ArrayList arrayList = new ArrayList();
        while (itM5686h.hasNext()) {
            arrayList.add((String) itM5686h.next());
        }
        return Collections.unmodifiableList(arrayList);
    }

    private C1319s(d dVar, boolean z8, AbstractC1304d abstractC1304d, int i8) {
        this.f5196c = dVar;
        this.f5195b = z8;
        this.f5194a = abstractC1304d;
        this.f5197d = i8;
    }
}
