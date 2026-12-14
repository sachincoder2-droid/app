package defpackage;

import android.content.Context;
import com.getmaya.android.agentic.HunterSttNative;
import java.util.Collections;

/* JADX INFO: renamed from: Pe0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1578Pe0 implements InterfaceC9576ze0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;

    public /* synthetic */ C1578Pe0(int i, Object obj, Object obj2) {
        this.O = i;
        this.P = obj;
        this.Q = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object a(int i, InterfaceC4174fU interfaceC4174fU) {
        C1608Pl2 c1608Pl2;
        if (interfaceC4174fU instanceof C1608Pl2) {
            c1608Pl2 = (C1608Pl2) interfaceC4174fU;
            int i2 = c1608Pl2.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1608Pl2.T = i2 - Integer.MIN_VALUE;
            } else {
                c1608Pl2 = new C1608Pl2(this, interfaceC4174fU);
            }
        } else {
            c1608Pl2 = new C1608Pl2(this, interfaceC4174fU);
        }
        Object obj = c1608Pl2.R;
        XU xu = XU.O;
        int i3 = c1608Pl2.T;
        UG2 ug2 = UG2.a;
        if (i3 == 0) {
            Gg3.i(obj);
            if (i > 0) {
                C4696hQ1 c4696hQ1 = (C4696hQ1) this.P;
                if (!c4696hQ1.O) {
                    c4696hQ1.O = true;
                    EnumC4469ga2 enumC4469ga2 = EnumC4469ga2.O;
                    c1608Pl2.T = 1;
                    if (((InterfaceC9576ze0) this.Q).p(enumC4469ga2, c1608Pl2) == xu) {
                        return xu;
                    }
                }
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return ug2;
    }

    /* JADX WARN: Code duplicated, block: B:315:0x0564 A[PHI: r8
  0x0564: PHI (r8v20 java.lang.String) = (r8v18 java.lang.String), (r8v18 java.lang.String), (r8v18 java.lang.String), (r8v17 java.lang.String) binds: [B:317:0x056a, B:319:0x056d, B:321:0x0573, B:313:0x0561] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:31:0x007a  */
    /* JADX WARN: Code duplicated, block: B:341:0x05b1  */
    /* JADX WARN: Code duplicated, block: B:344:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:407:0x070e  */
    /* JADX WARN: Code duplicated, block: B:437:0x079a  */
    /* JADX WARN: Code duplicated, block: B:493:0x0875  */
    /* JADX WARN: Code duplicated, block: B:515:0x08d1  */
    /* JADX WARN: Code duplicated, block: B:538:0x0931  */
    /* JADX WARN: Code duplicated, block: B:540:0x0934  */
    @Override // defpackage.InterfaceC9576ze0
    public final Object p(Object obj, InterfaceC4174fU interfaceC4174fU) {
        C1474Oe0 c1474Oe0;
        boolean z;
        Object obj2;
        C1578Pe0 c1578Pe0;
        boolean z2;
        C1578Pe0 c1578Pe1;
        C1890Se0 c1890Se0;
        C1578Pe0 c1578Pe2;
        int i;
        int i2;
        C0532Fc1 c0532Fc1;
        C5194jH1 c5194jH1;
        Q72 q72;
        boolean z3;
        boolean z4;
        Object obj3 = obj;
        switch (this.O) {
            case 0:
                if (interfaceC4174fU instanceof C1474Oe0) {
                    c1474Oe0 = (C1474Oe0) interfaceC4174fU;
                    int i3 = c1474Oe0.T;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        c1474Oe0.T = i3 - Integer.MIN_VALUE;
                    } else {
                        c1474Oe0 = new C1474Oe0(this, interfaceC4174fU);
                    }
                } else {
                    c1474Oe0 = new C1474Oe0(this, interfaceC4174fU);
                }
                Object obj4 = c1474Oe0.S;
                XU xu = XU.O;
                int i4 = c1474Oe0.T;
                if (i4 != 0) {
                    if (i4 == 1) {
                        obj3 = c1474Oe0.V;
                        c1578Pe0 = c1474Oe0.R;
                        Gg3.i(obj4);
                        obj2 = obj4;
                        z = true;
                    } else {
                        if (i4 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c1578Pe1 = c1474Oe0.R;
                        Gg3.i(obj4);
                        z = true;
                    }
                    c1578Pe0 = c1578Pe1;
                    z2 = z;
                    if (z2) {
                        return UG2.a;
                    }
                    throw new C6989q(c1578Pe0);
                }
                Gg3.i(obj4);
                c1474Oe0.R = this;
                c1474Oe0.V = obj3;
                z = true;
                c1474Oe0.T = 1;
                Object objJ = ((InterfaceC0555Fi0) this.P).j(obj3, c1474Oe0);
                if (objJ == xu) {
                    return xu;
                }
                obj2 = objJ;
                c1578Pe0 = this;
                if (((Boolean) obj2).booleanValue()) {
                    InterfaceC9576ze0 interfaceC9576ze0 = (InterfaceC9576ze0) c1578Pe0.Q;
                    c1474Oe0.R = c1578Pe0;
                    c1474Oe0.V = null;
                    c1474Oe0.T = 2;
                    if (interfaceC9576ze0.p(obj3, c1474Oe0) == xu) {
                        return xu;
                    }
                    c1578Pe1 = c1578Pe0;
                    c1578Pe0 = c1578Pe1;
                    z2 = z;
                } else {
                    z2 = false;
                }
                if (z2) {
                    return UG2.a;
                }
                throw new C6989q(c1578Pe0);
            case 1:
                if (interfaceC4174fU instanceof C1890Se0) {
                    c1890Se0 = (C1890Se0) interfaceC4174fU;
                    int i5 = c1890Se0.T;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        c1890Se0.T = i5 - Integer.MIN_VALUE;
                    } else {
                        c1890Se0 = new C1890Se0(this, interfaceC4174fU);
                    }
                } else {
                    c1890Se0 = new C1890Se0(this, interfaceC4174fU);
                }
                Object objJ2 = c1890Se0.S;
                XU xu2 = XU.O;
                int i6 = c1890Se0.T;
                if (i6 == 0) {
                    Gg3.i(objJ2);
                    c1890Se0.R = this;
                    c1890Se0.V = obj3;
                    c1890Se0.T = 1;
                    objJ2 = ((InterfaceC0555Fi0) this.P).j(obj3, c1890Se0);
                    if (objJ2 == xu2) {
                        return xu2;
                    }
                    c1578Pe2 = this;
                } else {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj3 = c1890Se0.V;
                    c1578Pe2 = c1890Se0.R;
                    Gg3.i(objJ2);
                }
                if (!((Boolean) objJ2).booleanValue()) {
                    return UG2.a;
                }
                ((C5766lQ1) c1578Pe2.Q).O = obj3;
                throw new C6989q(c1578Pe2);
            case 2:
                int i7 = 0;
                InterfaceC5173jC0 interfaceC5173jC0 = (InterfaceC5173jC0) obj3;
                boolean z5 = interfaceC5173jC0 instanceof C7493rs0 ? true : interfaceC5173jC0 instanceof C7170qf0 ? true : interfaceC5173jC0 instanceof BK1;
                C2535Yj1 c2535Yj1 = (C2535Yj1) this.P;
                if (z5) {
                    c2535Yj1.a(interfaceC5173jC0);
                } else if (interfaceC5173jC0 instanceof C7761ss0) {
                    c2535Yj1.c(((C7761ss0) interfaceC5173jC0).a);
                } else if (interfaceC5173jC0 instanceof C7437rf0) {
                    c2535Yj1.c(((C7437rf0) interfaceC5173jC0).a);
                } else if (interfaceC5173jC0 instanceof CK1) {
                    c2535Yj1.c(((CK1) interfaceC5173jC0).a);
                } else if (interfaceC5173jC0 instanceof AK1) {
                    c2535Yj1.c(((AK1) interfaceC5173jC0).a);
                }
                Object[] objArr = c2535Yj1.a;
                int i8 = c2535Yj1.b;
                int i9 = 0;
                while (true) {
                    QN0 qn0 = (QN0) this.Q;
                    if (i9 >= i8) {
                        qn0.a.i(i7);
                        return UG2.a;
                    }
                    InterfaceC5173jC0 interfaceC5173jC1 = (InterfaceC5173jC0) objArr[i9];
                    if (interfaceC5173jC1 instanceof C7493rs0) {
                        qn0.getClass();
                        i7 |= 2;
                        i = 1;
                    } else {
                        if (interfaceC5173jC1 instanceof C7170qf0) {
                            qn0.getClass();
                            i = 1;
                            i2 = i7 | 1;
                        } else {
                            i = 1;
                            if (interfaceC5173jC1 instanceof BK1) {
                                qn0.getClass();
                                i2 = i7 | 4;
                            }
                        }
                        i7 = i2;
                    }
                    i9 += i;
                }
                break;
            case 3:
                if (interfaceC4174fU instanceof C0532Fc1) {
                    c0532Fc1 = (C0532Fc1) interfaceC4174fU;
                    int i10 = c0532Fc1.S;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0532Fc1.S = i10 - Integer.MIN_VALUE;
                    } else {
                        c0532Fc1 = new C0532Fc1(this, interfaceC4174fU);
                    }
                } else {
                    c0532Fc1 = new C0532Fc1(this, interfaceC4174fU);
                }
                Object obj5 = c0532Fc1.R;
                XU xu3 = XU.O;
                int i11 = c0532Fc1.S;
                if (i11 == 0) {
                    Gg3.i(obj5);
                    C4205fb1 c4205fb1 = (C4205fb1) obj3;
                    int i12 = C2195Vc1.J;
                    ((C2195Vc1) this.P).getClass();
                    C7866tF2 c7866tF2 = new C7866tF2(c4205fb1.V, c4205fb1.U, c4205fb1.n);
                    c0532Fc1.S = 1;
                    if (((InterfaceC9576ze0) this.Q).p(c7866tF2, c0532Fc1) == xu3) {
                        return xu3;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj5);
                }
                return UG2.a;
            case 4:
                C4527gn c4527gn = (C4527gn) obj3;
                UG2 ug2 = UG2.a;
                if (c4527gn != null) {
                    long j = c4527gn.a;
                    C5498kQ1 c5498kQ1 = (C5498kQ1) this.P;
                    if (j != c5498kQ1.O) {
                        c5498kQ1.O = j;
                        C2195Vc1 c2195Vc1 = (C2195Vc1) this.Q;
                        if (c2195Vc1.r) {
                            c2195Vc1.p.a(c4527gn.b, c4527gn.c, c4527gn.d);
                            if (((C2195Vc1) this.Q).t) {
                                ((C2195Vc1) this.Q).e();
                            }
                        }
                    }
                }
                return ug2;
            case 5:
                if (interfaceC4174fU instanceof C5194jH1) {
                    c5194jH1 = (C5194jH1) interfaceC4174fU;
                    int i13 = c5194jH1.S;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        c5194jH1.S = i13 - Integer.MIN_VALUE;
                    } else {
                        c5194jH1 = new C5194jH1(this, interfaceC4174fU);
                    }
                } else {
                    c5194jH1 = new C5194jH1(this, interfaceC4174fU);
                }
                Object obj6 = c5194jH1.R;
                XU xu4 = XU.O;
                int i14 = c5194jH1.S;
                if (i14 == 0) {
                    Gg3.i(obj6);
                    C7592sE0 c7592sE0 = C5730lH1.Y;
                    Boolean boolValueOf = Boolean.valueOf(((C5730lH1) this.P).r().s());
                    c5194jH1.S = 1;
                    if (((InterfaceC9576ze0) this.Q).p(boolValueOf, c5194jH1) == xu4) {
                        return xu4;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj6);
                }
                return UG2.a;
            case 6:
                InterfaceC5173jC0 interfaceC5173jC2 = (InterfaceC5173jC0) obj3;
                boolean z6 = interfaceC5173jC2 instanceof BK1;
                AbstractC3381cW1 abstractC3381cW1 = (AbstractC3381cW1) this.P;
                if (z6) {
                    BK1 bk1 = (BK1) interfaceC5173jC2;
                    C5012ic c5012ic = (C5012ic) abstractC3381cW1;
                    ZV1 zv1A = c5012ic.V;
                    if (zv1A == null) {
                        zv1A = AbstractC5522kW1.a(c5012ic.U);
                        c5012ic.V = zv1A;
                    }
                    C3114bW1 c3114bW1A = zv1A.a(c5012ic);
                    c3114bW1A.b(bk1, c5012ic.Q, c5012ic.Y, c5012ic.Z, ((C8427vM) c5012ic.S.getValue()).a, ((OV1) c5012ic.T.getValue()).d, c5012ic.a0);
                    c5012ic.W.setValue(c3114bW1A);
                } else if (interfaceC5173jC2 instanceof CK1) {
                    BK1 bk2 = ((CK1) interfaceC5173jC2).a;
                    C3114bW1 c3114bW1 = (C3114bW1) ((C5012ic) abstractC3381cW1).W.getValue();
                    if (c3114bW1 != null) {
                        c3114bW1.d();
                    }
                } else if (interfaceC5173jC2 instanceof AK1) {
                    BK1 bk3 = ((AK1) interfaceC5173jC2).a;
                    C3114bW1 c3114bW2 = (C3114bW1) ((C5012ic) abstractC3381cW1).W.getValue();
                    if (c3114bW2 != null) {
                        c3114bW2.d();
                    }
                } else {
                    abstractC3381cW1.P.l(interfaceC5173jC2, (WU) this.Q);
                }
                return UG2.a;
            case 7:
                InterfaceC5173jC0 interfaceC5173jC3 = (InterfaceC5173jC0) obj3;
                boolean z7 = interfaceC5173jC3 instanceof DK1;
                AbstractC4452gW1 abstractC4452gW1 = (AbstractC4452gW1) this.P;
                if (!z7) {
                    TR tr = abstractC4452gW1.g0;
                    if (tr == null) {
                        tr = new TR(abstractC4452gW1.c0, abstractC4452gW1.f0);
                        B53.a(abstractC4452gW1);
                        abstractC4452gW1.g0 = tr;
                    }
                    tr.l(interfaceC5173jC3, (WU) this.Q);
                } else if (abstractC4452gW1.j0) {
                    abstractC4452gW1.S0((DK1) interfaceC5173jC3);
                } else {
                    abstractC4452gW1.k0.a(interfaceC5173jC3);
                }
                return UG2.a;
            case 8:
                long j2 = ((C1935Sp1) obj3).a;
                C2505Yc c2505Yc = (C2505Yc) this.P;
                boolean zG = R73.g(((C1935Sp1) c2505Yc.d()).a);
                UG2 ug3 = UG2.a;
                if (zG && R73.g(j2) && C1935Sp1.f(((C1935Sp1) c2505Yc.d()).a) != C1935Sp1.f(j2)) {
                    AbstractC5030if3.f((WU) this.Q, null, 0, new C5936m32(c2505Yc, j2, null), 3);
                    return ug3;
                }
                Object objE = c2505Yc.e(interfaceC4174fU, new C1935Sp1(j2));
                return objE == XU.O ? objE : ug3;
            case 9:
                if (interfaceC4174fU instanceof Q72) {
                    q72 = (Q72) interfaceC4174fU;
                    int i15 = q72.S;
                    if ((i15 & Integer.MIN_VALUE) != 0) {
                        q72.S = i15 - Integer.MIN_VALUE;
                    } else {
                        q72 = new Q72(this, interfaceC4174fU);
                    }
                } else {
                    q72 = new Q72(this, interfaceC4174fU);
                }
                Object obj7 = q72.R;
                XU xu5 = XU.O;
                int i16 = q72.S;
                if (i16 == 0) {
                    Gg3.i(obj7);
                    C3179bk1 c3179bk1 = (C3179bk1) obj3;
                    S72 s72 = (S72) this.P;
                    String strF = s72.f();
                    String str = (String) c3179bk1.c(S72.j);
                    if (str == null) {
                        str = S72.O0;
                    }
                    String str2 = str;
                    String str3 = (String) c3179bk1.c(S72.k);
                    if (str3 == null) {
                        str3 = "gemini-3.8-flash, gemini-3.5-flash-lite, gemini-2.5-flash-lite";
                    }
                    String str4 = str3;
                    String str5 = (String) c3179bk1.c(S72.i);
                    if (str5 == null) {
                        str5 = "Aoede";
                    }
                    String str6 = str5;
                    String str7 = (String) c3179bk1.c(S72.X);
                    String str8 = str7 == null ? "" : str7;
                    String str9 = (String) c3179bk1.c(S72.Y);
                    String str10 = str9 == null ? "" : str9;
                    String str11 = (String) c3179bk1.c(S72.Z);
                    String str12 = str11 == null ? "" : str11;
                    String str13 = (String) c3179bk1.c(S72.l);
                    String str14 = str13 == null ? "" : str13;
                    String str15 = (String) c3179bk1.c(S72.m);
                    String str16 = str15 == null ? "" : str15;
                    C3809e62 c3809e62 = S72.g;
                    String str17 = (String) c3179bk1.c(S72.n);
                    c3809e62.getClass();
                    String strI = C3809e62.i(str17);
                    Boolean bool = (Boolean) c3179bk1.c(S72.o);
                    boolean zBooleanValue = bool != null ? bool.booleanValue() : true;
                    String str18 = (String) c3179bk1.c(S72.q);
                    String str19 = str18 == null ? "" : str18;
                    String strD = s72.D("youtube_api_key");
                    if (strD == null) {
                        strD = "";
                    }
                    String strH = C3809e62.h(strD);
                    if (strH.length() == 0) {
                        strH = AbstractC7291r63.d("fthYG5dxGtcglQevMLS2UXDnYwmhWQfgKeAcrCnS8VsS5GEirUYH");
                    }
                    String str20 = strH;
                    String str21 = (String) c3179bk1.c(S72.r);
                    if (str21 == null) {
                        str21 = "maya";
                    }
                    String str22 = str21;
                    Boolean bool2 = (Boolean) c3179bk1.c(S72.s);
                    boolean zBooleanValue2 = bool2 != null ? bool2.booleanValue() : false;
                    Integer num = (Integer) c3179bk1.c(S72.t);
                    int iIntValue = num != null ? num.intValue() : 0;
                    Boolean bool3 = (Boolean) c3179bk1.c(S72.u);
                    boolean zBooleanValue3 = bool3 != null ? bool3.booleanValue() : false;
                    Long l = (Long) c3179bk1.c(S72.w);
                    long jLongValue = l != null ? l.longValue() : 0L;
                    Boolean bool4 = (Boolean) c3179bk1.c(S72.x);
                    boolean zBooleanValue4 = bool4 != null ? bool4.booleanValue() : false;
                    Integer num2 = (Integer) c3179bk1.c(S72.v);
                    int iIntValue2 = num2 != null ? num2.intValue() : 0;
                    Boolean bool5 = (Boolean) c3179bk1.c(S72.y);
                    boolean zBooleanValue5 = bool5 != null ? bool5.booleanValue() : false;
                    Boolean bool6 = (Boolean) c3179bk1.c(S72.z);
                    boolean zBooleanValue6 = bool6 != null ? bool6.booleanValue() : true;
                    Integer num3 = (Integer) c3179bk1.c(S72.A);
                    int iIntValue3 = num3 != null ? num3.intValue() : 8;
                    Boolean bool7 = (Boolean) c3179bk1.c(S72.B);
                    boolean zBooleanValue7 = bool7 != null ? bool7.booleanValue() : true;
                    Boolean bool8 = (Boolean) c3179bk1.c(S72.F);
                    boolean zBooleanValue8 = bool8 != null ? bool8.booleanValue() : true;
                    Boolean bool9 = (Boolean) c3179bk1.c(S72.G);
                    boolean zBooleanValue9 = bool9 != null ? bool9.booleanValue() : true;
                    String strH2 = s72.h();
                    String strK = s72.k();
                    String strD2 = s72.D("maps_api_key");
                    String string = strD2 != null ? AbstractC5868ln2.s0(strD2).toString() : null;
                    if (string == null) {
                        string = "";
                    }
                    if (string.length() == 0) {
                        string = s72.f();
                    }
                    String str23 = string;
                    String strD3 = s72.D("tavily_api_key");
                    String string2 = strD3 != null ? AbstractC5868ln2.s0(strD3).toString() : null;
                    String str24 = string2 == null ? "" : string2;
                    String strD4 = s72.D("brave_api_key");
                    String string3 = strD4 != null ? AbstractC5868ln2.s0(strD4).toString() : null;
                    String str25 = string3 == null ? "" : string3;
                    String strD5 = s72.D("serpapi_api_key");
                    String string4 = strD5 != null ? AbstractC5868ln2.s0(strD5).toString() : null;
                    String str26 = string4 == null ? "" : string4;
                    String strD6 = s72.D("search_provider");
                    if (strD6 == null) {
                        strD6 = "";
                    }
                    if (AbstractC8011tn2.o(strD6)) {
                        strD6 = "auto";
                    }
                    String str27 = strD6;
                    String str28 = (String) c3179bk1.c(S72.S);
                    String str29 = str28 == null ? "" : str28;
                    String str30 = (String) c3179bk1.c(S72.T);
                    String str31 = str30 == null ? "" : str30;
                    String str32 = (String) c3179bk1.c(S72.U);
                    String str33 = str32 == null ? "" : str32;
                    Boolean bool10 = (Boolean) c3179bk1.c(S72.W);
                    boolean zBooleanValue10 = bool10 != null ? bool10.booleanValue() : true;
                    String str34 = (String) c3179bk1.c(S72.f0);
                    String str35 = str34 == null ? "" : str34;
                    String str36 = (String) c3179bk1.c(S72.g0);
                    String str37 = str36 == null ? "" : str36;
                    String str38 = (String) c3179bk1.c(S72.h0);
                    String str39 = str38 == null ? "" : str38;
                    Boolean bool11 = (Boolean) c3179bk1.c(S72.i0);
                    boolean zBooleanValue11 = bool11 != null ? bool11.booleanValue() : false;
                    String str40 = (String) c3179bk1.c(S72.j0);
                    String str41 = str40 == null ? "" : str40;
                    Integer num4 = (Integer) c3179bk1.c(S72.k0);
                    int i17 = AbstractC9316yf3.i(num4 != null ? num4.intValue() : 190, 120, 300);
                    String str42 = (String) c3179bk1.c(S72.l0);
                    String str43 = str42 == null ? "" : str42;
                    String str44 = (String) c3179bk1.c(S72.m0);
                    String str45 = str44 == null ? "" : str44;
                    Integer num5 = (Integer) c3179bk1.c(S72.n0);
                    int i18 = AbstractC9316yf3.i(num5 != null ? num5.intValue() : 100, 50, 150);
                    Boolean bool12 = (Boolean) c3179bk1.c(S72.o0);
                    boolean zBooleanValue12 = bool12 != null ? bool12.booleanValue() : true;
                    Integer num6 = (Integer) c3179bk1.c(S72.p0);
                    int i19 = AbstractC9316yf3.i(num6 != null ? num6.intValue() : 190, 100, 340);
                    Boolean bool13 = (Boolean) c3179bk1.c(S72.q0);
                    boolean zBooleanValue13 = bool13 != null ? bool13.booleanValue() : false;
                    Boolean bool14 = (Boolean) c3179bk1.c(S72.r0);
                    boolean zBooleanValue14 = bool14 != null ? bool14.booleanValue() : false;
                    Boolean bool15 = (Boolean) c3179bk1.c(S72.s0);
                    boolean zBooleanValue15 = bool15 != null ? bool15.booleanValue() : false;
                    Boolean bool16 = (Boolean) c3179bk1.c(S72.t0);
                    boolean zBooleanValue16 = bool16 != null ? bool16.booleanValue() : true;
                    C3066bK1 c3066bK1 = S72.u0;
                    String str46 = (String) c3179bk1.c(c3066bK1);
                    String str47 = str46 == null ? "hinglish" : str46;
                    String str48 = (String) c3179bk1.c(S72.v0);
                    if (str48 == null) {
                        str48 = "91";
                    }
                    String str49 = str48;
                    String str50 = (String) c3179bk1.c(S72.w0);
                    String str51 = str50 == null ? "" : str50;
                    Boolean bool17 = (Boolean) c3179bk1.c(S72.x0);
                    boolean zBooleanValue17 = bool17 != null ? bool17.booleanValue() : true;
                    String str52 = (String) c3179bk1.c(S72.y0);
                    if (str52 == null) {
                        str52 = S72.M0;
                    }
                    String str53 = str52;
                    String str54 = (String) c3179bk1.c(S72.z0);
                    if (str54 == null) {
                        str54 = "normal";
                    }
                    String str55 = str54;
                    Boolean bool18 = (Boolean) c3179bk1.c(S72.A0);
                    boolean zBooleanValue18 = bool18 != null ? bool18.booleanValue() : true;
                    Boolean bool19 = (Boolean) c3179bk1.c(S72.H);
                    boolean zBooleanValue19 = bool19 != null ? bool19.booleanValue() : false;
                    String str56 = (String) c3179bk1.c(S72.I);
                    if (str56 == null) {
                        str56 = "BALANCED";
                    }
                    String str57 = str56;
                    Integer num7 = (Integer) c3179bk1.c(S72.J);
                    int iIntValue4 = num7 != null ? num7.intValue() : 20;
                    Boolean bool20 = (Boolean) c3179bk1.c(S72.K);
                    boolean zBooleanValue20 = bool20 != null ? bool20.booleanValue() : true;
                    Boolean bool21 = (Boolean) c3179bk1.c(S72.L);
                    boolean zBooleanValue21 = bool21 != null ? bool21.booleanValue() : true;
                    Boolean bool22 = (Boolean) c3179bk1.c(S72.M);
                    boolean zBooleanValue22 = bool22 != null ? bool22.booleanValue() : true;
                    Boolean bool23 = (Boolean) c3179bk1.c(S72.N);
                    boolean zBooleanValue23 = bool23 != null ? bool23.booleanValue() : false;
                    Boolean bool24 = (Boolean) c3179bk1.c(S72.O);
                    boolean zBooleanValue24 = bool24 != null ? bool24.booleanValue() : false;
                    Boolean bool25 = (Boolean) c3179bk1.c(S72.P);
                    if (bool25 != null ? bool25.booleanValue() : false) {
                        Context context = s72.a;
                        String str58 = (String) c3179bk1.c(c3066bK1);
                        C3809e62 c3809e63 = S72.g;
                        String str59 = str58 != null ? str58 : "hinglish";
                        c3809e63.getClass();
                        QH0 qh0G = C3809e62.g(str59);
                        String str60 = qh0G.c;
                        String str61 = qh0G.g;
                        if (str61 == null || AbstractC8011tn2.o(str61)) {
                            str61 = "hi-IN";
                            if (qh0G.e || str60 == null || AbstractC8011tn2.o(str60)) {
                                str60 = str61;
                            }
                        } else {
                            str60 = str61;
                        }
                        if (AbstractC1123Ku0.g(str60.equalsIgnoreCase("en-IN") ? Collections.singletonList("en-IN") : AbstractC6820pM.i(str60, "en-IN"))) {
                            if (!C7191qj1.U) {
                                boolean z8 = HunterSttNative.INSTANCE.getAvailable() && C0083Au0.o.g(context);
                                if (z8) {
                                    C7191qj1.U = true;
                                }
                                if (!z8) {
                                    z4 = false;
                                }
                            }
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (z4) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                    } else {
                        z3 = false;
                    }
                    Boolean bool26 = (Boolean) c3179bk1.c(S72.Q);
                    boolean zBooleanValue25 = bool26 != null ? bool26.booleanValue() : false;
                    String str62 = (String) c3179bk1.c(S72.R);
                    C4205fb1 c4205fb2 = new C4205fb1(strF, str2, str4, str6, str8, str10, str12, str14, str16, strI, zBooleanValue, str19, str20, str22, zBooleanValue2, iIntValue, zBooleanValue3, jLongValue, zBooleanValue4, iIntValue2, zBooleanValue5, zBooleanValue6, iIntValue3, zBooleanValue7, zBooleanValue8, zBooleanValue9, strH2, strK, str23, str24, str25, str26, str27, str29, str31, str33, zBooleanValue10, str35, str41, i17, str43, str45, i18, zBooleanValue12, i19, zBooleanValue13, str37, str39, zBooleanValue11, zBooleanValue14, zBooleanValue15, zBooleanValue16, str47, str49, str51, zBooleanValue17, str53, str55, zBooleanValue18, zBooleanValue19, str57, iIntValue4, zBooleanValue20, zBooleanValue21, zBooleanValue22, zBooleanValue23, zBooleanValue24, z3, zBooleanValue25, str62 == null ? "" : str62);
                    q72.S = 1;
                    if (((InterfaceC9576ze0) this.Q).p(c4205fb2, q72) == xu5) {
                        return xu5;
                    }
                } else {
                    if (i16 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj7);
                }
                return UG2.a;
            case 10:
                return a(((Number) obj3).intValue(), interfaceC4174fU);
            case 11:
                InterfaceC5173jC0 interfaceC5173jC4 = (InterfaceC5173jC0) obj3;
                boolean z9 = interfaceC5173jC4 instanceof BK1;
                C5230jQ1 c5230jQ1 = (C5230jQ1) this.P;
                if (z9) {
                    c5230jQ1.O++;
                } else if ((interfaceC5173jC4 instanceof CK1) || (interfaceC5173jC4 instanceof AK1)) {
                    c5230jQ1.O--;
                }
                boolean z10 = c5230jQ1.O > 0;
                DB2 db2 = (DB2) this.Q;
                if (db2.d0 != z10) {
                    db2.d0 = z10;
                    Ug3.d(db2);
                }
                return UG2.a;
            default:
                ((InterfaceC1212Lq1) this.P).b((C9006xW2) this.Q, (AbstractC6844pS) obj3);
                return UG2.a;
        }
    }

    public /* synthetic */ C1578Pe0(InterfaceC9576ze0 interfaceC9576ze0, Object obj, int i) {
        this.O = i;
        this.Q = interfaceC9576ze0;
        this.P = obj;
    }
}
