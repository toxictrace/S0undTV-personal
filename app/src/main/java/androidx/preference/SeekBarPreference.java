package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;
import p101L1.AbstractC1534g;
import p101L1.AbstractC1536i;
import p101L1.AbstractC1540m;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class SeekBarPreference extends Preference {

    /* JADX INFO: renamed from: c0 */
    int f18589c0;

    /* JADX INFO: renamed from: d0 */
    int f18590d0;

    /* JADX INFO: renamed from: e0 */
    private int f18591e0;

    /* JADX INFO: renamed from: f0 */
    private int f18592f0;

    /* JADX INFO: renamed from: g0 */
    boolean f18593g0;

    /* JADX INFO: renamed from: h0 */
    SeekBar f18594h0;

    /* JADX INFO: renamed from: i0 */
    private TextView f18595i0;

    /* JADX INFO: renamed from: j0 */
    boolean f18596j0;

    /* JADX INFO: renamed from: k0 */
    private boolean f18597k0;

    /* JADX INFO: renamed from: l0 */
    boolean f18598l0;

    /* JADX INFO: renamed from: m0 */
    private SeekBar.OnSeekBarChangeListener f18599m0;

    /* JADX INFO: renamed from: n0 */
    private View.OnKeyListener f18600n0;

    /* JADX INFO: renamed from: androidx.preference.SeekBarPreference$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C4021a implements SeekBar.OnSeekBarChangeListener {
        C4021a() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i8, boolean z8) {
            if (z8) {
                SeekBarPreference seekBarPreference = SeekBarPreference.this;
                if (seekBarPreference.f18598l0 || !seekBarPreference.f18593g0) {
                    seekBarPreference.m20465U0(seekBar);
                    return;
                }
            }
            SeekBarPreference seekBarPreference2 = SeekBarPreference.this;
            seekBarPreference2.m20466V0(i8 + seekBarPreference2.f18590d0);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            SeekBarPreference.this.f18593g0 = true;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            SeekBarPreference.this.f18593g0 = false;
            int progress = seekBar.getProgress();
            SeekBarPreference seekBarPreference = SeekBarPreference.this;
            if (progress + seekBarPreference.f18590d0 != seekBarPreference.f18589c0) {
                seekBarPreference.m20465U0(seekBar);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.preference.SeekBarPreference$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class ViewOnKeyListenerC4022b implements View.OnKeyListener {
        ViewOnKeyListenerC4022b() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i8, KeyEvent keyEvent) {
            if (keyEvent.getAction() != 0) {
                return false;
            }
            SeekBarPreference seekBarPreference = SeekBarPreference.this;
            if ((!seekBarPreference.f18596j0 && (i8 == 21 || i8 == 22)) || i8 == 23 || i8 == 66) {
                return false;
            }
            SeekBar seekBar = seekBarPreference.f18594h0;
            if (seekBar != null) {
                return seekBar.onKeyDown(i8, keyEvent);
            }
            Log.e("SeekBarPreference", "SeekBar view is null and hence cannot be adjusted.");
            return false;
        }
    }

    public SeekBarPreference(Context context, AttributeSet attributeSet, int i8, int i9) {
        super(context, attributeSet, i8, i9);
        this.f18599m0 = new C4021a();
        this.f18600n0 = new ViewOnKeyListenerC4022b();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1540m.f6623r1, i8, i9);
        this.f18590d0 = typedArrayObtainStyledAttributes.getInt(AbstractC1540m.f6632u1, 0);
        m20462Q0(typedArrayObtainStyledAttributes.getInt(AbstractC1540m.f6626s1, 100));
        m20463R0(typedArrayObtainStyledAttributes.getInt(AbstractC1540m.f6635v1, 0));
        this.f18596j0 = typedArrayObtainStyledAttributes.getBoolean(AbstractC1540m.f6629t1, true);
        this.f18597k0 = typedArrayObtainStyledAttributes.getBoolean(AbstractC1540m.f6638w1, false);
        this.f18598l0 = typedArrayObtainStyledAttributes.getBoolean(AbstractC1540m.f6641x1, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: T0 */
    private void m20461T0(int i8, boolean z8) {
        int i9 = this.f18590d0;
        if (i8 < i9) {
            i8 = i9;
        }
        int i10 = this.f18591e0;
        if (i8 > i10) {
            i8 = i10;
        }
        if (i8 != this.f18589c0) {
            this.f18589c0 = i8;
            m20466V0(i8);
            m20413l0(i8);
            if (z8) {
                mo20329Q();
            }
        }
    }

    /* JADX INFO: renamed from: Q0 */
    public final void m20462Q0(int i8) {
        int i9 = this.f18590d0;
        if (i8 < i9) {
            i8 = i9;
        }
        if (i8 != this.f18591e0) {
            this.f18591e0 = i8;
            mo20329Q();
        }
    }

    /* JADX INFO: renamed from: R0 */
    public final void m20463R0(int i8) {
        if (i8 != this.f18592f0) {
            this.f18592f0 = Math.min(this.f18591e0 - this.f18590d0, Math.abs(i8));
            mo20329Q();
        }
    }

    /* JADX INFO: renamed from: S0 */
    public void m20464S0(int i8) {
        m20461T0(i8, true);
    }

    /* JADX INFO: renamed from: U0 */
    void m20465U0(SeekBar seekBar) {
        int progress = this.f18590d0 + seekBar.getProgress();
        if (progress != this.f18589c0) {
            if (m20406f(Integer.valueOf(progress))) {
                m20461T0(progress, false);
            } else {
                seekBar.setProgress(this.f18589c0 - this.f18590d0);
                m20466V0(this.f18589c0);
            }
        }
    }

    /* JADX INFO: renamed from: V0 */
    void m20466V0(int i8) {
        TextView textView = this.f18595i0;
        if (textView != null) {
            textView.setText(String.valueOf(i8));
        }
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: W */
    public void mo20317W(C4033g c4033g) {
        super.mo20317W(c4033g);
        c4033g.f18936n.setOnKeyListener(this.f18600n0);
        this.f18594h0 = (SeekBar) c4033g.m20567O(AbstractC1536i.f6476b);
        TextView textView = (TextView) c4033g.m20567O(AbstractC1536i.f6477c);
        this.f18595i0 = textView;
        if (this.f18597k0) {
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
            this.f18595i0 = null;
        }
        SeekBar seekBar = this.f18594h0;
        if (seekBar == null) {
            Log.e("SeekBarPreference", "SeekBar view is null in onBindViewHolder.");
            return;
        }
        seekBar.setOnSeekBarChangeListener(this.f18599m0);
        this.f18594h0.setMax(this.f18591e0 - this.f18590d0);
        int i8 = this.f18592f0;
        if (i8 != 0) {
            this.f18594h0.setKeyProgressIncrement(i8);
        } else {
            this.f18592f0 = this.f18594h0.getKeyProgressIncrement();
        }
        this.f18594h0.setProgress(this.f18589c0 - this.f18590d0);
        m20466V0(this.f18589c0);
        this.f18594h0.setEnabled(mo20390M());
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: a0 */
    protected Object mo20334a0(TypedArray typedArray, int i8) {
        return Integer.valueOf(typedArray.getInt(i8, 0));
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: e0 */
    protected void mo20335e0(Parcelable parcelable) {
        if (!parcelable.getClass().equals(C4023c.class)) {
            super.mo20335e0(parcelable);
            return;
        }
        C4023c c4023c = (C4023c) parcelable;
        super.mo20335e0(c4023c.getSuperState());
        this.f18589c0 = c4023c.f18603n;
        this.f18590d0 = c4023c.f18604o;
        this.f18591e0 = c4023c.f18605p;
        mo20329Q();
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: f0 */
    protected Parcelable mo20336f0() {
        Parcelable parcelableMo20336f0 = super.mo20336f0();
        if (m20392N()) {
            return parcelableMo20336f0;
        }
        C4023c c4023c = new C4023c(parcelableMo20336f0);
        c4023c.f18603n = this.f18589c0;
        c4023c.f18604o = this.f18590d0;
        c4023c.f18605p = this.f18591e0;
        return c4023c;
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: g0 */
    protected void mo20337g0(Object obj) {
        if (obj == null) {
            obj = 0;
        }
        m20464S0(m20369A(((Integer) obj).intValue()));
    }

    /* JADX INFO: renamed from: androidx.preference.SeekBarPreference$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class C4023c extends Preference.C4013b {
        public static final Parcelable.Creator<C4023c> CREATOR = new a();

        /* JADX INFO: renamed from: n */
        int f18603n;

        /* JADX INFO: renamed from: o */
        int f18604o;

        /* JADX INFO: renamed from: p */
        int f18605p;

        /* JADX INFO: renamed from: androidx.preference.SeekBarPreference$c$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        static class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C4023c createFromParcel(Parcel parcel) {
                return new C4023c(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public C4023c[] newArray(int i8) {
                return new C4023c[i8];
            }
        }

        C4023c(Parcel parcel) {
            super(parcel);
            this.f18603n = parcel.readInt();
            this.f18604o = parcel.readInt();
            this.f18605p = parcel.readInt();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i8) {
            super.writeToParcel(parcel, i8);
            parcel.writeInt(this.f18603n);
            parcel.writeInt(this.f18604o);
            parcel.writeInt(this.f18605p);
        }

        C4023c(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public SeekBarPreference(Context context, AttributeSet attributeSet, int i8) {
        this(context, attributeSet, i8, 0);
    }

    public SeekBarPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC1534g.f6471j);
    }
}
