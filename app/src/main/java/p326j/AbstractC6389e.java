package p326j;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.StateSet;

/* JADX INFO: renamed from: j.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6389e extends AbstractC6387c {

    /* JADX INFO: renamed from: A */
    private boolean f28329A;

    /* JADX INFO: renamed from: z */
    private a f28330z;

    /* JADX INFO: renamed from: j.e$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a extends AbstractC6387c.c {

        /* JADX INFO: renamed from: J */
        int[][] f28331J;

        a(a aVar, AbstractC6389e abstractC6389e, Resources resources) {
            super(aVar, abstractC6389e, resources);
            if (aVar != null) {
                this.f28331J = aVar.f28331J;
            } else {
                this.f28331J = new int[m31494f()][];
            }
        }

        /* JADX INFO: renamed from: A */
        int m31514A(int[] iArr) {
            int[][] iArr2 = this.f28331J;
            int iM31496h = m31496h();
            for (int i8 = 0; i8 < iM31496h; i8++) {
                if (StateSet.stateSetMatches(iArr2[i8], iArr)) {
                    return i8;
                }
            }
            return -1;
        }

        @Override // p326j.AbstractC6387c.c
        /* JADX INFO: renamed from: o */
        public void mo31503o(int i8, int i9) {
            super.mo31503o(i8, i9);
            int[][] iArr = new int[i9][];
            System.arraycopy(this.f28331J, 0, iArr, 0, i8);
            this.f28331J = iArr;
        }

        @Override // p326j.AbstractC6387c.c
        /* JADX INFO: renamed from: r */
        abstract void mo31474r();

        /* JADX INFO: renamed from: z */
        int m31515z(int[] iArr, Drawable drawable) {
            int iM31490a = m31490a(drawable);
            this.f28331J[iM31490a] = iArr;
            return iM31490a;
        }
    }

    AbstractC6389e(a aVar) {
        if (aVar != null) {
            mo31461h(aVar);
        }
    }

    @Override // p326j.AbstractC6387c, android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
        onStateChange(getState());
    }

    @Override // p326j.AbstractC6387c
    /* JADX INFO: renamed from: h */
    void mo31461h(AbstractC6387c.c cVar) {
        super.mo31461h(cVar);
        if (cVar instanceof a) {
            this.f28330z = (a) cVar;
        }
    }

    /* JADX INFO: renamed from: j */
    int[] m31513j(AttributeSet attributeSet) {
        int attributeCount = attributeSet.getAttributeCount();
        int[] iArr = new int[attributeCount];
        int i8 = 0;
        for (int i9 = 0; i9 < attributeCount; i9++) {
            int attributeNameResource = attributeSet.getAttributeNameResource(i9);
            if (attributeNameResource != 0 && attributeNameResource != 16842960 && attributeNameResource != 16843161) {
                int i10 = i8 + 1;
                if (!attributeSet.getAttributeBooleanValue(i9, false)) {
                    attributeNameResource = -attributeNameResource;
                }
                iArr[i8] = attributeNameResource;
                i8 = i10;
            }
        }
        return StateSet.trimStateSet(iArr, i8);
    }

    @Override // p326j.AbstractC6387c, android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f28329A && super.mutate() == this) {
            this.f28330z.mo31474r();
            this.f28329A = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected abstract boolean onStateChange(int[] iArr);
}
