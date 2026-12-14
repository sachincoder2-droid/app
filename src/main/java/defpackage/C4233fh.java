package defpackage;

import android.content.Context;
import java.util.List;

/* JADX INFO: renamed from: fh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4233fh extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ InterfaceC2142Up0 V;
    public final /* synthetic */ InterfaceC0035Ai0 W;
    public final /* synthetic */ PN1 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;
    public final /* synthetic */ InterfaceC6123mk1 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4233fh(Context context, InterfaceC2142Up0 interfaceC2142Up0, InterfaceC0035Ai0 interfaceC0035Ai0, PN1 pn1, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = context;
        this.V = interfaceC2142Up0;
        this.W = interfaceC0035Ai0;
        this.X = pn1;
        this.Y = interfaceC6123mk1;
        this.Z = interfaceC6123mk2;
        this.a0 = interfaceC6123mk3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4233fh) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C4233fh c4233fh = new C4233fh(this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, interfaceC4174fU);
        c4233fh.T = obj;
        return c4233fh;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        SD0 sd0;
        XU xu = XU.O;
        int i = this.S;
        InterfaceC6123mk1 interfaceC6123mk1 = this.Z;
        InterfaceC6123mk1 interfaceC6123mk2 = this.Y;
        if (i == 0) {
            Gg3.i(obj);
            C2020Tk2 c2020Tk2F = AbstractC5030if3.f((WU) this.T, null, 0, new C3965eh(interfaceC6123mk2, null), 3);
            C7319rD c7319rD = (C7319rD) interfaceC6123mk1.getValue();
            this.T = c2020Tk2F;
            this.S = 1;
            Object objH = AbstractC5030if3.h(AbstractC5651l00.b, new DM2(this.U, c7319rD, null), this);
            if (objH == xu) {
                return xu;
            }
            sd0 = c2020Tk2F;
            obj = objH;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sd0 = (SD0) this.T;
            Gg3.i(obj);
        }
        EnumC7906tP2 enumC7906tP2 = (EnumC7906tP2) obj;
        sd0.g(null);
        interfaceC6123mk2.setValue(0);
        if (enumC7906tP2 == EnumC7906tP2.O) {
            ((C3046bF1) this.V).a(0);
            this.W.a();
        } else {
            this.a0.setValue(enumC7906tP2);
            List list = AbstractC7587sD.a;
            interfaceC6123mk1.setValue(AbstractC7587sD.d(this.X, (C7319rD) interfaceC6123mk1.getValue()));
        }
        return UG2.a;
    }
}
