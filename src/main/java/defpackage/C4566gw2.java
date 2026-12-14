package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: gw2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4566gw2 {
    public static final C4566gw2 a = new C4566gw2();
    public static final C4273fq1 b;

    static {
        C4005eq1 c4005eq1 = new C4005eq1();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c4005eq1.b(12L, timeUnit);
        b = AbstractC0094Ax.c(c4005eq1, 20L, timeUnit, c4005eq1);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, InterfaceC4174fU interfaceC4174fU) {
        C4030ew2 c4030ew2;
        if (interfaceC4174fU instanceof C4030ew2) {
            c4030ew2 = (C4030ew2) interfaceC4174fU;
            int i = c4030ew2.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4030ew2.T = i - Integer.MIN_VALUE;
            } else {
                c4030ew2 = new C4030ew2(this, interfaceC4174fU);
            }
        } else {
            c4030ew2 = new C4030ew2(this, interfaceC4174fU);
        }
        Object objH = c4030ew2.R;
        XU xu = XU.O;
        int i2 = c4030ew2.T;
        if (i2 == 0) {
            Gg3.i(objH);
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C4298fw2 c4298fw2 = new C4298fw2(str, null);
            c4030ew2.T = 1;
            objH = AbstractC5030if3.h(executorC8203uX, c4298fw2, c4030ew2);
            if (objH == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objH);
        }
        return ((OU1) objH).O;
    }
}
