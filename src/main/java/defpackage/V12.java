package defpackage;

import androidx.appcompat.widget.SearchView;

/* JADX INFO: loaded from: classes.dex */
public final class V12 implements Runnable {
    public final /* synthetic */ int O;
    public final /* synthetic */ SearchView P;

    public /* synthetic */ V12(SearchView searchView, int i) {
        this.O = i;
        this.P = searchView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.O) {
            case 0:
                this.P.q();
                break;
            default:
                MV mv = this.P.F0;
                if (mv instanceof ViewOnClickListenerC7479ro2) {
                    mv.b(null);
                }
                break;
        }
    }
}
