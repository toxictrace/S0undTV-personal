package p115M6;

import android.content.Context;
import com.google.gson.C5675j;

/* JADX INFO: renamed from: M6.N */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1624N {
    /* JADX INFO: renamed from: a */
    public static C5675j m7641a(Context context) {
        try {
            return C1612B.m7560h(context, "https://s0und.github.io/S0undTV-Changelog/remote_settings_v2.json").m7594L(3000).m7593I().m7597p();
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
            return null;
        }
    }
}
