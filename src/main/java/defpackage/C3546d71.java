package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: d71, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3546d71 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ MayaForegroundService T;
    public final /* synthetic */ long U;
    public final /* synthetic */ String V;
    public final /* synthetic */ String W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3546d71(MayaForegroundService mayaForegroundService, long j, String str, String str2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = mayaForegroundService;
        this.U = j;
        this.V = str;
        this.W = str2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3546d71) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3546d71(this.T, this.U, this.V, this.W, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            String string = AbstractC5868ln2.s0(this.V).toString();
            String string2 = AbstractC5868ln2.s0(this.W).toString();
            this.S = 1;
            if (MayaForegroundService.r1(this.T, this.U, string, string2, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return UG2.a;
    }
}
