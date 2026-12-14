package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.common.internal.a;

/* JADX INFO: loaded from: classes.dex */
public final class H33 implements ServiceConnection {
    public final int a;
    public final /* synthetic */ a b;

    public H33(a aVar, int i) {
        this.b = aVar;
        this.a = i;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        int i;
        int i2;
        a aVar = this.b;
        if (iBinder == null) {
            synchronized (aVar.f) {
                i = aVar.m;
            }
            if (i == 3) {
                aVar.t = true;
                i2 = 5;
            } else {
                i2 = 4;
            }
            L03 l03 = aVar.e;
            l03.sendMessage(l03.obtainMessage(i2, aVar.v.get(), 16));
            return;
        }
        synchronized (aVar.g) {
            try {
                a aVar2 = this.b;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                aVar2.h = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof C9286yZ2)) ? new C9286yZ2(iBinder) : (C9286yZ2) iInterfaceQueryLocalInterface;
            } catch (Throwable th) {
                throw th;
            }
        }
        a aVar3 = this.b;
        int i3 = this.a;
        aVar3.getClass();
        G53 g53 = new G53(aVar3, 0);
        L03 l04 = aVar3.e;
        l04.sendMessage(l04.obtainMessage(7, i3, -1, g53));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        a aVar;
        synchronized (this.b.g) {
            aVar = this.b;
            aVar.h = null;
        }
        int i = this.a;
        L03 l03 = aVar.e;
        l03.sendMessage(l03.obtainMessage(6, i, 1));
    }
}
