package defpackage;

import java.util.List;

/* JADX INFO: renamed from: Fv1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0608Fv1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ List T;
    public final /* synthetic */ EnumC0400Dv1 U;
    public final /* synthetic */ C9224yK0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0608Fv1(List list, EnumC0400Dv1 enumC0400Dv1, C9224yK0 c9224yK0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = list;
        this.U = enumC0400Dv1;
        this.V = c9224yK0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0608Fv1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0608Fv1(this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            int iIndexOf = this.T.indexOf(this.U);
            if (iIndexOf > 1) {
                this.S = 1;
                YJ1 yj1 = C9224yK0.x;
                if (this.V.j(iIndexOf - 1, 0, this) == xu) {
                    return xu;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return UG2.a;
    }
}
