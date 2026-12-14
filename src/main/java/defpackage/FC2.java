package defpackage;

import android.view.View;
import androidx.appcompat.widget.Toolbar;

/* JADX INFO: loaded from: classes.dex */
public final class FC2 implements View.OnClickListener {
    public final /* synthetic */ int O = 1;
    public final /* synthetic */ Object P;

    public FC2(LC2 lc2) {
        this.P = lc2;
        lc2.a.getContext();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.O) {
            case 0:
                HC2 hc2 = ((Toolbar) this.P).A0;
                MenuItemC5295jf1 menuItemC5295jf1 = hc2 == null ? null : hc2.P;
                if (menuItemC5295jf1 != null) {
                    menuItemC5295jf1.collapseActionView();
                }
                break;
            default:
                LC2 lc2 = (LC2) this.P;
                if (lc2.k != null) {
                    lc2.getClass();
                }
                break;
        }
    }

    public FC2(Toolbar toolbar) {
        this.P = toolbar;
    }
}
