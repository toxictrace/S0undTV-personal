package p282e4;

import android.content.Context;

/* JADX INFO: renamed from: e4.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C5986e {

    /* JADX INFO: renamed from: b */
    private static final C5986e f26660b = new C5986e();

    /* JADX INFO: renamed from: a */
    private C5985d f26661a = null;

    /* JADX INFO: renamed from: a */
    public static C5985d m30038a(Context context) {
        return f26660b.m30039b(context);
    }

    /* JADX INFO: renamed from: b */
    public final synchronized C5985d m30039b(Context context) {
        try {
            if (this.f26661a == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                this.f26661a = new C5985d(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f26661a;
    }
}
