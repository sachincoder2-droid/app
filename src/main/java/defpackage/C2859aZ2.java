package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: renamed from: aZ2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2859aZ2 extends KY2 {
    public final C2272Vv2 b;

    public C2859aZ2(BO0 bo0, C2272Vv2 c2272Vv2) {
        super(4);
        this.b = c2272Vv2;
    }

    @Override // defpackage.KY2
    public final boolean a(EY2 ey2) {
        return false;
    }

    @Override // defpackage.KY2
    public final C7958tc0[] b(EY2 ey2) {
        return null;
    }

    @Override // defpackage.KY2
    public final void c(Status status) {
        this.b.c(new C8771we(status));
    }

    @Override // defpackage.KY2
    public final void d(RuntimeException runtimeException) {
        this.b.c(runtimeException);
    }

    @Override // defpackage.KY2
    public final void e(EY2 ey2) throws DeadObjectException {
        try {
            h(ey2);
        } catch (DeadObjectException e) {
            c(KY2.g(e));
            throw e;
        } catch (RemoteException e2) {
            c(KY2.g(e2));
        } catch (RuntimeException e3) {
            this.b.c(e3);
        }
    }

    @Override // defpackage.KY2
    public final /* bridge */ /* synthetic */ void f(RA0 ra0, boolean z) {
    }

    public final void h(EY2 ey2) {
        this.b.d(Boolean.FALSE);
    }
}
