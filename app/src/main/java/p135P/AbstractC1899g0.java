package p135P;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import p295f7.InterfaceC6123l;
import p370n7.InterfaceC6743d;

/* JADX INFO: renamed from: P.g0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1899g0 {

    /* JADX INFO: renamed from: P.g0$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a implements InterfaceC6743d {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ViewGroup f8208a;

        a(ViewGroup viewGroup) {
            this.f8208a = viewGroup;
        }

        @Override // p370n7.InterfaceC6743d
        public Iterator iterator() {
            return AbstractC1899g0.m9145c(this.f8208a);
        }
    }

    /* JADX INFO: renamed from: P.g0$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b implements InterfaceC6123l {

        /* JADX INFO: renamed from: n */
        public static final b f8209n = new b();

        b() {
        }

        @Override // p295f7.InterfaceC6123l
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Iterator mo103a(View view) {
            InterfaceC6743d interfaceC6743dM9143a;
            ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
            if (viewGroup == null || (interfaceC6743dM9143a = AbstractC1899g0.m9143a(viewGroup)) == null) {
                return null;
            }
            return interfaceC6743dM9143a.iterator();
        }
    }

    /* JADX INFO: renamed from: P.g0$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class c implements Iterator {

        /* JADX INFO: renamed from: n */
        private int f8210n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ ViewGroup f8211o;

        c(ViewGroup viewGroup) {
            this.f8211o = viewGroup;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public View next() {
            ViewGroup viewGroup = this.f8211o;
            int i8 = this.f8210n;
            this.f8210n = i8 + 1;
            View childAt = viewGroup.getChildAt(i8);
            if (childAt != null) {
                return childAt;
            }
            throw new IndexOutOfBoundsException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f8210n < this.f8211o.getChildCount();
        }

        @Override // java.util.Iterator
        public void remove() {
            ViewGroup viewGroup = this.f8211o;
            int i8 = this.f8210n - 1;
            this.f8210n = i8;
            viewGroup.removeViewAt(i8);
        }
    }

    /* JADX INFO: renamed from: P.g0$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class d implements InterfaceC6743d {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ViewGroup f8212a;

        public d(ViewGroup viewGroup) {
            this.f8212a = viewGroup;
        }

        @Override // p370n7.InterfaceC6743d
        public Iterator iterator() {
            return new C1874W(AbstractC1899g0.m9143a(this.f8212a).iterator(), b.f8209n);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final InterfaceC6743d m9143a(ViewGroup viewGroup) {
        return new a(viewGroup);
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC6743d m9144b(ViewGroup viewGroup) {
        return new d(viewGroup);
    }

    /* JADX INFO: renamed from: c */
    public static final Iterator m9145c(ViewGroup viewGroup) {
        return new c(viewGroup);
    }
}
