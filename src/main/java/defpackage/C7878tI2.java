package defpackage;

import java.io.File;

/* JADX INFO: renamed from: tI2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7878tI2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C8682wI2 T;
    public final /* synthetic */ C4665hI2 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7878tI2(C8682wI2 c8682wI2, C4665hI2 c4665hI2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c8682wI2;
        this.U = c4665hI2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7878tI2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C7878tI2(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        C8682wI2 c8682wI2 = this.T;
        if (i == 0) {
            Gg3.i(obj);
            this.S = 1;
            c8682wI2.getClass();
            obj = AbstractC5030if3.h(AbstractC5651l00.b, new C8414vI2(c8682wI2, this.U, null), this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        File file = (File) obj;
        UG2 ug2 = UG2.a;
        if (file != null && (c8682wI2.e.getValue() instanceof E10)) {
            G10 g10 = new G10(file);
            C2544Yl2 c2544Yl2 = c8682wI2.e;
            c2544Yl2.getClass();
            c2544Yl2.j(null, g10);
        }
        return ug2;
    }
}
