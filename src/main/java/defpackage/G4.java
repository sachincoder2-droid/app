package defpackage;

import android.content.Context;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class G4 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public InterfaceC6123mk1 S;
    public int T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ C3724dn V;
    public final /* synthetic */ InterfaceC6123mk1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G4(C3724dn c3724dn, InterfaceC4174fU interfaceC4174fU, InterfaceC6123mk1 interfaceC6123mk1, Context context) {
        super(2, interfaceC4174fU);
        this.U = context;
        this.V = c3724dn;
        this.W = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((G4) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new G4(this.V, interfaceC4174fU, this.W, this.U);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        InterfaceC6123mk1 interfaceC6123mk1;
        XU xu = XU.O;
        int i = this.T;
        if (i == 0) {
            Gg3.i(obj);
            ConcurrentHashMap concurrentHashMap = C0262Cn.a;
            String str = this.V.a;
            InterfaceC6123mk1 interfaceC6123mk2 = this.W;
            this.S = interfaceC6123mk2;
            this.T = 1;
            C6613ob c6613ob = (C6613ob) C0262Cn.a.get(str);
            if (c6613ob != null) {
                obj = c6613ob;
            } else {
                obj = C0262Cn.b.contains(str) ? null : AbstractC5030if3.h(AbstractC5651l00.b, new C0158Bn(null, this.U, str), this);
            }
            if (obj == xu) {
                return xu;
            }
            interfaceC6123mk1 = interfaceC6123mk2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC6123mk1 = this.S;
            Gg3.i(obj);
        }
        interfaceC6123mk1.setValue((C6613ob) obj);
        return UG2.a;
    }
}
