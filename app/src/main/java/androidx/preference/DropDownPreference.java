package androidx.preference;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import p101L1.AbstractC1534g;
import p101L1.AbstractC1536i;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class DropDownPreference extends ListPreference {

    /* JADX INFO: renamed from: n0 */
    private final Context f18516n0;

    /* JADX INFO: renamed from: o0 */
    private final ArrayAdapter f18517o0;

    /* JADX INFO: renamed from: p0 */
    private Spinner f18518p0;

    /* JADX INFO: renamed from: q0 */
    private final AdapterView.OnItemSelectedListener f18519q0;

    public DropDownPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC1534g.f6464c);
    }

    /* JADX INFO: renamed from: e1 */
    private int m20327e1(String str) {
        CharSequence[] charSequenceArrM20349Z0 = m20349Z0();
        if (str == null || charSequenceArrM20349Z0 == null) {
            return -1;
        }
        for (int length = charSequenceArrM20349Z0.length - 1; length >= 0; length--) {
            if (charSequenceArrM20349Z0[length].equals(str)) {
                return length;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: f1 */
    private void m20328f1() {
        this.f18517o0.clear();
        if (m20347X0() != null) {
            for (CharSequence charSequence : m20347X0()) {
                this.f18517o0.add(charSequence.toString());
            }
        }
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: Q */
    protected void mo20329Q() {
        super.mo20329Q();
        ArrayAdapter arrayAdapter = this.f18517o0;
        if (arrayAdapter != null) {
            arrayAdapter.notifyDataSetChanged();
        }
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: W */
    public void mo20317W(C4033g c4033g) {
        Spinner spinner = (Spinner) c4033g.f18936n.findViewById(AbstractC1536i.f6478d);
        this.f18518p0 = spinner;
        spinner.setAdapter((SpinnerAdapter) this.f18517o0);
        this.f18518p0.setOnItemSelectedListener(this.f18519q0);
        this.f18518p0.setSelection(m20327e1(m20350a1()));
        super.mo20317W(c4033g);
    }

    @Override // androidx.preference.DialogPreference, androidx.preference.Preference
    /* JADX INFO: renamed from: X */
    protected void mo20325X() {
        this.f18518p0.performClick();
    }

    /* JADX INFO: renamed from: d1 */
    protected ArrayAdapter m20330d1() {
        return new ArrayAdapter(this.f18516n0, R.layout.simple_spinner_dropdown_item);
    }

    public DropDownPreference(Context context, AttributeSet attributeSet, int i8) {
        this(context, attributeSet, i8, 0);
    }

    public DropDownPreference(Context context, AttributeSet attributeSet, int i8, int i9) {
        super(context, attributeSet, i8, i9);
        this.f18519q0 = new C4006a();
        this.f18516n0 = context;
        this.f18517o0 = m20330d1();
        m20328f1();
    }

    /* JADX INFO: renamed from: androidx.preference.DropDownPreference$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C4006a implements AdapterView.OnItemSelectedListener {
        C4006a() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView adapterView, View view, int i8, long j8) {
            if (i8 >= 0) {
                String string = DropDownPreference.this.m20349Z0()[i8].toString();
                if (string.equals(DropDownPreference.this.m20350a1()) || !DropDownPreference.this.m20406f(string)) {
                    return;
                }
                DropDownPreference.this.m20351c1(string);
            }
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView adapterView) {
        }
    }
}
