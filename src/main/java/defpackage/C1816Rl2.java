package defpackage;

/* JADX INFO: renamed from: Rl2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1816Rl2 extends AbstractC2352Wp2 implements InterfaceC0659Gi0 {
    public int S;
    public /* synthetic */ InterfaceC9576ze0 T;
    public /* synthetic */ int U;
    public final /* synthetic */ C2024Tl2 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1816Rl2(C2024Tl2 c2024Tl2, InterfaceC4174fU interfaceC4174fU) {
        super(3, interfaceC4174fU);
        this.V = c2024Tl2;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj2).intValue();
        C1816Rl2 c1816Rl2 = new C1816Rl2(this.V, (InterfaceC4174fU) obj3);
        c1816Rl2.T = (InterfaceC9576ze0) obj;
        c1816Rl2.U = iIntValue;
        return c1816Rl2.u(UG2.a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x005f  */
    /* JADX WARN: Code duplicated, block: B:28:0x006b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x0078 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x0086 A[RETURN] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        InterfaceC9576ze0 interfaceC9576ze0;
        EnumC4469ga2 enumC4469ga2;
        long j;
        EnumC4469ga2 enumC4469ga3;
        XU xu = XU.O;
        int i = this.S;
        C2024Tl2 c2024Tl2 = this.V;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    interfaceC9576ze0 = this.T;
                    Gg3.i(obj);
                    if (c2024Tl2.P > 0) {
                        enumC4469ga2 = EnumC4469ga2.P;
                        this.T = interfaceC9576ze0;
                        this.S = 3;
                        if (interfaceC9576ze0.p(enumC4469ga2, this) == xu) {
                            return xu;
                        }
                        j = c2024Tl2.P;
                        this.T = interfaceC9576ze0;
                        this.S = 4;
                        if (R03.b(j, this) == xu) {
                            return xu;
                        }
                    }
                } else if (i == 3) {
                    interfaceC9576ze0 = this.T;
                    Gg3.i(obj);
                    j = c2024Tl2.P;
                    this.T = interfaceC9576ze0;
                    this.S = 4;
                    if (R03.b(j, this) == xu) {
                        return xu;
                    }
                } else if (i == 4) {
                    interfaceC9576ze0 = this.T;
                    Gg3.i(obj);
                } else if (i != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                enumC4469ga3 = EnumC4469ga2.Q;
                this.T = null;
                this.S = 5;
                if (interfaceC9576ze0.p(enumC4469ga3, this) == xu) {
                    return xu;
                }
            }
            Gg3.i(obj);
        } else {
            Gg3.i(obj);
            interfaceC9576ze0 = this.T;
            if (this.U > 0) {
                EnumC4469ga2 enumC4469ga4 = EnumC4469ga2.O;
                this.S = 1;
                if (interfaceC9576ze0.p(enumC4469ga4, this) == xu) {
                    return xu;
                }
            } else {
                long j2 = c2024Tl2.O;
                this.T = interfaceC9576ze0;
                this.S = 2;
                if (R03.b(j2, this) == xu) {
                    return xu;
                }
                if (c2024Tl2.P > 0) {
                    enumC4469ga2 = EnumC4469ga2.P;
                    this.T = interfaceC9576ze0;
                    this.S = 3;
                    if (interfaceC9576ze0.p(enumC4469ga2, this) == xu) {
                        return xu;
                    }
                    j = c2024Tl2.P;
                    this.T = interfaceC9576ze0;
                    this.S = 4;
                    if (R03.b(j, this) == xu) {
                        return xu;
                    }
                }
                enumC4469ga3 = EnumC4469ga2.Q;
                this.T = null;
                this.S = 5;
                if (interfaceC9576ze0.p(enumC4469ga3, this) == xu) {
                    return xu;
                }
            }
        }
        return UG2.a;
    }
}
