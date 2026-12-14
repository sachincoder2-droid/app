package defpackage;

/* JADX INFO: renamed from: z82, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9444z82 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ S72 T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;
    public final /* synthetic */ InterfaceC6123mk1 a0;
    public final /* synthetic */ InterfaceC6123mk1 b0;
    public final /* synthetic */ InterfaceC6123mk1 c0;
    public final /* synthetic */ InterfaceC6123mk1 d0;
    public final /* synthetic */ InterfaceC6123mk1 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9444z82(S72 s72, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, InterfaceC6123mk1 interfaceC6123mk7, InterfaceC6123mk1 interfaceC6123mk8, InterfaceC6123mk1 interfaceC6123mk9, InterfaceC6123mk1 interfaceC6123mk10, InterfaceC6123mk1 interfaceC6123mk11, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = s72;
        this.U = interfaceC6123mk1;
        this.V = interfaceC6123mk2;
        this.W = interfaceC6123mk3;
        this.X = interfaceC6123mk4;
        this.Y = interfaceC6123mk5;
        this.Z = interfaceC6123mk6;
        this.a0 = interfaceC6123mk7;
        this.b0 = interfaceC6123mk8;
        this.c0 = interfaceC6123mk9;
        this.d0 = interfaceC6123mk10;
        this.e0 = interfaceC6123mk11;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9444z82) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C9444z82(this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        S72 s72 = this.T;
        if (i == 0) {
            Gg3.i(obj);
            this.S = 1;
            obj = AbstractC7301r83.d(s72.f, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        C4205fb1 c4205fb1 = (C4205fb1) obj;
        this.U.setValue(c4205fb1.h);
        this.V.setValue(Boolean.valueOf(AbstractC6822pM1.a("ownerMode")));
        this.W.setValue(c4205fb1.i);
        this.X.setValue(c4205fb1.j);
        this.Y.setValue(c4205fb1.I);
        this.Z.setValue(c4205fb1.J);
        this.a0.setValue(s72.q());
        String strD = s72.D("gemini_api_key_hint");
        if (strD == null) {
            strD = "";
        }
        this.b0.setValue(strD);
        this.c0.setValue(c4205fb1.l);
        String strD2 = s72.D("youtube_api_key");
        this.d0.setValue(strD2 != null ? strD2 : "");
        this.e0.setValue(Boolean.TRUE);
        return UG2.a;
    }
}
