package p298g0;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;
import androidx.emoji2.text.C3561f;
import p126O.AbstractC1770h;

/* JADX INFO: renamed from: g0.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6166f {

    /* JADX INFO: renamed from: a */
    private final b f27725a;

    /* JADX INFO: renamed from: g0.f$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class a extends b {

        /* JADX INFO: renamed from: a */
        private final TextView f27726a;

        /* JADX INFO: renamed from: b */
        private final C6164d f27727b;

        /* JADX INFO: renamed from: c */
        private boolean f27728c = true;

        a(TextView textView) {
            this.f27726a = textView;
            this.f27727b = new C6164d(textView);
        }

        /* JADX INFO: renamed from: f */
        private InputFilter[] m30779f(InputFilter[] inputFilterArr) {
            int length = inputFilterArr.length;
            for (InputFilter inputFilter : inputFilterArr) {
                if (inputFilter == this.f27727b) {
                    return inputFilterArr;
                }
            }
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length + 1];
            System.arraycopy(inputFilterArr, 0, inputFilterArr2, 0, length);
            inputFilterArr2[length] = this.f27727b;
            return inputFilterArr2;
        }

        /* JADX INFO: renamed from: g */
        private SparseArray m30780g(InputFilter[] inputFilterArr) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i8 = 0; i8 < inputFilterArr.length; i8++) {
                InputFilter inputFilter = inputFilterArr[i8];
                if (inputFilter instanceof C6164d) {
                    sparseArray.put(i8, inputFilter);
                }
            }
            return sparseArray;
        }

        /* JADX INFO: renamed from: h */
        private InputFilter[] m30781h(InputFilter[] inputFilterArr) {
            SparseArray sparseArrayM30780g = m30780g(inputFilterArr);
            if (sparseArrayM30780g.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArrayM30780g.size()];
            int i8 = 0;
            for (int i9 = 0; i9 < length; i9++) {
                if (sparseArrayM30780g.indexOfKey(i9) < 0) {
                    inputFilterArr2[i8] = inputFilterArr[i9];
                    i8++;
                }
            }
            return inputFilterArr2;
        }

        /* JADX INFO: renamed from: j */
        private TransformationMethod m30782j(TransformationMethod transformationMethod) {
            return transformationMethod instanceof C6168h ? ((C6168h) transformationMethod).m30797a() : transformationMethod;
        }

        /* JADX INFO: renamed from: k */
        private void m30783k() {
            this.f27726a.setFilters(mo30785a(this.f27726a.getFilters()));
        }

        /* JADX INFO: renamed from: m */
        private TransformationMethod m30784m(TransformationMethod transformationMethod) {
            return ((transformationMethod instanceof C6168h) || (transformationMethod instanceof PasswordTransformationMethod)) ? transformationMethod : new C6168h(transformationMethod);
        }

        @Override // p298g0.C6166f.b
        /* JADX INFO: renamed from: a */
        InputFilter[] mo30785a(InputFilter[] inputFilterArr) {
            return !this.f27728c ? m30781h(inputFilterArr) : m30779f(inputFilterArr);
        }

        @Override // p298g0.C6166f.b
        /* JADX INFO: renamed from: b */
        public boolean mo30786b() {
            return this.f27728c;
        }

        @Override // p298g0.C6166f.b
        /* JADX INFO: renamed from: c */
        void mo30787c(boolean z8) {
            if (z8) {
                m30791l();
            }
        }

        @Override // p298g0.C6166f.b
        /* JADX INFO: renamed from: d */
        void mo30788d(boolean z8) {
            this.f27728c = z8;
            m30791l();
            m30783k();
        }

        @Override // p298g0.C6166f.b
        /* JADX INFO: renamed from: e */
        TransformationMethod mo30789e(TransformationMethod transformationMethod) {
            return this.f27728c ? m30784m(transformationMethod) : m30782j(transformationMethod);
        }

        /* JADX INFO: renamed from: i */
        void m30790i(boolean z8) {
            this.f27728c = z8;
        }

        /* JADX INFO: renamed from: l */
        void m30791l() {
            this.f27726a.setTransformationMethod(mo30789e(this.f27726a.getTransformationMethod()));
        }
    }

    /* JADX INFO: renamed from: g0.f$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class b {
        b() {
        }

        /* JADX INFO: renamed from: a */
        abstract InputFilter[] mo30785a(InputFilter[] inputFilterArr);

        /* JADX INFO: renamed from: b */
        public abstract boolean mo30786b();

        /* JADX INFO: renamed from: c */
        abstract void mo30787c(boolean z8);

        /* JADX INFO: renamed from: d */
        abstract void mo30788d(boolean z8);

        /* JADX INFO: renamed from: e */
        abstract TransformationMethod mo30789e(TransformationMethod transformationMethod);
    }

    /* JADX INFO: renamed from: g0.f$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class c extends b {

        /* JADX INFO: renamed from: a */
        private final a f27729a;

        c(TextView textView) {
            this.f27729a = new a(textView);
        }

        /* JADX INFO: renamed from: f */
        private boolean m30792f() {
            return !C3561f.m16859i();
        }

        @Override // p298g0.C6166f.b
        /* JADX INFO: renamed from: a */
        InputFilter[] mo30785a(InputFilter[] inputFilterArr) {
            return m30792f() ? inputFilterArr : this.f27729a.mo30785a(inputFilterArr);
        }

        @Override // p298g0.C6166f.b
        /* JADX INFO: renamed from: b */
        public boolean mo30786b() {
            return this.f27729a.mo30786b();
        }

        @Override // p298g0.C6166f.b
        /* JADX INFO: renamed from: c */
        void mo30787c(boolean z8) {
            if (m30792f()) {
                return;
            }
            this.f27729a.mo30787c(z8);
        }

        @Override // p298g0.C6166f.b
        /* JADX INFO: renamed from: d */
        void mo30788d(boolean z8) {
            if (m30792f()) {
                this.f27729a.m30790i(z8);
            } else {
                this.f27729a.mo30788d(z8);
            }
        }

        @Override // p298g0.C6166f.b
        /* JADX INFO: renamed from: e */
        TransformationMethod mo30789e(TransformationMethod transformationMethod) {
            return m30792f() ? transformationMethod : this.f27729a.mo30789e(transformationMethod);
        }
    }

    public C6166f(TextView textView, boolean z8) {
        AbstractC1770h.m8444h(textView, "textView cannot be null");
        if (z8) {
            this.f27725a = new a(textView);
        } else {
            this.f27725a = new c(textView);
        }
    }

    /* JADX INFO: renamed from: a */
    public InputFilter[] m30774a(InputFilter[] inputFilterArr) {
        return this.f27725a.mo30785a(inputFilterArr);
    }

    /* JADX INFO: renamed from: b */
    public boolean m30775b() {
        return this.f27725a.mo30786b();
    }

    /* JADX INFO: renamed from: c */
    public void m30776c(boolean z8) {
        this.f27725a.mo30787c(z8);
    }

    /* JADX INFO: renamed from: d */
    public void m30777d(boolean z8) {
        this.f27725a.mo30788d(z8);
    }

    /* JADX INFO: renamed from: e */
    public TransformationMethod m30778e(TransformationMethod transformationMethod) {
        return this.f27725a.mo30789e(transformationMethod);
    }
}
