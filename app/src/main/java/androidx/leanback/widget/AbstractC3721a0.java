package androidx.leanback.widget;

import android.support.v4.media.session.AbstractC3307b;
import android.util.Property;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: androidx.leanback.widget.a0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3721a0 {

    /* JADX INFO: renamed from: a */
    final List f16837a = new ArrayList(2);

    /* JADX INFO: renamed from: b */
    final List f16838b = new ArrayList(2);

    /* JADX INFO: renamed from: c */
    final List f16839c = new ArrayList(2);

    /* JADX INFO: renamed from: d */
    final List f16840d = new ArrayList(4);

    /* JADX INFO: renamed from: androidx.leanback.widget.a0$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a extends AbstractC3721a0 {
        a() {
        }

        @Override // androidx.leanback.widget.AbstractC3721a0
        /* JADX INFO: renamed from: a */
        Number mo18534a(AbstractC3719Z abstractC3719Z) {
            if (this.f16837a.size() != 2) {
                throw new RuntimeException("Must use two marker values for direct mapping");
            }
            if (((AbstractC3719Z.c) this.f16837a.get(0)).m18525a() != ((AbstractC3719Z.c) this.f16837a.get(1)).m18525a()) {
                throw new RuntimeException("Marker value must use same Property for direct mapping");
            }
            AbstractC3307b.m14783a(this.f16837a.get(0));
            throw null;
        }

        @Override // androidx.leanback.widget.AbstractC3721a0
        /* JADX INFO: renamed from: b */
        float mo18535b(AbstractC3719Z abstractC3719Z) {
            if (this.f16837a.size() <= 0) {
                return 1.0f;
            }
            AbstractC3307b.m14783a(this.f16837a.get(0));
            throw null;
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.a0$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC3721a0 {
        b() {
        }

        @Override // androidx.leanback.widget.AbstractC3721a0
        /* JADX INFO: renamed from: a */
        Number mo18534a(AbstractC3719Z abstractC3719Z) {
            if (this.f16837a.size() != 2) {
                throw new RuntimeException("Must use two marker values for direct mapping");
            }
            if (((AbstractC3719Z.c) this.f16837a.get(0)).m18525a() != ((AbstractC3719Z.c) this.f16837a.get(1)).m18525a()) {
                throw new RuntimeException("Marker value must use same Property for direct mapping");
            }
            int iM18524b = ((AbstractC3719Z.b) this.f16837a.get(0)).m18524b(abstractC3719Z);
            int iM18524b2 = ((AbstractC3719Z.b) this.f16837a.get(1)).m18524b(abstractC3719Z);
            if (iM18524b > iM18524b2) {
                iM18524b2 = iM18524b;
                iM18524b = iM18524b2;
            }
            Integer numM18521e = ((AbstractC3719Z.a) ((AbstractC3719Z.c) this.f16837a.get(0)).m18525a()).get(abstractC3719Z);
            if (numM18521e.intValue() < iM18524b) {
                return Integer.valueOf(iM18524b);
            }
            return numM18521e.intValue() > iM18524b2 ? Integer.valueOf(iM18524b2) : numM18521e;
        }

        @Override // androidx.leanback.widget.AbstractC3721a0
        /* JADX INFO: renamed from: b */
        float mo18535b(AbstractC3719Z abstractC3719Z) {
            float fMo18510f;
            int i8 = 0;
            int i9 = 0;
            int i10 = 0;
            int i11 = 0;
            while (i8 < this.f16837a.size()) {
                AbstractC3719Z.b bVar = (AbstractC3719Z.b) this.f16837a.get(i8);
                int iM18522f = ((AbstractC3719Z.a) bVar.m18525a()).m18522f();
                int iM18524b = bVar.m18524b(abstractC3719Z);
                int iM18509e = abstractC3719Z.m18509e(iM18522f);
                if (i8 == 0) {
                    if (iM18509e >= iM18524b) {
                        return 0.0f;
                    }
                } else {
                    if (i9 == iM18522f && i10 < iM18524b) {
                        throw new IllegalStateException("marker value of same variable must be descendant order");
                    }
                    if (iM18509e == Integer.MAX_VALUE) {
                        return m18536c((i10 - i11) / abstractC3719Z.mo18510f(), i8);
                    }
                    if (iM18509e >= iM18524b) {
                        if (i9 == iM18522f) {
                            fMo18510f = (i10 - iM18509e) / (i10 - iM18524b);
                        } else if (i11 != Integer.MIN_VALUE) {
                            i10 += iM18509e - i11;
                            fMo18510f = (i10 - iM18509e) / (i10 - iM18524b);
                        } else {
                            fMo18510f = 1.0f - ((iM18509e - iM18524b) / abstractC3719Z.mo18510f());
                        }
                        return m18536c(fMo18510f, i8);
                    }
                }
                i8++;
                i10 = iM18524b;
                i9 = iM18522f;
                i11 = iM18509e;
            }
            return 1.0f;
        }
    }

    AbstractC3721a0() {
    }

    /* JADX INFO: renamed from: a */
    abstract Number mo18534a(AbstractC3719Z abstractC3719Z);

    /* JADX INFO: renamed from: b */
    abstract float mo18535b(AbstractC3719Z abstractC3719Z);

    /* JADX INFO: renamed from: c */
    final float m18536c(float f9, int i8) {
        float size;
        float fFloatValue;
        if (this.f16837a.size() >= 3) {
            if (this.f16838b.size() == this.f16837a.size() - 1) {
                List list = this.f16839c;
                size = ((Float) list.get(list.size() - 1)).floatValue();
                f9 = (f9 * ((Float) this.f16838b.get(i8 - 1)).floatValue()) / size;
                if (i8 < 2) {
                    return f9;
                }
                fFloatValue = ((Float) this.f16839c.get(i8 - 2)).floatValue();
            } else {
                size = this.f16837a.size() - 1;
                f9 /= size;
                if (i8 >= 2) {
                    fFloatValue = i8 - 1;
                }
            }
            return f9 + (fFloatValue / size);
        }
        return f9;
    }

    /* JADX INFO: renamed from: d */
    public final void m18537d(AbstractC3719Z abstractC3719Z) {
        if (this.f16837a.size() < 2) {
            return;
        }
        if (this instanceof b) {
            abstractC3719Z.m18516l();
        } else {
            abstractC3719Z.m18515k();
        }
        Number numberMo18534a = null;
        float fMo18535b = 0.0f;
        boolean z8 = false;
        for (int i8 = 0; i8 < this.f16840d.size(); i8++) {
            AbstractC3723b0 abstractC3723b0 = (AbstractC3723b0) this.f16840d.get(i8);
            if (abstractC3723b0.mo18542b()) {
                if (numberMo18534a == null) {
                    numberMo18534a = mo18534a(abstractC3719Z);
                }
                abstractC3723b0.mo18541a(numberMo18534a);
            } else {
                if (!z8) {
                    fMo18535b = mo18535b(abstractC3719Z);
                    z8 = true;
                }
                abstractC3723b0.mo17724c(fMo18535b);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m18538e(AbstractC3719Z.c... cVarArr) {
        this.f16837a.clear();
        for (AbstractC3719Z.c cVar : cVarArr) {
            this.f16837a.add(cVar);
        }
    }

    /* JADX INFO: renamed from: f */
    public final AbstractC3721a0 m18539f(AbstractC3723b0 abstractC3723b0) {
        this.f16840d.add(abstractC3723b0);
        return this;
    }

    /* JADX INFO: renamed from: g */
    public final AbstractC3721a0 m18540g(Object obj, Property property) {
        this.f16840d.add(new AbstractC3723b0.a(obj, property));
        return this;
    }
}
