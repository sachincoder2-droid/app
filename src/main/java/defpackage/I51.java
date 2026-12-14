package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.io.File;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class I51 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public NR1 S;
    public String T;
    public String U;
    public String V;
    public String W;
    public int X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ MayaForegroundService Z;
    public final /* synthetic */ boolean a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I51(InterfaceC4174fU interfaceC4174fU, MayaForegroundService mayaForegroundService, String str, boolean z) {
        super(2, interfaceC4174fU);
        this.Y = str;
        this.Z = mayaForegroundService;
        this.a0 = z;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((I51) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new I51(interfaceC4174fU, this.Z, this.Y, this.a0);
    }

    /* JADX WARN: Code duplicated, block: B:128:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:131:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:144:0x0251  */
    /* JADX WARN: Code duplicated, block: B:147:0x0258  */
    /* JADX WARN: Code duplicated, block: B:148:0x025b  */
    /* JADX WARN: Code duplicated, block: B:151:0x0268  */
    /* JADX WARN: Code duplicated, block: B:154:0x026d  */
    /* JADX WARN: Code duplicated, block: B:156:0x0273  */
    /* JADX WARN: Code duplicated, block: B:157:0x0276  */
    /* JADX WARN: Code duplicated, block: B:164:0x0282  */
    /* JADX WARN: Code duplicated, block: B:167:0x028b  */
    /* JADX WARN: Code duplicated, block: B:168:0x028e  */
    /* JADX WARN: Code duplicated, block: B:171:0x02a2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:172:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:174:0x02ab A[PHI: r1 r4 r8 r12 r13
  0x02ab: PHI (r1v7 java.lang.String) = (r1v2 java.lang.String), (r1v10 java.lang.String) binds: [B:153:0x026b, B:173:0x02a7] A[DONT_GENERATE, DONT_INLINE]
  0x02ab: PHI (r4v29 java.lang.String) = (r4v27 java.lang.String), (r4v31 java.lang.String) binds: [B:153:0x026b, B:173:0x02a7] A[DONT_GENERATE, DONT_INLINE]
  0x02ab: PHI (r8v32 NR1) = (r8v31 NR1), (r8v33 NR1) binds: [B:153:0x026b, B:173:0x02a7] A[DONT_GENERATE, DONT_INLINE]
  0x02ab: PHI (r12v24 java.lang.String) = (r12v21 java.lang.String), (r12v25 java.lang.String) binds: [B:153:0x026b, B:173:0x02a7] A[DONT_GENERATE, DONT_INLINE]
  0x02ab: PHI (r13v33 java.lang.String) = (r13v29 java.lang.String), (r13v34 java.lang.String) binds: [B:153:0x026b, B:173:0x02a7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:176:0x02b1  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        NR1 nr1J;
        String str;
        C6437nw c6437nw;
        String str2;
        C6437nw c6437nw2;
        C6437nw c6437nw3;
        C6437nw c6437nw4;
        String str3;
        NR1 nr1;
        C3937eb1 c3937eb1;
        C3937eb1 c3937eb2;
        String strI2;
        String strI3;
        C3937eb1 c3937eb3;
        String strI4;
        String str4;
        String strI5;
        Jf3 jf3;
        C0922Iw c0922Iw;
        long j;
        String str5;
        String str6;
        String str7;
        String str8;
        C6437nw c6437nw5;
        C3937eb1 c3937eb4;
        XU xu = XU.O;
        int i = this.X;
        UG2 ug2 = UG2.a;
        if (i != 0) {
            if (i == 1) {
                str2 = this.T;
                nr1J = this.S;
                Gg3.i(obj);
            } else {
                if (i == 2) {
                    str2 = this.T;
                    NR1 nr2 = this.S;
                    Gg3.i(obj);
                    nr1 = nr2;
                    str3 = null;
                    if ((nr1.B instanceof C0922Iw) && (AbstractC2894ag3.b(nr1.o(), this.Y) || this.Y.length() <= 0)) {
                        c3937eb1 = this.Z.P;
                        if (c3937eb1 != null) {
                            c3937eb1.w0();
                        }
                        c3937eb2 = this.Z.P;
                        if (c3937eb2 != null) {
                            c3937eb2.n0();
                        }
                        MayaForegroundService mayaForegroundService = this.Z;
                        mayaForegroundService.Z3(mayaForegroundService.M5);
                        MayaForegroundService mayaForegroundService2 = this.Z;
                        C5911ly1[] c5911ly1Arr = {new C5911ly1("voice", str2)};
                        mayaForegroundService2.getClass();
                        strI2 = MayaForegroundService.I2("serviceDuetIdentity", c5911ly1Arr);
                        if (strI2 != null || (strI3 = MayaForegroundService.I2("serviceDuetCommon", new C5911ly1("lang", this.Z.Q3()))) == null) {
                            return ug2;
                        }
                        c3937eb3 = this.Z.P;
                        if (c3937eb3 == null && c3937eb3.g0()) {
                            this.Z.getClass();
                            strI4 = MayaForegroundService.I2("serviceDuetAgenticRules", new C5911ly1[0]);
                            if (strI4 == null) {
                                strI4 = "";
                            }
                        } else {
                            strI4 = "";
                        }
                        MayaForegroundService mayaForegroundService3 = this.Z;
                        if (this.a0) {
                            str4 = "serviceDuetInitiator";
                        } else {
                            str4 = "serviceDuetPeer";
                        }
                        mayaForegroundService3.getClass();
                        strI5 = MayaForegroundService.I2(str4, new C5911ly1[0]);
                        if (strI5 == null) {
                            strI5 = "";
                        }
                        if (this.a0) {
                            jf3 = nr1.B;
                            if (jf3 instanceof C0922Iw) {
                                c0922Iw = (C0922Iw) jf3;
                            } else {
                                c0922Iw = str3;
                            }
                            if (c0922Iw != 0 && (c6437nw5 = c0922Iw.d) != null) {
                                str3 = c6437nw5.d;
                            }
                            if ((str3 != null ? str3 : "").equals("agentic")) {
                                j = 5000;
                            } else {
                                j = 3500;
                            }
                            this.S = nr1;
                            this.T = strI2;
                            this.U = strI3;
                            this.V = strI4;
                            this.W = strI5;
                            this.X = 3;
                            if (R03.b(j, this) == xu) {
                                return xu;
                            }
                            str5 = strI4;
                            str6 = strI2;
                            str7 = strI3;
                            str8 = strI5;
                        } else if ((nr1.B instanceof C0922Iw) && nr1.r().equals("duet") && (c3937eb4 = this.Z.P) != null) {
                            C3937eb1.z0(c3937eb4, AbstractC6079mb1.f("[DUET START]", strI3, strI2, strI4, strI5), false, false, 6);
                        }
                    }
                    return ug2;
                }
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str8 = this.W;
                str5 = this.V;
                str7 = this.U;
                str6 = this.T;
                nr1 = this.S;
                Gg3.i(obj);
            }
            strI5 = str8;
            strI4 = str5;
            strI3 = str7;
            strI2 = str6;
            if (nr1.B instanceof C0922Iw) {
                C3937eb1.z0(c3937eb4, AbstractC6079mb1.f("[DUET START]", strI3, strI2, strI4, strI5), false, false, 6);
            }
            return ug2;
        }
        Gg3.i(obj);
        if (this.Y.length() > 0 && AbstractC2894ag3.b(this.Y, this.Z.A3)) {
            return ug2;
        }
        this.Z.A3 = this.Y;
        nr1J = NR1.e0.j(this.Z.getApplicationContext());
        String str9 = this.Z.h3;
        if (str9 == null && (str9 = this.Z.g3) == null) {
            str9 = "Aoede";
        }
        Map map = Q30.a;
        this.Z.getClass();
        Jf3 jf4 = nr1J.B;
        C0922Iw c0922Iw2 = jf4 instanceof C0922Iw ? (C0922Iw) jf4 : null;
        String str10 = (c0922Iw2 == null || (c6437nw4 = c0922Iw2.d) == null) ? null : c6437nw4.c;
        if (str10 == null) {
            str10 = "";
        }
        if (str10.length() > 0) {
            List listD0 = AbstractC5868ln2.d0(str10, new char[]{':'}, 0, 6);
            String str11 = (String) AbstractC6552oM.L(0, listD0);
            String str12 = str11 == null ? "" : str11;
            Locale locale = Locale.ROOT;
            String lowerCase = str12.toLowerCase(locale);
            String str13 = (String) AbstractC6552oM.L(1, listD0);
            if (str13 == null) {
                str13 = "";
            }
            String lowerCase2 = str13.toLowerCase(locale);
            if (AbstractC2894ag3.b(lowerCase, "gemini")) {
                String str14 = (String) AbstractC6552oM.L(1, AbstractC5868ln2.d0(str10, new char[]{':'}, 0, 6));
                if (str14 != null) {
                    if (str14.length() <= 0) {
                        str14 = null;
                    }
                    if (str14 != null) {
                        lowerCase2 = str14;
                    }
                }
                str = lowerCase2;
            } else {
                str = "-";
            }
        } else {
            Jf3 jf5 = nr1J.B;
            C0922Iw c0922Iw3 = jf5 instanceof C0922Iw ? (C0922Iw) jf5 : null;
            str = (c0922Iw3 == null || (c6437nw = c0922Iw3.d) == null) ? null : c6437nw.b;
            if (str == null) {
                str = "";
            }
            if (str.length() == 0) {
                str = null;
            }
        }
        List list = AbstractC4640hC1.a;
        String strA = Q30.a(str9, str, AbstractC4640hC1.b(this.Z.a3));
        this.Z.i3 = strA;
        if (strA == null) {
            strA = str9;
        }
        File file = AbstractC3806e6.a;
        Jf3 jf6 = nr1J.B;
        C0922Iw c0922Iw4 = jf6 instanceof C0922Iw ? (C0922Iw) jf6 : null;
        String str15 = (c0922Iw4 == null || (c6437nw3 = c0922Iw4.d) == null) ? null : c6437nw3.c;
        if (str15 == null) {
            str15 = "";
        }
        if (str15.length() == 0) {
            Jf3 jf7 = nr1J.B;
            C0922Iw c0922Iw5 = jf7 instanceof C0922Iw ? (C0922Iw) jf7 : null;
            str15 = (c0922Iw5 == null || (c6437nw2 = c0922Iw5.d) == null) ? null : c6437nw2.b;
            if (str15 == null) {
                str15 = "";
            }
            if (str15.length() == 0) {
                str15 = "?";
            }
        }
        StringBuilder sb = new StringBuilder("DUET voice peer=");
        sb.append((Object) str15);
        sb.append(" base=");
        sb.append(str9);
        sb.append(" -> ");
        AbstractC0094Ax.y(sb, strA);
        MayaForegroundService mayaForegroundService4 = this.Z;
        C3937eb1 c3937eb5 = mayaForegroundService4.P;
        if (c3937eb5 == null) {
            MayaForegroundService.G3(mayaForegroundService4, false, false, 3);
        } else if (!strA.equalsIgnoreCase(mayaForegroundService4.g3)) {
            if (!c3937eb5.g0()) {
                C2020Tk2 c2020Tk2Z0 = MayaForegroundService.z0(this.Z, "duet");
                if (c2020Tk2Z0 != null) {
                    this.S = nr1J;
                    this.T = strA;
                    this.X = 1;
                    if (c2020Tk2Z0.O(this) == xu) {
                        return xu;
                    }
                }
            } else if (c3937eb5.G0(strA)) {
                this.Z.g3 = strA;
            }
        }
        str2 = strA;
        str3 = null;
        H51 h51 = new H51(2, null);
        this.S = nr1J;
        this.T = str2;
        this.X = 2;
        if (AbstractC6885pb3.q(15000L, h51, this) == xu) {
            return xu;
        }
        nr1 = nr1J;
        if (nr1.B instanceof C0922Iw) {
            c3937eb1 = this.Z.P;
            if (c3937eb1 != null) {
                c3937eb1.w0();
            }
            c3937eb2 = this.Z.P;
            if (c3937eb2 != null) {
                c3937eb2.n0();
            }
            MayaForegroundService mayaForegroundService5 = this.Z;
            mayaForegroundService5.Z3(mayaForegroundService5.M5);
            MayaForegroundService mayaForegroundService6 = this.Z;
            C5911ly1[] c5911ly1Arr2 = {new C5911ly1("voice", str2)};
            mayaForegroundService6.getClass();
            strI2 = MayaForegroundService.I2("serviceDuetIdentity", c5911ly1Arr2);
            if (strI2 != null) {
                return ug2;
            }
            c3937eb3 = this.Z.P;
            if (c3937eb3 == null) {
                strI4 = "";
            } else {
                strI4 = "";
            }
            MayaForegroundService mayaForegroundService7 = this.Z;
            if (this.a0) {
                str4 = "serviceDuetInitiator";
            } else {
                str4 = "serviceDuetPeer";
            }
            mayaForegroundService7.getClass();
            strI5 = MayaForegroundService.I2(str4, new C5911ly1[0]);
            if (strI5 == null) {
                strI5 = "";
            }
            if (this.a0) {
                jf3 = nr1.B;
                if (jf3 instanceof C0922Iw) {
                    c0922Iw = (C0922Iw) jf3;
                } else {
                    c0922Iw = str3;
                }
                if (c0922Iw != 0) {
                    str3 = c6437nw5.d;
                }
                if ((str3 != null ? str3 : "").equals("agentic")) {
                    j = 5000;
                } else {
                    j = 3500;
                }
                this.S = nr1;
                this.T = strI2;
                this.U = strI3;
                this.V = strI4;
                this.W = strI5;
                this.X = 3;
                if (R03.b(j, this) == xu) {
                    return xu;
                }
                str5 = strI4;
                str6 = strI2;
                str7 = strI3;
                str8 = strI5;
                strI5 = str8;
                strI4 = str5;
                strI3 = str7;
                strI2 = str6;
                if (nr1.B instanceof C0922Iw) {
                    C3937eb1.z0(c3937eb4, AbstractC6079mb1.f("[DUET START]", strI3, strI2, strI4, strI5), false, false, 6);
                }
            } else if (nr1.B instanceof C0922Iw) {
                C3937eb1.z0(c3937eb4, AbstractC6079mb1.f("[DUET START]", strI3, strI2, strI4, strI5), false, false, 6);
            }
        }
        return ug2;
    }
}
