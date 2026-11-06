package p339k3;

import android.graphics.drawable.Drawable;
import p330j3.InterfaceC6467d;
import p366n3.AbstractC6726l;

/* JADX INFO: renamed from: k3.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6524c implements InterfaceC6531j {

    /* JADX INFO: renamed from: n */
    private final int f28766n;

    /* JADX INFO: renamed from: o */
    private final int f28767o;

    /* JADX INFO: renamed from: p */
    private InterfaceC6467d f28768p;

    public AbstractC6524c() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @Override // p339k3.InterfaceC6531j
    /* JADX INFO: renamed from: a */
    public final InterfaceC6467d mo23209a() {
        return this.f28768p;
    }

    @Override // p339k3.InterfaceC6531j
    /* JADX INFO: renamed from: c */
    public final void mo23211c(InterfaceC6530i interfaceC6530i) {
        interfaceC6530i.mo31760e(this.f28766n, this.f28767o);
    }

    @Override // p339k3.InterfaceC6531j
    /* JADX INFO: renamed from: d */
    public final void mo23212d(InterfaceC6467d interfaceC6467d) {
        this.f28768p = interfaceC6467d;
    }

    public AbstractC6524c(int i8, int i9) {
        if (AbstractC6726l.m32324u(i8, i9)) {
            this.f28766n = i8;
            this.f28767o = i9;
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + i8 + " and height: " + i9);
    }

    @Override // p301g3.InterfaceC6191l
    /* JADX INFO: renamed from: b */
    public void mo23210b() {
    }

    @Override // p301g3.InterfaceC6191l
    /* JADX INFO: renamed from: e */
    public void mo23213e() {
    }

    @Override // p301g3.InterfaceC6191l
    /* JADX INFO: renamed from: i */
    public void mo23216i() {
    }

    @Override // p339k3.InterfaceC6531j
    /* JADX INFO: renamed from: g */
    public final void mo23214g(InterfaceC6530i interfaceC6530i) {
    }

    @Override // p339k3.InterfaceC6531j
    /* JADX INFO: renamed from: h */
    public void mo23215h(Drawable drawable) {
    }

    @Override // p339k3.InterfaceC6531j
    /* JADX INFO: renamed from: k */
    public void mo23217k(Drawable drawable) {
    }
}
