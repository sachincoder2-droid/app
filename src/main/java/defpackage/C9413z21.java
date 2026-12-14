package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.util.List;

/* JADX INFO: renamed from: z21, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9413z21 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ MayaForegroundService S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9413z21(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9413z21) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C9413z21(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C2544Yl2 c2544Yl2 = MayaForegroundService.h6;
        EnumC5004ia1 enumC5004ia1 = EnumC5004ia1.P;
        c2544Yl2.getClass();
        c2544Yl2.j(null, enumC5004ia1);
        boolean z = this.S.o2;
        UG2 ug2 = UG2.a;
        if (z) {
            return ug2;
        }
        C3937eb1 c3937eb1 = this.S.P;
        if (c3937eb1 != null) {
            List list = C3937eb1.y1;
            c3937eb1.F0(false);
        }
        MayaForegroundService mayaForegroundService = this.S;
        mayaForegroundService.P = null;
        MayaForegroundService.G3(mayaForegroundService, true, false, 2);
        return ug2;
    }
}
