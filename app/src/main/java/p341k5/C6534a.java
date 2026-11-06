package p341k5;

/* JADX INFO: renamed from: k5.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C6534a implements InterfaceC6537d {

    /* JADX INFO: renamed from: a */
    private final int f28798a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC6537d[] f28799b;

    /* JADX INFO: renamed from: c */
    private final C6535b f28800c;

    public C6534a(int i8, InterfaceC6537d... interfaceC6537dArr) {
        this.f28798a = i8;
        this.f28799b = interfaceC6537dArr;
        this.f28800c = new C6535b(i8);
    }

    @Override // p341k5.InterfaceC6537d
    /* JADX INFO: renamed from: a */
    public StackTraceElement[] mo31920a(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= this.f28798a) {
            return stackTraceElementArr;
        }
        StackTraceElement[] stackTraceElementArrMo31920a = stackTraceElementArr;
        for (InterfaceC6537d interfaceC6537d : this.f28799b) {
            if (stackTraceElementArrMo31920a.length <= this.f28798a) {
                break;
            }
            stackTraceElementArrMo31920a = interfaceC6537d.mo31920a(stackTraceElementArr);
        }
        return stackTraceElementArrMo31920a.length > this.f28798a ? this.f28800c.mo31920a(stackTraceElementArrMo31920a) : stackTraceElementArrMo31920a;
    }
}
