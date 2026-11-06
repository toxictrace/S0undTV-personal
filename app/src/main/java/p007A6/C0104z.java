package p007A6;

import android.os.Bundle;
import androidx.leanback.app.C3621j;
import androidx.leanback.widget.C3770x;
import androidx.leanback.widget.C3772y;
import com.s0und.s0undtv.AbstractC5844p;
import com.s0und.s0undtv.database.AppDatabase;
import java.util.List;
import p043E6.C0416b;
import p043E6.C0429o;
import p102L2.AbstractC1541a;

/* JADX INFO: renamed from: A6.z */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C0104z extends C3621j {
    /* JADX INFO: renamed from: G2 */
    public static /* synthetic */ void m99G2(final C0104z c0104z) {
        AppDatabase.m28918c0(c0104z.m17243w()).mo28920b0().mo37258d();
        AbstractC1541a.m7236b(new AbstractC1541a.d() { // from class: A6.y
            @Override // p102L2.AbstractC1541a.d
            /* JADX INFO: renamed from: a */
            public final void mo95a() {
                C0104z.m100H2(this.f277a);
            }
        });
    }

    /* JADX INFO: renamed from: H2 */
    public static /* synthetic */ void m100H2(C0104z c0104z) {
        if (c0104z.m17243w() != null) {
            new C0416b(c0104z.m17243w(), c0104z.m17206c0(AbstractC5844p.f26083Z1), new C0429o(20.0f, 5, 4000L), 1);
            c0104z.m17243w().finish();
        }
    }

    @Override // androidx.leanback.app.C3621j
    /* JADX INFO: renamed from: j2 */
    public void mo92j2(List list, Bundle bundle) {
        list.add(((C3772y.a) ((C3772y.a) new C3772y.a(m17243w()).m18872c(1L)).m18873d(AbstractC5844p.f26026G1)).m18869e());
        list.add(((C3772y.a) ((C3772y.a) new C3772y.a(m17243w()).m18872c(0L)).m18873d(AbstractC5844p.f26023F1)).m18869e());
    }

    @Override // androidx.leanback.app.C3621j
    /* JADX INFO: renamed from: o2 */
    public C3770x.a mo93o2(Bundle bundle) {
        return new C3770x.a(m17206c0(AbstractC5844p.f26006A), "", "", null);
    }

    @Override // androidx.leanback.app.C3621j
    /* JADX INFO: renamed from: q2 */
    public void mo94q2(C3772y c3772y) {
        if (1 == c3772y.m18527b()) {
            try {
                AbstractC1541a.m7235a(new AbstractC1541a.c() { // from class: A6.x
                    @Override // p102L2.AbstractC1541a.c
                    /* JADX INFO: renamed from: a */
                    public final void mo96a() {
                        C0104z.m99G2(this.f276a);
                    }
                });
            } catch (Exception e9) {
                m17243w().finish();
                e9.printStackTrace();
            }
        }
        m17243w().finish();
    }
}
