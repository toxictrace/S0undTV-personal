package com.google.android.gms.internal.measurement;

import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.M4 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4617M4 implements InterfaceC4827k6 {

    /* JADX INFO: renamed from: a */
    private final AbstractC4608L4 f21030a;

    private C4617M4(AbstractC4608L4 abstractC4608L4) {
        byte[] bArr = AbstractC4808i5.f21381b;
        this.f21030a = abstractC4608L4;
        abstractC4608L4.f21021a = this;
    }

    /* JADX INFO: renamed from: L */
    public static C4617M4 m23808L(AbstractC4608L4 abstractC4608L4) {
        C4617M4 c4617m4 = abstractC4608L4.f21021a;
        return c4617m4 != null ? c4617m4 : new C4617M4(abstractC4608L4);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4827k6
    /* JADX INFO: renamed from: A */
    public final void mo23809A(int i8, List list, boolean z8) {
        int i9 = 0;
        if (!(list instanceof C4754c5)) {
            if (!z8) {
                while (i9 < list.size()) {
                    AbstractC4608L4 abstractC4608L4 = this.f21030a;
                    int iIntValue = ((Integer) list.get(i9)).intValue();
                    abstractC4608L4.mo23711k(i8, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i9++;
                }
                return;
            }
            AbstractC4608L4 abstractC4608L5 = this.f21030a;
            abstractC4608L5.mo23709i(i8, 2);
            int iM23771E = 0;
            for (int i10 = 0; i10 < list.size(); i10++) {
                int iIntValue2 = ((Integer) list.get(i10)).intValue();
                iM23771E += AbstractC4608L4.m23771E((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
            }
            abstractC4608L5.mo23724x(iM23771E);
            while (i9 < list.size()) {
                int iIntValue3 = ((Integer) list.get(i9)).intValue();
                abstractC4608L5.mo23724x((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i9++;
            }
            return;
        }
        C4754c5 c4754c5 = (C4754c5) list;
        if (!z8) {
            while (i9 < c4754c5.size()) {
                AbstractC4608L4 abstractC4608L6 = this.f21030a;
                int iM24443e = c4754c5.m24443e(i9);
                abstractC4608L6.mo23711k(i8, (iM24443e >> 31) ^ (iM24443e + iM24443e));
                i9++;
            }
            return;
        }
        AbstractC4608L4 abstractC4608L7 = this.f21030a;
        abstractC4608L7.mo23709i(i8, 2);
        int iM23771E2 = 0;
        for (int i11 = 0; i11 < c4754c5.size(); i11++) {
            int iM24443e2 = c4754c5.m24443e(i11);
            iM23771E2 += AbstractC4608L4.m23771E((iM24443e2 >> 31) ^ (iM24443e2 + iM24443e2));
        }
        abstractC4608L7.mo23724x(iM23771E2);
        while (i9 < c4754c5.size()) {
            int iM24443e3 = c4754c5.m24443e(i9);
            abstractC4608L7.mo23724x((iM24443e3 >> 31) ^ (iM24443e3 + iM24443e3));
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4827k6
    /* JADX INFO: renamed from: B */
    public final void mo23810B(int i8, int i9) {
        this.f21030a.mo23710j(i8, i9);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4827k6
    /* JADX INFO: renamed from: C */
    public final void mo23811C(int i8, int i9) {
        this.f21030a.mo23711k(i8, (i9 >> 31) ^ (i9 + i9));
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.measurement.InterfaceC4827k6
    /* JADX INFO: renamed from: D */
    public final void mo23812D(int i8, List list, boolean z8) {
        int i9 = 0;
        if (!z8) {
            while (i9 < list.size()) {
                this.f21030a.mo23715o(i8, ((Boolean) list.get(i9)).booleanValue());
                i9++;
            }
            return;
        }
        AbstractC4608L4 abstractC4608L4 = this.f21030a;
        abstractC4608L4.mo23709i(i8, 2);
        int i10 = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            ((Boolean) list.get(i11)).getClass();
            i10++;
        }
        abstractC4608L4.mo23724x(i10);
        while (i9 < list.size()) {
            abstractC4608L4.mo23722v(((Boolean) list.get(i9)).booleanValue() ? (byte) 1 : (byte) 0);
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4827k6
    /* JADX INFO: renamed from: E */
    public final void mo23813E(int i8, List list, boolean z8) {
        int i9 = 0;
        if (!(list instanceof C4754c5)) {
            if (!z8) {
                while (i9 < list.size()) {
                    this.f21030a.mo23712l(i8, ((Integer) list.get(i9)).intValue());
                    i9++;
                }
                return;
            }
            AbstractC4608L4 abstractC4608L4 = this.f21030a;
            abstractC4608L4.mo23709i(i8, 2);
            int i10 = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                ((Integer) list.get(i11)).getClass();
                i10 += 4;
            }
            abstractC4608L4.mo23724x(i10);
            while (i9 < list.size()) {
                abstractC4608L4.mo23725y(((Integer) list.get(i9)).intValue());
                i9++;
            }
            return;
        }
        C4754c5 c4754c5 = (C4754c5) list;
        if (!z8) {
            while (i9 < c4754c5.size()) {
                this.f21030a.mo23712l(i8, c4754c5.m24443e(i9));
                i9++;
            }
            return;
        }
        AbstractC4608L4 abstractC4608L5 = this.f21030a;
        abstractC4608L5.mo23709i(i8, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < c4754c5.size(); i13++) {
            c4754c5.m24443e(i13);
            i12 += 4;
        }
        abstractC4608L5.mo23724x(i12);
        while (i9 < c4754c5.size()) {
            abstractC4608L5.mo23725y(c4754c5.m24443e(i9));
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4827k6
    /* JADX INFO: renamed from: F */
    public final void mo23814F(int i8, Object obj, InterfaceC4618M5 interfaceC4618M5) {
        AbstractC4608L4 abstractC4608L4 = this.f21030a;
        abstractC4608L4.mo23709i(i8, 3);
        interfaceC4618M5.mo23640h((InterfaceC4519B5) obj, abstractC4608L4.f21021a);
        abstractC4608L4.mo23709i(i8, 4);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4827k6
    /* JADX INFO: renamed from: G */
    public final void mo23815G(int i8, boolean z8) {
        this.f21030a.mo23715o(i8, z8);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4827k6
    /* JADX INFO: renamed from: H */
    public final void mo23816H(int i8, long j8) {
        this.f21030a.mo23714n(i8, j8);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4827k6
    /* JADX INFO: renamed from: I */
    public final void mo23817I(int i8, List list, boolean z8) {
        int i9 = 0;
        if (!(list instanceof C4754c5)) {
            if (!z8) {
                while (i9 < list.size()) {
                    this.f21030a.mo23710j(i8, ((Integer) list.get(i9)).intValue());
                    i9++;
                }
                return;
            }
            AbstractC4608L4 abstractC4608L4 = this.f21030a;
            abstractC4608L4.mo23709i(i8, 2);
            int iM23772a = 0;
            for (int i10 = 0; i10 < list.size(); i10++) {
                iM23772a += AbstractC4608L4.m23772a(((Integer) list.get(i10)).intValue());
            }
            abstractC4608L4.mo23724x(iM23772a);
            while (i9 < list.size()) {
                abstractC4608L4.mo23723w(((Integer) list.get(i9)).intValue());
                i9++;
            }
            return;
        }
        C4754c5 c4754c5 = (C4754c5) list;
        if (!z8) {
            while (i9 < c4754c5.size()) {
                this.f21030a.mo23710j(i8, c4754c5.m24443e(i9));
                i9++;
            }
            return;
        }
        AbstractC4608L4 abstractC4608L5 = this.f21030a;
        abstractC4608L5.mo23709i(i8, 2);
        int iM23772a2 = 0;
        for (int i11 = 0; i11 < c4754c5.size(); i11++) {
            iM23772a2 += AbstractC4608L4.m23772a(c4754c5.m24443e(i11));
        }
        abstractC4608L5.mo23724x(iM23772a2);
        while (i9 < c4754c5.size()) {
            abstractC4608L5.mo23723w(c4754c5.m24443e(i9));
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4827k6
    /* JADX INFO: renamed from: J */
    public final void mo23818J(int i8, List list, boolean z8) {
        int i9 = 0;
        if (!(list instanceof C4754c5)) {
            if (!z8) {
                while (i9 < list.size()) {
                    this.f21030a.mo23710j(i8, ((Integer) list.get(i9)).intValue());
                    i9++;
                }
                return;
            }
            AbstractC4608L4 abstractC4608L4 = this.f21030a;
            abstractC4608L4.mo23709i(i8, 2);
            int iM23772a = 0;
            for (int i10 = 0; i10 < list.size(); i10++) {
                iM23772a += AbstractC4608L4.m23772a(((Integer) list.get(i10)).intValue());
            }
            abstractC4608L4.mo23724x(iM23772a);
            while (i9 < list.size()) {
                abstractC4608L4.mo23723w(((Integer) list.get(i9)).intValue());
                i9++;
            }
            return;
        }
        C4754c5 c4754c5 = (C4754c5) list;
        if (!z8) {
            while (i9 < c4754c5.size()) {
                this.f21030a.mo23710j(i8, c4754c5.m24443e(i9));
                i9++;
            }
            return;
        }
        AbstractC4608L4 abstractC4608L5 = this.f21030a;
        abstractC4608L5.mo23709i(i8, 2);
        int iM23772a2 = 0;
        for (int i11 = 0; i11 < c4754c5.size(); i11++) {
            iM23772a2 += AbstractC4608L4.m23772a(c4754c5.m24443e(i11));
        }
        abstractC4608L5.mo23724x(iM23772a2);
        while (i9 < c4754c5.size()) {
            abstractC4608L5.mo23723w(c4754c5.m24443e(i9));
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4827k6
    /* JADX INFO: renamed from: K */
    public final void mo23819K(int i8, float f9) {
        this.f21030a.mo23712l(i8, Float.floatToRawIntBits(f9));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4827k6
    /* JADX INFO: renamed from: a */
    public final void mo23820a(int i8, AbstractC4563G4 abstractC4563G4) {
        this.f21030a.mo23717q(i8, abstractC4563G4);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4827k6
    /* JADX INFO: renamed from: b */
    public final void mo23821b(int i8, long j8) {
        this.f21030a.mo23714n(i8, j8);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4827k6
    /* JADX INFO: renamed from: c */
    public final void mo23822c(int i8, List list, boolean z8) {
        int i9 = 0;
        if (!(list instanceof C4871p5)) {
            if (!z8) {
                while (i9 < list.size()) {
                    this.f21030a.mo23713m(i8, ((Long) list.get(i9)).longValue());
                    i9++;
                }
                return;
            }
            AbstractC4608L4 abstractC4608L4 = this.f21030a;
            abstractC4608L4.mo23709i(i8, 2);
            int iM23772a = 0;
            for (int i10 = 0; i10 < list.size(); i10++) {
                iM23772a += AbstractC4608L4.m23772a(((Long) list.get(i10)).longValue());
            }
            abstractC4608L4.mo23724x(iM23772a);
            while (i9 < list.size()) {
                abstractC4608L4.mo23726z(((Long) list.get(i9)).longValue());
                i9++;
            }
            return;
        }
        C4871p5 c4871p5 = (C4871p5) list;
        if (!z8) {
            while (i9 < c4871p5.size()) {
                this.f21030a.mo23713m(i8, c4871p5.mo24608p(i9));
                i9++;
            }
            return;
        }
        AbstractC4608L4 abstractC4608L5 = this.f21030a;
        abstractC4608L5.mo23709i(i8, 2);
        int iM23772a2 = 0;
        for (int i11 = 0; i11 < c4871p5.size(); i11++) {
            iM23772a2 += AbstractC4608L4.m23772a(c4871p5.mo24608p(i11));
        }
        abstractC4608L5.mo23724x(iM23772a2);
        while (i9 < c4871p5.size()) {
            abstractC4608L5.mo23726z(c4871p5.mo24608p(i9));
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4827k6
    /* JADX INFO: renamed from: d */
    public final void mo23823d(int i8, int i9) {
        this.f21030a.mo23712l(i8, i9);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4827k6
    /* JADX INFO: renamed from: e */
    public final void mo23824e(int i8, List list, boolean z8) {
        int i9 = 0;
        if (!(list instanceof C4871p5)) {
            if (!z8) {
                while (i9 < list.size()) {
                    this.f21030a.mo23713m(i8, ((Long) list.get(i9)).longValue());
                    i9++;
                }
                return;
            }
            AbstractC4608L4 abstractC4608L4 = this.f21030a;
            abstractC4608L4.mo23709i(i8, 2);
            int iM23772a = 0;
            for (int i10 = 0; i10 < list.size(); i10++) {
                iM23772a += AbstractC4608L4.m23772a(((Long) list.get(i10)).longValue());
            }
            abstractC4608L4.mo23724x(iM23772a);
            while (i9 < list.size()) {
                abstractC4608L4.mo23726z(((Long) list.get(i9)).longValue());
                i9++;
            }
            return;
        }
        C4871p5 c4871p5 = (C4871p5) list;
        if (!z8) {
            while (i9 < c4871p5.size()) {
                this.f21030a.mo23713m(i8, c4871p5.mo24608p(i9));
                i9++;
            }
            return;
        }
        AbstractC4608L4 abstractC4608L5 = this.f21030a;
        abstractC4608L5.mo23709i(i8, 2);
        int iM23772a2 = 0;
        for (int i11 = 0; i11 < c4871p5.size(); i11++) {
            iM23772a2 += AbstractC4608L4.m23772a(c4871p5.mo24608p(i11));
        }
        abstractC4608L5.mo23724x(iM23772a2);
        while (i9 < c4871p5.size()) {
            abstractC4608L5.mo23726z(c4871p5.mo24608p(i9));
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4827k6
    /* JADX INFO: renamed from: f */
    public final void mo23825f(int i8, int i9) {
        this.f21030a.mo23712l(i8, i9);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4827k6
    /* JADX INFO: renamed from: g */
    public final void mo23826g(int i8, C4907t5 c4907t5, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            AbstractC4608L4 abstractC4608L4 = this.f21030a;
            abstractC4608L4.mo23709i(i8, 2);
            abstractC4608L4.mo23724x(C4916u5.m24979c(c4907t5, entry.getKey(), entry.getValue()));
            C4916u5.m24978b(abstractC4608L4, c4907t5, entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4827k6
    /* JADX INFO: renamed from: h */
    public final void mo23827h(int i8, Object obj, InterfaceC4618M5 interfaceC4618M5) {
        this.f21030a.mo23720t(i8, (InterfaceC4519B5) obj, interfaceC4618M5);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4827k6
    /* JADX INFO: renamed from: i */
    public final void mo23828i(int i8, long j8) {
        this.f21030a.mo23713m(i8, j8);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4827k6
    /* JADX INFO: renamed from: j */
    public final void mo23829j(int i8, List list, boolean z8) {
        int i9 = 0;
        if (!(list instanceof C4754c5)) {
            if (!z8) {
                while (i9 < list.size()) {
                    this.f21030a.mo23712l(i8, ((Integer) list.get(i9)).intValue());
                    i9++;
                }
                return;
            }
            AbstractC4608L4 abstractC4608L4 = this.f21030a;
            abstractC4608L4.mo23709i(i8, 2);
            int i10 = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                ((Integer) list.get(i11)).getClass();
                i10 += 4;
            }
            abstractC4608L4.mo23724x(i10);
            while (i9 < list.size()) {
                abstractC4608L4.mo23725y(((Integer) list.get(i9)).intValue());
                i9++;
            }
            return;
        }
        C4754c5 c4754c5 = (C4754c5) list;
        if (!z8) {
            while (i9 < c4754c5.size()) {
                this.f21030a.mo23712l(i8, c4754c5.m24443e(i9));
                i9++;
            }
            return;
        }
        AbstractC4608L4 abstractC4608L5 = this.f21030a;
        abstractC4608L5.mo23709i(i8, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < c4754c5.size(); i13++) {
            c4754c5.m24443e(i13);
            i12 += 4;
        }
        abstractC4608L5.mo23724x(i12);
        while (i9 < c4754c5.size()) {
            abstractC4608L5.mo23725y(c4754c5.m24443e(i9));
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4827k6
    /* JADX INFO: renamed from: k */
    public final void mo23830k(int i8, List list, boolean z8) {
        int i9 = 0;
        if (!(list instanceof C4871p5)) {
            if (!z8) {
                while (i9 < list.size()) {
                    this.f21030a.mo23714n(i8, ((Long) list.get(i9)).longValue());
                    i9++;
                }
                return;
            }
            AbstractC4608L4 abstractC4608L4 = this.f21030a;
            abstractC4608L4.mo23709i(i8, 2);
            int i10 = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                ((Long) list.get(i11)).getClass();
                i10 += 8;
            }
            abstractC4608L4.mo23724x(i10);
            while (i9 < list.size()) {
                abstractC4608L4.mo23704A(((Long) list.get(i9)).longValue());
                i9++;
            }
            return;
        }
        C4871p5 c4871p5 = (C4871p5) list;
        if (!z8) {
            while (i9 < c4871p5.size()) {
                this.f21030a.mo23714n(i8, c4871p5.mo24608p(i9));
                i9++;
            }
            return;
        }
        AbstractC4608L4 abstractC4608L5 = this.f21030a;
        abstractC4608L5.mo23709i(i8, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < c4871p5.size(); i13++) {
            c4871p5.mo24608p(i13);
            i12 += 8;
        }
        abstractC4608L5.mo23724x(i12);
        while (i9 < c4871p5.size()) {
            abstractC4608L5.mo23704A(c4871p5.mo24608p(i9));
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4827k6
    /* JADX INFO: renamed from: l */
    public final void mo23831l(int i8, long j8) {
        this.f21030a.mo23713m(i8, j8);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4827k6
    /* JADX INFO: renamed from: m */
    public final void mo23832m(int i8, long j8) {
        this.f21030a.mo23713m(i8, (j8 >> 63) ^ (j8 + j8));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4827k6
    /* JADX INFO: renamed from: n */
    public final void mo23833n(int i8, List list, boolean z8) {
        int i9 = 0;
        if (!(list instanceof C4871p5)) {
            if (!z8) {
                while (i9 < list.size()) {
                    this.f21030a.mo23714n(i8, ((Long) list.get(i9)).longValue());
                    i9++;
                }
                return;
            }
            AbstractC4608L4 abstractC4608L4 = this.f21030a;
            abstractC4608L4.mo23709i(i8, 2);
            int i10 = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                ((Long) list.get(i11)).getClass();
                i10 += 8;
            }
            abstractC4608L4.mo23724x(i10);
            while (i9 < list.size()) {
                abstractC4608L4.mo23704A(((Long) list.get(i9)).longValue());
                i9++;
            }
            return;
        }
        C4871p5 c4871p5 = (C4871p5) list;
        if (!z8) {
            while (i9 < c4871p5.size()) {
                this.f21030a.mo23714n(i8, c4871p5.mo24608p(i9));
                i9++;
            }
            return;
        }
        AbstractC4608L4 abstractC4608L5 = this.f21030a;
        abstractC4608L5.mo23709i(i8, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < c4871p5.size(); i13++) {
            c4871p5.mo24608p(i13);
            i12 += 8;
        }
        abstractC4608L5.mo23724x(i12);
        while (i9 < c4871p5.size()) {
            abstractC4608L5.mo23704A(c4871p5.mo24608p(i9));
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4827k6
    /* JADX INFO: renamed from: o */
    public final void mo23834o(int i8) {
        this.f21030a.mo23709i(i8, 3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4827k6
    /* JADX INFO: renamed from: p */
    public final void mo23835p(int i8, int i9) {
        this.f21030a.mo23710j(i8, i9);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4827k6
    /* JADX INFO: renamed from: q */
    public final void mo23836q(int i8, List list, boolean z8) {
        int i9 = 0;
        if (!(list instanceof C4754c5)) {
            if (!z8) {
                while (i9 < list.size()) {
                    this.f21030a.mo23711k(i8, ((Integer) list.get(i9)).intValue());
                    i9++;
                }
                return;
            }
            AbstractC4608L4 abstractC4608L4 = this.f21030a;
            abstractC4608L4.mo23709i(i8, 2);
            int iM23771E = 0;
            for (int i10 = 0; i10 < list.size(); i10++) {
                iM23771E += AbstractC4608L4.m23771E(((Integer) list.get(i10)).intValue());
            }
            abstractC4608L4.mo23724x(iM23771E);
            while (i9 < list.size()) {
                abstractC4608L4.mo23724x(((Integer) list.get(i9)).intValue());
                i9++;
            }
            return;
        }
        C4754c5 c4754c5 = (C4754c5) list;
        if (!z8) {
            while (i9 < c4754c5.size()) {
                this.f21030a.mo23711k(i8, c4754c5.m24443e(i9));
                i9++;
            }
            return;
        }
        AbstractC4608L4 abstractC4608L5 = this.f21030a;
        abstractC4608L5.mo23709i(i8, 2);
        int iM23771E2 = 0;
        for (int i11 = 0; i11 < c4754c5.size(); i11++) {
            iM23771E2 += AbstractC4608L4.m23771E(c4754c5.m24443e(i11));
        }
        abstractC4608L5.mo23724x(iM23771E2);
        while (i9 < c4754c5.size()) {
            abstractC4608L5.mo23724x(c4754c5.m24443e(i9));
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4827k6
    /* JADX INFO: renamed from: r */
    public final void mo23837r(int i8) {
        this.f21030a.mo23709i(i8, 4);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4827k6
    /* JADX INFO: renamed from: s */
    public final void mo23838s(int i8, List list, boolean z8) {
        int i9 = 0;
        if (!z8) {
            while (i9 < list.size()) {
                this.f21030a.mo23714n(i8, Double.doubleToRawLongBits(((Double) list.get(i9)).doubleValue()));
                i9++;
            }
            return;
        }
        AbstractC4608L4 abstractC4608L4 = this.f21030a;
        abstractC4608L4.mo23709i(i8, 2);
        int i10 = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            ((Double) list.get(i11)).getClass();
            i10 += 8;
        }
        abstractC4608L4.mo23724x(i10);
        while (i9 < list.size()) {
            abstractC4608L4.mo23704A(Double.doubleToRawLongBits(((Double) list.get(i9)).doubleValue()));
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4827k6
    /* JADX INFO: renamed from: t */
    public final void mo23839t(int i8, List list) {
        for (int i9 = 0; i9 < list.size(); i9++) {
            this.f21030a.mo23717q(i8, (AbstractC4563G4) list.get(i9));
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4827k6
    /* JADX INFO: renamed from: u */
    public final void mo23840u(int i8, String str) {
        this.f21030a.mo23716p(i8, str);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4827k6
    /* JADX INFO: renamed from: v */
    public final void mo23841v(int i8, double d9) {
        this.f21030a.mo23714n(i8, Double.doubleToRawLongBits(d9));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4827k6
    /* JADX INFO: renamed from: w */
    public final void mo23842w(int i8, List list, boolean z8) {
        int i9 = 0;
        if (!(list instanceof C4871p5)) {
            if (!z8) {
                while (i9 < list.size()) {
                    AbstractC4608L4 abstractC4608L4 = this.f21030a;
                    long jLongValue = ((Long) list.get(i9)).longValue();
                    abstractC4608L4.mo23713m(i8, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                    i9++;
                }
                return;
            }
            AbstractC4608L4 abstractC4608L5 = this.f21030a;
            abstractC4608L5.mo23709i(i8, 2);
            int iM23772a = 0;
            for (int i10 = 0; i10 < list.size(); i10++) {
                long jLongValue2 = ((Long) list.get(i10)).longValue();
                iM23772a += AbstractC4608L4.m23772a((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
            }
            abstractC4608L5.mo23724x(iM23772a);
            while (i9 < list.size()) {
                long jLongValue3 = ((Long) list.get(i9)).longValue();
                abstractC4608L5.mo23726z((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
                i9++;
            }
            return;
        }
        C4871p5 c4871p5 = (C4871p5) list;
        if (!z8) {
            while (i9 < c4871p5.size()) {
                AbstractC4608L4 abstractC4608L6 = this.f21030a;
                long jMo24608p = c4871p5.mo24608p(i9);
                abstractC4608L6.mo23713m(i8, (jMo24608p >> 63) ^ (jMo24608p + jMo24608p));
                i9++;
            }
            return;
        }
        AbstractC4608L4 abstractC4608L7 = this.f21030a;
        abstractC4608L7.mo23709i(i8, 2);
        int iM23772a2 = 0;
        for (int i11 = 0; i11 < c4871p5.size(); i11++) {
            long jMo24608p2 = c4871p5.mo24608p(i11);
            iM23772a2 += AbstractC4608L4.m23772a((jMo24608p2 >> 63) ^ (jMo24608p2 + jMo24608p2));
        }
        abstractC4608L7.mo23724x(iM23772a2);
        while (i9 < c4871p5.size()) {
            long jMo24608p3 = c4871p5.mo24608p(i9);
            abstractC4608L7.mo23726z((jMo24608p3 >> 63) ^ (jMo24608p3 + jMo24608p3));
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4827k6
    /* JADX INFO: renamed from: x */
    public final void mo23843x(int i8, List list, boolean z8) {
        int i9 = 0;
        if (!z8) {
            while (i9 < list.size()) {
                this.f21030a.mo23712l(i8, Float.floatToRawIntBits(((Float) list.get(i9)).floatValue()));
                i9++;
            }
            return;
        }
        AbstractC4608L4 abstractC4608L4 = this.f21030a;
        abstractC4608L4.mo23709i(i8, 2);
        int i10 = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            ((Float) list.get(i11)).getClass();
            i10 += 4;
        }
        abstractC4608L4.mo23724x(i10);
        while (i9 < list.size()) {
            abstractC4608L4.mo23725y(Float.floatToRawIntBits(((Float) list.get(i9)).floatValue()));
            i9++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4827k6
    /* JADX INFO: renamed from: y */
    public final void mo23844y(int i8, int i9) {
        this.f21030a.mo23711k(i8, i9);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4827k6
    /* JADX INFO: renamed from: z */
    public final void mo23845z(int i8, List list) {
        for (int i9 = 0; i9 < list.size(); i9++) {
            this.f21030a.mo23716p(i8, (String) list.get(i9));
        }
    }
}
