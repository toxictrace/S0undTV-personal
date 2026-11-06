package p105L5;

import android.support.v4.media.session.AbstractC3307b;
import com.google.gson.AbstractC5685t;
import com.google.gson.C5649a;
import com.google.gson.C5653e;
import com.google.gson.InterfaceC5686u;
import com.google.gson.reflect.TypeToken;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p096K5.InterfaceC1455a;
import p096K5.InterfaceC1458d;
import p096K5.InterfaceC1459e;
import p123N5.AbstractC1754a;
import p132O5.C1803a;
import p132O5.C1805c;

/* JADX INFO: renamed from: L5.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1553d implements InterfaceC5686u, Cloneable {

    /* JADX INFO: renamed from: t */
    public static final C1553d f6734t = new C1553d();

    /* JADX INFO: renamed from: n */
    private double f6735n = -1.0d;

    /* JADX INFO: renamed from: o */
    private int f6736o = 136;

    /* JADX INFO: renamed from: p */
    private boolean f6737p = true;

    /* JADX INFO: renamed from: q */
    private boolean f6738q;

    /* JADX INFO: renamed from: r */
    private List f6739r;

    /* JADX INFO: renamed from: s */
    private List f6740s;

    /* JADX INFO: renamed from: L5.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends AbstractC5685t {

        /* JADX INFO: renamed from: a */
        private volatile AbstractC5685t f6741a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ boolean f6742b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ boolean f6743c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ C5653e f6744d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ TypeToken f6745e;

        a(boolean z8, boolean z9, C5653e c5653e, TypeToken typeToken) {
            this.f6742b = z8;
            this.f6743c = z9;
            this.f6744d = c5653e;
            this.f6745e = typeToken;
        }

        /* JADX INFO: renamed from: e */
        private AbstractC5685t m7333e() {
            AbstractC5685t abstractC5685t = this.f6741a;
            if (abstractC5685t != null) {
                return abstractC5685t;
            }
            AbstractC5685t abstractC5685tM28158p = this.f6744d.m28158p(C1553d.this, this.f6745e);
            this.f6741a = abstractC5685tM28158p;
            return abstractC5685tM28158p;
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: b */
        public Object mo7334b(C1803a c1803a) throws IOException {
            if (!this.f6742b) {
                return m7333e().mo7334b(c1803a);
            }
            c1803a.mo8622l1();
            return null;
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: d */
        public void mo7335d(C1805c c1805c, Object obj) throws IOException {
            if (this.f6743c) {
                c1805c.mo8647Y();
            } else {
                m7333e().mo7335d(c1805c, obj);
            }
        }
    }

    public C1553d() {
        List list = Collections.EMPTY_LIST;
        this.f6739r = list;
        this.f6740s = list;
    }

    /* JADX INFO: renamed from: e */
    private static boolean m7325e(Class cls) {
        return cls.isMemberClass() && !AbstractC1754a.m8374n(cls);
    }

    /* JADX INFO: renamed from: g */
    private boolean m7326g(InterfaceC1458d interfaceC1458d) {
        if (interfaceC1458d != null) {
            return this.f6735n >= interfaceC1458d.value();
        }
        return true;
    }

    /* JADX INFO: renamed from: h */
    private boolean m7327h(InterfaceC1459e interfaceC1459e) {
        if (interfaceC1459e != null) {
            return this.f6735n < interfaceC1459e.value();
        }
        return true;
    }

    /* JADX INFO: renamed from: i */
    private boolean m7328i(InterfaceC1458d interfaceC1458d, InterfaceC1459e interfaceC1459e) {
        return m7326g(interfaceC1458d) && m7327h(interfaceC1459e);
    }

    @Override // com.google.gson.InterfaceC5686u
    /* JADX INFO: renamed from: a */
    public AbstractC5685t mo7329a(C5653e c5653e, TypeToken typeToken) {
        Class rawType = typeToken.getRawType();
        boolean zM7331c = m7331c(rawType, true);
        boolean zM7331c2 = m7331c(rawType, false);
        if (zM7331c || zM7331c2) {
            return new a(zM7331c2, zM7331c, c5653e, typeToken);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C1553d clone() {
        try {
            return (C1553d) super.clone();
        } catch (CloneNotSupportedException e9) {
            throw new AssertionError(e9);
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m7331c(Class cls, boolean z8) {
        if (this.f6735n != -1.0d && !m7328i((InterfaceC1458d) cls.getAnnotation(InterfaceC1458d.class), (InterfaceC1459e) cls.getAnnotation(InterfaceC1459e.class))) {
            return true;
        }
        if (!this.f6737p && m7325e(cls)) {
            return true;
        }
        if (!z8 && !Enum.class.isAssignableFrom(cls) && AbstractC1754a.m8372l(cls)) {
            return true;
        }
        Iterator it = (z8 ? this.f6739r : this.f6740s).iterator();
        if (!it.hasNext()) {
            return false;
        }
        AbstractC3307b.m14783a(it.next());
        throw null;
    }

    /* JADX INFO: renamed from: d */
    public boolean m7332d(Field field, boolean z8) {
        InterfaceC1455a interfaceC1455a;
        if ((this.f6736o & field.getModifiers()) != 0) {
            return true;
        }
        if ((this.f6735n != -1.0d && !m7328i((InterfaceC1458d) field.getAnnotation(InterfaceC1458d.class), (InterfaceC1459e) field.getAnnotation(InterfaceC1459e.class))) || field.isSynthetic()) {
            return true;
        }
        if ((this.f6738q && ((interfaceC1455a = (InterfaceC1455a) field.getAnnotation(InterfaceC1455a.class)) == null || (!z8 ? interfaceC1455a.deserialize() : interfaceC1455a.serialize()))) || m7331c(field.getType(), z8)) {
            return true;
        }
        List list = z8 ? this.f6739r : this.f6740s;
        if (list.isEmpty()) {
            return false;
        }
        new C5649a(field);
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            return false;
        }
        AbstractC3307b.m14783a(it.next());
        throw null;
    }
}
