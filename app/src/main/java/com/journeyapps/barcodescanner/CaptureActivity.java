package com.journeyapps.barcodescanner;

import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;
import p186U5.AbstractC2560k;
import p186U5.AbstractC2561l;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class CaptureActivity extends Activity {

    /* JADX INFO: renamed from: n */
    private C5696e f24737n;

    /* JADX INFO: renamed from: o */
    private DecoratedBarcodeView f24738o;

    /* JADX INFO: renamed from: a */
    protected DecoratedBarcodeView m28353a() {
        setContentView(AbstractC2561l.f10892b);
        return (DecoratedBarcodeView) findViewById(AbstractC2560k.f10879a);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f24738o = m28353a();
        C5696e c5696e = new C5696e(this, this.f24738o);
        this.f24737n = c5696e;
        c5696e.m28421p(getIntent(), bundle);
        this.f24737n.m28419l();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.f24737n.m28423r();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i8, KeyEvent keyEvent) {
        return this.f24738o.onKeyDown(i8, keyEvent) || super.onKeyDown(i8, keyEvent);
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        this.f24737n.m28424s();
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i8, String[] strArr, int[] iArr) {
        this.f24737n.m28425t(i8, strArr, iArr);
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f24737n.m28426u();
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.f24737n.m28427v(bundle);
    }
}
