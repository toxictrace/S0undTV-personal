package p118N0;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.List;
import p010B0.InterfaceC0126Q;
import p046F0.C0453c;
import p463y0.C7889x;

/* JADX INFO: renamed from: N0.x */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1739x {

    /* JADX INFO: renamed from: N0.x$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final C1690C f7582a;

        /* JADX INFO: renamed from: b */
        public final MediaFormat f7583b;

        /* JADX INFO: renamed from: c */
        public final C7889x f7584c;

        /* JADX INFO: renamed from: d */
        public final Surface f7585d;

        /* JADX INFO: renamed from: e */
        public final MediaCrypto f7586e;

        /* JADX INFO: renamed from: f */
        public final C1735t f7587f;

        private a(C1690C c1690c, MediaFormat mediaFormat, C7889x c7889x, Surface surface, MediaCrypto mediaCrypto, C1735t c1735t) {
            this.f7582a = c1690c;
            this.f7583b = mediaFormat;
            this.f7584c = c7889x;
            this.f7585d = surface;
            this.f7586e = mediaCrypto;
            this.f7587f = c1735t;
        }

        /* JADX INFO: renamed from: a */
        public static a m8286a(C1690C c1690c, MediaFormat mediaFormat, C7889x c7889x, MediaCrypto mediaCrypto, C1735t c1735t) {
            return new a(c1690c, mediaFormat, c7889x, null, mediaCrypto, c1735t);
        }

        /* JADX INFO: renamed from: b */
        public static a m8287b(C1690C c1690c, MediaFormat mediaFormat, C7889x c7889x, Surface surface, MediaCrypto mediaCrypto) {
            return new a(c1690c, mediaFormat, c7889x, surface, mediaCrypto, null);
        }
    }

    /* JADX INFO: renamed from: N0.x$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface b {

        /* JADX INFO: renamed from: a */
        public static final b f7588a = new C1730o();

        /* JADX INFO: renamed from: a */
        InterfaceC1739x mo8210a(a aVar);
    }

    /* JADX INFO: renamed from: N0.x$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo8129a();

        /* JADX INFO: renamed from: b */
        void mo8130b();
    }

    /* JADX INFO: renamed from: N0.x$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo8288a(InterfaceC1739x interfaceC1739x, long j8, long j9);
    }

    /* JADX INFO: renamed from: a */
    void mo8190a(int i8, int i9, C0453c c0453c, long j8, int i10);

    /* JADX INFO: renamed from: b */
    void mo8191b();

    /* JADX INFO: renamed from: c */
    void mo8192c(Bundle bundle);

    /* JADX INFO: renamed from: d */
    void mo8193d(int i8, int i9, int i10, long j8, int i11);

    /* JADX INFO: renamed from: e */
    boolean mo8194e();

    /* JADX INFO: renamed from: f */
    void mo8195f(List list);

    void flush();

    /* JADX INFO: renamed from: g */
    MediaFormat mo8196g();

    /* JADX INFO: renamed from: h */
    void mo8197h();

    /* JADX INFO: renamed from: i */
    boolean mo8198i(c cVar);

    /* JADX INFO: renamed from: j */
    void mo8199j(List list);

    /* JADX INFO: renamed from: k */
    void mo8200k(int i8, long j8);

    /* JADX INFO: renamed from: l */
    int mo8201l();

    /* JADX INFO: renamed from: m */
    int mo8202m(MediaCodec.BufferInfo bufferInfo);

    /* JADX INFO: renamed from: n */
    void mo8203n(int i8, boolean z8);

    /* JADX INFO: renamed from: o */
    void mo8204o(int i8);

    /* JADX INFO: renamed from: p */
    ByteBuffer mo8205p(int i8);

    /* JADX INFO: renamed from: q */
    void mo8206q(Surface surface);

    /* JADX INFO: renamed from: r */
    ByteBuffer mo8207r(int i8);

    /* JADX INFO: renamed from: s */
    void mo8208s(d dVar, Handler handler);

    /* JADX INFO: renamed from: t */
    void mo8209t(InterfaceC0126Q interfaceC0126Q);
}
