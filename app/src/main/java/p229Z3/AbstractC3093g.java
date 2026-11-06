package p229Z3;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import p239a4.AbstractC3261n;

/* JADX INFO: renamed from: Z3.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3093g {

    /* JADX INFO: renamed from: n */
    protected final InterfaceC3094h f12810n;

    protected AbstractC3093g(InterfaceC3094h interfaceC3094h) {
        this.f12810n = interfaceC3094h;
    }

    /* JADX INFO: renamed from: c */
    protected static InterfaceC3094h m14158c(C3092f c3092f) {
        if (c3092f.m14157d()) {
            return C3089c0.m14115W1(c3092f.m14155b());
        }
        if (c3092f.m14156c()) {
            return FragmentC3083Z.m14090a(c3092f.m14154a());
        }
        throw new IllegalArgumentException("Can't get fragment for unexpected activity.");
    }

    /* JADX INFO: renamed from: d */
    public static InterfaceC3094h m14159d(Activity activity) {
        return m14158c(new C3092f(activity));
    }

    /* JADX INFO: renamed from: b */
    public Activity m14161b() {
        Activity activityMo14092i = this.f12810n.mo14092i();
        AbstractC3261n.m14643j(activityMo14092i);
        return activityMo14092i;
    }

    /* JADX INFO: renamed from: e */
    public abstract void mo14082e(int i8, int i9, Intent intent);

    /* JADX INFO: renamed from: g */
    public void m14162g() {
    }

    /* JADX INFO: renamed from: h */
    public void mo14163h() {
    }

    /* JADX INFO: renamed from: j */
    public void mo14085j() {
    }

    /* JADX INFO: renamed from: k */
    public void mo14086k() {
    }

    /* JADX INFO: renamed from: f */
    public void mo14083f(Bundle bundle) {
    }

    /* JADX INFO: renamed from: i */
    public void mo14084i(Bundle bundle) {
    }

    /* JADX INFO: renamed from: a */
    public void m14160a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }
}
