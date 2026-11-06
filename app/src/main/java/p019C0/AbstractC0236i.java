package p019C0;

import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import p010B0.C0115F;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: C0.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0236i {

    /* JADX INFO: renamed from: C0.i$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private final boolean f842a;

        private b(f fVar, e eVar) throws d {
            int i8 = eVar.f845a;
            AbstractC1315o.m5650d(i8 == 6 || i8 == 3);
            byte[] bArr = new byte[Math.min(4, eVar.f847c.remaining())];
            eVar.f847c.asReadOnlyBuffer().get(bArr);
            C0115F c0115f = new C0115F(bArr);
            AbstractC0236i.m917g(fVar.f848a);
            if (c0115f.m114g()) {
                this.f842a = false;
                return;
            }
            int iM115h = c0115f.m115h(2);
            boolean zM114g = c0115f.m114g();
            AbstractC0236i.m917g(fVar.f849b);
            if (!zM114g) {
                this.f842a = true;
                return;
            }
            boolean zM114g2 = (iM115h == 3 || iM115h == 0) ? true : c0115f.m114g();
            c0115f.m124q();
            AbstractC0236i.m917g(!fVar.f851d);
            if (c0115f.m114g()) {
                AbstractC0236i.m917g(!fVar.f852e);
                c0115f.m124q();
            }
            AbstractC0236i.m917g(fVar.f850c);
            if (iM115h != 3) {
                c0115f.m124q();
            }
            c0115f.m125r(fVar.f853f);
            if (iM115h != 2 && iM115h != 0 && !zM114g2) {
                c0115f.m125r(3);
            }
            this.f842a = ((iM115h == 3 || iM115h == 0) ? 255 : c0115f.m115h(8)) != 0;
        }

        /* JADX INFO: renamed from: b */
        public static b m918b(f fVar, e eVar) {
            try {
                return new b(fVar, eVar);
            } catch (d unused) {
                return null;
            }
        }

        /* JADX INFO: renamed from: a */
        public boolean m919a() {
            return this.f842a;
        }
    }

    /* JADX INFO: renamed from: C0.i$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final int f843a;

        /* JADX INFO: renamed from: b */
        public final ByteBuffer f844b;

        private c(int i8, ByteBuffer byteBuffer) {
            this.f843a = i8;
            this.f844b = byteBuffer;
        }

        /* JADX INFO: renamed from: a */
        public static c m920a(e eVar) {
            AbstractC1315o.m5650d(eVar.f845a == 5);
            ByteBuffer byteBufferAsReadOnlyBuffer = eVar.f847c.asReadOnlyBuffer();
            return new c(AbstractC0236i.m914d(byteBufferAsReadOnlyBuffer), byteBufferAsReadOnlyBuffer);
        }
    }

    /* JADX INFO: renamed from: C0.i$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class d extends Exception {
        private d() {
        }
    }

    /* JADX INFO: renamed from: C0.i$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class e {

        /* JADX INFO: renamed from: a */
        public final int f845a;

        /* JADX INFO: renamed from: b */
        public final ByteBuffer f846b;

        /* JADX INFO: renamed from: c */
        public final ByteBuffer f847c;

        private e(int i8, ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
            this.f845a = i8;
            this.f846b = byteBuffer;
            this.f847c = byteBuffer2;
        }
    }

    /* JADX INFO: renamed from: C0.i$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class f {

        /* JADX INFO: renamed from: a */
        public final boolean f848a;

        /* JADX INFO: renamed from: b */
        public final boolean f849b;

        /* JADX INFO: renamed from: c */
        public final boolean f850c;

        /* JADX INFO: renamed from: d */
        public final boolean f851d;

        /* JADX INFO: renamed from: e */
        public final boolean f852e;

        /* JADX INFO: renamed from: f */
        public final int f853f;

        /* JADX INFO: renamed from: g */
        public final int f854g;

        /* JADX INFO: renamed from: h */
        public final int f855h;

        /* JADX INFO: renamed from: i */
        public final int f856i;

        /* JADX INFO: renamed from: j */
        public final boolean f857j;

        /* JADX INFO: renamed from: k */
        public final int f858k;

        /* JADX INFO: renamed from: l */
        public final boolean f859l;

        /* JADX INFO: renamed from: m */
        public final boolean f860m;

        /* JADX INFO: renamed from: n */
        public final boolean f861n;

        /* JADX INFO: renamed from: o */
        public final boolean f862o;

        /* JADX INFO: renamed from: p */
        public final boolean f863p;

        /* JADX INFO: renamed from: q */
        public final int f864q;

        /* JADX INFO: renamed from: r */
        public final byte f865r;

        /* JADX INFO: renamed from: s */
        public final byte f866s;

        /* JADX INFO: renamed from: t */
        public final byte f867t;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r8v4, types: [int] */
        /* JADX WARN: Type inference failed for: r8v5 */
        /* JADX WARN: Type inference failed for: r8v6 */
        private f(e eVar) {
            int iM115h;
            int iM115h2;
            boolean zM114g;
            int r8;
            AbstractC1315o.m5650d(eVar.f845a == 1);
            byte[] bArr = new byte[eVar.f847c.remaining()];
            eVar.f847c.asReadOnlyBuffer().get(bArr);
            C0115F c0115f = new C0115F(bArr);
            this.f854g = c0115f.m115h(3);
            c0115f.m124q();
            boolean zM114g2 = c0115f.m114g();
            this.f848a = zM114g2;
            if (zM114g2) {
                iM115h2 = c0115f.m115h(5);
                this.f849b = false;
                this.f857j = false;
                r8 = 0;
                iM115h = 0;
            } else {
                if (c0115f.m114g()) {
                    m922b(c0115f);
                    boolean zM114g3 = c0115f.m114g();
                    this.f849b = zM114g3;
                    if (zM114g3) {
                        c0115f.m125r(47);
                    }
                } else {
                    this.f849b = false;
                }
                this.f857j = c0115f.m114g();
                int iM115h3 = c0115f.m115h(5);
                int iM115h4 = 0;
                int i8 = 0;
                boolean z8 = false;
                iM115h = 0;
                while (i8 <= iM115h3) {
                    c0115f.m125r(12);
                    if (i8 == 0) {
                        iM115h4 = c0115f.m115h(5);
                        if (iM115h4 > 7) {
                            zM114g = z8;
                            zM114g = c0115f.m114g();
                        }
                    } else if (c0115f.m115h(5) > 7) {
                        zM114g = z8;
                        c0115f.m124q();
                        zM114g = z8;
                    }
                    zM114g = z8;
                    zM114g = z8;
                    if (this.f849b) {
                        c0115f.m124q();
                    }
                    if (this.f857j && c0115f.m114g()) {
                        if (i8 == 0) {
                            iM115h = c0115f.m115h(4);
                        } else {
                            c0115f.m125r(4);
                        }
                    }
                    i8++;
                    z8 = zM114g;
                }
                iM115h2 = iM115h4;
                r8 = z8 ? 1 : 0;
            }
            int iM115h5 = c0115f.m115h(4);
            int iM115h6 = c0115f.m115h(4);
            c0115f.m125r(iM115h5 + 1);
            c0115f.m125r(iM115h6 + 1);
            if (this.f848a) {
                this.f850c = false;
            } else {
                this.f850c = c0115f.m114g();
            }
            if (this.f850c) {
                c0115f.m125r(4);
                c0115f.m125r(3);
            }
            c0115f.m125r(3);
            if (this.f848a) {
                this.f852e = true;
                this.f851d = true;
                this.f853f = 0;
            } else {
                c0115f.m125r(4);
                boolean zM114g4 = c0115f.m114g();
                if (zM114g4) {
                    c0115f.m125r(2);
                }
                if (c0115f.m114g()) {
                    this.f851d = true;
                } else {
                    this.f851d = c0115f.m114g();
                }
                if (!this.f851d || c0115f.m114g()) {
                    this.f852e = true;
                } else {
                    this.f852e = c0115f.m114g();
                }
                if (zM114g4) {
                    this.f853f = c0115f.m115h(3) + 1;
                } else {
                    this.f853f = 0;
                }
            }
            this.f855h = iM115h2;
            this.f856i = r8;
            this.f858k = iM115h;
            c0115f.m125r(3);
            boolean zM114g5 = c0115f.m114g();
            this.f859l = zM114g5;
            if (this.f854g == 2 && zM114g5) {
                this.f860m = c0115f.m114g();
            } else {
                this.f860m = false;
            }
            if (this.f854g != 1) {
                this.f861n = c0115f.m114g();
            } else {
                this.f861n = false;
            }
            if (c0115f.m114g()) {
                this.f865r = (byte) c0115f.m115h(8);
                this.f866s = (byte) c0115f.m115h(8);
                this.f867t = (byte) c0115f.m115h(8);
            } else {
                this.f865r = (byte) 0;
                this.f866s = (byte) 0;
                this.f867t = (byte) 0;
            }
            if (this.f861n) {
                c0115f.m124q();
                this.f862o = false;
                this.f863p = false;
                this.f864q = 0;
            } else if (this.f865r == 1 && this.f866s == 13 && this.f867t == 0) {
                this.f862o = false;
                this.f863p = false;
                this.f864q = 0;
            } else {
                c0115f.m124q();
                int i9 = this.f854g;
                if (i9 == 0) {
                    this.f862o = true;
                    this.f863p = true;
                } else if (i9 == 1) {
                    this.f862o = false;
                    this.f863p = false;
                } else if (this.f860m) {
                    boolean zM114g6 = c0115f.m114g();
                    this.f862o = zM114g6;
                    if (zM114g6) {
                        this.f863p = c0115f.m114g();
                    } else {
                        this.f863p = false;
                    }
                } else {
                    this.f862o = true;
                    this.f863p = false;
                }
                if (this.f862o && this.f863p) {
                    this.f864q = c0115f.m115h(2);
                } else {
                    this.f864q = 0;
                }
            }
            c0115f.m124q();
        }

        /* JADX INFO: renamed from: a */
        public static f m921a(e eVar) {
            try {
                return new f(eVar);
            } catch (d unused) {
                return null;
            }
        }

        /* JADX INFO: renamed from: b */
        private static void m922b(C0115F c0115f) {
            c0115f.m125r(64);
            if (c0115f.m114g()) {
                AbstractC0236i.m915e(c0115f);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static int m914d(ByteBuffer byteBuffer) {
        int i8 = 0;
        for (int i9 = 0; i9 < 8; i9++) {
            byte b9 = byteBuffer.get();
            i8 |= (b9 & 127) << (i9 * 7);
            if ((b9 & 128) == 0) {
                return i8;
            }
        }
        return i8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static void m915e(C0115F c0115f) {
        int i8 = 0;
        while (!c0115f.m114g()) {
            i8++;
        }
        if (i8 < 32) {
            c0115f.m125r(i8);
        }
    }

    /* JADX INFO: renamed from: f */
    public static List m916f(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        ArrayList arrayList = new ArrayList();
        while (byteBufferAsReadOnlyBuffer.hasRemaining()) {
            ByteBuffer byteBufferDuplicate = byteBufferAsReadOnlyBuffer.duplicate();
            try {
                byte b9 = byteBufferAsReadOnlyBuffer.get();
                int i8 = (b9 >> 3) & 15;
                if (((b9 >> 2) & 1) != 0) {
                    byteBufferAsReadOnlyBuffer.get();
                }
                int iM914d = ((b9 >> 1) & 1) != 0 ? m914d(byteBufferAsReadOnlyBuffer) : byteBufferAsReadOnlyBuffer.remaining();
                if (byteBufferAsReadOnlyBuffer.position() + iM914d > byteBufferAsReadOnlyBuffer.limit()) {
                    break;
                }
                byteBufferDuplicate.limit(byteBufferAsReadOnlyBuffer.position());
                ByteBuffer byteBufferDuplicate2 = byteBufferAsReadOnlyBuffer.duplicate();
                byteBufferDuplicate2.limit(byteBufferAsReadOnlyBuffer.position() + iM914d);
                arrayList.add(new e(i8, byteBufferDuplicate, byteBufferDuplicate2));
                byteBufferAsReadOnlyBuffer.position(byteBufferAsReadOnlyBuffer.position() + iM914d);
            } catch (BufferUnderflowException unused) {
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static void m917g(boolean z8) throws d {
        if (z8) {
            throw new d();
        }
    }
}
