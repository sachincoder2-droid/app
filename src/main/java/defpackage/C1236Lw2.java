package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: Lw2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1236Lw2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ Context T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1236Lw2(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1236Lw2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1236Lw2(this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        UG2 ug2 = UG2.a;
        if (i == 0) {
            Gg3.i(obj);
            C1556Oy2 c1556Oy2 = C1556Oy2.a;
            C7787sy2 c7787sy2J = C1556Oy2.j(this.T, "find \"/data/data/com.termux/files/home/.maya/live\" -name '*.log' -mmin +2880 -delete 2>/dev/null; echo MAYA_LIVE_READ-clean");
            if (c7787sy2J == null) {
                return ug2;
            }
            this.S = 1;
            if (c1556Oy2.b(c7787sy2J, 10000L, this) == xu) {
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
