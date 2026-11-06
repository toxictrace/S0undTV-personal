package p446w1;

import java.nio.ByteBuffer;
import p046F0.AbstractC0461k;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: w1.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7669j extends AbstractC0461k implements InterfaceC7671l {

    /* JADX INFO: renamed from: r */
    private final String f32941r;

    /* JADX INFO: renamed from: w1.j$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends AbstractC7676q {
        a() {
        }

        @Override // p046F0.AbstractC0460j
        /* JADX INFO: renamed from: v */
        public void mo2139v() {
            AbstractC7669j.this.m2157u(this);
        }
    }

    protected AbstractC7669j(String str) {
        super(new C7675p[2], new AbstractC7676q[2]);
        this.f32941r = str;
        m2158x(1024);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p046F0.AbstractC0461k
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public final AbstractC7676q mo2151k() {
        return new a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p046F0.AbstractC0461k
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public final C7672m mo2152l(Throwable th) {
        return new C7672m("Unexpected decode error", th);
    }

    /* JADX INFO: renamed from: C */
    protected abstract InterfaceC7670k mo10800C(byte[] bArr, int i8, boolean z8);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p046F0.AbstractC0461k
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public final C7672m mo2153m(C7675p c7675p, AbstractC7676q abstractC7676q, boolean z8) {
        try {
            ByteBuffer byteBuffer = (ByteBuffer) AbstractC1315o.m5662p(c7675p.f1841q);
            abstractC7676q.m35354w(c7675p.f1843s, mo10800C(byteBuffer.array(), byteBuffer.limit(), z8), c7675p.f32960w);
            abstractC7676q.f1851q = false;
            return null;
        } catch (C7672m e9) {
            return e9;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p046F0.AbstractC0461k
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public final C7675p mo2150j() {
        return new C7675p();
    }

    @Override // p446w1.InterfaceC7671l
    /* JADX INFO: renamed from: a */
    public void mo35343a(long j8) {
    }
}
