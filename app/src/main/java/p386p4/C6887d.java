package p386p4;

/* JADX INFO: renamed from: p4.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6887d extends IllegalStateException {
    private C6887d(String str, Throwable th) {
        super(str, th);
    }

    /* JADX INFO: renamed from: a */
    public static IllegalStateException m32781a(AbstractC6895l abstractC6895l) {
        String strConcat;
        if (!abstractC6895l.mo32769l()) {
            return new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
        }
        Exception excMo32766i = abstractC6895l.mo32766i();
        if (excMo32766i != null) {
            strConcat = "failure";
        } else if (abstractC6895l.mo32770m()) {
            strConcat = "result ".concat(String.valueOf(abstractC6895l.mo32767j()));
        } else {
            strConcat = abstractC6895l.mo32768k() ? "cancellation" : "unknown issue";
        }
        return new C6887d("Complete with: ".concat(strConcat), excMo32766i);
    }
}
