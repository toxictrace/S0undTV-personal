package p473z1;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.zip.Inflater;
import p001A0.C0003a;
import p010B0.AbstractC0144e0;
import p010B0.C0118I;
import p010B0.InterfaceC0157l;
import p446w1.AbstractC7678s;
import p446w1.C7664e;
import p446w1.InterfaceC7670k;
import p446w1.InterfaceC7679t;

/* JADX INFO: renamed from: z1.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7976a implements InterfaceC7679t {

    /* JADX INFO: renamed from: a */
    private final C0118I f35337a = new C0118I();

    /* JADX INFO: renamed from: b */
    private final C0118I f35338b = new C0118I();

    /* JADX INFO: renamed from: c */
    private final a f35339c = new a();

    /* JADX INFO: renamed from: d */
    private Inflater f35340d;

    /* JADX INFO: renamed from: z1.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a {

        /* JADX INFO: renamed from: a */
        private final C0118I f35341a = new C0118I();

        /* JADX INFO: renamed from: b */
        private final int[] f35342b = new int[256];

        /* JADX INFO: renamed from: c */
        private boolean f35343c;

        /* JADX INFO: renamed from: d */
        private int f35344d;

        /* JADX INFO: renamed from: e */
        private int f35345e;

        /* JADX INFO: renamed from: f */
        private int f35346f;

        /* JADX INFO: renamed from: g */
        private int f35347g;

        /* JADX INFO: renamed from: h */
        private int f35348h;

        /* JADX INFO: renamed from: i */
        private int f35349i;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public void m37417e(C0118I c0118i, int i8) {
            int iM162W;
            if (i8 < 4) {
                return;
            }
            c0118i.m180j0(3);
            int i9 = i8 - 4;
            if ((c0118i.m159T() & 128) != 0) {
                if (i9 < 7 || (iM162W = c0118i.m162W()) < 4) {
                    return;
                }
                this.f35348h = c0118i.m168b0();
                this.f35349i = c0118i.m168b0();
                this.f35341a.m173e0(iM162W - 4);
                i9 = i8 - 11;
            }
            int iM177h = this.f35341a.m177h();
            int iM182l = this.f35341a.m182l();
            if (iM177h >= iM182l || i9 <= 0) {
                return;
            }
            int iMin = Math.min(i9, iM182l - iM177h);
            c0118i.m189x(this.f35341a.m175g(), iM177h, iMin);
            this.f35341a.m179i0(iM177h + iMin);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: f */
        public void m37418f(C0118I c0118i, int i8) {
            if (i8 < 19) {
                return;
            }
            this.f35344d = c0118i.m168b0();
            this.f35345e = c0118i.m168b0();
            c0118i.m180j0(11);
            this.f35346f = c0118i.m168b0();
            this.f35347g = c0118i.m168b0();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: g */
        public void m37419g(C0118I c0118i, int i8) {
            if (i8 % 5 != 2) {
                return;
            }
            c0118i.m180j0(2);
            Arrays.fill(this.f35342b, 0);
            int i9 = i8 / 5;
            for (int i10 = 0; i10 < i9; i10++) {
                int iM159T = c0118i.m159T();
                int iM159T2 = c0118i.m159T();
                int iM159T3 = c0118i.m159T();
                int iM159T4 = c0118i.m159T();
                double d9 = iM159T2;
                double d10 = iM159T3 - 128;
                double d11 = iM159T4 - 128;
                this.f35342b[iM159T] = (AbstractC0144e0.m417p((int) ((d9 - (0.34414d * d11)) - (d10 * 0.71414d)), 0, 255) << 8) | (c0118i.m159T() << 24) | (AbstractC0144e0.m417p((int) ((1.402d * d10) + d9), 0, 255) << 16) | AbstractC0144e0.m417p((int) (d9 + (d11 * 1.772d)), 0, 255);
            }
            this.f35343c = true;
        }

        /* JADX INFO: renamed from: d */
        public C0003a m37420d() {
            int iM159T;
            if (this.f35344d == 0 || this.f35345e == 0 || this.f35348h == 0 || this.f35349i == 0 || this.f35341a.m182l() == 0 || this.f35341a.m177h() != this.f35341a.m182l() || !this.f35343c) {
                return null;
            }
            this.f35341a.m179i0(0);
            int i8 = this.f35348h * this.f35349i;
            int[] iArr = new int[i8];
            int i9 = 0;
            while (i9 < i8) {
                int iM159T2 = this.f35341a.m159T();
                if (iM159T2 != 0) {
                    iM159T = i9 + 1;
                    iArr[i9] = this.f35342b[iM159T2];
                } else {
                    int iM159T3 = this.f35341a.m159T();
                    if (iM159T3 != 0) {
                        iM159T = ((iM159T3 & 64) == 0 ? iM159T3 & 63 : ((iM159T3 & 63) << 8) | this.f35341a.m159T()) + i9;
                        Arrays.fill(iArr, i9, iM159T, (iM159T3 & 128) == 0 ? this.f35342b[0] : this.f35342b[this.f35341a.m159T()]);
                    }
                }
                i9 = iM159T;
            }
            return new C0003a.b().m9f(Bitmap.createBitmap(iArr, this.f35348h, this.f35349i, Bitmap.Config.ARGB_8888)).m14k(this.f35346f / this.f35344d).m15l(0).m11h(this.f35347g / this.f35345e, 0).m12i(0).m17n(this.f35348h / this.f35344d).m10g(this.f35349i / this.f35345e).m4a();
        }

        /* JADX INFO: renamed from: h */
        public void m37421h() {
            this.f35344d = 0;
            this.f35345e = 0;
            this.f35346f = 0;
            this.f35347g = 0;
            this.f35348h = 0;
            this.f35349i = 0;
            this.f35341a.m173e0(0);
            this.f35343c = false;
        }
    }

    /* JADX INFO: renamed from: d */
    private static C0003a m37413d(C0118I c0118i, a aVar) {
        int iM182l = c0118i.m182l();
        int iM159T = c0118i.m159T();
        int iM168b0 = c0118i.m168b0();
        int iM177h = c0118i.m177h() + iM168b0;
        C0003a c0003aM37420d = null;
        if (iM177h > iM182l) {
            c0118i.m179i0(iM182l);
            return null;
        }
        if (iM159T != 128) {
            switch (iM159T) {
                case 20:
                    aVar.m37419g(c0118i, iM168b0);
                    break;
                case 21:
                    aVar.m37417e(c0118i, iM168b0);
                    break;
                case 22:
                    aVar.m37418f(c0118i, iM168b0);
                    break;
            }
        } else {
            c0003aM37420d = aVar.m37420d();
            aVar.m37421h();
        }
        c0118i.m179i0(iM177h);
        return c0003aM37420d;
    }

    @Override // p446w1.InterfaceC7679t
    /* JADX INFO: renamed from: a */
    public /* synthetic */ InterfaceC7670k mo51a(byte[] bArr, int i8, int i9) {
        return AbstractC7678s.m35355a(this, bArr, i8, i9);
    }

    @Override // p446w1.InterfaceC7679t
    /* JADX INFO: renamed from: b */
    public void mo52b(byte[] bArr, int i8, int i9, InterfaceC7679t.b bVar, InterfaceC0157l interfaceC0157l) {
        this.f35337a.m176g0(bArr, i9 + i8);
        this.f35337a.m179i0(i8);
        if (this.f35340d == null) {
            this.f35340d = new Inflater();
        }
        if (AbstractC0144e0.m361U0(this.f35337a, this.f35338b, this.f35340d)) {
            this.f35337a.m176g0(this.f35338b.m175g(), this.f35338b.m182l());
        }
        this.f35339c.m37421h();
        ArrayList arrayList = new ArrayList();
        while (this.f35337a.m167b() >= 3) {
            C0003a c0003aM37413d = m37413d(this.f35337a, this.f35339c);
            if (c0003aM37413d != null) {
                arrayList.add(c0003aM37413d);
            }
        }
        interfaceC0157l.accept(new C7664e(arrayList, -9223372036854775807L, -9223372036854775807L));
    }

    @Override // p446w1.InterfaceC7679t
    /* JADX INFO: renamed from: c */
    public int mo53c() {
        return 2;
    }

    @Override // p446w1.InterfaceC7679t
    public /* synthetic */ void reset() {
        AbstractC7678s.m35356b(this);
    }
}
