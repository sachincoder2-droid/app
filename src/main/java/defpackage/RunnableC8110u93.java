package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: u93, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC8110u93 implements Runnable {
    public final /* synthetic */ int O;
    public final /* synthetic */ Qe3 P;

    public /* synthetic */ RunnableC8110u93(Qe3 qe3, int i) {
        this.O = i;
        this.P = qe3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.O) {
            case 0:
                break;
            case 1:
                Qe3 qe3 = this.P;
                synchronized (qe3) {
                    if (qe3.a == 1) {
                        qe3.a(1, "Timed out while binding");
                    }
                    break;
                }
                return;
            default:
                this.P.a(2, "Service disconnected");
                return;
        }
        while (true) {
            Qe3 qe4 = this.P;
            synchronized (qe4) {
                try {
                    if (qe4.a != 2) {
                        return;
                    }
                    if (qe4.d.isEmpty()) {
                        qe4.c();
                        return;
                    }
                    Sf3 sf3 = (Sf3) qe4.d.poll();
                    qe4.e.put(sf3.a, sf3);
                    ((ScheduledExecutorService) qe4.f.c).schedule(new RunnableC2218Vi0(27, qe4, sf3), 30L, TimeUnit.SECONDS);
                    if (Log.isLoggable("MessengerIpcClient", 3)) {
                        "Sending ".concat(String.valueOf(sf3));
                    }
                    Xh3 xh3 = qe4.f;
                    Messenger messenger = qe4.b;
                    int i = sf3.c;
                    Context context = (Context) xh3.b;
                    Message messageObtain = Message.obtain();
                    messageObtain.what = i;
                    messageObtain.arg1 = sf3.a;
                    messageObtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", sf3.b());
                    bundle.putString("pkg", context.getPackageName());
                    bundle.putBundle("data", sf3.d);
                    messageObtain.setData(bundle);
                    try {
                        NY ny = qe4.c;
                        Messenger messenger2 = (Messenger) ny.P;
                        if (messenger2 != null) {
                            messenger2.send(messageObtain);
                        } else {
                            O23 o23 = (O23) ny.Q;
                            if (o23 == null) {
                                throw new IllegalStateException("Both messengers are null");
                            }
                            Messenger messenger3 = o23.O;
                            messenger3.getClass();
                            messenger3.send(messageObtain);
                        }
                    } catch (RemoteException e) {
                        qe4.a(2, e.getMessage());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
