package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.Z4 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4727Z4 extends AbstractC4888r4 {

    /* JADX INFO: renamed from: n */
    private final AbstractC4745b5 f21283n;

    /* JADX INFO: renamed from: o */
    protected AbstractC4745b5 f21284o;

    protected AbstractC4727Z4(AbstractC4745b5 abstractC4745b5) {
        this.f21283n = abstractC4745b5;
        if (abstractC4745b5.m24405j()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.f21284o = abstractC4745b5.m24407l();
    }

    /* JADX INFO: renamed from: j */
    private static void m24366j(Object obj, Object obj2) {
        C4591J5.m23727a().m23728b(obj.getClass()).mo23635c(obj, obj2);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4888r4
    /* JADX INFO: renamed from: g */
    public final /* bridge */ /* synthetic */ AbstractC4888r4 mo24367g(byte[] bArr, int i8, int i9) throws C4826k5 {
        C4644P4 c4644p4 = C4644P4.f21129c;
        int i10 = C4591J5.f20999d;
        m24375u(bArr, 0, i9, C4644P4.f21129c);
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4888r4
    /* JADX INFO: renamed from: h */
    public final /* bridge */ /* synthetic */ AbstractC4888r4 mo24368h(byte[] bArr, int i8, int i9, C4644P4 c4644p4) throws C4826k5 {
        m24375u(bArr, 0, i9, c4644p4);
        return this;
    }

    /* JADX INFO: renamed from: l */
    protected final void m24369l() {
        if (this.f21284o.m24405j()) {
            return;
        }
        m24370o();
    }

    /* JADX INFO: renamed from: o */
    protected void m24370o() {
        AbstractC4745b5 abstractC4745b5M24407l = this.f21283n.m24407l();
        m24366j(abstractC4745b5M24407l, this.f21284o);
        this.f21284o = abstractC4745b5M24407l;
    }

    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public final AbstractC4727Z4 clone() {
        AbstractC4727Z4 abstractC4727Z4 = (AbstractC4727Z4) this.f21283n.mo23509E(5, null, null);
        abstractC4727Z4.f21284o = mo23525n();
        return abstractC4727Z4;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4510A5
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public AbstractC4745b5 mo23525n() {
        if (!this.f21284o.m24405j()) {
            return this.f21284o;
        }
        this.f21284o.m24409p();
        return this.f21284o;
    }

    /* JADX INFO: renamed from: s */
    public final AbstractC4745b5 m24373s() {
        AbstractC4745b5 abstractC4745b5Mo23525n = mo23525n();
        if (abstractC4745b5Mo23525n.m24404i()) {
            return abstractC4745b5Mo23525n;
        }
        throw new C4704W5(abstractC4745b5Mo23525n);
    }

    /* JADX INFO: renamed from: t */
    public final AbstractC4727Z4 m24374t(AbstractC4745b5 abstractC4745b5) {
        if (!this.f21283n.equals(abstractC4745b5)) {
            if (!this.f21284o.m24405j()) {
                m24370o();
            }
            m24366j(this.f21284o, abstractC4745b5);
        }
        return this;
    }

    /* JADX INFO: renamed from: u */
    public final AbstractC4727Z4 m24375u(byte[] bArr, int i8, int i9, C4644P4 c4644p4) throws C4826k5 {
        if (!this.f21284o.m24405j()) {
            m24370o();
        }
        try {
            C4591J5.m23727a().m23728b(this.f21284o.getClass()).mo23639g(this.f21284o, bArr, 0, i9, new C4924v4(c4644p4));
            return this;
        } catch (C4826k5 e9) {
            throw e9;
        } catch (IOException e10) {
            throw new RuntimeException("Reading from byte array should not throw IOException.", e10);
        } catch (IndexOutOfBoundsException unused) {
            throw new C4826k5("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }
}
