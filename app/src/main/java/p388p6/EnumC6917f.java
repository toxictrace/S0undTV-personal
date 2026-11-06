package p388p6;

public enum EnumC6917f {
    L(1),
    M(0),
    Q(3),
    H(2);

    private static final EnumC6917f[] f29922s = {M, L, H, Q};
    private final int f29924n;

    private EnumC6917f(int bits) {
        this.f29924n = bits;
    }

    public static EnumC6917f m32833f(int bits) {
        if (bits >= 0 && bits < f29922s.length) {
            return f29922s[bits];
        }
        throw new IllegalArgumentException();
    }

    public int m32834i() {
        return this.f29924n;
    }
}
