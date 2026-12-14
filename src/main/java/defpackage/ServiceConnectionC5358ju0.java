package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Messenger;

/* JADX INFO: renamed from: ju0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ServiceConnectionC5358ju0 implements ServiceConnection {
    public final /* synthetic */ C8305uu0 a;

    public ServiceConnectionC5358ju0(C8305uu0 c8305uu0) {
        this.a = c8305uu0;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.a.c = iBinder != null ? new Messenger(iBinder) : null;
        C4682hN c4682hN = this.a.d;
        if (c4682hN != null) {
            c4682hN.j0(Boolean.valueOf(this.a.c != null));
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.a.c = null;
    }
}
