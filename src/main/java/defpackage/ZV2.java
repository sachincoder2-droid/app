package defpackage;

import android.content.Context;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class ZV2 implements Runnable {
    public static final /* synthetic */ int U = 0;
    public final C52 O = new C52();
    public final Context P;
    public final C9006xW2 Q;
    public final AbstractC8704wO0 R;
    public final InterfaceC2896ah0 S;
    public final C6595oW2 T;

    static {
        Ki3.U("WorkForegroundRunnable");
    }

    public ZV2(Context context, C9006xW2 c9006xW2, AbstractC8704wO0 abstractC8704wO0, C3115bW2 c3115bW2, C6595oW2 c6595oW2) {
        this.P = context;
        this.Q = c9006xW2;
        this.R = abstractC8704wO0;
        this.S = c3115bW2;
        this.T = c6595oW2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (!this.Q.q || Build.VERSION.SDK_INT >= 31) {
            this.O.j(null);
            return;
        }
        C52 c52 = new C52();
        C6595oW2 c6595oW2 = this.T;
        c6595oW2.d.execute(new PO1(16, this, c52));
        c52.a(new RunnableC2218Vi0((Object) this, (Object) c52, false, 13), c6595oW2.d);
    }
}
