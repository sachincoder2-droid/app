package defpackage;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes.dex */
public final class OZ implements DialogInterface.OnDismissListener {
    public final /* synthetic */ PZ O;

    public OZ(PZ pz) {
        this.O = pz;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.O.getClass();
    }
}
