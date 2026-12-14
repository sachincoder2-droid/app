package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: renamed from: gr2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4546gr2 implements InterfaceC4085f80 {
    public static final /* synthetic */ int Y = 0;
    public final Context O;
    public final C6595oW2 P;
    public final DW2 Q;
    public final C8693wL1 R;
    public final C5791lW2 S;
    public final WM T;
    public final ArrayList U;
    public Intent V;
    public InterfaceC4278fr2 W;
    public final YJ1 X;

    static {
        Ki3.U("SystemAlarmDispatcher");
    }

    public C4546gr2(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.O = applicationContext;
        NY ny = new NY(17);
        C5791lW2 c5791lW2N = C5791lW2.n(context);
        this.S = c5791lW2N;
        QQ qq = c5791lW2N.i;
        this.T = new WM(applicationContext, qq.c, ny);
        this.Q = new DW2(qq.f);
        C8693wL1 c8693wL1 = c5791lW2N.m;
        this.R = c8693wL1;
        C6595oW2 c6595oW2 = c5791lW2N.k;
        this.P = c6595oW2;
        this.X = new YJ1(20, c8693wL1, c6595oW2);
        c8693wL1.a(this);
        this.U = new ArrayList();
        this.V = null;
    }

    public static void b() {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("Needs to be invoked on the main thread.");
        }
    }

    public final void a(Intent intent, int i) {
        Ki3 ki3W = Ki3.w();
        Objects.toString(intent);
        ki3W.getClass();
        b();
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            Ki3.w().getClass();
            return;
        }
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            b();
            synchronized (this.U) {
                try {
                    Iterator it = this.U.iterator();
                    while (it.hasNext()) {
                        if ("ACTION_CONSTRAINTS_CHANGED".equals(((Intent) it.next()).getAction())) {
                            return;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        intent.putExtra("KEY_START_ID", i);
        synchronized (this.U) {
            try {
                boolean z = !this.U.isEmpty();
                this.U.add(intent);
                if (!z) {
                    c();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void c() {
        b();
        PowerManager.WakeLock wakeLockA = AbstractC6839pQ2.a(this.O, "ProcessCommand");
        try {
            wakeLockA.acquire();
            this.S.k.a(new RunnableC4010er2(this, 0));
        } finally {
            wakeLockA.release();
        }
    }

    @Override // defpackage.InterfaceC4085f80
    public final void d(C3382cW2 c3382cW2, boolean z) {
        KD0 kd0 = this.P.d;
        int i = WM.T;
        Intent intent = new Intent(this.O, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_EXECUTION_COMPLETED");
        intent.putExtra("KEY_NEEDS_RESCHEDULE", z);
        WM.c(intent, c3382cW2);
        kd0.execute(new RunnableC7704sf(this, intent, 0, 2));
    }
}
