package com.journeyapps.barcodescanner;

import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p141P5.C1984k;
import p141P5.C1992s;
import p186U5.AbstractC2555f;
import p186U5.AbstractC2556g;
import p186U5.AbstractC2560k;
import p186U5.AbstractC2561l;
import p186U5.AbstractC2564o;
import p415s6.C7252c;
import p415s6.C7260k;
import p415s6.InterfaceC7250a;
import p415s6.InterfaceC7257h;
import p424t6.C7365i;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class DecoratedBarcodeView extends FrameLayout {

    /* JADX INFO: renamed from: n */
    private BarcodeView f24739n;

    /* JADX INFO: renamed from: o */
    private ViewfinderView f24740o;

    /* JADX INFO: renamed from: p */
    private TextView f24741p;

    /* JADX INFO: renamed from: com.journeyapps.barcodescanner.DecoratedBarcodeView$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface InterfaceC5689a {
    }

    /* JADX INFO: renamed from: com.journeyapps.barcodescanner.DecoratedBarcodeView$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class C5690b implements InterfaceC7250a {

        /* JADX INFO: renamed from: a */
        private InterfaceC7250a f24742a;

        public C5690b(InterfaceC7250a interfaceC7250a) {
            this.f24742a = interfaceC7250a;
        }

        @Override // p415s6.InterfaceC7250a
        /* JADX INFO: renamed from: a */
        public void mo28363a(C7252c c7252c) {
            this.f24742a.mo28363a(c7252c);
        }

        @Override // p415s6.InterfaceC7250a
        /* JADX INFO: renamed from: b */
        public void mo28364b(List list) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                DecoratedBarcodeView.this.f24740o.m28365a((C1992s) it.next());
            }
            this.f24742a.mo28364b(list);
        }
    }

    public DecoratedBarcodeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m28355c(attributeSet);
    }

    /* JADX INFO: renamed from: c */
    private void m28355c(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC2564o.f10916t);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(AbstractC2564o.f10917u, AbstractC2561l.f10891a);
        typedArrayObtainStyledAttributes.recycle();
        View.inflate(getContext(), resourceId, this);
        BarcodeView barcodeView = (BarcodeView) findViewById(AbstractC2560k.f10880b);
        this.f24739n = barcodeView;
        if (barcodeView == null) {
            throw new IllegalArgumentException("There is no a com.journeyapps.barcodescanner.BarcodeView on provided layout with the id \"zxing_barcode_surface\".");
        }
        barcodeView.m28394q(attributeSet);
        ViewfinderView viewfinderView = (ViewfinderView) findViewById(AbstractC2560k.f10890l);
        this.f24740o = viewfinderView;
        if (viewfinderView == null) {
            throw new IllegalArgumentException("There is no a com.journeyapps.barcodescanner.ViewfinderView on provided layout with the id \"zxing_viewfinder_view\".");
        }
        viewfinderView.setCameraPreview(this.f24739n);
        this.f24741p = (TextView) findViewById(AbstractC2560k.f10889k);
    }

    /* JADX INFO: renamed from: b */
    public void m28356b(InterfaceC7250a interfaceC7250a) {
        this.f24739n.m28348I(new C5690b(interfaceC7250a));
    }

    /* JADX INFO: renamed from: d */
    public void m28357d(Intent intent) {
        int intExtra;
        Set setM12142a = AbstractC2555f.m12142a(intent);
        Map mapM12144a = AbstractC2556g.m12144a(intent);
        C7365i c7365i = new C7365i();
        if (intent.hasExtra("SCAN_CAMERA_ID") && (intExtra = intent.getIntExtra("SCAN_CAMERA_ID", -1)) >= 0) {
            c7365i.m34686i(intExtra);
        }
        if (intent.hasExtra("TORCH_ENABLED") && intent.getBooleanExtra("TORCH_ENABLED", false)) {
            m28362i();
        }
        String stringExtra = intent.getStringExtra("PROMPT_MESSAGE");
        if (stringExtra != null) {
            setStatusText(stringExtra);
        }
        int intExtra2 = intent.getIntExtra("SCAN_TYPE", 0);
        String stringExtra2 = intent.getStringExtra("CHARACTER_SET");
        new C1984k().m9434e(mapM12144a);
        this.f24739n.setCameraSettings(c7365i);
        this.f24739n.setDecoderFactory(new C7260k(setM12142a, mapM12144a, stringExtra2, intExtra2));
    }

    /* JADX INFO: renamed from: e */
    public void m28358e() {
        this.f24739n.mo28350u();
    }

    /* JADX INFO: renamed from: f */
    public void m28359f() {
        this.f24739n.m28398v();
    }

    /* JADX INFO: renamed from: g */
    public void m28360g() {
        this.f24739n.m28399y();
    }

    public BarcodeView getBarcodeView() {
        return (BarcodeView) findViewById(AbstractC2560k.f10880b);
    }

    public C7365i getCameraSettings() {
        return this.f24739n.getCameraSettings();
    }

    public InterfaceC7257h getDecoderFactory() {
        return this.f24739n.getDecoderFactory();
    }

    public TextView getStatusView() {
        return this.f24741p;
    }

    public ViewfinderView getViewFinder() {
        return this.f24740o;
    }

    /* JADX INFO: renamed from: h */
    public void m28361h() {
        this.f24739n.setTorch(false);
    }

    /* JADX INFO: renamed from: i */
    public void m28362i() {
        this.f24739n.setTorch(true);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i8, KeyEvent keyEvent) {
        if (i8 == 24) {
            m28362i();
            return true;
        }
        if (i8 == 25) {
            m28361h();
            return true;
        }
        if (i8 == 27 || i8 == 80) {
            return true;
        }
        return super.onKeyDown(i8, keyEvent);
    }

    public void setCameraSettings(C7365i c7365i) {
        this.f24739n.setCameraSettings(c7365i);
    }

    public void setDecoderFactory(InterfaceC7257h interfaceC7257h) {
        this.f24739n.setDecoderFactory(interfaceC7257h);
    }

    public void setStatusText(String str) {
        TextView textView = this.f24741p;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void setTorchListener(InterfaceC5689a interfaceC5689a) {
    }
}
