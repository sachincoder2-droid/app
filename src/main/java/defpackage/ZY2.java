package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ZY2 extends KY2 {
    public final C6137mo b;
    public final C2272Vv2 c;
    public final Ki3 d;

    public ZY2(int i, C6137mo c6137mo, C2272Vv2 c2272Vv2, Ki3 ki3) {
        super(i);
        this.c = c2272Vv2;
        this.b = c6137mo;
        this.d = ki3;
        if (i == 2 && c6137mo.P) {
            throw new IllegalArgumentException("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
        }
    }

    @Override // defpackage.KY2
    public final boolean a(EY2 ey2) {
        return this.b.P;
    }

    @Override // defpackage.KY2
    public final C7958tc0[] b(EY2 ey2) {
        return (C7958tc0[]) this.b.R;
    }

    @Override // defpackage.KY2
    public final void c(Status status) {
        this.d.getClass();
        this.c.c(status.Q != null ? new C5514kU1(status) : new C8771we(status));
    }

    @Override // defpackage.KY2
    public final void d(RuntimeException runtimeException) {
        this.c.c(runtimeException);
    }

    @Override // defpackage.KY2
    public final void e(EY2 ey2) throws DeadObjectException {
        C2272Vv2 c2272Vv2 = this.c;
        try {
            C6137mo c6137mo = this.b;
            ((ES1) ((C6137mo) c6137mo.S).R).v(ey2.b, c2272Vv2);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            c(KY2.g(e2));
        } catch (RuntimeException e3) {
            c2272Vv2.c(e3);
        }
    }

    @Override // defpackage.KY2
    public final void f(RA0 ra0, boolean z) {
        Boolean boolValueOf = Boolean.valueOf(z);
        Map map = (Map) ra0.Q;
        C2272Vv2 c2272Vv2 = this.c;
        map.put(c2272Vv2, boolValueOf);
        C8795wi3 c8795wi3 = c2272Vv2.a;
        NY ny = new NY(ra0, c2272Vv2);
        c8795wi3.getClass();
        c8795wi3.b.A(new V63(AbstractC2376Wv2.a, ny));
        c8795wi3.p();
    }
}
