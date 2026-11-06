package com.bumptech.glide;

import p348l3.C6571a;
import p348l3.InterfaceC6573c;
import p366n3.AbstractC6726l;

/* JADX INFO: renamed from: com.bumptech.glide.p */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4452p implements Cloneable {

    /* JADX INFO: renamed from: n */
    private InterfaceC6573c f20741n = C6571a.m32035b();

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final AbstractC4452p clone() {
        try {
            return (AbstractC4452p) super.clone();
        } catch (CloneNotSupportedException e9) {
            throw new RuntimeException(e9);
        }
    }

    /* JADX INFO: renamed from: b */
    final InterfaceC6573c m23343b() {
        return this.f20741n;
    }

    public boolean equals(Object obj) {
        if (obj instanceof AbstractC4452p) {
            return AbstractC6726l.m32308e(this.f20741n, ((AbstractC4452p) obj).f20741n);
        }
        return false;
    }

    public int hashCode() {
        InterfaceC6573c interfaceC6573c = this.f20741n;
        if (interfaceC6573c != null) {
            return interfaceC6573c.hashCode();
        }
        return 0;
    }
}
