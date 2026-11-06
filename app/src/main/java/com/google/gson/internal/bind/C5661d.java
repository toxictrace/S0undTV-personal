package com.google.gson.internal.bind;

import com.google.gson.AbstractC5685t;
import com.google.gson.C5653e;
import com.google.gson.InterfaceC5686u;
import com.google.gson.reflect.TypeToken;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import p096K5.InterfaceC1456b;
import p105L5.C1552c;

/* JADX INFO: renamed from: com.google.gson.internal.bind.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5661d implements InterfaceC5686u {

    /* JADX INFO: renamed from: p */
    private static final InterfaceC5686u f24567p;

    /* JADX INFO: renamed from: q */
    private static final InterfaceC5686u f24568q;

    /* JADX INFO: renamed from: n */
    private final C1552c f24569n;

    /* JADX INFO: renamed from: o */
    private final ConcurrentMap f24570o = new ConcurrentHashMap();

    /* JADX INFO: renamed from: com.google.gson.internal.bind.d$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class b implements InterfaceC5686u {
        private b() {
        }

        @Override // com.google.gson.InterfaceC5686u
        /* JADX INFO: renamed from: a */
        public AbstractC5685t mo7329a(C5653e c5653e, TypeToken typeToken) {
            throw new AssertionError("Factory should not be used");
        }
    }

    static {
        f24567p = new b();
        f24568q = new b();
    }

    public C5661d(C1552c c1552c) {
        this.f24569n = c1552c;
    }

    /* JADX INFO: renamed from: b */
    private static Object m28195b(C1552c c1552c, Class cls) {
        return c1552c.m7323b(TypeToken.get(cls)).mo7324a();
    }

    /* JADX INFO: renamed from: c */
    private static InterfaceC1456b m28196c(Class cls) {
        return (InterfaceC1456b) cls.getAnnotation(InterfaceC1456b.class);
    }

    /* JADX INFO: renamed from: f */
    private InterfaceC5686u m28197f(Class cls, InterfaceC5686u interfaceC5686u) {
        InterfaceC5686u interfaceC5686u2 = (InterfaceC5686u) this.f24570o.putIfAbsent(cls, interfaceC5686u);
        return interfaceC5686u2 != null ? interfaceC5686u2 : interfaceC5686u;
    }

    @Override // com.google.gson.InterfaceC5686u
    /* JADX INFO: renamed from: a */
    public AbstractC5685t mo7329a(C5653e c5653e, TypeToken typeToken) {
        InterfaceC1456b interfaceC1456bM28196c = m28196c(typeToken.getRawType());
        if (interfaceC1456bM28196c == null) {
            return null;
        }
        return m28198d(this.f24569n, c5653e, typeToken, interfaceC1456bM28196c, true);
    }

    /* JADX INFO: renamed from: d */
    AbstractC5685t m28198d(C1552c c1552c, C5653e c5653e, TypeToken typeToken, InterfaceC1456b interfaceC1456b, boolean z8) {
        AbstractC5685t abstractC5685tMo7329a;
        Object objM28195b = m28195b(c1552c, interfaceC1456b.value());
        boolean zNullSafe = interfaceC1456b.nullSafe();
        if (objM28195b instanceof AbstractC5685t) {
            abstractC5685tMo7329a = (AbstractC5685t) objM28195b;
        } else {
            if (!(objM28195b instanceof InterfaceC5686u)) {
                throw new IllegalArgumentException("Invalid attempt to bind an instance of " + objM28195b.getClass().getName() + " as a @JsonAdapter for " + typeToken.toString() + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
            }
            InterfaceC5686u interfaceC5686uM28197f = (InterfaceC5686u) objM28195b;
            if (z8) {
                interfaceC5686uM28197f = m28197f(typeToken.getRawType(), interfaceC5686uM28197f);
            }
            abstractC5685tMo7329a = interfaceC5686uM28197f.mo7329a(c5653e, typeToken);
        }
        return (abstractC5685tMo7329a == null || !zNullSafe) ? abstractC5685tMo7329a : abstractC5685tMo7329a.m28339a();
    }

    /* JADX INFO: renamed from: e */
    public boolean m28199e(TypeToken typeToken, InterfaceC5686u interfaceC5686u) {
        Objects.requireNonNull(typeToken);
        Objects.requireNonNull(interfaceC5686u);
        if (interfaceC5686u == f24567p) {
            return true;
        }
        Class rawType = typeToken.getRawType();
        InterfaceC5686u interfaceC5686u2 = (InterfaceC5686u) this.f24570o.get(rawType);
        if (interfaceC5686u2 != null) {
            return interfaceC5686u2 == interfaceC5686u;
        }
        InterfaceC1456b interfaceC1456bM28196c = m28196c(rawType);
        if (interfaceC1456bM28196c == null) {
            return false;
        }
        Class clsValue = interfaceC1456bM28196c.value();
        return InterfaceC5686u.class.isAssignableFrom(clsValue) && m28197f(rawType, (InterfaceC5686u) m28195b(this.f24569n, clsValue)) == interfaceC5686u;
    }
}
