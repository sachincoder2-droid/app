package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: hr1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4813hr1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C5080ir1 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ InterfaceC0139Bi0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4813hr1(C5080ir1 c5080ir1, String str, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c5080ir1;
        this.U = str;
        this.V = interfaceC0139Bi0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4813hr1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4813hr1(this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C4545gr1 c4545gr1 = C4545gr1.a;
            C5080ir1 c5080ir1 = this.T;
            Context context = c5080ir1.a;
            Object obj2 = c5080ir1.b;
            this.S = 1;
            obj = c4545gr1.g(context, this.U, obj2, this.V, this);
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
