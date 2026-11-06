package com.google.gson;

import com.google.gson.internal.bind.C5663f;
import java.io.IOException;
import p132O5.C1803a;
import p132O5.C1805c;
import p132O5.EnumC1804b;

/* JADX INFO: renamed from: com.google.gson.t */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5685t {

    /* JADX INFO: renamed from: com.google.gson.t$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends AbstractC5685t {
        a() {
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: b */
        public Object mo7334b(C1803a c1803a) throws IOException {
            if (c1803a.mo8611S0() != EnumC1804b.NULL) {
                return AbstractC5685t.this.mo7334b(c1803a);
            }
            c1803a.mo8609H0();
            return null;
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: d */
        public void mo7335d(C1805c c1805c, Object obj) throws IOException {
            if (obj == null) {
                c1805c.mo8647Y();
            } else {
                AbstractC5685t.this.mo7335d(c1805c, obj);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC5685t m28339a() {
        return new a();
    }

    /* JADX INFO: renamed from: b */
    public abstract Object mo7334b(C1803a c1803a);

    /* JADX INFO: renamed from: c */
    public final AbstractC5655g m28340c(Object obj) {
        try {
            C5663f c5663f = new C5663f();
            mo7335d(c5663f, obj);
            return c5663f.m28211W0();
        } catch (IOException e9) {
            throw new C5656h(e9);
        }
    }

    /* JADX INFO: renamed from: d */
    public abstract void mo7335d(C1805c c1805c, Object obj);
}
