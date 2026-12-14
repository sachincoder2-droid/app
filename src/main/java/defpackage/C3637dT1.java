package defpackage;

/* JADX INFO: renamed from: dT1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3637dT1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C5766lQ1 S;
    public C5766lQ1 T;
    public int U;
    public final /* synthetic */ C6825pN0 V;
    public final /* synthetic */ EnumC3344cN0 W;
    public final /* synthetic */ WU X;
    public final /* synthetic */ InterfaceC0555Fi0 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3637dT1(C6825pN0 c6825pN0, EnumC3344cN0 enumC3344cN0, WU wu, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = c6825pN0;
        this.W = enumC3344cN0;
        this.X = wu;
        this.Y = interfaceC0555Fi0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3637dT1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3637dT1(this.V, this.W, this.X, this.Y, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x009f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:48:0x00be  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c7  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        C5766lQ1 c5766lQ1;
        C5766lQ1 c5766lQ2;
        EnumC3077bN0 enumC3077bN0;
        EnumC3077bN0 enumC3077bN1;
        EnumC3077bN0 enumC3077bN2;
        SD0 sd0;
        InterfaceC5485kN0 interfaceC5485kN0;
        SD0 sd1;
        InterfaceC5485kN0 interfaceC5485kN1;
        XU xu = XU.O;
        int i = this.U;
        UG2 ug2 = UG2.a;
        C6825pN0 c6825pN0 = this.V;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c5766lQ2 = this.T;
            c5766lQ1 = this.S;
            try {
                Gg3.i(obj);
                sd1 = (SD0) c5766lQ1.O;
                if (sd1 != null) {
                    sd1.g(null);
                }
                interfaceC5485kN1 = (InterfaceC5485kN0) c5766lQ2.O;
                if (interfaceC5485kN1 != null) {
                    c6825pN0.f(interfaceC5485kN1);
                }
                return ug2;
            } catch (Throwable th) {
                th = th;
                sd0 = (SD0) c5766lQ1.O;
                if (sd0 != null) {
                    sd0.g(null);
                }
                interfaceC5485kN0 = (InterfaceC5485kN0) c5766lQ2.O;
                if (interfaceC5485kN0 != null) {
                    c6825pN0.f(interfaceC5485kN0);
                }
                throw th;
            }
        }
        Gg3.i(obj);
        if (c6825pN0.d == EnumC3344cN0.O) {
            return ug2;
        }
        C5766lQ1 c5766lQ3 = new C5766lQ1();
        C5766lQ1 c5766lQ4 = new C5766lQ1();
        try {
            EnumC3344cN0 enumC3344cN0 = this.W;
            WU wu = this.X;
            InterfaceC0555Fi0 interfaceC0555Fi0 = this.Y;
            this.S = c5766lQ3;
            this.T = c5766lQ4;
            this.U = 1;
            C2181Uz c2181Uz = new C2181Uz(1, AbstractC3162bg3.d(this));
            c2181Uz.w();
            EnumC3077bN0.Companion.getClass();
            int iOrdinal = enumC3344cN0.ordinal();
            if (iOrdinal == 2) {
                enumC3077bN0 = EnumC3077bN0.ON_CREATE;
            } else if (iOrdinal != 3) {
                enumC3077bN0 = iOrdinal != 4 ? null : EnumC3077bN0.ON_RESUME;
            } else {
                enumC3077bN0 = EnumC3077bN0.ON_START;
            }
            int iOrdinal2 = enumC3344cN0.ordinal();
            if (iOrdinal2 == 2) {
                enumC3077bN1 = EnumC3077bN0.ON_DESTROY;
            } else {
                if (iOrdinal2 != 3) {
                    if (iOrdinal2 != 4) {
                        enumC3077bN2 = null;
                    } else {
                        enumC3077bN1 = EnumC3077bN0.ON_PAUSE;
                    }
                    C3369cT1 c3369cT1 = new C3369cT1(enumC3077bN0, c5766lQ3, wu, enumC3077bN2, c2181Uz, AbstractC9162y53.a(), interfaceC0555Fi0);
                    c5766lQ4.O = c3369cT1;
                    c6825pN0.a(c3369cT1);
                    if (c2181Uz.u() == xu) {
                        return xu;
                    }
                    c5766lQ1 = c5766lQ3;
                    c5766lQ2 = c5766lQ4;
                    sd1 = (SD0) c5766lQ1.O;
                    if (sd1 != null) {
                        sd1.g(null);
                    }
                    interfaceC5485kN1 = (InterfaceC5485kN0) c5766lQ2.O;
                    if (interfaceC5485kN1 != null) {
                        c6825pN0.f(interfaceC5485kN1);
                    }
                    return ug2;
                }
                enumC3077bN1 = EnumC3077bN0.ON_STOP;
            }
            enumC3077bN2 = enumC3077bN1;
            C3369cT1 c3369cT2 = new C3369cT1(enumC3077bN0, c5766lQ3, wu, enumC3077bN2, c2181Uz, AbstractC9162y53.a(), interfaceC0555Fi0);
            c5766lQ4.O = c3369cT2;
            c6825pN0.a(c3369cT2);
            if (c2181Uz.u() == xu) {
                return xu;
            }
            c5766lQ1 = c5766lQ3;
            c5766lQ2 = c5766lQ4;
            sd1 = (SD0) c5766lQ1.O;
            if (sd1 != null) {
                sd1.g(null);
            }
            interfaceC5485kN1 = (InterfaceC5485kN0) c5766lQ2.O;
            if (interfaceC5485kN1 != null) {
                c6825pN0.f(interfaceC5485kN1);
            }
            return ug2;
        } catch (Throwable th2) {
            th = th2;
            c5766lQ1 = c5766lQ3;
            c5766lQ2 = c5766lQ4;
            sd0 = (SD0) c5766lQ1.O;
            if (sd0 != null) {
                sd0.g(null);
            }
            interfaceC5485kN0 = (InterfaceC5485kN0) c5766lQ2.O;
            if (interfaceC5485kN0 != null) {
                c6825pN0.f(interfaceC5485kN0);
            }
            throw th;
        }
    }
}
