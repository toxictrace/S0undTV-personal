package com.google.gson.internal.sql;

import com.google.gson.AbstractC5685t;
import com.google.gson.C5653e;
import com.google.gson.InterfaceC5686u;
import com.google.gson.reflect.TypeToken;
import java.sql.Timestamp;
import java.util.Date;
import p132O5.C1803a;
import p132O5.C1805c;

/* JADX INFO: renamed from: com.google.gson.internal.sql.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C5673c extends AbstractC5685t {

    /* JADX INFO: renamed from: b */
    static final InterfaceC5686u f24698b = new a();

    /* JADX INFO: renamed from: a */
    private final AbstractC5685t f24699a;

    /* JADX INFO: renamed from: com.google.gson.internal.sql.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements InterfaceC5686u {
        a() {
        }

        @Override // com.google.gson.InterfaceC5686u
        /* JADX INFO: renamed from: a */
        public AbstractC5685t mo7329a(C5653e c5653e, TypeToken typeToken) {
            a aVar = null;
            if (typeToken.getRawType() == Timestamp.class) {
                return new C5673c(c5653e.m28157o(Date.class), aVar);
            }
            return null;
        }
    }

    /* synthetic */ C5673c(AbstractC5685t abstractC5685t, a aVar) {
        this(abstractC5685t);
    }

    @Override // com.google.gson.AbstractC5685t
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Timestamp mo7334b(C1803a c1803a) {
        Date date = (Date) this.f24699a.mo7334b(c1803a);
        if (date != null) {
            return new Timestamp(date.getTime());
        }
        return null;
    }

    @Override // com.google.gson.AbstractC5685t
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void mo7335d(C1805c c1805c, Timestamp timestamp) {
        this.f24699a.mo7335d(c1805c, timestamp);
    }

    private C5673c(AbstractC5685t abstractC5685t) {
        this.f24699a = abstractC5685t;
    }
}
