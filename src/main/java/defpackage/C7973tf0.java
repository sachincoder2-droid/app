package defpackage;

import java.util.ArrayList;

/* JADX INFO: renamed from: tf0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7973tf0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C1703Qj1 T;
    public final /* synthetic */ InterfaceC6123mk1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7973tf0(C1703Qj1 c1703Qj1, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c1703Qj1;
        this.U = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7973tf0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C7973tf0(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        XU xu = XU.O;
        int i = this.S;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
            return UG2.a;
        }
        Gg3.i(obj);
        ArrayList arrayList = new ArrayList();
        C3398ca2 c3398ca2 = this.T.a;
        C7705sf0 c7705sf0 = new C7705sf0(arrayList, this.U, 0);
        this.S = 1;
        c3398ca2.getClass();
        C3398ca2.j(c3398ca2, c7705sf0, this);
        return xu;
    }
}
