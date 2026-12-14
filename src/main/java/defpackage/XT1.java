package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class XT1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public InterfaceC8620w42 S;
    public C4176fU1 T;
    public String U;
    public String V;
    public int W;
    public final /* synthetic */ InterfaceC8620w42 X;
    public final /* synthetic */ C4176fU1 Y;
    public final /* synthetic */ String Z;
    public final /* synthetic */ String a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XT1(C9424z42 c9424z42, C4176fU1 c4176fU1, String str, String str2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.X = c9424z42;
        this.Y = c4176fU1;
        this.Z = str;
        this.a0 = str2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((XT1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new XT1((C9424z42) this.X, this.Y, this.Z, this.a0, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0072 A[Catch: all -> 0x0017, TRY_LEAVE, TryCatch #0 {all -> 0x0017, blocks: (B:7:0x0013, B:22:0x006e, B:24:0x0072), top: B:32:0x0013 }] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        String str;
        C4176fU1 c4176fU1;
        String str2;
        InterfaceC8620w42 interfaceC8620w42;
        InterfaceC8620w42 interfaceC8620w43;
        Throwable th;
        String str3;
        C4176fU1 c4176fU2;
        C0223Cd0 c0223Cd0;
        XU xu = XU.O;
        int i = this.W;
        C0223Cd0 c0223Cd1 = null;
        try {
            if (i == 0) {
                Gg3.i(obj);
                InterfaceC8620w42 interfaceC8620w44 = this.X;
                this.S = interfaceC8620w44;
                C4176fU1 c4176fU3 = this.Y;
                this.T = c4176fU3;
                String str4 = this.Z;
                this.U = str4;
                String str5 = this.a0;
                this.V = str5;
                this.W = 1;
                C9424z42 c9424z42 = (C9424z42) interfaceC8620w44;
                if (c9424z42.a(this) == xu) {
                    return xu;
                }
                str = str4;
                c4176fU1 = c4176fU3;
                str2 = str5;
                interfaceC8620w42 = c9424z42;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str3 = this.U;
                    c4176fU2 = this.T;
                    interfaceC8620w43 = this.S;
                    try {
                        Gg3.i(obj);
                        interfaceC8620w43 = interfaceC8620w43;
                        c0223Cd0 = (C0223Cd0) obj;
                        if (c0223Cd0 != null) {
                            c4176fU2.d.a(str3, c0223Cd0);
                            c0223Cd1 = c0223Cd0;
                        }
                        ((C9424z42) interfaceC8620w43).c();
                        return c0223Cd1;
                    } catch (Throwable th2) {
                        th = th2;
                        ((C9424z42) interfaceC8620w43).c();
                        throw th;
                    }
                }
                str2 = this.V;
                str = this.U;
                c4176fU1 = this.T;
                InterfaceC8620w42 interfaceC8620w45 = this.S;
                Gg3.i(obj);
                interfaceC8620w42 = interfaceC8620w45;
            }
            WT1 wt1 = new WT1(c4176fU1, str, null);
            this.S = interfaceC8620w42;
            this.T = c4176fU1;
            this.U = str2;
            this.V = null;
            this.W = 2;
            Object objQ = AbstractC6885pb3.q(150000L, wt1, this);
            if (objQ == xu) {
                return xu;
            }
            str3 = str2;
            c4176fU2 = c4176fU1;
            interfaceC8620w43 = interfaceC8620w42;
            obj = objQ;
            c0223Cd0 = (C0223Cd0) obj;
            if (c0223Cd0 != null) {
                c4176fU2.d.a(str3, c0223Cd0);
                c0223Cd1 = c0223Cd0;
            }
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
