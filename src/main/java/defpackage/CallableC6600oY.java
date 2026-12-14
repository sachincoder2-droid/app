package defpackage;

import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: oY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CallableC6600oY implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ CallableC6600oY(Object obj, Object obj2, Object obj3, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.a) {
            case 0:
                ScheduledExecutorServiceC6868pY scheduledExecutorServiceC6868pY = (ScheduledExecutorServiceC6868pY) this.b;
                scheduledExecutorServiceC6868pY.getClass();
                return scheduledExecutorServiceC6868pY.O.submit(new M7(27, (Callable) this.c, (LW1) this.d));
            default:
                WorkDatabase workDatabase = ((C8693wL1) this.b).e;
                AW2 aw2V = workDatabase.v();
                String str = (String) this.d;
                ((ArrayList) this.c).addAll(aw2V.k(str));
                return workDatabase.u().o(str);
        }
    }
}
