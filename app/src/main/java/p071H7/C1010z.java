package p071H7;

import p160R6.C2272d;
import p305g7.AbstractC6232n;
import p379o7.AbstractC6817n;

/* JADX INFO: renamed from: H7.z */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C1010z extends AbstractC0985a {

    /* JADX INFO: renamed from: e */
    private final String f3965e;

    public C1010z(String str) {
        AbstractC6232n.m31003e(str, "source");
        this.f3965e = str;
    }

    @Override // p071H7.AbstractC0985a
    /* JADX INFO: renamed from: E */
    public int mo4287E(int i8) {
        if (i8 < mo4284A().length()) {
            return i8;
        }
        return -1;
    }

    @Override // p071H7.AbstractC0985a
    /* JADX INFO: renamed from: G */
    public int mo4260G() {
        char cCharAt;
        int i8 = this.f3916a;
        if (i8 == -1) {
            return i8;
        }
        String strMo4284A = mo4284A();
        while (i8 < strMo4284A.length() && ((cCharAt = strMo4284A.charAt(i8)) == ' ' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t')) {
            i8++;
        }
        this.f3916a = i8;
        return i8;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p071H7.AbstractC0985a
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public String mo4284A() {
        return this.f3965e;
    }

    @Override // p071H7.AbstractC0985a
    /* JADX INFO: renamed from: e */
    public boolean mo4261e() {
        int i8 = this.f3916a;
        if (i8 == -1) {
            return false;
        }
        String strMo4284A = mo4284A();
        while (i8 < strMo4284A.length()) {
            char cCharAt = strMo4284A.charAt(i8);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.f3916a = i8;
                return m4285B(cCharAt);
            }
            i8++;
        }
        this.f3916a = i8;
        return false;
    }

    @Override // p071H7.AbstractC0985a
    /* JADX INFO: renamed from: i */
    public String mo4295i() {
        mo4263k('\"');
        int i8 = this.f3916a;
        int iE0 = AbstractC6817n.m32539e0(mo4284A(), '\"', i8, false, 4, null);
        if (iE0 == -1) {
            m4299p();
            m4304w((byte) 1, false);
            throw new C2272d();
        }
        for (int i9 = i8; i9 < iE0; i9++) {
            if (mo4284A().charAt(i9) == '\\') {
                return m4298o(mo4284A(), this.f3916a, i9);
            }
        }
        this.f3916a = iE0 + 1;
        String strSubstring = mo4284A().substring(i8, iE0);
        AbstractC6232n.m31002d(strSubstring, "substring(...)");
        return strSubstring;
    }

    @Override // p071H7.AbstractC0985a
    /* JADX INFO: renamed from: j */
    public byte mo4262j() {
        String strMo4284A = mo4284A();
        int i8 = this.f3916a;
        while (i8 != -1 && i8 < strMo4284A.length()) {
            int i9 = i8 + 1;
            char cCharAt = strMo4284A.charAt(i8);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.f3916a = i9;
                return AbstractC0986b.m4306a(cCharAt);
            }
            i8 = i9;
        }
        this.f3916a = strMo4284A.length();
        return (byte) 10;
    }

    @Override // p071H7.AbstractC0985a
    /* JADX INFO: renamed from: k */
    public void mo4263k(char c9) {
        if (this.f3916a == -1) {
            m4292M(c9);
        }
        String strMo4284A = mo4284A();
        int i8 = this.f3916a;
        while (i8 < strMo4284A.length()) {
            int i9 = i8 + 1;
            char cCharAt = strMo4284A.charAt(i8);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.f3916a = i9;
                if (cCharAt == c9) {
                    return;
                } else {
                    m4292M(c9);
                }
            }
            i8 = i9;
        }
        this.f3916a = -1;
        m4292M(c9);
    }
}
