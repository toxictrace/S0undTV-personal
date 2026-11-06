package androidx.emoji2.text;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import p288f0.C6051b;

/* JADX INFO: renamed from: androidx.emoji2.text.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3568m {

    /* JADX INFO: renamed from: androidx.emoji2.text.m$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class a implements c {

        /* JADX INFO: renamed from: a */
        private final ByteBuffer f15516a;

        a(ByteBuffer byteBuffer) {
            this.f15516a = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // androidx.emoji2.text.AbstractC3568m.c
        /* JADX INFO: renamed from: a */
        public void mo16923a(int i8) {
            ByteBuffer byteBuffer = this.f15516a;
            byteBuffer.position(byteBuffer.position() + i8);
        }

        @Override // androidx.emoji2.text.AbstractC3568m.c
        /* JADX INFO: renamed from: b */
        public int mo16924b() {
            return this.f15516a.getInt();
        }

        @Override // androidx.emoji2.text.AbstractC3568m.c
        /* JADX INFO: renamed from: c */
        public long mo16925c() {
            return AbstractC3568m.m16921c(this.f15516a.getInt());
        }

        @Override // androidx.emoji2.text.AbstractC3568m.c
        public long getPosition() {
            return this.f15516a.position();
        }

        @Override // androidx.emoji2.text.AbstractC3568m.c
        public int readUnsignedShort() {
            return AbstractC3568m.m16922d(this.f15516a.getShort());
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.m$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class b {

        /* JADX INFO: renamed from: a */
        private final long f15517a;

        /* JADX INFO: renamed from: b */
        private final long f15518b;

        b(long j8, long j9) {
            this.f15517a = j8;
            this.f15518b = j9;
        }

        /* JADX INFO: renamed from: a */
        long m16926a() {
            return this.f15517a;
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.m$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private interface c {
        /* JADX INFO: renamed from: a */
        void mo16923a(int i8);

        /* JADX INFO: renamed from: b */
        int mo16924b();

        /* JADX INFO: renamed from: c */
        long mo16925c();

        long getPosition();

        int readUnsignedShort();
    }

    /* JADX INFO: renamed from: a */
    private static b m16919a(c cVar) throws IOException {
        long jMo16925c;
        cVar.mo16923a(4);
        int unsignedShort = cVar.readUnsignedShort();
        if (unsignedShort > 100) {
            throw new IOException("Cannot read metadata.");
        }
        cVar.mo16923a(6);
        int i8 = 0;
        while (true) {
            if (i8 >= unsignedShort) {
                jMo16925c = -1;
                break;
            }
            int iMo16924b = cVar.mo16924b();
            cVar.mo16923a(4);
            jMo16925c = cVar.mo16925c();
            cVar.mo16923a(4);
            if (1835365473 == iMo16924b) {
                break;
            }
            i8++;
        }
        if (jMo16925c != -1) {
            cVar.mo16923a((int) (jMo16925c - cVar.getPosition()));
            cVar.mo16923a(12);
            long jMo16925c2 = cVar.mo16925c();
            for (int i9 = 0; i9 < jMo16925c2; i9++) {
                int iMo16924b2 = cVar.mo16924b();
                long jMo16925c3 = cVar.mo16925c();
                long jMo16925c4 = cVar.mo16925c();
                if (1164798569 == iMo16924b2 || 1701669481 == iMo16924b2) {
                    return new b(jMo16925c3 + jMo16925c, jMo16925c4);
                }
            }
        }
        throw new IOException("Cannot read metadata.");
    }

    /* JADX INFO: renamed from: b */
    static C6051b m16920b(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        byteBufferDuplicate.position((int) m16919a(new a(byteBufferDuplicate)).m16926a());
        return C6051b.m30529h(byteBufferDuplicate);
    }

    /* JADX INFO: renamed from: c */
    static long m16921c(int i8) {
        return ((long) i8) & 4294967295L;
    }

    /* JADX INFO: renamed from: d */
    static int m16922d(short s8) {
        return s8 & 65535;
    }
}
