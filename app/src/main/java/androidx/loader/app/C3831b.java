package androidx.loader.app;

import android.support.v4.media.session.AbstractC3307b;
import androidx.lifecycle.AbstractC3795U;
import androidx.lifecycle.AbstractC3797W;
import androidx.lifecycle.C3796V;
import androidx.lifecycle.C3798X;
import androidx.lifecycle.InterfaceC3820q;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import p126O.AbstractC1764b;
import p361m7.InterfaceC6677b;
import p408s.C7177q;
import p445w0.AbstractC7657a;

/* JADX INFO: renamed from: androidx.loader.app.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C3831b extends AbstractC3830a {

    /* JADX INFO: renamed from: a */
    private final InterfaceC3820q f17342a;

    /* JADX INFO: renamed from: b */
    private final a f17343b;

    /* JADX INFO: renamed from: androidx.loader.app.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a extends AbstractC3795U {

        /* JADX INFO: renamed from: d */
        private static final C3796V.c f17344d = new C8098a();

        /* JADX INFO: renamed from: b */
        private C7177q f17345b = new C7177q();

        /* JADX INFO: renamed from: c */
        private boolean f17346c = false;

        /* JADX INFO: renamed from: androidx.loader.app.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        static class C8098a implements C3796V.c {
            C8098a() {
            }

            @Override // androidx.lifecycle.C3796V.c
            /* JADX INFO: renamed from: a */
            public AbstractC3795U mo17463a(Class cls) {
                return new a();
            }

            @Override // androidx.lifecycle.C3796V.c
            /* JADX INFO: renamed from: b */
            public /* synthetic */ AbstractC3795U mo17464b(Class cls, AbstractC7657a abstractC7657a) {
                return AbstractC3797W.m18973b(this, cls, abstractC7657a);
            }

            @Override // androidx.lifecycle.C3796V.c
            /* JADX INFO: renamed from: c */
            public /* synthetic */ AbstractC3795U mo17465c(InterfaceC6677b interfaceC6677b, AbstractC7657a abstractC7657a) {
                return AbstractC3797W.m18974c(this, interfaceC6677b, abstractC7657a);
            }
        }

        a() {
        }

        /* JADX INFO: renamed from: f */
        static a m19069f(C3798X c3798x) {
            return (a) new C3796V(c3798x, f17344d).m18960a(a.class);
        }

        @Override // androidx.lifecycle.AbstractC3795U
        /* JADX INFO: renamed from: d */
        protected void mo17451d() {
            super.mo17451d();
            if (this.f17345b.m33887j() <= 0) {
                this.f17345b.m33880b();
            } else {
                AbstractC3307b.m14783a(this.f17345b.m33888l(0));
                throw null;
            }
        }

        /* JADX INFO: renamed from: e */
        public void m19070e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            if (this.f17345b.m33887j() > 0) {
                printWriter.print(str);
                printWriter.println("Loaders:");
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append("    ");
                if (this.f17345b.m33887j() <= 0) {
                    return;
                }
                AbstractC3307b.m14783a(this.f17345b.m33888l(0));
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(this.f17345b.m33885h(0));
                printWriter.print(": ");
                throw null;
            }
        }

        /* JADX INFO: renamed from: g */
        void m19071g() {
            if (this.f17345b.m33887j() <= 0) {
                return;
            }
            AbstractC3307b.m14783a(this.f17345b.m33888l(0));
            throw null;
        }
    }

    C3831b(InterfaceC3820q interfaceC3820q, C3798X c3798x) {
        this.f17342a = interfaceC3820q;
        this.f17343b = a.m19069f(c3798x);
    }

    @Override // androidx.loader.app.AbstractC3830a
    /* JADX INFO: renamed from: a */
    public void mo19067a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.f17343b.m19070e(str, fileDescriptor, printWriter, strArr);
    }

    @Override // androidx.loader.app.AbstractC3830a
    /* JADX INFO: renamed from: c */
    public void mo19068c() {
        this.f17343b.m19071g();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        AbstractC1764b.m8429a(this.f17342a, sb);
        sb.append("}}");
        return sb.toString();
    }
}
