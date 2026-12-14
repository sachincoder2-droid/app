package defpackage;

import java.util.Locale;

/* JADX INFO: renamed from: Td2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1992Td2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C5286jd2 S;
    public C8301ut0 T;
    public int U;
    public final /* synthetic */ C0853Ie2 V;
    public final /* synthetic */ String W;
    public final /* synthetic */ String X;
    public final /* synthetic */ String Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1992Td2(C0853Ie2 c0853Ie2, String str, String str2, String str3, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = c0853Ie2;
        this.W = str;
        this.X = str2;
        this.Y = str3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1992Td2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1992Td2(this.V, this.W, this.X, this.Y, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0092  */
    /* JADX WARN: Code duplicated, block: B:34:0x0096  */
    /* JADX WARN: Code duplicated, block: B:36:0x009c  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:45:0x00db  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e3  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        C5286jd2 c5286jd2;
        Object objR;
        C5286jd2 c5286jd3;
        C8301ut0 c8301ut0;
        Object objH;
        InterfaceC9373yt0 interfaceC9373yt0;
        Object objD;
        boolean z;
        InterfaceC9373yt0 interfaceC9373yt1;
        InterfaceC9373yt0 interfaceC9373yt2;
        XU xu = XU.O;
        int i = this.U;
        C0853Ie2 c0853Ie2 = this.V;
        String str = this.W;
        if (i == 0) {
            Gg3.i(obj);
            C5286jd2 c5286jd2E = c0853Ie2.b.e(str);
            if (c5286jd2E == null) {
                return C8033tt0.a;
            }
            C8301ut0 c8301ut1 = C8301ut0.a;
            if (c0853Ie2.F()) {
                this.S = c5286jd2E;
                this.T = c8301ut1;
                this.U = 1;
                objR = c0853Ie2.r(c5286jd2E, this);
                if (objR == xu) {
                    return xu;
                }
                c5286jd3 = c5286jd2E;
                c8301ut0 = c8301ut1;
            } else {
                c5286jd2 = c5286jd2E;
                interfaceC9373yt0 = c8301ut1;
            }
            if (interfaceC9373yt0 instanceof C8033tt0) {
                interfaceC9373yt2 = interfaceC9373yt0;
                if (c5286jd2.c()) {
                    interfaceC9373yt2 = interfaceC9373yt0;
                    if (!c0853Ie2.q.contains(c5286jd2.a.toLowerCase(Locale.ROOT))) {
                        C1526Or0 c1526Or0U = c0853Ie2.u();
                        this.S = c5286jd2;
                        this.T = null;
                        this.U = 3;
                        objD = c1526Or0U.d(c5286jd2.a, c5286jd2.h, this.X, this.Y, this);
                        if (objD == xu) {
                            return xu;
                        }
                        interfaceC9373yt2 = (InterfaceC9373yt0) objD;
                    }
                }
            } else {
                z = interfaceC9373yt0 instanceof C8301ut0;
                interfaceC9373yt2 = interfaceC9373yt0;
                if (z) {
                    interfaceC9373yt2 = interfaceC9373yt0;
                    if (c5286jd2.c()) {
                        interfaceC9373yt2 = interfaceC9373yt0;
                        if (!c0853Ie2.q.contains(c5286jd2.a.toLowerCase(Locale.ROOT))) {
                            C1526Or0 c1526Or0U2 = c0853Ie2.u();
                            this.S = c5286jd2;
                            this.T = null;
                            this.U = 3;
                            objD = c1526Or0U2.d(c5286jd2.a, c5286jd2.h, this.X, this.Y, this);
                            if (objD == xu) {
                                return xu;
                            }
                            interfaceC9373yt2 = (InterfaceC9373yt0) objD;
                        }
                    }
                }
            }
            if (interfaceC9373yt2 instanceof C8569vt0) {
                String str2 = ((C8569vt0) interfaceC9373yt2).a;
                Boolean bool = Boolean.FALSE;
                C7057qE0 c7057qE0 = C0853Ie2.I;
                c0853Ie2.P(bool, str, str2);
            } else if (AbstractC2894ag3.b(interfaceC9373yt2, C7497rt0.a)) {
                String str3 = c5286jd2.h;
                C7057qE0 c7057qE1 = C0853Ie2.I;
                c0853Ie2.z(str, str3, false);
            }
            return interfaceC9373yt2;
        }
        if (i == 1) {
            C8301ut0 c8301ut2 = this.T;
            C5286jd2 c5286jd4 = this.S;
            Gg3.i(obj);
            c5286jd3 = c5286jd4;
            objR = obj;
            c8301ut0 = c8301ut2;
        } else {
            if (i == 2) {
                C5286jd2 c5286jd5 = this.S;
                Gg3.i(obj);
                c5286jd3 = c5286jd5;
                objH = obj;
                interfaceC9373yt1 = (InterfaceC9373yt0) objH;
                c5286jd2 = c5286jd3;
                interfaceC9373yt0 = interfaceC9373yt1;
                if (interfaceC9373yt0 instanceof C8033tt0) {
                    z = interfaceC9373yt0 instanceof C8301ut0;
                    interfaceC9373yt2 = interfaceC9373yt0;
                    if (z) {
                        interfaceC9373yt2 = interfaceC9373yt0;
                        if (c5286jd2.c()) {
                            interfaceC9373yt2 = interfaceC9373yt0;
                            if (!c0853Ie2.q.contains(c5286jd2.a.toLowerCase(Locale.ROOT))) {
                                C1526Or0 c1526Or0U3 = c0853Ie2.u();
                                this.S = c5286jd2;
                                this.T = null;
                                this.U = 3;
                                objD = c1526Or0U3.d(c5286jd2.a, c5286jd2.h, this.X, this.Y, this);
                                if (objD == xu) {
                                    return xu;
                                }
                            }
                        }
                    }
                } else {
                    interfaceC9373yt2 = interfaceC9373yt0;
                    if (c5286jd2.c()) {
                        interfaceC9373yt2 = interfaceC9373yt0;
                        if (!c0853Ie2.q.contains(c5286jd2.a.toLowerCase(Locale.ROOT))) {
                            C1526Or0 c1526Or0U4 = c0853Ie2.u();
                            this.S = c5286jd2;
                            this.T = null;
                            this.U = 3;
                            objD = c1526Or0U4.d(c5286jd2.a, c5286jd2.h, this.X, this.Y, this);
                            if (objD == xu) {
                                return xu;
                            }
                        }
                    }
                }
                if (interfaceC9373yt2 instanceof C8569vt0) {
                    String str4 = ((C8569vt0) interfaceC9373yt2).a;
                    Boolean bool2 = Boolean.FALSE;
                    C7057qE0 c7057qE2 = C0853Ie2.I;
                    c0853Ie2.P(bool2, str, str4);
                } else if (AbstractC2894ag3.b(interfaceC9373yt2, C7497rt0.a)) {
                    String str5 = c5286jd2.h;
                    C7057qE0 c7057qE3 = C0853Ie2.I;
                    c0853Ie2.z(str, str5, false);
                }
                return interfaceC9373yt2;
            }
            if (i != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C5286jd2 c5286jd6 = this.S;
            Gg3.i(obj);
            c5286jd2 = c5286jd6;
            objD = obj;
        }
        interfaceC9373yt2 = (InterfaceC9373yt0) objD;
        if (interfaceC9373yt2 instanceof C8569vt0) {
            String str6 = ((C8569vt0) interfaceC9373yt2).a;
            Boolean bool3 = Boolean.FALSE;
            C7057qE0 c7057qE4 = C0853Ie2.I;
            c0853Ie2.P(bool3, str, str6);
        } else if (AbstractC2894ag3.b(interfaceC9373yt2, C7497rt0.a)) {
            String str7 = c5286jd2.h;
            C7057qE0 c7057qE5 = C0853Ie2.I;
            c0853Ie2.z(str, str7, false);
        }
        return interfaceC9373yt2;
        String str8 = (String) objR;
        interfaceC9373yt1 = c8301ut0;
        if (str8 != null) {
            C9633zr0 c9633zr0 = c0853Ie2.c;
            this.S = c5286jd3;
            this.T = null;
            this.U = 2;
            c9633zr0.getClass();
            objH = AbstractC5030if3.h(AbstractC5651l00.b, new C8025tr0(c9633zr0, str8, this.X, this.Y, null), this);
            if (objH == xu) {
                return xu;
            }
            interfaceC9373yt1 = (InterfaceC9373yt0) objH;
        }
        c5286jd2 = c5286jd3;
        interfaceC9373yt0 = interfaceC9373yt1;
        if (interfaceC9373yt0 instanceof C8033tt0) {
            z = interfaceC9373yt0 instanceof C8301ut0;
            interfaceC9373yt2 = interfaceC9373yt0;
            if (z) {
                interfaceC9373yt2 = interfaceC9373yt0;
                if (c5286jd2.c()) {
                    interfaceC9373yt2 = interfaceC9373yt0;
                    if (!c0853Ie2.q.contains(c5286jd2.a.toLowerCase(Locale.ROOT))) {
                        C1526Or0 c1526Or0U5 = c0853Ie2.u();
                        this.S = c5286jd2;
                        this.T = null;
                        this.U = 3;
                        objD = c1526Or0U5.d(c5286jd2.a, c5286jd2.h, this.X, this.Y, this);
                        if (objD == xu) {
                            return xu;
                        }
                        interfaceC9373yt2 = (InterfaceC9373yt0) objD;
                    }
                }
            }
        } else {
            interfaceC9373yt2 = interfaceC9373yt0;
            if (c5286jd2.c()) {
                interfaceC9373yt2 = interfaceC9373yt0;
                if (!c0853Ie2.q.contains(c5286jd2.a.toLowerCase(Locale.ROOT))) {
                    C1526Or0 c1526Or0U6 = c0853Ie2.u();
                    this.S = c5286jd2;
                    this.T = null;
                    this.U = 3;
                    objD = c1526Or0U6.d(c5286jd2.a, c5286jd2.h, this.X, this.Y, this);
                    if (objD == xu) {
                        return xu;
                    }
                    interfaceC9373yt2 = (InterfaceC9373yt0) objD;
                }
            }
        }
        if (interfaceC9373yt2 instanceof C8569vt0) {
            String str9 = ((C8569vt0) interfaceC9373yt2).a;
            Boolean bool4 = Boolean.FALSE;
            C7057qE0 c7057qE6 = C0853Ie2.I;
            c0853Ie2.P(bool4, str, str9);
        } else if (AbstractC2894ag3.b(interfaceC9373yt2, C7497rt0.a)) {
            String str10 = c5286jd2.h;
            C7057qE0 c7057qE7 = C0853Ie2.I;
            c0853Ie2.z(str, str10, false);
        }
        return interfaceC9373yt2;
    }
}
