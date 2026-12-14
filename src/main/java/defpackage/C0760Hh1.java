package defpackage;

import androidx.compose.material3.internal.a;

/* JADX INFO: renamed from: Hh1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0760Hh1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C6343na2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0760Hh1(C6343na2 c6343na2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c6343na2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0760Hh1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0760Hh1(this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        UG2 ug2 = UG2.a;
        if (i == 0) {
            Gg3.i(obj);
            this.S = 1;
            EnumC6611oa2 enumC6611oa2 = EnumC6611oa2.P;
            C9274yW2 c9274yW2 = this.T.c;
            Object objB = a.b(c9274yW2, enumC6611oa2, ((C8054ty1) c9274yW2.k).h(), this);
            if (objB != xu) {
                objB = ug2;
            }
            if (objB == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return ug2;
    }
}
