package p183U2;

import java.util.Queue;
import p366n3.AbstractC6726l;

/* JADX INFO: renamed from: U2.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC2530c {

    /* JADX INFO: renamed from: a */
    private final Queue f10791a = AbstractC6726l.m32310g(20);

    AbstractC2530c() {
    }

    /* JADX INFO: renamed from: a */
    abstract InterfaceC2539l mo12056a();

    /* JADX INFO: renamed from: b */
    InterfaceC2539l m12057b() {
        InterfaceC2539l interfaceC2539l = (InterfaceC2539l) this.f10791a.poll();
        return interfaceC2539l == null ? mo12056a() : interfaceC2539l;
    }

    /* JADX INFO: renamed from: c */
    public void m12058c(InterfaceC2539l interfaceC2539l) {
        if (this.f10791a.size() < 20) {
            this.f10791a.offer(interfaceC2539l);
        }
    }
}
