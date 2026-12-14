package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: o71, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6491o71 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ MayaForegroundService T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;
    public final /* synthetic */ String W;
    public final /* synthetic */ String X = "";

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6491o71(MayaForegroundService mayaForegroundService, String str, String str2, String str3, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = mayaForegroundService;
        this.U = str;
        this.V = str2;
        this.W = str3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6491o71) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6491o71(this.T, this.U, this.V, this.W, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C3937eb1 c3937eb1;
        XU xu = XU.O;
        int i = this.S;
        try {
            if (i == 0) {
                Gg3.i(obj);
                MayaForegroundService mayaForegroundService = this.T;
                String str = this.U;
                String str2 = this.V;
                String str3 = this.W;
                String str4 = this.X;
                this.S = 1;
                if (MayaForegroundService.A0(mayaForegroundService, str, str2, str3, str4, this) == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
        } catch (Exception e) {
            MayaForegroundService mayaForegroundService2 = this.T;
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            C5911ly1[] c5911ly1Arr = {new C5911ly1("error", message)};
            GD0 gd0 = MayaForegroundService.T5;
            mayaForegroundService2.getClass();
            String strI2 = MayaForegroundService.I2("serviceSocialFailed", c5911ly1Arr);
            if (strI2 != null && (c3937eb1 = this.T.P) != null) {
                C3937eb1.z0(c3937eb1, strI2, false, false, 6);
            }
        } finally {
            this.T.V1 = false;
        }
        return UG2.a;
    }
}
