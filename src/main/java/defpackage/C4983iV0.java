package defpackage;

/* JADX INFO: renamed from: iV0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4983iV0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public InterfaceC8620w42 S;
    public String T;
    public int U;
    public final /* synthetic */ InterfaceC8620w42 V;
    public final /* synthetic */ String W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4983iV0(C9424z42 c9424z42, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = c9424z42;
        this.W = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4983iV0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4983iV0((C9424z42) this.V, this.W, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0059 A[Catch: all -> 0x0014, TryCatch #0 {all -> 0x0014, blocks: (B:7:0x0010, B:21:0x0055, B:23:0x0059, B:25:0x005f), top: B:32:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x005e  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        String str;
        InterfaceC8620w42 interfaceC8620w42;
        InterfaceC8620w42 interfaceC8620w43;
        Throwable th;
        String str2;
        Integer num;
        int iIntValue;
        XU xu = XU.O;
        int i = this.U;
        try {
            if (i == 0) {
                Gg3.i(obj);
                InterfaceC8620w42 interfaceC8620w44 = this.V;
                this.S = interfaceC8620w44;
                str = this.W;
                this.T = str;
                this.U = 1;
                C9424z42 c9424z42 = (C9424z42) interfaceC8620w44;
                Object objA = c9424z42.a(this);
                interfaceC8620w42 = c9424z42;
                if (objA == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str2 = this.T;
                    interfaceC8620w43 = this.S;
                    try {
                        Gg3.i(obj);
                        interfaceC8620w43 = interfaceC8620w43;
                        num = (Integer) obj;
                        if (num != null) {
                            iIntValue = num.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        ON0 on0 = new ON0(str2, iIntValue);
                        ((C9424z42) interfaceC8620w43).c();
                        return on0;
                    } catch (Throwable th2) {
                        th = th2;
                        ((C9424z42) interfaceC8620w43).c();
                        throw th;
                    }
                }
                str = this.T;
                InterfaceC8620w42 interfaceC8620w45 = this.S;
                Gg3.i(obj);
                interfaceC8620w42 = interfaceC8620w45;
            }
            C4715hV0 c4715hV0 = new C4715hV0(str, null);
            this.S = interfaceC8620w42;
            this.T = str;
            this.U = 2;
            Object objQ = AbstractC6885pb3.q(12000L, c4715hV0, this);
            if (objQ == xu) {
                return xu;
            }
            str2 = str;
            interfaceC8620w43 = interfaceC8620w42;
            obj = objQ;
            num = (Integer) obj;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            ON0 on1 = new ON0(str2, iIntValue);
            ((C9424z42) interfaceC8620w43).c();
            return on1;
        } catch (Throwable th3) {
            interfaceC8620w43 = interfaceC8620w42;
            th = th3;
            ((C9424z42) interfaceC8620w43).c();
            throw th;
        }
    }
}
