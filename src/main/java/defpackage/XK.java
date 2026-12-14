package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class XK extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ ML S;
    public final /* synthetic */ C3064bK T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XK(ML ml, C3064bK c3064bK, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = ml;
        this.T = c3064bK;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((XK) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new XK(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C4410gM c4410gM = this.S.e;
        C3064bK c3064bK = this.T;
        boolean zH = AbstractC3946ed0.h(c4410gM.d(c3064bK.a));
        String str = c3064bK.b;
        return zH ? AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", str, "' delete kar diya."), true) : AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", str, "' delete nahi ho paaya."), false);
    }
}
