package defpackage;

import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class K70 implements Runnable {
    public final /* synthetic */ int O;
    public final /* synthetic */ P70 P;

    public /* synthetic */ K70(P70 p70, int i) {
        this.O = i;
        this.P = p70;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.O) {
            case 0:
                this.P.d();
                break;
            default:
                P70 p70 = this.P;
                p70.a();
                Handler handler = p70.b;
                K70 k70 = p70.i;
                handler.removeCallbacks(k70);
                handler.postDelayed(k70, 30000L);
                break;
        }
    }
}
