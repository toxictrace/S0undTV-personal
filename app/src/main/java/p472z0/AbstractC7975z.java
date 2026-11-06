package p472z0;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: z0.z */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7975z implements InterfaceC7973x {

    /* JADX INFO: renamed from: b */
    protected InterfaceC7973x.b f35330b;

    /* JADX INFO: renamed from: c */
    protected InterfaceC7973x.b f35331c;

    /* JADX INFO: renamed from: d */
    private InterfaceC7973x.b f35332d;

    /* JADX INFO: renamed from: e */
    private InterfaceC7973x.b f35333e;

    /* JADX INFO: renamed from: f */
    private ByteBuffer f35334f;

    /* JADX INFO: renamed from: g */
    private ByteBuffer f35335g;

    /* JADX INFO: renamed from: h */
    private boolean f35336h;

    public AbstractC7975z() {
        ByteBuffer byteBuffer = InterfaceC7973x.f35316a;
        this.f35334f = byteBuffer;
        this.f35335g = byteBuffer;
        InterfaceC7973x.b bVar = InterfaceC7973x.b.f35317e;
        this.f35332d = bVar;
        this.f35333e = bVar;
        this.f35330b = bVar;
        this.f35331c = bVar;
    }

    @Override // p472z0.InterfaceC7973x
    /* JADX INFO: renamed from: a */
    public boolean mo4671a() {
        return this.f35333e != InterfaceC7973x.b.f35317e;
    }

    @Override // p472z0.InterfaceC7973x
    /* JADX INFO: renamed from: b */
    public ByteBuffer mo4716b() {
        ByteBuffer byteBuffer = this.f35335g;
        this.f35335g = InterfaceC7973x.f35316a;
        return byteBuffer;
    }

    @Override // p472z0.InterfaceC7973x
    /* JADX INFO: renamed from: c */
    public boolean mo4717c() {
        return this.f35336h && this.f35335g == InterfaceC7973x.f35316a;
    }

    @Override // p472z0.InterfaceC7973x
    /* JADX INFO: renamed from: d */
    public final InterfaceC7973x.b mo37332d(InterfaceC7973x.b bVar) {
        this.f35332d = bVar;
        this.f35333e = mo4673j(bVar);
        return mo4671a() ? this.f35333e : InterfaceC7973x.b.f35317e;
    }

    @Override // p472z0.InterfaceC7973x
    /* JADX INFO: renamed from: f */
    public final void mo37333f(InterfaceC7973x.c cVar) {
        this.f35335g = InterfaceC7973x.f35316a;
        this.f35336h = false;
        this.f35330b = this.f35332d;
        this.f35331c = this.f35333e;
        mo4674l(cVar);
    }

    @Override // p472z0.InterfaceC7973x
    /* JADX INFO: renamed from: g */
    public final void mo37334g() {
        this.f35336h = true;
        mo4675m();
    }

    @Override // p472z0.InterfaceC7973x
    /* JADX INFO: renamed from: h */
    public /* synthetic */ long mo4718h(long j8) {
        return AbstractC7972w.m37401a(this, j8);
    }

    /* JADX INFO: renamed from: i */
    protected final boolean m37410i() {
        return this.f35335g.hasRemaining();
    }

    /* JADX INFO: renamed from: j */
    protected abstract InterfaceC7973x.b mo4673j(InterfaceC7973x.b bVar);

    /* JADX INFO: renamed from: l */
    protected void mo4674l(InterfaceC7973x.c cVar) {
        m37411k();
    }

    /* JADX INFO: renamed from: o */
    protected final ByteBuffer m37412o(int i8) {
        if (this.f35334f.capacity() < i8) {
            this.f35334f = ByteBuffer.allocateDirect(i8).order(ByteOrder.nativeOrder());
        } else {
            this.f35334f.clear();
        }
        ByteBuffer byteBuffer = this.f35334f;
        this.f35335g = byteBuffer;
        return byteBuffer;
    }

    @Override // p472z0.InterfaceC7973x
    public final void reset() {
        ByteBuffer byteBuffer = InterfaceC7973x.f35316a;
        this.f35335g = byteBuffer;
        this.f35336h = false;
        this.f35334f = byteBuffer;
        InterfaceC7973x.b bVar = InterfaceC7973x.b.f35317e;
        this.f35332d = bVar;
        this.f35333e = bVar;
        this.f35330b = bVar;
        this.f35331c = bVar;
        mo4676n();
    }

    /* JADX INFO: renamed from: k */
    protected void m37411k() {
    }

    /* JADX INFO: renamed from: m */
    protected void mo4675m() {
    }

    /* JADX INFO: renamed from: n */
    protected void mo4676n() {
    }
}
