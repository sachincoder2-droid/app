package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class EG1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C5730lH1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EG1(C5730lH1 c5730lH1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c5730lH1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((EG1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        EG1 eg1 = new EG1(this.U, interfaceC4174fU);
        eg1.T = obj;
        return eg1;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:54:0x00db A[RETURN] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        String str;
        C2782aG1 c2782aG1;
        XU xu = XU.O;
        int i = this.S;
        UG2 ug2 = UG2.a;
        C5730lH1 c5730lH1 = this.U;
        try {
            if (i != 0) {
                if (i == 1) {
                    Gg3.i(obj);
                } else if (i == 2) {
                    str = (String) this.T;
                    Gg3.i(obj);
                    if (((SF1) obj) instanceof QF1) {
                        try {
                            c5730lH1.a.getApplicationContext().getSharedPreferences("maya_play", 0).edit().putBoolean("name_offered", true).apply();
                        } catch (Throwable unused) {
                        }
                        c2782aG1 = new C2782aG1(c5730lH1, str, 7);
                        this.T = null;
                        this.S = 3;
                        if (c5730lH1.y(c2782aG1, this) == xu) {
                            return xu;
                        }
                    }
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
                return ug2;
            }
            Gg3.i(obj);
            S72 s72D = S72.g.d(c5730lH1.a);
            this.S = 1;
            obj = AbstractC7301r83.d(s72D.f, this);
            if (obj == xu) {
                return xu;
            }
            nu1 = ((C4205fb1) obj).h;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = "";
        }
        String str2 = (String) nu1;
        boolean zA = AbstractC6822pM1.a("ownerMode");
        String string = str2 != null ? AbstractC5868ln2.s0(str2).toString() : null;
        String str3 = string != null ? string : "";
        if (str3.length() == 0) {
            str = null;
        } else {
            AbstractC5016ic3 abstractC5016ic3A = AbstractC5550kc3.a(str3, zA);
            OH1 oh1 = abstractC5016ic3A instanceof OH1 ? (OH1) abstractC5016ic3A : null;
            str = oh1 != null ? oh1.a : null;
        }
        if (str == null) {
            return ug2;
        }
        BY0 by0 = new BY0(str, 19);
        this.T = str;
        this.S = 2;
        obj = C5730lH1.i(this.U, 0L, by0, this, 3);
        if (obj == xu) {
            return xu;
        }
        if (((SF1) obj) instanceof QF1) {
            c5730lH1.a.getApplicationContext().getSharedPreferences("maya_play", 0).edit().putBoolean("name_offered", true).apply();
            c2782aG1 = new C2782aG1(c5730lH1, str, 7);
            this.T = null;
            this.S = 3;
            if (c5730lH1.y(c2782aG1, this) == xu) {
                return xu;
            }
        }
        return ug2;
    }
}
