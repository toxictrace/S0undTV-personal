package p252b5;

import java.io.File;
import p283e5.AbstractC5992F;

/* JADX INFO: renamed from: b5.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4284c extends AbstractC4258D {

    /* JADX INFO: renamed from: a */
    private final AbstractC5992F f20024a;

    /* JADX INFO: renamed from: b */
    private final String f20025b;

    /* JADX INFO: renamed from: c */
    private final File f20026c;

    C4284c(AbstractC5992F abstractC5992F, String str, File file) {
        if (abstractC5992F == null) {
            throw new NullPointerException("Null report");
        }
        this.f20024a = abstractC5992F;
        if (str == null) {
            throw new NullPointerException("Null sessionId");
        }
        this.f20025b = str;
        if (file == null) {
            throw new NullPointerException("Null reportFile");
        }
        this.f20026c = file;
    }

    @Override // p252b5.AbstractC4258D
    /* JADX INFO: renamed from: b */
    public AbstractC5992F mo22396b() {
        return this.f20024a;
    }

    @Override // p252b5.AbstractC4258D
    /* JADX INFO: renamed from: c */
    public File mo22397c() {
        return this.f20026c;
    }

    @Override // p252b5.AbstractC4258D
    /* JADX INFO: renamed from: d */
    public String mo22398d() {
        return this.f20025b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC4258D) {
            AbstractC4258D abstractC4258D = (AbstractC4258D) obj;
            if (this.f20024a.equals(abstractC4258D.mo22396b()) && this.f20025b.equals(abstractC4258D.mo22398d()) && this.f20026c.equals(abstractC4258D.mo22397c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f20024a.hashCode() ^ 1000003) * 1000003) ^ this.f20025b.hashCode()) * 1000003) ^ this.f20026c.hashCode();
    }

    public String toString() {
        return "CrashlyticsReportWithSessionId{report=" + this.f20024a + ", sessionId=" + this.f20025b + ", reportFile=" + this.f20026c + "}";
    }
}
