package p073I0;

import android.media.AudioDeviceInfo;
import java.nio.ByteBuffer;
import p064H0.C0767G1;
import p463y0.C7851I;

/* JADX INFO: renamed from: I0.v */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1098v {

    /* JADX INFO: renamed from: I0.v$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo4476a(long j8);

        /* JADX INFO: renamed from: b */
        void mo4477b();

        /* JADX INFO: renamed from: c */
        void mo4478c();

        /* JADX INFO: renamed from: d */
        void mo4479d();

        /* JADX INFO: renamed from: e */
        void mo4480e();
    }

    /* JADX INFO: renamed from: I0.v$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b extends Exception {

        /* JADX INFO: renamed from: n */
        public final int f4300n;

        /* JADX INFO: renamed from: o */
        public final boolean f4301o;

        public b(int i8, boolean z8) {
            super("AudioOutput write failed: " + i8);
            this.f4301o = z8;
            this.f4300n = i8;
        }
    }

    /* JADX INFO: renamed from: b */
    void mo4737b();

    /* JADX INFO: renamed from: d */
    void mo4738d(C7851I c7851i);

    /* JADX INFO: renamed from: e */
    C7851I mo4739e();

    /* JADX INFO: renamed from: f */
    void mo4740f(float f9);

    /* JADX INFO: renamed from: g */
    void mo4741g();

    int getAudioSessionId();

    /* JADX INFO: renamed from: h */
    void mo4742h(int i8, int i9);

    /* JADX INFO: renamed from: i */
    void mo4743i(C0767G1 c0767g1);

    /* JADX INFO: renamed from: j */
    long mo4744j();

    /* JADX INFO: renamed from: k */
    void mo4745k(float f9);

    /* JADX INFO: renamed from: l */
    boolean mo4746l();

    /* JADX INFO: renamed from: m */
    boolean mo4747m();

    /* JADX INFO: renamed from: n */
    void mo4748n(a aVar);

    /* JADX INFO: renamed from: o */
    int mo4749o();

    /* JADX INFO: renamed from: p */
    long mo4750p();

    void pause();

    /* JADX INFO: renamed from: q */
    boolean mo4751q(InterfaceC1100w.g gVar, InterfaceC1100w.c cVar, InterfaceC1100w.g gVar2);

    /* JADX INFO: renamed from: r */
    void mo4752r(int i8);

    /* JADX INFO: renamed from: s */
    void mo4753s();

    void setPreferredDevice(AudioDeviceInfo audioDeviceInfo);

    void stop();

    /* JADX INFO: renamed from: t */
    boolean mo4754t(ByteBuffer byteBuffer, int i8, long j8);
}
