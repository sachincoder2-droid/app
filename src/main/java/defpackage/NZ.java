package defpackage;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes.dex */
public final class NZ implements DialogInterface.OnCancelListener {
    public final /* synthetic */ PZ O;

    public NZ(PZ pz) {
        this.O = pz;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        this.O.getClass();
    }
}
