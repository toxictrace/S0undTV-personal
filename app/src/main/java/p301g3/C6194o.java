package p301g3;

import android.R;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import androidx.fragment.app.AbstractActivityC3595j;
import androidx.fragment.app.AbstractC3602q;
import androidx.fragment.app.ComponentCallbacksC3594i;
import com.bumptech.glide.ComponentCallbacks2C4420d;
import com.bumptech.glide.ComponentCallbacks2C4451o;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import p238a3.C3170V;
import p366n3.AbstractC6725k;
import p366n3.AbstractC6726l;
import p408s.C7161a;

/* JADX INFO: renamed from: g3.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C6194o implements Handler.Callback {

    /* JADX INFO: renamed from: s */
    private static final b f27782s = new a();

    /* JADX INFO: renamed from: n */
    private volatile ComponentCallbacks2C4451o f27783n;

    /* JADX INFO: renamed from: o */
    private final b f27784o;

    /* JADX INFO: renamed from: p */
    private final C7161a f27785p = new C7161a();

    /* JADX INFO: renamed from: q */
    private final InterfaceC6188i f27786q;

    /* JADX INFO: renamed from: r */
    private final C6192m f27787r;

    /* JADX INFO: renamed from: g3.o$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements b {
        a() {
        }

        @Override // p301g3.C6194o.b
        /* JADX INFO: renamed from: a */
        public ComponentCallbacks2C4451o mo23161a(ComponentCallbacks2C4420d componentCallbacks2C4420d, InterfaceC6189j interfaceC6189j, InterfaceC6195p interfaceC6195p, Context context) {
            return new ComponentCallbacks2C4451o(componentCallbacks2C4420d, interfaceC6189j, interfaceC6195p, context);
        }
    }

    /* JADX INFO: renamed from: g3.o$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface b {
        /* JADX INFO: renamed from: a */
        ComponentCallbacks2C4451o mo23161a(ComponentCallbacks2C4420d componentCallbacks2C4420d, InterfaceC6189j interfaceC6189j, InterfaceC6195p interfaceC6195p, Context context);
    }

    public C6194o(b bVar) {
        bVar = bVar == null ? f27782s : bVar;
        this.f27784o = bVar;
        this.f27787r = new C6192m(bVar);
        this.f27786q = m30879b();
    }

    /* JADX INFO: renamed from: a */
    private static void m30878a(Activity activity) {
        if (activity.isDestroyed()) {
            throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
        }
    }

    /* JADX INFO: renamed from: b */
    private static InterfaceC6188i m30879b() {
        return (C3170V.f12965f && C3170V.f12964e) ? new C6187h() : new C6185f();
    }

    /* JADX INFO: renamed from: c */
    private static Activity m30880c(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return m30880c(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    private static void m30881d(Collection collection, Map map) {
        if (collection == null) {
            return;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            ComponentCallbacksC3594i componentCallbacksC3594i = (ComponentCallbacksC3594i) it.next();
            if (componentCallbacksC3594i != null && componentCallbacksC3594i.m17209e0() != null) {
                map.put(componentCallbacksC3594i.m17209e0(), componentCallbacksC3594i);
                m30881d(componentCallbacksC3594i.m17142B().m17423t0(), map);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    private ComponentCallbacksC3594i m30882e(View view, AbstractActivityC3595j abstractActivityC3595j) {
        this.f27785p.clear();
        m30881d(abstractActivityC3595j.m17264M().m17423t0(), this.f27785p);
        View viewFindViewById = abstractActivityC3595j.findViewById(R.id.content);
        ComponentCallbacksC3594i componentCallbacksC3594i = null;
        while (!view.equals(viewFindViewById) && (componentCallbacksC3594i = (ComponentCallbacksC3594i) this.f27785p.get(view)) == null && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        this.f27785p.clear();
        return componentCallbacksC3594i;
    }

    /* JADX INFO: renamed from: j */
    private ComponentCallbacks2C4451o m30883j(Context context) {
        if (this.f27783n == null) {
            synchronized (this) {
                try {
                    if (this.f27783n == null) {
                        this.f27783n = this.f27784o.mo23161a(ComponentCallbacks2C4420d.m23165d(context.getApplicationContext()), new C6180a(), new C6186g(), context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f27783n;
    }

    /* JADX INFO: renamed from: k */
    private static boolean m30884k(Context context) {
        Activity activityM30880c = m30880c(context);
        return activityM30880c == null || !activityM30880c.isFinishing();
    }

    /* JADX INFO: renamed from: f */
    public ComponentCallbacks2C4451o m30885f(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("You cannot start a load on a null Context");
        }
        if (AbstractC6726l.m32322s() && !(context instanceof Application)) {
            if (context instanceof AbstractActivityC3595j) {
                return m30888i((AbstractActivityC3595j) context);
            }
            if (context instanceof ContextWrapper) {
                ContextWrapper contextWrapper = (ContextWrapper) context;
                if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                    return m30885f(contextWrapper.getBaseContext());
                }
            }
        }
        return m30883j(context);
    }

    /* JADX INFO: renamed from: g */
    public ComponentCallbacks2C4451o m30886g(View view) {
        if (AbstractC6726l.m32321r()) {
            return m30885f(view.getContext().getApplicationContext());
        }
        AbstractC6725k.m32302e(view);
        AbstractC6725k.m32303f(view.getContext(), "Unable to obtain a request manager for a view without a Context");
        Activity activityM30880c = m30880c(view.getContext());
        if (activityM30880c == null) {
            return m30885f(view.getContext().getApplicationContext());
        }
        if (!(activityM30880c instanceof AbstractActivityC3595j)) {
            return m30885f(view.getContext().getApplicationContext());
        }
        AbstractActivityC3595j abstractActivityC3595j = (AbstractActivityC3595j) activityM30880c;
        ComponentCallbacksC3594i componentCallbacksC3594iM30882e = m30882e(view, abstractActivityC3595j);
        return componentCallbacksC3594iM30882e != null ? m30887h(componentCallbacksC3594iM30882e) : m30888i(abstractActivityC3595j);
    }

    /* JADX INFO: renamed from: h */
    public ComponentCallbacks2C4451o m30887h(ComponentCallbacksC3594i componentCallbacksC3594i) {
        AbstractC6725k.m32303f(componentCallbacksC3594i.m17145C(), "You cannot start a load on a fragment before it is attached or after it is destroyed");
        if (AbstractC6726l.m32321r()) {
            return m30885f(componentCallbacksC3594i.m17145C().getApplicationContext());
        }
        if (componentCallbacksC3594i.m17243w() != null) {
            this.f27786q.mo30872a(componentCallbacksC3594i.m17243w());
        }
        AbstractC3602q abstractC3602qM17142B = componentCallbacksC3594i.m17142B();
        Context contextM17145C = componentCallbacksC3594i.m17145C();
        return this.f27787r.m30876b(contextM17145C, ComponentCallbacks2C4420d.m23165d(contextM17145C.getApplicationContext()), componentCallbacksC3594i.mo14807s(), abstractC3602qM17142B, componentCallbacksC3594i.m17233r0());
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        return false;
    }

    /* JADX INFO: renamed from: i */
    public ComponentCallbacks2C4451o m30888i(AbstractActivityC3595j abstractActivityC3595j) {
        if (AbstractC6726l.m32321r()) {
            return m30885f(abstractActivityC3595j.getApplicationContext());
        }
        m30878a(abstractActivityC3595j);
        this.f27786q.mo30872a(abstractActivityC3595j);
        boolean zM30884k = m30884k(abstractActivityC3595j);
        return this.f27787r.m30876b(abstractActivityC3595j, ComponentCallbacks2C4420d.m23165d(abstractActivityC3595j.getApplicationContext()), abstractActivityC3595j.mo14807s(), abstractActivityC3595j.m17264M(), zM30884k);
    }
}
