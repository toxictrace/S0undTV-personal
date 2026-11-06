package androidx.appcompat.widget;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.text.Selection;
import android.text.Spannable;
import android.util.Log;
import android.view.DragEvent;
import android.view.View;
import android.widget.TextView;
import p135P.AbstractC1883a0;
import p135P.C1891d;

/* JADX INFO: renamed from: androidx.appcompat.widget.u */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3424u {

    /* JADX INFO: renamed from: androidx.appcompat.widget.u$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a {
        /* JADX INFO: renamed from: a */
        static boolean m15492a(DragEvent dragEvent, TextView textView, Activity activity) {
            activity.requestDragAndDropPermissions(dragEvent);
            int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
            textView.beginBatchEdit();
            try {
                Selection.setSelection((Spannable) textView.getText(), offsetForPosition);
                AbstractC1883a0.m8977T(textView, new C1891d.a(dragEvent.getClipData(), 3).m9108a());
                return true;
            } finally {
                textView.endBatchEdit();
            }
        }

        /* JADX INFO: renamed from: b */
        static boolean m15493b(DragEvent dragEvent, View view, Activity activity) {
            activity.requestDragAndDropPermissions(dragEvent);
            AbstractC1883a0.m8977T(view, new C1891d.a(dragEvent.getClipData(), 3).m9108a());
            return true;
        }
    }

    /* JADX INFO: renamed from: a */
    static boolean m15489a(View view, DragEvent dragEvent) {
        int i8 = Build.VERSION.SDK_INT;
        if (i8 < 31 && i8 >= 24 && dragEvent.getLocalState() == null && AbstractC1883a0.m9030z(view) != null) {
            Activity activityM15491c = m15491c(view);
            if (activityM15491c == null) {
                Log.i("ReceiveContent", "Can't handle drop: no activity: view=" + view);
                return false;
            }
            if (dragEvent.getAction() == 1) {
                return !(view instanceof TextView);
            }
            if (dragEvent.getAction() == 3) {
                return view instanceof TextView ? a.m15492a(dragEvent, (TextView) view, activityM15491c) : a.m15493b(dragEvent, view, activityM15491c);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    static boolean m15490b(TextView textView, int i8) {
        if (Build.VERSION.SDK_INT >= 31 || AbstractC1883a0.m9030z(textView) == null || !(i8 == 16908322 || i8 == 16908337)) {
            return false;
        }
        ClipboardManager clipboardManager = (ClipboardManager) textView.getContext().getSystemService("clipboard");
        ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
        if (primaryClip != null && primaryClip.getItemCount() > 0) {
            AbstractC1883a0.m8977T(textView, new C1891d.a(primaryClip, 1).m9110c(i8 != 16908322 ? 1 : 0).m9108a());
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    static Activity m15491c(View view) {
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
        }
        return null;
    }
}
