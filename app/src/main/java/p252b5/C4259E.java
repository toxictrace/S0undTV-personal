package p252b5;

import java.util.concurrent.atomic.AtomicBoolean;
import p221Y4.C2969g;
import p221Y4.InterfaceC2963a;
import p332j5.InterfaceC6492j;

/* JADX INFO: renamed from: b5.E */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C4259E implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a */
    private final a f19968a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC6492j f19969b;

    /* JADX INFO: renamed from: c */
    private final Thread.UncaughtExceptionHandler f19970c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC2963a f19971d;

    /* JADX INFO: renamed from: e */
    private final AtomicBoolean f19972e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b5.E$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    interface a {
        /* JADX INFO: renamed from: a */
        void mo22401a(InterfaceC6492j interfaceC6492j, Thread thread, Throwable th);
    }

    public C4259E(a aVar, InterfaceC6492j interfaceC6492j, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, InterfaceC2963a interfaceC2963a) {
        this.f19968a = aVar;
        this.f19969b = interfaceC6492j;
        this.f19970c = uncaughtExceptionHandler;
        this.f19971d = interfaceC2963a;
    }

    /* JADX INFO: renamed from: b */
    private boolean m22399b(Thread thread, Throwable th) {
        if (thread == null) {
            C2969g.m13753f().m13756d("Crashlytics will not record uncaught exception; null thread");
            return false;
        }
        if (th == null) {
            C2969g.m13753f().m13756d("Crashlytics will not record uncaught exception; null throwable");
            return false;
        }
        if (!this.f19971d.mo13732b()) {
            return true;
        }
        C2969g.m13753f().m13754b("Crashlytics will not record uncaught exception; native crash exists for session.");
        return false;
    }

    /* JADX INFO: renamed from: a */
    boolean m22400a() {
        return this.f19972e.get();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0037  */
    /* JADX WARN: Undo finally extract visitor
    java.lang.NullPointerException: Cannot invoke "Object.hashCode()" because "this.second" is null
    	at jadx.core.utils.Pair.hashCode(Pair.java:35)
    	at java.base/java.util.HashMap.hash(HashMap.java:338)
    	at java.base/java.util.HashMap.getNode(HashMap.java:576)
    	at java.base/java.util.HashMap.containsKey(HashMap.java:602)
    	at jadx.core.dex.visitors.finaly.traverser.state.TraverserGlobalCommonState.hasBlocksBeenCached(TraverserGlobalCommonState.java:35)
    	at jadx.core.dex.visitors.finaly.traverser.handlers.MergePathActivePathTraverserHandler.handle(MergePathActivePathTraverserHandler.java:174)
    	at jadx.core.dex.visitors.finaly.traverser.handlers.AbstractActivePathTraverserHandler.process(AbstractActivePathTraverserHandler.java:19)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.processHandlerImplementations(TraverserController.java:43)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.advance(TraverserController.java:156)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.process(TraverserController.java:79)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.findCommonInsns(MarkFinallyVisitor.java:404)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.extractFinally(MarkFinallyVisitor.java:284)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.processTryBlock(MarkFinallyVisitor.java:202)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.visit(MarkFinallyVisitor.java:135)
     */
    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        this.f19972e.set(true);
        try {
            try {
                if (m22399b(thread, th)) {
                    this.f19968a.mo22401a(this.f19969b, thread, th);
                } else {
                    C2969g.m13753f().m13754b("Uncaught exception will not be recorded by Crashlytics.");
                }
                if (this.f19970c != null) {
                    C2969g.m13753f().m13754b("Completed exception processing. Invoking default exception handler.");
                    this.f19970c.uncaughtException(thread, th);
                } else {
                    C2969g.m13753f().m13754b("Completed exception processing, but no default exception handler.");
                    System.exit(1);
                }
            } catch (Exception e9) {
                C2969g.m13753f().m13757e("An error occurred in the uncaught exception handler", e9);
                if (this.f19970c == null) {
                    C2969g.m13753f().m13754b("Completed exception processing, but no default exception handler.");
                    System.exit(1);
                }
            }
            this.f19972e.set(false);
        } catch (Throwable th2) {
            if (this.f19970c != null) {
                C2969g.m13753f().m13754b("Completed exception processing. Invoking default exception handler.");
                this.f19970c.uncaughtException(thread, th);
            } else {
                C2969g.m13753f().m13754b("Completed exception processing, but no default exception handler.");
                System.exit(1);
            }
            this.f19972e.set(false);
            throw th2;
        }
    }
}
