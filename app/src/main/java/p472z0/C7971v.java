package p472z0;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import p086J4.AbstractC1315o;
import p095K4.AbstractC1451w;

/* JADX INFO: renamed from: z0.v */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7971v {

    /* JADX INFO: renamed from: a */
    private final AbstractC1451w f35310a;

    /* JADX INFO: renamed from: b */
    private final List f35311b = new ArrayList();

    /* JADX INFO: renamed from: c */
    private ByteBuffer[] f35312c = new ByteBuffer[0];

    /* JADX INFO: renamed from: d */
    private InterfaceC7973x.b f35313d;

    /* JADX INFO: renamed from: e */
    private InterfaceC7973x.b f35314e;

    /* JADX INFO: renamed from: f */
    private boolean f35315f;

    public C7971v(AbstractC1451w abstractC1451w) {
        this.f35310a = abstractC1451w;
        InterfaceC7973x.b bVar = InterfaceC7973x.b.f35317e;
        this.f35313d = bVar;
        this.f35314e = bVar;
        this.f35315f = false;
    }

    /* JADX INFO: renamed from: c */
    private int m37391c() {
        return this.f35312c.length - 1;
    }

    /* JADX INFO: renamed from: g */
    private void m37392g(ByteBuffer byteBuffer) {
        boolean z8;
        for (boolean z9 = true; z9; z9 = z8) {
            z8 = false;
            for (int i8 = 0; i8 <= m37391c(); i8++) {
                if (!this.f35312c[i8].hasRemaining()) {
                    InterfaceC7973x interfaceC7973x = (InterfaceC7973x) this.f35311b.get(i8);
                    if (!interfaceC7973x.mo4717c()) {
                        ByteBuffer byteBuffer2 = i8 > 0 ? this.f35312c[i8 - 1] : byteBuffer.hasRemaining() ? byteBuffer : InterfaceC7973x.f35316a;
                        long jRemaining = byteBuffer2.remaining();
                        interfaceC7973x.mo4672e(byteBuffer2);
                        this.f35312c[i8] = interfaceC7973x.mo4716b();
                        z8 |= jRemaining - ((long) byteBuffer2.remaining()) > 0 || this.f35312c[i8].hasRemaining();
                    } else if (!this.f35312c[i8].hasRemaining() && i8 < m37391c()) {
                        ((InterfaceC7973x) this.f35311b.get(i8 + 1)).mo37334g();
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC7973x.b m37393a(InterfaceC7973x.b bVar) throws InterfaceC7973x.d {
        if (bVar.equals(InterfaceC7973x.b.f35317e)) {
            throw new InterfaceC7973x.d(bVar);
        }
        for (int i8 = 0; i8 < this.f35310a.size(); i8++) {
            InterfaceC7973x interfaceC7973x = (InterfaceC7973x) this.f35310a.get(i8);
            InterfaceC7973x.b bVarMo37332d = interfaceC7973x.mo37332d(bVar);
            if (interfaceC7973x.mo4671a()) {
                AbstractC1315o.m5667u(!bVarMo37332d.equals(InterfaceC7973x.b.f35317e));
                bVar = bVarMo37332d;
            }
        }
        this.f35314e = bVar;
        return bVar;
    }

    /* JADX INFO: renamed from: b */
    public void m37394b(InterfaceC7973x.c cVar) {
        this.f35311b.clear();
        this.f35313d = this.f35314e;
        this.f35315f = false;
        for (int i8 = 0; i8 < this.f35310a.size(); i8++) {
            InterfaceC7973x interfaceC7973x = (InterfaceC7973x) this.f35310a.get(i8);
            interfaceC7973x.mo37333f(cVar);
            if (interfaceC7973x.mo4671a()) {
                cVar = cVar.m37402a().m37408f(interfaceC7973x.mo4718h(cVar.f35323a)).m37406d();
                this.f35311b.add(interfaceC7973x);
            }
        }
        this.f35312c = new ByteBuffer[this.f35311b.size()];
        for (int i9 = 0; i9 <= m37391c(); i9++) {
            this.f35312c[i9] = ((InterfaceC7973x) this.f35311b.get(i9)).mo4716b();
        }
    }

    /* JADX INFO: renamed from: d */
    public ByteBuffer m37395d() {
        if (!m37397f()) {
            return InterfaceC7973x.f35316a;
        }
        ByteBuffer byteBuffer = this.f35312c[m37391c()];
        if (byteBuffer.hasRemaining()) {
            return byteBuffer;
        }
        m37392g(InterfaceC7973x.f35316a);
        return this.f35312c[m37391c()];
    }

    /* JADX INFO: renamed from: e */
    public boolean m37396e() {
        return this.f35315f && ((InterfaceC7973x) this.f35311b.get(m37391c())).mo4717c() && !this.f35312c[m37391c()].hasRemaining();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7971v)) {
            return false;
        }
        C7971v c7971v = (C7971v) obj;
        if (this.f35310a.size() != c7971v.f35310a.size()) {
            return false;
        }
        for (int i8 = 0; i8 < this.f35310a.size(); i8++) {
            if (this.f35310a.get(i8) != c7971v.f35310a.get(i8)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public boolean m37397f() {
        return !this.f35311b.isEmpty();
    }

    /* JADX INFO: renamed from: h */
    public void m37398h() {
        if (!m37397f() || this.f35315f) {
            return;
        }
        this.f35315f = true;
        ((InterfaceC7973x) this.f35311b.get(0)).mo37334g();
    }

    public int hashCode() {
        return this.f35310a.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public void m37399i(ByteBuffer byteBuffer) {
        if (!m37397f() || this.f35315f) {
            return;
        }
        m37392g(byteBuffer);
    }

    /* JADX INFO: renamed from: j */
    public void m37400j() {
        for (int i8 = 0; i8 < this.f35310a.size(); i8++) {
            InterfaceC7973x interfaceC7973x = (InterfaceC7973x) this.f35310a.get(i8);
            interfaceC7973x.mo37333f(InterfaceC7973x.c.f35322d);
            interfaceC7973x.reset();
        }
        this.f35311b.clear();
        this.f35312c = new ByteBuffer[0];
        InterfaceC7973x.b bVar = InterfaceC7973x.b.f35317e;
        this.f35313d = bVar;
        this.f35314e = bVar;
        this.f35315f = false;
    }
}
