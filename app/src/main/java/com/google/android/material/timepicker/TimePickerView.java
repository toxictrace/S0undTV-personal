package com.google.android.material.timepicker;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Checkable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.chip.Chip;
import p395q4.AbstractC6955e;
import p395q4.AbstractC6957g;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class TimePickerView extends ConstraintLayout {

    /* JADX INFO: renamed from: M */
    private final Chip f24097M;

    /* JADX INFO: renamed from: N */
    private final Chip f24098N;

    /* JADX INFO: renamed from: O */
    private final ClockHandView f24099O;

    /* JADX INFO: renamed from: P */
    private final ClockFaceView f24100P;

    /* JADX INFO: renamed from: Q */
    private final MaterialButtonToggleGroup f24101Q;

    /* JADX INFO: renamed from: R */
    private final View.OnClickListener f24102R;

    /* JADX INFO: renamed from: com.google.android.material.timepicker.TimePickerView$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class ViewOnClickListenerC5552a implements View.OnClickListener {
        ViewOnClickListenerC5552a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TimePickerView.m27712F(TimePickerView.this);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.timepicker.TimePickerView$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5553b extends GestureDetector.SimpleOnGestureListener {
        C5553b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            TimePickerView.m27713G(TimePickerView.this);
            return false;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.timepicker.TimePickerView$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class ViewOnTouchListenerC5554c implements View.OnTouchListener {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ GestureDetector f24105n;

        ViewOnTouchListenerC5554c(GestureDetector gestureDetector) {
            this.f24105n = gestureDetector;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (((Checkable) view).isChecked()) {
                return this.f24105n.onTouchEvent(motionEvent);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.timepicker.TimePickerView$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    interface InterfaceC5555d {
    }

    /* JADX INFO: renamed from: com.google.android.material.timepicker.TimePickerView$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    interface InterfaceC5556e {
    }

    public TimePickerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: renamed from: F */
    static /* synthetic */ InterfaceC5556e m27712F(TimePickerView timePickerView) {
        timePickerView.getClass();
        return null;
    }

    /* JADX INFO: renamed from: G */
    static /* synthetic */ InterfaceC5555d m27713G(TimePickerView timePickerView) {
        timePickerView.getClass();
        return null;
    }

    /* JADX INFO: renamed from: H */
    private void m27714H() {
        this.f24097M.setTag(AbstractC6955e.f30167D, 12);
        this.f24098N.setTag(AbstractC6955e.f30167D, 10);
        this.f24097M.setOnClickListener(this.f24102R);
        this.f24098N.setOnClickListener(this.f24102R);
        this.f24097M.setAccessibilityClassName("android.view.View");
        this.f24098N.setAccessibilityClassName("android.view.View");
    }

    /* JADX INFO: renamed from: I */
    private void m27715I() {
        ViewOnTouchListenerC5554c viewOnTouchListenerC5554c = new ViewOnTouchListenerC5554c(new GestureDetector(getContext(), new C5553b()));
        this.f24097M.setOnTouchListener(viewOnTouchListenerC5554c);
        this.f24098N.setOnTouchListener(viewOnTouchListenerC5554c);
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i8) {
        super.onVisibilityChanged(view, i8);
        if (view == this && i8 == 0) {
            this.f24098N.sendAccessibilityEvent(8);
        }
    }

    public TimePickerView(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.f24102R = new ViewOnClickListenerC5552a();
        LayoutInflater.from(context).inflate(AbstractC6957g.f30214j, this);
        ClockFaceView clockFaceView = (ClockFaceView) findViewById(AbstractC6955e.f30184g);
        this.f24100P = clockFaceView;
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) findViewById(AbstractC6955e.f30187j);
        this.f24101Q = materialButtonToggleGroup;
        materialButtonToggleGroup.m26422E(new MaterialButtonToggleGroup.InterfaceC5397b() { // from class: com.google.android.material.timepicker.f
            @Override // com.google.android.material.button.MaterialButtonToggleGroup.InterfaceC5397b
            /* JADX INFO: renamed from: a */
            public final void mo26427a(MaterialButtonToggleGroup materialButtonToggleGroup2, int i9, boolean z8) {
                this.f24117a.getClass();
            }
        });
        this.f24097M = (Chip) findViewById(AbstractC6955e.f30190m);
        this.f24098N = (Chip) findViewById(AbstractC6955e.f30188k);
        this.f24099O = (ClockHandView) findViewById(AbstractC6955e.f30185h);
        clockFaceView.m27687W(new ClockFaceView.InterfaceC5549c() { // from class: com.google.android.material.timepicker.g
            @Override // com.google.android.material.timepicker.ClockFaceView.InterfaceC5549c
            /* JADX INFO: renamed from: a */
            public final void mo27690a() {
                this.f24118a.f24098N.isChecked();
            }
        });
        m27715I();
        m27714H();
    }
}
