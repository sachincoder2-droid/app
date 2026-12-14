package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class OX0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C8322uy1 S;
    public int T;
    public final /* synthetic */ C5730lH1 U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ String W;
    public final /* synthetic */ Context X;
    public final /* synthetic */ C8322uy1 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OX0(C5730lH1 c5730lH1, boolean z, String str, Context context, C8322uy1 c8322uy1, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c5730lH1;
        this.V = z;
        this.W = str;
        this.X = context;
        this.Y = c8322uy1;
        this.Z = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((OX0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new OX0(this.U, this.V, this.W, this.X, this.Y, this.Z, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0077  */
    /* JADX WARN: Code duplicated, block: B:28:0x007c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0091 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x0092 A[RETURN] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C8322uy1 c8322uy1;
        int iH;
        XU xu = XU.O;
        int i = this.T;
        UG2 ug2 = UG2.a;
        String str = this.W;
        C8322uy1 c8322uy2 = this.Y;
        C5730lH1 c5730lH1 = this.U;
        if (i != 0) {
            if (i == 1) {
                c8322uy1 = this.S;
                Gg3.i(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            return ug2;
        }
        Gg3.i(obj);
        c5730lH1.v();
        ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
        MX0 mx0 = new MX0(null, this.X, str);
        this.S = c8322uy2;
        this.T = 1;
        obj = AbstractC5030if3.h(executorC8203uX, mx0, this);
        if (obj == xu) {
            return xu;
        }
        c8322uy1 = c8322uy2;
        int iIntValue = ((Number) obj).intValue();
        EQ eq = AbstractC4191fY0.a;
        c8322uy1.i(iIntValue);
        FW1 fw1 = (FW1) c5730lH1.i.O.getValue();
        if (fw1 != null) {
            XI1 xi1 = ((C5998mH1) c5730lH1.e.O.getValue()).a;
            String str2 = xi1 != null ? xi1.a : null;
            if (str2 == null) {
                str2 = "";
            }
            if (!fw1.f(str2)) {
                if (this.V) {
                    this.Z.setValue(Boolean.TRUE);
                    iH = c8322uy2.h();
                    this.S = null;
                    this.T = 2;
                    if (c5730lH1.q(iH, this, str) == xu) {
                        return xu;
                    }
                    return ug2;
                }
            }
        } else if (this.V) {
            this.Z.setValue(Boolean.TRUE);
            iH = c8322uy2.h();
            this.S = null;
            this.T = 2;
            if (c5730lH1.q(iH, this, str) == xu) {
                return xu;
            }
            return ug2;
        }
        return ug2;
    }
}
