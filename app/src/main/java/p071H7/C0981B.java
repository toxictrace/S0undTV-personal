package p071H7;

import p160R6.C2272d;
import p305g7.AbstractC6232n;
import p379o7.AbstractC6817n;

/* JADX INFO: renamed from: H7.B */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0981B extends C1010z {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0981B(String str) {
        super(str);
        AbstractC6232n.m31003e(str, "source");
    }

    @Override // p071H7.AbstractC0985a
    /* JADX INFO: renamed from: C */
    public byte mo4259C() {
        String strMo4284A = mo4284A();
        int iMo4260G = mo4260G();
        if (iMo4260G >= strMo4284A.length() || iMo4260G == -1) {
            return (byte) 10;
        }
        this.f3916a = iMo4260G;
        return AbstractC0986b.m4306a(strMo4284A.charAt(iMo4260G));
    }

    @Override // p071H7.C1010z, p071H7.AbstractC0985a
    /* JADX INFO: renamed from: G */
    public int mo4260G() {
        int i8;
        int iE0 = this.f3916a;
        if (iE0 == -1) {
            return iE0;
        }
        String strMo4284A = mo4284A();
        while (iE0 < strMo4284A.length()) {
            char cCharAt = strMo4284A.charAt(iE0);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                if (cCharAt != '/' || (i8 = iE0 + 1) >= strMo4284A.length()) {
                    break;
                }
                char cCharAt2 = strMo4284A.charAt(i8);
                if (cCharAt2 == '*') {
                    int iF0 = AbstractC6817n.m32540f0(strMo4284A, "*/", iE0 + 2, false, 4, null);
                    if (iF0 == -1) {
                        this.f3916a = strMo4284A.length();
                        AbstractC0985a.m4281v(this, "Expected end of the block comment: \"*/\", but had EOF instead", 0, null, 6, null);
                        throw new C2272d();
                    }
                    iE0 = iF0 + 2;
                } else {
                    if (cCharAt2 != '/') {
                        break;
                    }
                    iE0 = AbstractC6817n.m32539e0(strMo4284A, '\n', iE0 + 2, false, 4, null);
                    iE0 = iE0 == -1 ? strMo4284A.length() : iE0 + 1;
                }
            }
        }
        this.f3916a = iE0;
        return iE0;
    }

    @Override // p071H7.C1010z, p071H7.AbstractC0985a
    /* JADX INFO: renamed from: e */
    public boolean mo4261e() {
        int iMo4260G = mo4260G();
        if (iMo4260G >= mo4284A().length() || iMo4260G == -1) {
            return false;
        }
        return m4285B(mo4284A().charAt(iMo4260G));
    }

    @Override // p071H7.C1010z, p071H7.AbstractC0985a
    /* JADX INFO: renamed from: j */
    public byte mo4262j() {
        String strMo4284A = mo4284A();
        int iMo4260G = mo4260G();
        if (iMo4260G >= strMo4284A.length() || iMo4260G == -1) {
            return (byte) 10;
        }
        this.f3916a = iMo4260G + 1;
        return AbstractC0986b.m4306a(strMo4284A.charAt(iMo4260G));
    }

    @Override // p071H7.C1010z, p071H7.AbstractC0985a
    /* JADX INFO: renamed from: k */
    public void mo4263k(char c9) {
        String strMo4284A = mo4284A();
        int iMo4260G = mo4260G();
        if (iMo4260G >= strMo4284A.length() || iMo4260G == -1) {
            this.f3916a = -1;
            m4292M(c9);
        }
        char cCharAt = strMo4284A.charAt(iMo4260G);
        this.f3916a = iMo4260G + 1;
        if (cCharAt == c9) {
            return;
        }
        m4292M(c9);
    }
}
