package p341k5;

/* JADX INFO: renamed from: k5.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C6535b implements InterfaceC6537d {

    /* JADX INFO: renamed from: a */
    private final int f28801a;

    public C6535b(int i8) {
        this.f28801a = i8;
    }

    @Override // p341k5.InterfaceC6537d
    /* JADX INFO: renamed from: a */
    public StackTraceElement[] mo31920a(StackTraceElement[] stackTraceElementArr) {
        int length = stackTraceElementArr.length;
        int i8 = this.f28801a;
        if (length <= i8) {
            return stackTraceElementArr;
        }
        int i9 = i8 / 2;
        int i10 = i8 - i9;
        StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[i8];
        System.arraycopy(stackTraceElementArr, 0, stackTraceElementArr2, 0, i10);
        System.arraycopy(stackTraceElementArr, stackTraceElementArr.length - i9, stackTraceElementArr2, i10, i9);
        return stackTraceElementArr2;
    }
}
