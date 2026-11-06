package p370n7;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p169S6.AbstractC2370p;
import p295f7.InterfaceC6123l;
import p305g7.AbstractC6232n;
import p379o7.AbstractC6817n;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: n7.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6751l extends AbstractC6750k {

    /* JADX INFO: renamed from: n7.l$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a implements Iterable {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ InterfaceC6743d f29566n;

        public a(InterfaceC6743d interfaceC6743d) {
            this.f29566n = interfaceC6743d;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return this.f29566n.iterator();
        }
    }

    /* JADX INFO: renamed from: e */
    public static Iterable m32382e(InterfaceC6743d interfaceC6743d) {
        AbstractC6232n.m31003e(interfaceC6743d, "<this>");
        return new a(interfaceC6743d);
    }

    /* JADX INFO: renamed from: f */
    public static InterfaceC6743d m32383f(InterfaceC6743d interfaceC6743d, int i8) {
        AbstractC6232n.m31003e(interfaceC6743d, "<this>");
        if (i8 >= 0) {
            if (i8 == 0) {
                return interfaceC6743d;
            }
            return interfaceC6743d instanceof InterfaceC6742c ? ((InterfaceC6742c) interfaceC6743d).mo32370a(i8) : new C6741b(interfaceC6743d, i8);
        }
        throw new IllegalArgumentException(("Requested element count " + i8 + " is less than zero.").toString());
    }

    /* JADX INFO: renamed from: g */
    public static final Appendable m32384g(InterfaceC6743d interfaceC6743d, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i8, CharSequence charSequence4, InterfaceC6123l interfaceC6123l) throws IOException {
        AbstractC6232n.m31003e(interfaceC6743d, "<this>");
        AbstractC6232n.m31003e(appendable, "buffer");
        AbstractC6232n.m31003e(charSequence, "separator");
        AbstractC6232n.m31003e(charSequence2, "prefix");
        AbstractC6232n.m31003e(charSequence3, "postfix");
        AbstractC6232n.m31003e(charSequence4, "truncated");
        appendable.append(charSequence2);
        int i9 = 0;
        for (Object obj : interfaceC6743d) {
            i9++;
            if (i9 > 1) {
                appendable.append(charSequence);
            }
            if (i8 >= 0 && i9 > i8) {
                break;
            }
            AbstractC6817n.m32598a(appendable, obj, interfaceC6123l);
        }
        if (i8 >= 0 && i9 > i8) {
            appendable.append(charSequence4);
        }
        appendable.append(charSequence3);
        return appendable;
    }

    /* JADX INFO: renamed from: h */
    public static final String m32385h(InterfaceC6743d interfaceC6743d, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i8, CharSequence charSequence4, InterfaceC6123l interfaceC6123l) {
        AbstractC6232n.m31003e(interfaceC6743d, "<this>");
        AbstractC6232n.m31003e(charSequence, "separator");
        AbstractC6232n.m31003e(charSequence2, "prefix");
        AbstractC6232n.m31003e(charSequence3, "postfix");
        AbstractC6232n.m31003e(charSequence4, "truncated");
        return ((StringBuilder) m32384g(interfaceC6743d, new StringBuilder(), charSequence, charSequence2, charSequence3, i8, charSequence4, interfaceC6123l)).toString();
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ String m32386i(InterfaceC6743d interfaceC6743d, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i8, CharSequence charSequence4, InterfaceC6123l interfaceC6123l, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i9 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i9 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i9 & 8) != 0) {
            i8 = -1;
        }
        if ((i9 & 16) != 0) {
            charSequence4 = "...";
        }
        if ((i9 & 32) != 0) {
            interfaceC6123l = null;
        }
        CharSequence charSequence5 = charSequence4;
        InterfaceC6123l interfaceC6123l2 = interfaceC6123l;
        return m32385h(interfaceC6743d, charSequence, charSequence2, charSequence3, i8, charSequence5, interfaceC6123l2);
    }

    /* JADX INFO: renamed from: j */
    public static InterfaceC6743d m32387j(InterfaceC6743d interfaceC6743d, InterfaceC6123l interfaceC6123l) {
        AbstractC6232n.m31003e(interfaceC6743d, "<this>");
        AbstractC6232n.m31003e(interfaceC6123l, "transform");
        return new C6752m(interfaceC6743d, interfaceC6123l);
    }

    /* JADX INFO: renamed from: k */
    public static List m32388k(InterfaceC6743d interfaceC6743d) {
        AbstractC6232n.m31003e(interfaceC6743d, "<this>");
        Iterator it = interfaceC6743d.iterator();
        if (!it.hasNext()) {
            return AbstractC2370p.m11036j();
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return AbstractC2370p.m11030d(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
