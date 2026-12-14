package defpackage;

import androidx.work.impl.WorkDatabase;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: h8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CallableC4620h8 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ CallableC4620h8(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.a) {
            case 0:
                return ((InterfaceC0035Ai0) this.b).a();
            default:
                WorkDatabase workDatabase = (WorkDatabase) ((LW1) this.b).P;
                Long l = workDatabase.m().l("next_alarm_manager_id");
                int iLongValue = l != null ? (int) l.longValue() : 0;
                workDatabase.m().n(new XJ1("next_alarm_manager_id", Long.valueOf(iLongValue != Integer.MAX_VALUE ? iLongValue + 1 : 0)));
                return Integer.valueOf(iLongValue);
        }
    }
}
