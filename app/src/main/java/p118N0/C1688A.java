package p118N0;

import android.media.MediaCodec;
import p046F0.AbstractC0458h;

/* JADX INFO: renamed from: N0.A */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C1688A extends AbstractC0458h {

    /* JADX INFO: renamed from: n */
    public final C1690C f7393n;

    /* JADX INFO: renamed from: o */
    public final String f7394o;

    /* JADX INFO: renamed from: p */
    public final int f7395p;

    public C1688A(Throwable th, C1690C c1690c) {
        StringBuilder sb = new StringBuilder();
        sb.append("Decoder failed: ");
        sb.append(c1690c == null ? null : c1690c.f7397a);
        super(sb.toString(), th);
        this.f7393n = c1690c;
        this.f7394o = th instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) th).getDiagnosticInfo() : null;
        this.f7395p = m7993a(th);
    }

    /* JADX INFO: renamed from: a */
    private static int m7993a(Throwable th) {
        if (th instanceof MediaCodec.CodecException) {
            return ((MediaCodec.CodecException) th).getErrorCode();
        }
        return 0;
    }
}
