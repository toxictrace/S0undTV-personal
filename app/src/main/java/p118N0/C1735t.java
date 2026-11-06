package p118N0;

import android.media.LoudnessCodecController;
import android.media.LoudnessCodecController$OnLoudnessCodecUpdateListener;
import android.media.MediaCodec;
import android.os.Bundle;
import com.google.common.util.concurrent.AbstractC5572i;
import java.util.HashSet;
import java.util.Iterator;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: N0.t */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1735t {

    /* JADX INFO: renamed from: a */
    private final HashSet f7577a;

    /* JADX INFO: renamed from: b */
    private final b f7578b;

    /* JADX INFO: renamed from: c */
    private LoudnessCodecController f7579c;

    /* JADX INFO: renamed from: N0.t$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements LoudnessCodecController$OnLoudnessCodecUpdateListener {
        a() {
        }

        public Bundle onLoudnessCodecUpdate(MediaCodec mediaCodec, Bundle bundle) {
            return C1735t.this.f7578b.mo8282a(bundle);
        }
    }

    /* JADX INFO: renamed from: N0.t$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface b {

        /* JADX INFO: renamed from: a */
        public static final b f7581a = new b() { // from class: N0.u
            @Override // p118N0.C1735t.b
            /* JADX INFO: renamed from: a */
            public final Bundle mo8282a(Bundle bundle) {
                return AbstractC1737v.m8283a(bundle);
            }
        };

        /* JADX INFO: renamed from: a */
        Bundle mo8282a(Bundle bundle);
    }

    public C1735t() {
        this(b.f7581a);
    }

    /* JADX INFO: renamed from: b */
    public void m8278b(MediaCodec mediaCodec) {
        LoudnessCodecController loudnessCodecController = this.f7579c;
        if (loudnessCodecController == null || loudnessCodecController.addMediaCodec(mediaCodec)) {
            AbstractC1315o.m5667u(this.f7577a.add(mediaCodec));
        }
    }

    /* JADX INFO: renamed from: c */
    public void m8279c() {
        this.f7577a.clear();
        LoudnessCodecController loudnessCodecController = this.f7579c;
        if (loudnessCodecController != null) {
            loudnessCodecController.close();
        }
    }

    /* JADX INFO: renamed from: d */
    public void m8280d(MediaCodec mediaCodec) {
        LoudnessCodecController loudnessCodecController;
        if (!this.f7577a.remove(mediaCodec) || (loudnessCodecController = this.f7579c) == null) {
            return;
        }
        loudnessCodecController.removeMediaCodec(mediaCodec);
    }

    /* JADX INFO: renamed from: e */
    public void m8281e(int i8) {
        LoudnessCodecController loudnessCodecController = this.f7579c;
        if (loudnessCodecController != null) {
            loudnessCodecController.close();
            this.f7579c = null;
        }
        LoudnessCodecController loudnessCodecControllerCreate = LoudnessCodecController.create(i8, AbstractC5572i.m27767a(), new a());
        this.f7579c = loudnessCodecControllerCreate;
        Iterator it = this.f7577a.iterator();
        while (it.hasNext()) {
            if (!loudnessCodecControllerCreate.addMediaCodec((MediaCodec) it.next())) {
                it.remove();
            }
        }
    }

    public C1735t(b bVar) {
        this.f7577a = new HashSet();
        this.f7578b = bVar;
    }
}
