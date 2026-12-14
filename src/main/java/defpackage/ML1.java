package defpackage;

import android.view.Choreographer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ML1 implements Choreographer.FrameCallback {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;

    public /* synthetic */ ML1(Object obj, int i) {
        this.O = i;
        this.P = obj;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        switch (this.O) {
            case 0:
                ((Runnable) this.P).run();
                break;
            case 1:
                ((Runnable) this.P).run();
                break;
            default:
                JK jk = (JK) this.P;
                jk.j0 = false;
                jk.invalidate();
                break;
        }
    }
}
