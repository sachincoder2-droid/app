package defpackage;

import java.io.File;

/* JADX INFO: renamed from: xg0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9050xg0 extends N implements RU {
    public final /* synthetic */ int P = 1;

    public /* synthetic */ C9050xg0(OU ou) {
        super(ou);
    }

    private final void s0(PU pu, Throwable th) {
    }

    @Override // defpackage.RU
    public final void Q(PU pu, Throwable th) {
        switch (this.P) {
            case 0:
                break;
            default:
                try {
                    File file = AbstractC3806e6.a;
                    String simpleName = th.getClass().getSimpleName();
                    String message = th.getMessage();
                    AbstractC3806e6.c("AUDIO coroutine died " + simpleName + ": " + (message != null ? AbstractC5868ln2.p0(120, message) : null));
                } catch (Throwable unused) {
                    return;
                }
                break;
        }
    }

    public C9050xg0(AO2 ao2) {
        super(C0675Gm0.S);
    }
}
