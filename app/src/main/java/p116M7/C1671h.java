package p116M7;

import java.io.EOFException;
import java.io.IOException;
import p276d8.AbstractC5934n;
import p276d8.C5920e;
import p276d8.InterfaceC5917c0;
import p295f7.InterfaceC6123l;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: M7.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C1671h extends AbstractC5934n {

    /* JADX INFO: renamed from: o */
    private final InterfaceC6123l f7353o;

    /* JADX INFO: renamed from: p */
    private boolean f7354p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1671h(InterfaceC5917c0 interfaceC5917c0, InterfaceC6123l interfaceC6123l) {
        super(interfaceC5917c0);
        AbstractC6232n.m31003e(interfaceC5917c0, "delegate");
        AbstractC6232n.m31003e(interfaceC6123l, "onException");
        this.f7353o = interfaceC6123l;
    }

    @Override // p276d8.AbstractC5934n, p276d8.InterfaceC5917c0
    /* JADX INFO: renamed from: K0 */
    public void mo7943K0(C5920e c5920e, long j8) throws EOFException {
        AbstractC6232n.m31003e(c5920e, "source");
        if (this.f7354p) {
            c5920e.skip(j8);
            return;
        }
        try {
            super.mo7943K0(c5920e, j8);
        } catch (IOException e9) {
            this.f7354p = true;
            this.f7353o.mo103a(e9);
        }
    }

    @Override // p276d8.AbstractC5934n, p276d8.InterfaceC5917c0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            super.close();
        } catch (IOException e9) {
            this.f7354p = true;
            this.f7353o.mo103a(e9);
        }
    }

    @Override // p276d8.AbstractC5934n, p276d8.InterfaceC5917c0, java.io.Flushable
    public void flush() {
        if (this.f7354p) {
            return;
        }
        try {
            super.flush();
        } catch (IOException e9) {
            this.f7354p = true;
            this.f7353o.mo103a(e9);
        }
    }
}
