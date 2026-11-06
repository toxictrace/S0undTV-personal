package p135P;

import android.support.v4.media.session.AbstractC3307b;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: P.z */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C1936z {

    /* JADX INFO: renamed from: a */
    private final Runnable f8317a;

    /* JADX INFO: renamed from: b */
    private final CopyOnWriteArrayList f8318b = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: c */
    private final Map f8319c = new HashMap();

    public C1936z(Runnable runnable) {
        this.f8317a = runnable;
    }

    /* JADX INFO: renamed from: a */
    public void m9344a(InterfaceC1833B interfaceC1833B) {
        this.f8318b.add(interfaceC1833B);
        this.f8317a.run();
    }

    /* JADX INFO: renamed from: b */
    public void m9345b(Menu menu, MenuInflater menuInflater) {
        Iterator it = this.f8318b.iterator();
        while (it.hasNext()) {
            ((InterfaceC1833B) it.next()).mo8857c(menu, menuInflater);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m9346c(Menu menu) {
        Iterator it = this.f8318b.iterator();
        while (it.hasNext()) {
            ((InterfaceC1833B) it.next()).mo8856b(menu);
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m9347d(MenuItem menuItem) {
        Iterator it = this.f8318b.iterator();
        while (it.hasNext()) {
            if (((InterfaceC1833B) it.next()).mo8855a(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public void m9348e(Menu menu) {
        Iterator it = this.f8318b.iterator();
        while (it.hasNext()) {
            ((InterfaceC1833B) it.next()).mo8858d(menu);
        }
    }

    /* JADX INFO: renamed from: f */
    public void m9349f(InterfaceC1833B interfaceC1833B) {
        this.f8318b.remove(interfaceC1833B);
        AbstractC3307b.m14783a(this.f8319c.remove(interfaceC1833B));
        this.f8317a.run();
    }
}
