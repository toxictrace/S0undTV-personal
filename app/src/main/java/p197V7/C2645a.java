package p197V7;

import p160R6.C2267A;
import p276d8.InterfaceC5922f;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: V7.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2645a {

    /* JADX INFO: renamed from: a */
    private final String f11129a;

    /* JADX INFO: renamed from: b */
    private final String f11130b;

    /* JADX INFO: renamed from: c */
    private final String f11131c;

    public C2645a(String str, String str2, String str3) {
        AbstractC6232n.m31003e(str, "sections");
        AbstractC6232n.m31003e(str2, "ranges");
        AbstractC6232n.m31003e(str3, "mappings");
        this.f11129a = str;
        this.f11130b = str2;
        this.f11131c = str3;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0025  */
    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    /* JADX INFO: renamed from: a */
    private final int m12420a(int i8, int i9, int i10) {
        int i11;
        int i12 = i8 & 127;
        int i13 = i10 - 1;
        while (i9 <= i13) {
            i11 = (i9 + i13) / 2;
            int iM31004f = AbstractC6232n.m31004f(i12, this.f11130b.charAt(i11 * 4));
            if (iM31004f < 0) {
                i13 = i11 - 1;
            } else {
                if (iM31004f <= 0) {
                    return i11 >= 0 ? i11 * 4 : ((-i11) - 2) * 4;
                }
                i9 = i11 + 1;
            }
        }
        i11 = (-i9) - 1;
        if (i11 >= 0) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0032  */
    /* JADX WARN: Code duplicated, block: B:13:0x0035  */
    /* JADX INFO: renamed from: b */
    private final int m12421b(int i8) {
        int i9;
        int i10 = (i8 & 2097024) >> 7;
        int length = (this.f11129a.length() / 4) - 1;
        int i11 = 0;
        while (i11 <= length) {
            i9 = (i11 + length) / 2;
            int iM31004f = AbstractC6232n.m31004f(i10, AbstractC2647c.m12424a(this.f11129a, i9 * 4));
            if (iM31004f < 0) {
                length = i9 - 1;
            } else {
                if (iM31004f <= 0) {
                    return i9 >= 0 ? i9 * 4 : ((-i9) - 2) * 4;
                }
                i11 = i9 + 1;
            }
        }
        i9 = (-i11) - 1;
        if (i9 >= 0) {
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m12422c(int i8, InterfaceC5922f interfaceC5922f) {
        AbstractC6232n.m31003e(interfaceC5922f, "sink");
        int iM12421b = m12421b(i8);
        int iM12420a = m12420a(i8, AbstractC2647c.m12424a(this.f11129a, iM12421b + 2), iM12421b + 4 < this.f11129a.length() ? AbstractC2647c.m12424a(this.f11129a, iM12421b + 6) : this.f11130b.length() / 4);
        char cCharAt = this.f11130b.charAt(iM12420a + 1);
        if (cCharAt >= 0 && cCharAt < '@') {
            int iM12424a = AbstractC2647c.m12424a(this.f11130b, iM12420a + 2);
            interfaceC5922f.mo29630v0(this.f11131c, iM12424a, cCharAt + iM12424a);
            return true;
        }
        if ('@' <= cCharAt && cCharAt < 'P') {
            interfaceC5922f.mo29622F(i8 - (this.f11130b.charAt(iM12420a + 3) | (((cCharAt & 15) << 14) | (this.f11130b.charAt(iM12420a + 2) << 7))));
            return true;
        }
        if ('P' <= cCharAt && cCharAt < '`') {
            interfaceC5922f.mo29622F(i8 + (this.f11130b.charAt(iM12420a + 3) | ((cCharAt & 15) << 14) | (this.f11130b.charAt(iM12420a + 2) << 7)));
            return true;
        }
        if (cCharAt == 'w') {
            C2267A c2267a = C2267A.f9604a;
            return true;
        }
        if (cCharAt == 'x') {
            interfaceC5922f.mo29622F(i8);
            return true;
        }
        if (cCharAt == 'y') {
            interfaceC5922f.mo29622F(i8);
            return false;
        }
        if (cCharAt == 'z') {
            interfaceC5922f.writeByte(this.f11130b.charAt(iM12420a + 2));
            return true;
        }
        if (cCharAt == '{') {
            interfaceC5922f.writeByte(this.f11130b.charAt(iM12420a + 2) | 128);
            return true;
        }
        if (cCharAt == '|') {
            interfaceC5922f.writeByte(this.f11130b.charAt(iM12420a + 2));
            interfaceC5922f.writeByte(this.f11130b.charAt(iM12420a + 3));
            return true;
        }
        if (cCharAt == '}') {
            interfaceC5922f.writeByte(this.f11130b.charAt(iM12420a + 2) | 128);
            interfaceC5922f.writeByte(this.f11130b.charAt(iM12420a + 3));
            return true;
        }
        if (cCharAt == '~') {
            interfaceC5922f.writeByte(this.f11130b.charAt(iM12420a + 2));
            interfaceC5922f.writeByte(this.f11130b.charAt(iM12420a + 3) | 128);
            return true;
        }
        if (cCharAt == 127) {
            interfaceC5922f.writeByte(this.f11130b.charAt(iM12420a + 2) | 128);
            interfaceC5922f.writeByte(this.f11130b.charAt(iM12420a + 3) | 128);
            return true;
        }
        throw new IllegalStateException(("unexpected rangesIndex for " + i8).toString());
    }
}
