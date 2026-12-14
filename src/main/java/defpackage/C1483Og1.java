package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: Og1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1483Og1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C2627Zg1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1483Og1(C2627Zg1 c2627Zg1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c2627Zg1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1483Og1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1483Og1(this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            this.S = 1;
            if (R03.b(20000L, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        C2627Zg1 c2627Zg1 = this.T;
        C3004b6 c3004b6 = c2627Zg1.l;
        if (c3004b6 == null) {
            c3004b6 = new C3004b6(1, 56, "", null, Q50.O);
        }
        C3004b6 c3004b6A = C3004b6.a(c3004b6, null, 0, "Model jawab dene me der laga raha hai, ruki hoon…", null, null, 55);
        c2627Zg1.l = c3004b6A;
        MayaForegroundService.T6.i(c3004b6A);
        return UG2.a;
    }
}
