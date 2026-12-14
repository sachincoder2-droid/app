package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.PowerManager;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import java.util.Objects;

/* JADX INFO: renamed from: dY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3655dY implements InterfaceC1212Lq1, BW2 {
    public final Context O;
    public final int P;
    public final C3382cW2 Q;
    public final C4546gr2 R;
    public final C1563Pa1 S;
    public final Object T;
    public int U;
    public final ExecutorC4072f52 V;
    public final KD0 W;
    public PowerManager.WakeLock X;
    public boolean Y;
    public final C1504Ol2 Z;
    public final QU a0;
    public volatile XD0 b0;

    static {
        Ki3.U("DelayMetCommandHandler");
    }

    public C3655dY(Context context, int i, C4546gr2 c4546gr2, C1504Ol2 c1504Ol2) {
        this.O = context;
        this.P = i;
        this.R = c4546gr2;
        this.Q = c1504Ol2.a;
        this.Z = c1504Ol2;
        TD2 td2 = c4546gr2.S.q;
        C6595oW2 c6595oW2 = c4546gr2.P;
        this.V = c6595oW2.a;
        this.W = c6595oW2.d;
        this.a0 = c6595oW2.b;
        this.S = new C1563Pa1(td2);
        this.Y = false;
        this.U = 0;
        this.T = new Object();
    }

    public static void a(C3655dY c3655dY) {
        C3382cW2 c3382cW2 = c3655dY.Q;
        String str = c3382cW2.a;
        if (c3655dY.U >= 2) {
            Ki3.w().getClass();
            return;
        }
        c3655dY.U = 2;
        Ki3.w().getClass();
        Context context = c3655dY.O;
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_STOP_WORK");
        WM.c(intent, c3382cW2);
        C4546gr2 c4546gr2 = c3655dY.R;
        int i = c3655dY.P;
        RunnableC7704sf runnableC7704sf = new RunnableC7704sf(c4546gr2, intent, i, 2);
        KD0 kd0 = c3655dY.W;
        kd0.execute(runnableC7704sf);
        if (!c4546gr2.R.e(c3382cW2.a)) {
            Ki3.w().getClass();
            return;
        }
        Ki3.w().getClass();
        Intent intent2 = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent2.setAction("ACTION_SCHEDULE_WORK");
        WM.c(intent2, c3382cW2);
        kd0.execute(new RunnableC7704sf(c4546gr2, intent2, i, 2));
    }

    public static void c(C3655dY c3655dY) {
        if (c3655dY.U != 0) {
            Ki3 ki3W = Ki3.w();
            Objects.toString(c3655dY.Q);
            ki3W.getClass();
            return;
        }
        c3655dY.U = 1;
        Ki3 ki3W2 = Ki3.w();
        Objects.toString(c3655dY.Q);
        ki3W2.getClass();
        if (!c3655dY.R.R.h(c3655dY.Z, null)) {
            c3655dY.d();
            return;
        }
        DW2 dw2 = c3655dY.R.Q;
        C3382cW2 c3382cW2 = c3655dY.Q;
        synchronized (dw2.d) {
            Ki3 ki3W3 = Ki3.w();
            Objects.toString(c3382cW2);
            ki3W3.getClass();
            dw2.a(c3382cW2);
            CW2 cw2 = new CW2(dw2, c3382cW2);
            dw2.b.put(c3382cW2, cw2);
            dw2.c.put(c3382cW2, c3655dY);
            ((Handler) dw2.a.O).postDelayed(cw2, 600000L);
        }
    }

    @Override // defpackage.InterfaceC1212Lq1
    public final void b(C9006xW2 c9006xW2, AbstractC6844pS abstractC6844pS) {
        boolean z = abstractC6844pS instanceof C6308nS;
        ExecutorC4072f52 executorC4072f52 = this.V;
        if (z) {
            executorC4072f52.execute(new RunnableC3387cY(this, 1));
        } else {
            executorC4072f52.execute(new RunnableC3387cY(this, 0));
        }
    }

    public final void d() {
        synchronized (this.T) {
            try {
                if (this.b0 != null) {
                    this.b0.g(null);
                }
                this.R.Q.a(this.Q);
                PowerManager.WakeLock wakeLock = this.X;
                if (wakeLock != null && wakeLock.isHeld()) {
                    Ki3 ki3W = Ki3.w();
                    Objects.toString(this.X);
                    Objects.toString(this.Q);
                    ki3W.getClass();
                    this.X.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e() {
        String str = this.Q.a;
        Context context = this.O;
        StringBuilder sbI = AbstractC6079mb1.i(str, " (");
        sbI.append(this.P);
        sbI.append(")");
        this.X = AbstractC6839pQ2.a(context, sbI.toString());
        Ki3 ki3W = Ki3.w();
        Objects.toString(this.X);
        ki3W.getClass();
        this.X.acquire();
        C9006xW2 c9006xW2O = this.R.S.j.u().o(str);
        if (c9006xW2O == null) {
            this.V.execute(new RunnableC3387cY(this, 0));
            return;
        }
        boolean zB = c9006xW2O.b();
        this.Y = zB;
        if (zB) {
            this.b0 = UV2.a(this.S, c9006xW2O, this.a0, this);
        } else {
            Ki3.w().getClass();
            this.V.execute(new RunnableC3387cY(this, 1));
        }
    }

    public final void f(boolean z) {
        Ki3 ki3W = Ki3.w();
        C3382cW2 c3382cW2 = this.Q;
        Objects.toString(c3382cW2);
        ki3W.getClass();
        d();
        int i = this.P;
        C4546gr2 c4546gr2 = this.R;
        KD0 kd0 = this.W;
        Context context = this.O;
        if (z) {
            Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
            intent.setAction("ACTION_SCHEDULE_WORK");
            WM.c(intent, c3382cW2);
            kd0.execute(new RunnableC7704sf(c4546gr2, intent, i, 2));
        }
        if (this.Y) {
            Intent intent2 = new Intent(context, (Class<?>) SystemAlarmService.class);
            intent2.setAction("ACTION_CONSTRAINTS_CHANGED");
            kd0.execute(new RunnableC7704sf(c4546gr2, intent2, i, 2));
        }
    }
}
