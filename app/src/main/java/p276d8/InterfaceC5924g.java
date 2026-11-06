package p276d8;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: d8.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC5924g extends InterfaceC5921e0, ReadableByteChannel {
    /* JADX INFO: renamed from: B0 */
    boolean mo29632B0(long j8);

    /* JADX INFO: renamed from: C0 */
    void mo29633C0(C5920e c5920e, long j8);

    /* JADX INFO: renamed from: D */
    long mo29634D(C5926h c5926h);

    /* JADX INFO: renamed from: E0 */
    String mo29635E0();

    /* JADX INFO: renamed from: G0 */
    int mo29636G0();

    /* JADX INFO: renamed from: I0 */
    int mo29637I0(C5903Q c5903q);

    /* JADX INFO: renamed from: M */
    boolean mo29638M();

    /* JADX INFO: renamed from: N0 */
    short mo29639N0();

    /* JADX INFO: renamed from: O0 */
    long mo29640O0(C5926h c5926h);

    /* JADX INFO: renamed from: R0 */
    long mo29641R0();

    /* JADX INFO: renamed from: U */
    long mo29642U();

    /* JADX INFO: renamed from: V0 */
    void mo29643V0(long j8);

    /* JADX INFO: renamed from: a0 */
    String mo29645a0(long j8);

    /* JADX INFO: renamed from: a1 */
    long mo29646a1();

    /* JADX INFO: renamed from: c1 */
    InputStream mo29649c1();

    /* JADX INFO: renamed from: d */
    C5920e mo29650d();

    InterfaceC5924g peek();

    byte readByte();

    void readFully(byte[] bArr);

    int readInt();

    long readLong();

    short readShort();

    /* JADX INFO: renamed from: s0 */
    String mo29653s0(Charset charset);

    void skip(long j8);

    /* JADX INFO: renamed from: t */
    String mo29654t(long j8);

    /* JADX INFO: renamed from: x */
    C5920e mo29655x();

    /* JADX INFO: renamed from: y */
    C5926h mo29656y(long j8);
}
