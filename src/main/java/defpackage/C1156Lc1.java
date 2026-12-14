package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: Lc1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1156Lc1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C2195Vc1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1156Lc1(C2195Vc1 c2195Vc1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c2195Vc1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((C1156Lc1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
        return XU.O;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1156Lc1(this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C5498kQ1 c5498kQ1 = new C5498kQ1();
            ZN1 zn1 = MayaForegroundService.P6;
            C4527gn c4527gn = (C4527gn) zn1.O.getValue();
            c5498kQ1.O = c4527gn != null ? c4527gn.a : 0L;
            C1578Pe0 c1578Pe0 = new C1578Pe0(4, c5498kQ1, this.T);
            this.S = 1;
            if (zn1.O.b(c1578Pe0, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        throw new C6288nN();
    }
}
