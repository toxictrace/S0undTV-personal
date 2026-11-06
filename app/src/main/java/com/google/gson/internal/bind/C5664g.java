package com.google.gson.internal.bind;

import com.google.gson.AbstractC5655g;
import com.google.gson.AbstractC5685t;
import com.google.gson.C5653e;
import com.google.gson.C5678m;
import com.google.gson.C5679n;
import com.google.gson.InterfaceC5686u;
import com.google.gson.reflect.TypeToken;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;
import p105L5.AbstractC1551b;
import p105L5.AbstractC1555f;
import p105L5.AbstractC1563n;
import p105L5.C1552c;
import p105L5.InterfaceC1559j;
import p132O5.C1803a;
import p132O5.C1805c;
import p132O5.EnumC1804b;

/* JADX INFO: renamed from: com.google.gson.internal.bind.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5664g implements InterfaceC5686u {

    /* JADX INFO: renamed from: n */
    private final C1552c f24583n;

    /* JADX INFO: renamed from: o */
    final boolean f24584o;

    /* JADX INFO: renamed from: com.google.gson.internal.bind.g$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private final class a extends AbstractC5685t {

        /* JADX INFO: renamed from: a */
        private final AbstractC5685t f24585a;

        /* JADX INFO: renamed from: b */
        private final AbstractC5685t f24586b;

        /* JADX INFO: renamed from: c */
        private final InterfaceC1559j f24587c;

        public a(C5653e c5653e, Type type, AbstractC5685t abstractC5685t, Type type2, AbstractC5685t abstractC5685t2, InterfaceC1559j interfaceC1559j) {
            this.f24585a = new C5669l(c5653e, abstractC5685t, type);
            this.f24586b = new C5669l(c5653e, abstractC5685t2, type2);
            this.f24587c = interfaceC1559j;
        }

        /* JADX INFO: renamed from: e */
        private String m28213e(AbstractC5655g abstractC5655g) {
            if (!abstractC5655g.m28188x()) {
                if (abstractC5655g.m28186v()) {
                    return "null";
                }
                throw new AssertionError();
            }
            C5678m c5678mM28184n = abstractC5655g.m28184n();
            if (c5678mM28184n.m28331D()) {
                return String.valueOf(c5678mM28184n.m28329A());
            }
            if (c5678mM28184n.m28330B()) {
                return Boolean.toString(c5678mM28184n.mo28174b());
            }
            if (c5678mM28184n.m28332E()) {
                return c5678mM28184n.mo28179r();
            }
            throw new AssertionError();
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Map mo7334b(C1803a c1803a) throws IOException {
            EnumC1804b enumC1804bMo8611S0 = c1803a.mo8611S0();
            if (enumC1804bMo8611S0 == EnumC1804b.NULL) {
                c1803a.mo8609H0();
                return null;
            }
            Map map = (Map) this.f24587c.mo7324a();
            if (enumC1804bMo8611S0 != EnumC1804b.BEGIN_ARRAY) {
                c1803a.mo8617c();
                while (c1803a.mo8614Y()) {
                    AbstractC1555f.f6748a.mo7341a(c1803a);
                    Object objMo7334b = this.f24585a.mo7334b(c1803a);
                    if (map.put(objMo7334b, this.f24586b.mo7334b(c1803a)) != null) {
                        throw new C5679n("duplicate key: " + objMo7334b);
                    }
                }
                c1803a.mo8626v();
                return map;
            }
            c1803a.mo8616b();
            while (c1803a.mo8614Y()) {
                c1803a.mo8616b();
                Object objMo7334b2 = this.f24585a.mo7334b(c1803a);
                if (map.put(objMo7334b2, this.f24586b.mo7334b(c1803a)) != null) {
                    throw new C5679n("duplicate key: " + objMo7334b2);
                }
                c1803a.mo8625r();
            }
            c1803a.mo8625r();
            return map;
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public void mo7335d(C1805c c1805c, Map map) throws IOException {
            if (map == null) {
                c1805c.mo8647Y();
                return;
            }
            if (!C5664g.this.f24584o) {
                c1805c.mo8649k();
                for (Map.Entry entry : map.entrySet()) {
                    c1805c.mo8646V(String.valueOf(entry.getKey()));
                    this.f24586b.mo7335d(c1805c, entry.getValue());
                }
                c1805c.mo8652r();
                return;
            }
            ArrayList arrayList = new ArrayList(map.size());
            ArrayList arrayList2 = new ArrayList(map.size());
            int i8 = 0;
            boolean z8 = false;
            for (Map.Entry entry2 : map.entrySet()) {
                AbstractC5655g abstractC5655gM28340c = this.f24585a.m28340c(entry2.getKey());
                arrayList.add(abstractC5655gM28340c);
                arrayList2.add(entry2.getValue());
                z8 |= abstractC5655gM28340c.m28185u() || abstractC5655gM28340c.m28187w();
            }
            if (!z8) {
                c1805c.mo8649k();
                int size = arrayList.size();
                while (i8 < size) {
                    c1805c.mo8646V(m28213e((AbstractC5655g) arrayList.get(i8)));
                    this.f24586b.mo7335d(c1805c, arrayList2.get(i8));
                    i8++;
                }
                c1805c.mo8652r();
                return;
            }
            c1805c.mo8648c();
            int size2 = arrayList.size();
            while (i8 < size2) {
                c1805c.mo8648c();
                AbstractC1563n.m7370b((AbstractC5655g) arrayList.get(i8), c1805c);
                this.f24586b.mo7335d(c1805c, arrayList2.get(i8));
                c1805c.mo8650n();
                i8++;
            }
            c1805c.mo8650n();
        }
    }

    public C5664g(C1552c c1552c, boolean z8) {
        this.f24583n = c1552c;
        this.f24584o = z8;
    }

    /* JADX INFO: renamed from: b */
    private AbstractC5685t m28212b(C5653e c5653e, Type type) {
        return (type == Boolean.TYPE || type == Boolean.class) ? AbstractC5670m.f24655f : c5653e.m28156n(TypeToken.get(type));
    }

    @Override // com.google.gson.InterfaceC5686u
    /* JADX INFO: renamed from: a */
    public AbstractC5685t mo7329a(C5653e c5653e, TypeToken typeToken) {
        Type type = typeToken.getType();
        Class rawType = typeToken.getRawType();
        if (!Map.class.isAssignableFrom(rawType)) {
            return null;
        }
        Type[] typeArrM7305j = AbstractC1551b.m7305j(type, rawType);
        return new a(c5653e, typeArrM7305j[0], m28212b(c5653e, typeArrM7305j[0]), typeArrM7305j[1], c5653e.m28156n(TypeToken.get(typeArrM7305j[1])), this.f24583n.m7323b(typeToken));
    }
}
