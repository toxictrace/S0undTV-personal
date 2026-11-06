package com.bumptech.glide;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p174T2.C2442m;
import p183U2.InterfaceC2529b;
import p183U2.InterfaceC2531d;
import p192V2.InterfaceC2601h;
import p301g3.C6194o;
import p301g3.InterfaceC6182c;
import p311h3.AbstractC6257a;
import p311h3.C6260d;
import p311h3.InterfaceC6258b;
import p330j3.C6471h;
import p339k3.C6528g;
import p339k3.InterfaceC6531j;
import p366n3.AbstractC6720f;
import p366n3.AbstractC6725k;
import p366n3.AbstractC6726l;

/* JADX INFO: renamed from: com.bumptech.glide.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class ComponentCallbacks2C4420d implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: B */
    private static volatile ComponentCallbacks2C4420d f20540B;

    /* JADX INFO: renamed from: C */
    private static volatile boolean f20541C;

    /* JADX INFO: renamed from: A */
    private final AbstractC6720f.b f20542A;

    /* JADX INFO: renamed from: n */
    private final C2442m f20543n;

    /* JADX INFO: renamed from: o */
    private final InterfaceC2531d f20544o;

    /* JADX INFO: renamed from: p */
    private final InterfaceC2601h f20545p;

    /* JADX INFO: renamed from: q */
    private final C4422f f20546q;

    /* JADX INFO: renamed from: r */
    private final InterfaceC2529b f20547r;

    /* JADX INFO: renamed from: s */
    private final C6194o f20548s;

    /* JADX INFO: renamed from: t */
    private final InterfaceC6182c f20549t;

    /* JADX INFO: renamed from: u */
    private final List f20550u = new ArrayList();

    /* JADX INFO: renamed from: v */
    private final b f20551v;

    /* JADX INFO: renamed from: w */
    private EnumC4425i f20552w;

    /* JADX INFO: renamed from: x */
    private boolean f20553x;

    /* JADX INFO: renamed from: y */
    private EnumC4425i f20554y;

    /* JADX INFO: renamed from: z */
    private EnumC4425i f20555z;

    /* JADX INFO: renamed from: com.bumptech.glide.d$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface b {
        C6471h build();
    }

    ComponentCallbacks2C4420d(Context context, C2442m c2442m, InterfaceC2601h interfaceC2601h, InterfaceC2531d interfaceC2531d, InterfaceC2529b interfaceC2529b, C6194o c6194o, InterfaceC6182c interfaceC6182c, int i8, b bVar, Map map, List list, List list2, AbstractC6257a abstractC6257a, C4423g c4423g) {
        EnumC4425i enumC4425i = EnumC4425i.NORMAL;
        this.f20552w = enumC4425i;
        this.f20555z = enumC4425i;
        this.f20542A = AbstractC6720f.m32284a(new AbstractC6720f.b() { // from class: com.bumptech.glide.c
            @Override // p366n3.AbstractC6720f.b
            public final Object get() {
                return ComponentCallbacks2C4420d.m23163a(this.f20539a);
            }
        });
        this.f20543n = c2442m;
        this.f20544o = interfaceC2531d;
        this.f20547r = interfaceC2529b;
        this.f20545p = interfaceC2601h;
        this.f20548s = c6194o;
        this.f20549t = interfaceC6182c;
        this.f20551v = bVar;
        c4423g.m23200a(C4421e.e.class);
        this.f20546q = new C4422f(context, interfaceC2529b, AbstractC4449m.m23310d(this, list2, abstractC6257a), new C6528g(), bVar, map, list, c2442m, c4423g, i8);
    }

    /* JADX INFO: renamed from: A */
    public static ComponentCallbacks2C4451o m23162A(View view) {
        return m23167m(view.getContext()).m30886g(view);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ c m23163a(ComponentCallbacks2C4420d componentCallbacks2C4420d) {
        componentCallbacks2C4420d.getClass();
        return new c();
    }

    /* JADX INFO: renamed from: b */
    static void m23164b(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        if (f20541C) {
            throw new IllegalStateException("Glide has been called recursively, this is probably an internal library error!");
        }
        f20541C = true;
        try {
            m23168n(context, generatedAppGlideModule);
        } finally {
            f20541C = false;
        }
    }

    /* JADX INFO: renamed from: d */
    public static ComponentCallbacks2C4420d m23165d(Context context) {
        if (f20540B == null) {
            GeneratedAppGlideModule generatedAppGlideModuleM23166e = m23166e(context.getApplicationContext());
            synchronized (ComponentCallbacks2C4420d.class) {
                try {
                    if (f20540B == null) {
                        m23164b(context, generatedAppGlideModuleM23166e);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f20540B;
    }

    /* JADX INFO: renamed from: e */
    private static GeneratedAppGlideModule m23166e(Context context) {
        try {
            return (GeneratedAppGlideModule) GeneratedAppGlideModuleImpl.class.getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext());
        } catch (ClassNotFoundException unused) {
            if (!Log.isLoggable("Glide", 5)) {
                return null;
            }
            Log.w("Glide", "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
            return null;
        } catch (IllegalAccessException e9) {
            m23172v(e9);
            return null;
        } catch (InstantiationException e10) {
            m23172v(e10);
            return null;
        } catch (NoSuchMethodException e11) {
            m23172v(e11);
            return null;
        } catch (InvocationTargetException e12) {
            m23172v(e12);
            return null;
        }
    }

    /* JADX INFO: renamed from: m */
    private static C6194o m23167m(Context context) {
        AbstractC6725k.m32303f(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return m23165d(context).m23182l();
    }

    /* JADX INFO: renamed from: n */
    private static void m23168n(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        m23169o(context, new C4421e(), generatedAppGlideModule);
    }

    /* JADX INFO: renamed from: o */
    private static void m23169o(Context context, C4421e c4421e, GeneratedAppGlideModule generatedAppGlideModule) {
        Context applicationContext = context.getApplicationContext();
        List listM31115b = Collections.EMPTY_LIST;
        if (generatedAppGlideModule == null || generatedAppGlideModule.mo23159c()) {
            listM31115b = new C6260d(applicationContext).m31115b();
        }
        if (generatedAppGlideModule != null && !generatedAppGlideModule.mo23155d().isEmpty()) {
            Set setMo23155d = generatedAppGlideModule.mo23155d();
            Iterator it = listM31115b.iterator();
            while (it.hasNext()) {
                InterfaceC6258b interfaceC6258b = (InterfaceC6258b) it.next();
                if (setMo23155d.contains(interfaceC6258b.getClass())) {
                    if (Log.isLoggable("Glide", 3)) {
                        Log.d("Glide", "AppGlideModule excludes manifest GlideModule: " + interfaceC6258b);
                    }
                    it.remove();
                }
            }
        }
        if (Log.isLoggable("Glide", 3)) {
            Iterator it2 = listM31115b.iterator();
            while (it2.hasNext()) {
                Log.d("Glide", "Discovered GlideModule from manifest: " + ((InterfaceC6258b) it2.next()).getClass());
            }
        }
        c4421e.m23190b(generatedAppGlideModule != null ? generatedAppGlideModule.mo23156e() : null);
        Iterator it3 = listM31115b.iterator();
        while (it3.hasNext()) {
            ((InterfaceC6258b) it3.next()).mo23221a(applicationContext, c4421e);
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.mo23158b(applicationContext, c4421e);
        }
        ComponentCallbacks2C4420d componentCallbacks2C4420dM23189a = c4421e.m23189a(applicationContext, listM31115b, generatedAppGlideModule);
        applicationContext.registerComponentCallbacks(componentCallbacks2C4420dM23189a);
        componentCallbacks2C4420dM23189a.m23170p();
        f20540B = componentCallbacks2C4420dM23189a;
    }

    /* JADX INFO: renamed from: p */
    private void m23170p() {
        if (this.f20554y != null) {
            Context applicationContext = m23179i().getApplicationContext();
            if ((applicationContext instanceof Application) || !Log.isLoggable("Glide", 5)) {
                ((Application) applicationContext).registerActivityLifecycleCallbacks((Application.ActivityLifecycleCallbacks) this.f20542A.get());
                return;
            }
            Log.w("Glide", "Glide requires an Application Context. You passed: " + applicationContext + ". This will disable setting memory category in background.");
        }
    }

    /* JADX INFO: renamed from: t */
    private void m23171t() {
        EnumC4425i enumC4425i = this.f20554y;
        if (enumC4425i == null || this.f20553x) {
            return;
        }
        this.f20553x = true;
        this.f20555z = m23185s(enumC4425i);
    }

    /* JADX INFO: renamed from: v */
    private static void m23172v(Exception exc) {
        throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", exc);
    }

    /* JADX INFO: renamed from: y */
    public static ComponentCallbacks2C4451o m23173y(Activity activity) {
        return m23174z(activity.getApplicationContext());
    }

    /* JADX INFO: renamed from: z */
    public static ComponentCallbacks2C4451o m23174z(Context context) {
        return m23167m(context).m30885f(context);
    }

    /* JADX INFO: renamed from: c */
    public void m23175c() {
        AbstractC6726l.m32305b();
        this.f20545p.m12282b();
        this.f20544o.mo12060b();
        this.f20547r.mo12052b();
    }

    /* JADX INFO: renamed from: f */
    public InterfaceC2529b m23176f() {
        return this.f20547r;
    }

    /* JADX INFO: renamed from: g */
    public InterfaceC2531d m23177g() {
        return this.f20544o;
    }

    /* JADX INFO: renamed from: h */
    InterfaceC6182c m23178h() {
        return this.f20549t;
    }

    /* JADX INFO: renamed from: i */
    public Context m23179i() {
        return this.f20546q.getBaseContext();
    }

    /* JADX INFO: renamed from: j */
    C4422f m23180j() {
        return this.f20546q;
    }

    /* JADX INFO: renamed from: k */
    public C4431l m23181k() {
        return this.f20546q.m23199i();
    }

    /* JADX INFO: renamed from: l */
    public C6194o m23182l() {
        return this.f20548s;
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        m23175c();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i8) {
        m23187w(i8);
        if (i8 > 20) {
            m23171t();
        }
    }

    /* JADX INFO: renamed from: q */
    void m23183q(ComponentCallbacks2C4451o componentCallbacks2C4451o) {
        synchronized (this.f20550u) {
            try {
                if (this.f20550u.contains(componentCallbacks2C4451o)) {
                    throw new IllegalStateException("Cannot register already registered manager");
                }
                this.f20550u.add(componentCallbacks2C4451o);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: r */
    boolean m23184r(InterfaceC6531j interfaceC6531j) {
        synchronized (this.f20550u) {
            try {
                Iterator it = this.f20550u.iterator();
                while (it.hasNext()) {
                    if (((ComponentCallbacks2C4451o) it.next()).m23330B(interfaceC6531j)) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public EnumC4425i m23185s(EnumC4425i enumC4425i) {
        AbstractC6726l.m32305b();
        this.f20545p.m12283c(enumC4425i.m23220f());
        this.f20544o.mo12061c(enumC4425i.m23220f());
        EnumC4425i enumC4425i2 = this.f20552w;
        this.f20552w = enumC4425i;
        return enumC4425i2;
    }

    /* JADX INFO: renamed from: u */
    void m23186u() {
        if (this.f20554y == null || !this.f20553x) {
            return;
        }
        this.f20553x = false;
        m23185s(this.f20555z);
    }

    /* JADX INFO: renamed from: w */
    public void m23187w(int i8) {
        AbstractC6726l.m32305b();
        synchronized (this.f20550u) {
            try {
                Iterator it = this.f20550u.iterator();
                while (it.hasNext()) {
                    ((ComponentCallbacks2C4451o) it.next()).onTrimMemory(i8);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f20545p.mo12274a(i8);
        this.f20544o.mo12059a(i8);
        this.f20547r.mo12051a(i8);
    }

    /* JADX INFO: renamed from: x */
    void m23188x(ComponentCallbacks2C4451o componentCallbacks2C4451o) {
        synchronized (this.f20550u) {
            try {
                if (!this.f20550u.contains(componentCallbacks2C4451o)) {
                    throw new IllegalStateException("Cannot unregister not yet registered manager");
                }
                this.f20550u.remove(componentCallbacks2C4451o);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.bumptech.glide.d$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    final class c implements Application.ActivityLifecycleCallbacks {
        private c() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            ComponentCallbacks2C4420d.this.m23186u();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }
}
