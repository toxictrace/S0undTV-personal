package p118N0;

import android.media.MediaCodec;
import android.os.Bundle;
import p046F0.C0453c;

/* JADX INFO: renamed from: N0.c0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C1718c0 implements InterfaceC1741z {

    /* JADX INFO: renamed from: a */
    private final MediaCodec f7519a;

    public C1718c0(MediaCodec mediaCodec) {
        this.f7519a = mediaCodec;
    }

    @Override // p118N0.InterfaceC1741z
    /* JADX INFO: renamed from: a */
    public void mo8213a(int i8, int i9, C0453c c0453c, long j8, int i10) {
        this.f7519a.queueSecureInputBuffer(i8, i9, c0453c.m2120a(), j8, i10);
    }

    @Override // p118N0.InterfaceC1741z
    /* JADX INFO: renamed from: c */
    public void mo8215c(Bundle bundle) {
        this.f7519a.setParameters(bundle);
    }

    @Override // p118N0.InterfaceC1741z
    /* JADX INFO: renamed from: d */
    public void mo8216d(int i8, int i9, int i10, long j8, int i11) {
        this.f7519a.queueInputBuffer(i8, i9, i10, j8, i11);
    }

    @Override // p118N0.InterfaceC1741z
    /* JADX INFO: renamed from: b */
    public void mo8214b() {
    }

    @Override // p118N0.InterfaceC1741z
    public void flush() {
    }

    @Override // p118N0.InterfaceC1741z
    public void shutdown() {
    }

    @Override // p118N0.InterfaceC1741z
    public void start() {
    }
}
