package androidx.work.impl.background.systemalarm;

import android.content.Intent;
import android.os.PowerManager;
import defpackage.AbstractC6839pQ2;
import defpackage.AbstractServiceC7093qN0;
import defpackage.C4546gr2;
import defpackage.C7107qQ2;
import defpackage.InterfaceC4278fr2;
import defpackage.Ki3;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class SystemAlarmService extends AbstractServiceC7093qN0 implements InterfaceC4278fr2 {
    public C4546gr2 P;
    public boolean Q;

    static {
        Ki3.U("SystemAlarmService");
    }

    public final void c() {
        this.Q = true;
        Ki3.w().getClass();
        int i = AbstractC6839pQ2.a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        synchronized (C7107qQ2.a) {
            linkedHashMap.putAll(C7107qQ2.b);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) entry.getKey();
            if (wakeLock != null && wakeLock.isHeld()) {
                Ki3.w().getClass();
            }
        }
        stopSelf();
    }

    @Override // defpackage.AbstractServiceC7093qN0, android.app.Service
    public final void onCreate() {
        super.onCreate();
        C4546gr2 c4546gr2 = new C4546gr2(this);
        this.P = c4546gr2;
        if (c4546gr2.W != null) {
            Ki3.w().getClass();
        } else {
            c4546gr2.W = this;
        }
        this.Q = false;
    }

    @Override // defpackage.AbstractServiceC7093qN0, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        this.Q = true;
        C4546gr2 c4546gr2 = this.P;
        c4546gr2.getClass();
        Ki3.w().getClass();
        c4546gr2.R.f(c4546gr2);
        c4546gr2.W = null;
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        if (this.Q) {
            Ki3.w().getClass();
            C4546gr2 c4546gr2 = this.P;
            c4546gr2.getClass();
            Ki3.w().getClass();
            c4546gr2.R.f(c4546gr2);
            c4546gr2.W = null;
            C4546gr2 c4546gr3 = new C4546gr2(this);
            this.P = c4546gr3;
            if (c4546gr3.W != null) {
                Ki3.w().getClass();
            } else {
                c4546gr3.W = this;
            }
            this.Q = false;
        }
        if (intent == null) {
            return 3;
        }
        this.P.a(intent, i2);
        return 3;
    }
}
