package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: eX1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3920eX1 {
    public static int h;
    public static PendingIntent i;
    public static final Pattern j = Pattern.compile("\\|ID\\|([^|]+)\\|:?+(.*)");
    public final Context b;
    public final C2305We c;
    public final ScheduledThreadPoolExecutor d;
    public Messenger f;
    public O23 g;
    public final C0629Ga2 a = new C0629Ga2(0);
    public final Messenger e = new Messenger(new FZ2(this, Looper.getMainLooper()));

    public C3920eX1(Context context) {
        this.b = context;
        this.c = new C2305We(context);
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1);
        scheduledThreadPoolExecutor.setKeepAliveTime(60L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        this.d = scheduledThreadPoolExecutor;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:39:0x00cb  */
    public final C8795wi3 a(Bundle bundle) {
        String string;
        synchronized (C3920eX1.class) {
            int i2 = h;
            h = i2 + 1;
            string = Integer.toString(i2);
        }
        C2272Vv2 c2272Vv2 = new C2272Vv2();
        synchronized (this.a) {
            this.a.put(string, c2272Vv2);
        }
        Intent intent = new Intent();
        intent.setPackage("com.google.android.gms");
        if (this.c.m() == 2) {
            intent.setAction("com.google.iid.TOKEN_REQUEST");
        } else {
            intent.setAction("com.google.android.c2dm.intent.REGISTER");
        }
        intent.putExtras(bundle);
        Context context = this.b;
        synchronized (C3920eX1.class) {
            try {
                if (i == null) {
                    Intent intent2 = new Intent();
                    intent2.setPackage("com.google.example.invalidpackage");
                    i = PendingIntent.getBroadcast(context, 0, intent2, AbstractC7143qZ2.a);
                }
                intent.putExtra("app", i);
            } catch (Throwable th) {
                throw th;
            }
        }
        intent.putExtra("kid", "|ID|" + string + "|");
        if (Log.isLoggable("Rpc", 3)) {
            "Sending ".concat(String.valueOf(intent.getExtras()));
        }
        intent.putExtra("google.messenger", this.e);
        if (this.f != null || this.g != null) {
            Message messageObtain = Message.obtain();
            messageObtain.obj = intent;
            try {
                Messenger messenger = this.f;
                if (messenger != null) {
                    messenger.send(messageObtain);
                } else {
                    Messenger messenger2 = this.g.O;
                    messenger2.getClass();
                    messenger2.send(messageObtain);
                }
            } catch (RemoteException unused) {
                if (this.c.m() == 2) {
                    this.b.sendBroadcast(intent);
                } else {
                    this.b.startService(intent);
                }
            }
        } else if (this.c.m() == 2) {
            this.b.sendBroadcast(intent);
        } else {
            this.b.startService(intent);
        }
        c2272Vv2.a.a(ExecutorC3510d00.R, new C2231Vl1(this, string, this.d.schedule(new RunnableC5804la(c2272Vv2, 21), 30L, TimeUnit.SECONDS), 17));
        return c2272Vv2.a;
    }

    public final void b(String str, Bundle bundle) {
        synchronized (this.a) {
            try {
                C2272Vv2 c2272Vv2 = (C2272Vv2) this.a.remove(str);
                if (c2272Vv2 == null) {
                    return;
                }
                c2272Vv2.b(bundle);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
