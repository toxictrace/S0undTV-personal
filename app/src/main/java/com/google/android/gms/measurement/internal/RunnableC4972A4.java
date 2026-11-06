package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.AbstractC4857o0;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.zip.GZIPOutputStream;
import org.joda.time.DateTimeConstants;
import p239a4.AbstractC3261n;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.A4 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC4972A4 implements Runnable {

    /* JADX INFO: renamed from: n */
    private final URL f21720n;

    /* JADX INFO: renamed from: o */
    private final byte[] f21721o;

    /* JADX INFO: renamed from: p */
    private final InterfaceC5355y4 f21722p;

    /* JADX INFO: renamed from: q */
    private final String f21723q;

    /* JADX INFO: renamed from: r */
    private final Map f21724r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ C4980B4 f21725s;

    public RunnableC4972A4(C4980B4 c4980b4, String str, URL url, byte[] bArr, Map map, InterfaceC5355y4 interfaceC5355y4) {
        Objects.requireNonNull(c4980b4);
        this.f21725s = c4980b4;
        AbstractC3261n.m14637d(str);
        AbstractC3261n.m14643j(url);
        AbstractC3261n.m14643j(interfaceC5355y4);
        this.f21720n = url;
        this.f21721o = bArr;
        this.f21722p = interfaceC5355y4;
        this.f21723q = str;
        this.f21724r = map;
    }

    /* JADX INFO: renamed from: b */
    private final void m25161b(final int i8, final Exception exc, final byte[] bArr, final Map map) {
        this.f21725s.f21719a.mo25155b().m25375t(new Runnable() { // from class: com.google.android.gms.measurement.internal.z4
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f22919n.m25162a(i8, exc, bArr, map);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    final /* synthetic */ void m25162a(int i8, Exception exc, byte[] bArr, Map map) {
        this.f21722p.mo25388a(this.f21723q, i8, exc, bArr, map);
    }

    /* JADX WARN: Code duplicated, block: B:77:0x0151  */
    /* JADX WARN: Code duplicated, block: B:87:0x0179  */
    /* JADX WARN: Code duplicated, block: B:90:0x0135 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x015d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [com.google.android.gms.measurement.internal.A4] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r6v3 */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        HttpURLConnection httpURLConnection;
        OutputStream outputStream;
        OutputStream outputStream2;
        ?? r8;
        OutputStream outputStream3;
        ?? r9;
        OutputStream outputStream4;
        InputStream inputStream;
        C4980B4 c4980b4 = this.f21725s;
        c4980b4.mo25159g();
        int i8 = 0;
        try {
            URL url = this.f21720n;
            int i9 = AbstractC4857o0.f21495a;
            URLConnection uRLConnectionOpenConnection = url.openConnection();
            if (!(uRLConnectionOpenConnection instanceof HttpURLConnection)) {
                throw new IOException("Failed to obtain HTTP connection");
            }
            httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection.setDefaultUseCaches(false);
            C5140X2 c5140x2 = c4980b4.f21719a;
            c5140x2.m25422w();
            httpURLConnection.setConnectTimeout(DateTimeConstants.MILLIS_PER_MINUTE);
            c5140x2.m25422w();
            httpURLConnection.setReadTimeout(61000);
            httpURLConnection.setInstanceFollowRedirects(false);
            ?? r10 = 1;
            httpURLConnection.setDoInput(true);
            try {
                try {
                    Map map = this.f21724r;
                    if (map != null) {
                        for (Map.Entry entry : map.entrySet()) {
                            httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                        }
                    }
                    byte[] bArr = this.f21721o;
                    if (bArr != null) {
                        try {
                            c5140x2.mo25156c();
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                            gZIPOutputStream.write(bArr);
                            gZIPOutputStream.close();
                            byteArrayOutputStream.close();
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            C5273o2 c5273o2M25595w = this.f21725s.f21719a.mo25154a().m25595w();
                            int length = byteArray.length;
                            c5273o2M25595w.m25571b("Uploading data. size", Integer.valueOf(length));
                            httpURLConnection.setDoOutput(true);
                            httpURLConnection.addRequestProperty("Content-Encoding", "gzip");
                            httpURLConnection.setFixedLengthStreamingMode(length);
                            httpURLConnection.connect();
                            OutputStream outputStream5 = httpURLConnection.getOutputStream();
                            try {
                                outputStream5.write(byteArray);
                                outputStream5.close();
                                r10 = outputStream5;
                            } catch (IOException e9) {
                                e = e9;
                                r9 = 0;
                                outputStream4 = outputStream5;
                                if (outputStream4 != null) {
                                    try {
                                        outputStream4.close();
                                    } catch (IOException e10) {
                                        this.f21725s.f21719a.mo25154a().m25587o().m25572c("Error closing HTTP compressed POST connection output stream. appId", C5289q2.m25582x(this.f21723q), e10);
                                    }
                                }
                                if (httpURLConnection != null) {
                                    httpURLConnection.disconnect();
                                }
                                m25161b(i8, e, null, r9);
                            } catch (Throwable th) {
                                th = th;
                                r8 = 0;
                                outputStream3 = outputStream5;
                                if (outputStream3 != null) {
                                    try {
                                        outputStream3.close();
                                    } catch (IOException e11) {
                                        this.f21725s.f21719a.mo25154a().m25587o().m25572c("Error closing HTTP compressed POST connection output stream. appId", C5289q2.m25582x(this.f21723q), e11);
                                    }
                                }
                                if (httpURLConnection != null) {
                                    httpURLConnection.disconnect();
                                }
                                m25161b(i8, null, null, r8);
                                throw th;
                            }
                        } catch (IOException e12) {
                            this.f21725s.f21719a.mo25154a().m25587o().m25571b("Failed to gzip post request content", e12);
                            throw e12;
                        }
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    try {
                        try {
                            Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                            try {
                                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                                inputStream = httpURLConnection.getInputStream();
                                try {
                                    byte[] bArr2 = new byte[1024];
                                    while (true) {
                                        int i10 = inputStream.read(bArr2);
                                        if (i10 <= 0) {
                                            byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
                                            inputStream.close();
                                            httpURLConnection.disconnect();
                                            m25161b(responseCode, null, byteArray2, headerFields);
                                            return;
                                        }
                                        byteArrayOutputStream2.write(bArr2, 0, i10);
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    if (inputStream != null) {
                                        inputStream.close();
                                    }
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                inputStream = null;
                            }
                        } catch (IOException e13) {
                            i8 = responseCode;
                            e = e13;
                            outputStream2 = null;
                            r9 = outputStream2;
                            outputStream4 = outputStream2;
                            if (outputStream4 != null) {
                                outputStream4.close();
                            }
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            m25161b(i8, e, null, r9);
                        } catch (Throwable th4) {
                            i8 = responseCode;
                            th = th4;
                            outputStream = null;
                            r8 = outputStream;
                            outputStream3 = outputStream;
                            if (outputStream3 != null) {
                                outputStream3.close();
                            }
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            m25161b(i8, null, null, r8);
                            throw th;
                        }
                    } catch (IOException e14) {
                        i8 = responseCode;
                        e = e14;
                        r9 = r10;
                        outputStream4 = null;
                        if (outputStream4 != null) {
                            outputStream4.close();
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        m25161b(i8, e, null, r9);
                    } catch (Throwable th5) {
                        i8 = responseCode;
                        th = th5;
                        r8 = r10;
                        outputStream3 = null;
                        if (outputStream3 != null) {
                            outputStream3.close();
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        m25161b(i8, null, null, r8);
                        throw th;
                    }
                } catch (IOException e15) {
                    e = e15;
                }
            } catch (Throwable th6) {
                th = th6;
            }
        } catch (IOException e16) {
            e = e16;
            httpURLConnection = null;
            outputStream2 = null;
        } catch (Throwable th7) {
            th = th7;
            httpURLConnection = null;
            outputStream = null;
        }
    }
}
