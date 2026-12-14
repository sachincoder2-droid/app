package defpackage;

import android.content.Intent;
import android.os.Binder;
import android.os.Process;

/* JADX INFO: loaded from: classes2.dex */
public final class MV2 extends Binder {
    public final LS1 a;

    public MV2(LS1 ls1) {
        this.a = ls1;
    }

    public final void a(NV2 nv2) {
        if (Binder.getCallingUid() != Process.myUid()) {
            throw new SecurityException("Binding only allowed within app");
        }
        Intent intent = nv2.a;
        V60 v60 = (V60) this.a.O;
        v60.getClass();
        C2272Vv2 c2272Vv2 = new C2272Vv2();
        v60.O.execute(new RunnableC3524d3(v60, intent, c2272Vv2, 13));
        c2272Vv2.a.a(new ExecutorC6112mi(1), new C8019tp2(nv2, 13));
    }
}
