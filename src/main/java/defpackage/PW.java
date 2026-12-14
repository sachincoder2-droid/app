package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class PW implements InterfaceC6324nW {
    public final InterfaceC0261Cm2 O;
    public final InterfaceC4446gV P;
    public final WU Q;
    public final XN1 R;
    public final C0539Fe0 S;
    public final AD T;
    public final LS1 U;
    public final C5410k52 V;
    public final C3208br2 W;
    public final C3208br2 X;
    public final C6956pr2 Y;

    public PW(C5343jq1 c5343jq1, List list, InterfaceC4446gV interfaceC4446gV, WU wu) {
        this.O = c5343jq1;
        this.P = interfaceC4446gV;
        this.Q = wu;
        C0539Fe0 c0539Fe0 = new C0539Fe0(new KW(this, null), 1);
        C2024Tl2 c2024Tl2 = new C2024Tl2(S30.a(), S30.a());
        C5294jf0 c5294jf0C = AbstractC8909x83.c(c0539Fe0, 0);
        C3398ca2 c3398ca2A = A63.a(0, c5294jf0C.b, c5294jf0C.c);
        C2659Zo1 c2659Zo1 = A63.a;
        int i = c2024Tl2.equals(C4737ha2.a) ? 1 : 4;
        C2410Xe0 c2410Xe0 = new C2410Xe0(c2024Tl2, (InterfaceC9308ye0) c5294jf0C.d, c3398ca2A, c2659Zo1, null);
        PU puL = ZF2.l(wu, (PU) c5294jf0C.e);
        M fk0 = i == 2 ? new FK0(puL, c2410Xe0) : new C2020Tk2(puL, true);
        fk0.x0(i, fk0, c2410Xe0);
        this.R = new XN1(c3398ca2A);
        this.S = new C0539Fe0(new CW(this, null), 1);
        this.T = new AD(new C9003xW(this, null), O50.O, -2, 1);
        this.U = new LS1(11);
        C5410k52 c5410k52 = new C5410k52();
        c5410k52.R = this;
        c5410k52.O = AbstractC9162y53.a();
        c5410k52.P = Th3.a();
        c5410k52.Q = AbstractC6552oM.q0(list);
        this.V = c5410k52;
        this.W = new C3208br2(new C7663sW(this, 1));
        this.X = new C3208br2(new C7663sW(this, 0));
        this.Y = new C6956pr2(wu, new I(this, 19), new MW(this, null));
    }

    /* JADX WARN: Code duplicated, block: B:73:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [PW, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v3, types: [PW, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v4 */
    public static final Object a(PW pw, C0232Cf1 c0232Cf1, InterfaceC4174fU interfaceC4174fU) {
        C9271yW c9271yW;
        ?? r11;
        ?? r4;
        InterfaceC4414gN interfaceC4414gN;
        InterfaceC4414gN interfaceC4414gN2;
        pw.getClass();
        if (interfaceC4174fU instanceof C9271yW) {
            c9271yW = (C9271yW) interfaceC4174fU;
            int i = c9271yW.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c9271yW.W = i - Integer.MIN_VALUE;
            } else {
                c9271yW = new C9271yW(pw, interfaceC4174fU);
            }
        } else {
            c9271yW = new C9271yW(pw, interfaceC4174fU);
        }
        Object nu1 = c9271yW.U;
        XU xu = XU.O;
        int i2 = c9271yW.W;
        InterfaceC4174fU interfaceC4174fU2 = null;
        boolean z = true;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    interfaceC4414gN2 = (InterfaceC4414gN) c9271yW.R;
                } else if (i2 == 2) {
                    InterfaceC4414gN interfaceC4414gN3 = c9271yW.T;
                    PW pw2 = c9271yW.S;
                    C0232Cf1 c0232Cf2 = (C0232Cf1) c9271yW.R;
                    Gg3.i(nu1);
                    r4 = pw2;
                    c0232Cf1 = c0232Cf2;
                    interfaceC4414gN = interfaceC4414gN3;
                    InterfaceC0555Fi0 interfaceC0555Fi0 = c0232Cf1.a;
                    PU pu = c0232Cf1.d;
                    c9271yW.R = interfaceC4414gN;
                    c9271yW.S = null;
                    c9271yW.T = null;
                    c9271yW.W = 3;
                    nu1 = r4.f().b(new C3960eg(r4, pu, interfaceC0555Fi0, interfaceC4174fU2, 2), c9271yW);
                    r11 = interfaceC4414gN;
                    if (nu1 == xu) {
                        return xu;
                    }
                } else {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC4414gN2 = (InterfaceC4414gN) c9271yW.R;
                }
                Gg3.i(nu1);
                r11 = interfaceC4414gN2;
            } else {
                Gg3.i(nu1);
                InterfaceC4414gN interfaceC4414gN4 = c0232Cf1.b;
                try {
                    AbstractC2128Ul2 abstractC2128Ul2I = pw.U.i();
                    if (abstractC2128Ul2I instanceof C4450gW) {
                        InterfaceC0555Fi0 interfaceC0555Fi1 = c0232Cf1.a;
                        PU pu2 = c0232Cf1.d;
                        c9271yW.R = interfaceC4414gN4;
                        c9271yW.W = 1;
                        try {
                            Object objB = pw.f().b(new C3960eg(pw, pu2, interfaceC0555Fi1, interfaceC4174fU2, 2), c9271yW);
                            if (objB == xu) {
                                return xu;
                            }
                            nu1 = objB;
                            r11 = interfaceC4414gN4;
                        } catch (Throwable th) {
                            th = th;
                            pw = interfaceC4414gN4;
                            nu1 = new NU1(th);
                            r11 = pw;
                        }
                    } else {
                        if (!(abstractC2128Ul2I instanceof VN1)) {
                            z = abstractC2128Ul2I instanceof KG2;
                        }
                        if (!z) {
                            if (abstractC2128Ul2I instanceof C9303yd0) {
                                throw ((C9303yd0) abstractC2128Ul2I).b;
                            }
                            throw new C6288nN();
                        }
                        if (abstractC2128Ul2I != c0232Cf1.c) {
                            throw ((VN1) abstractC2128Ul2I).b;
                        }
                        c9271yW.R = c0232Cf1;
                        c9271yW.S = pw;
                        c9271yW.T = interfaceC4414gN4;
                        c9271yW.W = 2;
                        if (pw.g(c9271yW) == xu) {
                            return xu;
                        }
                        r4 = pw;
                        interfaceC4414gN = interfaceC4414gN4;
                        InterfaceC0555Fi0 interfaceC0555Fi2 = c0232Cf1.a;
                        PU pu3 = c0232Cf1.d;
                        c9271yW.R = interfaceC4414gN;
                        c9271yW.S = null;
                        c9271yW.T = null;
                        c9271yW.W = 3;
                        nu1 = r4.f().b(new C3960eg(r4, pu3, interfaceC0555Fi2, interfaceC4174fU2, 2), c9271yW);
                        r11 = interfaceC4414gN;
                        if (nu1 == xu) {
                            return xu;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
        Throwable thA = OU1.a(nu1);
        C4682hN c4682hN = (C4682hN) r11;
        if (thA == null) {
            c4682hN.j0(nu1);
        } else {
            c4682hN.v0(thA);
        }
        return UG2.a;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object b(PW pw, boolean z, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        EW ew;
        PW pw2;
        AbstractC2128Ul2 abstractC2128Ul2;
        PW pw3;
        C5911ly1 c5911ly1;
        AbstractC2128Ul2 abstractC2128Ul3;
        pw.getClass();
        if (interfaceC4174fU instanceof EW) {
            ew = (EW) interfaceC4174fU;
            int i = ew.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                ew.W = i - Integer.MIN_VALUE;
            } else {
                ew = new EW(pw, interfaceC4174fU);
            }
        } else {
            ew = new EW(pw, interfaceC4174fU);
        }
        Object objC = ew.U;
        XU xu = XU.O;
        int i2 = ew.W;
        if (i2 == 0) {
            Gg3.i(objC);
            AbstractC2128Ul2 abstractC2128Ul2I = pw.U.i();
            if (!(!(abstractC2128Ul2I instanceof KG2))) {
                throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542".toString());
            }
            C1252Ma2 c1252Ma2F = pw.f();
            ew.R = pw;
            ew.S = abstractC2128Ul2I;
            ew.T = z;
            ew.W = 1;
            Integer numA = c1252Ma2F.a();
            if (numA == xu) {
                return xu;
            }
            pw2 = pw;
            abstractC2128Ul2 = abstractC2128Ul2I;
            objC = numA;
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    pw3 = ew.R;
                    Gg3.i(objC);
                    c5911ly1 = (C5911ly1) objC;
                    abstractC2128Ul3 = (AbstractC2128Ul2) c5911ly1.O;
                    if (((Boolean) c5911ly1.P).booleanValue()) {
                        return abstractC2128Ul3;
                    }
                    pw3.U.n(abstractC2128Ul3);
                    return abstractC2128Ul3;
                }
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                pw3 = ew.R;
                Gg3.i(objC);
                c5911ly1 = (C5911ly1) objC;
                abstractC2128Ul3 = (AbstractC2128Ul2) c5911ly1.O;
                if (((Boolean) c5911ly1.P).booleanValue()) {
                    return abstractC2128Ul3;
                }
                pw3.U.n(abstractC2128Ul3);
                return abstractC2128Ul3;
            }
            z = ew.T;
            abstractC2128Ul2 = ew.S;
            pw2 = ew.R;
            Gg3.i(objC);
        }
        int iIntValue = ((Number) objC).intValue();
        boolean z2 = abstractC2128Ul2 instanceof C4450gW;
        int i3 = z2 ? abstractC2128Ul2.a : -1;
        if (z2 && iIntValue == i3) {
            return abstractC2128Ul2;
        }
        if (z) {
            C1252Ma2 c1252Ma2F2 = pw2.f();
            C4883i7 c4883i7 = new C4883i7(pw2, null);
            ew.R = pw2;
            ew.S = null;
            ew.W = 2;
            objC = c1252Ma2F2.b(c4883i7, ew);
            if (objC == xu) {
                return xu;
            }
            pw3 = pw2;
            c5911ly1 = (C5911ly1) objC;
            abstractC2128Ul3 = (AbstractC2128Ul2) c5911ly1.O;
            if (((Boolean) c5911ly1.P).booleanValue()) {
                return abstractC2128Ul3;
            }
            pw3.U.n(abstractC2128Ul3);
            return abstractC2128Ul3;
        }
        C1252Ma2 c1252Ma2F3 = pw2.f();
        FW fw = new FW(pw2, i3, null);
        ew.R = pw2;
        ew.S = null;
        ew.W = 3;
        objC = c1252Ma2F3.c(fw, ew);
        if (objC == xu) {
            return xu;
        }
        pw3 = pw2;
        c5911ly1 = (C5911ly1) objC;
        abstractC2128Ul3 = (AbstractC2128Ul2) c5911ly1.O;
        if (((Boolean) c5911ly1.P).booleanValue()) {
            return abstractC2128Ul3;
        }
        pw3.U.n(abstractC2128Ul3);
        return abstractC2128Ul3;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00c4 A[Catch: fV -> 0x00c9, TryCatch #3 {fV -> 0x00c9, blocks: (B:55:0x0127, B:52:0x0109, B:48:0x00e8, B:40:0x00c4, B:44:0x00cc, B:36:0x00b3, B:49:0x00f6), top: B:79:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:54:0x0125  */
    /* JADX WARN: Code duplicated, block: B:64:0x016b A[Catch: all -> 0x0198, TryCatch #2 {all -> 0x0198, blocks: (B:62:0x0153, B:64:0x016b, B:65:0x0173), top: B:82:0x0153 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0173 A[Catch: all -> 0x0198, TRY_LEAVE, TryCatch #2 {all -> 0x0198, blocks: (B:62:0x0153, B:64:0x016b, B:65:0x0173), top: B:82:0x0153 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0184  */
    /* JADX WARN: Code duplicated, block: B:71:0x018c  */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    /* JADX WARN: Code duplicated, block: B:92:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    public static final Object e(PW pw, boolean z, InterfaceC4174fU interfaceC4174fU) {
        GW gw;
        boolean z2;
        PW pw2;
        C5766lQ1 c5766lQ1;
        C4178fV c4178fV;
        PW pw3;
        boolean z3;
        C5766lQ1 c5766lQ2;
        C5230jQ1 c5230jQ1;
        C4178fV c4178fV2;
        C3960eg c3960eg;
        Object objB;
        C5230jQ1 c5230jQ2;
        C5766lQ1 c5766lQ3;
        boolean z4;
        PW pw4;
        int iHashCode;
        Object objA;
        Object obj;
        boolean z5;
        PW pw5;
        PW pw6 = pw;
        ?? r2 = z;
        pw.getClass();
        if (interfaceC4174fU instanceof GW) {
            gw = (GW) interfaceC4174fU;
            int i = gw.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                gw.Z = i - Integer.MIN_VALUE;
            } else {
                gw = new GW(pw6, interfaceC4174fU);
            }
        } else {
            gw = new GW(pw6, interfaceC4174fU);
        }
        Object objA2 = gw.X;
        Object obj2 = XU.O;
        InterfaceC4174fU interfaceC4174fU2 = null;
        try {
            try {
                switch (gw.Z) {
                    case 0:
                        Gg3.i(objA2);
                        if (r2 == 0) {
                            C1252Ma2 c1252Ma2F = pw.f();
                            gw.R = pw6;
                            gw.V = r2;
                            gw.Z = 3;
                            objA2 = c1252Ma2F.a();
                            pw5 = pw6;
                            z5 = r2;
                            if (objA2 == obj2) {
                                return obj2;
                            }
                            int iIntValue = ((Number) objA2).intValue();
                            C1252Ma2 c1252Ma2F2 = pw5.f();
                            HW hw = new HW(pw5, iIntValue, null);
                            gw.R = pw5;
                            gw.V = z5;
                            gw.Z = 4;
                            objA2 = c1252Ma2F2.c(hw, gw);
                            if (objA2 == obj2) {
                                return obj2;
                            }
                            return (C4450gW) objA2;
                        }
                        gw.R = pw6;
                        gw.V = r2;
                        gw.Z = 1;
                        objA2 = pw6.h(gw);
                        pw4 = pw6;
                        z4 = r2;
                        if (objA2 == obj2) {
                            return obj2;
                        }
                        if (objA2 != null) {
                            iHashCode = objA2.hashCode();
                        } else {
                            iHashCode = 0;
                        }
                        C1252Ma2 c1252Ma2F3 = pw4.f();
                        gw.R = pw4;
                        gw.S = objA2;
                        gw.V = z4;
                        gw.W = iHashCode;
                        gw.Z = 2;
                        objA = c1252Ma2F3.a();
                        if (objA == obj2) {
                            return obj2;
                        }
                        obj = objA2;
                        objA2 = objA;
                        return new C4450gW(obj, iHashCode, ((Number) objA2).intValue());
                    case 1:
                        boolean z6 = gw.V;
                        PW pw7 = (PW) gw.R;
                        Gg3.i(objA2);
                        z4 = z6;
                        pw4 = pw7;
                        if (objA2 != null) {
                            iHashCode = objA2.hashCode();
                        } else {
                            iHashCode = 0;
                        }
                        C1252Ma2 c1252Ma2F4 = pw4.f();
                        gw.R = pw4;
                        gw.S = objA2;
                        gw.V = z4;
                        gw.W = iHashCode;
                        gw.Z = 2;
                        objA = c1252Ma2F4.a();
                        if (objA == obj2) {
                            return obj2;
                        }
                        obj = objA2;
                        objA2 = objA;
                        return new C4450gW(obj, iHashCode, ((Number) objA2).intValue());
                    case 2:
                        int i2 = gw.W;
                        boolean z7 = gw.V;
                        Object obj3 = gw.S;
                        PW pw8 = (PW) gw.R;
                        try {
                            Gg3.i(objA2);
                            iHashCode = i2;
                            obj = obj3;
                            return new C4450gW(obj, iHashCode, ((Number) objA2).intValue());
                        } catch (C4178fV e) {
                            e = e;
                            pw2 = pw8;
                            z2 = z7;
                            c5766lQ1 = new C5766lQ1();
                            InterfaceC4446gV interfaceC4446gV = pw2.P;
                            gw.R = pw2;
                            gw.S = e;
                            gw.T = c5766lQ1;
                            gw.U = c5766lQ1;
                            gw.V = z2;
                            gw.Z = 5;
                            Object objA3 = interfaceC4446gV.a(e);
                            if (objA3 == obj2) {
                                return obj2;
                            }
                            c4178fV = e;
                            pw3 = pw2;
                            z3 = z2;
                            c5766lQ2 = c5766lQ1;
                            objA2 = objA3;
                            c5766lQ2.O = objA2;
                            c5230jQ1 = new C5230jQ1();
                            try {
                                c3960eg = new C3960eg(c5766lQ1, pw3, c5230jQ1, interfaceC4174fU2, 1);
                                gw.R = c4178fV;
                                gw.S = c5766lQ1;
                                gw.T = c5230jQ1;
                                gw.U = null;
                                gw.Z = 6;
                                if (z3) {
                                    pw3.getClass();
                                    objB = c3960eg.k(gw);
                                } else {
                                    objB = pw3.f().b(new C5724lG(c3960eg, interfaceC4174fU2, 2), gw);
                                }
                                if (objB == obj2) {
                                    return obj2;
                                }
                                c5230jQ2 = c5230jQ1;
                                c5766lQ3 = c5766lQ1;
                                Object obj4 = c5766lQ3.O;
                                return new C4450gW(obj4, obj4 != null ? obj4.hashCode() : 0, c5230jQ2.O);
                            } catch (Throwable th) {
                                th = th;
                                c4178fV2 = c4178fV;
                                AbstractC4887i73.a(c4178fV2, th);
                                throw c4178fV2;
                            }
                        }
                    case 3:
                        boolean z8 = gw.V;
                        PW pw9 = (PW) gw.R;
                        Gg3.i(objA2);
                        z5 = z8;
                        pw5 = pw9;
                        int iIntValue2 = ((Number) objA2).intValue();
                        C1252Ma2 c1252Ma2F5 = pw5.f();
                        HW hw2 = new HW(pw5, iIntValue2, null);
                        gw.R = pw5;
                        gw.V = z5;
                        gw.Z = 4;
                        objA2 = c1252Ma2F5.c(hw2, gw);
                        if (objA2 == obj2) {
                            return obj2;
                        }
                        return (C4450gW) objA2;
                    case 4:
                        boolean z9 = gw.V;
                        Gg3.i(objA2);
                        return (C4450gW) objA2;
                    case 5:
                        boolean z10 = gw.V;
                        c5766lQ2 = gw.U;
                        c5766lQ1 = (C5766lQ1) gw.T;
                        C4178fV c4178fV3 = (C4178fV) gw.S;
                        PW pw10 = (PW) gw.R;
                        Gg3.i(objA2);
                        c4178fV = c4178fV3;
                        pw3 = pw10;
                        z3 = z10;
                        c5766lQ2.O = objA2;
                        c5230jQ1 = new C5230jQ1();
                        c3960eg = new C3960eg(c5766lQ1, pw3, c5230jQ1, interfaceC4174fU2, 1);
                        gw.R = c4178fV;
                        gw.S = c5766lQ1;
                        gw.T = c5230jQ1;
                        gw.U = null;
                        gw.Z = 6;
                        if (z3) {
                            pw3.getClass();
                            objB = c3960eg.k(gw);
                        } else {
                            objB = pw3.f().b(new C5724lG(c3960eg, interfaceC4174fU2, 2), gw);
                        }
                        if (objB == obj2) {
                            return obj2;
                        }
                        c5230jQ2 = c5230jQ1;
                        c5766lQ3 = c5766lQ1;
                        Object obj5 = c5766lQ3.O;
                        return new C4450gW(obj5, obj5 != null ? obj5.hashCode() : 0, c5230jQ2.O);
                    case 6:
                        c5230jQ2 = (C5230jQ1) gw.T;
                        c5766lQ3 = (C5766lQ1) gw.S;
                        c4178fV2 = (C4178fV) gw.R;
                        try {
                            Gg3.i(objA2);
                            Object obj6 = c5766lQ3.O;
                            return new C4450gW(obj6, obj6 != null ? obj6.hashCode() : 0, c5230jQ2.O);
                        } catch (Throwable th2) {
                            th = th2;
                            AbstractC4887i73.a(c4178fV2, th);
                            throw c4178fV2;
                        }
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (C4178fV e2) {
                e = e2;
                pw2 = pw6;
                z2 = r2;
            }
        } catch (C4178fV e3) {
            e = e3;
            z2 = pw6;
            pw2 = r2;
        }
    }

    @Override // defpackage.InterfaceC6324nW
    public final Object c(InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC4174fU interfaceC4174fU) {
        C9218yI2 c9218yI2 = (C9218yI2) interfaceC4174fU.h().N(C7191qj1.h0);
        if (c9218yI2 != null) {
            c9218yI2.a(this);
        }
        return AbstractC5030if3.h(new C9218yI2(c9218yI2, this), new LW(this, interfaceC0555Fi0, null), interfaceC4174fU);
    }

    @Override // defpackage.InterfaceC6324nW
    public final InterfaceC9308ye0 d() {
        return this.T;
    }

    public final C1252Ma2 f() {
        return (C1252Ma2) this.X.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(InterfaceC4174fU interfaceC4174fU) throws Throwable {
        DW dw;
        PW pw;
        int iIntValue;
        int i;
        Throwable th;
        PW pw2;
        if (interfaceC4174fU instanceof DW) {
            dw = (DW) interfaceC4174fU;
            int i2 = dw.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dw.V = i2 - Integer.MIN_VALUE;
            } else {
                dw = new DW(this, interfaceC4174fU);
            }
        } else {
            dw = new DW(this, interfaceC4174fU);
        }
        Object objA = dw.T;
        Object obj = XU.O;
        int i3 = dw.V;
        try {
            if (i3 == 0) {
                Gg3.i(objA);
                C1252Ma2 c1252Ma2F = f();
                dw.R = this;
                dw.V = 1;
                objA = c1252Ma2F.a();
                if (objA == obj) {
                    return obj;
                }
                pw = this;
            } else {
                if (i3 != 1) {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i = dw.S;
                    pw2 = dw.R;
                    try {
                        Gg3.i(objA);
                        return UG2.a;
                    } catch (Throwable th2) {
                        th = th2;
                        pw2.U.n(new VN1(i, th));
                        throw th;
                    }
                }
                pw = dw.R;
                Gg3.i(objA);
            }
            C5410k52 c5410k52 = pw.V;
            dw.R = pw;
            dw.S = iIntValue;
            dw.V = 2;
            if (c5410k52.n(dw) == obj) {
                return obj;
            }
            return UG2.a;
        } catch (Throwable th3) {
            i = iIntValue;
            th = th3;
            pw2 = pw;
            pw2.U.n(new VN1(i, th));
            throw th;
        }
        iIntValue = ((Number) objA).intValue();
    }

    public final Object h(InterfaceC4174fU interfaceC4174fU) {
        return ((C6147mq1) this.W.getValue()).a(new C0365Dm2(3, null), interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(Object obj, boolean z, InterfaceC4174fU interfaceC4174fU) {
        NW nw;
        C5230jQ1 c5230jQ1;
        if (interfaceC4174fU instanceof NW) {
            nw = (NW) interfaceC4174fU;
            int i = nw.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                nw.U = i - Integer.MIN_VALUE;
            } else {
                nw = new NW(this, interfaceC4174fU);
            }
        } else {
            nw = new NW(this, interfaceC4174fU);
        }
        Object obj2 = nw.S;
        XU xu = XU.O;
        int i2 = nw.U;
        if (i2 == 0) {
            Gg3.i(obj2);
            C5230jQ1 c5230jQ2 = new C5230jQ1();
            C6147mq1 c6147mq1 = (C6147mq1) this.W.getValue();
            OW ow = new OW(c5230jQ2, this, obj, z, null);
            nw.R = c5230jQ2;
            nw.U = 1;
            if (c6147mq1.b(ow, nw) == xu) {
                return xu;
            }
            c5230jQ1 = c5230jQ2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c5230jQ1 = nw.R;
            Gg3.i(obj2);
        }
        return new Integer(c5230jQ1.O);
    }
}
