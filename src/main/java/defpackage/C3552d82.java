package defpackage;

import java.util.List;

/* JADX INFO: renamed from: d82, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3552d82 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public InterfaceC6123mk1 S;
    public int T;
    public final /* synthetic */ Z52 U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ InterfaceC6123mk1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3552d82(Z52 z52, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = z52;
        this.V = interfaceC6123mk1;
        this.W = interfaceC6123mk2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3552d82) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3552d82(this.U, this.V, this.W, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        InterfaceC6123mk1 interfaceC6123mk1;
        InterfaceC6123mk1 interfaceC6123mk2;
        Object obj2;
        XU xu = XU.O;
        int i = this.T;
        UG2 ug2 = UG2.a;
        if (i == 0) {
            Gg3.i(obj);
            Z52 z52 = this.U;
            if (z52 == null) {
                return ug2;
            }
            float f = AbstractC5693l82.a;
            InterfaceC6123mk1 interfaceC6123mk3 = this.V;
            boolean zO = AbstractC8011tn2.o((String) interfaceC6123mk3.getValue());
            interfaceC6123mk1 = this.W;
            if (zO) {
                obj2 = Q50.O;
            } else {
                AX ax = AbstractC5651l00.a;
                C3284c82 c3284c82 = new C3284c82(z52, interfaceC6123mk3, null);
                this.S = interfaceC6123mk1;
                this.T = 1;
                obj = AbstractC5030if3.h(ax, c3284c82, this);
                if (obj == xu) {
                    return xu;
                }
                interfaceC6123mk2 = interfaceC6123mk1;
            }
            float f2 = AbstractC5693l82.a;
            interfaceC6123mk1.setValue(obj2);
            return ug2;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        interfaceC6123mk2 = this.S;
        Gg3.i(obj);
        obj2 = (List) obj;
        interfaceC6123mk1 = interfaceC6123mk2;
        float f3 = AbstractC5693l82.a;
        interfaceC6123mk1.setValue(obj2);
        return ug2;
    }
}
