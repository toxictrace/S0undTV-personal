package p082J0;

import android.media.DeniedByServerException;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaDrm;
import android.media.NotProvisionedException;
import android.media.UnsupportedSchemeException;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.text.TextUtils;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import p010B0.AbstractC0172u;
import p010B0.C0118I;
import p064H0.C0767G1;
import p086J4.AbstractC1315o;
import p419t1.AbstractC7321t;
import p463y0.AbstractC7844B;
import p463y0.AbstractC7878m;
import p463y0.C7884s;

/* JADX INFO: renamed from: J0.O */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1197O implements InterfaceC1188F {

    /* JADX INFO: renamed from: d */
    public static final InterfaceC1188F.c f4719d = new InterfaceC1188F.c() { // from class: J0.I
        @Override // p082J0.InterfaceC1188F.c
        /* JADX INFO: renamed from: a */
        public final InterfaceC1188F mo5262a(UUID uuid) {
            return C1197O.m5274o(uuid);
        }
    };

    /* JADX INFO: renamed from: a */
    private final UUID f4720a;

    /* JADX INFO: renamed from: b */
    private final MediaDrm f4721b;

    /* JADX INFO: renamed from: c */
    private int f4722c;

    /* JADX INFO: renamed from: J0.O$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class a {
        /* JADX INFO: renamed from: a */
        public static boolean m5286a(MediaDrm mediaDrm, String str, int i8) {
            return mediaDrm.requiresSecureDecoder(str, i8);
        }

        /* JADX INFO: renamed from: b */
        public static void m5287b(MediaDrm mediaDrm, byte[] bArr, C0767G1 c0767g1) {
            LogSessionId logSessionIdM3650a = c0767g1.m3650a();
            if (logSessionIdM3650a.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            AbstractC1194L.m5267a(AbstractC1315o.m5662p(mediaDrm.getPlaybackComponent(bArr))).setLogSessionId(logSessionIdM3650a);
        }
    }

    private C1197O(UUID uuid) {
        AbstractC1315o.m5662p(uuid);
        AbstractC1315o.m5651e(!AbstractC7878m.f34761c.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.f4720a = uuid;
        MediaDrm mediaDrm = new MediaDrm(m5281v(uuid));
        this.f4721b = mediaDrm;
        this.f4722c = 1;
        if (AbstractC7878m.f34763e.equals(uuid) && m5272C()) {
            m5283y(mediaDrm);
        }
    }

    /* JADX INFO: renamed from: A */
    private static C7884s.b m5270A(UUID uuid, List list) {
        if (!AbstractC7878m.f34763e.equals(uuid)) {
            return (C7884s.b) list.get(0);
        }
        if (Build.VERSION.SDK_INT >= 28 && list.size() > 1) {
            C7884s.b bVar = (C7884s.b) list.get(0);
            int i8 = 0;
            int length = 0;
            while (true) {
                if (i8 >= list.size()) {
                    byte[] bArr = new byte[length];
                    int i9 = 0;
                    for (int i10 = 0; i10 < list.size(); i10++) {
                        byte[] bArr2 = (byte[]) AbstractC1315o.m5662p(((C7884s.b) list.get(i10)).f34808r);
                        int length2 = bArr2.length;
                        System.arraycopy(bArr2, 0, bArr, i9, length2);
                        i9 += length2;
                    }
                    return bVar.m37017a(bArr);
                }
                C7884s.b bVar2 = (C7884s.b) list.get(i8);
                byte[] bArr3 = (byte[]) AbstractC1315o.m5662p(bVar2.f34808r);
                if (!Objects.equals(bVar2.f34807q, bVar.f34807q) || !Objects.equals(bVar2.f34806p, bVar.f34806p) || !AbstractC7321t.m34502c(bArr3)) {
                    break;
                }
                length += bArr3.length;
                i8++;
            }
        }
        for (int i11 = 0; i11 < list.size(); i11++) {
            C7884s.b bVar3 = (C7884s.b) list.get(i11);
            if (AbstractC7321t.m34506g((byte[]) AbstractC1315o.m5662p(bVar3.f34808r)) == 1) {
                return bVar3;
            }
        }
        return (C7884s.b) list.get(0);
    }

    /* JADX INFO: renamed from: B */
    private boolean m5271B() {
        if (!this.f4720a.equals(AbstractC7878m.f34763e)) {
            return this.f4720a.equals(AbstractC7878m.f34762d);
        }
        if (Build.VERSION.SDK_INT >= 37) {
            return true;
        }
        String strM5285z = m5285z("version");
        return (strM5285z.startsWith("v5.") || strM5285z.startsWith("14.") || strM5285z.startsWith("15.") || strM5285z.startsWith("16.0")) ? false : true;
    }

    /* JADX INFO: renamed from: C */
    private static boolean m5272C() {
        return AbstractC7844B.m36653a() && "ASUS_Z00AD".equals(Build.MODEL);
    }

    /* JADX INFO: renamed from: D */
    public static C1197O m5273D(UUID uuid) throws C1203V {
        try {
            return new C1197O(uuid);
        } catch (UnsupportedSchemeException e9) {
            throw new C1203V(1, e9);
        } catch (Exception e10) {
            throw new C1203V(2, e10);
        }
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ InterfaceC1188F m5274o(UUID uuid) {
        try {
            return m5273D(uuid);
        } catch (C1203V unused) {
            AbstractC0172u.m608c("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
            return new C1185C();
        }
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ void m5275p(C1197O c1197o, InterfaceC1188F.b bVar, MediaDrm mediaDrm, byte[] bArr, int i8, int i9, byte[] bArr2) {
        c1197o.getClass();
        bVar.mo5261a(c1197o, bArr, i8, i9, bArr2);
    }

    /* JADX INFO: renamed from: q */
    private static byte[] m5276q(byte[] bArr) {
        C0118I c0118i = new C0118I(bArr);
        int iM146G = c0118i.m146G();
        short sM148I = c0118i.m148I();
        short sM148I2 = c0118i.m148I();
        if (sM148I != 1 || sM148I2 != 1) {
            AbstractC0172u.m611f("FrameworkMediaDrm", "Unexpected record count or type. Skipping LA_URL workaround.");
            return bArr;
        }
        short sM148I3 = c0118i.m148I();
        Charset charset = StandardCharsets.UTF_16LE;
        String strM157R = c0118i.m157R(sM148I3, charset);
        if (strM157R.contains("<LA_URL>")) {
            return bArr;
        }
        int iIndexOf = strM157R.indexOf("</DATA>");
        if (iIndexOf == -1) {
            AbstractC0172u.m613h("FrameworkMediaDrm", "Could not find the </DATA> tag. Skipping LA_URL workaround.");
        }
        String str = strM157R.substring(0, iIndexOf) + "<LA_URL>https://x</LA_URL>" + strM157R.substring(iIndexOf);
        int i8 = iM146G + 52;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i8);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putInt(i8);
        byteBufferAllocate.putShort(sM148I);
        byteBufferAllocate.putShort(sM148I2);
        byteBufferAllocate.putShort((short) (str.length() * 2));
        byteBufferAllocate.put(str.getBytes(charset));
        return byteBufferAllocate.array();
    }

    /* JADX INFO: renamed from: r */
    private String m5277r(String str) {
        if ("<LA_URL>https://x</LA_URL>".equals(str)) {
            return "";
        }
        if (Build.VERSION.SDK_INT >= 33 && "https://default.url".equals(str)) {
            String strM5285z = m5285z("version");
            if (Objects.equals(strM5285z, "1.2") || Objects.equals(strM5285z, "aidl-1")) {
                return "";
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: s */
    private static byte[] m5278s(UUID uuid, byte[] bArr) {
        return AbstractC7878m.f34762d.equals(uuid) ? AbstractC1205a.m5302a(bArr) : bArr;
    }

    /* JADX INFO: renamed from: t */
    private static byte[] m5279t(UUID uuid, byte[] bArr) {
        byte[] bArrM34504e;
        AbstractC7321t.a aVarM34503d;
        UUID uuid2 = AbstractC7878m.f34764f;
        if (uuid2.equals(uuid)) {
            byte[] bArrM34504e2 = AbstractC7321t.m34504e(bArr, uuid);
            if (bArrM34504e2 != null) {
                bArr = bArrM34504e2;
            }
            bArr = AbstractC7321t.m34500a(uuid2, m5276q(bArr));
        }
        if (m5282w(uuid) && (aVarM34503d = AbstractC7321t.m34503d(bArr)) != null) {
            bArr = AbstractC7321t.m34501b(AbstractC7878m.f34761c, aVarM34503d.f31724d, aVarM34503d.f31723c);
        }
        if (AbstractC7844B.m36653a() && uuid2.equals(uuid) && "Amazon".equals(Build.MANUFACTURER)) {
            String str = Build.MODEL;
            if (("AFTB".equals(str) || "AFTS".equals(str) || "AFTM".equals(str) || "AFTT".equals(str)) && (bArrM34504e = AbstractC7321t.m34504e(bArr, uuid)) != null) {
                return bArrM34504e;
            }
        }
        return bArr;
    }

    /* JADX INFO: renamed from: u */
    private static String m5280u(UUID uuid, String str) {
        return (Build.VERSION.SDK_INT < 26 && AbstractC7878m.f34762d.equals(uuid) && ("video/mp4".equals(str) || "audio/mp4".equals(str))) ? "cenc" : str;
    }

    /* JADX INFO: renamed from: v */
    private static UUID m5281v(UUID uuid) {
        return m5282w(uuid) ? AbstractC7878m.f34761c : uuid;
    }

    /* JADX INFO: renamed from: w */
    private static boolean m5282w(UUID uuid) {
        return Build.VERSION.SDK_INT < 27 && Objects.equals(uuid, AbstractC7878m.f34762d);
    }

    /* JADX INFO: renamed from: y */
    private static void m5283y(MediaDrm mediaDrm) {
        mediaDrm.setPropertyString("securityLevel", "L3");
    }

    @Override // p082J0.InterfaceC1188F
    /* JADX INFO: renamed from: a */
    public Map mo5236a(byte[] bArr) {
        return this.f4721b.queryKeyStatus(bArr);
    }

    @Override // p082J0.InterfaceC1188F
    /* JADX INFO: renamed from: b */
    public synchronized void mo5237b() {
        int i8 = this.f4722c - 1;
        this.f4722c = i8;
        if (i8 == 0) {
            this.f4721b.release();
        }
    }

    @Override // p082J0.InterfaceC1188F
    /* JADX INFO: renamed from: c */
    public InterfaceC1188F.d mo5238c() {
        MediaDrm.ProvisionRequest provisionRequest = this.f4721b.getProvisionRequest();
        return new InterfaceC1188F.d(provisionRequest.getData(), provisionRequest.getDefaultUrl());
    }

    @Override // p082J0.InterfaceC1188F
    /* JADX INFO: renamed from: d */
    public void mo5239d(final InterfaceC1188F.b bVar) {
        this.f4721b.setOnEventListener(bVar == null ? null : new MediaDrm.OnEventListener() { // from class: J0.J
            @Override // android.media.MediaDrm.OnEventListener
            public final void onEvent(MediaDrm mediaDrm, byte[] bArr, int i8, int i9, byte[] bArr2) {
                C1197O.m5275p(this.f4717a, bVar, mediaDrm, bArr, i8, i9, bArr2);
            }
        });
    }

    @Override // p082J0.InterfaceC1188F
    /* JADX INFO: renamed from: f */
    public byte[] mo5241f() {
        return this.f4721b.openSession();
    }

    @Override // p082J0.InterfaceC1188F
    /* JADX INFO: renamed from: g */
    public boolean mo5242g(byte[] bArr, String str) throws Throwable {
        if (Build.VERSION.SDK_INT >= 31 && m5271B()) {
            MediaDrm mediaDrm = this.f4721b;
            return a.m5286a(mediaDrm, str, mediaDrm.getSecurityLevel(bArr));
        }
        MediaCrypto mediaCrypto = null;
        try {
            try {
                MediaCrypto mediaCrypto2 = new MediaCrypto(m5281v(this.f4720a), bArr);
                try {
                    boolean zRequiresSecureDecoderComponent = mediaCrypto2.requiresSecureDecoderComponent(str);
                    mediaCrypto2.release();
                    return zRequiresSecureDecoderComponent;
                } catch (MediaCryptoException unused) {
                    mediaCrypto = mediaCrypto2;
                    boolean z8 = !this.f4720a.equals(AbstractC7878m.f34762d);
                    if (mediaCrypto != null) {
                        mediaCrypto.release();
                    }
                    return z8;
                } catch (Throwable th) {
                    th = th;
                    mediaCrypto = mediaCrypto2;
                    if (mediaCrypto != null) {
                        mediaCrypto.release();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (MediaCryptoException unused2) {
        }
    }

    @Override // p082J0.InterfaceC1188F
    /* JADX INFO: renamed from: h */
    public void mo5243h(byte[] bArr, byte[] bArr2) {
        this.f4721b.restoreKeys(bArr, bArr2);
    }

    @Override // p082J0.InterfaceC1188F
    /* JADX INFO: renamed from: i */
    public void mo5244i(byte[] bArr) {
        this.f4721b.closeSession(bArr);
    }

    @Override // p082J0.InterfaceC1188F
    /* JADX INFO: renamed from: j */
    public byte[] mo5245j(byte[] bArr, byte[] bArr2) {
        if (AbstractC7878m.f34762d.equals(this.f4720a)) {
            bArr2 = AbstractC1205a.m5303b(bArr2);
        }
        return this.f4721b.provideKeyResponse(bArr, bArr2);
    }

    @Override // p082J0.InterfaceC1188F
    /* JADX INFO: renamed from: k */
    public void mo5246k(byte[] bArr) throws DeniedByServerException {
        this.f4721b.provideProvisionResponse(bArr);
    }

    @Override // p082J0.InterfaceC1188F
    /* JADX INFO: renamed from: l */
    public InterfaceC1188F.a mo5247l(byte[] bArr, List list, int i8, HashMap map) throws NotProvisionedException {
        C7884s.b bVarM5270A;
        byte[] bArrM5279t;
        String strM5280u;
        if (list != null) {
            bVarM5270A = m5270A(this.f4720a, list);
            bArrM5279t = m5279t(this.f4720a, (byte[]) AbstractC1315o.m5662p(bVarM5270A.f34808r));
            strM5280u = m5280u(this.f4720a, bVarM5270A.f34807q);
        } else {
            bVarM5270A = null;
            bArrM5279t = null;
            strM5280u = null;
        }
        MediaDrm.KeyRequest keyRequest = this.f4721b.getKeyRequest(bArr, bArrM5279t, strM5280u, i8, map);
        byte[] bArrM5278s = m5278s(this.f4720a, keyRequest.getData());
        String strM5277r = m5277r(keyRequest.getDefaultUrl());
        if (TextUtils.isEmpty(strM5277r) && bVarM5270A != null && !TextUtils.isEmpty(bVarM5270A.f34806p)) {
            strM5277r = bVarM5270A.f34806p;
        }
        return new InterfaceC1188F.a(bArrM5278s, strM5277r, keyRequest.getRequestType());
    }

    @Override // p082J0.InterfaceC1188F
    /* JADX INFO: renamed from: m */
    public void mo5248m(byte[] bArr, C0767G1 c0767g1) {
        if (Build.VERSION.SDK_INT >= 31) {
            try {
                a.m5287b(this.f4721b, bArr, c0767g1);
            } catch (UnsupportedOperationException unused) {
                AbstractC0172u.m613h("FrameworkMediaDrm", "setLogSessionId failed.");
            }
        }
    }

    @Override // p082J0.InterfaceC1188F
    /* JADX INFO: renamed from: n */
    public int mo5249n() {
        return 2;
    }

    @Override // p082J0.InterfaceC1188F
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public C1189G mo5240e(byte[] bArr) {
        return new C1189G(m5281v(this.f4720a), bArr);
    }

    /* JADX INFO: renamed from: z */
    public String m5285z(String str) {
        return this.f4721b.getPropertyString(str);
    }
}
