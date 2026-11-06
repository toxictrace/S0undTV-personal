package p229Z3;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: Z3.Z */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class FragmentC3083Z extends Fragment implements InterfaceC3094h {

    /* JADX INFO: renamed from: o */
    private static final WeakHashMap f12771o = new WeakHashMap();

    /* JADX INFO: renamed from: n */
    private final C3087b0 f12772n = new C3087b0();

    /* JADX INFO: renamed from: a */
    public static FragmentC3083Z m14090a(Activity activity) {
        FragmentC3083Z fragmentC3083Z;
        WeakHashMap weakHashMap = f12771o;
        WeakReference weakReference = (WeakReference) weakHashMap.get(activity);
        if (weakReference != null && (fragmentC3083Z = (FragmentC3083Z) weakReference.get()) != null) {
            return fragmentC3083Z;
        }
        try {
            FragmentC3083Z fragmentC3083Z2 = (FragmentC3083Z) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
            if (fragmentC3083Z2 == null || fragmentC3083Z2.isRemoving()) {
                fragmentC3083Z2 = new FragmentC3083Z();
                activity.getFragmentManager().beginTransaction().add(fragmentC3083Z2, "LifecycleFragmentImpl").commitAllowingStateLoss();
            }
            weakHashMap.put(activity, new WeakReference(fragmentC3083Z2));
            return fragmentC3083Z2;
        } catch (ClassCastException e9) {
            throw new IllegalStateException("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e9);
        }
    }

    @Override // android.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        this.f12772n.m14101e(str, fileDescriptor, printWriter, strArr);
    }

    @Override // p229Z3.InterfaceC3094h
    /* JADX INFO: renamed from: g */
    public final AbstractC3093g mo14091g(String str, Class cls) {
        return this.f12772n.m14099c(str, cls);
    }

    @Override // p229Z3.InterfaceC3094h
    /* JADX INFO: renamed from: i */
    public final Activity mo14092i() {
        return getActivity();
    }

    @Override // p229Z3.InterfaceC3094h
    /* JADX INFO: renamed from: n */
    public final void mo14093n(String str, AbstractC3093g abstractC3093g) {
        this.f12772n.m14100d(str, abstractC3093g);
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i8, int i9, Intent intent) {
        super.onActivityResult(i8, i9, intent);
        this.f12772n.m14102f(i8, i9, intent);
    }

    @Override // android.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f12772n.m14103g(bundle);
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.f12772n.m14104h();
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        this.f12772n.m14105i();
    }

    @Override // android.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.f12772n.m14106j(bundle);
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        this.f12772n.m14107k();
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        this.f12772n.m14108l();
    }
}
