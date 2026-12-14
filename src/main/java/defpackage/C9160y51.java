package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: y51, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9160y51 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ MayaForegroundService T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9160y51(MayaForegroundService mayaForegroundService, String str, String str2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = mayaForegroundService;
        this.U = str;
        this.V = str2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9160y51) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C9160y51(this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C8892x51 c8892x51 = new C8892x51(null, this.T, this.V);
            this.S = 1;
            obj = AbstractC5030if3.h(executorC8203uX, c8892x51, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        byte[] bArr = (byte[]) obj;
        UG2 ug2 = UG2.a;
        if (bArr == null) {
            MayaForegroundService mayaForegroundService = this.T;
            C3307cE c3307cE = new C3307cE("[error] Ye photo padh nahi paayi — koi aur try karo", true, false);
            GD0 gd0 = MayaForegroundService.T5;
            mayaForegroundService.X2(c3307cE);
            return ug2;
        }
        EnumC5004ia1 enumC5004ia1 = (EnumC5004ia1) MayaForegroundService.h6.getValue();
        if (enumC5004ia1 == EnumC5004ia1.Q || enumC5004ia1 == EnumC5004ia1.R) {
            C3937eb1 c3937eb1 = this.T.P;
            if (c3937eb1 != null) {
                String str = this.U;
                GM2 gm2 = c3937eb1.X;
                (gm2 != null ? gm2 : null).m(str, bArr);
            }
        } else {
            this.T.r3 = bArr;
            this.T.s3 = this.U;
            this.T.o2 = false;
            MayaForegroundService.G3(this.T, false, false, 3);
        }
        return ug2;
    }
}
