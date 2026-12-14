package defpackage;

import android.content.Context;
import java.util.List;

/* JADX INFO: renamed from: cn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3456cn {
    public static volatile List b;
    public static final C3456cn a = new C3456cn();
    public static final C3208br2 c = new C3208br2(C2921an.Q);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(Context context, InterfaceC4174fU interfaceC4174fU) {
        C2545Ym c2545Ym;
        if (interfaceC4174fU instanceof C2545Ym) {
            c2545Ym = (C2545Ym) interfaceC4174fU;
            int i = c2545Ym.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c2545Ym.T = i - Integer.MIN_VALUE;
            } else {
                c2545Ym = new C2545Ym(this, interfaceC4174fU);
            }
        } else {
            c2545Ym = new C2545Ym(this, interfaceC4174fU);
        }
        Object objH = c2545Ym.R;
        XU xu = XU.O;
        int i2 = c2545Ym.T;
        if (i2 == 0) {
            Gg3.i(objH);
            List list = b;
            if (list != null) {
                return list;
            }
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C2649Zm c2649Zm = new C2649Zm(context, null);
            c2545Ym.T = 1;
            objH = AbstractC5030if3.h(executorC8203uX, c2649Zm, c2545Ym);
            if (objH == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objH);
        }
        C2129Um c2129Um = C2129Um.a;
        List listE = C2129Um.e((List) objH);
        b = listE;
        return listE;
    }
}
