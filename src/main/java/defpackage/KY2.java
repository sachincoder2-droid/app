package defpackage;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes.dex */
public abstract class KY2 {
    public final int a;

    public KY2(int i) {
        this.a = i;
    }

    public static Status g(RemoteException remoteException) {
        return new Status(19, remoteException.getClass().getSimpleName() + ": " + remoteException.getLocalizedMessage(), null, null);
    }

    public abstract boolean a(EY2 ey2);

    public abstract C7958tc0[] b(EY2 ey2);

    public abstract void c(Status status);

    public abstract void d(RuntimeException runtimeException);

    public abstract void e(EY2 ey2);

    public abstract void f(RA0 ra0, boolean z);
}
