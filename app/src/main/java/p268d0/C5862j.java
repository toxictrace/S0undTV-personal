package p268d0;

import androidx.datastore.preferences.protobuf.AbstractC3524f;
import androidx.datastore.preferences.protobuf.AbstractC3545t;
import com.s0und.s0undtv.model.AppRelease;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.joda.time.DateTimeConstants;
import p160R6.C2267A;
import p160R6.C2280l;
import p169S6.AbstractC2370p;
import p205W6.InterfaceC2717e;
import p216Y.C2908d;
import p235a0.InterfaceC3134c;
import p257c0.AbstractC4319d;
import p257c0.C4321f;
import p257c0.C4322g;
import p257c0.C4323h;
import p276d8.InterfaceC5922f;
import p276d8.InterfaceC5924g;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: d0.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5862j implements InterfaceC3134c {

    /* JADX INFO: renamed from: a */
    public static final C5862j f26284a = new C5862j();

    /* JADX INFO: renamed from: d0.j$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f26285a;

        static {
            int[] iArr = new int[C4323h.b.values().length];
            try {
                iArr[C4323h.b.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C4323h.b.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C4323h.b.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[C4323h.b.INTEGER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[C4323h.b.LONG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[C4323h.b.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[C4323h.b.STRING_SET.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[C4323h.b.BYTES.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[C4323h.b.VALUE_NOT_SET.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            f26285a = iArr;
        }
    }

    private C5862j() {
    }

    /* JADX INFO: renamed from: d */
    private final void m29416d(String str, C4323h c4323h, C5855c c5855c) throws C2908d {
        C4323h.b bVarM22697g0 = c4323h.m22697g0();
        switch (bVarM22697g0 == null ? -1 : a.f26285a[bVarM22697g0.ordinal()]) {
            case AppRelease.NO_UPDATE /* -1 */:
                throw new C2908d("Value case is null.", null, 2, null);
            case 0:
            default:
                throw new C2280l();
            case 1:
                c5855c.m29394i(AbstractC5860h.m29406a(str), Boolean.valueOf(c4323h.m22689X()));
                return;
            case 2:
                c5855c.m29394i(AbstractC5860h.m29409d(str), Float.valueOf(c4323h.m22692b0()));
                return;
            case 3:
                c5855c.m29394i(AbstractC5860h.m29408c(str), Double.valueOf(c4323h.m22691a0()));
                return;
            case 4:
                c5855c.m29394i(AbstractC5860h.m29410e(str), Integer.valueOf(c4323h.m22693c0()));
                return;
            case 5:
                c5855c.m29394i(AbstractC5860h.m29411f(str), Long.valueOf(c4323h.m22694d0()));
                return;
            case 6:
                AbstractC5858f.a aVarM29412g = AbstractC5860h.m29412g(str);
                String strM22695e0 = c4323h.m22695e0();
                AbstractC6232n.m31002d(strM22695e0, "value.string");
                c5855c.m29394i(aVarM29412g, strM22695e0);
                return;
            case 7:
                AbstractC5858f.a aVarM29413h = AbstractC5860h.m29413h(str);
                List listM22668T = c4323h.m22696f0().m22668T();
                AbstractC6232n.m31002d(listM22668T, "value.stringSet.stringsList");
                c5855c.m29394i(aVarM29413h, AbstractC2370p.m11093o0(listM22668T));
                return;
            case 8:
                AbstractC5858f.a aVarM29407b = AbstractC5860h.m29407b(str);
                byte[] bArrM16311y = c4323h.m22690Y().m16311y();
                AbstractC6232n.m31002d(bArrM16311y, "value.bytes.toByteArray()");
                c5855c.m29394i(aVarM29407b, bArrM16311y);
                return;
            case DateTimeConstants.SEPTEMBER /* 9 */:
                throw new C2908d("Value not set.", null, 2, null);
        }
    }

    /* JADX INFO: renamed from: f */
    private final C4323h m29417f(Object obj) {
        if (obj instanceof Boolean) {
            AbstractC3545t abstractC3545tM16788i = C4323h.m22680h0().m22701u(((Boolean) obj).booleanValue()).m16788i();
            AbstractC6232n.m31002d(abstractC3545tM16788i, "newBuilder().setBoolean(value).build()");
            return (C4323h) abstractC3545tM16788i;
        }
        if (obj instanceof Float) {
            AbstractC3545t abstractC3545tM16788i2 = C4323h.m22680h0().m22704y(((Number) obj).floatValue()).m16788i();
            AbstractC6232n.m31002d(abstractC3545tM16788i2, "newBuilder().setFloat(value).build()");
            return (C4323h) abstractC3545tM16788i2;
        }
        if (obj instanceof Double) {
            AbstractC3545t abstractC3545tM16788i3 = C4323h.m22680h0().m22703x(((Number) obj).doubleValue()).m16788i();
            AbstractC6232n.m31002d(abstractC3545tM16788i3, "newBuilder().setDouble(value).build()");
            return (C4323h) abstractC3545tM16788i3;
        }
        if (obj instanceof Integer) {
            AbstractC3545t abstractC3545tM16788i4 = C4323h.m22680h0().m22705z(((Number) obj).intValue()).m16788i();
            AbstractC6232n.m31002d(abstractC3545tM16788i4, "newBuilder().setInteger(value).build()");
            return (C4323h) abstractC3545tM16788i4;
        }
        if (obj instanceof Long) {
            AbstractC3545t abstractC3545tM16788i5 = C4323h.m22680h0().m22698A(((Number) obj).longValue()).m16788i();
            AbstractC6232n.m31002d(abstractC3545tM16788i5, "newBuilder().setLong(value).build()");
            return (C4323h) abstractC3545tM16788i5;
        }
        if (obj instanceof String) {
            AbstractC3545t abstractC3545tM16788i6 = C4323h.m22680h0().m22699B((String) obj).m16788i();
            AbstractC6232n.m31002d(abstractC3545tM16788i6, "newBuilder().setString(value).build()");
            return (C4323h) abstractC3545tM16788i6;
        }
        if (obj instanceof Set) {
            C4323h.a aVarM22680h0 = C4323h.m22680h0();
            C4322g.a aVarM22667U = C4322g.m22667U();
            AbstractC6232n.m31001c(obj, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
            AbstractC3545t abstractC3545tM16788i7 = aVarM22680h0.m22700C(aVarM22667U.m22669u((Set) obj)).m16788i();
            AbstractC6232n.m31002d(abstractC3545tM16788i7, "newBuilder().setStringSe…                ).build()");
            return (C4323h) abstractC3545tM16788i7;
        }
        if (obj instanceof byte[]) {
            AbstractC3545t abstractC3545tM16788i8 = C4323h.m22680h0().m22702w(AbstractC3524f.m16299l((byte[]) obj)).m16788i();
            AbstractC6232n.m31002d(abstractC3545tM16788i8, "newBuilder().setBytes(By….copyFrom(value)).build()");
            return (C4323h) abstractC3545tM16788i8;
        }
        throw new IllegalStateException("PreferencesSerializer does not support type: " + obj.getClass().getName());
    }

    @Override // p235a0.InterfaceC3134c
    /* JADX INFO: renamed from: b */
    public Object mo14259b(InterfaceC5924g interfaceC5924g, InterfaceC2717e interfaceC2717e) throws C2908d {
        C4321f c4321fM22652a = AbstractC4319d.f20177a.m22652a(interfaceC5924g.mo29649c1());
        C5855c c5855cM29405b = AbstractC5859g.m29405b(new AbstractC5858f.b[0]);
        Map mapM22660R = c4321fM22652a.m22660R();
        AbstractC6232n.m31002d(mapM22660R, "preferencesProto.preferencesMap");
        for (Map.Entry entry : mapM22660R.entrySet()) {
            String str = (String) entry.getKey();
            C4323h c4323h = (C4323h) entry.getValue();
            C5862j c5862j = f26284a;
            AbstractC6232n.m31002d(str, "name");
            AbstractC6232n.m31002d(c4323h, "value");
            c5862j.m29416d(str, c4323h, c5855cM29405b);
        }
        return c5855cM29405b.m29402d();
    }

    @Override // p235a0.InterfaceC3134c
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public AbstractC5858f mo14258a() {
        return AbstractC5859g.m29404a();
    }

    @Override // p235a0.InterfaceC3134c
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public Object mo14260c(AbstractC5858f abstractC5858f, InterfaceC5922f interfaceC5922f, InterfaceC2717e interfaceC2717e) {
        Map mapMo29388a = abstractC5858f.mo29388a();
        C4321f.a aVarM22658U = C4321f.m22658U();
        for (Map.Entry entry : mapMo29388a.entrySet()) {
            aVarM22658U.m22661u(((AbstractC5858f.a) entry.getKey()).m29403a(), m29417f(entry.getValue()));
        }
        ((C4321f) aVarM22658U.m16788i()).m16195h(interfaceC5922f.mo29627Z0());
        return C2267A.f9604a;
    }
}
