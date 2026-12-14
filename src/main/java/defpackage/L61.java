package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class L61 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public Iterator S;
    public int T;
    public final /* synthetic */ MayaForegroundService U;
    public final /* synthetic */ String V;
    public final /* synthetic */ int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L61(MayaForegroundService mayaForegroundService, String str, int i, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = mayaForegroundService;
        this.V = str;
        this.W = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((L61) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new L61(this.U, this.V, this.W, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0048  */
    /* JADX WARN: Code duplicated, block: B:21:0x005e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:? A[LOOP:0: B:14:0x0042->B:24:?, LOOP_END, SYNTHETIC] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Iterator it;
        long j;
        XU xu = XU.O;
        int i = this.T;
        if (i != 0) {
            if (i == 1) {
                Gg3.i(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = this.S;
                Gg3.i(obj);
            }
            while (it.hasNext()) {
                j = ((C7409rZ1) it.next()).a;
                this.S = it;
                this.T = 2;
                if (MayaForegroundService.h0(this.U, j, this.V, this) == xu) {
                    return xu;
                }
            }
            return UG2.a;
        }
        Gg3.i(obj);
        long jCurrentTimeMillis = System.currentTimeMillis();
        ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
        K61 k61 = new K61(this.U, this.W, jCurrentTimeMillis, null);
        this.T = 1;
        obj = AbstractC5030if3.h(executorC8203uX, k61, this);
        if (obj == xu) {
            return xu;
        }
        it = ((List) obj).iterator();
        while (it.hasNext()) {
            j = ((C7409rZ1) it.next()).a;
            this.S = it;
            this.T = 2;
            if (MayaForegroundService.h0(this.U, j, this.V, this) == xu) {
                return xu;
            }
        }
        return UG2.a;
    }
}
