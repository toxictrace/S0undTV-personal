package com.google.gson.internal.bind;

import com.google.gson.AbstractC5685t;
import com.google.gson.C5653e;
import com.google.gson.InterfaceC5686u;
import com.google.gson.reflect.TypeToken;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;
import p105L5.AbstractC1551b;
import p105L5.C1552c;
import p105L5.InterfaceC1559j;
import p132O5.C1803a;
import p132O5.C1805c;
import p132O5.EnumC1804b;

/* JADX INFO: renamed from: com.google.gson.internal.bind.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5659b implements InterfaceC5686u {

    /* JADX INFO: renamed from: n */
    private final C1552c f24559n;

    /* JADX INFO: renamed from: com.google.gson.internal.bind.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a extends AbstractC5685t {

        /* JADX INFO: renamed from: a */
        private final AbstractC5685t f24560a;

        /* JADX INFO: renamed from: b */
        private final InterfaceC1559j f24561b;

        public a(C5653e c5653e, Type type, AbstractC5685t abstractC5685t, InterfaceC1559j interfaceC1559j) {
            this.f24560a = new C5669l(c5653e, abstractC5685t, type);
            this.f24561b = interfaceC1559j;
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Collection mo7334b(C1803a c1803a) throws IOException {
            if (c1803a.mo8611S0() == EnumC1804b.NULL) {
                c1803a.mo8609H0();
                return null;
            }
            Collection collection = (Collection) this.f24561b.mo7324a();
            c1803a.mo8616b();
            while (c1803a.mo8614Y()) {
                collection.add(this.f24560a.mo7334b(c1803a));
            }
            c1803a.mo8625r();
            return collection;
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo7335d(C1805c c1805c, Collection collection) throws IOException {
            if (collection == null) {
                c1805c.mo8647Y();
                return;
            }
            c1805c.mo8648c();
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                this.f24560a.mo7335d(c1805c, it.next());
            }
            c1805c.mo8650n();
        }
    }

    public C5659b(C1552c c1552c) {
        this.f24559n = c1552c;
    }

    @Override // com.google.gson.InterfaceC5686u
    /* JADX INFO: renamed from: a */
    public AbstractC5685t mo7329a(C5653e c5653e, TypeToken typeToken) {
        Type type = typeToken.getType();
        Class rawType = typeToken.getRawType();
        if (!Collection.class.isAssignableFrom(rawType)) {
            return null;
        }
        Type typeM7303h = AbstractC1551b.m7303h(type, rawType);
        return new a(c5653e, typeM7303h, c5653e.m28156n(TypeToken.get(typeM7303h)), this.f24559n.m7323b(typeToken));
    }
}
