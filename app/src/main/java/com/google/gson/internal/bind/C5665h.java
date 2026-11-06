package com.google.gson.internal.bind;

import com.google.gson.AbstractC5685t;
import com.google.gson.C5653e;
import com.google.gson.C5679n;
import com.google.gson.EnumC5683r;
import com.google.gson.InterfaceC5684s;
import com.google.gson.InterfaceC5686u;
import com.google.gson.reflect.TypeToken;
import java.io.IOException;
import p132O5.C1803a;
import p132O5.C1805c;
import p132O5.EnumC1804b;

/* JADX INFO: renamed from: com.google.gson.internal.bind.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5665h extends AbstractC5685t {

    /* JADX INFO: renamed from: b */
    private static final InterfaceC5686u f24589b = m28217f(EnumC5683r.f24721o);

    /* JADX INFO: renamed from: a */
    private final InterfaceC5684s f24590a;

    /* JADX INFO: renamed from: com.google.gson.internal.bind.h$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements InterfaceC5686u {
        a() {
        }

        @Override // com.google.gson.InterfaceC5686u
        /* JADX INFO: renamed from: a */
        public AbstractC5685t mo7329a(C5653e c5653e, TypeToken typeToken) {
            if (typeToken.getRawType() == Number.class) {
                return C5665h.this;
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.h$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f24592a;

        static {
            int[] iArr = new int[EnumC1804b.values().length];
            f24592a = iArr;
            try {
                iArr[EnumC1804b.NULL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24592a[EnumC1804b.NUMBER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f24592a[EnumC1804b.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private C5665h(InterfaceC5684s interfaceC5684s) {
        this.f24590a = interfaceC5684s;
    }

    /* JADX INFO: renamed from: e */
    public static InterfaceC5686u m28216e(InterfaceC5684s interfaceC5684s) {
        return interfaceC5684s == EnumC5683r.f24721o ? f24589b : m28217f(interfaceC5684s);
    }

    /* JADX INFO: renamed from: f */
    private static InterfaceC5686u m28217f(InterfaceC5684s interfaceC5684s) {
        return new C5665h(interfaceC5684s).new a();
    }

    @Override // com.google.gson.AbstractC5685t
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public Number mo7334b(C1803a c1803a) throws IOException {
        EnumC1804b enumC1804bMo8611S0 = c1803a.mo8611S0();
        int i8 = b.f24592a[enumC1804bMo8611S0.ordinal()];
        if (i8 == 1) {
            c1803a.mo8609H0();
            return null;
        }
        if (i8 == 2 || i8 == 3) {
            return this.f24590a.mo28335b(c1803a);
        }
        throw new C5679n("Expecting number, got: " + enumC1804bMo8611S0 + "; at path " + c1803a.mo8620i());
    }

    @Override // com.google.gson.AbstractC5685t
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void mo7335d(C1805c c1805c, Number number) throws IOException {
        c1805c.mo8643L0(number);
    }
}
