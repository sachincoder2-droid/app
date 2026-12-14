package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: loaded from: classes.dex */
public final class R81 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ MayaForegroundService S;
    public final /* synthetic */ long T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public R81(long j, InterfaceC4174fU interfaceC4174fU, MayaForegroundService mayaForegroundService) {
        super(2, interfaceC4174fU);
        this.S = mayaForegroundService;
        this.T = j;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((R81) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new R81(this.T, interfaceC4174fU, this.S);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        long j = this.S.H4;
        long j2 = this.T;
        UG2 ug2 = UG2.a;
        if (j == j2 && !this.S.e0) {
            this.S.f0 = false;
            C7176qg1.a.c();
            this.S.g2();
        }
        return ug2;
    }
}
