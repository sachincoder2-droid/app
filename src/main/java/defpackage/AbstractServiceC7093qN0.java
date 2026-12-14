package defpackage;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* JADX INFO: renamed from: qN0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractServiceC7093qN0 extends Service implements InterfaceC6289nN0 {
    public final C2231Vl1 O = new C2231Vl1(this);

    @Override // defpackage.InterfaceC6289nN0
    public final C6825pN0 f() {
        return (C6825pN0) this.O.P;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        this.O.u(EnumC3077bN0.ON_START);
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        this.O.u(EnumC3077bN0.ON_CREATE);
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        EnumC3077bN0 enumC3077bN0 = EnumC3077bN0.ON_STOP;
        C2231Vl1 c2231Vl1 = this.O;
        c2231Vl1.u(enumC3077bN0);
        c2231Vl1.u(EnumC3077bN0.ON_DESTROY);
        super.onDestroy();
    }

    @Override // android.app.Service
    public final void onStart(Intent intent, int i) {
        this.O.u(EnumC3077bN0.ON_START);
        super.onStart(intent, i);
    }
}
