package p239a4;

import android.os.Bundle;
import p220Y3.C2954a;

/* JADX INFO: renamed from: a4.u */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3272u implements C2954a.d {

    /* JADX INFO: renamed from: b */
    public static final C3272u f13240b = m14667a().m14669a();

    /* JADX INFO: renamed from: a */
    private final String f13241a;

    /* JADX INFO: renamed from: a4.u$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a {

        /* JADX INFO: renamed from: a */
        private String f13242a;

        /* synthetic */ a(AbstractC3274w abstractC3274w) {
        }

        /* JADX INFO: renamed from: a */
        public C3272u m14669a() {
            return new C3272u(this.f13242a, null);
        }

        /* JADX INFO: renamed from: b */
        public a m14670b(String str) {
            this.f13242a = str;
            return this;
        }
    }

    /* synthetic */ C3272u(String str, AbstractC3275x abstractC3275x) {
        this.f13241a = str;
    }

    /* JADX INFO: renamed from: a */
    public static a m14667a() {
        return new a(null);
    }

    /* JADX INFO: renamed from: b */
    public final Bundle m14668b() {
        Bundle bundle = new Bundle();
        String str = this.f13241a;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C3272u) {
            return AbstractC3259m.m14630a(this.f13241a, ((C3272u) obj).f13241a);
        }
        return false;
    }

    public final int hashCode() {
        return AbstractC3259m.m14631b(this.f13241a);
    }
}
