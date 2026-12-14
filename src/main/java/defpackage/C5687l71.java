package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: l71, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5687l71 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ MayaForegroundService T;
    public final /* synthetic */ byte[] U;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5687l71(MayaForegroundService mayaForegroundService, byte[] bArr, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = mayaForegroundService;
        this.U = bArr;
        this.V = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5687l71) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5687l71(this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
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
        C3937eb1 c3937eb1 = this.T.P;
        if (c3937eb1 != null) {
            GM2 gm2 = c3937eb1.X;
            if (gm2 == null) {
                gm2 = null;
            }
            gm2.m(this.V, this.U);
        }
        return UG2.a;
    }
}
