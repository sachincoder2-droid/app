package defpackage;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.content.DialogInterface;
import android.os.Bundle;

/* JADX INFO: renamed from: z70, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class DialogFragmentC9437z70 extends DialogFragment {
    public Dialog O;
    public DialogInterface.OnCancelListener P;
    public AlertDialog Q;

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.P;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // android.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = this.O;
        if (dialog != null) {
            return dialog;
        }
        setShowsDialog(false);
        if (this.Q == null) {
            Activity activity = getActivity();
            Je3.h(activity);
            this.Q = new AlertDialog.Builder(activity).create();
        }
        return this.Q;
    }
}
