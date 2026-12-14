package defpackage;

/* JADX INFO: renamed from: aE2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2775aE2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public InterfaceC8620w42 S;
    public C5183jE2 T;
    public Object U;
    public String V;
    public String W;
    public int X;
    public final /* synthetic */ InterfaceC8620w42 Y;
    public final /* synthetic */ C5183jE2 Z;
    public final /* synthetic */ XD2 a0;
    public final /* synthetic */ String b0;
    public final /* synthetic */ String c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2775aE2(C9424z42 c9424z42, C5183jE2 c5183jE2, XD2 xd2, String str, String str2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.Y = c9424z42;
        this.Z = c5183jE2;
        this.a0 = xd2;
        this.b0 = str;
        this.c0 = str2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2775aE2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2775aE2((C9424z42) this.Y, this.Z, this.a0, this.b0, this.c0, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x007e A[Catch: all -> 0x0019, TRY_LEAVE, TryCatch #0 {all -> 0x0019, blocks: (B:7:0x0015, B:22:0x007a, B:24:0x007e), top: B:32:0x0015 }] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        XD2 xd2;
        String str;
        C5183jE2 c5183jE2;
        String str2;
        InterfaceC8620w42 interfaceC8620w42;
        InterfaceC8620w42 interfaceC8620w43;
        Throwable th;
        String str3;
        C5183jE2 c5183jE3;
        C4893i9 c4893i9;
        XU xu = XU.O;
        int i = this.X;
        C4893i9 c4893i10 = null;
        try {
            if (i == 0) {
                Gg3.i(obj);
                InterfaceC8620w42 interfaceC8620w44 = this.Y;
                this.S = interfaceC8620w44;
                C5183jE2 c5183jE4 = this.Z;
                this.T = c5183jE4;
                xd2 = this.a0;
                this.U = xd2;
                String str4 = this.b0;
                this.V = str4;
                String str5 = this.c0;
                this.W = str5;
                this.X = 1;
                C9424z42 c9424z42 = (C9424z42) interfaceC8620w44;
                if (c9424z42.a(this) == xu) {
                    return xu;
                }
                str = str4;
                c5183jE2 = c5183jE4;
                str2 = str5;
                interfaceC8620w42 = c9424z42;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str3 = (String) this.U;
                    c5183jE3 = this.T;
                    interfaceC8620w43 = this.S;
                    try {
                        Gg3.i(obj);
                        interfaceC8620w43 = interfaceC8620w43;
                        c4893i9 = (C4893i9) obj;
                        if (c4893i9 != null) {
                            c5183jE3.d.b(str3, c4893i9);
                            c4893i10 = c4893i9;
                        }
                        ((C9424z42) interfaceC8620w43).c();
                        return c4893i10;
                    } catch (Throwable th2) {
                        th = th2;
                        ((C9424z42) interfaceC8620w43).c();
                        throw th;
                    }
                }
                str2 = this.W;
                str = this.V;
                xd2 = (XD2) this.U;
                c5183jE2 = this.T;
                InterfaceC8620w42 interfaceC8620w45 = this.S;
                Gg3.i(obj);
                interfaceC8620w42 = interfaceC8620w45;
            }
            ZD2 zd2 = new ZD2(c5183jE2, xd2, str, null);
            this.S = interfaceC8620w42;
            this.T = c5183jE2;
            this.U = str2;
            this.V = null;
            this.W = null;
            this.X = 2;
            Object objQ = AbstractC6885pb3.q(150000L, zd2, this);
            if (objQ == xu) {
                return xu;
            }
            str3 = str2;
            c5183jE3 = c5183jE2;
            interfaceC8620w43 = interfaceC8620w42;
            obj = objQ;
            c4893i9 = (C4893i9) obj;
            if (c4893i9 != null) {
                c5183jE3.d.b(str3, c4893i9);
                c4893i10 = c4893i9;
            }
            ((C9424z42) interfaceC8620w43).c();
            return c4893i10;
        } catch (Throwable th3) {
            interfaceC8620w43 = interfaceC8620w42;
            th = th3;
            ((C9424z42) interfaceC8620w43).c();
            throw th;
        }
    }
}
