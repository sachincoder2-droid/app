package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: loaded from: classes.dex */
public final class T71 extends AbstractC2352Wp2 implements InterfaceC0763Hi0 {
    public int S;
    public /* synthetic */ String T;
    public /* synthetic */ String U;
    public /* synthetic */ String V;
    public final /* synthetic */ MayaForegroundService W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T71(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(4, interfaceC4174fU);
        this.W = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0763Hi0
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4) {
        T71 t71 = new T71(this.W, (InterfaceC4174fU) obj4);
        t71.T = (String) obj;
        t71.U = (String) obj2;
        t71.V = (String) obj3;
        return t71.u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            String str = this.T;
            String str2 = this.U;
            String str3 = this.V;
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            S71 s71 = new S71(this.W, str, str2, str3, null);
            this.T = null;
            this.U = null;
            this.S = 1;
            obj = AbstractC5030if3.h(executorC8203uX, s71, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return obj;
    }
}
