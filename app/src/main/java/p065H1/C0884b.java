package p065H1;

import android.net.Uri;
import android.util.Pair;
import java.util.List;
import java.util.Map;
import p010B0.AbstractC0144e0;
import p010B0.AbstractC0156k0;
import p010B0.AbstractC0172u;
import p010B0.C0118I;
import p086J4.AbstractC1315o;
import p226Z0.AbstractC3031r;
import p226Z0.AbstractC3037x;
import p226Z0.C3000O;
import p226Z0.InterfaceC3010Z;
import p226Z0.InterfaceC3032s;
import p226Z0.InterfaceC3033t;
import p226Z0.InterfaceC3034u;
import p226Z0.InterfaceC3038y;
import p446w1.InterfaceC7679t;
import p463y0.C7849G;
import p463y0.C7889x;

/* JADX INFO: renamed from: H1.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0884b implements InterfaceC3032s {

    /* JADX INFO: renamed from: h */
    public static final InterfaceC3038y f3485h = new InterfaceC3038y() { // from class: H1.a
        @Override // p226Z0.InterfaceC3038y
        /* JADX INFO: renamed from: a */
        public /* synthetic */ InterfaceC3038y mo2924a(InterfaceC7679t.a aVar) {
            return AbstractC3037x.m14014d(this, aVar);
        }

        @Override // p226Z0.InterfaceC3038y
        /* JADX INFO: renamed from: b */
        public /* synthetic */ InterfaceC3038y mo2925b(int i8) {
            return AbstractC3037x.m14012b(this, i8);
        }

        @Override // p226Z0.InterfaceC3038y
        /* JADX INFO: renamed from: c */
        public final InterfaceC3032s[] mo2926c() {
            return C0884b.m3931h();
        }

        @Override // p226Z0.InterfaceC3038y
        /* JADX INFO: renamed from: d */
        public /* synthetic */ InterfaceC3038y mo2927d(boolean z8) {
            return AbstractC3037x.m14013c(this, z8);
        }

        @Override // p226Z0.InterfaceC3038y
        /* JADX INFO: renamed from: e */
        public /* synthetic */ InterfaceC3032s[] mo2928e(Uri uri, Map map) {
            return AbstractC3037x.m14011a(this, uri, map);
        }
    };

    /* JADX INFO: renamed from: a */
    private InterfaceC3034u f3486a;

    /* JADX INFO: renamed from: b */
    private InterfaceC3010Z f3487b;

    /* JADX INFO: renamed from: e */
    private b f3490e;

    /* JADX INFO: renamed from: c */
    private int f3488c = 0;

    /* JADX INFO: renamed from: d */
    private long f3489d = -1;

    /* JADX INFO: renamed from: f */
    private int f3491f = -1;

    /* JADX INFO: renamed from: g */
    private long f3492g = -1;

    /* JADX INFO: renamed from: H1.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a implements b {

        /* JADX INFO: renamed from: m */
        private static final int[] f3493m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};

        /* JADX INFO: renamed from: n */
        private static final int[] f3494n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, 209, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};

        /* JADX INFO: renamed from: a */
        private final InterfaceC3034u f3495a;

        /* JADX INFO: renamed from: b */
        private final InterfaceC3010Z f3496b;

        /* JADX INFO: renamed from: c */
        private final C0885c f3497c;

        /* JADX INFO: renamed from: d */
        private final int f3498d;

        /* JADX INFO: renamed from: e */
        private final byte[] f3499e;

        /* JADX INFO: renamed from: f */
        private final C0118I f3500f;

        /* JADX INFO: renamed from: g */
        private final int f3501g;

        /* JADX INFO: renamed from: h */
        private final C7889x f3502h;

        /* JADX INFO: renamed from: i */
        private int f3503i;

        /* JADX INFO: renamed from: j */
        private long f3504j;

        /* JADX INFO: renamed from: k */
        private int f3505k;

        /* JADX INFO: renamed from: l */
        private long f3506l;

        public a(InterfaceC3034u interfaceC3034u, InterfaceC3010Z interfaceC3010Z, C0885c c0885c) throws C7849G {
            this.f3495a = interfaceC3034u;
            this.f3496b = interfaceC3010Z;
            this.f3497c = c0885c;
            int iMax = Math.max(1, c0885c.f3517c / 10);
            this.f3501g = iMax;
            C0118I c0118i = new C0118I(c0885c.f3521g);
            c0118i.m151L();
            int iM151L = c0118i.m151L();
            this.f3498d = iM151L;
            int i8 = c0885c.f3516b;
            int i9 = (((c0885c.f3519e - (i8 * 4)) * 8) / (c0885c.f3520f * i8)) + 1;
            if (iM151L == i9) {
                int iM402k = AbstractC0144e0.m402k(iMax, iM151L);
                this.f3499e = new byte[c0885c.f3519e * iM402k];
                this.f3500f = new C0118I(iM402k * m3942h(iM151L, i8));
                int i10 = ((c0885c.f3517c * c0885c.f3519e) * 8) / iM151L;
                this.f3502h = new C7889x.b().m37095G0("audio/raw").m37107X(i10).m37089A0(i10).m37130u0(m3942h(iMax, i8)).m37108Y(c0885c.f3516b).m37109Z(AbstractC0156k0.m527c(c0885c.f3522h)).m37096H0(c0885c.f3517c).m37135z0(2).m37104U();
                return;
            }
            throw C7849G.m36770a("Expected frames per block: " + i9 + "; got: " + iM151L, null);
        }

        /* JADX INFO: renamed from: d */
        private void m3938d(byte[] bArr, int i8, C0118I c0118i) {
            for (int i9 = 0; i9 < i8; i9++) {
                for (int i10 = 0; i10 < this.f3497c.f3516b; i10++) {
                    m3939e(bArr, i9, i10, c0118i.m175g());
                }
            }
            int iM3941g = m3941g(this.f3498d * i8);
            c0118i.m179i0(0);
            c0118i.m178h0(iM3941g);
        }

        /* JADX INFO: renamed from: e */
        private void m3939e(byte[] bArr, int i8, int i9, byte[] bArr2) {
            C0885c c0885c = this.f3497c;
            int i10 = c0885c.f3519e;
            int i11 = c0885c.f3516b;
            int i12 = (i8 * i10) + (i9 * 4);
            int i13 = (i11 * 4) + i12;
            int i14 = (i10 / i11) - 4;
            int iM417p = (short) (((bArr[i12 + 1] & 255) << 8) | (bArr[i12] & 255));
            int iMin = Math.min(bArr[i12 + 2] & 255, 88);
            int i15 = f3494n[iMin];
            int i16 = ((i8 * this.f3498d * i11) + i9) * 2;
            bArr2[i16] = (byte) (iM417p & 255);
            bArr2[i16 + 1] = (byte) (iM417p >> 8);
            for (int i17 = 0; i17 < i14 * 2; i17++) {
                byte b9 = bArr[((i17 / 8) * i11 * 4) + i13 + ((i17 / 2) % 4)];
                int i18 = i17 % 2 == 0 ? b9 & 15 : (b9 & 255) >> 4;
                int i19 = ((((i18 & 7) * 2) + 1) * i15) >> 3;
                if ((i18 & 8) != 0) {
                    i19 = -i19;
                }
                iM417p = AbstractC0144e0.m417p(iM417p + i19, -32768, 32767);
                i16 += i11 * 2;
                bArr2[i16] = (byte) (iM417p & 255);
                bArr2[i16 + 1] = (byte) (iM417p >> 8);
                int i20 = iMin + f3493m[i18];
                int[] iArr = f3494n;
                iMin = AbstractC0144e0.m417p(i20, 0, iArr.length - 1);
                i15 = iArr[iMin];
            }
        }

        /* JADX INFO: renamed from: f */
        private int m3940f(int i8) {
            return i8 / (this.f3497c.f3516b * 2);
        }

        /* JADX INFO: renamed from: g */
        private int m3941g(int i8) {
            return m3942h(i8, this.f3497c.f3516b);
        }

        /* JADX INFO: renamed from: h */
        private static int m3942h(int i8, int i9) {
            return i8 * 2 * i9;
        }

        /* JADX INFO: renamed from: i */
        private void m3943i(int i8) {
            long jM407l1 = this.f3504j + AbstractC0144e0.m407l1(this.f3506l, 1000000L, this.f3497c.f3517c);
            int iM3941g = m3941g(i8);
            this.f3496b.mo9804f(jM407l1, 1, iM3941g, this.f3505k - iM3941g, null);
            this.f3506l += (long) i8;
            this.f3505k -= iM3941g;
        }

        @Override // p065H1.C0884b.b
        /* JADX INFO: renamed from: a */
        public void mo3944a(long j8) {
            this.f3503i = 0;
            this.f3504j = j8;
            this.f3505k = 0;
            this.f3506l = 0L;
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0038 A[LOOP:0: B:6:0x001e->B:12:0x0038, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:23:0x003e A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:25:0x001b A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:7:0x0020  */
        /* JADX WARN: Code duplicated, block: B:9:0x0024  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0035 -> B:4:0x001b). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p065H1.C0884b.b
        /* JADX INFO: renamed from: b */
        public boolean mo3945b(p226Z0.InterfaceC3033t r7, long r8) {
            /*
                r6 = this;
                int r0 = r6.f3501g
                int r1 = r6.f3505k
                int r1 = r6.m3940f(r1)
                int r0 = r0 - r1
                int r1 = r6.f3498d
                int r0 = p010B0.AbstractC0144e0.m402k(r0, r1)
                H1.c r1 = r6.f3497c
                int r1 = r1.f3519e
                int r0 = r0 * r1
                r1 = 0
                int r1 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
                r2 = 1
                if (r1 != 0) goto L1d
            L1b:
                r1 = r2
                goto L1e
            L1d:
                r1 = 0
            L1e:
                if (r1 != 0) goto L3e
                int r3 = r6.f3503i
                if (r3 >= r0) goto L3e
                int r3 = r0 - r3
                long r3 = (long) r3
                long r3 = java.lang.Math.min(r3, r8)
                int r3 = (int) r3
                byte[] r4 = r6.f3499e
                int r5 = r6.f3503i
                int r3 = r7.read(r4, r5, r3)
                r4 = -1
                if (r3 != r4) goto L38
                goto L1b
            L38:
                int r4 = r6.f3503i
                int r4 = r4 + r3
                r6.f3503i = r4
                goto L1e
            L3e:
                int r7 = r6.f3503i
                H1.c r8 = r6.f3497c
                int r8 = r8.f3519e
                int r7 = r7 / r8
                if (r7 <= 0) goto L75
                byte[] r8 = r6.f3499e
                B0.I r9 = r6.f3500f
                r6.m3938d(r8, r7, r9)
                int r8 = r6.f3503i
                H1.c r9 = r6.f3497c
                int r9 = r9.f3519e
                int r7 = r7 * r9
                int r8 = r8 - r7
                r6.f3503i = r8
                B0.I r7 = r6.f3500f
                int r7 = r7.m182l()
                Z0.Z r8 = r6.f3496b
                B0.I r9 = r6.f3500f
                r8.mo9803e(r9, r7)
                int r8 = r6.f3505k
                int r8 = r8 + r7
                r6.f3505k = r8
                int r7 = r6.m3940f(r8)
                int r8 = r6.f3501g
                if (r7 < r8) goto L75
                r6.m3943i(r8)
            L75:
                if (r1 == 0) goto L82
                int r7 = r6.f3505k
                int r7 = r6.m3940f(r7)
                if (r7 <= 0) goto L82
                r6.m3943i(r7)
            L82:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: p065H1.C0884b.a.mo3945b(Z0.t, long):boolean");
        }

        @Override // p065H1.C0884b.b
        /* JADX INFO: renamed from: c */
        public void mo3946c(int i8, long j8) {
            C0887e c0887e = new C0887e(this.f3497c, this.f3498d, i8, j8);
            this.f3495a.mo9797n(c0887e);
            this.f3496b.mo9917c(this.f3502h);
            this.f3496b.mo9915b(c0887e.mo3957h());
        }
    }

    /* JADX INFO: renamed from: H1.b$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private interface b {
        /* JADX INFO: renamed from: a */
        void mo3944a(long j8);

        /* JADX INFO: renamed from: b */
        boolean mo3945b(InterfaceC3033t interfaceC3033t, long j8);

        /* JADX INFO: renamed from: c */
        void mo3946c(int i8, long j8);
    }

    /* JADX INFO: renamed from: H1.b$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class c implements b {

        /* JADX INFO: renamed from: a */
        private final InterfaceC3034u f3507a;

        /* JADX INFO: renamed from: b */
        private final InterfaceC3010Z f3508b;

        /* JADX INFO: renamed from: c */
        private final C0885c f3509c;

        /* JADX INFO: renamed from: d */
        private final C7889x f3510d;

        /* JADX INFO: renamed from: e */
        private final int f3511e;

        /* JADX INFO: renamed from: f */
        private long f3512f;

        /* JADX INFO: renamed from: g */
        private int f3513g;

        /* JADX INFO: renamed from: h */
        private long f3514h;

        public c(InterfaceC3034u interfaceC3034u, InterfaceC3010Z interfaceC3010Z, C0885c c0885c, String str, int i8) throws C7849G {
            this.f3507a = interfaceC3034u;
            this.f3508b = interfaceC3010Z;
            this.f3509c = c0885c;
            int i9 = (c0885c.f3516b * c0885c.f3520f) / 8;
            if (c0885c.f3519e == i9) {
                int i10 = c0885c.f3517c;
                int i11 = i10 * i9 * 8;
                int iMax = Math.max(i9, (i10 * i9) / 10);
                this.f3511e = iMax;
                this.f3510d = new C7889x.b().m37112c0("audio/wav").m37095G0(str).m37107X(i11).m37089A0(i11).m37130u0(iMax).m37108Y(c0885c.f3516b).m37109Z(AbstractC0156k0.m527c(c0885c.f3522h)).m37096H0(c0885c.f3517c).m37135z0(i8).m37104U();
                return;
            }
            throw C7849G.m36770a("Expected block size: " + i9 + "; got: " + c0885c.f3519e, null);
        }

        @Override // p065H1.C0884b.b
        /* JADX INFO: renamed from: a */
        public void mo3944a(long j8) {
            this.f3512f = j8;
            this.f3513g = 0;
            this.f3514h = 0L;
        }

        @Override // p065H1.C0884b.b
        /* JADX INFO: renamed from: b */
        public boolean mo3945b(InterfaceC3033t interfaceC3033t, long j8) {
            int i8;
            int i9;
            long j9 = j8;
            while (j9 > 0 && (i8 = this.f3513g) < (i9 = this.f3511e)) {
                int iMo9805g = this.f3508b.mo9805g(interfaceC3033t, (int) Math.min(i9 - i8, j9), true);
                if (iMo9805g == -1) {
                    j9 = 0;
                } else {
                    this.f3513g += iMo9805g;
                    j9 -= (long) iMo9805g;
                }
            }
            C0885c c0885c = this.f3509c;
            int i10 = c0885c.f3519e;
            int i11 = this.f3513g / i10;
            if (i11 > 0) {
                long jM407l1 = this.f3512f + AbstractC0144e0.m407l1(this.f3514h, 1000000L, c0885c.f3517c);
                int i12 = i11 * i10;
                int i13 = this.f3513g - i12;
                this.f3508b.mo9804f(jM407l1, 1, i12, i13, null);
                this.f3514h += (long) i11;
                this.f3513g = i13;
            }
            return j9 <= 0;
        }

        @Override // p065H1.C0884b.b
        /* JADX INFO: renamed from: c */
        public void mo3946c(int i8, long j8) {
            C0887e c0887e = new C0887e(this.f3509c, 1, i8, j8);
            this.f3507a.mo9797n(c0887e);
            this.f3508b.mo9917c(this.f3510d);
            this.f3508b.mo9915b(c0887e.mo3957h());
        }
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ InterfaceC3032s[] m3931h() {
        return new InterfaceC3032s[]{new C0884b()};
    }

    /* JADX INFO: renamed from: i */
    private void m3932i() {
        AbstractC1315o.m5662p(this.f3487b);
        AbstractC0144e0.m396i(this.f3486a);
    }

    /* JADX INFO: renamed from: j */
    private void m3933j(InterfaceC3033t interfaceC3033t) throws C7849G {
        AbstractC1315o.m5667u(interfaceC3033t.getPosition() == 0);
        int i8 = this.f3491f;
        if (i8 != -1) {
            interfaceC3033t.mo13834k(i8);
            this.f3488c = 4;
        } else {
            if (!AbstractC0886d.m3947a(interfaceC3033t)) {
                throw C7849G.m36770a("Unsupported or unrecognized wav file type.", null);
            }
            interfaceC3033t.mo13834k((int) (interfaceC3033t.mo13830f() - interfaceC3033t.getPosition()));
            this.f3488c = 1;
        }
    }

    /* JADX INFO: renamed from: k */
    private void m3934k(InterfaceC3033t interfaceC3033t) throws C7849G {
        C0885c c0885cM3948b = AbstractC0886d.m3948b(interfaceC3033t);
        int i8 = c0885cM3948b.f3515a;
        if (i8 == 17) {
            this.f3490e = new a(this.f3486a, this.f3487b, c0885cM3948b);
        } else if (i8 == 6) {
            this.f3490e = new c(this.f3486a, this.f3487b, c0885cM3948b, "audio/g711-alaw", -1);
        } else if (i8 == 7) {
            this.f3490e = new c(this.f3486a, this.f3487b, c0885cM3948b, "audio/g711-mlaw", -1);
        } else {
            int iM525a = AbstractC0156k0.m525a(i8, c0885cM3948b.f3520f);
            if (iM525a == 0) {
                throw C7849G.m36774e("Unsupported WAV format type: " + c0885cM3948b.f3515a);
            }
            this.f3490e = new c(this.f3486a, this.f3487b, c0885cM3948b, "audio/raw", iM525a);
        }
        this.f3488c = 3;
    }

    /* JADX INFO: renamed from: l */
    private void m3935l(InterfaceC3033t interfaceC3033t) {
        this.f3489d = AbstractC0886d.m3949c(interfaceC3033t);
        this.f3488c = 2;
    }

    /* JADX INFO: renamed from: m */
    private int m3936m(InterfaceC3033t interfaceC3033t) {
        AbstractC1315o.m5667u(this.f3492g != -1);
        return ((b) AbstractC1315o.m5662p(this.f3490e)).mo3945b(interfaceC3033t, this.f3492g - interfaceC3033t.getPosition()) ? -1 : 0;
    }

    /* JADX INFO: renamed from: n */
    private void m3937n(InterfaceC3033t interfaceC3033t) throws C7849G {
        Pair pairM3951e = AbstractC0886d.m3951e(interfaceC3033t);
        this.f3491f = ((Long) pairM3951e.first).intValue();
        long jLongValue = ((Long) pairM3951e.second).longValue();
        long j8 = this.f3489d;
        if (j8 != -1 && jLongValue == 4294967295L) {
            jLongValue = j8;
        }
        this.f3492g = ((long) this.f3491f) + jLongValue;
        long jMo13826b = interfaceC3033t.mo13826b();
        if (jMo13826b != -1 && this.f3492g > jMo13826b) {
            AbstractC0172u.m613h("WavExtractor", "Data exceeds input length: " + this.f3492g + ", " + jMo13826b);
            this.f3492g = jMo13826b;
        }
        ((b) AbstractC1315o.m5662p(this.f3490e)).mo3946c(this.f3491f, this.f3492g);
        this.f3488c = 4;
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: a */
    public void mo2932a(long j8, long j9) {
        this.f3488c = j8 == 0 ? 0 : 4;
        b bVar = this.f3490e;
        if (bVar != null) {
            bVar.mo3944a(j9);
        }
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: c */
    public void mo2934c(InterfaceC3034u interfaceC3034u) {
        this.f3486a = interfaceC3034u;
        this.f3487b = interfaceC3034u.mo9799v(0, 1);
        interfaceC3034u.mo9798q();
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: d */
    public /* synthetic */ InterfaceC3032s mo2935d() {
        return AbstractC3031r.m14004b(this);
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: e */
    public int mo2936e(InterfaceC3033t interfaceC3033t, C3000O c3000o) throws C7849G {
        m3932i();
        int i8 = this.f3488c;
        if (i8 == 0) {
            m3933j(interfaceC3033t);
            return 0;
        }
        if (i8 == 1) {
            m3935l(interfaceC3033t);
            return 0;
        }
        if (i8 == 2) {
            m3934k(interfaceC3033t);
            return 0;
        }
        if (i8 == 3) {
            m3937n(interfaceC3033t);
            return 0;
        }
        if (i8 == 4) {
            return m3936m(interfaceC3033t);
        }
        throw new IllegalStateException();
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: f */
    public boolean mo2937f(InterfaceC3033t interfaceC3033t) {
        return AbstractC0886d.m3947a(interfaceC3033t);
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: g */
    public /* synthetic */ List mo2938g() {
        return AbstractC3031r.m14003a(this);
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: b */
    public void mo2933b() {
    }
}
