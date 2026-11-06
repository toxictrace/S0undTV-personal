package p276d8;

import java.util.Arrays;
import p169S6.AbstractC2364j;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: d8.Z */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C5911Z {

    /* JADX INFO: renamed from: h */
    public static final a f26393h = new a(null);

    /* JADX INFO: renamed from: a */
    public final byte[] f26394a;

    /* JADX INFO: renamed from: b */
    public int f26395b;

    /* JADX INFO: renamed from: c */
    public int f26396c;

    /* JADX INFO: renamed from: d */
    public boolean f26397d;

    /* JADX INFO: renamed from: e */
    public boolean f26398e;

    /* JADX INFO: renamed from: f */
    public C5911Z f26399f;

    /* JADX INFO: renamed from: g */
    public C5911Z f26400g;

    /* JADX INFO: renamed from: d8.Z$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        private a() {
        }
    }

    public C5911Z() {
        this.f26394a = new byte[8192];
        this.f26398e = true;
        this.f26397d = false;
    }

    /* JADX INFO: renamed from: a */
    public final void m29657a() {
        int i8;
        C5911Z c5911z = this.f26400g;
        if (c5911z == this) {
            throw new IllegalStateException("cannot compact");
        }
        AbstractC6232n.m31000b(c5911z);
        if (c5911z.f26398e) {
            int i9 = this.f26396c - this.f26395b;
            C5911Z c5911z2 = this.f26400g;
            AbstractC6232n.m31000b(c5911z2);
            int i10 = 8192 - c5911z2.f26396c;
            C5911Z c5911z3 = this.f26400g;
            AbstractC6232n.m31000b(c5911z3);
            if (c5911z3.f26397d) {
                i8 = 0;
            } else {
                C5911Z c5911z4 = this.f26400g;
                AbstractC6232n.m31000b(c5911z4);
                i8 = c5911z4.f26395b;
            }
            if (i9 > i10 + i8) {
                return;
            }
            C5911Z c5911z5 = this.f26400g;
            AbstractC6232n.m31000b(c5911z5);
            m29663g(c5911z5, i9);
            m29658b();
            C5913a0.m29668b(this);
        }
    }

    /* JADX INFO: renamed from: b */
    public final C5911Z m29658b() {
        C5911Z c5911z = this.f26399f;
        if (c5911z == this) {
            c5911z = null;
        }
        C5911Z c5911z2 = this.f26400g;
        AbstractC6232n.m31000b(c5911z2);
        c5911z2.f26399f = this.f26399f;
        C5911Z c5911z3 = this.f26399f;
        AbstractC6232n.m31000b(c5911z3);
        c5911z3.f26400g = this.f26400g;
        this.f26399f = null;
        this.f26400g = null;
        return c5911z;
    }

    /* JADX INFO: renamed from: c */
    public final C5911Z m29659c(C5911Z c5911z) {
        AbstractC6232n.m31003e(c5911z, "segment");
        c5911z.f26400g = this;
        c5911z.f26399f = this.f26399f;
        C5911Z c5911z2 = this.f26399f;
        AbstractC6232n.m31000b(c5911z2);
        c5911z2.f26400g = c5911z;
        this.f26399f = c5911z;
        return c5911z;
    }

    /* JADX INFO: renamed from: d */
    public final C5911Z m29660d() {
        this.f26397d = true;
        return new C5911Z(this.f26394a, this.f26395b, this.f26396c, true, false);
    }

    /* JADX INFO: renamed from: e */
    public final C5911Z m29661e(int i8) {
        C5911Z c5911zM29669c;
        if (i8 <= 0 || i8 > this.f26396c - this.f26395b) {
            throw new IllegalArgumentException("byteCount out of range");
        }
        if (i8 >= 1024) {
            c5911zM29669c = m29660d();
        } else {
            c5911zM29669c = C5913a0.m29669c();
            byte[] bArr = this.f26394a;
            byte[] bArr2 = c5911zM29669c.f26394a;
            int i9 = this.f26395b;
            AbstractC2364j.m10987j(bArr, bArr2, 0, i9, i9 + i8, 2, null);
        }
        c5911zM29669c.f26396c = c5911zM29669c.f26395b + i8;
        this.f26395b += i8;
        C5911Z c5911z = this.f26400g;
        AbstractC6232n.m31000b(c5911z);
        c5911z.m29659c(c5911zM29669c);
        return c5911zM29669c;
    }

    /* JADX INFO: renamed from: f */
    public final C5911Z m29662f() {
        byte[] bArr = this.f26394a;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        AbstractC6232n.m31002d(bArrCopyOf, "copyOf(...)");
        return new C5911Z(bArrCopyOf, this.f26395b, this.f26396c, false, true);
    }

    /* JADX INFO: renamed from: g */
    public final void m29663g(C5911Z c5911z, int i8) {
        AbstractC6232n.m31003e(c5911z, "sink");
        if (!c5911z.f26398e) {
            throw new IllegalStateException("only owner can write");
        }
        int i9 = c5911z.f26396c;
        if (i9 + i8 > 8192) {
            if (c5911z.f26397d) {
                throw new IllegalArgumentException();
            }
            int i10 = c5911z.f26395b;
            if ((i9 + i8) - i10 > 8192) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = c5911z.f26394a;
            AbstractC2364j.m10987j(bArr, bArr, 0, i10, i9, 2, null);
            c5911z.f26396c -= c5911z.f26395b;
            c5911z.f26395b = 0;
        }
        byte[] bArr2 = this.f26394a;
        byte[] bArr3 = c5911z.f26394a;
        int i11 = c5911z.f26396c;
        int i12 = this.f26395b;
        AbstractC2364j.m10983f(bArr2, bArr3, i11, i12, i12 + i8);
        c5911z.f26396c += i8;
        this.f26395b += i8;
    }

    public C5911Z(byte[] bArr, int i8, int i9, boolean z8, boolean z9) {
        AbstractC6232n.m31003e(bArr, "data");
        this.f26394a = bArr;
        this.f26395b = i8;
        this.f26396c = i9;
        this.f26397d = z8;
        this.f26398e = z9;
    }
}
