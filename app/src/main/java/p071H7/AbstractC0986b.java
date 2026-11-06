package p071H7;

/* JADX INFO: renamed from: H7.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0986b {
    /* JADX INFO: renamed from: a */
    public static final byte m4306a(char c9) {
        if (c9 < '~') {
            return C0990f.f3926c[c9];
        }
        return (byte) 0;
    }

    /* JADX INFO: renamed from: b */
    public static final char m4307b(int i8) {
        if (i8 < 117) {
            return C0990f.f3925b[i8];
        }
        return (char) 0;
    }

    /* JADX INFO: renamed from: c */
    public static final String m4308c(byte b9) {
        if (b9 == 1) {
            return "quotation mark '\"'";
        }
        if (b9 == 2) {
            return "string escape sequence '\\'";
        }
        if (b9 == 4) {
            return "comma ','";
        }
        if (b9 == 5) {
            return "colon ':'";
        }
        if (b9 == 6) {
            return "start of the object '{'";
        }
        if (b9 == 7) {
            return "end of the object '}'";
        }
        if (b9 == 8) {
            return "start of the array '['";
        }
        if (b9 == 9) {
            return "end of the array ']'";
        }
        if (b9 == 10) {
            return "end of the input";
        }
        return b9 == 127 ? "invalid token" : "valid token";
    }
}
