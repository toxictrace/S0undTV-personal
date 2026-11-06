package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.appcompat.view.menu.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3334a implements InterfaceC3341h {

    /* JADX INFO: renamed from: n */
    protected Context f13472n;

    /* JADX INFO: renamed from: o */
    protected Context f13473o;

    /* JADX INFO: renamed from: p */
    protected C3337d f13474p;

    /* JADX INFO: renamed from: q */
    protected LayoutInflater f13475q;

    /* JADX INFO: renamed from: r */
    protected LayoutInflater f13476r;

    /* JADX INFO: renamed from: s */
    private InterfaceC3341h.a f13477s;

    /* JADX INFO: renamed from: t */
    private int f13478t;

    /* JADX INFO: renamed from: u */
    private int f13479u;

    /* JADX INFO: renamed from: v */
    protected InterfaceC3342i f13480v;

    public AbstractC3334a(Context context, int i8, int i9) {
        this.f13472n = context;
        this.f13475q = LayoutInflater.from(context);
        this.f13478t = i8;
        this.f13479u = i9;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC3341h
    /* JADX INFO: renamed from: a */
    public void mo14884a(C3337d c3337d, boolean z8) {
        InterfaceC3341h.a aVar = this.f13477s;
        if (aVar != null) {
            aVar.mo15022a(c3337d, z8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.view.menu.InterfaceC3341h
    /* JADX INFO: renamed from: b */
    public void mo14885b(boolean z8) {
        ViewGroup viewGroup = (ViewGroup) this.f13480v;
        if (viewGroup == null) {
            return;
        }
        C3337d c3337d = this.f13474p;
        int i8 = 0;
        if (c3337d != null) {
            c3337d.m14965q();
            ArrayList arrayListM14933A = this.f13474p.m14933A();
            int size = arrayListM14933A.size();
            int i9 = 0;
            for (int i10 = 0; i10 < size; i10++) {
                C3338e c3338e = (C3338e) arrayListM14933A.get(i10);
                if (mo14897o(i9, c3338e)) {
                    View childAt = viewGroup.getChildAt(i9);
                    C3338e itemData = childAt instanceof InterfaceC3342i.a ? ((InterfaceC3342i.a) childAt).getItemData() : null;
                    View viewMo14896n = mo14896n(c3338e, childAt, viewGroup);
                    if (c3338e != itemData) {
                        viewMo14896n.setPressed(false);
                        viewMo14896n.jumpDrawablesToCurrentState();
                    }
                    if (viewMo14896n != childAt) {
                        m14887e(viewMo14896n, i9);
                    }
                    i9++;
                }
            }
            i8 = i9;
        }
        while (i8 < viewGroup.getChildCount()) {
            if (!mo14894l(viewGroup, i8)) {
                i8++;
            }
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC3341h
    /* JADX INFO: renamed from: d */
    public boolean mo14886d(C3337d c3337d, C3338e c3338e) {
        return false;
    }

    /* JADX INFO: renamed from: e */
    protected void m14887e(View view, int i8) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        ((ViewGroup) this.f13480v).addView(view, i8);
    }

    @Override // androidx.appcompat.view.menu.InterfaceC3341h
    /* JADX INFO: renamed from: f */
    public boolean mo14888f(C3337d c3337d, C3338e c3338e) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC3341h
    /* JADX INFO: renamed from: g */
    public void mo14889g(InterfaceC3341h.a aVar) {
        this.f13477s = aVar;
    }

    /* JADX INFO: renamed from: h */
    public abstract void mo14890h(C3338e c3338e, InterfaceC3342i.a aVar);

    @Override // androidx.appcompat.view.menu.InterfaceC3341h
    /* JADX INFO: renamed from: i */
    public void mo14891i(Context context, C3337d c3337d) {
        this.f13473o = context;
        this.f13476r = LayoutInflater.from(context);
        this.f13474p = c3337d;
    }

    /* JADX INFO: renamed from: j */
    public InterfaceC3342i.a m14892j(ViewGroup viewGroup) {
        return (InterfaceC3342i.a) this.f13475q.inflate(this.f13479u, viewGroup, false);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.appcompat.view.menu.InterfaceC3341h
    /* JADX INFO: renamed from: k */
    public boolean mo14893k(SubMenuC3344k subMenuC3344k) {
        InterfaceC3341h.a aVar = this.f13477s;
        C3337d c3337d = subMenuC3344k;
        if (aVar == null) {
            return false;
        }
        if (subMenuC3344k == null) {
            c3337d = this.f13474p;
        }
        return aVar.mo15023b(c3337d);
    }

    /* JADX INFO: renamed from: l */
    protected boolean mo14894l(ViewGroup viewGroup, int i8) {
        viewGroup.removeViewAt(i8);
        return true;
    }

    /* JADX INFO: renamed from: m */
    public InterfaceC3341h.a m14895m() {
        return this.f13477s;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: n */
    public View mo14896n(C3338e c3338e, View view, ViewGroup viewGroup) {
        InterfaceC3342i.a aVarM14892j = view instanceof InterfaceC3342i.a ? (InterfaceC3342i.a) view : m14892j(viewGroup);
        mo14890h(c3338e, aVarM14892j);
        return (View) aVarM14892j;
    }

    /* JADX INFO: renamed from: o */
    public abstract boolean mo14897o(int i8, C3338e c3338e);
}
