package defpackage;

import com.getmaya.android.ring.RingActivity;

/* JADX INFO: renamed from: hV1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4716hV1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ RingActivity T;
    public final /* synthetic */ InterfaceC2232Vl2 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4716hV1(RingActivity ringActivity, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = ringActivity;
        this.U = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4716hV1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4716hV1(this.T, (InterfaceC6123mk1) this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        C9001xV1 c9001xV1 = C9001xV1.a;
        RingActivity ringActivity = this.T;
        if (i == 0) {
            Gg3.i(obj);
            AbstractC9537zV1 abstractC9537zV1 = (AbstractC9537zV1) this.U.getValue();
            if (AbstractC2894ag3.b(abstractC9537zV1, c9001xV1)) {
                ringActivity.finish();
            } else if (abstractC9537zV1 instanceof C8197uV1) {
                this.S = 1;
                if (R03.b(1500L, this) == xu) {
                    return xu;
                }
            } else if (ringActivity.i0.length() == 0) {
                int i2 = RingActivity.j0;
                ringActivity.i0 = UF0.i(abstractC9537zV1);
            }
            return UG2.a;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Gg3.i(obj);
        C2544Yl2 c2544Yl2 = BV1.b;
        if (c2544Yl2.getValue() instanceof C8197uV1) {
            c2544Yl2.j(null, c9001xV1);
        }
        ringActivity.finish();
        return UG2.a;
    }
}
