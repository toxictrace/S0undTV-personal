package p204W5;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import p141P5.C1981h;

/* JADX INFO: renamed from: W5.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2706j {

    /* JADX INFO: renamed from: a */
    private StringBuilder f11386a;

    /* JADX INFO: renamed from: b */
    private StringBuilder f11387b;

    /* JADX INFO: renamed from: c */
    private Charset f11388c;

    public C2706j() {
        this.f11388c = StandardCharsets.ISO_8859_1;
        this.f11386a = new StringBuilder();
    }

    /* JADX INFO: renamed from: g */
    private void m12753g() {
        Charset charset = this.f11388c;
        Charset charset2 = StandardCharsets.ISO_8859_1;
        if (charset.equals(charset2)) {
            if (this.f11386a.length() > 0) {
                StringBuilder sb = this.f11387b;
                if (sb == null) {
                    this.f11387b = this.f11386a;
                    this.f11386a = new StringBuilder();
                    return;
                } else {
                    sb.append((CharSequence) this.f11386a);
                    this.f11386a = new StringBuilder();
                    return;
                }
            }
            return;
        }
        if (this.f11386a.length() > 0) {
            byte[] bytes = this.f11386a.toString().getBytes(charset2);
            this.f11386a = new StringBuilder();
            StringBuilder sb2 = this.f11387b;
            if (sb2 == null) {
                this.f11387b = new StringBuilder(new String(bytes, this.f11388c));
            } else {
                sb2.append(new String(bytes, this.f11388c));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m12754a(byte b9) {
        this.f11386a.append((char) (b9 & 255));
    }

    /* JADX INFO: renamed from: b */
    public void m12755b(char c9) {
        this.f11386a.append((char) (c9 & 255));
    }

    /* JADX INFO: renamed from: c */
    public void m12756c(int i8) {
        m12757d(String.valueOf(i8));
    }

    /* JADX INFO: renamed from: d */
    public void m12757d(String str) {
        this.f11386a.append(str);
    }

    /* JADX INFO: renamed from: e */
    public void m12758e(StringBuilder sb) {
        m12753g();
        this.f11387b.append((CharSequence) sb);
    }

    /* JADX INFO: renamed from: f */
    public void m12759f(int i8) throws C1981h {
        m12753g();
        EnumC2700d enumC2700dM12721j = EnumC2700d.m12721j(i8);
        if (enumC2700dM12721j == null) {
            throw C1981h.m9421a();
        }
        this.f11388c = enumC2700dM12721j.m12722k();
    }

    /* JADX INFO: renamed from: h */
    public boolean m12760h() {
        if (this.f11386a.length() != 0) {
            return false;
        }
        StringBuilder sb = this.f11387b;
        return sb == null || sb.length() == 0;
    }

    /* JADX INFO: renamed from: i */
    public int m12761i() {
        return toString().length();
    }

    public String toString() {
        m12753g();
        StringBuilder sb = this.f11387b;
        return sb == null ? "" : sb.toString();
    }

    public C2706j(int i8) {
        this.f11388c = StandardCharsets.ISO_8859_1;
        this.f11386a = new StringBuilder(i8);
    }
}
