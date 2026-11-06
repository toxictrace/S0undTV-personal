package androidx.leanback.widget;

/* JADX INFO: renamed from: androidx.leanback.widget.H0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C3680H0 {

    /* JADX INFO: renamed from: a */
    private int f16557a = 0;

    /* JADX INFO: renamed from: b */
    public final a f16558b;

    /* JADX INFO: renamed from: c */
    public final a f16559c;

    /* JADX INFO: renamed from: d */
    private a f16560d;

    /* JADX INFO: renamed from: e */
    private a f16561e;

    /* JADX INFO: renamed from: androidx.leanback.widget.H0$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a {

        /* JADX INFO: renamed from: a */
        private int f16562a;

        /* JADX INFO: renamed from: b */
        private int f16563b;

        /* JADX INFO: renamed from: c */
        private int f16564c;

        /* JADX INFO: renamed from: d */
        private int f16565d;

        /* JADX INFO: renamed from: e */
        private int f16566e = 2;

        /* JADX INFO: renamed from: f */
        private int f16567f = 3;

        /* JADX INFO: renamed from: g */
        private int f16568g = 0;

        /* JADX INFO: renamed from: h */
        private float f16569h = 50.0f;

        /* JADX INFO: renamed from: i */
        private int f16570i;

        /* JADX INFO: renamed from: j */
        private int f16571j;

        /* JADX INFO: renamed from: k */
        private int f16572k;

        /* JADX INFO: renamed from: l */
        private boolean f16573l;

        a(String str) {
            m18314s();
        }

        /* JADX INFO: renamed from: A */
        public void m18294A(float f9) {
            if ((f9 < 0.0f || f9 > 100.0f) && f9 != -1.0f) {
                throw new IllegalArgumentException();
            }
            this.f16569h = f9;
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0027, code lost:
        
            r4.f16565d = r4.f16563b - r4.f16571j;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0048, code lost:
        
            r4.f16564c = (r4.f16562a - r4.f16571j) - r5;
         */
        /* JADX INFO: renamed from: B */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void m18295B(int r5, int r6, int r7, int r8) {
            /*
                Method dump skipped, instruction units count: 231
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.leanback.widget.C3680H0.a.m18295B(int, int, int, int):void");
        }

        /* JADX INFO: renamed from: a */
        int m18296a() {
            if (this.f16573l) {
                int i8 = this.f16568g;
                int i9 = i8 >= 0 ? this.f16570i - i8 : -i8;
                float f9 = this.f16569h;
                return f9 != -1.0f ? i9 - ((int) ((this.f16570i * f9) / 100.0f)) : i9;
            }
            int i10 = this.f16568g;
            if (i10 < 0) {
                i10 += this.f16570i;
            }
            float f10 = this.f16569h;
            return f10 != -1.0f ? i10 + ((int) ((this.f16570i * f10) / 100.0f)) : i10;
        }

        /* JADX INFO: renamed from: b */
        int m18297b(int i8, int i9) {
            return i8 - i9;
        }

        /* JADX INFO: renamed from: c */
        public int m18298c() {
            return (this.f16570i - this.f16571j) - this.f16572k;
        }

        /* JADX INFO: renamed from: d */
        public int m18299d() {
            return this.f16564c;
        }

        /* JADX INFO: renamed from: e */
        public int m18300e() {
            return this.f16565d;
        }

        /* JADX INFO: renamed from: f */
        public int m18301f() {
            return this.f16572k;
        }

        /* JADX INFO: renamed from: g */
        public int m18302g() {
            return this.f16571j;
        }

        /* JADX INFO: renamed from: h */
        public int m18303h(int i8) {
            int i9;
            int i10;
            int iM18304i = m18304i();
            int iM18296a = m18296a();
            boolean zM18311p = m18311p();
            boolean zM18310o = m18310o();
            if (!zM18311p) {
                int i11 = this.f16571j;
                int i12 = iM18296a - i11;
                if (this.f16573l ? (this.f16567f & 2) != 0 : (this.f16567f & 1) != 0) {
                    int i13 = this.f16563b;
                    if (i8 - i13 <= i12) {
                        int i14 = i13 - i11;
                        return (zM18310o || i14 <= (i10 = this.f16564c)) ? i14 : i10;
                    }
                }
            }
            if (!zM18310o) {
                int i15 = this.f16572k;
                int i16 = (iM18304i - iM18296a) - i15;
                if (this.f16573l ? (this.f16567f & 1) != 0 : (this.f16567f & 2) != 0) {
                    int i17 = this.f16562a;
                    if (i17 - i8 <= i16) {
                        int i18 = i17 - (iM18304i - i15);
                        return (zM18311p || i18 >= (i9 = this.f16565d)) ? i18 : i9;
                    }
                }
            }
            return m18297b(i8, iM18296a);
        }

        /* JADX INFO: renamed from: i */
        public int m18304i() {
            return this.f16570i;
        }

        /* JADX INFO: renamed from: j */
        public int m18305j() {
            return this.f16567f;
        }

        /* JADX INFO: renamed from: k */
        public int m18306k() {
            return this.f16568g;
        }

        /* JADX INFO: renamed from: l */
        public float m18307l() {
            return this.f16569h;
        }

        /* JADX INFO: renamed from: m */
        public void m18308m() {
            this.f16562a = Integer.MAX_VALUE;
            this.f16564c = Integer.MAX_VALUE;
        }

        /* JADX INFO: renamed from: n */
        public void m18309n() {
            this.f16563b = Integer.MIN_VALUE;
            this.f16565d = Integer.MIN_VALUE;
        }

        /* JADX INFO: renamed from: o */
        public boolean m18310o() {
            return this.f16562a == Integer.MAX_VALUE;
        }

        /* JADX INFO: renamed from: p */
        public boolean m18311p() {
            return this.f16563b == Integer.MIN_VALUE;
        }

        /* JADX INFO: renamed from: q */
        boolean m18312q() {
            return (this.f16566e & 2) != 0;
        }

        /* JADX INFO: renamed from: r */
        boolean m18313r() {
            return (this.f16566e & 1) != 0;
        }

        /* JADX INFO: renamed from: s */
        void m18314s() {
            this.f16563b = Integer.MIN_VALUE;
            this.f16562a = Integer.MAX_VALUE;
        }

        /* JADX INFO: renamed from: t */
        public void m18315t(int i8, int i9) {
            this.f16571j = i8;
            this.f16572k = i9;
        }

        public String toString() {
            return " min:" + this.f16563b + " " + this.f16565d + " max:" + this.f16562a + " " + this.f16564c;
        }

        /* JADX INFO: renamed from: u */
        void m18316u(boolean z8) {
            this.f16566e = z8 ? this.f16566e | 2 : this.f16566e & (-3);
        }

        /* JADX INFO: renamed from: v */
        void m18317v(boolean z8) {
            this.f16566e = z8 ? this.f16566e | 1 : this.f16566e & (-2);
        }

        /* JADX INFO: renamed from: w */
        public void m18318w(boolean z8) {
            this.f16573l = z8;
        }

        /* JADX INFO: renamed from: x */
        public void m18319x(int i8) {
            this.f16570i = i8;
        }

        /* JADX INFO: renamed from: y */
        public void m18320y(int i8) {
            this.f16567f = i8;
        }

        /* JADX INFO: renamed from: z */
        public void m18321z(int i8) {
            this.f16568g = i8;
        }
    }

    C3680H0() {
        a aVar = new a("vertical");
        this.f16558b = aVar;
        a aVar2 = new a("horizontal");
        this.f16559c = aVar2;
        this.f16560d = aVar2;
        this.f16561e = aVar;
    }

    /* JADX INFO: renamed from: a */
    public a m18290a() {
        return this.f16560d;
    }

    /* JADX INFO: renamed from: b */
    public void m18291b() {
        m18290a().m18314s();
    }

    /* JADX INFO: renamed from: c */
    public a m18292c() {
        return this.f16561e;
    }

    /* JADX INFO: renamed from: d */
    public void m18293d(int i8) {
        this.f16557a = i8;
        if (i8 == 0) {
            this.f16560d = this.f16559c;
            this.f16561e = this.f16558b;
        } else {
            this.f16560d = this.f16558b;
            this.f16561e = this.f16559c;
        }
    }

    public String toString() {
        return "horizontal=" + this.f16559c + "; vertical=" + this.f16558b;
    }
}
