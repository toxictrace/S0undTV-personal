package p265c8;

import p089J7.C1368z;
import p098K7.AbstractC1489j;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p320i2.AbstractC6323e;
import p379o7.AbstractC6817n;

/* JADX INFO: renamed from: c8.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4392i {

    /* JADX INFO: renamed from: g */
    public static final a f20384g = new a(null);

    /* JADX INFO: renamed from: a */
    public final boolean f20385a;

    /* JADX INFO: renamed from: b */
    public final Integer f20386b;

    /* JADX INFO: renamed from: c */
    public final boolean f20387c;

    /* JADX INFO: renamed from: d */
    public final Integer f20388d;

    /* JADX INFO: renamed from: e */
    public final boolean f20389e;

    /* JADX INFO: renamed from: f */
    public final boolean f20390f;

    /* JADX INFO: renamed from: c8.i$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C4392i m22999a(C1368z c1368z) {
            AbstractC6232n.m31003e(c1368z, "responseHeaders");
            int size = c1368z.size();
            boolean z8 = false;
            Integer numS = null;
            boolean z9 = false;
            Integer numS2 = null;
            boolean z10 = false;
            boolean z11 = false;
            for (int i8 = 0; i8 < size; i8++) {
                if (AbstractC6817n.m32622C(c1368z.m6178e(i8), "Sec-WebSocket-Extensions", true)) {
                    String strM6181m = c1368z.m6181m(i8);
                    int i9 = 0;
                    while (i9 < strM6181m.length()) {
                        int i10 = i9;
                        int iM6931l = AbstractC1489j.m6931l(strM6181m, ',', i10, 0, 4, null);
                        int iM6929j = AbstractC1489j.m6929j(strM6181m, ';', i10, iM6931l);
                        String strM6916E = AbstractC1489j.m6916E(strM6181m, i10, iM6929j);
                        int i11 = iM6929j + 1;
                        if (!AbstractC6817n.m32622C(strM6916E, "permessage-deflate", true)) {
                            i9 = i11;
                            z11 = true;
                        } else if (z8) {
                            z11 = true;
                        } else {
                            z11 = true;
                            while (i11 < iM6931l) {
                                int iM6929j2 = AbstractC1489j.m6929j(strM6181m, ';', i11, iM6931l);
                                int iM6929j3 = AbstractC1489j.m6929j(strM6181m, '=', i11, iM6929j2);
                                String strM6916E2 = AbstractC1489j.m6916E(strM6181m, i11, iM6929j3);
                                String strA0 = iM6929j3 < iM6929j2 ? AbstractC6817n.m32499A0(AbstractC1489j.m6916E(strM6181m, iM6929j3 + 1, iM6929j2), "\"") : null;
                                i11 = iM6929j2 + 1;
                                if (AbstractC6817n.m32622C(strM6916E2, "client_max_window_bits", true)) {
                                    if (numS != null) {
                                        z11 = true;
                                    }
                                    numS = strA0 != null ? AbstractC6817n.m32616s(strA0) : null;
                                    if (numS == null) {
                                        z11 = true;
                                    }
                                } else if (AbstractC6817n.m32622C(strM6916E2, "client_no_context_takeover", true)) {
                                    if (z9) {
                                        z11 = true;
                                    }
                                    if (strA0 != null) {
                                        z11 = true;
                                    }
                                    z9 = true;
                                } else {
                                    if (AbstractC6817n.m32622C(strM6916E2, "server_max_window_bits", true)) {
                                        if (numS2 != null) {
                                            z11 = true;
                                        }
                                        numS2 = strA0 != null ? AbstractC6817n.m32616s(strA0) : null;
                                        if (numS2 == null) {
                                        }
                                    } else if (AbstractC6817n.m32622C(strM6916E2, "server_no_context_takeover", true)) {
                                        if (z10) {
                                            z11 = true;
                                        }
                                        if (strA0 != null) {
                                            z11 = true;
                                        }
                                        z10 = true;
                                    }
                                    z11 = true;
                                }
                            }
                            i9 = i11;
                            z8 = true;
                        }
                    }
                }
            }
            return new C4392i(z8, numS, z9, numS2, z10, z11);
        }

        private a() {
        }
    }

    public C4392i(boolean z8, Integer num, boolean z9, Integer num2, boolean z10, boolean z11) {
        this.f20385a = z8;
        this.f20386b = num;
        this.f20387c = z9;
        this.f20388d = num2;
        this.f20389e = z10;
        this.f20390f = z11;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m22998a(boolean z8) {
        return z8 ? this.f20387c : this.f20389e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4392i)) {
            return false;
        }
        C4392i c4392i = (C4392i) obj;
        return this.f20385a == c4392i.f20385a && AbstractC6232n.m30999a(this.f20386b, c4392i.f20386b) && this.f20387c == c4392i.f20387c && AbstractC6232n.m30999a(this.f20388d, c4392i.f20388d) && this.f20389e == c4392i.f20389e && this.f20390f == c4392i.f20390f;
    }

    public int hashCode() {
        int iM31291a = AbstractC6323e.m31291a(this.f20385a) * 31;
        Integer num = this.f20386b;
        int iHashCode = (((iM31291a + (num == null ? 0 : num.hashCode())) * 31) + AbstractC6323e.m31291a(this.f20387c)) * 31;
        Integer num2 = this.f20388d;
        return ((((iHashCode + (num2 != null ? num2.hashCode() : 0)) * 31) + AbstractC6323e.m31291a(this.f20389e)) * 31) + AbstractC6323e.m31291a(this.f20390f);
    }

    public String toString() {
        return "WebSocketExtensions(perMessageDeflate=" + this.f20385a + ", clientMaxWindowBits=" + this.f20386b + ", clientNoContextTakeover=" + this.f20387c + ", serverMaxWindowBits=" + this.f20388d + ", serverNoContextTakeover=" + this.f20389e + ", unknownValues=" + this.f20390f + ')';
    }
}
