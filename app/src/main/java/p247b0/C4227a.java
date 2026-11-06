package p247b0;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import androidx.activity.AbstractC3325r;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.coroutines.jvm.internal.AbstractC6551b;
import kotlin.coroutines.jvm.internal.AbstractC6553d;
import kotlin.coroutines.jvm.internal.AbstractC6562m;
import p160R6.AbstractC2276h;
import p160R6.AbstractC2284p;
import p160R6.C2267A;
import p160R6.InterfaceC2275g;
import p169S6.AbstractC2370p;
import p205W6.InterfaceC2717e;
import p214X6.AbstractC2870b;
import p216Y.InterfaceC2911g;
import p295f7.InterfaceC6112a;
import p295f7.InterfaceC6127p;
import p295f7.InterfaceC6128q;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p305g7.AbstractC6233o;

/* JADX INFO: renamed from: b0.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4227a implements InterfaceC2911g {

    /* JADX INFO: renamed from: a */
    private final InterfaceC6127p f19830a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC6128q f19831b;

    /* JADX INFO: renamed from: c */
    private final Context f19832c;

    /* JADX INFO: renamed from: d */
    private final String f19833d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC2275g f19834e;

    /* JADX INFO: renamed from: f */
    private final Set f19835f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: b0.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a extends AbstractC6562m implements InterfaceC6127p {

        /* JADX INFO: renamed from: n */
        int f19836n;

        a(InterfaceC2717e interfaceC2717e) {
            super(2, interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
            return new a(interfaceC2717e);
        }

        @Override // p295f7.InterfaceC6127p
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object obj, InterfaceC2717e interfaceC2717e) {
            return ((a) create(obj, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            AbstractC2870b.m13422e();
            if (this.f19836n != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC2284p.m10703b(obj);
            return AbstractC6551b.m32017a(true);
        }
    }

    /* JADX INFO: renamed from: b0.a$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC6233o implements InterfaceC6112a {

        /* JADX INFO: renamed from: o */
        final /* synthetic */ Context f19837o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ String f19838p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Context context, String str) {
            super(0);
            this.f19837o = context;
            this.f19838p = str;
        }

        @Override // p295f7.InterfaceC6112a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final SharedPreferences mo1354c() {
            SharedPreferences sharedPreferences = this.f19837o.getSharedPreferences(this.f19838p, 0);
            AbstractC6232n.m31002d(sharedPreferences, "context.getSharedPrefere…me, Context.MODE_PRIVATE)");
            return sharedPreferences;
        }
    }

    /* JADX INFO: renamed from: b0.a$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class c {

        /* JADX INFO: renamed from: a */
        public static final c f19839a = new c();

        private c() {
        }

        /* JADX INFO: renamed from: a */
        public static final boolean m22210a(Context context, String str) {
            AbstractC6232n.m31003e(context, "context");
            AbstractC6232n.m31003e(str, "name");
            return context.deleteSharedPreferences(str);
        }
    }

    /* JADX INFO: renamed from: b0.a$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class d extends AbstractC6553d {

        /* JADX INFO: renamed from: n */
        Object f19840n;

        /* JADX INFO: renamed from: o */
        /* synthetic */ Object f19841o;

        /* JADX INFO: renamed from: q */
        int f19843q;

        d(InterfaceC2717e interfaceC2717e) {
            super(interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            this.f19841o = obj;
            this.f19843q |= Integer.MIN_VALUE;
            return C4227a.this.mo13516b(null, this);
        }
    }

    private C4227a(InterfaceC6112a interfaceC6112a, Set set, InterfaceC6127p interfaceC6127p, InterfaceC6128q interfaceC6128q, Context context, String str) {
        this.f19830a = interfaceC6127p;
        this.f19831b = interfaceC6128q;
        this.f19832c = context;
        this.f19833d = str;
        this.f19834e = AbstractC2276h.m10687b(interfaceC6112a);
        this.f19835f = set == AbstractC4228b.m22211a() ? null : AbstractC2370p.m11092n0(set);
    }

    /* JADX INFO: renamed from: d */
    private final void m22204d(Context context, String str) {
        if (Build.VERSION.SDK_INT >= 24) {
            c.m22210a(context, str);
            return;
        }
        File fileM22207g = m22207g(context, str);
        File fileM22206f = m22206f(fileM22207g);
        fileM22207g.delete();
        fileM22206f.delete();
    }

    /* JADX INFO: renamed from: e */
    private final SharedPreferences m22205e() {
        return (SharedPreferences) this.f19834e.getValue();
    }

    /* JADX INFO: renamed from: f */
    private final File m22206f(File file) {
        return new File(file.getPath() + ".bak");
    }

    /* JADX INFO: renamed from: g */
    private final File m22207g(Context context, String str) {
        return new File(new File(context.getApplicationInfo().dataDir, "shared_prefs"), str + ".xml");
    }

    @Override // p216Y.InterfaceC2911g
    /* JADX INFO: renamed from: a */
    public Object mo13515a(Object obj, InterfaceC2717e interfaceC2717e) {
        return this.f19831b.mo2553e(new C4229c(m22205e(), this.f19835f), obj, interfaceC2717e);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p216Y.InterfaceC2911g
    /* JADX INFO: renamed from: b */
    public Object mo13516b(Object obj, InterfaceC2717e interfaceC2717e) {
        d dVar;
        C4227a c4227a;
        if (interfaceC2717e instanceof d) {
            dVar = (d) interfaceC2717e;
            int i8 = dVar.f19843q;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                dVar.f19843q = i8 - Integer.MIN_VALUE;
            } else {
                dVar = new d(interfaceC2717e);
            }
        } else {
            dVar = new d(interfaceC2717e);
        }
        Object objInvoke = dVar.f19841o;
        Object objE = AbstractC2870b.m13422e();
        int i9 = dVar.f19843q;
        boolean z8 = true;
        if (i9 == 0) {
            AbstractC2284p.m10703b(objInvoke);
            InterfaceC6127p interfaceC6127p = this.f19830a;
            dVar.f19840n = this;
            dVar.f19843q = 1;
            objInvoke = interfaceC6127p.invoke(obj, dVar);
            if (objInvoke == objE) {
                return objE;
            }
            c4227a = this;
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c4227a = (C4227a) dVar.f19840n;
            AbstractC2284p.m10703b(objInvoke);
        }
        if (!((Boolean) objInvoke).booleanValue()) {
            return AbstractC6551b.m32017a(false);
        }
        Set set = c4227a.f19835f;
        if (set == null) {
            Map<String, ?> all = c4227a.m22205e().getAll();
            AbstractC6232n.m31002d(all, "sharedPrefs.all");
            if (all.isEmpty()) {
                z8 = false;
            }
        } else {
            SharedPreferences sharedPreferencesM22205e = c4227a.m22205e();
            if (AbstractC3325r.m14835a(set) && set.isEmpty()) {
                z8 = false;
            } else {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    if (sharedPreferencesM22205e.contains((String) it.next())) {
                    }
                }
                z8 = false;
            }
        }
        return AbstractC6551b.m32017a(z8);
    }

    @Override // p216Y.InterfaceC2911g
    /* JADX INFO: renamed from: c */
    public Object mo13517c(InterfaceC2717e interfaceC2717e) throws IOException {
        Context context;
        String str;
        SharedPreferences.Editor editorEdit = m22205e().edit();
        Set set = this.f19835f;
        if (set == null) {
            editorEdit.clear();
        } else {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                editorEdit.remove((String) it.next());
            }
        }
        if (!editorEdit.commit()) {
            throw new IOException("Unable to delete migrated keys from SharedPreferences.");
        }
        if (m22205e().getAll().isEmpty() && (context = this.f19832c) != null && (str = this.f19833d) != null) {
            m22204d(context, str);
        }
        Set set2 = this.f19835f;
        if (set2 != null) {
            set2.clear();
        }
        return C2267A.f9604a;
    }

    public /* synthetic */ C4227a(Context context, String str, Set set, InterfaceC6127p interfaceC6127p, InterfaceC6128q interfaceC6128q, int i8, AbstractC6226h abstractC6226h) {
        this(context, str, (i8 & 4) != 0 ? AbstractC4228b.m22211a() : set, (i8 & 8) != 0 ? new a(null) : interfaceC6127p, interfaceC6128q);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C4227a(Context context, String str, Set set, InterfaceC6127p interfaceC6127p, InterfaceC6128q interfaceC6128q) {
        this(new b(context, str), set, interfaceC6127p, interfaceC6128q, context, str);
        AbstractC6232n.m31003e(context, "context");
        AbstractC6232n.m31003e(str, "sharedPreferencesName");
        AbstractC6232n.m31003e(set, "keysToMigrate");
        AbstractC6232n.m31003e(interfaceC6127p, "shouldRunMigration");
        AbstractC6232n.m31003e(interfaceC6128q, "migrate");
    }
}
