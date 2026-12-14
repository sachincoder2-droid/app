package androidx.work.impl.foreground;

import android.app.NotificationManager;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import defpackage.AbstractServiceC7093qN0;
import defpackage.C1661Pz;
import defpackage.C5348jr2;
import defpackage.C5791lW2;
import defpackage.InterfaceC5081ir2;
import defpackage.Ki3;
import defpackage.RunnableC2218Vi0;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class SystemForegroundService extends AbstractServiceC7093qN0 implements InterfaceC5081ir2 {
    public static final /* synthetic */ int T = 0;
    public Handler P;
    public boolean Q;
    public C5348jr2 R;
    public NotificationManager S;

    static {
        Ki3.U("SystemFgService");
    }

    public final void c() {
        this.P = new Handler(Looper.getMainLooper());
        this.S = (NotificationManager) getApplicationContext().getSystemService("notification");
        C5348jr2 c5348jr2 = new C5348jr2(getApplicationContext());
        this.R = c5348jr2;
        if (c5348jr2.W != null) {
            Ki3.w().getClass();
        } else {
            c5348jr2.W = this;
        }
    }

    @Override // defpackage.AbstractServiceC7093qN0, android.app.Service
    public final void onCreate() {
        super.onCreate();
        c();
    }

    @Override // defpackage.AbstractServiceC7093qN0, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        this.R.f();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        if (this.Q) {
            Ki3.w().getClass();
            this.R.f();
            c();
            this.Q = false;
        }
        if (intent == null) {
            return 3;
        }
        C5348jr2 c5348jr2 = this.R;
        c5348jr2.getClass();
        String action = intent.getAction();
        if ("ACTION_START_FOREGROUND".equals(action)) {
            Ki3 ki3W = Ki3.w();
            Objects.toString(intent);
            ki3W.getClass();
            c5348jr2.P.a(new RunnableC2218Vi0((Object) c5348jr2, (Object) intent.getStringExtra("KEY_WORKSPEC_ID"), false, 11));
            c5348jr2.e(intent);
            return 3;
        }
        if ("ACTION_NOTIFY".equals(action)) {
            c5348jr2.e(intent);
            return 3;
        }
        if (!"ACTION_CANCEL_WORK".equals(action)) {
            if (!"ACTION_STOP_FOREGROUND".equals(action)) {
                return 3;
            }
            Ki3.w().getClass();
            InterfaceC5081ir2 interfaceC5081ir2 = c5348jr2.W;
            if (interfaceC5081ir2 == null) {
                return 3;
            }
            SystemForegroundService systemForegroundService = (SystemForegroundService) interfaceC5081ir2;
            systemForegroundService.Q = true;
            Ki3.w().getClass();
            systemForegroundService.stopForeground(true);
            systemForegroundService.stopSelf();
            return 3;
        }
        Ki3 ki3W2 = Ki3.w();
        Objects.toString(intent);
        ki3W2.getClass();
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        if (stringExtra == null || TextUtils.isEmpty(stringExtra)) {
            return 3;
        }
        UUID uuidFromString = UUID.fromString(stringExtra);
        C5791lW2 c5791lW2 = c5348jr2.O;
        c5791lW2.getClass();
        c5791lW2.k.a(new C1661Pz(c5791lW2, uuidFromString));
        return 3;
    }
}
