package p319i1;

import java.nio.ByteBuffer;
import p086J4.AbstractC1315o;
import p463y0.C7847E;

/* JADX INFO: renamed from: i1.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6294f implements InterfaceC6291c {
    @Override // p319i1.InterfaceC6291c
    /* JADX INFO: renamed from: a */
    public final C7847E mo31216a(C6292d c6292d) {
        ByteBuffer byteBuffer = (ByteBuffer) AbstractC1315o.m5662p(c6292d.f1841q);
        AbstractC1315o.m5650d(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        return mo31217b(c6292d, byteBuffer);
    }

    /* JADX INFO: renamed from: b */
    protected abstract C7847E mo31217b(C6292d c6292d, ByteBuffer byteBuffer);
}
