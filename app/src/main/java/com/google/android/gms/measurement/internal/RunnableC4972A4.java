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
        HttpURLConnection connection = null;
        OutputStream requestOutput = null;
        int responseCode = 0;
        Map responseHeaders = null;
        C4980B4 task = this.f21725s;
        task.mo25159g();
        try {
            URLConnection opened = this.f21720n.openConnection();
            int apiLevel = AbstractC4857o0.f21495a;
            if (!(opened instanceof HttpURLConnection)) {
                throw new IOException("Failed to obtain HTTP connection");
            }
            connection = (HttpURLConnection) opened;
            connection.setDefaultUseCaches(false);
            C5140X2 clock = task.f21719a;
            clock.m25422w();
            connection.setConnectTimeout(DateTimeConstants.MILLIS_PER_MINUTE);
            clock.m25422w();
            connection.setReadTimeout(61000);
            connection.setInstanceFollowRedirects(false);
            connection.setDoInput(true);

            Map requestHeaders = this.f21724r;
            if (requestHeaders != null) {
                for (Map.Entry entry : requestHeaders.entrySet()) {
                    connection.addRequestProperty(
                            (String) entry.getKey(), (String) entry.getValue());
                }
            }

            byte[] requestBody = this.f21721o;
            if (requestBody != null) {
                byte[] compressed;
                try {
                    clock.mo25156c();
                    ByteArrayOutputStream buffer = new ByteArrayOutputStream();
                    GZIPOutputStream gzip = new GZIPOutputStream(buffer);
                    gzip.write(requestBody);
                    gzip.close();
                    buffer.close();
                    compressed = buffer.toByteArray();
                } catch (IOException e) {
                    task.f21719a.mo25154a().m25587o()
                            .m25571b("Failed to gzip post request content", e);
                    throw e;
                }

                C5273o2 logger = task.f21719a.mo25154a().m25595w();
                logger.m25571b("Uploading data. size", Integer.valueOf(compressed.length));
                connection.setDoOutput(true);
                connection.addRequestProperty("Content-Encoding", "gzip");
                connection.setFixedLengthStreamingMode(compressed.length);
                connection.connect();
                requestOutput = connection.getOutputStream();
                requestOutput.write(compressed);
                requestOutput.close();
                requestOutput = null;
            }

            responseCode = connection.getResponseCode();
            responseHeaders = connection.getHeaderFields();
            ByteArrayOutputStream responseBuffer = new ByteArrayOutputStream();
            InputStream responseInput = null;
            try {
                responseInput = connection.getInputStream();
                byte[] chunk = new byte[1024];
                while (true) {
                    int count = responseInput.read(chunk);
                    if (count <= 0) {
                        break;
                    }
                    responseBuffer.write(chunk, 0, count);
                }
            } finally {
                if (responseInput != null) {
                    responseInput.close();
                }
            }

            byte[] responseBody = responseBuffer.toByteArray();
            connection.disconnect();
            connection = null;
            task.m25161b(responseCode, null, responseBody, responseHeaders);
        } catch (IOException e) {
            if (requestOutput != null) {
                try {
                    requestOutput.close();
                } catch (IOException closeError) {
                    task.f21719a.mo25154a().m25587o().m25572c(
                            "Error closing HTTP compressed POST connection output stream. appId",
                            C5289q2.m25582x(this.f21723q), closeError);
                }
            }
            if (connection != null) {
                connection.disconnect();
            }
            task.m25161b(responseCode, e, null, responseHeaders);
        } catch (Throwable failure) {
            if (requestOutput != null) {
                try {
                    requestOutput.close();
                } catch (IOException closeError) {
                    task.f21719a.mo25154a().m25587o().m25572c(
                            "Error closing HTTP compressed POST connection output stream. appId",
                            C5289q2.m25582x(this.f21723q), closeError);
                }
            }
            if (connection != null) {
                connection.disconnect();
            }
            task.m25161b(responseCode, null, null, responseHeaders);
            throw failure;
        }
    }
}
