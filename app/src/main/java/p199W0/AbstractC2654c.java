package p199W0;

import android.os.SystemClock;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketTimeoutException;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import p086J4.AbstractC1315o;
import p181U0.AbstractC2521p;
import p181U0.C2520o;

/* JADX INFO: renamed from: W0.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2654c {

    /* JADX INFO: renamed from: a */
    private static final Object f11183a = new Object();

    /* JADX INFO: renamed from: b */
    private static final Object f11184b = new Object();

    /* JADX INFO: renamed from: c */
    private static boolean f11185c = false;

    /* JADX INFO: renamed from: d */
    private static long f11186d = 0;

    /* JADX INFO: renamed from: e */
    private static String f11187e = "time.android.com";

    /* JADX INFO: renamed from: f */
    private static int f11188f = 1000;

    /* JADX INFO: renamed from: g */
    private static long f11189g = -9223372036854775807L;

    /* JADX INFO: renamed from: h */
    private static long f11190h = -9223372036854775807L;

    /* JADX INFO: renamed from: W0.c$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo12560a(IOException iOException);

        /* JADX INFO: renamed from: b */
        void mo12561b();
    }

    /* JADX INFO: renamed from: h */
    private static void m12549h(byte b9, byte b10, int i8, long j8) throws IOException {
        if (b9 == 3) {
            throw new IOException("SNTP: Unsynchronized server");
        }
        if (b10 != 4 && b10 != 5) {
            throw new IOException("SNTP: Untrusted mode: " + ((int) b10));
        }
        if (i8 != 0 && i8 <= 15) {
            if (j8 == 0) {
                throw new IOException("SNTP: Zero transmitTime");
            }
        } else {
            throw new IOException("SNTP: Untrusted stratum: " + i8);
        }
    }

    /* JADX INFO: renamed from: i */
    public static long m12550i() {
        long j8;
        synchronized (f11184b) {
            try {
                j8 = f11185c ? f11186d : -9223372036854775807L;
            } catch (Throwable th) {
                throw th;
            }
        }
        return j8;
    }

    /* JADX INFO: renamed from: j */
    public static String m12551j() {
        String str;
        synchronized (f11184b) {
            str = f11187e;
        }
        return str;
    }

    /* JADX INFO: renamed from: k */
    public static int m12552k() {
        int i8;
        synchronized (f11184b) {
            i8 = f11188f;
        }
        return i8;
    }

    /* JADX INFO: renamed from: l */
    public static void m12553l(C2520o c2520o, b bVar) {
        if (m12554m()) {
            if (bVar != null) {
                bVar.mo12561b();
            }
        } else {
            if (c2520o == null) {
                c2520o = new C2520o("SntpClient");
            }
            c2520o.m12016n(new d(), new c(bVar), 1);
        }
    }

    /* JADX INFO: renamed from: m */
    public static boolean m12554m() {
        boolean z8;
        synchronized (f11184b) {
            try {
                if (f11190h != -9223372036854775807L && f11189g != -9223372036854775807L) {
                    f11185c = f11185c && SystemClock.elapsedRealtime() - f11190h < f11189g;
                }
                z8 = f11185c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static long m12555n() {
        DatagramSocket datagramSocket = new DatagramSocket();
        try {
            datagramSocket.setSoTimeout(m12552k());
            InetAddress[] allByName = InetAddress.getAllByName(m12551j());
            int length = allByName.length;
            SocketTimeoutException socketTimeoutException = null;
            int i8 = 0;
            int i9 = 0;
            while (i8 < length) {
                byte[] bArr = new byte[48];
                DatagramPacket datagramPacket = new DatagramPacket(bArr, 48, allByName[i8], 123);
                bArr[0] = 27;
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                m12559r(bArr, 40, jCurrentTimeMillis);
                datagramSocket.send(datagramPacket);
                try {
                    datagramSocket.receive(new DatagramPacket(bArr, 48));
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    long j8 = jCurrentTimeMillis + (jElapsedRealtime2 - jElapsedRealtime);
                    byte b9 = bArr[0];
                    int i10 = bArr[1] & 255;
                    long jM12557p = m12557p(bArr, 24);
                    long jM12557p2 = m12557p(bArr, 32);
                    long jM12557p3 = m12557p(bArr, 40);
                    m12549h((byte) ((b9 >> 6) & 3), (byte) (b9 & 7), i10, jM12557p3);
                    long j9 = (j8 + (((jM12557p2 - jM12557p) + (jM12557p3 - j8)) / 2)) - jElapsedRealtime2;
                    datagramSocket.close();
                    return j9;
                } catch (SocketTimeoutException e9) {
                    if (socketTimeoutException == null) {
                        socketTimeoutException = e9;
                    } else {
                        socketTimeoutException.addSuppressed(e9);
                    }
                    int i11 = i9 + 1;
                    if (i9 >= 10) {
                        throw ((SocketTimeoutException) AbstractC1315o.m5662p(socketTimeoutException));
                    }
                    i8++;
                    i9 = i11;
                }
            }
            throw ((SocketTimeoutException) AbstractC1315o.m5662p(socketTimeoutException));
        } catch (Throwable th) {
            try {
                datagramSocket.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: o */
    private static long m12556o(byte[] bArr, int i8) {
        int i9 = bArr[i8];
        int i10 = bArr[i8 + 1];
        int i11 = bArr[i8 + 2];
        int i12 = bArr[i8 + 3];
        if ((i9 & 128) == 128) {
            i9 = (i9 & 127) + 128;
        }
        if ((i10 & 128) == 128) {
            i10 = (i10 & 127) + 128;
        }
        if ((i11 & 128) == 128) {
            i11 = (i11 & 127) + 128;
        }
        if ((i12 & 128) == 128) {
            i12 = (i12 & 127) + 128;
        }
        return (((long) i9) << 24) + (((long) i10) << 16) + (((long) i11) << 8) + ((long) i12);
    }

    /* JADX INFO: renamed from: p */
    private static long m12557p(byte[] bArr, int i8) {
        long jM12556o = m12556o(bArr, i8);
        long jM12556o2 = m12556o(bArr, i8 + 4);
        if (jM12556o == 0 && jM12556o2 == 0) {
            return 0L;
        }
        return ((jM12556o - 2208988800L) * 1000) + ((jM12556o2 * 1000) / 4294967296L);
    }

    /* JADX INFO: renamed from: q */
    public static void m12558q(long j8) {
        synchronized (f11184b) {
            f11189g = j8;
        }
    }

    /* JADX INFO: renamed from: r */
    private static void m12559r(byte[] bArr, int i8, long j8) {
        if (j8 == 0) {
            Arrays.fill(bArr, i8, i8 + 8, (byte) 0);
            return;
        }
        long j9 = j8 / 1000;
        long j10 = j8 - (j9 * 1000);
        long j11 = j9 + 2208988800L;
        bArr[i8] = (byte) (j11 >> 24);
        bArr[i8 + 1] = (byte) (j11 >> 16);
        bArr[i8 + 2] = (byte) (j11 >> 8);
        bArr[i8 + 3] = (byte) j11;
        long j12 = (j10 * 4294967296L) / 1000;
        bArr[i8 + 4] = (byte) (j12 >> 24);
        bArr[i8 + 5] = (byte) (j12 >> 16);
        bArr[i8 + 6] = (byte) (j12 >> 8);
        bArr[i8 + 7] = (byte) (Math.random() * 255.0d);
    }

    /* JADX INFO: renamed from: W0.c$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class d implements C2520o.e {
        private d() {
        }

        @Override // p181U0.C2520o.e
        /* JADX INFO: renamed from: a */
        public void mo9815a() {
            synchronized (AbstractC2654c.f11183a) {
                synchronized (AbstractC2654c.f11184b) {
                    if (AbstractC2654c.f11185c) {
                        return;
                    }
                    long jM12555n = AbstractC2654c.m12555n();
                    synchronized (AbstractC2654c.f11184b) {
                        long unused = AbstractC2654c.f11190h = SystemClock.elapsedRealtime();
                        long unused2 = AbstractC2654c.f11186d = jM12555n;
                        boolean unused3 = AbstractC2654c.f11185c = true;
                    }
                }
            }
        }

        @Override // p181U0.C2520o.e
        /* JADX INFO: renamed from: c */
        public void mo9817c() {
        }
    }

    /* JADX INFO: renamed from: W0.c$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class c implements C2520o.b {

        /* JADX INFO: renamed from: n */
        private final b f11191n;

        public c(b bVar) {
            this.f11191n = bVar;
        }

        @Override // p181U0.C2520o.b
        /* JADX INFO: renamed from: p */
        public C2520o.c mo7061p(C2520o.e eVar, long j8, long j9, IOException iOException, int i8) {
            b bVar = this.f11191n;
            if (bVar != null) {
                bVar.mo12560a(iOException);
            }
            return C2520o.f10747f;
        }

        @Override // p181U0.C2520o.b
        /* JADX INFO: renamed from: r */
        public /* synthetic */ void mo7063r(C2520o.e eVar, long j8, long j9, int i8) {
            AbstractC2521p.m12026a(this, eVar, j8, j9, i8);
        }

        @Override // p181U0.C2520o.b
        /* JADX INFO: renamed from: s */
        public void mo7064s(C2520o.e eVar, long j8, long j9) {
            if (this.f11191n != null) {
                if (AbstractC2654c.m12554m()) {
                    this.f11191n.mo12561b();
                } else {
                    this.f11191n.mo12560a(new IOException(new ConcurrentModificationException()));
                }
            }
        }

        @Override // p181U0.C2520o.b
        /* JADX INFO: renamed from: w */
        public void mo7067w(C2520o.e eVar, long j8, long j9, boolean z8) {
        }
    }
}
