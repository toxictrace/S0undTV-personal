package p329j2;

import android.content.Context;
import p182U1.AbstractC2527b;
import p237a2.InterfaceC3145d;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: j2.u */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6458u extends AbstractC2527b {

    /* JADX INFO: renamed from: c */
    private final Context f28511c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6458u(Context context, int i8, int i9) {
        super(i8, i9);
        AbstractC6232n.m31003e(context, "mContext");
        this.f28511c = context;
    }

    @Override // p182U1.AbstractC2527b
    /* JADX INFO: renamed from: b */
    public void mo12047b(InterfaceC3145d interfaceC3145d) {
        AbstractC6232n.m31003e(interfaceC3145d, "db");
        if (this.f10790b >= 10) {
            interfaceC3145d.mo12232f0("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"reschedule_needed", 1});
        } else {
            this.f28511c.getSharedPreferences("androidx.work.util.preferences", 0).edit().putBoolean("reschedule_needed", true).apply();
        }
    }
}
