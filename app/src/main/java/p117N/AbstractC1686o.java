package p117N;

import java.util.Locale;

/* JADX INFO: renamed from: N.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1686o {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC1685n f7381a = new e(null, false);

    /* JADX INFO: renamed from: b */
    public static final InterfaceC1685n f7382b = new e(null, true);

    /* JADX INFO: renamed from: c */
    public static final InterfaceC1685n f7383c;

    /* JADX INFO: renamed from: d */
    public static final InterfaceC1685n f7384d;

    /* JADX INFO: renamed from: e */
    public static final InterfaceC1685n f7385e;

    /* JADX INFO: renamed from: f */
    public static final InterfaceC1685n f7386f;

    /* JADX INFO: renamed from: N.o$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class a implements c {

        /* JADX INFO: renamed from: b */
        static final a f7387b = new a(true);

        /* JADX INFO: renamed from: a */
        private final boolean f7388a;

        private a(boolean z8) {
            this.f7388a = z8;
        }

        @Override // p117N.AbstractC1686o.c
        /* JADX INFO: renamed from: a */
        public int mo7989a(CharSequence charSequence, int i8, int i9) {
            int i10 = i9 + i8;
            boolean z8 = false;
            while (i8 < i10) {
                int iM7987a = AbstractC1686o.m7987a(Character.getDirectionality(charSequence.charAt(i8)));
                if (iM7987a != 0) {
                    if (iM7987a != 1) {
                        continue;
                    } else if (!this.f7388a) {
                        return 1;
                    }
                    i8++;
                    z8 = z8;
                } else if (this.f7388a) {
                    return 0;
                }
                z8 = true;
                i8++;
                z8 = z8;
            }
            if (z8) {
                return this.f7388a ? 1 : 0;
            }
            return 2;
        }
    }

    /* JADX INFO: renamed from: N.o$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class b implements c {

        /* JADX INFO: renamed from: a */
        static final b f7389a = new b();

        private b() {
        }

        @Override // p117N.AbstractC1686o.c
        /* JADX INFO: renamed from: a */
        public int mo7989a(CharSequence charSequence, int i8, int i9) {
            int i10 = i9 + i8;
            int iM7988b = 2;
            while (i8 < i10 && iM7988b == 2) {
                iM7988b = AbstractC1686o.m7988b(Character.getDirectionality(charSequence.charAt(i8)));
                i8++;
            }
            return iM7988b;
        }
    }

    /* JADX INFO: renamed from: N.o$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private interface c {
        /* JADX INFO: renamed from: a */
        int mo7989a(CharSequence charSequence, int i8, int i9);
    }

    /* JADX INFO: renamed from: N.o$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static abstract class d implements InterfaceC1685n {

        /* JADX INFO: renamed from: a */
        private final c f7390a;

        d(c cVar) {
            this.f7390a = cVar;
        }

        /* JADX INFO: renamed from: b */
        private boolean m7990b(CharSequence charSequence, int i8, int i9) {
            int iMo7989a = this.f7390a.mo7989a(charSequence, i8, i9);
            if (iMo7989a == 0) {
                return true;
            }
            if (iMo7989a != 1) {
                return mo7991a();
            }
            return false;
        }

        /* JADX INFO: renamed from: a */
        protected abstract boolean mo7991a();

        @Override // p117N.InterfaceC1685n
        public boolean isRtl(CharSequence charSequence, int i8, int i9) {
            if (charSequence == null || i8 < 0 || i9 < 0 || charSequence.length() - i9 < i8) {
                throw new IllegalArgumentException();
            }
            return this.f7390a == null ? mo7991a() : m7990b(charSequence, i8, i9);
        }
    }

    /* JADX INFO: renamed from: N.o$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class e extends d {

        /* JADX INFO: renamed from: b */
        private final boolean f7391b;

        e(c cVar, boolean z8) {
            super(cVar);
            this.f7391b = z8;
        }

        @Override // p117N.AbstractC1686o.d
        /* JADX INFO: renamed from: a */
        protected boolean mo7991a() {
            return this.f7391b;
        }
    }

    /* JADX INFO: renamed from: N.o$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class f extends d {

        /* JADX INFO: renamed from: b */
        static final f f7392b = new f();

        f() {
            super(null);
        }

        @Override // p117N.AbstractC1686o.d
        /* JADX INFO: renamed from: a */
        protected boolean mo7991a() {
            return AbstractC1687p.m7992a(Locale.getDefault()) == 1;
        }
    }

    static {
        b bVar = b.f7389a;
        f7383c = new e(bVar, false);
        f7384d = new e(bVar, true);
        f7385e = new e(a.f7387b, false);
        f7386f = f.f7392b;
    }

    /* JADX INFO: renamed from: a */
    static int m7987a(int i8) {
        if (i8 != 0) {
            return (i8 == 1 || i8 == 2) ? 0 : 2;
        }
        return 1;
    }

    /* JADX INFO: renamed from: b */
    static int m7988b(int i8) {
        if (i8 != 0) {
            if (i8 == 1 || i8 == 2) {
                return 0;
            }
            switch (i8) {
                case 14:
                case 15:
                    break;
                case 16:
                case 17:
                    return 0;
                default:
                    return 2;
            }
        }
        return 1;
    }
}
