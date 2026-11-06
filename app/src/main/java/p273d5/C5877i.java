package p273d5;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.Locale;
import p221Y4.C2969g;
import p252b5.AbstractC4295j;

/* JADX INFO: renamed from: d5.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C5877i implements InterfaceC5872d {

    /* JADX INFO: renamed from: d */
    private static final Charset f26336d = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a */
    private final File f26337a;

    /* JADX INFO: renamed from: b */
    private final int f26338b;

    /* JADX INFO: renamed from: c */
    private C5876h f26339c;

    /* JADX INFO: renamed from: d5.i$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements C5876h.d {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ byte[] f26340a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int[] f26341b;

        a(byte[] bArr, int[] iArr) {
            this.f26340a = bArr;
            this.f26341b = iArr;
        }

        @Override // p273d5.C5876h.d
        /* JADX INFO: renamed from: a */
        public void mo29509a(InputStream inputStream, int i8) throws IOException {
            try {
                inputStream.read(this.f26340a, this.f26341b[0], i8);
                int[] iArr = this.f26341b;
                iArr[0] = iArr[0] + i8;
            } finally {
                inputStream.close();
            }
        }
    }

    /* JADX INFO: renamed from: d5.i$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class b {

        /* JADX INFO: renamed from: a */
        public final byte[] f26343a;

        /* JADX INFO: renamed from: b */
        public final int f26344b;

        b(byte[] bArr, int i8) {
            this.f26343a = bArr;
            this.f26344b = i8;
        }
    }

    C5877i(File file, int i8) {
        this.f26337a = file;
        this.f26338b = i8;
    }

    /* JADX INFO: renamed from: f */
    private void m29510f(long j8, String str) {
        if (this.f26339c == null) {
            return;
        }
        if (str == null) {
            str = "null";
        }
        try {
            int i8 = this.f26338b / 4;
            if (str.length() > i8) {
                str = "..." + str.substring(str.length() - i8);
            }
            this.f26339c.m29505m(String.format(Locale.US, "%d %s%n", Long.valueOf(j8), str.replaceAll("\r", " ").replaceAll("\n", " ")).getBytes(f26336d));
            while (!this.f26339c.m29504V() && this.f26339c.m29502F0() > this.f26338b) {
                this.f26339c.m29507n0();
            }
        } catch (IOException e9) {
            C2969g.m13753f().m13757e("There was a problem writing to the Crashlytics log.", e9);
        }
    }

    /* JADX INFO: renamed from: g */
    private b m29511g() {
        if (!this.f26337a.exists()) {
            return null;
        }
        m29512h();
        C5876h c5876h = this.f26339c;
        if (c5876h == null) {
            return null;
        }
        int[] iArr = {0};
        byte[] bArr = new byte[c5876h.m29502F0()];
        try {
            this.f26339c.m29503J(new a(bArr, iArr));
        } catch (IOException e9) {
            C2969g.m13753f().m13757e("A problem occurred while reading the Crashlytics log file.", e9);
        }
        return new b(bArr, iArr[0]);
    }

    /* JADX INFO: renamed from: h */
    private void m29512h() {
        if (this.f26339c == null) {
            try {
                this.f26339c = new C5876h(this.f26337a);
            } catch (IOException e9) {
                C2969g.m13753f().m13757e("Could not open log file: " + this.f26337a, e9);
            }
        }
    }

    @Override // p273d5.InterfaceC5872d
    /* JADX INFO: renamed from: a */
    public void mo29446a() {
        AbstractC4295j.m22515f(this.f26339c, "There was a problem closing the Crashlytics log file.");
        this.f26339c = null;
    }

    @Override // p273d5.InterfaceC5872d
    /* JADX INFO: renamed from: b */
    public String mo29447b() {
        byte[] bArrMo29448c = mo29448c();
        if (bArrMo29448c != null) {
            return new String(bArrMo29448c, f26336d);
        }
        return null;
    }

    @Override // p273d5.InterfaceC5872d
    /* JADX INFO: renamed from: c */
    public byte[] mo29448c() {
        b bVarM29511g = m29511g();
        if (bVarM29511g == null) {
            return null;
        }
        int i8 = bVarM29511g.f26344b;
        byte[] bArr = new byte[i8];
        System.arraycopy(bVarM29511g.f26343a, 0, bArr, 0, i8);
        return bArr;
    }

    @Override // p273d5.InterfaceC5872d
    /* JADX INFO: renamed from: d */
    public void mo29449d() {
        mo29446a();
        this.f26337a.delete();
    }

    @Override // p273d5.InterfaceC5872d
    /* JADX INFO: renamed from: e */
    public void mo29450e(long j8, String str) {
        m29512h();
        m29510f(j8, str);
    }
}
