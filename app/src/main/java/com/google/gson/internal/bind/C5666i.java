package com.google.gson.internal.bind;

import com.google.gson.AbstractC5685t;
import com.google.gson.C5653e;
import com.google.gson.EnumC5683r;
import com.google.gson.InterfaceC5684s;
import com.google.gson.InterfaceC5686u;
import com.google.gson.reflect.TypeToken;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p105L5.C1557h;
import p132O5.C1803a;
import p132O5.C1805c;
import p132O5.EnumC1804b;

/* JADX INFO: renamed from: com.google.gson.internal.bind.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5666i extends AbstractC5685t {

    /* JADX INFO: renamed from: c */
    private static final InterfaceC5686u f24593c = m28221f(EnumC5683r.f24720n);

    /* JADX INFO: renamed from: a */
    private final C5653e f24594a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC5684s f24595b;

    /* JADX INFO: renamed from: com.google.gson.internal.bind.i$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements InterfaceC5686u {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ InterfaceC5684s f24596n;

        a(InterfaceC5684s interfaceC5684s) {
            this.f24596n = interfaceC5684s;
        }

        @Override // com.google.gson.InterfaceC5686u
        /* JADX INFO: renamed from: a */
        public AbstractC5685t mo7329a(C5653e c5653e, TypeToken typeToken) {
            a aVar = null;
            if (typeToken.getRawType() == Object.class) {
                return new C5666i(c5653e, this.f24596n, aVar);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.i$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f24597a;

        static {
            int[] iArr = new int[EnumC1804b.values().length];
            f24597a = iArr;
            try {
                iArr[EnumC1804b.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24597a[EnumC1804b.BEGIN_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f24597a[EnumC1804b.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f24597a[EnumC1804b.NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f24597a[EnumC1804b.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f24597a[EnumC1804b.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* synthetic */ C5666i(C5653e c5653e, InterfaceC5684s interfaceC5684s, a aVar) {
        this(c5653e, interfaceC5684s);
    }

    /* JADX INFO: renamed from: e */
    public static InterfaceC5686u m28220e(InterfaceC5684s interfaceC5684s) {
        return interfaceC5684s == EnumC5683r.f24720n ? f24593c : m28221f(interfaceC5684s);
    }

    /* JADX INFO: renamed from: f */
    private static InterfaceC5686u m28221f(InterfaceC5684s interfaceC5684s) {
        return new a(interfaceC5684s);
    }

    /* JADX INFO: renamed from: g */
    private Object m28222g(C1803a c1803a, EnumC1804b enumC1804b) throws IOException {
        int i8 = b.f24597a[enumC1804b.ordinal()];
        if (i8 == 3) {
            return c1803a.mo8610M0();
        }
        if (i8 == 4) {
            return this.f24595b.mo28335b(c1803a);
        }
        if (i8 == 5) {
            return Boolean.valueOf(c1803a.mo8621k0());
        }
        if (i8 == 6) {
            c1803a.mo8609H0();
            return null;
        }
        throw new IllegalStateException("Unexpected token: " + enumC1804b);
    }

    /* JADX INFO: renamed from: h */
    private Object m28223h(C1803a c1803a, EnumC1804b enumC1804b) throws IOException {
        int i8 = b.f24597a[enumC1804b.ordinal()];
        if (i8 == 1) {
            c1803a.mo8616b();
            return new ArrayList();
        }
        if (i8 != 2) {
            return null;
        }
        c1803a.mo8617c();
        return new C1557h();
    }

    @Override // com.google.gson.AbstractC5685t
    /* JADX INFO: renamed from: b */
    public Object mo7334b(C1803a c1803a) throws IOException {
        EnumC1804b enumC1804bMo8611S0 = c1803a.mo8611S0();
        Object objM28223h = m28223h(c1803a, enumC1804bMo8611S0);
        if (objM28223h == null) {
            return m28222g(c1803a, enumC1804bMo8611S0);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (c1803a.mo8614Y()) {
                String strMo8608D0 = objM28223h instanceof Map ? c1803a.mo8608D0() : null;
                EnumC1804b enumC1804bMo8611S1 = c1803a.mo8611S0();
                Object objM28223h2 = m28223h(c1803a, enumC1804bMo8611S1);
                boolean z8 = objM28223h2 != null;
                if (objM28223h2 == null) {
                    objM28223h2 = m28222g(c1803a, enumC1804bMo8611S1);
                }
                if (objM28223h instanceof List) {
                    ((List) objM28223h).add(objM28223h2);
                } else {
                    ((Map) objM28223h).put(strMo8608D0, objM28223h2);
                }
                if (z8) {
                    arrayDeque.addLast(objM28223h);
                    objM28223h = objM28223h2;
                }
            } else {
                if (objM28223h instanceof List) {
                    c1803a.mo8625r();
                } else {
                    c1803a.mo8626v();
                }
                if (arrayDeque.isEmpty()) {
                    return objM28223h;
                }
                objM28223h = arrayDeque.removeLast();
            }
        }
    }

    @Override // com.google.gson.AbstractC5685t
    /* JADX INFO: renamed from: d */
    public void mo7335d(C1805c c1805c, Object obj) throws IOException {
        if (obj == null) {
            c1805c.mo8647Y();
            return;
        }
        AbstractC5685t abstractC5685tM28157o = this.f24594a.m28157o(obj.getClass());
        if (!(abstractC5685tM28157o instanceof C5666i)) {
            abstractC5685tM28157o.mo7335d(c1805c, obj);
        } else {
            c1805c.mo8649k();
            c1805c.mo8652r();
        }
    }

    private C5666i(C5653e c5653e, InterfaceC5684s interfaceC5684s) {
        this.f24594a = c5653e;
        this.f24595b = interfaceC5684s;
    }
}
