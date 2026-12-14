package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class BC1 extends BroadcastReceiver {
    public final /* synthetic */ InterfaceC4414gN a;
    public final /* synthetic */ AtomicInteger b;

    public BC1(C4682hN c4682hN, AtomicInteger atomicInteger) {
        this.a = c4682hN;
        this.b = atomicInteger;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int resultCode = getResultCode();
        InterfaceC4414gN interfaceC4414gN = this.a;
        if (resultCode != -1) {
            ((C4682hN) interfaceC4414gN).j0(new C7317rC1(resultCode));
        } else if (this.b.decrementAndGet() <= 0) {
            ((C4682hN) interfaceC4414gN).j0(C7585sC1.a);
        }
    }
}
