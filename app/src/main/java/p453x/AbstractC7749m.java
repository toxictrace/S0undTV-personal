package p453x;

import java.util.ArrayList;
import p426u.C7408c;

/* JADX INFO: renamed from: x.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7749m extends C7741e {

    /* JADX INFO: renamed from: L0 */
    public ArrayList f33548L0 = new ArrayList();

    /* JADX INFO: renamed from: c */
    public void m35915c(C7741e c7741e) {
        this.f33548L0.add(c7741e);
        if (c7741e.m35698K() != null) {
            ((AbstractC7749m) c7741e.m35698K()).m35917u1(c7741e);
        }
        c7741e.m35735d1(this);
    }

    /* JADX INFO: renamed from: s1 */
    public ArrayList m35916s1() {
        return this.f33548L0;
    }

    @Override // p453x.C7741e
    /* JADX INFO: renamed from: t0 */
    public void mo35775t0() {
        this.f33548L0.clear();
        super.mo35775t0();
    }

    /* JADX INFO: renamed from: t1 */
    public abstract void mo35816t1();

    /* JADX INFO: renamed from: u1 */
    public void m35917u1(C7741e c7741e) {
        this.f33548L0.remove(c7741e);
        c7741e.mo35775t0();
    }

    /* JADX INFO: renamed from: v1 */
    public void m35918v1() {
        this.f33548L0.clear();
    }

    @Override // p453x.C7741e
    /* JADX INFO: renamed from: w0 */
    public void mo35781w0(C7408c c7408c) {
        super.mo35781w0(c7408c);
        int size = this.f33548L0.size();
        for (int i8 = 0; i8 < size; i8++) {
            ((C7741e) this.f33548L0.get(i8)).mo35781w0(c7408c);
        }
    }
}
