package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DC0 implements Runnable {
    public final /* synthetic */ int O;
    public final /* synthetic */ EC0 P;
    public final /* synthetic */ FC0 Q;

    public /* synthetic */ DC0(EC0 ec0, FC0 fc0, int i) {
        this.O = i;
        this.P = ec0;
        this.Q = fc0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.O) {
            case 0:
                FC0 fc0 = this.Q;
                Context context = this.P.a;
                try {
                    TR.f.q(context).d(fc0, "", false, false, "forced_downgrade");
                    break;
                } catch (Throwable unused) {
                }
                try {
                    context.getApplicationContext().getSharedPreferences("maya_intimacy", 0).edit().putBoolean("flagged_for_review", true).commit();
                } catch (Throwable unused2) {
                    return;
                }
                break;
            default:
                EC0 ec0 = this.P;
                try {
                    TR.f.q(ec0.a).d(this.Q, "", false, false, "forced_downgrade");
                } catch (Throwable unused3) {
                    return;
                }
                break;
        }
    }
}
