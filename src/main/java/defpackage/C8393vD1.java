package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: vD1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8393vD1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ C8322uy1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8393vD1(InterfaceC4174fU interfaceC4174fU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, C8322uy1 c8322uy1, Context context, String str, String str2) {
        super(2, interfaceC4174fU);
        this.S = context;
        this.T = str;
        this.U = str2;
        this.V = interfaceC6123mk1;
        this.W = interfaceC6123mk2;
        this.X = interfaceC6123mk3;
        this.Y = c8322uy1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C8393vD1 c8393vD1 = (C8393vD1) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c8393vD1.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8393vD1(interfaceC4174fU, this.V, this.W, this.X, this.Y, this.S, this.T, this.U);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C9561zb0 c9561zb0 = C9561zb0.a;
        Context context = this.S;
        C9561zb0.e(context);
        String str = this.T;
        C1404Nm2 c1404Nm2A = C9561zb0.a(str);
        String str2 = c1404Nm2A != null ? c1404Nm2A.b : null;
        if (str2 == null) {
            str2 = "";
        }
        this.V.setValue(str2);
        int iD = 0;
        C8322uy1 c8322uy1 = this.Y;
        InterfaceC6123mk1 interfaceC6123mk1 = this.W;
        InterfaceC6123mk1 interfaceC6123mk2 = this.X;
        String str3 = this.U;
        if (str3 != null) {
            interfaceC6123mk2.setValue(((Boolean) interfaceC6123mk1.getValue()).booleanValue() ? AbstractC1998Tf0.b(context, str3) : Q50.O);
            c8322uy1.i(0);
        } else {
            interfaceC6123mk2.setValue(AbstractC2983b13.e(context, str));
            if (((Boolean) interfaceC6123mk1.getValue()).booleanValue()) {
                C5582kj0 c5582kj0 = C5582kj0.a;
                iD = C5582kj0.d(context);
            }
            c8322uy1.i(iD);
        }
        return UG2.a;
    }
}
