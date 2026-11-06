package p388p6;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 p6.f, still in use, count: 1, list:
  (r0v0 p6.f) from 0x002f: FILLED_NEW_ARRAY (r1v1 p6.f), (r0v0 p6.f), (r5v1 p6.f), (r4v1 p6.f) A[WRAPPED] (LINE:48) elemType: p6.f
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: p6.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC6917f {
    L(1),
    M(0),
    Q(3),
    H(2);


    /* JADX INFO: renamed from: s */
    private static final EnumC6917f[] f29922s;

    /* JADX INFO: renamed from: n */
    private final int f29924n;

    static {
        f29922s = new EnumC6917f[]{enumC6917f, new EnumC6917f(1), enumC6917f, new EnumC6917f(3)};
    }

    private EnumC6917f(int i8) {
        super(str, i);
        this.f29924n = i8;
    }

    /* JADX INFO: renamed from: f */
    public static EnumC6917f m32833f(int i8) {
        if (i8 >= 0) {
            EnumC6917f[] enumC6917fArr = f29922s;
            if (i8 < enumC6917fArr.length) {
                return enumC6917fArr[i8];
            }
        }
        throw new IllegalArgumentException();
    }

    public static EnumC6917f valueOf(String str) {
        return (EnumC6917f) Enum.valueOf(EnumC6917f.class, str);
    }

    public static EnumC6917f[] values() {
        return (EnumC6917f[]) f29923t.clone();
    }

    /* JADX INFO: renamed from: i */
    public int m32834i() {
        return this.f29924n;
    }
}
