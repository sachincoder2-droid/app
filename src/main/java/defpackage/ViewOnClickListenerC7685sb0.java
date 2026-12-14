package defpackage;

import android.view.View;

/* JADX INFO: renamed from: sb0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewOnClickListenerC7685sb0 implements View.OnClickListener {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;

    public /* synthetic */ ViewOnClickListenerC7685sb0(Object obj, int i) {
        this.O = i;
        this.P = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.O) {
            case 0:
                ((C9293yb0) this.P).e();
                break;
            default:
                ((C8763wc1) this.P).hide();
                break;
        }
    }
}
