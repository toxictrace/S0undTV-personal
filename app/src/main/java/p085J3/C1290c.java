package p085J3;

import android.content.Context;
import p166S3.InterfaceC2331a;

/* JADX INFO: renamed from: J3.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C1290c extends AbstractC1295h {

    /* JADX INFO: renamed from: a */
    private final Context f5132a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC2331a f5133b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC2331a f5134c;

    /* JADX INFO: renamed from: d */
    private final String f5135d;

    C1290c(Context context, InterfaceC2331a interfaceC2331a, InterfaceC2331a interfaceC2331a2, String str) {
        if (context == null) {
            throw new NullPointerException("Null applicationContext");
        }
        this.f5132a = context;
        if (interfaceC2331a == null) {
            throw new NullPointerException("Null wallClock");
        }
        this.f5133b = interfaceC2331a;
        if (interfaceC2331a2 == null) {
            throw new NullPointerException("Null monotonicClock");
        }
        this.f5134c = interfaceC2331a2;
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.f5135d = str;
    }

    @Override // p085J3.AbstractC1295h
    /* JADX INFO: renamed from: b */
    public Context mo5560b() {
        return this.f5132a;
    }

    @Override // p085J3.AbstractC1295h
    /* JADX INFO: renamed from: c */
    public String mo5561c() {
        return this.f5135d;
    }

    @Override // p085J3.AbstractC1295h
    /* JADX INFO: renamed from: d */
    public InterfaceC2331a mo5562d() {
        return this.f5134c;
    }

    @Override // p085J3.AbstractC1295h
    /* JADX INFO: renamed from: e */
    public InterfaceC2331a mo5563e() {
        return this.f5133b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1295h) {
            AbstractC1295h abstractC1295h = (AbstractC1295h) obj;
            if (this.f5132a.equals(abstractC1295h.mo5560b()) && this.f5133b.equals(abstractC1295h.mo5563e()) && this.f5134c.equals(abstractC1295h.mo5562d()) && this.f5135d.equals(abstractC1295h.mo5561c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.f5132a.hashCode() ^ 1000003) * 1000003) ^ this.f5133b.hashCode()) * 1000003) ^ this.f5134c.hashCode()) * 1000003) ^ this.f5135d.hashCode();
    }

    public String toString() {
        return "CreationContext{applicationContext=" + this.f5132a + ", wallClock=" + this.f5133b + ", monotonicClock=" + this.f5134c + ", backendName=" + this.f5135d + "}";
    }
}
