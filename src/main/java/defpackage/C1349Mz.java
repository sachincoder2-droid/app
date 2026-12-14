package defpackage;

import java.util.concurrent.Future;

/* JADX INFO: renamed from: Mz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1349Mz implements InterfaceC1453Nz {
    public final /* synthetic */ int O;
    public final Object P;

    public /* synthetic */ C1349Mz(Object obj, int i) {
        this.O = i;
        this.P = obj;
    }

    @Override // defpackage.InterfaceC1453Nz
    public final void b(Throwable th) {
        switch (this.O) {
            case 0:
                if (th != null) {
                    ((Future) this.P).cancel(false);
                }
                break;
            case 1:
                ((InterfaceC0139Bi0) this.P).k(th);
                break;
            default:
                ((InterfaceC8062u00) this.P).a();
                break;
        }
    }

    public final String toString() {
        switch (this.O) {
            case 0:
                return "CancelFutureOnCancel[" + ((Future) this.P) + ']';
            case 1:
                return "CancelHandler.UserSupplied[" + ((InterfaceC0139Bi0) this.P).getClass().getSimpleName() + '@' + WW.f(this) + ']';
            default:
                return "DisposeOnCancel[" + ((InterfaceC8062u00) this.P) + ']';
        }
    }
}
