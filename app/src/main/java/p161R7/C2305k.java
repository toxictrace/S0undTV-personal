package p161R7;

import java.net.ProtocolException;
import p089J7.EnumC1333E;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p379o7.AbstractC6817n;

/* JADX INFO: renamed from: R7.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2305k {

    /* JADX INFO: renamed from: d */
    public static final a f9673d = new a(null);

    /* JADX INFO: renamed from: a */
    public final EnumC1333E f9674a;

    /* JADX INFO: renamed from: b */
    public final int f9675b;

    /* JADX INFO: renamed from: c */
    public final String f9676c;

    /* JADX INFO: renamed from: R7.k$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C2305k m10766a(String str) throws ProtocolException {
            EnumC1333E enumC1333E;
            int i8;
            String strSubstring;
            AbstractC6232n.m31003e(str, "statusLine");
            if (AbstractC6817n.m32633N(str, "HTTP/1.", false, 2, null)) {
                i8 = 9;
                if (str.length() < 9 || str.charAt(8) != ' ') {
                    throw new ProtocolException("Unexpected status line: " + str);
                }
                int iCharAt = str.charAt(7) - '0';
                if (iCharAt == 0) {
                    enumC1333E = EnumC1333E.HTTP_1_0;
                } else {
                    if (iCharAt != 1) {
                        throw new ProtocolException("Unexpected status line: " + str);
                    }
                    enumC1333E = EnumC1333E.HTTP_1_1;
                }
            } else if (AbstractC6817n.m32633N(str, "ICY ", false, 2, null)) {
                enumC1333E = EnumC1333E.HTTP_1_0;
                i8 = 4;
            } else {
                if (!AbstractC6817n.m32633N(str, "SOURCETABLE ", false, 2, null)) {
                    throw new ProtocolException("Unexpected status line: " + str);
                }
                enumC1333E = EnumC1333E.HTTP_1_1;
                i8 = 12;
            }
            int i9 = i8 + 3;
            if (str.length() < i9) {
                throw new ProtocolException("Unexpected status line: " + str);
            }
            String strSubstring2 = str.substring(i8, i9);
            AbstractC6232n.m31002d(strSubstring2, "substring(...)");
            Integer numS = AbstractC6817n.m32616s(strSubstring2);
            if (numS == null) {
                throw new ProtocolException("Unexpected status line: " + str);
            }
            int iIntValue = numS.intValue();
            if (str.length() <= i9) {
                strSubstring = "";
            } else {
                if (str.charAt(i9) != ' ') {
                    throw new ProtocolException("Unexpected status line: " + str);
                }
                strSubstring = str.substring(i8 + 4);
                AbstractC6232n.m31002d(strSubstring, "substring(...)");
            }
            return new C2305k(enumC1333E, iIntValue, strSubstring);
        }

        private a() {
        }
    }

    public C2305k(EnumC1333E enumC1333E, int i8, String str) {
        AbstractC6232n.m31003e(enumC1333E, "protocol");
        AbstractC6232n.m31003e(str, "message");
        this.f9674a = enumC1333E;
        this.f9675b = i8;
        this.f9676c = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.f9674a == EnumC1333E.HTTP_1_0) {
            sb.append("HTTP/1.0");
        } else {
            sb.append("HTTP/1.1");
        }
        sb.append(' ');
        sb.append(this.f9675b);
        sb.append(' ');
        sb.append(this.f9676c);
        return sb.toString();
    }
}
