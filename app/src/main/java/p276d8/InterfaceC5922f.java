package p276d8;

import java.io.OutputStream;
import java.nio.channels.WritableByteChannel;

/* JADX INFO: renamed from: d8.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC5922f extends InterfaceC5917c0, WritableByteChannel {
    /* JADX INFO: renamed from: F */
    InterfaceC5922f mo29622F(int i8);

    /* JADX INFO: renamed from: N */
    InterfaceC5922f mo29623N(C5926h c5926h);

    /* JADX INFO: renamed from: P */
    long mo29624P(InterfaceC5921e0 interfaceC5921e0);

    /* JADX INFO: renamed from: T */
    InterfaceC5922f mo29625T();

    /* JADX INFO: renamed from: X0 */
    InterfaceC5922f mo29626X0(long j8);

    /* JADX INFO: renamed from: Z0 */
    OutputStream mo29627Z0();

    /* JADX INFO: renamed from: d */
    C5920e mo29628d();

    @Override // p276d8.InterfaceC5917c0, java.io.Flushable
    void flush();

    /* JADX INFO: renamed from: m0 */
    InterfaceC5922f mo29629m0(String str);

    /* JADX INFO: renamed from: v0 */
    InterfaceC5922f mo29630v0(String str, int i8, int i9);

    /* JADX INFO: renamed from: w0 */
    InterfaceC5922f mo29631w0(long j8);

    InterfaceC5922f write(byte[] bArr);

    InterfaceC5922f write(byte[] bArr, int i8, int i9);

    InterfaceC5922f writeByte(int i8);

    InterfaceC5922f writeInt(int i8);

    InterfaceC5922f writeShort(int i8);
}
