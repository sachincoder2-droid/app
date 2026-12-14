package defpackage;

/* JADX INFO: renamed from: k7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5417k7 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ F6 T;
    public final /* synthetic */ H7 U;
    public final /* synthetic */ SD0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5417k7(F6 f6, H7 h7, SD0 sd0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = f6;
        this.U = h7;
        this.V = sd0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5417k7) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5417k7(this.T, this.U, this.V, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x007d  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        String string;
        String string2;
        Object b6;
        XU xu = XU.O;
        int i = this.S;
        if (i != 0 && i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Gg3.i(obj);
        while (true) {
            E6 e6 = this.T.a;
            H7 h7 = this.U;
            synchronized (e6) {
                if (e6.k != null) {
                    b6 = A6.c;
                } else {
                    C6 c6 = (C6) e6.b.peekFirst();
                    if (c6 != null) {
                        String str = c6.a;
                        LQ1 lq1 = AbstractC1226Lu0.a;
                        b6 = Boolean.valueOf(AbstractC1226Lu0.c(h7.L0(str))).booleanValue() ? new B6(c6.a) : A6.c;
                    } else {
                        C4368gB1 c4368gB1 = e6.a;
                        C5911ly1 c5911ly1F = c4368gB1.f();
                        if (c5911ly1F != null) {
                            string = AbstractC5868ln2.s0(((StringBuilder) c4368gB1.d).substring(0, ((Number) c5911ly1F.O).intValue())).toString();
                            if (string.length() == 0) {
                                string = null;
                            }
                        } else {
                            string = null;
                        }
                        if (string == null) {
                            b6 = e6.c ? A6.c : A6.b;
                        } else {
                            LQ1 lq2 = AbstractC1226Lu0.a;
                            if (Boolean.valueOf(AbstractC1226Lu0.c(h7.L0(string))).booleanValue()) {
                                C4368gB1 c4368gB2 = e6.a;
                                C5911ly1 c5911ly1F2 = c4368gB2.f();
                                if (c5911ly1F2 == null) {
                                    string2 = null;
                                } else {
                                    int iIntValue = ((Number) c5911ly1F2.O).intValue();
                                    EnumC2536Yj2 enumC2536Yj2 = (EnumC2536Yj2) c5911ly1F2.P;
                                    StringBuilder sb = (StringBuilder) c4368gB2.d;
                                    string2 = AbstractC5868ln2.s0(sb.substring(0, iIntValue)).toString();
                                    sb.delete(0, iIntValue);
                                    if (string2.length() == 0) {
                                        string2 = null;
                                    } else {
                                        c4368gB2.c = false;
                                        c4368gB2.e = enumC2536Yj2;
                                    }
                                }
                                if (string2 == null) {
                                    b6 = A6.b;
                                } else {
                                    e6.b.addFirst(new C6(string2, e6.e));
                                    b6 = new B6(string2);
                                }
                            } else {
                                b6 = A6.c;
                            }
                        }
                    }
                }
            }
            if (b6.equals(A6.b)) {
                this.S = 1;
                if (R03.b(60L, this) == xu) {
                    return xu;
                }
            } else {
                if (b6.equals(A6.c)) {
                    return UG2.a;
                }
                if (b6 instanceof B6) {
                    String strL0 = this.U.L0(((B6) b6).b);
                    C4682hN c4682hNA = Th3.a();
                    H7 h8 = this.U;
                    C2020Tk2 c2020Tk2F = AbstractC5030if3.f(h8.B, null, 2, new C5149j7(c4682hNA, h8, strL0, null), 1);
                    InterfaceC8062u00 interfaceC8062u00U = this.V.U(new C1(3, c2020Tk2F, c4682hNA));
                    E6 e7 = this.T.a;
                    C5410k52 c5410k52 = new C5410k52(strL0, c4682hNA, c2020Tk2F, interfaceC8062u00U);
                    synchronized (e7) {
                        try {
                            C5410k52 c5410k53 = e7.k;
                            if (c5410k53 != null) {
                                c5410k53.g();
                            }
                            e7.k = c5410k52;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    c2020Tk2F.d();
                    return UG2.a;
                }
            }
        }
    }
}
