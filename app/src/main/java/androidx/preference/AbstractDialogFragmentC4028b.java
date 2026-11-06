package androidx.preference;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

/* JADX INFO: renamed from: androidx.preference.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractDialogFragmentC4028b extends DialogFragment implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: n */
    private DialogPreference f18621n;

    /* JADX INFO: renamed from: o */
    private CharSequence f18622o;

    /* JADX INFO: renamed from: p */
    private CharSequence f18623p;

    /* JADX INFO: renamed from: q */
    private CharSequence f18624q;

    /* JADX INFO: renamed from: r */
    private CharSequence f18625r;

    /* JADX INFO: renamed from: s */
    private int f18626s;

    /* JADX INFO: renamed from: t */
    private BitmapDrawable f18627t;

    /* JADX INFO: renamed from: u */
    private int f18628u;

    /* JADX INFO: renamed from: g */
    private void m20490g(Dialog dialog) {
        dialog.getWindow().setSoftInputMode(5);
    }

    /* JADX INFO: renamed from: a */
    public DialogPreference m20491a() {
        if (this.f18621n == null) {
            this.f18621n = (DialogPreference) ((DialogPreference.InterfaceC4005a) getTargetFragment()).mo20326a(getArguments().getString("key"));
        }
        return this.f18621n;
    }

    /* JADX INFO: renamed from: b */
    protected boolean mo7223b() {
        return false;
    }

    /* JADX INFO: renamed from: c */
    protected void mo7224c(View view) {
        int i8;
        View viewFindViewById = view.findViewById(R.id.message);
        if (viewFindViewById != null) {
            CharSequence charSequence = this.f18625r;
            if (TextUtils.isEmpty(charSequence)) {
                i8 = 8;
            } else {
                if (viewFindViewById instanceof TextView) {
                    ((TextView) viewFindViewById).setText(charSequence);
                }
                i8 = 0;
            }
            if (viewFindViewById.getVisibility() != i8) {
                viewFindViewById.setVisibility(i8);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    protected View m20492d(Context context) {
        int i8 = this.f18626s;
        if (i8 == 0) {
            return null;
        }
        return LayoutInflater.from(context).inflate(i8, (ViewGroup) null);
    }

    /* JADX INFO: renamed from: e */
    public abstract void mo7225e(boolean z8);

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i8) {
        this.f18628u = i8;
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ComponentCallbacks2 targetFragment = getTargetFragment();
        if (!(targetFragment instanceof DialogPreference.InterfaceC4005a)) {
            throw new IllegalStateException("Target fragment must implement TargetFragment interface");
        }
        DialogPreference.InterfaceC4005a interfaceC4005a = (DialogPreference.InterfaceC4005a) targetFragment;
        String string = getArguments().getString("key");
        if (bundle != null) {
            this.f18622o = bundle.getCharSequence("PreferenceDialogFragment.title");
            this.f18623p = bundle.getCharSequence("PreferenceDialogFragment.positiveText");
            this.f18624q = bundle.getCharSequence("PreferenceDialogFragment.negativeText");
            this.f18625r = bundle.getCharSequence("PreferenceDialogFragment.message");
            this.f18626s = bundle.getInt("PreferenceDialogFragment.layout", 0);
            Bitmap bitmap = (Bitmap) bundle.getParcelable("PreferenceDialogFragment.icon");
            if (bitmap != null) {
                this.f18627t = new BitmapDrawable(getResources(), bitmap);
                return;
            }
            return;
        }
        DialogPreference dialogPreference = (DialogPreference) interfaceC4005a.mo20326a(string);
        this.f18621n = dialogPreference;
        this.f18622o = dialogPreference.m20322T0();
        this.f18623p = this.f18621n.m20324V0();
        this.f18624q = this.f18621n.m20323U0();
        this.f18625r = this.f18621n.m20321S0();
        this.f18626s = this.f18621n.m20320R0();
        Drawable drawableM20319Q0 = this.f18621n.m20319Q0();
        if (drawableM20319Q0 == null || (drawableM20319Q0 instanceof BitmapDrawable)) {
            this.f18627t = (BitmapDrawable) drawableM20319Q0;
            return;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawableM20319Q0.getIntrinsicWidth(), drawableM20319Q0.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawableM20319Q0.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawableM20319Q0.draw(canvas);
        this.f18627t = new BitmapDrawable(getResources(), bitmapCreateBitmap);
    }

    @Override // android.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Activity activity = getActivity();
        this.f18628u = -2;
        AlertDialog.Builder negativeButton = new AlertDialog.Builder(activity).setTitle(this.f18622o).setIcon(this.f18627t).setPositiveButton(this.f18623p, this).setNegativeButton(this.f18624q, this);
        View viewM20492d = m20492d(activity);
        if (viewM20492d != null) {
            mo7224c(viewM20492d);
            negativeButton.setView(viewM20492d);
        } else {
            negativeButton.setMessage(this.f18625r);
        }
        mo7228f(negativeButton);
        AlertDialog alertDialogCreate = negativeButton.create();
        if (mo7223b()) {
            m20490g(alertDialogCreate);
        }
        return alertDialogCreate;
    }

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        mo7225e(this.f18628u == -1);
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putCharSequence("PreferenceDialogFragment.title", this.f18622o);
        bundle.putCharSequence("PreferenceDialogFragment.positiveText", this.f18623p);
        bundle.putCharSequence("PreferenceDialogFragment.negativeText", this.f18624q);
        bundle.putCharSequence("PreferenceDialogFragment.message", this.f18625r);
        bundle.putInt("PreferenceDialogFragment.layout", this.f18626s);
        BitmapDrawable bitmapDrawable = this.f18627t;
        if (bitmapDrawable != null) {
            bundle.putParcelable("PreferenceDialogFragment.icon", bitmapDrawable.getBitmap());
        }
    }

    /* JADX INFO: renamed from: f */
    protected void mo7228f(AlertDialog.Builder builder) {
    }
}
