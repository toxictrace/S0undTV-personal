package com.journeyapps.barcodescanner;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import java.util.HashMap;
import java.util.List;
import p141P5.EnumC1978e;
import p186U5.AbstractC2560k;
import p415s6.AbstractC7268s;
import p415s6.C7252c;
import p415s6.C7256g;
import p415s6.C7258i;
import p415s6.C7259j;
import p415s6.C7260k;
import p415s6.InterfaceC7250a;
import p415s6.InterfaceC7257h;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class BarcodeView extends AbstractC5692a {

    /* JADX INFO: renamed from: O */
    private EnumC5688b f24726O;

    /* JADX INFO: renamed from: P */
    private InterfaceC7250a f24727P;

    /* JADX INFO: renamed from: Q */
    private C7259j f24728Q;

    /* JADX INFO: renamed from: R */
    private InterfaceC7257h f24729R;

    /* JADX INFO: renamed from: S */
    private Handler f24730S;

    /* JADX INFO: renamed from: T */
    private final Handler.Callback f24731T;

    /* JADX INFO: renamed from: com.journeyapps.barcodescanner.BarcodeView$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5687a implements Handler.Callback {
        C5687a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i8 = message.what;
            if (i8 == AbstractC2560k.f10885g) {
                C7252c c7252c = (C7252c) message.obj;
                if (c7252c != null && BarcodeView.this.f24727P != null && BarcodeView.this.f24726O != EnumC5688b.NONE) {
                    BarcodeView.this.f24727P.mo28363a(c7252c);
                    if (BarcodeView.this.f24726O == EnumC5688b.SINGLE) {
                        BarcodeView.this.m28349M();
                    }
                }
                return true;
            }
            if (i8 == AbstractC2560k.f10884f) {
                return true;
            }
            if (i8 != AbstractC2560k.f10886h) {
                return false;
            }
            List list = (List) message.obj;
            if (BarcodeView.this.f24727P != null && BarcodeView.this.f24726O != EnumC5688b.NONE) {
                BarcodeView.this.f24727P.mo28364b(list);
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: com.journeyapps.barcodescanner.BarcodeView$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private enum EnumC5688b {
        NONE,
        SINGLE,
        CONTINUOUS
    }

    public BarcodeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f24726O = EnumC5688b.NONE;
        this.f24727P = null;
        this.f24731T = new C5687a();
        m28344J();
    }

    /* JADX INFO: renamed from: G */
    private C7256g m28343G() {
        if (this.f24729R == null) {
            this.f24729R = m28347H();
        }
        C7258i c7258i = new C7258i();
        HashMap map = new HashMap();
        map.put(EnumC1978e.NEED_RESULT_POINT_CALLBACK, c7258i);
        C7256g c7256gMo34050a = this.f24729R.mo34050a(map);
        c7258i.m34051b(c7256gMo34050a);
        return c7256gMo34050a;
    }

    /* JADX INFO: renamed from: J */
    private void m28344J() {
        this.f24729R = new C7260k();
        this.f24730S = new Handler(this.f24731T);
    }

    /* JADX INFO: renamed from: K */
    private void m28345K() {
        m28346L();
        if (this.f24726O == EnumC5688b.NONE || !m28397t()) {
            return;
        }
        C7259j c7259j = new C7259j(getCameraInstance(), m28343G(), this.f24730S);
        this.f24728Q = c7259j;
        c7259j.m34060i(getPreviewFramingRect());
        this.f24728Q.m34062k();
    }

    /* JADX INFO: renamed from: L */
    private void m28346L() {
        C7259j c7259j = this.f24728Q;
        if (c7259j != null) {
            c7259j.m34063l();
            this.f24728Q = null;
        }
    }

    /* JADX INFO: renamed from: H */
    protected InterfaceC7257h m28347H() {
        return new C7260k();
    }

    /* JADX INFO: renamed from: I */
    public void m28348I(InterfaceC7250a interfaceC7250a) {
        this.f24726O = EnumC5688b.SINGLE;
        this.f24727P = interfaceC7250a;
        m28345K();
    }

    /* JADX INFO: renamed from: M */
    public void m28349M() {
        this.f24726O = EnumC5688b.NONE;
        this.f24727P = null;
        m28346L();
    }

    public InterfaceC7257h getDecoderFactory() {
        return this.f24729R;
    }

    public void setDecoderFactory(InterfaceC7257h interfaceC7257h) {
        AbstractC7268s.m34090a();
        this.f24729R = interfaceC7257h;
        C7259j c7259j = this.f24728Q;
        if (c7259j != null) {
            c7259j.m34061j(m28343G());
        }
    }

    @Override // com.journeyapps.barcodescanner.AbstractC5692a
    /* JADX INFO: renamed from: u */
    public void mo28350u() {
        m28346L();
        super.mo28350u();
    }

    @Override // com.journeyapps.barcodescanner.AbstractC5692a
    /* JADX INFO: renamed from: x */
    protected void mo28351x() {
        super.mo28351x();
        m28345K();
    }
}
