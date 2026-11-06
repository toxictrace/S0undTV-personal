package p184U3;

import android.net.Uri;
import java.util.Map;

/* JADX INFO: renamed from: U3.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C2543b extends Thread {

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Map f10839n;

    C2543b(C2542a c2542a, Map map) {
        this.f10839n = map;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Map map = this.f10839n;
        Uri.Builder builderBuildUpon = Uri.parse("https://pagead2.googlesyndication.com/pagead/gen_204?id=gmob-apps").buildUpon();
        for (String str : map.keySet()) {
            builderBuildUpon.appendQueryParameter(str, (String) map.get(str));
        }
        AbstractC2545d.m12132a(builderBuildUpon.build().toString());
    }
}
