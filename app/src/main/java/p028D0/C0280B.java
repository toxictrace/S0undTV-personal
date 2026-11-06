package p028D0;

import android.net.Uri;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: D0.B */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0280B extends AbstractC0282b {

    /* JADX INFO: renamed from: e */
    private final int f1056e;

    /* JADX INFO: renamed from: f */
    private final byte[] f1057f;

    /* JADX INFO: renamed from: g */
    private final DatagramPacket f1058g;

    /* JADX INFO: renamed from: h */
    private Uri f1059h;

    /* JADX INFO: renamed from: i */
    private DatagramSocket f1060i;

    /* JADX INFO: renamed from: j */
    private MulticastSocket f1061j;

    /* JADX INFO: renamed from: k */
    private InetAddress f1062k;

    /* JADX INFO: renamed from: l */
    private boolean f1063l;

    /* JADX INFO: renamed from: m */
    private int f1064m;

    /* JADX INFO: renamed from: D0.B$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a extends C0288h {
        public a(Throwable th, int i8) {
            super(th, i8);
        }
    }

    public C0280B() {
        this(2000);
    }

    @Override // p028D0.InterfaceC0287g
    public void close() {
        this.f1059h = null;
        MulticastSocket multicastSocket = this.f1061j;
        if (multicastSocket != null) {
            try {
                multicastSocket.leaveGroup((InetAddress) AbstractC1315o.m5662p(this.f1062k));
            } catch (IOException unused) {
            }
            this.f1061j = null;
        }
        DatagramSocket datagramSocket = this.f1060i;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.f1060i = null;
        }
        this.f1062k = null;
        this.f1064m = 0;
        if (this.f1063l) {
            this.f1063l = false;
            m1225r();
        }
    }

    @Override // p028D0.InterfaceC0287g
    /* JADX INFO: renamed from: m */
    public Uri mo1220m() {
        return this.f1059h;
    }

    @Override // p028D0.InterfaceC0287g
    /* JADX INFO: renamed from: o */
    public long mo1221o(C0291k c0291k) throws a {
        Uri uri = c0291k.f1091a;
        this.f1059h = uri;
        String str = (String) AbstractC1315o.m5662p(uri.getHost());
        int port = this.f1059h.getPort();
        m1226s(c0291k);
        try {
            this.f1062k = InetAddress.getByName(str);
            InetSocketAddress inetSocketAddress = new InetSocketAddress(this.f1062k, port);
            if (this.f1062k.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(inetSocketAddress);
                this.f1061j = multicastSocket;
                multicastSocket.joinGroup(this.f1062k);
                this.f1060i = this.f1061j;
            } else {
                this.f1060i = new DatagramSocket(inetSocketAddress);
            }
            this.f1060i.setSoTimeout(this.f1056e);
            this.f1063l = true;
            m1227t(c0291k);
            return -1L;
        } catch (IOException e9) {
            throw new a(e9, 2001);
        } catch (SecurityException e10) {
            throw new a(e10, 2006);
        }
    }

    @Override // p463y0.InterfaceC7880o
    public int read(byte[] bArr, int i8, int i9) throws a {
        if (i9 == 0) {
            return 0;
        }
        if (this.f1064m == 0) {
            try {
                ((DatagramSocket) AbstractC1315o.m5662p(this.f1060i)).receive(this.f1058g);
                int length = this.f1058g.getLength();
                this.f1064m = length;
                m1224q(length);
            } catch (SocketTimeoutException e9) {
                throw new a(e9, 2002);
            } catch (IOException e10) {
                throw new a(e10, 2001);
            }
        }
        int length2 = this.f1058g.getLength();
        int i10 = this.f1064m;
        int iMin = Math.min(i10, i9);
        System.arraycopy(this.f1057f, length2 - i10, bArr, i8, iMin);
        this.f1064m -= iMin;
        return iMin;
    }

    public C0280B(int i8) {
        this(i8, 8000);
    }

    public C0280B(int i8, int i9) {
        super(true);
        this.f1056e = i9;
        byte[] bArr = new byte[i8];
        this.f1057f = bArr;
        this.f1058g = new DatagramPacket(bArr, 0, i8);
    }
}
