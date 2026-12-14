package defpackage;

import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: renamed from: vx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C8584vx implements InterfaceC3496cx {
    public final /* synthetic */ C0406Dx O;

    @Override // defpackage.InterfaceC3496cx
    public Object s(C3229bx c3229bx) {
        C0406Dx c0406Dx = this.O;
        c0406Dx.getClass();
        try {
            c0406Dx.Q.execute(new M7(14, c0406Dx, c3229bx));
            return "isMeteringRepeatingAttached";
        } catch (RejectedExecutionException unused) {
            c3229bx.c(new RuntimeException("Unable to check if MeteringRepeating is attached. Camera executor shut down."));
            return "isMeteringRepeatingAttached";
        }
    }
}
