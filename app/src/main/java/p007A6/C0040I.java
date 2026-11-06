package p007A6;

import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.leanback.app.C3621j;
import androidx.leanback.widget.C3770x;
import androidx.leanback.widget.C3772y;
import com.s0und.s0undtv.AbstractC5844p;
import java.util.List;
import p115M6.AbstractC1640c;
import p115M6.EnumC1619I;

/* JADX INFO: renamed from: A6.I */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C0040I extends C3621j {
    @Override // androidx.leanback.app.C3621j
    /* JADX INFO: renamed from: j2 */
    public void mo92j2(List list, Bundle bundle) {
        list.add(((C3772y.a) ((C3772y.a) new C3772y.a(m17150D1()).m18872c(1L)).m18873d(AbstractC5844p.f26026G1)).m18869e());
        list.add(((C3772y.a) ((C3772y.a) new C3772y.a(m17150D1()).m18872c(0L)).m18873d(AbstractC5844p.f26023F1)).m18869e());
    }

    @Override // androidx.leanback.app.C3621j
    /* JADX INFO: renamed from: o2 */
    public C3770x.a mo93o2(Bundle bundle) {
        return new C3770x.a(m17206c0(AbstractC5844p.f26009B), "", "", null);
    }

    @Override // androidx.leanback.app.C3621j
    /* JADX INFO: renamed from: q2 */
    public void mo94q2(C3772y c3772y) {
        if (1 == c3772y.m18527b()) {
            AbstractC1640c.f7083d = "";
            AbstractC1640c.f7081c = "";
            AbstractC1640c.f7079b = "";
            AbstractC1640c.f7089j = false;
            AbstractC1640c.f7087h = true;
            SharedPreferences.Editor editorEdit = m17243w().getSharedPreferences("User", 0).edit();
            editorEdit.putString("TOKEN", "");
            editorEdit.putString("USER_ID", "");
            editorEdit.putString("USER_NAME", "");
            editorEdit.putBoolean("IS_TURBO", false);
            editorEdit.putBoolean("USER_LOGGED_OUT", true);
            EnumC1619I.m7613f(editorEdit);
            editorEdit.apply();
        }
        m17243w().finish();
    }
}
