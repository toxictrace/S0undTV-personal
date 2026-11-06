package p403r3;

import android.os.Build;

/* JADX INFO: renamed from: r3.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C7131e implements AbstractC7129c.b {
    C7131e() {
    }

    @Override // p403r3.AbstractC7129c.b
    /* JADX INFO: renamed from: a */
    public String mo33614a(String str) {
        return (str.startsWith("lib") && str.endsWith(".so")) ? str : System.mapLibraryName(str);
    }

    @Override // p403r3.AbstractC7129c.b
    /* JADX INFO: renamed from: b */
    public void mo33615b(String str) {
        System.loadLibrary(str);
    }

    @Override // p403r3.AbstractC7129c.b
    /* JADX INFO: renamed from: c */
    public String mo33616c(String str) {
        return str.substring(3, str.length() - 3);
    }

    @Override // p403r3.AbstractC7129c.b
    /* JADX INFO: renamed from: d */
    public String[] mo33617d() {
        String[] strArr = Build.SUPPORTED_ABIS;
        if (strArr.length > 0) {
            return strArr;
        }
        String str = Build.CPU_ABI2;
        return !AbstractC7132f.m33628a(str) ? new String[]{Build.CPU_ABI, str} : new String[]{Build.CPU_ABI};
    }

    @Override // p403r3.AbstractC7129c.b
    /* JADX INFO: renamed from: e */
    public void mo33618e(String str) {
        System.load(str);
    }
}
