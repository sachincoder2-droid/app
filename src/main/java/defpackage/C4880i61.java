package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.util.List;

/* JADX INFO: renamed from: i61, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4880i61 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ MayaForegroundService T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4880i61(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4880i61) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4880i61(this.T, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0050 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0051  */
    /* JADX WARN: Code duplicated, block: B:26:0x005c  */
    /* JADX WARN: Code duplicated, block: B:29:0x006f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x0076 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x0077  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C3937eb1 c3937eb1;
        XU xu = XU.O;
        int i = this.S;
        UG2 ug2 = UG2.a;
        if (i != 0) {
            if (i == 1) {
                Gg3.i(obj);
            } else if (i == 2) {
                Gg3.i(obj);
                if (this.T.o2) {
                    return ug2;
                }
                this.T.p2 = null;
                c3937eb1 = this.T.P;
                if (c3937eb1 != null) {
                    List list = C3937eb1.y1;
                    c3937eb1.F0(false);
                }
                this.T.P = null;
                this.S = 3;
                if (R03.b(800L, this) == xu) {
                    return xu;
                }
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            if (this.T.o2) {
                return ug2;
            }
            MayaForegroundService.G3(this.T, true, false, 2);
            return ug2;
        }
        Gg3.i(obj);
        long j = this.T.c3;
        this.S = 1;
        if (R03.b(j, this) == xu) {
            return xu;
        }
        if (this.T.o2) {
            return ug2;
        }
        MayaForegroundService mayaForegroundService = this.T;
        this.S = 2;
        if (MayaForegroundService.j(15000L, this, mayaForegroundService) == xu) {
            return xu;
        }
        if (this.T.o2) {
            return ug2;
        }
        this.T.p2 = null;
        c3937eb1 = this.T.P;
        if (c3937eb1 != null) {
            List list2 = C3937eb1.y1;
            c3937eb1.F0(false);
        }
        this.T.P = null;
        this.S = 3;
        if (R03.b(800L, this) == xu) {
            return xu;
        }
        if (this.T.o2) {
            return ug2;
        }
        MayaForegroundService.G3(this.T, true, false, 2);
        return ug2;
    }
}
