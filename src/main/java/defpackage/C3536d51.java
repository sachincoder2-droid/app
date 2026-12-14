package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: d51, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3536d51 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public MayaForegroundService S;
    public String T;
    public EnumC3441cj0 U;
    public int V;
    public final /* synthetic */ MayaForegroundService W;
    public final /* synthetic */ String X;
    public final /* synthetic */ EnumC3441cj0 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3536d51(MayaForegroundService mayaForegroundService, String str, EnumC3441cj0 enumC3441cj0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.W = mayaForegroundService;
        this.X = str;
        this.Y = enumC3441cj0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3536d51) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3536d51(this.W, this.X, this.Y, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        MayaForegroundService mayaForegroundService;
        String str;
        EnumC3441cj0 enumC3441cj0;
        String str2;
        C3937eb1 c3937eb1;
        XU xu = XU.O;
        int i = this.V;
        if (i == 0) {
            Gg3.i(obj);
            mayaForegroundService = this.W;
            if (mayaForegroundService.P != null) {
                this.S = mayaForegroundService;
                str = this.X;
                this.T = str;
                EnumC3441cj0 enumC3441cj1 = this.Y;
                this.U = enumC3441cj1;
                this.V = 1;
                if (mayaForegroundService.B1(6000L, this) == xu) {
                    return xu;
                }
                enumC3441cj0 = enumC3441cj1;
            }
            return UG2.a;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        enumC3441cj0 = this.U;
        str = this.T;
        mayaForegroundService = this.S;
        Gg3.i(obj);
        C5911ly1 c5911ly1 = new C5911ly1("name", str);
        int i2 = enumC3441cj0 == null ? -1 : AbstractC3268c51.a[enumC3441cj0.ordinal()];
        if (i2 == 1) {
            str2 = "battery 20% se kam";
        } else if (i2 != 2) {
            str2 = i2 != 3 ? "model ya chehra ready nahi" : "photos ki permission nahi";
        } else {
            str2 = "rok diya gaya";
        }
        C5911ly1[] c5911ly1Arr = {c5911ly1, new C5911ly1("reason", str2)};
        GD0 gd0 = MayaForegroundService.T5;
        mayaForegroundService.getClass();
        String strI2 = MayaForegroundService.I2("serviceGalleryStopped", c5911ly1Arr);
        if (strI2 != null && (c3937eb1 = mayaForegroundService.P) != null) {
            C3937eb1.z0(c3937eb1, strI2, false, false, 6);
        }
        return UG2.a;
    }
}
