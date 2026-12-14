package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: e71, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3813e71 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ MayaForegroundService T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3813e71(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3813e71) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3813e71(this.T, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002a  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C3937eb1 c3937eb1;
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            this.S = 1;
            if (R03.b(1200L, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        GD0 gd0 = MayaForegroundService.T5;
        byte[] bArr = MayaForegroundService.I7;
        if (bArr == null) {
            bArr = null;
        } else {
            MayaForegroundService.I7 = null;
            if (System.currentTimeMillis() - MayaForegroundService.J7 >= 15000) {
                bArr = null;
            }
        }
        if (bArr != null && (c3937eb1 = this.T.P) != null) {
            GM2 gm2 = c3937eb1.X;
            (gm2 != null ? gm2 : null).m("[Assist screenshot: Boss ki abhi ki screen — context ke liye]", bArr);
        }
        return UG2.a;
    }
}
