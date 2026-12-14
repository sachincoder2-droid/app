package defpackage;

import java.util.List;

/* JADX INFO: renamed from: mB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5972mB extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public String S;
    public int T;
    public final /* synthetic */ C7147qa2 U;
    public final /* synthetic */ String V;
    public final /* synthetic */ String W;
    public final /* synthetic */ String X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;
    public final /* synthetic */ InterfaceC6123mk1 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5972mB(C7147qa2 c7147qa2, String str, String str2, String str3, String str4, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c7147qa2;
        this.V = str;
        this.W = str2;
        this.X = str3;
        this.Y = str4;
        this.Z = interfaceC6123mk1;
        this.a0 = interfaceC6123mk2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5972mB) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5972mB(this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        String strK;
        XU xu = XU.O;
        int i = this.T;
        UG2 ug2 = UG2.a;
        InterfaceC6123mk1 interfaceC6123mk1 = this.a0;
        if (i != 0) {
            if (i == 1) {
                strK = this.S;
                Gg3.i(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            interfaceC6123mk1.setValue(null);
            return ug2;
        }
        Gg3.i(obj);
        C7147qa2 c7147qa2 = this.U;
        if (c7147qa2 == null) {
            return ug2;
        }
        InterfaceC6123mk1 interfaceC6123mk2 = this.Z;
        long jLongValue = ((Number) interfaceC6123mk2.getValue()).longValue();
        long j = c7147qa2.a;
        if (j == jLongValue) {
            return ug2;
        }
        interfaceC6123mk2.setValue(Long.valueOf(j));
        C7414ra2 c7414ra2 = c7147qa2.h;
        if (c7414ra2.f) {
            strK = this.V;
        } else {
            int i2 = c7414ra2.h;
            if (i2 == 3) {
                strK = this.W;
            } else if (i2 == 2) {
                strK = this.X;
            } else {
                List list = c7414ra2.c;
                if (!list.isEmpty()) {
                    int size = list.size();
                    String str = this.Y;
                    strK = size > 1 ? AbstractC6494o8.k(str, list.size(), " x") : str;
                } else {
                    strK = null;
                }
            }
        }
        if (strK == null) {
            return ug2;
        }
        long jA = c7147qa2.a() + ((long) 120);
        this.S = strK;
        this.T = 1;
        if (R03.b(jA, this) == xu) {
            return xu;
        }
        interfaceC6123mk1.setValue(strK);
        this.S = null;
        this.T = 2;
        if (R03.b(1400L, this) == xu) {
            return xu;
        }
        interfaceC6123mk1.setValue(null);
        return ug2;
    }
}
