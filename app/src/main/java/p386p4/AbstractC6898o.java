package p386p4;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p239a4.AbstractC3261n;

/* JADX INFO: renamed from: p4.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6898o {
    /* JADX INFO: renamed from: a */
    public static Object m32787a(AbstractC6895l abstractC6895l) throws InterruptedException {
        AbstractC3261n.m14641h();
        AbstractC3261n.m14639f();
        AbstractC3261n.m14644k(abstractC6895l, "Task must not be null");
        if (abstractC6895l.mo32769l()) {
            return m32797k(abstractC6895l);
        }
        C6902s c6902s = new C6902s(null);
        m32798l(abstractC6895l, c6902s);
        c6902s.m32799c();
        return m32797k(abstractC6895l);
    }

    /* JADX INFO: renamed from: b */
    public static Object m32788b(AbstractC6895l abstractC6895l, long j8, TimeUnit timeUnit) throws TimeoutException {
        AbstractC3261n.m14641h();
        AbstractC3261n.m14639f();
        AbstractC3261n.m14644k(abstractC6895l, "Task must not be null");
        AbstractC3261n.m14644k(timeUnit, "TimeUnit must not be null");
        if (abstractC6895l.mo32769l()) {
            return m32797k(abstractC6895l);
        }
        C6902s c6902s = new C6902s(null);
        m32798l(abstractC6895l, c6902s);
        if (c6902s.m32800e(j8, timeUnit)) {
            return m32797k(abstractC6895l);
        }
        throw new TimeoutException("Timed out waiting for Task");
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC6895l m32789c(Executor executor, Callable callable) {
        AbstractC3261n.m14644k(executor, "Executor must not be null");
        AbstractC3261n.m14644k(callable, "Callback must not be null");
        C6882P c6882p = new C6882P();
        executor.execute(new RunnableC6883Q(c6882p, callable));
        return c6882p;
    }

    /* JADX INFO: renamed from: d */
    public static AbstractC6895l m32790d(Exception exc) {
        C6882P c6882p = new C6882P();
        c6882p.m32773p(exc);
        return c6882p;
    }

    /* JADX INFO: renamed from: e */
    public static AbstractC6895l m32791e(Object obj) {
        C6882P c6882p = new C6882P();
        c6882p.m32774q(obj);
        return c6882p;
    }

    /* JADX INFO: renamed from: f */
    public static AbstractC6895l m32792f(Collection collection) {
        if (collection == null || collection.isEmpty()) {
            return m32791e(null);
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (((AbstractC6895l) it.next()) == null) {
                throw new NullPointerException("null tasks are not accepted");
            }
        }
        C6882P c6882p = new C6882P();
        C6904u c6904u = new C6904u(collection.size(), c6882p);
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            m32798l((AbstractC6895l) it2.next(), c6904u);
        }
        return c6882p;
    }

    /* JADX INFO: renamed from: g */
    public static AbstractC6895l m32793g(AbstractC6895l... abstractC6895lArr) {
        return (abstractC6895lArr == null || abstractC6895lArr.length == 0) ? m32791e(null) : m32792f(Arrays.asList(abstractC6895lArr));
    }

    /* JADX INFO: renamed from: h */
    public static AbstractC6895l m32794h(Collection collection) {
        return m32795i(AbstractC6897n.f29876a, collection);
    }

    /* JADX INFO: renamed from: i */
    public static AbstractC6895l m32795i(Executor executor, Collection collection) {
        return (collection == null || collection.isEmpty()) ? m32791e(Collections.EMPTY_LIST) : m32792f(collection).mo32765h(executor, new C6900q(collection));
    }

    /* JADX INFO: renamed from: j */
    public static AbstractC6895l m32796j(AbstractC6895l... abstractC6895lArr) {
        return (abstractC6895lArr == null || abstractC6895lArr.length == 0) ? m32791e(Collections.EMPTY_LIST) : m32794h(Arrays.asList(abstractC6895lArr));
    }

    /* JADX INFO: renamed from: k */
    private static Object m32797k(AbstractC6895l abstractC6895l) throws ExecutionException {
        if (abstractC6895l.mo32770m()) {
            return abstractC6895l.mo32767j();
        }
        if (abstractC6895l.mo32768k()) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(abstractC6895l.mo32766i());
    }

    /* JADX INFO: renamed from: l */
    private static void m32798l(AbstractC6895l abstractC6895l, InterfaceC6903t interfaceC6903t) {
        Executor executor = AbstractC6897n.f29877b;
        abstractC6895l.mo32763f(executor, interfaceC6903t);
        abstractC6895l.mo32761d(executor, interfaceC6903t);
        abstractC6895l.mo32758a(executor, interfaceC6903t);
    }
}
