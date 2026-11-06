package p071H7;

/* JADX INFO: renamed from: H7.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0990f {

    /* JADX INFO: renamed from: a */
    public static final C0990f f3924a;

    /* JADX INFO: renamed from: b */
    public static final char[] f3925b;

    /* JADX INFO: renamed from: c */
    public static final byte[] f3926c;

    static {
        C0990f c0990f = new C0990f();
        f3924a = c0990f;
        f3925b = new char[117];
        f3926c = new byte[126];
        c0990f.m4319f();
        c0990f.m4318e();
    }

    private C0990f() {
    }

    /* JADX INFO: renamed from: a */
    private final void m4314a(char c9, char c10) {
        m4315b(c9, c10);
    }

    /* JADX INFO: renamed from: b */
    private final void m4315b(int i8, char c9) {
        if (c9 != 'u') {
            f3925b[c9] = (char) i8;
        }
    }

    /* JADX INFO: renamed from: c */
    private final void m4316c(char c9, byte b9) {
        m4317d(c9, b9);
    }

    /* JADX INFO: renamed from: d */
    private final void m4317d(int i8, byte b9) {
        f3926c[i8] = b9;
    }

    /* JADX INFO: renamed from: e */
    private final void m4318e() {
        for (int i8 = 0; i8 < 33; i8++) {
            m4317d(i8, (byte) 127);
        }
        m4317d(9, (byte) 3);
        m4317d(10, (byte) 3);
        m4317d(13, (byte) 3);
        m4317d(32, (byte) 3);
        m4316c(',', (byte) 4);
        m4316c(':', (byte) 5);
        m4316c('{', (byte) 6);
        m4316c('}', (byte) 7);
        m4316c('[', (byte) 8);
        m4316c(']', (byte) 9);
        m4316c('\"', (byte) 1);
        m4316c('\\', (byte) 2);
    }

    /* JADX INFO: renamed from: f */
    private final void m4319f() {
        for (int i8 = 0; i8 < 32; i8++) {
            m4315b(i8, 'u');
        }
        m4315b(8, 'b');
        m4315b(9, 't');
        m4315b(10, 'n');
        m4315b(12, 'f');
        m4315b(13, 'r');
        m4314a('/', '/');
        m4314a('\"', '\"');
        m4314a('\\', '\\');
    }
}
