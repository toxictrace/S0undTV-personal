package p147Q2;

import java.nio.ByteBuffer;
import p156R2.C2256i;
import p156R2.InterfaceC2258k;
import p174T2.InterfaceC2453x;
import p366n3.AbstractC6715a;

/* JADX INFO: renamed from: Q2.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2109c implements InterfaceC2258k {

    /* JADX INFO: renamed from: a */
    private final C2118l f9075a;

    public C2109c(C2118l c2118l) {
        this.f9075a = c2118l;
    }

    @Override // p156R2.InterfaceC2258k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC2453x mo10067b(ByteBuffer byteBuffer, int i8, int i9, C2256i c2256i) {
        return this.f9075a.m10113d(AbstractC6715a.m32272i(byteBuffer), i8, i9, c2256i);
    }

    @Override // p156R2.InterfaceC2258k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo10066a(ByteBuffer byteBuffer, C2256i c2256i) {
        return this.f9075a.m10116m(byteBuffer, c2256i);
    }
}
