package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class C02 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public InterfaceC8620w42 S;
    public J02 T;
    public String U;
    public int V;
    public final /* synthetic */ InterfaceC8620w42 W;
    public final /* synthetic */ J02 X;
    public final /* synthetic */ String Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C02(C9424z42 c9424z42, J02 j02, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.W = c9424z42;
        this.X = j02;
        this.Y = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C02) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C02((C9424z42) this.W, this.X, this.Y, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        J02 j02;
        String str;
        InterfaceC8620w42 interfaceC8620w42;
        InterfaceC8620w42 interfaceC8620w43;
        Throwable th;
        XU xu = XU.O;
        int i = this.V;
        try {
            if (i == 0) {
                Gg3.i(obj);
                InterfaceC8620w42 interfaceC8620w44 = this.W;
                this.S = interfaceC8620w44;
                J02 j03 = this.X;
                this.T = j03;
                String str2 = this.Y;
                this.U = str2;
                this.V = 1;
                C9424z42 c9424z42 = (C9424z42) interfaceC8620w44;
                if (c9424z42.a(this) == xu) {
                    return xu;
                }
                j02 = j03;
                str = str2;
                interfaceC8620w42 = c9424z42;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC8620w43 = this.S;
                    try {
                        Gg3.i(obj);
                        interfaceC8620w43 = interfaceC8620w43;
                        C0223Cd0 c0223Cd0 = (C0223Cd0) obj;
                        ((C9424z42) interfaceC8620w43).c();
                        return c0223Cd0;
                    } catch (Throwable th2) {
                        th = th2;
                        ((C9424z42) interfaceC8620w43).c();
                        throw th;
                    }
                }
                str = this.U;
                j02 = this.T;
                InterfaceC8620w42 interfaceC8620w45 = this.S;
                Gg3.i(obj);
                interfaceC8620w42 = interfaceC8620w45;
            }
            B02 b02 = new B02(j02, str, null);
            this.S = interfaceC8620w42;
            this.T = null;
            this.U = null;
            this.V = 2;
            Object objQ = AbstractC6885pb3.q(120000L, b02, this);
            if (objQ == xu) {
                return xu;
            }
            interfaceC8620w43 = interfaceC8620w42;
            obj = objQ;
            C0223Cd0 c0223Cd1 = (C0223Cd0) obj;
            ((C9424z42) interfaceC8620w43).c();
            return c0223Cd1;
        } catch (Throwable th3) {
            interfaceC8620w43 = interfaceC8620w42;
            th = th3;
            ((C9424z42) interfaceC8620w43).c();
            throw th;
        }
    }
}
