package p075I2;

import java.io.EOFException;
import org.joda.time.DateTimeConstants;
import p276d8.C5920e;
import p276d8.C5926h;
import p276d8.InterfaceC5924g;

/* JADX INFO: renamed from: I2.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C1113e extends AbstractC1111c {

    /* JADX INFO: renamed from: A */
    private static final C5926h f4413A = C5926h.m29777k("'\\");

    /* JADX INFO: renamed from: B */
    private static final C5926h f4414B = C5926h.m29777k("\"\\");

    /* JADX INFO: renamed from: C */
    private static final C5926h f4415C = C5926h.m29777k("{}[]:, \n\t\r\f/\\;#=");

    /* JADX INFO: renamed from: D */
    private static final C5926h f4416D = C5926h.m29777k("\n\r");

    /* JADX INFO: renamed from: E */
    private static final C5926h f4417E = C5926h.m29777k("*/");

    /* JADX INFO: renamed from: u */
    private final InterfaceC5924g f4418u;

    /* JADX INFO: renamed from: v */
    private final C5920e f4419v;

    /* JADX INFO: renamed from: w */
    private int f4420w = 0;

    /* JADX INFO: renamed from: x */
    private long f4421x;

    /* JADX INFO: renamed from: y */
    private int f4422y;

    /* JADX INFO: renamed from: z */
    private String f4423z;

    C1113e(InterfaceC5924g interfaceC5924g) {
        if (interfaceC5924g == null) {
            throw new NullPointerException("source == null");
        }
        this.f4418u = interfaceC5924g;
        this.f4419v = interfaceC5924g.mo29655x();
        m4961Z(6);
    }

    /* JADX INFO: renamed from: A0 */
    private void m4977A0() throws C1110b {
        if (!this.f4398r) {
            throw m4973y0("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    /* JADX INFO: renamed from: D0 */
    private int m4978D0() throws C1110b, EOFException {
        int[] iArr = this.f4395o;
        int i8 = this.f4394n;
        int i9 = iArr[i8 - 1];
        if (i9 == 1) {
            iArr[i8 - 1] = 2;
        } else if (i9 == 2) {
            int iM4981L0 = m4981L0(true);
            this.f4419v.readByte();
            if (iM4981L0 != 44) {
                if (iM4981L0 != 59) {
                    if (iM4981L0 != 93) {
                        throw m4973y0("Unterminated array");
                    }
                    this.f4420w = 4;
                    return 4;
                }
                m4977A0();
            }
        } else {
            if (i9 == 3 || i9 == 5) {
                iArr[i8 - 1] = 4;
                if (i9 == 5) {
                    int iM4981L1 = m4981L0(true);
                    this.f4419v.readByte();
                    if (iM4981L1 != 44) {
                        if (iM4981L1 != 59) {
                            if (iM4981L1 != 125) {
                                throw m4973y0("Unterminated object");
                            }
                            this.f4420w = 2;
                            return 2;
                        }
                        m4977A0();
                    }
                }
                int iM4981L2 = m4981L0(true);
                if (iM4981L2 == 34) {
                    this.f4419v.readByte();
                    this.f4420w = 13;
                    return 13;
                }
                if (iM4981L2 == 39) {
                    this.f4419v.readByte();
                    m4977A0();
                    this.f4420w = 12;
                    return 12;
                }
                if (iM4981L2 != 125) {
                    m4977A0();
                    if (!m4980H0((char) iM4981L2)) {
                        throw m4973y0("Expected name");
                    }
                    this.f4420w = 14;
                    return 14;
                }
                if (i9 == 5) {
                    throw m4973y0("Expected name");
                }
                this.f4419v.readByte();
                this.f4420w = 2;
                return 2;
            }
            if (i9 == 4) {
                iArr[i8 - 1] = 5;
                int iM4981L3 = m4981L0(true);
                this.f4419v.readByte();
                if (iM4981L3 != 58) {
                    if (iM4981L3 != 61) {
                        throw m4973y0("Expected ':'");
                    }
                    m4977A0();
                    if (this.f4418u.mo29632B0(1L) && this.f4419v.m29732X(0L) == 62) {
                        this.f4419v.readByte();
                    }
                }
            } else if (i9 == 6) {
                iArr[i8 - 1] = 7;
            } else if (i9 == 7) {
                if (m4981L0(false) == -1) {
                    this.f4420w = 18;
                    return 18;
                }
                m4977A0();
            } else if (i9 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        }
        int iM4981L4 = m4981L0(true);
        if (iM4981L4 == 34) {
            this.f4419v.readByte();
            this.f4420w = 9;
            return 9;
        }
        if (iM4981L4 == 39) {
            m4977A0();
            this.f4419v.readByte();
            this.f4420w = 8;
            return 8;
        }
        if (iM4981L4 != 44 && iM4981L4 != 59) {
            if (iM4981L4 == 91) {
                this.f4419v.readByte();
                this.f4420w = 3;
                return 3;
            }
            if (iM4981L4 != 93) {
                if (iM4981L4 == 123) {
                    this.f4419v.readByte();
                    this.f4420w = 1;
                    return 1;
                }
                int iM4984S0 = m4984S0();
                if (iM4984S0 != 0) {
                    return iM4984S0;
                }
                int iM4985W0 = m4985W0();
                if (iM4985W0 != 0) {
                    return iM4985W0;
                }
                if (!m4980H0(this.f4419v.m29732X(0L))) {
                    throw m4973y0("Expected value");
                }
                m4977A0();
                this.f4420w = 10;
                return 10;
            }
            if (i9 == 1) {
                this.f4419v.readByte();
                this.f4420w = 4;
                return 4;
            }
        }
        if (i9 != 1 && i9 != 2) {
            throw m4973y0("Unexpected value");
        }
        m4977A0();
        this.f4420w = 7;
        return 7;
    }

    /* JADX INFO: renamed from: F0 */
    private int m4979F0(String str, AbstractC1111c.a aVar) {
        int length = aVar.f4400a.length;
        for (int i8 = 0; i8 < length; i8++) {
            if (str.equals(aVar.f4400a[i8])) {
                this.f4420w = 0;
                this.f4396p[this.f4394n - 1] = str;
                return i8;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: H0 */
    private boolean m4980H0(int i8) throws C1110b {
        if (i8 == 9 || i8 == 10 || i8 == 12 || i8 == 13 || i8 == 32) {
            return false;
        }
        if (i8 != 35) {
            if (i8 == 44) {
                return false;
            }
            if (i8 != 47 && i8 != 61) {
                if (i8 == 123 || i8 == 125 || i8 == 58) {
                    return false;
                }
                if (i8 != 59) {
                    switch (i8) {
                        case 91:
                        case 93:
                            return false;
                        case 92:
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        m4977A0();
        return false;
    }

    /* JADX INFO: renamed from: L0 */
    private int m4981L0(boolean z8) throws C1110b, EOFException {
        byte bM29732X;
        while (true) {
            int i8 = 0;
            while (true) {
                int i9 = i8 + 1;
                if (!this.f4418u.mo29632B0(i9)) {
                    if (z8) {
                        throw new EOFException("End of input");
                    }
                    return -1;
                }
                bM29732X = this.f4419v.m29732X(i8);
                if (bM29732X == 10 || bM29732X == 32 || bM29732X == 13 || bM29732X == 9) {
                    i8 = i9;
                }
            }
            this.f4419v.skip(i8);
            if (bM29732X == 47) {
                if (this.f4418u.mo29632B0(2L)) {
                    m4977A0();
                    byte bM29732X2 = this.f4419v.m29732X(1L);
                    if (bM29732X2 == 42) {
                        this.f4419v.readByte();
                        this.f4419v.readByte();
                        if (!m4988f1()) {
                            throw m4973y0("Unterminated comment");
                        }
                    } else if (bM29732X2 == 47) {
                        this.f4419v.readByte();
                        this.f4419v.readByte();
                        m4989g1();
                    }
                }
                return bM29732X;
            }
            if (bM29732X != 35) {
                return bM29732X;
            }
            m4977A0();
            m4989g1();
        }
    }

    /* JADX INFO: renamed from: M0 */
    private String m4982M0(C5926h c5926h) throws C1110b, EOFException {
        StringBuilder sb = null;
        while (true) {
            long jMo29640O0 = this.f4418u.mo29640O0(c5926h);
            if (jMo29640O0 == -1) {
                throw m4973y0("Unterminated string");
            }
            if (this.f4419v.m29732X(jMo29640O0) != 92) {
                if (sb == null) {
                    String strMo29654t = this.f4419v.mo29654t(jMo29640O0);
                    this.f4419v.readByte();
                    return strMo29654t;
                }
                sb.append(this.f4419v.mo29654t(jMo29640O0));
                this.f4419v.readByte();
                return sb.toString();
            }
            if (sb == null) {
                sb = new StringBuilder();
            }
            sb.append(this.f4419v.mo29654t(jMo29640O0));
            this.f4419v.readByte();
            sb.append(m4986d1());
        }
    }

    /* JADX INFO: renamed from: P0 */
    private String m4983P0() {
        long jMo29640O0 = this.f4418u.mo29640O0(f4415C);
        return jMo29640O0 != -1 ? this.f4419v.mo29654t(jMo29640O0) : this.f4419v.m29726M0();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: S0 */
    private int m4984S0() throws EOFException {
        String str;
        String str2;
        int i8;
        byte bM29732X = this.f4419v.m29732X(0L);
        if (bM29732X == 116 || bM29732X == 84) {
            str = "true";
            str2 = "TRUE";
            i8 = 5;
        } else if (bM29732X == 102 || bM29732X == 70) {
            str = "false";
            str2 = "FALSE";
            i8 = 6;
        } else {
            if (bM29732X != 110 && bM29732X != 78) {
                return 0;
            }
            str = "null";
            str2 = "NULL";
            i8 = 7;
        }
        int length = str.length();
        int i9 = 1;
        while (i9 < length) {
            int i10 = i9 + 1;
            if (!this.f4418u.mo29632B0(i10)) {
                return 0;
            }
            byte bM29732X2 = this.f4419v.m29732X(i9);
            if (bM29732X2 != str.charAt(i9) && bM29732X2 != str2.charAt(i9)) {
                return 0;
            }
            i9 = i10;
        }
        if (this.f4418u.mo29632B0(length + 1) && m4980H0(this.f4419v.m29732X(length))) {
            return 0;
        }
        this.f4419v.skip(length);
        this.f4420w = i8;
        return i8;
    }

    /* JADX INFO: renamed from: W0 */
    private int m4985W0() throws EOFException {
        long j8;
        int i8;
        boolean z8 = true;
        int i9 = 0;
        char c9 = 0;
        long j9 = 0;
        boolean z9 = false;
        while (true) {
            int i10 = i9 + 1;
            if (!this.f4418u.mo29632B0(i10)) {
                j8 = 0;
                i8 = 0;
                break;
            }
            j8 = 0;
            byte bM29732X = this.f4419v.m29732X(i9);
            i8 = 0;
            if (bM29732X != 43) {
                if (bM29732X == 69 || bM29732X == 101) {
                    if (c9 != 2 && c9 != 4) {
                        return 0;
                    }
                    c9 = 5;
                } else if (bM29732X != 45) {
                    if (bM29732X != 46) {
                        if (bM29732X < 48 || bM29732X > 57) {
                            if (!m4980H0(bM29732X)) {
                                break;
                            }
                            return 0;
                        }
                        if (c9 == 1 || c9 == 0) {
                            j9 = -(bM29732X - 48);
                            c9 = 2;
                        } else if (c9 == 2) {
                            if (j9 == 0) {
                                return 0;
                            }
                            long j10 = (10 * j9) - ((long) (bM29732X - 48));
                            z8 &= j9 > -922337203685477580L || (j9 == -922337203685477580L && j10 < j9);
                            j9 = j10;
                        } else if (c9 == 3) {
                            c9 = 4;
                        } else if (c9 == 5 || c9 == 6) {
                            c9 = 7;
                        }
                    } else {
                        if (c9 != 2) {
                            return 0;
                        }
                        c9 = 3;
                    }
                } else if (c9 == 0) {
                    c9 = 1;
                    z9 = true;
                } else if (c9 != 5) {
                    return 0;
                }
                i9 = i10;
            } else if (c9 != 5) {
                return 0;
            }
            c9 = 6;
            i9 = i10;
        }
        if (c9 == 2 && z8 && ((j9 != Long.MIN_VALUE || z9) && (j9 != j8 || !z9))) {
            if (!z9) {
                j9 = -j9;
            }
            this.f4421x = j9;
            this.f4419v.skip(i9);
            this.f4420w = 16;
            return 16;
        }
        if (c9 != 2 && c9 != 4 && c9 != 7) {
            return i8;
        }
        this.f4422y = i9;
        this.f4420w = 17;
        return 17;
    }

    /* JADX INFO: renamed from: d1 */
    private char m4986d1() throws C1110b, EOFException {
        int i8;
        if (!this.f4418u.mo29632B0(1L)) {
            throw m4973y0("Unterminated escape sequence");
        }
        byte b9 = this.f4419v.readByte();
        if (b9 == 10 || b9 == 34 || b9 == 39 || b9 == 47 || b9 == 92) {
            return (char) b9;
        }
        if (b9 == 98) {
            return '\b';
        }
        if (b9 == 102) {
            return '\f';
        }
        if (b9 == 110) {
            return '\n';
        }
        if (b9 == 114) {
            return '\r';
        }
        if (b9 == 116) {
            return '\t';
        }
        if (b9 != 117) {
            if (this.f4398r) {
                return (char) b9;
            }
            throw m4973y0("Invalid escape sequence: \\" + ((char) b9));
        }
        if (!this.f4418u.mo29632B0(4L)) {
            throw new EOFException("Unterminated escape sequence at path " + m4966i());
        }
        char c9 = 0;
        for (int i9 = 0; i9 < 4; i9++) {
            byte bM29732X = this.f4419v.m29732X(i9);
            char c10 = (char) (c9 << 4);
            if (bM29732X >= 48 && bM29732X <= 57) {
                i8 = bM29732X - 48;
            } else if (bM29732X >= 97 && bM29732X <= 102) {
                i8 = bM29732X - 87;
            } else {
                if (bM29732X < 65 || bM29732X > 70) {
                    throw m4973y0("\\u" + this.f4419v.mo29654t(4L));
                }
                i8 = bM29732X - 55;
            }
            c9 = (char) (c10 + i8);
        }
        this.f4419v.skip(4L);
        return c9;
    }

    /* JADX INFO: renamed from: e1 */
    private void m4987e1(C5926h c5926h) throws C1110b, EOFException {
        while (true) {
            long jMo29640O0 = this.f4418u.mo29640O0(c5926h);
            if (jMo29640O0 == -1) {
                throw m4973y0("Unterminated string");
            }
            if (this.f4419v.m29732X(jMo29640O0) != 92) {
                this.f4419v.skip(jMo29640O0 + 1);
                return;
            } else {
                this.f4419v.skip(jMo29640O0 + 1);
                m4986d1();
            }
        }
    }

    /* JADX INFO: renamed from: f1 */
    private boolean m4988f1() throws EOFException {
        InterfaceC5924g interfaceC5924g = this.f4418u;
        C5926h c5926h = f4417E;
        long jMo29634D = interfaceC5924g.mo29634D(c5926h);
        boolean z8 = jMo29634D != -1;
        C5920e c5920e = this.f4419v;
        c5920e.skip(z8 ? jMo29634D + ((long) c5926h.size()) : c5920e.size());
        return z8;
    }

    /* JADX INFO: renamed from: g1 */
    private void m4989g1() throws EOFException {
        long jMo29640O0 = this.f4418u.mo29640O0(f4416D);
        C5920e c5920e = this.f4419v;
        c5920e.skip(jMo29640O0 != -1 ? jMo29640O0 + 1 : c5920e.size());
    }

    /* JADX INFO: renamed from: h1 */
    private void m4990h1() throws EOFException {
        long jMo29640O0 = this.f4418u.mo29640O0(f4415C);
        C5920e c5920e = this.f4419v;
        if (jMo29640O0 == -1) {
            jMo29640O0 = c5920e.size();
        }
        c5920e.skip(jMo29640O0);
    }

    @Override // p075I2.AbstractC1111c
    /* JADX INFO: renamed from: J */
    public int mo4957J() throws C1110b, EOFException {
        int iM4978D0 = this.f4420w;
        if (iM4978D0 == 0) {
            iM4978D0 = m4978D0();
        }
        if (iM4978D0 == 16) {
            long j8 = this.f4421x;
            int i8 = (int) j8;
            if (j8 == i8) {
                this.f4420w = 0;
                int[] iArr = this.f4397q;
                int i9 = this.f4394n - 1;
                iArr[i9] = iArr[i9] + 1;
                return i8;
            }
            throw new C1109a("Expected an int but was " + this.f4421x + " at path " + m4966i());
        }
        if (iM4978D0 == 17) {
            this.f4423z = this.f4419v.mo29654t(this.f4422y);
        } else if (iM4978D0 == 9 || iM4978D0 == 8) {
            String strM4982M0 = iM4978D0 == 9 ? m4982M0(f4414B) : m4982M0(f4413A);
            this.f4423z = strM4982M0;
            try {
                int i10 = Integer.parseInt(strM4982M0);
                this.f4420w = 0;
                int[] iArr2 = this.f4397q;
                int i11 = this.f4394n - 1;
                iArr2[i11] = iArr2[i11] + 1;
                return i10;
            } catch (NumberFormatException unused) {
            }
        } else if (iM4978D0 != 11) {
            throw new C1109a("Expected an int but was " + mo4960Y() + " at path " + m4966i());
        }
        this.f4420w = 11;
        try {
            double d9 = Double.parseDouble(this.f4423z);
            int i12 = (int) d9;
            if (i12 == d9) {
                this.f4423z = null;
                this.f4420w = 0;
                int[] iArr3 = this.f4397q;
                int i13 = this.f4394n - 1;
                iArr3[i13] = iArr3[i13] + 1;
                return i12;
            }
            throw new C1109a("Expected an int but was " + this.f4423z + " at path " + m4966i());
        } catch (NumberFormatException unused2) {
            throw new C1109a("Expected an int but was " + this.f4423z + " at path " + m4966i());
        }
    }

    @Override // p075I2.AbstractC1111c
    /* JADX INFO: renamed from: O */
    public String mo4958O() throws C1110b, EOFException {
        String strM4982M0;
        int iM4978D0 = this.f4420w;
        if (iM4978D0 == 0) {
            iM4978D0 = m4978D0();
        }
        if (iM4978D0 == 14) {
            strM4982M0 = m4983P0();
        } else if (iM4978D0 == 13) {
            strM4982M0 = m4982M0(f4414B);
        } else if (iM4978D0 == 12) {
            strM4982M0 = m4982M0(f4413A);
        } else {
            if (iM4978D0 != 15) {
                throw new C1109a("Expected a name but was " + mo4960Y() + " at path " + m4966i());
            }
            strM4982M0 = this.f4423z;
        }
        this.f4420w = 0;
        this.f4396p[this.f4394n - 1] = strM4982M0;
        return strM4982M0;
    }

    @Override // p075I2.AbstractC1111c
    /* JADX INFO: renamed from: V */
    public String mo4959V() throws C1110b, EOFException {
        String strMo29654t;
        int iM4978D0 = this.f4420w;
        if (iM4978D0 == 0) {
            iM4978D0 = m4978D0();
        }
        if (iM4978D0 == 10) {
            strMo29654t = m4983P0();
        } else if (iM4978D0 == 9) {
            strMo29654t = m4982M0(f4414B);
        } else if (iM4978D0 == 8) {
            strMo29654t = m4982M0(f4413A);
        } else if (iM4978D0 == 11) {
            strMo29654t = this.f4423z;
            this.f4423z = null;
        } else if (iM4978D0 == 16) {
            strMo29654t = Long.toString(this.f4421x);
        } else {
            if (iM4978D0 != 17) {
                throw new C1109a("Expected a string but was " + mo4960Y() + " at path " + m4966i());
            }
            strMo29654t = this.f4419v.mo29654t(this.f4422y);
        }
        this.f4420w = 0;
        int[] iArr = this.f4397q;
        int i8 = this.f4394n - 1;
        iArr[i8] = iArr[i8] + 1;
        return strMo29654t;
    }

    @Override // p075I2.AbstractC1111c
    /* JADX INFO: renamed from: Y */
    public AbstractC1111c.b mo4960Y() throws C1110b, EOFException {
        int iM4978D0 = this.f4420w;
        if (iM4978D0 == 0) {
            iM4978D0 = m4978D0();
        }
        switch (iM4978D0) {
            case 1:
                return AbstractC1111c.b.BEGIN_OBJECT;
            case 2:
                return AbstractC1111c.b.END_OBJECT;
            case 3:
                return AbstractC1111c.b.BEGIN_ARRAY;
            case 4:
                return AbstractC1111c.b.END_ARRAY;
            case 5:
            case 6:
                return AbstractC1111c.b.BOOLEAN;
            case 7:
                return AbstractC1111c.b.NULL;
            case 8:
            case DateTimeConstants.SEPTEMBER /* 9 */:
            case DateTimeConstants.OCTOBER /* 10 */:
            case DateTimeConstants.NOVEMBER /* 11 */:
                return AbstractC1111c.b.STRING;
            case DateTimeConstants.DECEMBER /* 12 */:
            case 13:
            case 14:
            case 15:
                return AbstractC1111c.b.NAME;
            case 16:
            case 17:
                return AbstractC1111c.b.NUMBER;
            case 18:
                return AbstractC1111c.b.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    @Override // p075I2.AbstractC1111c
    /* JADX INFO: renamed from: b */
    public void mo4962b() throws C1110b, EOFException {
        int iM4978D0 = this.f4420w;
        if (iM4978D0 == 0) {
            iM4978D0 = m4978D0();
        }
        if (iM4978D0 == 3) {
            m4961Z(1);
            this.f4397q[this.f4394n - 1] = 0;
            this.f4420w = 0;
        } else {
            throw new C1109a("Expected BEGIN_ARRAY but was " + mo4960Y() + " at path " + m4966i());
        }
    }

    @Override // p075I2.AbstractC1111c
    /* JADX INFO: renamed from: c */
    public void mo4963c() throws C1110b, EOFException {
        int iM4978D0 = this.f4420w;
        if (iM4978D0 == 0) {
            iM4978D0 = m4978D0();
        }
        if (iM4978D0 == 1) {
            m4961Z(3);
            this.f4420w = 0;
            return;
        }
        throw new C1109a("Expected BEGIN_OBJECT but was " + mo4960Y() + " at path " + m4966i());
    }

    @Override // p075I2.AbstractC1111c
    /* JADX INFO: renamed from: c0 */
    public int mo4964c0(AbstractC1111c.a aVar) throws C1110b, EOFException {
        int iM4978D0 = this.f4420w;
        if (iM4978D0 == 0) {
            iM4978D0 = m4978D0();
        }
        if (iM4978D0 < 12 || iM4978D0 > 15) {
            return -1;
        }
        if (iM4978D0 == 15) {
            return m4979F0(this.f4423z, aVar);
        }
        int iMo29637I0 = this.f4418u.mo29637I0(aVar.f4401b);
        if (iMo29637I0 != -1) {
            this.f4420w = 0;
            this.f4396p[this.f4394n - 1] = aVar.f4400a[iMo29637I0];
            return iMo29637I0;
        }
        String str = this.f4396p[this.f4394n - 1];
        String strMo4958O = mo4958O();
        int iM4979F0 = m4979F0(strMo4958O, aVar);
        if (iM4979F0 == -1) {
            this.f4420w = 15;
            this.f4423z = strMo4958O;
            this.f4396p[this.f4394n - 1] = str;
        }
        return iM4979F0;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws EOFException {
        this.f4420w = 0;
        this.f4395o[0] = 8;
        this.f4394n = 1;
        this.f4419v.m29735a();
        this.f4418u.close();
    }

    @Override // p075I2.AbstractC1111c
    /* JADX INFO: renamed from: d0 */
    public void mo4965d0() throws C1110b, EOFException {
        if (this.f4399s) {
            throw new C1109a("Cannot skip unexpected " + mo4960Y() + " at " + m4966i());
        }
        int iM4978D0 = this.f4420w;
        if (iM4978D0 == 0) {
            iM4978D0 = m4978D0();
        }
        if (iM4978D0 == 14) {
            m4990h1();
        } else if (iM4978D0 == 13) {
            m4987e1(f4414B);
        } else if (iM4978D0 == 12) {
            m4987e1(f4413A);
        } else if (iM4978D0 != 15) {
            throw new C1109a("Expected a name but was " + mo4960Y() + " at path " + m4966i());
        }
        this.f4420w = 0;
        this.f4396p[this.f4394n - 1] = "null";
    }

    @Override // p075I2.AbstractC1111c
    /* JADX INFO: renamed from: k */
    public void mo4967k() throws C1110b, EOFException {
        int iM4978D0 = this.f4420w;
        if (iM4978D0 == 0) {
            iM4978D0 = m4978D0();
        }
        if (iM4978D0 != 4) {
            throw new C1109a("Expected END_ARRAY but was " + mo4960Y() + " at path " + m4966i());
        }
        int i8 = this.f4394n;
        this.f4394n = i8 - 1;
        int[] iArr = this.f4397q;
        int i9 = i8 - 2;
        iArr[i9] = iArr[i9] + 1;
        this.f4420w = 0;
    }

    @Override // p075I2.AbstractC1111c
    /* JADX INFO: renamed from: k0 */
    public void mo4968k0() throws C1110b, EOFException {
        if (this.f4399s) {
            throw new C1109a("Cannot skip unexpected " + mo4960Y() + " at " + m4966i());
        }
        int i8 = 0;
        do {
            int iM4978D0 = this.f4420w;
            if (iM4978D0 == 0) {
                iM4978D0 = m4978D0();
            }
            if (iM4978D0 == 3) {
                m4961Z(1);
            } else {
                if (iM4978D0 == 1) {
                    m4961Z(3);
                } else if (iM4978D0 == 4) {
                    i8--;
                    if (i8 < 0) {
                        throw new C1109a("Expected a value but was " + mo4960Y() + " at path " + m4966i());
                    }
                    this.f4394n--;
                } else if (iM4978D0 == 2) {
                    i8--;
                    if (i8 < 0) {
                        throw new C1109a("Expected a value but was " + mo4960Y() + " at path " + m4966i());
                    }
                    this.f4394n--;
                } else if (iM4978D0 == 14 || iM4978D0 == 10) {
                    m4990h1();
                } else if (iM4978D0 == 9 || iM4978D0 == 13) {
                    m4987e1(f4414B);
                } else if (iM4978D0 == 8 || iM4978D0 == 12) {
                    m4987e1(f4413A);
                } else if (iM4978D0 == 17) {
                    this.f4419v.skip(this.f4422y);
                } else if (iM4978D0 == 18) {
                    throw new C1109a("Expected a value but was " + mo4960Y() + " at path " + m4966i());
                }
                this.f4420w = 0;
            }
            i8++;
            this.f4420w = 0;
        } while (i8 != 0);
        int[] iArr = this.f4397q;
        int i9 = this.f4394n;
        int i10 = i9 - 1;
        iArr[i10] = iArr[i10] + 1;
        this.f4396p[i9 - 1] = "null";
    }

    @Override // p075I2.AbstractC1111c
    /* JADX INFO: renamed from: m */
    public void mo4969m() throws C1110b, EOFException {
        int iM4978D0 = this.f4420w;
        if (iM4978D0 == 0) {
            iM4978D0 = m4978D0();
        }
        if (iM4978D0 != 2) {
            throw new C1109a("Expected END_OBJECT but was " + mo4960Y() + " at path " + m4966i());
        }
        int i8 = this.f4394n;
        int i9 = i8 - 1;
        this.f4394n = i9;
        this.f4396p[i9] = null;
        int[] iArr = this.f4397q;
        int i10 = i8 - 2;
        iArr[i10] = iArr[i10] + 1;
        this.f4420w = 0;
    }

    @Override // p075I2.AbstractC1111c
    /* JADX INFO: renamed from: n */
    public boolean mo4970n() throws C1110b, EOFException {
        int iM4978D0 = this.f4420w;
        if (iM4978D0 == 0) {
            iM4978D0 = m4978D0();
        }
        return (iM4978D0 == 2 || iM4978D0 == 4 || iM4978D0 == 18) ? false : true;
    }

    @Override // p075I2.AbstractC1111c
    /* JADX INFO: renamed from: r */
    public boolean mo4971r() throws C1110b, EOFException {
        int iM4978D0 = this.f4420w;
        if (iM4978D0 == 0) {
            iM4978D0 = m4978D0();
        }
        if (iM4978D0 == 5) {
            this.f4420w = 0;
            int[] iArr = this.f4397q;
            int i8 = this.f4394n - 1;
            iArr[i8] = iArr[i8] + 1;
            return true;
        }
        if (iM4978D0 == 6) {
            this.f4420w = 0;
            int[] iArr2 = this.f4397q;
            int i9 = this.f4394n - 1;
            iArr2[i9] = iArr2[i9] + 1;
            return false;
        }
        throw new C1109a("Expected a boolean but was " + mo4960Y() + " at path " + m4966i());
    }

    public String toString() {
        return "JsonReader(" + this.f4418u + ")";
    }

    @Override // p075I2.AbstractC1111c
    /* JADX INFO: renamed from: v */
    public double mo4972v() throws C1110b, EOFException {
        int iM4978D0 = this.f4420w;
        if (iM4978D0 == 0) {
            iM4978D0 = m4978D0();
        }
        if (iM4978D0 == 16) {
            this.f4420w = 0;
            int[] iArr = this.f4397q;
            int i8 = this.f4394n - 1;
            iArr[i8] = iArr[i8] + 1;
            return this.f4421x;
        }
        if (iM4978D0 == 17) {
            this.f4423z = this.f4419v.mo29654t(this.f4422y);
        } else if (iM4978D0 == 9) {
            this.f4423z = m4982M0(f4414B);
        } else if (iM4978D0 == 8) {
            this.f4423z = m4982M0(f4413A);
        } else if (iM4978D0 == 10) {
            this.f4423z = m4983P0();
        } else if (iM4978D0 != 11) {
            throw new C1109a("Expected a double but was " + mo4960Y() + " at path " + m4966i());
        }
        this.f4420w = 11;
        try {
            double d9 = Double.parseDouble(this.f4423z);
            if (this.f4398r || !(Double.isNaN(d9) || Double.isInfinite(d9))) {
                this.f4423z = null;
                this.f4420w = 0;
                int[] iArr2 = this.f4397q;
                int i9 = this.f4394n - 1;
                iArr2[i9] = iArr2[i9] + 1;
                return d9;
            }
            throw new C1110b("JSON forbids NaN and infinities: " + d9 + " at path " + m4966i());
        } catch (NumberFormatException unused) {
            throw new C1109a("Expected a double but was " + this.f4423z + " at path " + m4966i());
        }
    }
}
