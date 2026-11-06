package p277e;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.lifecycle.AbstractC3816m;
import androidx.lifecycle.InterfaceC3818o;
import androidx.lifecycle.InterfaceC3820q;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import p018C.AbstractC0213b;
import p287f.AbstractC6047a;
import p334j7.AbstractC6502c;

/* JADX INFO: renamed from: e.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5950d {

    /* JADX INFO: renamed from: a */
    private final Map f26493a = new HashMap();

    /* JADX INFO: renamed from: b */
    final Map f26494b = new HashMap();

    /* JADX INFO: renamed from: c */
    private final Map f26495c = new HashMap();

    /* JADX INFO: renamed from: d */
    ArrayList f26496d = new ArrayList();

    /* JADX INFO: renamed from: e */
    final transient Map f26497e = new HashMap();

    /* JADX INFO: renamed from: f */
    final Map f26498f = new HashMap();

    /* JADX INFO: renamed from: g */
    final Bundle f26499g = new Bundle();

    /* JADX INFO: renamed from: e.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements InterfaceC3818o {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ String f26500n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ InterfaceC5948b f26501o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ AbstractC6047a f26502p;

        a(String str, InterfaceC5948b interfaceC5948b, AbstractC6047a abstractC6047a) {
            this.f26500n = str;
            this.f26501o = interfaceC5948b;
            this.f26502p = abstractC6047a;
        }

        @Override // androidx.lifecycle.InterfaceC3818o
        /* JADX INFO: renamed from: c */
        public void mo13172c(InterfaceC3820q interfaceC3820q, AbstractC3816m.a aVar) {
            if (!AbstractC3816m.a.ON_START.equals(aVar)) {
                if (AbstractC3816m.a.ON_STOP.equals(aVar)) {
                    AbstractC5950d.this.f26497e.remove(this.f26500n);
                    return;
                } else {
                    if (AbstractC3816m.a.ON_DESTROY.equals(aVar)) {
                        AbstractC5950d.this.m29881l(this.f26500n);
                        return;
                    }
                    return;
                }
            }
            AbstractC5950d.this.f26497e.put(this.f26500n, new d(this.f26501o, this.f26502p));
            if (AbstractC5950d.this.f26498f.containsKey(this.f26500n)) {
                Object obj = AbstractC5950d.this.f26498f.get(this.f26500n);
                AbstractC5950d.this.f26498f.remove(this.f26500n);
                this.f26501o.mo97a(obj);
            }
            C5947a c5947a = (C5947a) AbstractC5950d.this.f26499g.getParcelable(this.f26500n);
            if (c5947a != null) {
                AbstractC5950d.this.f26499g.remove(this.f26500n);
                this.f26501o.mo97a(this.f26502p.mo17440c(c5947a.m29867c(), c5947a.m29866a()));
            }
        }
    }

    /* JADX INFO: renamed from: e.d$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b extends AbstractC5949c {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f26504a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ AbstractC6047a f26505b;

        b(String str, AbstractC6047a abstractC6047a) {
            this.f26504a = str;
            this.f26505b = abstractC6047a;
        }

        @Override // p277e.AbstractC5949c
        /* JADX INFO: renamed from: b */
        public void mo17252b(Object obj, AbstractC0213b abstractC0213b) throws Exception {
            Integer num = (Integer) AbstractC5950d.this.f26494b.get(this.f26504a);
            if (num != null) {
                AbstractC5950d.this.f26496d.add(this.f26504a);
                try {
                    AbstractC5950d.this.mo14808f(num.intValue(), this.f26505b, obj, abstractC0213b);
                    return;
                } catch (Exception e9) {
                    AbstractC5950d.this.f26496d.remove(this.f26504a);
                    throw e9;
                }
            }
            throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + this.f26505b + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
        }

        @Override // p277e.AbstractC5949c
        /* JADX INFO: renamed from: c */
        public void mo17253c() {
            AbstractC5950d.this.m29881l(this.f26504a);
        }
    }

    /* JADX INFO: renamed from: e.d$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class c extends AbstractC5949c {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f26507a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ AbstractC6047a f26508b;

        c(String str, AbstractC6047a abstractC6047a) {
            this.f26507a = str;
            this.f26508b = abstractC6047a;
        }

        @Override // p277e.AbstractC5949c
        /* JADX INFO: renamed from: b */
        public void mo17252b(Object obj, AbstractC0213b abstractC0213b) throws Exception {
            Integer num = (Integer) AbstractC5950d.this.f26494b.get(this.f26507a);
            if (num != null) {
                AbstractC5950d.this.f26496d.add(this.f26507a);
                try {
                    AbstractC5950d.this.mo14808f(num.intValue(), this.f26508b, obj, abstractC0213b);
                    return;
                } catch (Exception e9) {
                    AbstractC5950d.this.f26496d.remove(this.f26507a);
                    throw e9;
                }
            }
            throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + this.f26508b + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
        }

        @Override // p277e.AbstractC5949c
        /* JADX INFO: renamed from: c */
        public void mo17253c() {
            AbstractC5950d.this.m29881l(this.f26507a);
        }
    }

    /* JADX INFO: renamed from: e.d$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class d {

        /* JADX INFO: renamed from: a */
        final InterfaceC5948b f26510a;

        /* JADX INFO: renamed from: b */
        final AbstractC6047a f26511b;

        d(InterfaceC5948b interfaceC5948b, AbstractC6047a abstractC6047a) {
            this.f26510a = interfaceC5948b;
            this.f26511b = abstractC6047a;
        }
    }

    /* JADX INFO: renamed from: e.d$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class e {

        /* JADX INFO: renamed from: a */
        final AbstractC3816m f26512a;

        /* JADX INFO: renamed from: b */
        private final ArrayList f26513b = new ArrayList();

        e(AbstractC3816m abstractC3816m) {
            this.f26512a = abstractC3816m;
        }

        /* JADX INFO: renamed from: a */
        void m29882a(InterfaceC3818o interfaceC3818o) {
            this.f26512a.mo19017a(interfaceC3818o);
            this.f26513b.add(interfaceC3818o);
        }

        /* JADX INFO: renamed from: b */
        void m29883b() {
            ArrayList arrayList = this.f26513b;
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj = arrayList.get(i8);
                i8++;
                this.f26512a.mo19019c((InterfaceC3818o) obj);
            }
            this.f26513b.clear();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m29871a(int i8, String str) {
        this.f26493a.put(Integer.valueOf(i8), str);
        this.f26494b.put(str, Integer.valueOf(i8));
    }

    /* JADX INFO: renamed from: d */
    private void m29872d(String str, int i8, Intent intent, d dVar) {
        if (dVar == null || dVar.f26510a == null || !this.f26496d.contains(str)) {
            this.f26498f.remove(str);
            this.f26499g.putParcelable(str, new C5947a(i8, intent));
        } else {
            dVar.f26510a.mo97a(dVar.f26511b.mo17440c(i8, intent));
            this.f26496d.remove(str);
        }
    }

    /* JADX INFO: renamed from: e */
    private int m29873e() {
        int iMo31841d = AbstractC6502c.f28681n.mo31841d(2147418112);
        while (true) {
            int i8 = iMo31841d + 65536;
            if (!this.f26493a.containsKey(Integer.valueOf(i8))) {
                return i8;
            }
            iMo31841d = AbstractC6502c.f28681n.mo31841d(2147418112);
        }
    }

    /* JADX INFO: renamed from: k */
    private void m29874k(String str) {
        if (((Integer) this.f26494b.get(str)) != null) {
            return;
        }
        m29871a(m29873e(), str);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m29875b(int i8, int i9, Intent intent) {
        String str = (String) this.f26493a.get(Integer.valueOf(i8));
        if (str == null) {
            return false;
        }
        m29872d(str, i9, intent, (d) this.f26497e.get(str));
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m29876c(int i8, Object obj) {
        InterfaceC5948b interfaceC5948b;
        String str = (String) this.f26493a.get(Integer.valueOf(i8));
        if (str == null) {
            return false;
        }
        d dVar = (d) this.f26497e.get(str);
        if (dVar == null || (interfaceC5948b = dVar.f26510a) == null) {
            this.f26499g.remove(str);
            this.f26498f.put(str, obj);
            return true;
        }
        if (!this.f26496d.remove(str)) {
            return true;
        }
        interfaceC5948b.mo97a(obj);
        return true;
    }

    /* JADX INFO: renamed from: f */
    public abstract void mo14808f(int i8, AbstractC6047a abstractC6047a, Object obj, AbstractC0213b abstractC0213b);

    /* JADX INFO: renamed from: g */
    public final void m29877g(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
        ArrayList<String> stringArrayList = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
        if (stringArrayList == null || integerArrayList == null) {
            return;
        }
        this.f26496d = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
        this.f26499g.putAll(bundle.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT"));
        for (int i8 = 0; i8 < stringArrayList.size(); i8++) {
            String str = stringArrayList.get(i8);
            if (this.f26494b.containsKey(str)) {
                Integer num = (Integer) this.f26494b.remove(str);
                if (!this.f26499g.containsKey(str)) {
                    this.f26493a.remove(num);
                }
            }
            m29871a(integerArrayList.get(i8).intValue(), stringArrayList.get(i8));
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m29878h(Bundle bundle) {
        bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(this.f26494b.values()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(this.f26494b.keySet()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(this.f26496d));
        bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) this.f26499g.clone());
    }

    /* JADX INFO: renamed from: i */
    public final AbstractC5949c m29879i(String str, InterfaceC3820q interfaceC3820q, AbstractC6047a abstractC6047a, InterfaceC5948b interfaceC5948b) {
        AbstractC3816m abstractC3816mMo14807s = interfaceC3820q.mo14807s();
        if (abstractC3816mMo14807s.mo19018b().m19025f(AbstractC3816m.b.STARTED)) {
            throw new IllegalStateException("LifecycleOwner " + interfaceC3820q + " is attempting to register while current state is " + abstractC3816mMo14807s.mo19018b() + ". LifecycleOwners must call register before they are STARTED.");
        }
        m29874k(str);
        e eVar = (e) this.f26495c.get(str);
        if (eVar == null) {
            eVar = new e(abstractC3816mMo14807s);
        }
        eVar.m29882a(new a(str, interfaceC5948b, abstractC6047a));
        this.f26495c.put(str, eVar);
        return new b(str, abstractC6047a);
    }

    /* JADX INFO: renamed from: j */
    public final AbstractC5949c m29880j(String str, AbstractC6047a abstractC6047a, InterfaceC5948b interfaceC5948b) {
        m29874k(str);
        this.f26497e.put(str, new d(interfaceC5948b, abstractC6047a));
        if (this.f26498f.containsKey(str)) {
            Object obj = this.f26498f.get(str);
            this.f26498f.remove(str);
            interfaceC5948b.mo97a(obj);
        }
        C5947a c5947a = (C5947a) this.f26499g.getParcelable(str);
        if (c5947a != null) {
            this.f26499g.remove(str);
            interfaceC5948b.mo97a(abstractC6047a.mo17440c(c5947a.m29867c(), c5947a.m29866a()));
        }
        return new c(str, abstractC6047a);
    }

    /* JADX INFO: renamed from: l */
    final void m29881l(String str) {
        Integer num;
        if (!this.f26496d.contains(str) && (num = (Integer) this.f26494b.remove(str)) != null) {
            this.f26493a.remove(num);
        }
        this.f26497e.remove(str);
        if (this.f26498f.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + this.f26498f.get(str));
            this.f26498f.remove(str);
        }
        if (this.f26499g.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + this.f26499g.getParcelable(str));
            this.f26499g.remove(str);
        }
        e eVar = (e) this.f26495c.get(str);
        if (eVar != null) {
            eVar.m29883b();
            this.f26495c.remove(str);
        }
    }
}
