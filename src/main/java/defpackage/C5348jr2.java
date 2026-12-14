package defpackage;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.work.impl.foreground.SystemForegroundService;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: jr2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5348jr2 implements InterfaceC1212Lq1, InterfaceC4085f80 {
    public static final /* synthetic */ int X = 0;
    public final C5791lW2 O;
    public final C6595oW2 P;
    public final Object Q = new Object();
    public C3382cW2 R;
    public final LinkedHashMap S;
    public final HashMap T;
    public final HashMap U;
    public final C1563Pa1 V;
    public InterfaceC5081ir2 W;

    static {
        Ki3.U("SystemFgDispatcher");
    }

    public C5348jr2(Context context) {
        C5791lW2 c5791lW2N = C5791lW2.n(context);
        this.O = c5791lW2N;
        this.P = c5791lW2N.k;
        this.R = null;
        this.S = new LinkedHashMap();
        this.U = new HashMap();
        this.T = new HashMap();
        this.V = new C1563Pa1(c5791lW2N.q);
        c5791lW2N.m.a(this);
    }

    public static Intent a(Context context, C3382cW2 c3382cW2, C2522Yg0 c2522Yg0) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_NOTIFY");
        intent.putExtra("KEY_NOTIFICATION_ID", c2522Yg0.a);
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", c2522Yg0.b);
        intent.putExtra("KEY_NOTIFICATION", c2522Yg0.c);
        intent.putExtra("KEY_WORKSPEC_ID", c3382cW2.a);
        intent.putExtra("KEY_GENERATION", c3382cW2.b);
        return intent;
    }

    public static Intent c(Context context, C3382cW2 c3382cW2, C2522Yg0 c2522Yg0) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", c3382cW2.a);
        intent.putExtra("KEY_GENERATION", c3382cW2.b);
        intent.putExtra("KEY_NOTIFICATION_ID", c2522Yg0.a);
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", c2522Yg0.b);
        intent.putExtra("KEY_NOTIFICATION", c2522Yg0.c);
        return intent;
    }

    @Override // defpackage.InterfaceC1212Lq1
    public final void b(C9006xW2 c9006xW2, AbstractC6844pS abstractC6844pS) {
        if (abstractC6844pS instanceof C6576oS) {
            String str = c9006xW2.a;
            Ki3.w().getClass();
            C3382cW2 c3382cW2D = Mg3.d(c9006xW2);
            C5791lW2 c5791lW2 = this.O;
            c5791lW2.getClass();
            c5791lW2.k.a(new RunnableC0053Am2(c5791lW2.m, new C1504Ol2(c3382cW2D), true, -512));
        }
    }

    @Override // defpackage.InterfaceC4085f80
    public final void d(C3382cW2 c3382cW2, boolean z) {
        Map.Entry entry;
        synchronized (this.Q) {
            try {
                SD0 sd0 = ((C9006xW2) this.T.remove(c3382cW2)) != null ? (SD0) this.U.remove(c3382cW2) : null;
                if (sd0 != null) {
                    sd0.g(null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        C2522Yg0 c2522Yg0 = (C2522Yg0) this.S.remove(c3382cW2);
        if (c3382cW2.equals(this.R)) {
            if (this.S.size() > 0) {
                Iterator it = this.S.entrySet().iterator();
                Object next = it.next();
                while (true) {
                    entry = (Map.Entry) next;
                    if (!it.hasNext()) {
                        break;
                    } else {
                        next = it.next();
                    }
                }
                this.R = (C3382cW2) entry.getKey();
                if (this.W != null) {
                    C2522Yg0 c2522Yg1 = (C2522Yg0) entry.getValue();
                    InterfaceC5081ir2 interfaceC5081ir2 = this.W;
                    SystemForegroundService systemForegroundService = (SystemForegroundService) interfaceC5081ir2;
                    systemForegroundService.P.post(new RunnableC5616kr2(systemForegroundService, c2522Yg1.a, c2522Yg1.c, c2522Yg1.b));
                    SystemForegroundService systemForegroundService2 = (SystemForegroundService) this.W;
                    systemForegroundService2.P.post(new RunnableC4299fx(systemForegroundService2, c2522Yg1.a, 2));
                }
            } else {
                this.R = null;
            }
        }
        InterfaceC5081ir2 interfaceC5081ir3 = this.W;
        if (c2522Yg0 == null || interfaceC5081ir3 == null) {
            return;
        }
        Ki3 ki3W = Ki3.w();
        c3382cW2.toString();
        ki3W.getClass();
        SystemForegroundService systemForegroundService3 = (SystemForegroundService) interfaceC5081ir3;
        systemForegroundService3.P.post(new RunnableC4299fx(systemForegroundService3, c2522Yg0.a, 2));
    }

    public final void e(Intent intent) {
        int i = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        C3382cW2 c3382cW2 = new C3382cW2(intent.getStringExtra("KEY_WORKSPEC_ID"), intent.getIntExtra("KEY_GENERATION", 0));
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        Ki3.w().getClass();
        if (notification == null || this.W == null) {
            return;
        }
        C2522Yg0 c2522Yg0 = new C2522Yg0(intExtra, notification, intExtra2);
        LinkedHashMap linkedHashMap = this.S;
        linkedHashMap.put(c3382cW2, c2522Yg0);
        if (this.R == null) {
            this.R = c3382cW2;
            SystemForegroundService systemForegroundService = (SystemForegroundService) this.W;
            systemForegroundService.P.post(new RunnableC5616kr2(systemForegroundService, intExtra, notification, intExtra2));
            return;
        }
        SystemForegroundService systemForegroundService2 = (SystemForegroundService) this.W;
        systemForegroundService2.P.post(new RunnableC7704sf(systemForegroundService2, intExtra, notification, 3));
        if (intExtra2 == 0 || Build.VERSION.SDK_INT < 29) {
            return;
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            i |= ((C2522Yg0) ((Map.Entry) it.next()).getValue()).b;
        }
        C2522Yg0 c2522Yg1 = (C2522Yg0) linkedHashMap.get(this.R);
        if (c2522Yg1 != null) {
            SystemForegroundService systemForegroundService3 = (SystemForegroundService) this.W;
            systemForegroundService3.P.post(new RunnableC5616kr2(systemForegroundService3, c2522Yg1.a, c2522Yg1.c, i));
        }
    }

    public final void f() {
        this.W = null;
        synchronized (this.Q) {
            try {
                Iterator it = this.U.values().iterator();
                while (it.hasNext()) {
                    ((SD0) it.next()).g(null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.O.m.f(this);
    }
}
