package defpackage;

import android.content.Context;
import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: bb3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3137bb3 {
    public static C6986pz0 a;

    /* JADX WARN: Code duplicated, block: B:101:0x025b  */
    /* JADX WARN: Code duplicated, block: B:103:0x026c  */
    /* JADX WARN: Code duplicated, block: B:104:0x026e  */
    /* JADX WARN: Code duplicated, block: B:107:0x0275 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:108:0x0277  */
    /* JADX WARN: Code duplicated, block: B:111:0x028b  */
    /* JADX WARN: Code duplicated, block: B:113:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:115:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:118:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:121:0x02da  */
    /* JADX WARN: Code duplicated, block: B:126:0x032a  */
    /* JADX WARN: Code duplicated, block: B:128:0x0339  */
    /* JADX WARN: Code duplicated, block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x003e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0043  */
    /* JADX WARN: Code duplicated, block: B:27:0x0047  */
    /* JADX WARN: Code duplicated, block: B:29:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0052  */
    /* JADX WARN: Code duplicated, block: B:34:0x005f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0072  */
    /* JADX WARN: Code duplicated, block: B:40:0x0077  */
    /* JADX WARN: Code duplicated, block: B:41:0x007a  */
    /* JADX WARN: Code duplicated, block: B:43:0x007e  */
    /* JADX WARN: Code duplicated, block: B:44:0x0081  */
    /* JADX WARN: Code duplicated, block: B:47:0x009d  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:53:0x0103  */
    /* JADX WARN: Code duplicated, block: B:56:0x013b  */
    /* JADX WARN: Code duplicated, block: B:58:0x0142  */
    /* JADX WARN: Code duplicated, block: B:59:0x0146  */
    /* JADX WARN: Code duplicated, block: B:62:0x0159  */
    /* JADX WARN: Code duplicated, block: B:64:0x0167  */
    /* JADX WARN: Code duplicated, block: B:67:0x017e  */
    /* JADX WARN: Code duplicated, block: B:69:0x0182 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x0184  */
    /* JADX WARN: Code duplicated, block: B:72:0x0187  */
    /* JADX WARN: Code duplicated, block: B:74:0x0194  */
    /* JADX WARN: Code duplicated, block: B:76:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:77:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:80:0x01ae A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:81:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:84:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:86:0x01da  */
    /* JADX WARN: Code duplicated, block: B:88:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:89:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:92:0x0202 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:93:0x0204  */
    /* JADX WARN: Code duplicated, block: B:96:0x0219  */
    /* JADX WARN: Code duplicated, block: B:99:0x022f  */
    public static final void a(InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC3170bi1 interfaceC3170bi1, String str, InterfaceC0035Ai0 interfaceC0035Ai0, boolean z, C7639sQ c7639sQ, int i, int i2) {
        int i3;
        String str2;
        int i4;
        InterfaceC0035Ai0 interfaceC0035Ai1;
        int i5;
        int i6;
        C2527Yh1 c2527Yh1;
        String str3;
        InterfaceC0035Ai0 interfaceC0035Ai2;
        Context applicationContext;
        Object objQ;
        C6536oI c6536oI;
        C5303jh c5303jh;
        Object objI;
        InterfaceC6123mk1 interfaceC6123mk1;
        Object objQ2;
        InterfaceC2611Zc1 interfaceC2611Zc1E;
        int i7;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        C4643hD0 c4643hD0;
        MP mp;
        int iOrdinal;
        Object objG;
        Object objI2;
        Object objI3;
        C7639sQ c7639sQ2;
        InterfaceC3170bi1 interfaceC3170bi2;
        String str4;
        InterfaceC0035Ai0 interfaceC0035Ai3;
        boolean z2;
        boolean z3;
        Object objQ3;
        Object objI4;
        boolean z4;
        Object objQ4;
        Object objI5;
        Object objI6;
        boolean z5;
        Object objQ5;
        Object objI7;
        BO1 bo1V;
        c7639sQ.d0(-797705497);
        if ((i & 14) == 0) {
            i3 = (c7639sQ.i(interfaceC0139Bi0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i8 = i3 | 48;
        int i9 = i2 & 4;
        if (i9 == 0) {
            if ((i & 896) == 0) {
                str2 = str;
                i8 |= c7639sQ.g(str2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 7168) == 0) {
                    interfaceC0035Ai1 = interfaceC0035Ai0;
                    if (c7639sQ.i(interfaceC0035Ai1)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i8 |= i5;
                }
                i6 = i8 | 24576;
                if ((46811 & i6) == 9362 || !c7639sQ.F()) {
                    c2527Yh1 = C2527Yh1.b;
                    if (i9 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    if (i4 != 0) {
                        interfaceC0035Ai2 = null;
                    } else {
                        interfaceC0035Ai2 = interfaceC0035Ai1;
                    }
                    applicationContext = ((Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b)).getApplicationContext();
                    c7639sQ.b0(-689162063);
                    objQ = c7639sQ.Q();
                    c6536oI = C6300nQ.a;
                    if (objQ == c6536oI) {
                        objQ = C5303jh.b.m(applicationContext);
                        c7639sQ.l0(objQ);
                    }
                    c5303jh = (C5303jh) objQ;
                    objI = AbstractC9355yo2.i(-689160335, c7639sQ, false);
                    if (objI == c6536oI) {
                        objI = T03.h(EnumC1695Qh1.O, H53.Y);
                        c7639sQ.l0(objI);
                    }
                    interfaceC6123mk1 = (InterfaceC6123mk1) objI;
                    c7639sQ.r(false);
                    FillElement fillElement = d.c;
                    C4506gi c4506gi = C4506gi.a;
                    c4506gi.a();
                    C8427vM c8427vM = new C8427vM(C4506gi.c().f);
                    c4506gi.a();
                    InterfaceC3170bi1 interfaceC3170bi1A = a.a(fillElement, C0675Gm0.d0(AbstractC6820pM.i(c8427vM, new C8427vM(C4506gi.c().s)), 0.0f, 0.0f, 14), null, 6);
                    c7639sQ.b0(-689152269);
                    objQ2 = c7639sQ.Q();
                    if (objQ2 == c6536oI) {
                        objQ2 = AbstractC1329Mu.a(c7639sQ);
                    }
                    c7639sQ.r(false);
                    InterfaceC3170bi1 interfaceC3170bi1D = a.d(interfaceC3170bi1A, (C1703Qj1) objQ2, null, false, null, null, C7792t.p0, 28);
                    interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
                    i7 = c7639sQ.P;
                    ab1N = c7639sQ.n();
                    interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D);
                    InterfaceC5228jQ.g.getClass();
                    c4643hD0 = C4962iQ.b;
                    if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD0);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E);
                    Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                    mp = C4962iQ.g;
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i7))) {
                        AbstractC6494o8.n(i7, c7639sQ, i7, mp);
                    }
                    Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                    iOrdinal = ((EnumC1695Qh1) interfaceC6123mk1.getValue()).ordinal();
                    if (iOrdinal != 0) {
                        if (iOrdinal == 1) {
                            c7639sQ.b0(-288531322);
                            c7639sQ.b0(-288530174);
                            if ((i6 & 14) == 4) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            objQ3 = c7639sQ.Q();
                            if (z3 || objQ3 == c6536oI) {
                                objQ3 = new C4863i3(4, interfaceC0139Bi0);
                                c7639sQ.l0(objQ3);
                            }
                            InterfaceC0035Ai0 interfaceC0035Ai4 = (InterfaceC0035Ai0) objQ3;
                            objI4 = AbstractC9355yo2.i(-288528578, c7639sQ, false);
                            if (objI4 == c6536oI) {
                                objI4 = new r(interfaceC6123mk1, 11);
                                c7639sQ.l0(objI4);
                            }
                            c7639sQ.r(false);
                            h(interfaceC0035Ai4, (InterfaceC0035Ai0) objI4, c7639sQ, 48);
                            c7639sQ.r(false);
                        } else if (iOrdinal == 2) {
                            c7639sQ.b0(-355149537);
                            String strI = AbstractC5952m63.i(R.string.settings_safety_applock_what_maya, c7639sQ);
                            String strI2 = AbstractC5952m63.i(R.string.settings_safety_applock_use_maya_pin, c7639sQ);
                            c7639sQ.b0(-288544575);
                            if ((i6 & 14) == 4) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            objQ4 = c7639sQ.Q();
                            if (z4 || objQ4 == c6536oI) {
                                objQ4 = new C4863i3(2, interfaceC0139Bi0);
                                c7639sQ.l0(objQ4);
                            }
                            InterfaceC0035Ai0 interfaceC0035Ai5 = (InterfaceC0035Ai0) objQ4;
                            objI5 = AbstractC9355yo2.i(-288542946, c7639sQ, false);
                            if (objI5 == c6536oI) {
                                objI5 = new r(interfaceC6123mk1, 8);
                                c7639sQ.l0(objI5);
                            }
                            InterfaceC0035Ai0 interfaceC0035Ai6 = (InterfaceC0035Ai0) objI5;
                            objI6 = AbstractC9355yo2.i(-288541410, c7639sQ, false);
                            if (objI6 == c6536oI) {
                                objI6 = new r(interfaceC6123mk1, 9);
                                c7639sQ.l0(objI6);
                            }
                            c7639sQ.r(false);
                            AbstractC0419Ea0.a(strI, "all", interfaceC0035Ai5, interfaceC0035Ai6, null, str3, (InterfaceC0035Ai0) objI6, strI2, c7639sQ, (458752 & (i6 << 9)) | 1575984, 16);
                            c7639sQ.r(false);
                        } else if (iOrdinal != 3) {
                            c7639sQ.b0(-354030313);
                            c7639sQ.r(false);
                        } else {
                            c7639sQ.b0(-288536401);
                            c7639sQ.b0(-288535067);
                            if ((i6 & 14) == 4) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            objQ5 = c7639sQ.Q();
                            if (z5 || objQ5 == c6536oI) {
                                objQ5 = new C4863i3(3, interfaceC0139Bi0);
                                c7639sQ.l0(objQ5);
                            }
                            InterfaceC0035Ai0 interfaceC0035Ai7 = (InterfaceC0035Ai0) objQ5;
                            objI7 = AbstractC9355yo2.i(-288533378, c7639sQ, false);
                            if (objI7 == c6536oI) {
                                objI7 = new r(interfaceC6123mk1, 10);
                                c7639sQ.l0(objI7);
                            }
                            c7639sQ.r(false);
                            Kf3.b(interfaceC0035Ai7, (InterfaceC0035Ai0) objI7, c7639sQ, 48);
                            c7639sQ.r(false);
                        }
                        c7639sQ2 = c7639sQ;
                    } else {
                        objG = AbstractC6494o8.g(-288526353, -288520800, c7639sQ);
                        if (objG == c6536oI) {
                            objG = new r(interfaceC6123mk1, 12);
                            c7639sQ.l0(objG);
                        }
                        InterfaceC0035Ai0 interfaceC0035Ai8 = (InterfaceC0035Ai0) objG;
                        objI2 = AbstractC9355yo2.i(-288519265, c7639sQ, false);
                        if (objI2 == c6536oI) {
                            objI2 = new r(interfaceC6123mk1, 13);
                            c7639sQ.l0(objI2);
                        }
                        InterfaceC0035Ai0 interfaceC0035Ai9 = (InterfaceC0035Ai0) objI2;
                        objI3 = AbstractC9355yo2.i(-288517694, c7639sQ, false);
                        if (objI3 == c6536oI) {
                            objI3 = new r(interfaceC6123mk1, 7);
                            c7639sQ.l0(objI3);
                        }
                        c7639sQ.r(false);
                        c7639sQ2 = c7639sQ;
                        d(c5303jh, str3, true, interfaceC0139Bi0, interfaceC0035Ai8, interfaceC0035Ai9, (InterfaceC0035Ai0) objI3, interfaceC0035Ai2, c7639sQ, ((i6 >> 3) & 112) | 1794056 | ((i6 >> 6) & 896) | ((i6 << 9) & 7168) | ((i6 << 12) & 29360128));
                        c7639sQ2.r(false);
                    }
                    c7639sQ2.r(true);
                    interfaceC3170bi2 = c2527Yh1;
                    str4 = str3;
                    interfaceC0035Ai3 = interfaceC0035Ai2;
                    z2 = true;
                } else {
                    c7639sQ.V();
                    interfaceC3170bi2 = interfaceC3170bi1;
                    z2 = z;
                    str4 = str2;
                    interfaceC0035Ai3 = interfaceC0035Ai1;
                }
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C0962Jg(interfaceC0139Bi0, interfaceC3170bi2, str4, interfaceC0035Ai3, z2, i, i2);
                }
            }
            i8 |= 3072;
            interfaceC0035Ai1 = interfaceC0035Ai0;
            i6 = i8 | 24576;
            if ((46811 & i6) == 9362) {
                c2527Yh1 = C2527Yh1.b;
                if (i9 != 0) {
                    str3 = null;
                } else {
                    str3 = str2;
                }
                if (i4 != 0) {
                    interfaceC0035Ai2 = null;
                } else {
                    interfaceC0035Ai2 = interfaceC0035Ai1;
                }
                applicationContext = ((Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b)).getApplicationContext();
                c7639sQ.b0(-689162063);
                objQ = c7639sQ.Q();
                c6536oI = C6300nQ.a;
                if (objQ == c6536oI) {
                    objQ = C5303jh.b.m(applicationContext);
                    c7639sQ.l0(objQ);
                }
                c5303jh = (C5303jh) objQ;
                objI = AbstractC9355yo2.i(-689160335, c7639sQ, false);
                if (objI == c6536oI) {
                    objI = T03.h(EnumC1695Qh1.O, H53.Y);
                    c7639sQ.l0(objI);
                }
                interfaceC6123mk1 = (InterfaceC6123mk1) objI;
                c7639sQ.r(false);
                FillElement fillElement2 = d.c;
                C4506gi c4506gi2 = C4506gi.a;
                c4506gi2.a();
                C8427vM c8427vM2 = new C8427vM(C4506gi.c().f);
                c4506gi2.a();
                InterfaceC3170bi1 interfaceC3170bi1A2 = a.a(fillElement2, C0675Gm0.d0(AbstractC6820pM.i(c8427vM2, new C8427vM(C4506gi.c().s)), 0.0f, 0.0f, 14), null, 6);
                c7639sQ.b0(-689152269);
                objQ2 = c7639sQ.Q();
                if (objQ2 == c6536oI) {
                    objQ2 = AbstractC1329Mu.a(c7639sQ);
                }
                c7639sQ.r(false);
                InterfaceC3170bi1 interfaceC3170bi1D2 = a.d(interfaceC3170bi1A2, (C1703Qj1) objQ2, null, false, null, null, C7792t.p0, 28);
                interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
                i7 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D2);
                InterfaceC5228jQ.g.getClass();
                c4643hD0 = C4962iQ.b;
                if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E);
                Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                mp = C4962iQ.g;
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i7, c7639sQ, i7, mp);
                } else {
                    AbstractC6494o8.n(i7, c7639sQ, i7, mp);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                iOrdinal = ((EnumC1695Qh1) interfaceC6123mk1.getValue()).ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal == 1) {
                        c7639sQ.b0(-288531322);
                        c7639sQ.b0(-288530174);
                        if ((i6 & 14) == 4) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        objQ3 = c7639sQ.Q();
                        if (z3) {
                            objQ3 = new C4863i3(4, interfaceC0139Bi0);
                            c7639sQ.l0(objQ3);
                        } else {
                            objQ3 = new C4863i3(4, interfaceC0139Bi0);
                            c7639sQ.l0(objQ3);
                        }
                        InterfaceC0035Ai0 interfaceC0035Ai10 = (InterfaceC0035Ai0) objQ3;
                        objI4 = AbstractC9355yo2.i(-288528578, c7639sQ, false);
                        if (objI4 == c6536oI) {
                            objI4 = new r(interfaceC6123mk1, 11);
                            c7639sQ.l0(objI4);
                        }
                        c7639sQ.r(false);
                        h(interfaceC0035Ai10, (InterfaceC0035Ai0) objI4, c7639sQ, 48);
                        c7639sQ.r(false);
                    } else if (iOrdinal == 2) {
                        c7639sQ.b0(-355149537);
                        String strI3 = AbstractC5952m63.i(R.string.settings_safety_applock_what_maya, c7639sQ);
                        String strI4 = AbstractC5952m63.i(R.string.settings_safety_applock_use_maya_pin, c7639sQ);
                        c7639sQ.b0(-288544575);
                        if ((i6 & 14) == 4) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        objQ4 = c7639sQ.Q();
                        if (z4) {
                            objQ4 = new C4863i3(2, interfaceC0139Bi0);
                            c7639sQ.l0(objQ4);
                        } else {
                            objQ4 = new C4863i3(2, interfaceC0139Bi0);
                            c7639sQ.l0(objQ4);
                        }
                        InterfaceC0035Ai0 interfaceC0035Ai11 = (InterfaceC0035Ai0) objQ4;
                        objI5 = AbstractC9355yo2.i(-288542946, c7639sQ, false);
                        if (objI5 == c6536oI) {
                            objI5 = new r(interfaceC6123mk1, 8);
                            c7639sQ.l0(objI5);
                        }
                        InterfaceC0035Ai0 interfaceC0035Ai12 = (InterfaceC0035Ai0) objI5;
                        objI6 = AbstractC9355yo2.i(-288541410, c7639sQ, false);
                        if (objI6 == c6536oI) {
                            objI6 = new r(interfaceC6123mk1, 9);
                            c7639sQ.l0(objI6);
                        }
                        c7639sQ.r(false);
                        AbstractC0419Ea0.a(strI3, "all", interfaceC0035Ai11, interfaceC0035Ai12, null, str3, (InterfaceC0035Ai0) objI6, strI4, c7639sQ, (458752 & (i6 << 9)) | 1575984, 16);
                        c7639sQ.r(false);
                    } else if (iOrdinal != 3) {
                        c7639sQ.b0(-354030313);
                        c7639sQ.r(false);
                    } else {
                        c7639sQ.b0(-288536401);
                        c7639sQ.b0(-288535067);
                        if ((i6 & 14) == 4) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        objQ5 = c7639sQ.Q();
                        if (z5) {
                            objQ5 = new C4863i3(3, interfaceC0139Bi0);
                            c7639sQ.l0(objQ5);
                        } else {
                            objQ5 = new C4863i3(3, interfaceC0139Bi0);
                            c7639sQ.l0(objQ5);
                        }
                        InterfaceC0035Ai0 interfaceC0035Ai13 = (InterfaceC0035Ai0) objQ5;
                        objI7 = AbstractC9355yo2.i(-288533378, c7639sQ, false);
                        if (objI7 == c6536oI) {
                            objI7 = new r(interfaceC6123mk1, 10);
                            c7639sQ.l0(objI7);
                        }
                        c7639sQ.r(false);
                        Kf3.b(interfaceC0035Ai13, (InterfaceC0035Ai0) objI7, c7639sQ, 48);
                        c7639sQ.r(false);
                    }
                    c7639sQ2 = c7639sQ;
                } else {
                    objG = AbstractC6494o8.g(-288526353, -288520800, c7639sQ);
                    if (objG == c6536oI) {
                        objG = new r(interfaceC6123mk1, 12);
                        c7639sQ.l0(objG);
                    }
                    InterfaceC0035Ai0 interfaceC0035Ai14 = (InterfaceC0035Ai0) objG;
                    objI2 = AbstractC9355yo2.i(-288519265, c7639sQ, false);
                    if (objI2 == c6536oI) {
                        objI2 = new r(interfaceC6123mk1, 13);
                        c7639sQ.l0(objI2);
                    }
                    InterfaceC0035Ai0 interfaceC0035Ai15 = (InterfaceC0035Ai0) objI2;
                    objI3 = AbstractC9355yo2.i(-288517694, c7639sQ, false);
                    if (objI3 == c6536oI) {
                        objI3 = new r(interfaceC6123mk1, 7);
                        c7639sQ.l0(objI3);
                    }
                    c7639sQ.r(false);
                    c7639sQ2 = c7639sQ;
                    d(c5303jh, str3, true, interfaceC0139Bi0, interfaceC0035Ai14, interfaceC0035Ai15, (InterfaceC0035Ai0) objI3, interfaceC0035Ai2, c7639sQ, ((i6 >> 3) & 112) | 1794056 | ((i6 >> 6) & 896) | ((i6 << 9) & 7168) | ((i6 << 12) & 29360128));
                    c7639sQ2.r(false);
                }
                c7639sQ2.r(true);
                interfaceC3170bi2 = c2527Yh1;
                str4 = str3;
                interfaceC0035Ai3 = interfaceC0035Ai2;
                z2 = true;
            } else {
                c2527Yh1 = C2527Yh1.b;
                if (i9 != 0) {
                    str3 = null;
                } else {
                    str3 = str2;
                }
                if (i4 != 0) {
                    interfaceC0035Ai2 = null;
                } else {
                    interfaceC0035Ai2 = interfaceC0035Ai1;
                }
                applicationContext = ((Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b)).getApplicationContext();
                c7639sQ.b0(-689162063);
                objQ = c7639sQ.Q();
                c6536oI = C6300nQ.a;
                if (objQ == c6536oI) {
                    objQ = C5303jh.b.m(applicationContext);
                    c7639sQ.l0(objQ);
                }
                c5303jh = (C5303jh) objQ;
                objI = AbstractC9355yo2.i(-689160335, c7639sQ, false);
                if (objI == c6536oI) {
                    objI = T03.h(EnumC1695Qh1.O, H53.Y);
                    c7639sQ.l0(objI);
                }
                interfaceC6123mk1 = (InterfaceC6123mk1) objI;
                c7639sQ.r(false);
                FillElement fillElement3 = d.c;
                C4506gi c4506gi3 = C4506gi.a;
                c4506gi3.a();
                C8427vM c8427vM3 = new C8427vM(C4506gi.c().f);
                c4506gi3.a();
                InterfaceC3170bi1 interfaceC3170bi1A3 = a.a(fillElement3, C0675Gm0.d0(AbstractC6820pM.i(c8427vM3, new C8427vM(C4506gi.c().s)), 0.0f, 0.0f, 14), null, 6);
                c7639sQ.b0(-689152269);
                objQ2 = c7639sQ.Q();
                if (objQ2 == c6536oI) {
                    objQ2 = AbstractC1329Mu.a(c7639sQ);
                }
                c7639sQ.r(false);
                InterfaceC3170bi1 interfaceC3170bi1D3 = a.d(interfaceC3170bi1A3, (C1703Qj1) objQ2, null, false, null, null, C7792t.p0, 28);
                interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
                i7 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D3);
                InterfaceC5228jQ.g.getClass();
                c4643hD0 = C4962iQ.b;
                if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E);
                Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                mp = C4962iQ.g;
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i7, c7639sQ, i7, mp);
                } else {
                    AbstractC6494o8.n(i7, c7639sQ, i7, mp);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                iOrdinal = ((EnumC1695Qh1) interfaceC6123mk1.getValue()).ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal == 1) {
                        c7639sQ.b0(-288531322);
                        c7639sQ.b0(-288530174);
                        if ((i6 & 14) == 4) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        objQ3 = c7639sQ.Q();
                        if (z3) {
                            objQ3 = new C4863i3(4, interfaceC0139Bi0);
                            c7639sQ.l0(objQ3);
                        } else {
                            objQ3 = new C4863i3(4, interfaceC0139Bi0);
                            c7639sQ.l0(objQ3);
                        }
                        InterfaceC0035Ai0 interfaceC0035Ai16 = (InterfaceC0035Ai0) objQ3;
                        objI4 = AbstractC9355yo2.i(-288528578, c7639sQ, false);
                        if (objI4 == c6536oI) {
                            objI4 = new r(interfaceC6123mk1, 11);
                            c7639sQ.l0(objI4);
                        }
                        c7639sQ.r(false);
                        h(interfaceC0035Ai16, (InterfaceC0035Ai0) objI4, c7639sQ, 48);
                        c7639sQ.r(false);
                    } else if (iOrdinal == 2) {
                        c7639sQ.b0(-355149537);
                        String strI5 = AbstractC5952m63.i(R.string.settings_safety_applock_what_maya, c7639sQ);
                        String strI6 = AbstractC5952m63.i(R.string.settings_safety_applock_use_maya_pin, c7639sQ);
                        c7639sQ.b0(-288544575);
                        if ((i6 & 14) == 4) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        objQ4 = c7639sQ.Q();
                        if (z4) {
                            objQ4 = new C4863i3(2, interfaceC0139Bi0);
                            c7639sQ.l0(objQ4);
                        } else {
                            objQ4 = new C4863i3(2, interfaceC0139Bi0);
                            c7639sQ.l0(objQ4);
                        }
                        InterfaceC0035Ai0 interfaceC0035Ai17 = (InterfaceC0035Ai0) objQ4;
                        objI5 = AbstractC9355yo2.i(-288542946, c7639sQ, false);
                        if (objI5 == c6536oI) {
                            objI5 = new r(interfaceC6123mk1, 8);
                            c7639sQ.l0(objI5);
                        }
                        InterfaceC0035Ai0 interfaceC0035Ai18 = (InterfaceC0035Ai0) objI5;
                        objI6 = AbstractC9355yo2.i(-288541410, c7639sQ, false);
                        if (objI6 == c6536oI) {
                            objI6 = new r(interfaceC6123mk1, 9);
                            c7639sQ.l0(objI6);
                        }
                        c7639sQ.r(false);
                        AbstractC0419Ea0.a(strI5, "all", interfaceC0035Ai17, interfaceC0035Ai18, null, str3, (InterfaceC0035Ai0) objI6, strI6, c7639sQ, (458752 & (i6 << 9)) | 1575984, 16);
                        c7639sQ.r(false);
                    } else if (iOrdinal != 3) {
                        c7639sQ.b0(-354030313);
                        c7639sQ.r(false);
                    } else {
                        c7639sQ.b0(-288536401);
                        c7639sQ.b0(-288535067);
                        if ((i6 & 14) == 4) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        objQ5 = c7639sQ.Q();
                        if (z5) {
                            objQ5 = new C4863i3(3, interfaceC0139Bi0);
                            c7639sQ.l0(objQ5);
                        } else {
                            objQ5 = new C4863i3(3, interfaceC0139Bi0);
                            c7639sQ.l0(objQ5);
                        }
                        InterfaceC0035Ai0 interfaceC0035Ai19 = (InterfaceC0035Ai0) objQ5;
                        objI7 = AbstractC9355yo2.i(-288533378, c7639sQ, false);
                        if (objI7 == c6536oI) {
                            objI7 = new r(interfaceC6123mk1, 10);
                            c7639sQ.l0(objI7);
                        }
                        c7639sQ.r(false);
                        Kf3.b(interfaceC0035Ai19, (InterfaceC0035Ai0) objI7, c7639sQ, 48);
                        c7639sQ.r(false);
                    }
                    c7639sQ2 = c7639sQ;
                } else {
                    objG = AbstractC6494o8.g(-288526353, -288520800, c7639sQ);
                    if (objG == c6536oI) {
                        objG = new r(interfaceC6123mk1, 12);
                        c7639sQ.l0(objG);
                    }
                    InterfaceC0035Ai0 interfaceC0035Ai110 = (InterfaceC0035Ai0) objG;
                    objI2 = AbstractC9355yo2.i(-288519265, c7639sQ, false);
                    if (objI2 == c6536oI) {
                        objI2 = new r(interfaceC6123mk1, 13);
                        c7639sQ.l0(objI2);
                    }
                    InterfaceC0035Ai0 interfaceC0035Ai111 = (InterfaceC0035Ai0) objI2;
                    objI3 = AbstractC9355yo2.i(-288517694, c7639sQ, false);
                    if (objI3 == c6536oI) {
                        objI3 = new r(interfaceC6123mk1, 7);
                        c7639sQ.l0(objI3);
                    }
                    c7639sQ.r(false);
                    c7639sQ2 = c7639sQ;
                    d(c5303jh, str3, true, interfaceC0139Bi0, interfaceC0035Ai110, interfaceC0035Ai111, (InterfaceC0035Ai0) objI3, interfaceC0035Ai2, c7639sQ, ((i6 >> 3) & 112) | 1794056 | ((i6 >> 6) & 896) | ((i6 << 9) & 7168) | ((i6 << 12) & 29360128));
                    c7639sQ2.r(false);
                }
                c7639sQ2.r(true);
                interfaceC3170bi2 = c2527Yh1;
                str4 = str3;
                interfaceC0035Ai3 = interfaceC0035Ai2;
                z2 = true;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C0962Jg(interfaceC0139Bi0, interfaceC3170bi2, str4, interfaceC0035Ai3, z2, i, i2);
            }
        }
        i8 = i3 | 432;
        str2 = str;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 7168) == 0) {
                interfaceC0035Ai1 = interfaceC0035Ai0;
                if (c7639sQ.i(interfaceC0035Ai1)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i8 |= i5;
            }
            i6 = i8 | 24576;
            if ((46811 & i6) == 9362) {
                c2527Yh1 = C2527Yh1.b;
                if (i9 != 0) {
                    str3 = null;
                } else {
                    str3 = str2;
                }
                if (i4 != 0) {
                    interfaceC0035Ai2 = null;
                } else {
                    interfaceC0035Ai2 = interfaceC0035Ai1;
                }
                applicationContext = ((Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b)).getApplicationContext();
                c7639sQ.b0(-689162063);
                objQ = c7639sQ.Q();
                c6536oI = C6300nQ.a;
                if (objQ == c6536oI) {
                    objQ = C5303jh.b.m(applicationContext);
                    c7639sQ.l0(objQ);
                }
                c5303jh = (C5303jh) objQ;
                objI = AbstractC9355yo2.i(-689160335, c7639sQ, false);
                if (objI == c6536oI) {
                    objI = T03.h(EnumC1695Qh1.O, H53.Y);
                    c7639sQ.l0(objI);
                }
                interfaceC6123mk1 = (InterfaceC6123mk1) objI;
                c7639sQ.r(false);
                FillElement fillElement4 = d.c;
                C4506gi c4506gi4 = C4506gi.a;
                c4506gi4.a();
                C8427vM c8427vM4 = new C8427vM(C4506gi.c().f);
                c4506gi4.a();
                InterfaceC3170bi1 interfaceC3170bi1A4 = a.a(fillElement4, C0675Gm0.d0(AbstractC6820pM.i(c8427vM4, new C8427vM(C4506gi.c().s)), 0.0f, 0.0f, 14), null, 6);
                c7639sQ.b0(-689152269);
                objQ2 = c7639sQ.Q();
                if (objQ2 == c6536oI) {
                    objQ2 = AbstractC1329Mu.a(c7639sQ);
                }
                c7639sQ.r(false);
                InterfaceC3170bi1 interfaceC3170bi1D4 = a.d(interfaceC3170bi1A4, (C1703Qj1) objQ2, null, false, null, null, C7792t.p0, 28);
                interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
                i7 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D4);
                InterfaceC5228jQ.g.getClass();
                c4643hD0 = C4962iQ.b;
                if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E);
                Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                mp = C4962iQ.g;
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i7, c7639sQ, i7, mp);
                } else {
                    AbstractC6494o8.n(i7, c7639sQ, i7, mp);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                iOrdinal = ((EnumC1695Qh1) interfaceC6123mk1.getValue()).ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal == 1) {
                        c7639sQ.b0(-288531322);
                        c7639sQ.b0(-288530174);
                        if ((i6 & 14) == 4) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        objQ3 = c7639sQ.Q();
                        if (z3) {
                            objQ3 = new C4863i3(4, interfaceC0139Bi0);
                            c7639sQ.l0(objQ3);
                        } else {
                            objQ3 = new C4863i3(4, interfaceC0139Bi0);
                            c7639sQ.l0(objQ3);
                        }
                        InterfaceC0035Ai0 interfaceC0035Ai112 = (InterfaceC0035Ai0) objQ3;
                        objI4 = AbstractC9355yo2.i(-288528578, c7639sQ, false);
                        if (objI4 == c6536oI) {
                            objI4 = new r(interfaceC6123mk1, 11);
                            c7639sQ.l0(objI4);
                        }
                        c7639sQ.r(false);
                        h(interfaceC0035Ai112, (InterfaceC0035Ai0) objI4, c7639sQ, 48);
                        c7639sQ.r(false);
                    } else if (iOrdinal == 2) {
                        c7639sQ.b0(-355149537);
                        String strI7 = AbstractC5952m63.i(R.string.settings_safety_applock_what_maya, c7639sQ);
                        String strI8 = AbstractC5952m63.i(R.string.settings_safety_applock_use_maya_pin, c7639sQ);
                        c7639sQ.b0(-288544575);
                        if ((i6 & 14) == 4) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        objQ4 = c7639sQ.Q();
                        if (z4) {
                            objQ4 = new C4863i3(2, interfaceC0139Bi0);
                            c7639sQ.l0(objQ4);
                        } else {
                            objQ4 = new C4863i3(2, interfaceC0139Bi0);
                            c7639sQ.l0(objQ4);
                        }
                        InterfaceC0035Ai0 interfaceC0035Ai113 = (InterfaceC0035Ai0) objQ4;
                        objI5 = AbstractC9355yo2.i(-288542946, c7639sQ, false);
                        if (objI5 == c6536oI) {
                            objI5 = new r(interfaceC6123mk1, 8);
                            c7639sQ.l0(objI5);
                        }
                        InterfaceC0035Ai0 interfaceC0035Ai114 = (InterfaceC0035Ai0) objI5;
                        objI6 = AbstractC9355yo2.i(-288541410, c7639sQ, false);
                        if (objI6 == c6536oI) {
                            objI6 = new r(interfaceC6123mk1, 9);
                            c7639sQ.l0(objI6);
                        }
                        c7639sQ.r(false);
                        AbstractC0419Ea0.a(strI7, "all", interfaceC0035Ai113, interfaceC0035Ai114, null, str3, (InterfaceC0035Ai0) objI6, strI8, c7639sQ, (458752 & (i6 << 9)) | 1575984, 16);
                        c7639sQ.r(false);
                    } else if (iOrdinal != 3) {
                        c7639sQ.b0(-354030313);
                        c7639sQ.r(false);
                    } else {
                        c7639sQ.b0(-288536401);
                        c7639sQ.b0(-288535067);
                        if ((i6 & 14) == 4) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        objQ5 = c7639sQ.Q();
                        if (z5) {
                            objQ5 = new C4863i3(3, interfaceC0139Bi0);
                            c7639sQ.l0(objQ5);
                        } else {
                            objQ5 = new C4863i3(3, interfaceC0139Bi0);
                            c7639sQ.l0(objQ5);
                        }
                        InterfaceC0035Ai0 interfaceC0035Ai115 = (InterfaceC0035Ai0) objQ5;
                        objI7 = AbstractC9355yo2.i(-288533378, c7639sQ, false);
                        if (objI7 == c6536oI) {
                            objI7 = new r(interfaceC6123mk1, 10);
                            c7639sQ.l0(objI7);
                        }
                        c7639sQ.r(false);
                        Kf3.b(interfaceC0035Ai115, (InterfaceC0035Ai0) objI7, c7639sQ, 48);
                        c7639sQ.r(false);
                    }
                    c7639sQ2 = c7639sQ;
                } else {
                    objG = AbstractC6494o8.g(-288526353, -288520800, c7639sQ);
                    if (objG == c6536oI) {
                        objG = new r(interfaceC6123mk1, 12);
                        c7639sQ.l0(objG);
                    }
                    InterfaceC0035Ai0 interfaceC0035Ai116 = (InterfaceC0035Ai0) objG;
                    objI2 = AbstractC9355yo2.i(-288519265, c7639sQ, false);
                    if (objI2 == c6536oI) {
                        objI2 = new r(interfaceC6123mk1, 13);
                        c7639sQ.l0(objI2);
                    }
                    InterfaceC0035Ai0 interfaceC0035Ai117 = (InterfaceC0035Ai0) objI2;
                    objI3 = AbstractC9355yo2.i(-288517694, c7639sQ, false);
                    if (objI3 == c6536oI) {
                        objI3 = new r(interfaceC6123mk1, 7);
                        c7639sQ.l0(objI3);
                    }
                    c7639sQ.r(false);
                    c7639sQ2 = c7639sQ;
                    d(c5303jh, str3, true, interfaceC0139Bi0, interfaceC0035Ai116, interfaceC0035Ai117, (InterfaceC0035Ai0) objI3, interfaceC0035Ai2, c7639sQ, ((i6 >> 3) & 112) | 1794056 | ((i6 >> 6) & 896) | ((i6 << 9) & 7168) | ((i6 << 12) & 29360128));
                    c7639sQ2.r(false);
                }
                c7639sQ2.r(true);
                interfaceC3170bi2 = c2527Yh1;
                str4 = str3;
                interfaceC0035Ai3 = interfaceC0035Ai2;
                z2 = true;
            } else {
                c2527Yh1 = C2527Yh1.b;
                if (i9 != 0) {
                    str3 = null;
                } else {
                    str3 = str2;
                }
                if (i4 != 0) {
                    interfaceC0035Ai2 = null;
                } else {
                    interfaceC0035Ai2 = interfaceC0035Ai1;
                }
                applicationContext = ((Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b)).getApplicationContext();
                c7639sQ.b0(-689162063);
                objQ = c7639sQ.Q();
                c6536oI = C6300nQ.a;
                if (objQ == c6536oI) {
                    objQ = C5303jh.b.m(applicationContext);
                    c7639sQ.l0(objQ);
                }
                c5303jh = (C5303jh) objQ;
                objI = AbstractC9355yo2.i(-689160335, c7639sQ, false);
                if (objI == c6536oI) {
                    objI = T03.h(EnumC1695Qh1.O, H53.Y);
                    c7639sQ.l0(objI);
                }
                interfaceC6123mk1 = (InterfaceC6123mk1) objI;
                c7639sQ.r(false);
                FillElement fillElement5 = d.c;
                C4506gi c4506gi5 = C4506gi.a;
                c4506gi5.a();
                C8427vM c8427vM5 = new C8427vM(C4506gi.c().f);
                c4506gi5.a();
                InterfaceC3170bi1 interfaceC3170bi1A5 = a.a(fillElement5, C0675Gm0.d0(AbstractC6820pM.i(c8427vM5, new C8427vM(C4506gi.c().s)), 0.0f, 0.0f, 14), null, 6);
                c7639sQ.b0(-689152269);
                objQ2 = c7639sQ.Q();
                if (objQ2 == c6536oI) {
                    objQ2 = AbstractC1329Mu.a(c7639sQ);
                }
                c7639sQ.r(false);
                InterfaceC3170bi1 interfaceC3170bi1D5 = a.d(interfaceC3170bi1A5, (C1703Qj1) objQ2, null, false, null, null, C7792t.p0, 28);
                interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
                i7 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D5);
                InterfaceC5228jQ.g.getClass();
                c4643hD0 = C4962iQ.b;
                if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E);
                Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                mp = C4962iQ.g;
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i7, c7639sQ, i7, mp);
                } else {
                    AbstractC6494o8.n(i7, c7639sQ, i7, mp);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                iOrdinal = ((EnumC1695Qh1) interfaceC6123mk1.getValue()).ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal == 1) {
                        c7639sQ.b0(-288531322);
                        c7639sQ.b0(-288530174);
                        if ((i6 & 14) == 4) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        objQ3 = c7639sQ.Q();
                        if (z3) {
                            objQ3 = new C4863i3(4, interfaceC0139Bi0);
                            c7639sQ.l0(objQ3);
                        } else {
                            objQ3 = new C4863i3(4, interfaceC0139Bi0);
                            c7639sQ.l0(objQ3);
                        }
                        InterfaceC0035Ai0 interfaceC0035Ai118 = (InterfaceC0035Ai0) objQ3;
                        objI4 = AbstractC9355yo2.i(-288528578, c7639sQ, false);
                        if (objI4 == c6536oI) {
                            objI4 = new r(interfaceC6123mk1, 11);
                            c7639sQ.l0(objI4);
                        }
                        c7639sQ.r(false);
                        h(interfaceC0035Ai118, (InterfaceC0035Ai0) objI4, c7639sQ, 48);
                        c7639sQ.r(false);
                    } else if (iOrdinal == 2) {
                        c7639sQ.b0(-355149537);
                        String strI9 = AbstractC5952m63.i(R.string.settings_safety_applock_what_maya, c7639sQ);
                        String strI10 = AbstractC5952m63.i(R.string.settings_safety_applock_use_maya_pin, c7639sQ);
                        c7639sQ.b0(-288544575);
                        if ((i6 & 14) == 4) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        objQ4 = c7639sQ.Q();
                        if (z4) {
                            objQ4 = new C4863i3(2, interfaceC0139Bi0);
                            c7639sQ.l0(objQ4);
                        } else {
                            objQ4 = new C4863i3(2, interfaceC0139Bi0);
                            c7639sQ.l0(objQ4);
                        }
                        InterfaceC0035Ai0 interfaceC0035Ai119 = (InterfaceC0035Ai0) objQ4;
                        objI5 = AbstractC9355yo2.i(-288542946, c7639sQ, false);
                        if (objI5 == c6536oI) {
                            objI5 = new r(interfaceC6123mk1, 8);
                            c7639sQ.l0(objI5);
                        }
                        InterfaceC0035Ai0 interfaceC0035Ai1110 = (InterfaceC0035Ai0) objI5;
                        objI6 = AbstractC9355yo2.i(-288541410, c7639sQ, false);
                        if (objI6 == c6536oI) {
                            objI6 = new r(interfaceC6123mk1, 9);
                            c7639sQ.l0(objI6);
                        }
                        c7639sQ.r(false);
                        AbstractC0419Ea0.a(strI9, "all", interfaceC0035Ai119, interfaceC0035Ai1110, null, str3, (InterfaceC0035Ai0) objI6, strI10, c7639sQ, (458752 & (i6 << 9)) | 1575984, 16);
                        c7639sQ.r(false);
                    } else if (iOrdinal != 3) {
                        c7639sQ.b0(-354030313);
                        c7639sQ.r(false);
                    } else {
                        c7639sQ.b0(-288536401);
                        c7639sQ.b0(-288535067);
                        if ((i6 & 14) == 4) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        objQ5 = c7639sQ.Q();
                        if (z5) {
                            objQ5 = new C4863i3(3, interfaceC0139Bi0);
                            c7639sQ.l0(objQ5);
                        } else {
                            objQ5 = new C4863i3(3, interfaceC0139Bi0);
                            c7639sQ.l0(objQ5);
                        }
                        InterfaceC0035Ai0 interfaceC0035Ai1111 = (InterfaceC0035Ai0) objQ5;
                        objI7 = AbstractC9355yo2.i(-288533378, c7639sQ, false);
                        if (objI7 == c6536oI) {
                            objI7 = new r(interfaceC6123mk1, 10);
                            c7639sQ.l0(objI7);
                        }
                        c7639sQ.r(false);
                        Kf3.b(interfaceC0035Ai1111, (InterfaceC0035Ai0) objI7, c7639sQ, 48);
                        c7639sQ.r(false);
                    }
                    c7639sQ2 = c7639sQ;
                } else {
                    objG = AbstractC6494o8.g(-288526353, -288520800, c7639sQ);
                    if (objG == c6536oI) {
                        objG = new r(interfaceC6123mk1, 12);
                        c7639sQ.l0(objG);
                    }
                    InterfaceC0035Ai0 interfaceC0035Ai1112 = (InterfaceC0035Ai0) objG;
                    objI2 = AbstractC9355yo2.i(-288519265, c7639sQ, false);
                    if (objI2 == c6536oI) {
                        objI2 = new r(interfaceC6123mk1, 13);
                        c7639sQ.l0(objI2);
                    }
                    InterfaceC0035Ai0 interfaceC0035Ai1113 = (InterfaceC0035Ai0) objI2;
                    objI3 = AbstractC9355yo2.i(-288517694, c7639sQ, false);
                    if (objI3 == c6536oI) {
                        objI3 = new r(interfaceC6123mk1, 7);
                        c7639sQ.l0(objI3);
                    }
                    c7639sQ.r(false);
                    c7639sQ2 = c7639sQ;
                    d(c5303jh, str3, true, interfaceC0139Bi0, interfaceC0035Ai1112, interfaceC0035Ai1113, (InterfaceC0035Ai0) objI3, interfaceC0035Ai2, c7639sQ, ((i6 >> 3) & 112) | 1794056 | ((i6 >> 6) & 896) | ((i6 << 9) & 7168) | ((i6 << 12) & 29360128));
                    c7639sQ2.r(false);
                }
                c7639sQ2.r(true);
                interfaceC3170bi2 = c2527Yh1;
                str4 = str3;
                interfaceC0035Ai3 = interfaceC0035Ai2;
                z2 = true;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C0962Jg(interfaceC0139Bi0, interfaceC3170bi2, str4, interfaceC0035Ai3, z2, i, i2);
            }
        }
        i8 |= 3072;
        interfaceC0035Ai1 = interfaceC0035Ai0;
        i6 = i8 | 24576;
        if ((46811 & i6) == 9362) {
            c2527Yh1 = C2527Yh1.b;
            if (i9 != 0) {
                str3 = null;
            } else {
                str3 = str2;
            }
            if (i4 != 0) {
                interfaceC0035Ai2 = null;
            } else {
                interfaceC0035Ai2 = interfaceC0035Ai1;
            }
            applicationContext = ((Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b)).getApplicationContext();
            c7639sQ.b0(-689162063);
            objQ = c7639sQ.Q();
            c6536oI = C6300nQ.a;
            if (objQ == c6536oI) {
                objQ = C5303jh.b.m(applicationContext);
                c7639sQ.l0(objQ);
            }
            c5303jh = (C5303jh) objQ;
            objI = AbstractC9355yo2.i(-689160335, c7639sQ, false);
            if (objI == c6536oI) {
                objI = T03.h(EnumC1695Qh1.O, H53.Y);
                c7639sQ.l0(objI);
            }
            interfaceC6123mk1 = (InterfaceC6123mk1) objI;
            c7639sQ.r(false);
            FillElement fillElement6 = d.c;
            C4506gi c4506gi6 = C4506gi.a;
            c4506gi6.a();
            C8427vM c8427vM6 = new C8427vM(C4506gi.c().f);
            c4506gi6.a();
            InterfaceC3170bi1 interfaceC3170bi1A6 = a.a(fillElement6, C0675Gm0.d0(AbstractC6820pM.i(c8427vM6, new C8427vM(C4506gi.c().s)), 0.0f, 0.0f, 14), null, 6);
            c7639sQ.b0(-689152269);
            objQ2 = c7639sQ.Q();
            if (objQ2 == c6536oI) {
                objQ2 = AbstractC1329Mu.a(c7639sQ);
            }
            c7639sQ.r(false);
            InterfaceC3170bi1 interfaceC3170bi1D6 = a.d(interfaceC3170bi1A6, (C1703Qj1) objQ2, null, false, null, null, C7792t.p0, 28);
            interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
            i7 = c7639sQ.P;
            ab1N = c7639sQ.n();
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D6);
            InterfaceC5228jQ.g.getClass();
            c4643hD0 = C4962iQ.b;
            if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            mp = C4962iQ.g;
            if (c7639sQ.O) {
                AbstractC6494o8.n(i7, c7639sQ, i7, mp);
            } else {
                AbstractC6494o8.n(i7, c7639sQ, i7, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            iOrdinal = ((EnumC1695Qh1) interfaceC6123mk1.getValue()).ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    c7639sQ.b0(-288531322);
                    c7639sQ.b0(-288530174);
                    if ((i6 & 14) == 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objQ3 = c7639sQ.Q();
                    if (z3) {
                        objQ3 = new C4863i3(4, interfaceC0139Bi0);
                        c7639sQ.l0(objQ3);
                    } else {
                        objQ3 = new C4863i3(4, interfaceC0139Bi0);
                        c7639sQ.l0(objQ3);
                    }
                    InterfaceC0035Ai0 interfaceC0035Ai1114 = (InterfaceC0035Ai0) objQ3;
                    objI4 = AbstractC9355yo2.i(-288528578, c7639sQ, false);
                    if (objI4 == c6536oI) {
                        objI4 = new r(interfaceC6123mk1, 11);
                        c7639sQ.l0(objI4);
                    }
                    c7639sQ.r(false);
                    h(interfaceC0035Ai1114, (InterfaceC0035Ai0) objI4, c7639sQ, 48);
                    c7639sQ.r(false);
                } else if (iOrdinal == 2) {
                    c7639sQ.b0(-355149537);
                    String strI11 = AbstractC5952m63.i(R.string.settings_safety_applock_what_maya, c7639sQ);
                    String strI12 = AbstractC5952m63.i(R.string.settings_safety_applock_use_maya_pin, c7639sQ);
                    c7639sQ.b0(-288544575);
                    if ((i6 & 14) == 4) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    objQ4 = c7639sQ.Q();
                    if (z4) {
                        objQ4 = new C4863i3(2, interfaceC0139Bi0);
                        c7639sQ.l0(objQ4);
                    } else {
                        objQ4 = new C4863i3(2, interfaceC0139Bi0);
                        c7639sQ.l0(objQ4);
                    }
                    InterfaceC0035Ai0 interfaceC0035Ai1115 = (InterfaceC0035Ai0) objQ4;
                    objI5 = AbstractC9355yo2.i(-288542946, c7639sQ, false);
                    if (objI5 == c6536oI) {
                        objI5 = new r(interfaceC6123mk1, 8);
                        c7639sQ.l0(objI5);
                    }
                    InterfaceC0035Ai0 interfaceC0035Ai1116 = (InterfaceC0035Ai0) objI5;
                    objI6 = AbstractC9355yo2.i(-288541410, c7639sQ, false);
                    if (objI6 == c6536oI) {
                        objI6 = new r(interfaceC6123mk1, 9);
                        c7639sQ.l0(objI6);
                    }
                    c7639sQ.r(false);
                    AbstractC0419Ea0.a(strI11, "all", interfaceC0035Ai1115, interfaceC0035Ai1116, null, str3, (InterfaceC0035Ai0) objI6, strI12, c7639sQ, (458752 & (i6 << 9)) | 1575984, 16);
                    c7639sQ.r(false);
                } else if (iOrdinal != 3) {
                    c7639sQ.b0(-354030313);
                    c7639sQ.r(false);
                } else {
                    c7639sQ.b0(-288536401);
                    c7639sQ.b0(-288535067);
                    if ((i6 & 14) == 4) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    objQ5 = c7639sQ.Q();
                    if (z5) {
                        objQ5 = new C4863i3(3, interfaceC0139Bi0);
                        c7639sQ.l0(objQ5);
                    } else {
                        objQ5 = new C4863i3(3, interfaceC0139Bi0);
                        c7639sQ.l0(objQ5);
                    }
                    InterfaceC0035Ai0 interfaceC0035Ai1117 = (InterfaceC0035Ai0) objQ5;
                    objI7 = AbstractC9355yo2.i(-288533378, c7639sQ, false);
                    if (objI7 == c6536oI) {
                        objI7 = new r(interfaceC6123mk1, 10);
                        c7639sQ.l0(objI7);
                    }
                    c7639sQ.r(false);
                    Kf3.b(interfaceC0035Ai1117, (InterfaceC0035Ai0) objI7, c7639sQ, 48);
                    c7639sQ.r(false);
                }
                c7639sQ2 = c7639sQ;
            } else {
                objG = AbstractC6494o8.g(-288526353, -288520800, c7639sQ);
                if (objG == c6536oI) {
                    objG = new r(interfaceC6123mk1, 12);
                    c7639sQ.l0(objG);
                }
                InterfaceC0035Ai0 interfaceC0035Ai1118 = (InterfaceC0035Ai0) objG;
                objI2 = AbstractC9355yo2.i(-288519265, c7639sQ, false);
                if (objI2 == c6536oI) {
                    objI2 = new r(interfaceC6123mk1, 13);
                    c7639sQ.l0(objI2);
                }
                InterfaceC0035Ai0 interfaceC0035Ai1119 = (InterfaceC0035Ai0) objI2;
                objI3 = AbstractC9355yo2.i(-288517694, c7639sQ, false);
                if (objI3 == c6536oI) {
                    objI3 = new r(interfaceC6123mk1, 7);
                    c7639sQ.l0(objI3);
                }
                c7639sQ.r(false);
                c7639sQ2 = c7639sQ;
                d(c5303jh, str3, true, interfaceC0139Bi0, interfaceC0035Ai1118, interfaceC0035Ai1119, (InterfaceC0035Ai0) objI3, interfaceC0035Ai2, c7639sQ, ((i6 >> 3) & 112) | 1794056 | ((i6 >> 6) & 896) | ((i6 << 9) & 7168) | ((i6 << 12) & 29360128));
                c7639sQ2.r(false);
            }
            c7639sQ2.r(true);
            interfaceC3170bi2 = c2527Yh1;
            str4 = str3;
            interfaceC0035Ai3 = interfaceC0035Ai2;
            z2 = true;
        } else {
            c2527Yh1 = C2527Yh1.b;
            if (i9 != 0) {
                str3 = null;
            } else {
                str3 = str2;
            }
            if (i4 != 0) {
                interfaceC0035Ai2 = null;
            } else {
                interfaceC0035Ai2 = interfaceC0035Ai1;
            }
            applicationContext = ((Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b)).getApplicationContext();
            c7639sQ.b0(-689162063);
            objQ = c7639sQ.Q();
            c6536oI = C6300nQ.a;
            if (objQ == c6536oI) {
                objQ = C5303jh.b.m(applicationContext);
                c7639sQ.l0(objQ);
            }
            c5303jh = (C5303jh) objQ;
            objI = AbstractC9355yo2.i(-689160335, c7639sQ, false);
            if (objI == c6536oI) {
                objI = T03.h(EnumC1695Qh1.O, H53.Y);
                c7639sQ.l0(objI);
            }
            interfaceC6123mk1 = (InterfaceC6123mk1) objI;
            c7639sQ.r(false);
            FillElement fillElement7 = d.c;
            C4506gi c4506gi7 = C4506gi.a;
            c4506gi7.a();
            C8427vM c8427vM7 = new C8427vM(C4506gi.c().f);
            c4506gi7.a();
            InterfaceC3170bi1 interfaceC3170bi1A7 = a.a(fillElement7, C0675Gm0.d0(AbstractC6820pM.i(c8427vM7, new C8427vM(C4506gi.c().s)), 0.0f, 0.0f, 14), null, 6);
            c7639sQ.b0(-689152269);
            objQ2 = c7639sQ.Q();
            if (objQ2 == c6536oI) {
                objQ2 = AbstractC1329Mu.a(c7639sQ);
            }
            c7639sQ.r(false);
            InterfaceC3170bi1 interfaceC3170bi1D7 = a.d(interfaceC3170bi1A7, (C1703Qj1) objQ2, null, false, null, null, C7792t.p0, 28);
            interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
            i7 = c7639sQ.P;
            ab1N = c7639sQ.n();
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D7);
            InterfaceC5228jQ.g.getClass();
            c4643hD0 = C4962iQ.b;
            if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            mp = C4962iQ.g;
            if (c7639sQ.O) {
                AbstractC6494o8.n(i7, c7639sQ, i7, mp);
            } else {
                AbstractC6494o8.n(i7, c7639sQ, i7, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            iOrdinal = ((EnumC1695Qh1) interfaceC6123mk1.getValue()).ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    c7639sQ.b0(-288531322);
                    c7639sQ.b0(-288530174);
                    if ((i6 & 14) == 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objQ3 = c7639sQ.Q();
                    if (z3) {
                        objQ3 = new C4863i3(4, interfaceC0139Bi0);
                        c7639sQ.l0(objQ3);
                    } else {
                        objQ3 = new C4863i3(4, interfaceC0139Bi0);
                        c7639sQ.l0(objQ3);
                    }
                    InterfaceC0035Ai0 interfaceC0035Ai11110 = (InterfaceC0035Ai0) objQ3;
                    objI4 = AbstractC9355yo2.i(-288528578, c7639sQ, false);
                    if (objI4 == c6536oI) {
                        objI4 = new r(interfaceC6123mk1, 11);
                        c7639sQ.l0(objI4);
                    }
                    c7639sQ.r(false);
                    h(interfaceC0035Ai11110, (InterfaceC0035Ai0) objI4, c7639sQ, 48);
                    c7639sQ.r(false);
                } else if (iOrdinal == 2) {
                    c7639sQ.b0(-355149537);
                    String strI13 = AbstractC5952m63.i(R.string.settings_safety_applock_what_maya, c7639sQ);
                    String strI14 = AbstractC5952m63.i(R.string.settings_safety_applock_use_maya_pin, c7639sQ);
                    c7639sQ.b0(-288544575);
                    if ((i6 & 14) == 4) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    objQ4 = c7639sQ.Q();
                    if (z4) {
                        objQ4 = new C4863i3(2, interfaceC0139Bi0);
                        c7639sQ.l0(objQ4);
                    } else {
                        objQ4 = new C4863i3(2, interfaceC0139Bi0);
                        c7639sQ.l0(objQ4);
                    }
                    InterfaceC0035Ai0 interfaceC0035Ai11111 = (InterfaceC0035Ai0) objQ4;
                    objI5 = AbstractC9355yo2.i(-288542946, c7639sQ, false);
                    if (objI5 == c6536oI) {
                        objI5 = new r(interfaceC6123mk1, 8);
                        c7639sQ.l0(objI5);
                    }
                    InterfaceC0035Ai0 interfaceC0035Ai11112 = (InterfaceC0035Ai0) objI5;
                    objI6 = AbstractC9355yo2.i(-288541410, c7639sQ, false);
                    if (objI6 == c6536oI) {
                        objI6 = new r(interfaceC6123mk1, 9);
                        c7639sQ.l0(objI6);
                    }
                    c7639sQ.r(false);
                    AbstractC0419Ea0.a(strI13, "all", interfaceC0035Ai11111, interfaceC0035Ai11112, null, str3, (InterfaceC0035Ai0) objI6, strI14, c7639sQ, (458752 & (i6 << 9)) | 1575984, 16);
                    c7639sQ.r(false);
                } else if (iOrdinal != 3) {
                    c7639sQ.b0(-354030313);
                    c7639sQ.r(false);
                } else {
                    c7639sQ.b0(-288536401);
                    c7639sQ.b0(-288535067);
                    if ((i6 & 14) == 4) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    objQ5 = c7639sQ.Q();
                    if (z5) {
                        objQ5 = new C4863i3(3, interfaceC0139Bi0);
                        c7639sQ.l0(objQ5);
                    } else {
                        objQ5 = new C4863i3(3, interfaceC0139Bi0);
                        c7639sQ.l0(objQ5);
                    }
                    InterfaceC0035Ai0 interfaceC0035Ai11113 = (InterfaceC0035Ai0) objQ5;
                    objI7 = AbstractC9355yo2.i(-288533378, c7639sQ, false);
                    if (objI7 == c6536oI) {
                        objI7 = new r(interfaceC6123mk1, 10);
                        c7639sQ.l0(objI7);
                    }
                    c7639sQ.r(false);
                    Kf3.b(interfaceC0035Ai11113, (InterfaceC0035Ai0) objI7, c7639sQ, 48);
                    c7639sQ.r(false);
                }
                c7639sQ2 = c7639sQ;
            } else {
                objG = AbstractC6494o8.g(-288526353, -288520800, c7639sQ);
                if (objG == c6536oI) {
                    objG = new r(interfaceC6123mk1, 12);
                    c7639sQ.l0(objG);
                }
                InterfaceC0035Ai0 interfaceC0035Ai11114 = (InterfaceC0035Ai0) objG;
                objI2 = AbstractC9355yo2.i(-288519265, c7639sQ, false);
                if (objI2 == c6536oI) {
                    objI2 = new r(interfaceC6123mk1, 13);
                    c7639sQ.l0(objI2);
                }
                InterfaceC0035Ai0 interfaceC0035Ai11115 = (InterfaceC0035Ai0) objI2;
                objI3 = AbstractC9355yo2.i(-288517694, c7639sQ, false);
                if (objI3 == c6536oI) {
                    objI3 = new r(interfaceC6123mk1, 7);
                    c7639sQ.l0(objI3);
                }
                c7639sQ.r(false);
                c7639sQ2 = c7639sQ;
                d(c5303jh, str3, true, interfaceC0139Bi0, interfaceC0035Ai11114, interfaceC0035Ai11115, (InterfaceC0035Ai0) objI3, interfaceC0035Ai2, c7639sQ, ((i6 >> 3) & 112) | 1794056 | ((i6 >> 6) & 896) | ((i6 << 9) & 7168) | ((i6 << 12) & 29360128));
                c7639sQ2.r(false);
            }
            c7639sQ2.r(true);
            interfaceC3170bi2 = c2527Yh1;
            str4 = str3;
            interfaceC0035Ai3 = interfaceC0035Ai2;
            z2 = true;
        }
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C0962Jg(interfaceC0139Bi0, interfaceC3170bi2, str4, interfaceC0035Ai3, z2, i, i2);
        }
    }

    public static final void b(int i, C7639sQ c7639sQ, String str) {
        int i2;
        c7639sQ.d0(431203469);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1L = d.l(c2527Yh1, 52);
            QW1 qw1 = RW1.a;
            InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(interfaceC3170bi1L, qw1);
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            InterfaceC3170bi1 interfaceC3170bi1B = a.b(interfaceC3170bi1A, C8427vM.b(0.22f, C4506gi.c().k), AbstractC5416k63.a);
            float f = 2;
            c4506gi.a();
            InterfaceC3170bi1 interfaceC3170bi1B2 = C4401gJ2.b(f, C4506gi.c().k, interfaceC3170bi1B, qw1);
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
            int i3 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B2);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ, i3, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            C6986pz0 c6986pz0D = AbstractC3707di3.d();
            c4506gi.a();
            AbstractC3760dw0.a(c6986pz0D, null, d.l(c2527Yh1, 26), C4506gi.c().p, c7639sQ, 432, 0);
            c7639sQ.r(true);
            String strD = PU1.d(c2527Yh1, 10, c7639sQ, R.string.settings_safety_applock_label, c7639sQ);
            c4506gi.a();
            DA2.b(strD, null, C4506gi.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.P(), c7639sQ, 0, 0, 65530);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
            c4506gi.a();
            DA2.b(str, null, C4506gi.c().p, 0L, null, null, null, 0L, null, new C9131xz2(3), 0L, 0, false, 0, 0, null, C6536oI.S(), c7639sQ, i2 & 14, 0, 65018);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7005q3(str, i, 1);
        }
    }

    public static final void c(int i, C7639sQ c7639sQ, String str) {
        int i2;
        c7639sQ.d0(1732988212);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
            C4506gi.a.a();
            DA2.b(str, d.d(C2527Yh1.b, 0.9f), C4506gi.c().o, 0L, null, null, null, 0L, null, new C9131xz2(3), 0L, 0, false, 0, 0, null, za2B0, c7639sQ, (i2 & 14) | 48, 0, 65016);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7005q3(str, i, 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:104:0x0428  */
    /* JADX WARN: Code duplicated, block: B:106:0x0447 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:107:0x0449  */
    /* JADX WARN: Code duplicated, block: B:109:0x046f  */
    /* JADX WARN: Code duplicated, block: B:110:0x0488  */
    /* JADX WARN: Code duplicated, block: B:112:0x048e  */
    /* JADX WARN: Code duplicated, block: B:113:0x04af  */
    /* JADX WARN: Code duplicated, block: B:115:0x04e5  */
    /* JADX WARN: Code duplicated, block: B:117:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:119:0x0548  */
    /* JADX WARN: Code duplicated, block: B:121:0x0558  */
    /* JADX WARN: Code duplicated, block: B:122:0x056b  */
    /* JADX WARN: Code duplicated, block: B:125:0x0585  */
    /* JADX WARN: Code duplicated, block: B:127:0x058d  */
    /* JADX WARN: Code duplicated, block: B:132:0x05a1  */
    /* JADX WARN: Code duplicated, block: B:135:0x05d3  */
    /* JADX WARN: Code duplicated, block: B:136:0x05de  */
    /* JADX WARN: Code duplicated, block: B:139:0x05f3  */
    /* JADX WARN: Code duplicated, block: B:140:0x0618  */
    /* JADX WARN: Code duplicated, block: B:143:0x062a  */
    /* JADX WARN: Code duplicated, block: B:146:0x0634  */
    /* JADX WARN: Code duplicated, block: B:148:0x063f  */
    /* JADX WARN: Code duplicated, block: B:153:0x0656  */
    /* JADX WARN: Code duplicated, block: B:156:0x06a3  */
    /* JADX WARN: Code duplicated, block: B:158:0x06b5  */
    /* JADX WARN: Code duplicated, block: B:163:0x06cb  */
    /* JADX WARN: Code duplicated, block: B:167:0x0722 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:172:0x073a  */
    /* JADX WARN: Code duplicated, block: B:174:0x075e  */
    /* JADX WARN: Code duplicated, block: B:176:0x0765  */
    /* JADX WARN: Code duplicated, block: B:178:0x076d  */
    /* JADX WARN: Code duplicated, block: B:181:0x077d  */
    /* JADX WARN: Code duplicated, block: B:183:0x078b  */
    /* JADX WARN: Code duplicated, block: B:188:0x07aa  */
    /* JADX WARN: Code duplicated, block: B:193:0x07e6  */
    /* JADX WARN: Code duplicated, block: B:194:0x07fb  */
    /* JADX WARN: Code duplicated, block: B:197:0x080e  */
    /* JADX WARN: Code duplicated, block: B:198:0x0823  */
    /* JADX WARN: Code duplicated, block: B:202:0x085f  */
    /* JADX WARN: Code duplicated, block: B:205:0x0880  */
    /* JADX WARN: Code duplicated, block: B:207:0x089b  */
    /* JADX WARN: Code duplicated, block: B:211:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x025e  */
    /* JADX WARN: Code duplicated, block: B:71:0x0267  */
    /* JADX WARN: Code duplicated, block: B:74:0x027d  */
    /* JADX WARN: Code duplicated, block: B:76:0x0283  */
    /* JADX WARN: Code duplicated, block: B:79:0x0320  */
    /* JADX WARN: Code duplicated, block: B:80:0x0322  */
    /* JADX WARN: Code duplicated, block: B:83:0x032c  */
    /* JADX WARN: Code duplicated, block: B:85:0x0346  */
    /* JADX WARN: Code duplicated, block: B:87:0x034a  */
    /* JADX WARN: Code duplicated, block: B:89:0x0365  */
    /* JADX WARN: Code duplicated, block: B:94:0x0381  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v80 */
    /* JADX WARN: Type inference failed for: r0v81, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v97 */
    /* JADX WARN: Type inference failed for: r13v10, types: [sQ] */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v6, types: [sQ] */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r2v18, types: [sQ] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v34, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [boolean, int] */
    public static final void d(C5303jh c5303jh, String str, boolean z, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0035Ai0 interfaceC0035Ai1, InterfaceC0035Ai0 interfaceC0035Ai2, InterfaceC0035Ai0 interfaceC0035Ai3, C7639sQ c7639sQ, int i) {
        InterfaceC6123mk1 interfaceC6123mk1;
        MP mp;
        String strI;
        CD1 cd1;
        int i2;
        C4506gi c4506gi;
        InterfaceC6123mk1 interfaceC6123mk2;
        boolean z2;
        CD1 cd2;
        int i3;
        boolean z3;
        boolean zH;
        Object objQ;
        InterfaceC6123mk1 interfaceC6123mk3;
        InterfaceC6123mk1 interfaceC6123mk4;
        InterfaceC6123mk1 interfaceC6123mk5;
        C6536oI c6536oI;
        int i4;
        ?? r3;
        ?? r2;
        float f;
        float f2;
        ?? r14;
        C2527Yh1 c2527Yh1;
        InterfaceC6123mk1 interfaceC6123mk6;
        ?? r13;
        ?? r15;
        ?? r16;
        int i5;
        long jC;
        String strJ;
        ?? r17;
        ?? r18;
        C2527Yh1 c2527Yh2;
        CD1 cd3;
        InterfaceC6123mk1 interfaceC6123mk7;
        ?? r4;
        C2527Yh1 c2527Yh3;
        C2527Yh1 c2527Yh4;
        C3118bX1 c3118bX1B;
        int i6;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        BO1 bo1G;
        ?? r0;
        Object objQ2;
        InterfaceC6123mk1 interfaceC6123mk8;
        JN jnM;
        int i7;
        ?? r5;
        float f3;
        boolean z4;
        c7639sQ.d0(-940666311);
        Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
        Context applicationContext = context.getApplicationContext();
        Object objQ3 = c7639sQ.Q();
        C6536oI c6536oI2 = C6300nQ.a;
        if (objQ3 == c6536oI2) {
            objQ3 = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
        }
        WU wu = ((DQ) objQ3).O;
        InterfaceC2142Up0 interfaceC2142Up0 = (InterfaceC2142Up0) c7639sQ.l(CQ.j);
        c7639sQ.b0(490493733);
        Object objQ4 = c7639sQ.Q();
        if (objQ4 == c6536oI2) {
            C0772Hk1 c0772Hk1 = WD1.a;
            ED1 ed1E = WD1.e(applicationContext);
            if (ed1E == null || (objQ4 = ed1E.e) == null) {
                objQ4 = CD1.DIGITS;
            }
            c7639sQ.l0(objQ4);
        }
        CD1 cd4 = (CD1) objQ4;
        Object objI = AbstractC9355yo2.i(490495399, c7639sQ, false);
        if (objI == c6536oI2) {
            C0772Hk1 c0772Hk2 = WD1.a;
            ED1 ed1E2 = WD1.e(applicationContext);
            objI = Integer.valueOf(ed1E2 != null ? ed1E2.f : 0);
            c7639sQ.l0(objI);
        }
        int iIntValue = ((Number) objI).intValue();
        c7639sQ.r(false);
        c7639sQ.b0(490497122);
        Object objQ5 = c7639sQ.Q();
        H53 h53 = H53.Y;
        if (objQ5 == c6536oI2) {
            objQ5 = T03.h("", h53);
            c7639sQ.l0(objQ5);
        }
        InterfaceC6123mk1 interfaceC6123mk9 = (InterfaceC6123mk1) objQ5;
        Object objI2 = AbstractC9355yo2.i(490498661, c7639sQ, false);
        if (objI2 == c6536oI2) {
            objI2 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objI2);
        }
        InterfaceC6123mk1 interfaceC6123mk10 = (InterfaceC6123mk1) objI2;
        Object objI3 = AbstractC9355yo2.i(490500301, c7639sQ, false);
        if (objI3 == c6536oI2) {
            objI3 = T03.h(null, h53);
            c7639sQ.l0(objI3);
        }
        InterfaceC6123mk1 interfaceC6123mk11 = (InterfaceC6123mk1) objI3;
        Object objI4 = AbstractC9355yo2.i(490502405, c7639sQ, false);
        if (objI4 == c6536oI2) {
            objI4 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objI4);
        }
        InterfaceC6123mk1 interfaceC6123mk12 = (InterfaceC6123mk1) objI4;
        Object objI5 = AbstractC9355yo2.i(490504102, c7639sQ, false);
        if (objI5 == c6536oI2) {
            objI5 = S03.e(0L);
            c7639sQ.l0(objI5);
        }
        C8590vy1 c8590vy1 = (C8590vy1) objI5;
        Object objI6 = AbstractC9355yo2.i(490505988, c7639sQ, false);
        if (objI6 == c6536oI2) {
            objI6 = R03.d(0);
            c7639sQ.l0(objI6);
        }
        C8322uy1 c8322uy1 = (C8322uy1) objI6;
        Object objI7 = AbstractC9355yo2.i(490507915, c7639sQ, false);
        if (objI7 == c6536oI2) {
            objI7 = T03.h(null, h53);
            c7639sQ.l0(objI7);
        }
        InterfaceC6123mk1 interfaceC6123mk13 = (InterfaceC6123mk1) objI7;
        Object objI8 = AbstractC9355yo2.i(490512933, c7639sQ, false);
        if (objI8 == c6536oI2) {
            objI8 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objI8);
        }
        InterfaceC6123mk1 interfaceC6123mk14 = (InterfaceC6123mk1) objI8;
        Object objI9 = AbstractC9355yo2.i(490514725, c7639sQ, false);
        if (objI9 == c6536oI2) {
            objI9 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objI9);
        }
        InterfaceC6123mk1 interfaceC6123mk15 = (InterfaceC6123mk1) objI9;
        Object objI10 = AbstractC9355yo2.i(490516421, c7639sQ, false);
        if (objI10 == c6536oI2) {
            objI10 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objI10);
        }
        InterfaceC6123mk1 interfaceC6123mk16 = (InterfaceC6123mk1) objI10;
        c7639sQ.r(false);
        boolean z5 = c5303jh.a.getBoolean("voice_unlock", false);
        InterfaceC6123mk1 interfaceC6123mk17 = interfaceC6123mk9;
        A03.e(c7639sQ, new C1170Lg(c5303jh, applicationContext, interfaceC6123mk15, interfaceC6123mk16, c8590vy1, null), UG2.a);
        A03.e(c7639sQ, new C1377Ng(c8590vy1, applicationContext, null), Boolean.valueOf(c8590vy1.h() > 0));
        String strI2 = AbstractC5952m63.i(R.string.settings_safety_applock_finger_title, c7639sQ);
        String strI3 = AbstractC5952m63.i(R.string.settings_safety_applock_finger_sub, c7639sQ);
        String strI4 = AbstractC5952m63.i(R.string.settings_safety_applock_use_maya_pin, c7639sQ);
        Boolean bool = (Boolean) interfaceC6123mk15.getValue();
        bool.getClass();
        C3639dU c3639dU = (C3639dU) wu;
        A03.e(c7639sQ, new C1481Og(z, interfaceC6123mk15, context, strI2, strI3, strI4, interfaceC6123mk11, interfaceC2142Up0, c3639dU, interfaceC0139Bi0, interfaceC6123mk13, applicationContext, interfaceC6123mk14, null), bool);
        C2527Yh1 c2527Yh5 = C2527Yh1.b;
        float f4 = 18;
        InterfaceC3170bi1 interfaceC3170bi1N = androidx.compose.foundation.layout.a.n(AbstractC9058xh3.d(Dg3.n(d.c), AbstractC9058xh3.c(0, c7639sQ, 0, 1)), 22, f4);
        MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.b0, c7639sQ, 48);
        int i8 = c7639sQ.P;
        AB1 ab1N2 = c7639sQ.n();
        InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N);
        InterfaceC5228jQ.g.getClass();
        C4643hD0 c4643hD0 = C4962iQ.b;
        boolean z6 = c7639sQ.a instanceof InterfaceC5041ii;
        if (!z6) {
            AbstractC2904ai3.m();
            throw null;
        }
        c7639sQ.f0();
        if (c7639sQ.O) {
            c7639sQ.m(c4643hD0);
        } else {
            c7639sQ.o0();
        }
        MP mp2 = C4962iQ.f;
        Ve3.g(c7639sQ, mp2, mmA);
        MP mp3 = C4962iQ.e;
        Ve3.g(c7639sQ, mp3, ab1N2);
        MP mp4 = C4962iQ.g;
        if (!c7639sQ.O) {
            interfaceC6123mk1 = interfaceC6123mk15;
            if (!AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i8))) {
            }
            mp = C4962iQ.d;
            Ve3.g(c7639sQ, mp, interfaceC3170bi1C2);
            c7639sQ.b0(1588153355);
            if (str == null) {
                strI = AbstractC5952m63.i(R.string.settings_safety_applock_panel_heading, c7639sQ);
            } else {
                strI = str;
            }
            c7639sQ.r(false);
            b(0, c7639sQ, strI);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh5, 4));
            cd1 = CD1.TEXT;
            if (cd4 == cd1) {
                i2 = R.string.settings_safety_applock_enter_password;
            } else {
                i2 = R.string.settings_safety_applock_enter_pin;
            }
            String strI5 = AbstractC5952m63.i(i2, c7639sQ);
            ZA2 za2B0 = C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f);
            c4506gi = C4506gi.a;
            c4506gi.a();
            interfaceC6123mk2 = interfaceC6123mk1;
            DA2.b(strI5, null, C4506gi.c().q, 0L, null, null, null, 0L, null, new C9131xz2(3), 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 0, 0, 65018);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh5, f4));
            if (c8590vy1.h() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            cd2 = CD1.DIGITS;
            if (cd4 == cd2) {
                c7639sQ.b0(1988614525);
                int length = ((String) interfaceC6123mk17.getValue()).length();
                if (((String) interfaceC6123mk11.getValue()) != null) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                MD1.e(length, iIntValue, z4, c7639sQ, 48);
                c7639sQ.r(false);
                r3 = 0;
                i4 = iIntValue;
                r2 = c7639sQ;
                interfaceC6123mk5 = interfaceC6123mk11;
                c6536oI = c6536oI2;
            } else {
                i3 = 0;
                c7639sQ.b0(1988699031);
                String str2 = (String) interfaceC6123mk17.getValue();
                if (!z2 || e(interfaceC6123mk10)) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                C0412Dy1 c0412Dy1 = new C0412Dy1();
                C9476zG0 c9476zG0 = new C9476zG0(0, null, 7, 0, 123);
                InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh5, 0.86f);
                c7639sQ.b0(1588174766);
                zH = c7639sQ.h(z2);
                objQ = c7639sQ.Q();
                if (!zH || objQ == c6536oI2) {
                    interfaceC6123mk3 = interfaceC6123mk11;
                    interfaceC6123mk4 = interfaceC6123mk17;
                    objQ = new C1585Pg(z2, interfaceC6123mk4, interfaceC6123mk3, i3);
                    c7639sQ.l0(objQ);
                } else {
                    interfaceC6123mk3 = interfaceC6123mk11;
                    interfaceC6123mk4 = interfaceC6123mk17;
                }
                c7639sQ.r(false);
                interfaceC6123mk5 = interfaceC6123mk3;
                interfaceC6123mk17 = interfaceC6123mk4;
                c6536oI = c6536oI2;
                i4 = iIntValue;
                IH.i(str2, (InterfaceC0139Bi0) objQ, interfaceC3170bi1D, z3, false, null, null, null, null, null, null, null, null, false, c0412Dy1, c9476zG0, null, true, 0, 0, null, null, c7639sQ, 384, 12779520, 0, 4014064);
                C7639sQ c7639sQ2 = c7639sQ;
                r3 = 0;
                c7639sQ2.r(false);
                r2 = c7639sQ2;
            }
            f = 10;
            if (((Boolean) AbstractC6494o8.i(c2527Yh5, f, r2, interfaceC6123mk12)).booleanValue()) {
                if (z2 != 0) {
                    r2.b0(1588192211);
                    long jH = c8590vy1.h();
                    float f5 = MD1.a;
                    r2.b0(1386637734);
                    jC = AbstractC9316yf3.c((jH + ((long) 999)) / ((long) 1000), 1L);
                    if (jC < 60) {
                        r2.b0(77627545);
                        strJ = AbstractC5952m63.j(R.string.settings_safety_applock_secs, new Object[]{String.valueOf(jC)}, r2);
                        r2.r(r3);
                    } else if (jC < 3600) {
                        r2.b0(77630375);
                        strJ = AbstractC5952m63.j(R.string.settings_safety_applock_mins, new Object[]{String.valueOf((jC + ((long) 59)) / ((long) 60))}, r2);
                        r2.r(r3);
                    } else {
                        r2.b0(77633516);
                        strJ = AbstractC5952m63.j(R.string.settings_safety_applock_hours, new Object[]{String.valueOf((jC + ((long) 3599)) / ((long) 3600))}, r2);
                        r2.r(r3);
                    }
                    r2.r(r3);
                    c(r3, r2, AbstractC5952m63.j(R.string.settings_safety_applock_wait, new Object[]{strJ}, r2));
                    r2.r(r3);
                } else {
                    if (e(interfaceC6123mk10)) {
                        r2.b0(1989420773);
                        String strI6 = AbstractC5952m63.i(R.string.settings_safety_applock_checking, r2);
                        ZA2 za2B1 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                        c4506gi.a();
                        c2527Yh1 = c2527Yh5;
                        interfaceC6123mk6 = interfaceC6123mk12;
                        f2 = f;
                        DA2.b(strI6, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, c7639sQ, 0, 0, 65530);
                        C7639sQ c7639sQ3 = c7639sQ;
                        r15 = 0;
                        c7639sQ3.r(false);
                        r16 = c7639sQ3;
                    } else {
                        f2 = f;
                        r14 = r3;
                        c2527Yh1 = c2527Yh5;
                        interfaceC6123mk6 = interfaceC6123mk12;
                        r13 = r2;
                        if (((String) interfaceC6123mk5.getValue()) != null) {
                            r13.b0(1588200274);
                            c(r14 == true ? 1 : 0, r13, (String) interfaceC6123mk5.getValue());
                            r13.r(r14);
                            r16 = r13;
                            r15 = r14;
                        } else {
                            r13.b0(1989593536);
                            r13.r(r14);
                            r16 = r13;
                            r15 = r14;
                        }
                    }
                    i5 = 14;
                    r18 = r16;
                    r17 = r15;
                }
                c2527Yh2 = c2527Yh1;
                AbstractC4857i13.a(r18, d.f(c2527Yh2, i5));
                cd3 = cd4;
                if (cd3 == cd2) {
                    r18.b0(1989710995);
                    if (z2 == 0 || e(interfaceC6123mk10) || ((Boolean) interfaceC6123mk6.getValue()).booleanValue()) {
                        r0 = r17;
                    } else {
                        r0 = 1;
                    }
                    C1689Qg c1689Qg = new C1689Qg(i4, c3639dU, interfaceC0139Bi0, interfaceC2142Up0, interfaceC6123mk17, interfaceC6123mk5, interfaceC6123mk10, interfaceC6123mk13, interfaceC6123mk14, interfaceC6123mk6, c8322uy1, c8590vy1, applicationContext, context);
                    r18.b0(1588214175);
                    objQ2 = c7639sQ.Q();
                    if (objQ2 == c6536oI) {
                        interfaceC6123mk8 = interfaceC6123mk17;
                        objQ2 = new r(interfaceC6123mk8, i5);
                        r18.l0(objQ2);
                    } else {
                        interfaceC6123mk8 = interfaceC6123mk17;
                    }
                    InterfaceC0035Ai0 interfaceC0035Ai4 = (InterfaceC0035Ai0) objQ2;
                    interfaceC6123mk7 = interfaceC6123mk2;
                    if (((Boolean) AbstractC6494o8.h(r18, r17, 1588216323, interfaceC6123mk7)).booleanValue()) {
                        jnM = ZF2.m(609054058, r18, new C1897Sg(strI2, context, strI3, strI4, interfaceC6123mk5, interfaceC2142Up0, c3639dU, interfaceC0139Bi0, interfaceC6123mk13, applicationContext, interfaceC6123mk14));
                    } else {
                        jnM = null;
                    }
                    r18.r(r17);
                    MD1.f(r0, c1689Qg, interfaceC0035Ai4, jnM, c7639sQ, 384, 0);
                    i7 = i4;
                    if (4 <= i7 || i7 >= 7) {
                        AbstractC4857i13.a(r18, d.f(c2527Yh2, f2));
                        if (!z2 || e(interfaceC6123mk10) || ((String) interfaceC6123mk8.getValue()).length() < 4) {
                            r5 = r17;
                            f3 = 0.86f;
                        } else {
                            f3 = 0.86f;
                            r5 = 1;
                        }
                        IH.c(new C2001Tg(0, c3639dU, interfaceC0139Bi0, interfaceC2142Up0, interfaceC6123mk8, interfaceC6123mk10, interfaceC6123mk5, interfaceC6123mk13, interfaceC6123mk14, interfaceC6123mk6, c8322uy1, c8590vy1, applicationContext, context), d.d(c2527Yh2, f3), r5, null, null, null, null, null, null, RN.a, c7639sQ, 805306416, 504);
                    }
                    r18.r(r17);
                    c2527Yh3 = c2527Yh2;
                } else {
                    cd3 = cd3;
                    InterfaceC6123mk1 interfaceC6123mk18 = interfaceC6123mk17;
                    interfaceC6123mk7 = interfaceC6123mk2;
                    r18.b0(1990844138);
                    if (z2 == 0 || e(interfaceC6123mk10) || ((String) interfaceC6123mk18.getValue()).length() <= 0) {
                        r4 = r17;
                    } else {
                        r4 = 1;
                    }
                    c2527Yh3 = c2527Yh2;
                    IH.c(new C2001Tg(1, c3639dU, interfaceC0139Bi0, interfaceC2142Up0, interfaceC6123mk18, interfaceC6123mk10, interfaceC6123mk5, interfaceC6123mk13, interfaceC6123mk14, interfaceC6123mk6, c8322uy1, c8590vy1, applicationContext, context), d.d(
                    /*  JADX ERROR: Method code generation error
                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0708: INVOKE 
                          (wrap Tg:0x06f2: CONSTRUCTOR 
                          (1 int)
                          (r52v1 'c3639dU' dU)
                          (r80v0 'interfaceC0139Bi0' Bi0)
                          (r32v1 'interfaceC2142Up0' Up0)
                          (r7v10 'interfaceC6123mk18' mk1)
                          (r33v1 'interfaceC6123mk10' mk1)
                          (r40v1 'interfaceC6123mk5' mk1)
                          (r38v1 'interfaceC6123mk13' mk1)
                          (r39v1 'interfaceC6123mk14' mk1)
                          (r34v5 'interfaceC6123mk6' mk1)
                          (r37v1 'c8322uy1' uy1)
                          (r4v24 'c8590vy1' vy1)
                          (r13v0 'applicationContext' android.content.Context)
                          (r31v1 'context' android.content.Context)
                         A[MD:(int, dU, Bi0, Up0, mk1, mk1, mk1, mk1, mk1, mk1, uy1, vy1, android.content.Context, android.content.Context):void (m), WRAPPED] call: Tg.<init>(int, dU, Bi0, Up0, mk1, mk1, mk1, mk1, mk1, mk1, uy1, vy1, android.content.Context, android.content.Context):void type: CONSTRUCTOR)
                          (wrap bi1:0x06ce: INVOKE (r75v0 ?? I:??[OBJECT, ARRAY]), (0.86f float) STATIC call: androidx.compose.foundation.layout.d.d(bi1, float):bi1 A[MD:(bi1, float):bi1 (m), WRAPPED])
                          (r2v21 'r4' ?? I:boolean)
                          (null E92)
                          (null Au)
                          (null Fu)
                          (null or)
                          (null Sx1)
                          (null Qj1)
                          (wrap JN:0x06f5: SGET  A[WRAPPED] RN.b JN)
                          (r85v0 'c7639sQ' sQ)
                          (805306416 int)
                          (504 int)
                         STATIC call: IH.c(Ai0, bi1, boolean, E92, Au, Fu, or, Sx1, Qj1, Gi0, sQ, int, int):void A[MD:(Ai0, bi1, boolean, E92, Au, Fu, or, Sx1, Qj1, Gi0, sQ, int, int):void (m)] in method: bb3.d(jh, java.lang.String, boolean, Bi0, Ai0, Ai0, Ai0, Ai0, sQ, int):void, file: classes.dex
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                        	at java.base/java.util.ArrayList.forEach(Unknown Source)
                        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                        	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                        	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
                        	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
                        	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
                        	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
                        	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
                        	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
                        	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                        	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                        	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
                        	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                        	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                        	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                        	at jadx.core.ProcessClass.process(ProcessClass.java:89)
                        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
                        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
                        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
                        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:320)
                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r75v0 ??
                        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                        */
                    /*
                        Method dump skipped, instruction units count: 2213
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.AbstractC3137bb3.d(jh, java.lang.String, boolean, Bi0, Ai0, Ai0, Ai0, Ai0, sQ, int):void");
                }

                public static final boolean e(InterfaceC6123mk1 interfaceC6123mk1) {
                    return ((Boolean) interfaceC6123mk1.getValue()).booleanValue();
                }

                public static final void f(long j, C7639sQ c7639sQ, int i) {
                    int i2;
                    c7639sQ.d0(-1352596946);
                    if ((i & 14) == 0) {
                        i2 = (c7639sQ.f(j) ? 4 : 2) | i;
                    } else {
                        i2 = i;
                    }
                    if ((i2 & 11) == 2 && c7639sQ.F()) {
                        c7639sQ.V();
                    } else {
                        AbstractC1837Rr.a(a.b(d.m(C2527Yh1.b, 16, 32), j, AbstractC5416k63.a), c7639sQ, 0);
                    }
                    BO1 bo1V = c7639sQ.v();
                    if (bo1V != null) {
                        bo1V.d = new WD(j, i, 9);
                    }
                }

                public static final void g(int i, C7639sQ c7639sQ) {
                    c7639sQ.d0(-585588587);
                    if (i == 0 && c7639sQ.F()) {
                        c7639sQ.V();
                    } else {
                        A03.i(null, false, 0.0f, 0.0f, null, ZF2.m(-1943561121, c7639sQ, new C6995q1((Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b), 13)), c7639sQ, 196608, 31);
                    }
                    BO1 bo1V = c7639sQ.v();
                    if (bo1V != null) {
                        bo1V.d = new C6233n91(i, 21);
                    }
                }

                public static final void h(InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0035Ai0 interfaceC0035Ai1, C7639sQ c7639sQ, int i) {
                    int i2;
                    InterfaceC4174fU interfaceC4174fU;
                    InterfaceC6123mk1 interfaceC6123mk1;
                    C2527Yh1 c2527Yh1;
                    boolean z;
                    boolean z2;
                    float f;
                    int i3;
                    InterfaceC0035Ai0 interfaceC0035Ai2;
                    long jD;
                    int i4;
                    long jC;
                    float f2;
                    boolean z3;
                    int i5;
                    boolean z4;
                    C7639sQ c7639sQ2 = c7639sQ;
                    c7639sQ2.d0(-1952989628);
                    if ((i & 14) == 0) {
                        i2 = (c7639sQ2.i(interfaceC0035Ai0) ? 4 : 2) | i;
                    } else {
                        i2 = i;
                    }
                    if ((i & 112) == 0) {
                        i2 |= c7639sQ2.i(interfaceC0035Ai1) ? 32 : 16;
                    }
                    int i6 = i2;
                    if ((i6 & 91) == 18 && c7639sQ.F()) {
                        c7639sQ.V();
                        i3 = i;
                        interfaceC0035Ai2 = interfaceC0035Ai1;
                    } else {
                        Context applicationContext = ((Context) c7639sQ2.l(AndroidCompositionLocals_androidKt.b)).getApplicationContext();
                        Object objQ = c7639sQ.Q();
                        C6536oI c6536oI = C6300nQ.a;
                        if (objQ == c6536oI) {
                            objQ = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ2);
                        }
                        WU wu = ((DQ) objQ).O;
                        InterfaceC2142Up0 interfaceC2142Up0 = (InterfaceC2142Up0) c7639sQ2.l(CQ.j);
                        c7639sQ2.b0(1551532);
                        Object objQ2 = c7639sQ.Q();
                        if (objQ2 == c6536oI) {
                            objQ2 = AbstractC9048xf3.b(System.nanoTime());
                            c7639sQ2.l0(objQ2);
                        }
                        PN1 pn1 = (PN1) objQ2;
                        Object objI = AbstractC9355yo2.i(1553375, c7639sQ2, false);
                        H53 h53 = H53.Y;
                        if (objI == c6536oI) {
                            objI = T03.h(AbstractC7587sD.d(pn1, null), h53);
                            c7639sQ2.l0(objI);
                        }
                        InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objI;
                        Object objI2 = AbstractC9355yo2.i(1555774, c7639sQ2, false);
                        if (objI2 == c6536oI) {
                            objI2 = T03.h(null, h53);
                            c7639sQ2.l0(objI2);
                        }
                        InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objI2;
                        Object objI3 = AbstractC9355yo2.i(1558116, c7639sQ2, false);
                        if (objI3 == c6536oI) {
                            objI3 = AbstractC7896tN0.f(0, h53, c7639sQ2);
                        }
                        InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) objI3;
                        Object objI4 = AbstractC9355yo2.i(1560932, c7639sQ2, false);
                        if (objI4 == c6536oI) {
                            interfaceC4174fU = null;
                            objI4 = T03.h(null, h53);
                            c7639sQ2.l0(objI4);
                        } else {
                            interfaceC4174fU = null;
                        }
                        InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) objI4;
                        c7639sQ2.r(false);
                        A03.e(c7639sQ2, new C3163bh(interfaceC4174fU, interfaceC6123mk3, applicationContext), UG2.a);
                        C2527Yh1 c2527Yh2 = C2527Yh1.b;
                        float f3 = 18;
                        InterfaceC3170bi1 interfaceC3170bi1N = androidx.compose.foundation.layout.a.n(AbstractC9058xh3.d(Dg3.n(d.c), AbstractC9058xh3.c(0, c7639sQ2, 0, 1)), 22, f3);
                        MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.b0, c7639sQ2, 48);
                        int i7 = c7639sQ2.P;
                        AB1 ab1N = c7639sQ.n();
                        InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1N);
                        InterfaceC5228jQ.g.getClass();
                        C4643hD0 c4643hD0 = C4962iQ.b;
                        if (!(c7639sQ2.a instanceof InterfaceC5041ii)) {
                            AbstractC2904ai3.m();
                            throw null;
                        }
                        c7639sQ.f0();
                        if (c7639sQ2.O) {
                            c7639sQ2.m(c4643hD0);
                        } else {
                            c7639sQ.o0();
                        }
                        Ve3.g(c7639sQ2, C4962iQ.f, mmA);
                        Ve3.g(c7639sQ2, C4962iQ.e, ab1N);
                        MP mp = C4962iQ.g;
                        if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i7))) {
                            AbstractC6494o8.n(i7, c7639sQ2, i7, mp);
                        }
                        Ve3.g(c7639sQ2, C4962iQ.d, interfaceC3170bi1C);
                        b(0, c7639sQ2, AbstractC5952m63.i(R.string.settings_safety_applock_voice_heading, c7639sQ2));
                        float f4 = 14;
                        CM2 cm2 = (CM2) AbstractC6494o8.i(c2527Yh2, f4, c7639sQ2, interfaceC6123mk3);
                        int i8 = cm2 == null ? -1 : AbstractC4501gh.a[cm2.ordinal()];
                        if (i8 != -1) {
                            if (i8 != 1) {
                                c7639sQ2.b0(129877962);
                                if (cm2 == null) {
                                    cm2 = CM2.S;
                                }
                                c(0, c7639sQ2, AbstractC5952m63.i(p(cm2), c7639sQ2));
                                c7639sQ2.r(false);
                                interfaceC6123mk1 = interfaceC6123mk4;
                                c2527Yh1 = c2527Yh2;
                            } else {
                                c7639sQ2.b0(-270283174);
                                String strI = AbstractC5952m63.i(R.string.settings_safety_applock_voice_say, c7639sQ2);
                                ZA2 za2B0 = C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f);
                                C4506gi c4506gi = C4506gi.a;
                                c4506gi.a();
                                DA2.b(strI, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 0, 0, 65530);
                                float f5 = 10;
                                String strQ = AbstractC6552oM.Q(((C7319rD) AbstractC6494o8.i(c2527Yh2, f5, c7639sQ2, interfaceC6123mk2)).a, " ", null, null, null, 62);
                                long jM = Xa3.m(40);
                                C1794Rg0 c1794Rg0 = C1794Rg0.V;
                                if (AbstractC6647oh3.g()) {
                                    jD = AbstractC8407vH.d();
                                } else {
                                    c4506gi.a();
                                    jD = C4506gi.c().p;
                                }
                                DA2.b(strQ, null, jD, jM, null, c1794Rg0, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ, 199680, 0, 131026);
                                c7639sQ2 = c7639sQ;
                                EnumC7052qD enumC7052qD = ((C7319rD) AbstractC6494o8.i(c2527Yh2, 4, c7639sQ2, interfaceC6123mk2)).b;
                                c7639sQ2.b0(194712487);
                                int iOrdinal = enumC7052qD.ordinal();
                                if (iOrdinal == 0) {
                                    i4 = R.string.settings_safety_applock_colour_red;
                                } else if (iOrdinal == 1) {
                                    i4 = R.string.settings_safety_applock_colour_blue;
                                } else if (iOrdinal == 2) {
                                    i4 = R.string.settings_safety_applock_colour_green;
                                } else if (iOrdinal == 3) {
                                    i4 = R.string.settings_safety_applock_colour_yellow;
                                } else if (iOrdinal == 4) {
                                    i4 = R.string.settings_safety_applock_colour_white;
                                } else {
                                    if (iOrdinal != 5) {
                                        throw new C6288nN();
                                    }
                                    i4 = R.string.settings_safety_applock_colour_black;
                                }
                                String strI2 = AbstractC5952m63.i(i4, c7639sQ2);
                                String str = enumC7052qD.O;
                                String strG = AbstractC8011tn2.n(strI2, str) ? strI2 : NK.g(strI2, " · ", str);
                                c7639sQ2.r(false);
                                long jM2 = Xa3.m(26);
                                C1794Rg0 c1794Rg1 = C1794Rg0.U;
                                if (AbstractC6647oh3.g()) {
                                    jC = AbstractC8407vH.c();
                                } else {
                                    c4506gi.a();
                                    jC = C4506gi.c().k;
                                }
                                DA2.b(strG, null, jC, jM2, null, c1794Rg1, null, 0L, null, new C9131xz2(3), 0L, 0, false, 0, 0, null, null, c7639sQ, 199680, 0, 130514);
                                String strD = PU1.d(c2527Yh2, 8, c7639sQ2, R.string.settings_safety_applock_voice_how, c7639sQ2);
                                ZA2 za2B1 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                                c4506gi.a();
                                DA2.b(strD, null, C4506gi.c().q, 0L, null, null, null, 0L, null, new C9131xz2(3), 0L, 0, false, 0, 0, null, za2B1, c7639sQ, 0, 0, 65018);
                                if (((Number) AbstractC6494o8.i(c2527Yh2, f3, c7639sQ2, interfaceC6123mk4)).intValue() == 0) {
                                    f2 = 0.86f;
                                    z3 = true;
                                } else {
                                    f2 = 0.86f;
                                    z3 = false;
                                }
                                interfaceC6123mk1 = interfaceC6123mk4;
                                c2527Yh1 = c2527Yh2;
                                IH.c(new C3430ch((C3639dU) wu, interfaceC6123mk4, interfaceC6123mk5, applicationContext, interfaceC2142Up0, interfaceC0035Ai0, pn1, interfaceC6123mk2, 0), d.d(c2527Yh2, f2), z3, null, null, null, null, null, null, ZF2.m(-1558310137, c7639sQ2, new C3698dh(interfaceC6123mk1, 0)), c7639sQ, 805306416, 504);
                                EnumC7906tP2 enumC7906tP2 = (EnumC7906tP2) interfaceC6123mk5.getValue();
                                if (enumC7906tP2 == null) {
                                    z4 = false;
                                } else {
                                    AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, f5));
                                    switch (enumC7906tP2.ordinal()) {
                                        case 0:
                                            i5 = R.string.settings_safety_applock_voice_ready;
                                            break;
                                        case 1:
                                            i5 = R.string.settings_safety_applock_voice_no_owner;
                                            break;
                                        case 2:
                                            i5 = R.string.settings_safety_applock_voice_no_model;
                                            break;
                                        case 3:
                                            i5 = R.string.settings_safety_applock_voice_no_ear;
                                            break;
                                        case 4:
                                            i5 = R.string.settings_safety_applock_voice_mic_failed;
                                            break;
                                        case 5:
                                            i5 = R.string.settings_safety_applock_voice_too_short;
                                            break;
                                        case 6:
                                            i5 = R.string.settings_safety_applock_voice_not_sure;
                                            break;
                                        case 7:
                                            i5 = R.string.settings_safety_applock_voice_not_owner;
                                            break;
                                        case 8:
                                            i5 = R.string.settings_safety_applock_voice_words_wrong;
                                            break;
                                        case 9:
                                            i5 = R.string.settings_safety_applock_voice_colour_wrong;
                                            break;
                                        case 10:
                                            i5 = R.string.settings_safety_applock_voice_nothing;
                                            break;
                                        case 11:
                                            i5 = R.string.settings_safety_applock_voice_too_many;
                                            break;
                                        default:
                                            throw new C6288nN();
                                    }
                                    z4 = false;
                                    c(0, c7639sQ2, AbstractC5952m63.i(i5, c7639sQ2));
                                }
                                c7639sQ2.r(z4);
                            }
                            z = false;
                        } else {
                            interfaceC6123mk1 = interfaceC6123mk4;
                            c2527Yh1 = c2527Yh2;
                            f4 = f4;
                            c7639sQ2.b0(-270492734);
                            String strI3 = AbstractC5952m63.i(R.string.settings_safety_applock_checking, c7639sQ2);
                            ZA2 za2B2 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                            C4506gi.a.a();
                            DA2.b(strI3, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B2, c7639sQ, 0, 0, 65530);
                            z = false;
                            c7639sQ2.r(false);
                        }
                        String strD2 = PU1.d(c2527Yh1, f4, c7639sQ2, R.string.settings_safety_applock_voice_clone_note, c7639sQ2);
                        ZA2 za2R = C6536oI.R();
                        C4506gi.a.a();
                        DA2.b(strD2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, new C9131xz2(3), 0L, 0, false, 0, 0, null, za2R, c7639sQ, 0, 0, 65018);
                        if (((Number) AbstractC6494o8.i(c2527Yh1, 10, c7639sQ2, interfaceC6123mk1)).intValue() == 0) {
                            f = 0.86f;
                            z2 = true;
                        } else {
                            z2 = z;
                            f = 0.86f;
                        }
                        i3 = i;
                        interfaceC0035Ai2 = interfaceC0035Ai1;
                        IH.g(interfaceC0035Ai1, d.d(c2527Yh1, f), z2, null, null, null, null, null, null, RN.e, c7639sQ, ((i6 >> 3) & 14) | 805306416, 504);
                        c7639sQ2.r(true);
                    }
                    BO1 bo1V = c7639sQ.v();
                    if (bo1V != null) {
                        bo1V.d = new C8076u3(interfaceC0035Ai0, interfaceC0035Ai2, i3, 3);
                    }
                }

                public static final void i(String str, boolean z, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
                    int i2;
                    c7639sQ.d0(-3545043);
                    if ((i & 14) == 0) {
                        i2 = (c7639sQ.g(str) ? 4 : 2) | i;
                    } else {
                        i2 = i;
                    }
                    if ((i & 112) == 0) {
                        i2 |= c7639sQ.h(z) ? 32 : 16;
                    }
                    if ((i & 896) == 0) {
                        i2 |= c7639sQ.i(interfaceC0035Ai0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
                    }
                    int i3 = i2;
                    if ((i3 & 731) == 146 && c7639sQ.F()) {
                        c7639sQ.V();
                    } else {
                        JN jnM = ZF2.m(-99256738, c7639sQ, new C2237Vn(str, 24));
                        float f = AbstractC8231ud0.a;
                        C4506gi c4506gi = C4506gi.a;
                        c4506gi.a();
                        long j = C4506gi.c().k;
                        long j2 = C8427vM.d;
                        c4506gi.a();
                        long j3 = C4506gi.c().i;
                        c4506gi.a();
                        int i4 = i3 >> 3;
                        IH.d(z, interfaceC0035Ai0, jnM, null, false, null, null, null, AbstractC8231ud0.a(j3, C4506gi.c().q, j, j2, c7639sQ, 3452), null, null, null, c7639sQ, (i4 & 14) | 384 | (i4 & 112), 0, 3832);
                    }
                    BO1 bo1V = c7639sQ.v();
                    if (bo1V != null) {
                        bo1V.d = new AR(str, z, interfaceC0035Ai0, i, 4);
                    }
                }

                public static final void j(boolean z, InterfaceC0035Ai0 interfaceC0035Ai0, JN jn, C7639sQ c7639sQ, int i) {
                    int i2;
                    long jB;
                    InterfaceC3170bi1 interfaceC3170bi1B;
                    c7639sQ.d0(1530301105);
                    if ((i & 14) == 0) {
                        i2 = (c7639sQ.h(z) ? 4 : 2) | i;
                    } else {
                        i2 = i;
                    }
                    if ((i & 112) == 0) {
                        i2 |= c7639sQ.i(interfaceC0035Ai0) ? 32 : 16;
                    }
                    if ((i & 896) == 0) {
                        i2 |= c7639sQ.i(jn) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
                    }
                    if ((i2 & 731) == 146 && c7639sQ.F()) {
                        c7639sQ.V();
                    } else {
                        C2527Yh1 c2527Yh1 = C2527Yh1.b;
                        InterfaceC3170bi1 interfaceC3170bi1L = d.l(c2527Yh1, 68);
                        if (AbstractC6647oh3.g()) {
                            interfaceC3170bi1B = AbstractC6647oh3.f(c2527Yh1, z ? KH.S : KH.R, 20);
                        } else {
                            InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(c2527Yh1, RW1.b(20));
                            if (z) {
                                C4506gi.a.a();
                                jB = C8427vM.b(0.25f, C4506gi.c().k);
                            } else {
                                C4506gi.a.a();
                                jB = C4506gi.c().i;
                            }
                            interfaceC3170bi1B = a.b(interfaceC3170bi1A, jB, AbstractC5416k63.a);
                        }
                        InterfaceC3170bi1 interfaceC3170bi1E = a.e(interfaceC3170bi1L.k(interfaceC3170bi1B), false, null, null, interfaceC0035Ai0, 7);
                        InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
                        int i3 = c7639sQ.P;
                        AB1 ab1N = c7639sQ.n();
                        InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1E);
                        InterfaceC5228jQ.g.getClass();
                        C4643hD0 c4643hD0 = C4962iQ.b;
                        if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                            AbstractC2904ai3.m();
                            throw null;
                        }
                        c7639sQ.f0();
                        if (c7639sQ.O) {
                            c7639sQ.m(c4643hD0);
                        } else {
                            c7639sQ.o0();
                        }
                        Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E);
                        Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                        MP mp = C4962iQ.g;
                        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                            AbstractC6494o8.n(i3, c7639sQ, i3, mp);
                        }
                        Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                        AbstractC1258Mc0.l((i2 >> 6) & 14, jn, c7639sQ, true);
                    }
                    BO1 bo1V = c7639sQ.v();
                    if (bo1V != null) {
                        bo1V.d = new C4092f92(z, interfaceC0035Ai0, jn, i);
                    }
                }

                public static final void k(F91 f91, boolean z, C7038q92 c7038q92, C7639sQ c7639sQ, int i) {
                    int i2;
                    long jB;
                    long j;
                    c7639sQ.d0(1583746983);
                    if ((i & 14) == 0) {
                        i2 = (c7639sQ.g(f91) ? 4 : 2) | i;
                    } else {
                        i2 = i;
                    }
                    if ((i & 112) == 0) {
                        i2 |= c7639sQ.h(z) ? 32 : 16;
                    }
                    if ((i & 896) == 0) {
                        i2 |= c7639sQ.i(c7038q92) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
                    }
                    if ((i2 & 731) == 146 && c7639sQ.F()) {
                        c7639sQ.V();
                    } else {
                        C4506gi c4506gi = C4506gi.a;
                        c4506gi.a();
                        QW1 qw1B = RW1.b(C4506gi.b().P * 14);
                        C2527Yh1 c2527Yh1 = C2527Yh1.b;
                        InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(d.d(c2527Yh1, 1.0f), qw1B);
                        if (z) {
                            c4506gi.a();
                            jB = C8427vM.b(0.1f, C4506gi.c().k);
                        } else {
                            jB = C8427vM.g;
                        }
                        InterfaceC3170bi1 interfaceC3170bi1B = a.b(interfaceC3170bi1A, jB, AbstractC5416k63.a);
                        float f = 1;
                        if (z) {
                            c4506gi.a();
                            j = C4506gi.c().k;
                        } else {
                            c4506gi.a();
                            j = C4506gi.c().j;
                        }
                        InterfaceC3170bi1 interfaceC3170bi1E = a.e(C4401gJ2.b(f, j, interfaceC3170bi1B, qw1B), false, null, null, c7038q92, 7);
                        float f2 = AbstractC7156qc1.c;
                        InterfaceC3170bi1 interfaceC3170bi1M = androidx.compose.foundation.layout.a.m(interfaceC3170bi1E, f2);
                        C1309Mp c1309Mp = C8289uq0.Y;
                        Ki3 ki3 = AbstractC8255ui.a;
                        C3118bX1 c3118bX1B = AbstractC2850aX1.b(ki3, c1309Mp, c7639sQ, 48);
                        int i3 = c7639sQ.P;
                        AB1 ab1N = c7639sQ.n();
                        InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1M);
                        InterfaceC5228jQ.g.getClass();
                        C4643hD0 c4643hD0 = C4962iQ.b;
                        boolean z2 = c7639sQ.a instanceof InterfaceC5041ii;
                        if (!z2) {
                            AbstractC2904ai3.m();
                            throw null;
                        }
                        c7639sQ.f0();
                        if (c7639sQ.O) {
                            c7639sQ.m(c4643hD0);
                        } else {
                            c7639sQ.o0();
                        }
                        MP mp = C4962iQ.f;
                        Ve3.g(c7639sQ, mp, c3118bX1B);
                        MP mp2 = C4962iQ.e;
                        Ve3.g(c7639sQ, mp2, ab1N);
                        MP mp3 = C4962iQ.g;
                        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                            AbstractC6494o8.n(i3, c7639sQ, i3, mp3);
                        }
                        MP mp4 = C4962iQ.d;
                        Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                        QW1 qw1 = RW1.a;
                        InterfaceC3170bi1 interfaceC3170bi1A2 = AbstractC7183qh3.a(c2527Yh1, qw1);
                        c4506gi.a();
                        InterfaceC3170bi1 interfaceC3170bi1B2 = C4401gJ2.b(1, C4506gi.c().j, interfaceC3170bi1A2, qw1);
                        C3118bX1 c3118bX1B2 = AbstractC2850aX1.b(ki3, C8289uq0.X, c7639sQ, 0);
                        int i4 = c7639sQ.P;
                        AB1 ab1N2 = c7639sQ.n();
                        InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B2);
                        if (!z2) {
                            AbstractC2904ai3.m();
                            throw null;
                        }
                        c7639sQ.f0();
                        if (c7639sQ.O) {
                            c7639sQ.m(c4643hD0);
                        } else {
                            c7639sQ.o0();
                        }
                        Ve3.g(c7639sQ, mp, c3118bX1B2);
                        Ve3.g(c7639sQ, mp2, ab1N2);
                        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                            AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
                        }
                        Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
                        f(f91.f, c7639sQ, 0);
                        f(f91.h, c7639sQ, 0);
                        f(f91.k, c7639sQ, 0);
                        c7639sQ.r(true);
                        AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, f2));
                        if (1.0f <= 0.0d) {
                            throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                        }
                        LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
                        MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
                        int i5 = c7639sQ.P;
                        AB1 ab1N3 = c7639sQ.n();
                        InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, layoutWeightElement);
                        if (!z2) {
                            AbstractC2904ai3.m();
                            throw null;
                        }
                        c7639sQ.f0();
                        if (c7639sQ.O) {
                            c7639sQ.m(c4643hD0);
                        } else {
                            c7639sQ.o0();
                        }
                        Ve3.g(c7639sQ, mp, mmA);
                        Ve3.g(c7639sQ, mp2, ab1N3);
                        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                            AbstractC6494o8.n(i5, c7639sQ, i5, mp3);
                        }
                        Ve3.g(c7639sQ, mp4, interfaceC3170bi1C3);
                        String strI = AbstractC5952m63.i(f91.d, c7639sQ);
                        ZA2 za2B0 = C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f);
                        c4506gi.a();
                        DA2.b(strI, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 0, 0, 65530);
                        String strI2 = AbstractC5952m63.i(f91.e, c7639sQ);
                        ZA2 za2B1 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                        c4506gi.a();
                        DA2.b(strI2, androidx.compose.foundation.layout.a.q(c2527Yh1, 0.0f, 2, 0.0f, 0.0f, 13), C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, c7639sQ, 48, 0, 65528);
                        c7639sQ.r(true);
                        c7639sQ.b0(-389552685);
                        if (z) {
                            AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, AbstractC7156qc1.b));
                            C6986pz0 c6986pz0N = AbstractC6726p03.n();
                            String strI3 = AbstractC5952m63.i(R.string.settings_core_selected, c7639sQ);
                            c4506gi.a();
                            AbstractC3760dw0.a(c6986pz0N, strI3, d.l(c2527Yh1, 20), C4506gi.c().k, c7639sQ, 384, 0);
                        }
                        c7639sQ.r(false);
                        c7639sQ.r(true);
                    }
                    BO1 bo1V = c7639sQ.v();
                    if (bo1V != null) {
                        bo1V.d = new BR(f91, z, c7038q92, i, 11);
                    }
                }

                public static final void l(InterfaceC2142Up0 interfaceC2142Up0, C3639dU c3639dU, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC6123mk1 interfaceC6123mk1, Context context, InterfaceC6123mk1 interfaceC6123mk2, String str) {
                    ((C3046bF1) interfaceC2142Up0).a(0);
                    Long l = (Long) interfaceC6123mk1.getValue();
                    if (l != null) {
                        AbstractC5030if3.f(c3639dU, AbstractC5651l00.b, 0, new C2313Wg(context, l.longValue(), null), 2);
                    }
                    if (((Boolean) interfaceC6123mk2.getValue()).booleanValue() && str.equals("pin")) {
                        AbstractC5030if3.f(c3639dU, AbstractC5651l00.b, 0, new C2417Xg(2, null), 2);
                    }
                    interfaceC0139Bi0.k(str);
                }

                public static final void m(C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, Context context, InterfaceC2142Up0 interfaceC2142Up0, Context context2, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, C8322uy1 c8322uy1, InterfaceC6123mk1 interfaceC6123mk5, C8590vy1 c8590vy1, InterfaceC6123mk1 interfaceC6123mk6, String str) {
                    if (e(interfaceC6123mk1) || str.length() == 0) {
                        return;
                    }
                    interfaceC6123mk1.setValue(Boolean.TRUE);
                    interfaceC6123mk2.setValue(null);
                    AbstractC5030if3.f(c3639dU, null, 0, new C2895ah(context, str, interfaceC2142Up0, context2, c3639dU, interfaceC0139Bi0, interfaceC6123mk3, interfaceC6123mk4, c8322uy1, interfaceC6123mk5, interfaceC6123mk2, c8590vy1, interfaceC6123mk6, interfaceC6123mk1, null), 3);
                }

                public static final void n(int i, C7639sQ c7639sQ) {
                    C4643hD0 c4643hD0;
                    MP mp;
                    c7639sQ.d0(159940248);
                    if (i == 0 && c7639sQ.F()) {
                        c7639sQ.V();
                    } else {
                        C2527Yh1 c2527Yh1 = C2527Yh1.b;
                        InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh1, 1.0f);
                        float f = 24;
                        C4506gi c4506gi = C4506gi.a;
                        c4506gi.a();
                        InterfaceC3170bi1 interfaceC3170bi1A = a.a(AbstractC7183qh3.a(interfaceC3170bi1D, RW1.b(C4506gi.b().P * f)), AbstractC5386k03.e(), null, 6);
                        float f2 = AbstractC7156qc1.d;
                        InterfaceC3170bi1 interfaceC3170bi1M = androidx.compose.foundation.layout.a.m(interfaceC3170bi1A, f2);
                        C6536oI c6536oI = AbstractC8255ui.c;
                        C1206Lp c1206Lp = C8289uq0.a0;
                        MM mmA = KM.a(c6536oI, c1206Lp, c7639sQ, 0);
                        int i2 = c7639sQ.P;
                        AB1 ab1N = c7639sQ.n();
                        InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1M);
                        InterfaceC5228jQ.g.getClass();
                        C4643hD0 c4643hD1 = C4962iQ.b;
                        boolean z = c7639sQ.a instanceof InterfaceC5041ii;
                        if (!z) {
                            AbstractC2904ai3.m();
                            throw null;
                        }
                        c7639sQ.f0();
                        if (c7639sQ.O) {
                            c7639sQ.m(c4643hD1);
                        } else {
                            c7639sQ.o0();
                        }
                        MP mp2 = C4962iQ.f;
                        Ve3.g(c7639sQ, mp2, mmA);
                        MP mp3 = C4962iQ.e;
                        Ve3.g(c7639sQ, mp3, ab1N);
                        MP mp4 = C4962iQ.g;
                        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i2))) {
                            AbstractC6494o8.n(i2, c7639sQ, i2, mp4);
                        }
                        MP mp5 = C4962iQ.d;
                        Ve3.g(c7639sQ, mp5, interfaceC3170bi1C);
                        DA2.b(AbstractC5952m63.i(R.string.settings_core_theme_preview_greeting, c7639sQ), null, AbstractC5386k03.f().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.O(), c7639sQ, 0, 0, 65530);
                        float f3 = AbstractC7156qc1.b;
                        InterfaceC3170bi1 interfaceC3170bi1F = AbstractC9355yo2.f(c2527Yh1, f3, c7639sQ, c2527Yh1, 1.0f);
                        c4506gi.a();
                        InterfaceC3170bi1 interfaceC3170bi1B = a.b(AbstractC7183qh3.a(interfaceC3170bi1F, RW1.b(C4506gi.b().P * f)), AbstractC5386k03.f().h, AbstractC5416k63.a);
                        long j = AbstractC5386k03.f().j;
                        c4506gi.a();
                        InterfaceC3170bi1 interfaceC3170bi1M2 = androidx.compose.foundation.layout.a.m(C4401gJ2.b(1, j, interfaceC3170bi1B, RW1.b(C4506gi.b().P * f)), f2);
                        MM mmA2 = KM.a(c6536oI, c1206Lp, c7639sQ, 0);
                        int i3 = c7639sQ.P;
                        AB1 ab1N2 = c7639sQ.n();
                        InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1M2);
                        if (!z) {
                            AbstractC2904ai3.m();
                            throw null;
                        }
                        c7639sQ.f0();
                        if (c7639sQ.O) {
                            c4643hD0 = c4643hD1;
                            c7639sQ.m(c4643hD0);
                        } else {
                            c4643hD0 = c4643hD1;
                            c7639sQ.o0();
                        }
                        Ve3.g(c7639sQ, mp2, mmA2);
                        Ve3.g(c7639sQ, mp3, ab1N2);
                        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                            mp = mp4;
                            AbstractC6494o8.n(i3, c7639sQ, i3, mp);
                        } else {
                            mp = mp4;
                        }
                        Ve3.g(c7639sQ, mp5, interfaceC3170bi1C2);
                        MP mp6 = mp;
                        C4643hD0 c4643hD2 = c4643hD0;
                        DA2.b(AbstractC5952m63.i(R.string.settings_core_theme_preview_today, c7639sQ), null, AbstractC5386k03.f().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.N(), c7639sQ, 0, 0, 65530);
                        DA2.b(AbstractC5952m63.i(R.string.settings_core_theme_preview_body, c7639sQ), androidx.compose.foundation.layout.a.q(c2527Yh1, 0.0f, 4, 0.0f, 0.0f, 13), AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f), c7639sQ, 48, 0, 65528);
                        AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, AbstractC7156qc1.c));
                        C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
                        int i4 = c7639sQ.P;
                        AB1 ab1N3 = c7639sQ.n();
                        InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                        if (!z) {
                            AbstractC2904ai3.m();
                            throw null;
                        }
                        c7639sQ.f0();
                        if (c7639sQ.O) {
                            c7639sQ.m(c4643hD2);
                        } else {
                            c7639sQ.o0();
                        }
                        Ve3.g(c7639sQ, mp2, c3118bX1B);
                        Ve3.g(c7639sQ, mp3, ab1N3);
                        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                            AbstractC6494o8.n(i4, c7639sQ, i4, mp6);
                        }
                        Ve3.g(c7639sQ, mp5, interfaceC3170bi1C3);
                        AbstractC3248c11.a(AbstractC5952m63.i(R.string.settings_core_theme_preview_primary, c7639sQ), C8823wp2.Y, null, null, false, 0L, c7639sQ, 48, 60);
                        AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, f3));
                        DA2.b(AbstractC5952m63.i(R.string.settings_core_theme_preview_caption, c7639sQ), null, AbstractC5386k03.f().r, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
                        AbstractC9355yo2.l(c7639sQ, true, true, true);
                    }
                    BO1 bo1V = c7639sQ.v();
                    if (bo1V != null) {
                        bo1V.d = new C6233n91(i, 20);
                    }
                }

                public static Map o(InterfaceC3992en0 interfaceC3992en0) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Iterator itB = interfaceC3992en0.b();
                    while (itB.hasNext()) {
                        Object objA = interfaceC3992en0.a(itB.next());
                        Object c5230jQ1 = linkedHashMap.get(objA);
                        if (c5230jQ1 == null && !linkedHashMap.containsKey(objA)) {
                            c5230jQ1 = new C5230jQ1();
                        }
                        C5230jQ1 c5230jQ2 = (C5230jQ1) c5230jQ1;
                        c5230jQ2.O++;
                        linkedHashMap.put(objA, c5230jQ2);
                    }
                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                        if ((entry instanceof TE0) && !(entry instanceof WE0)) {
                            ZF2.o(entry, "kotlin.collections.MutableMap.MutableEntry");
                            throw null;
                        }
                        entry.setValue(Integer.valueOf(((C5230jQ1) entry.getValue()).O));
                    }
                    return ZF2.c(linkedHashMap);
                }

                public static final int p(CM2 cm2) {
                    int iOrdinal = cm2.ordinal();
                    if (iOrdinal == 0) {
                        return R.string.settings_safety_applock_voice_ready;
                    }
                    if (iOrdinal == 1) {
                        return R.string.settings_safety_applock_voice_no_mic;
                    }
                    if (iOrdinal == 2) {
                        return R.string.settings_safety_applock_voice_no_owner;
                    }
                    if (iOrdinal == 3) {
                        return R.string.settings_safety_applock_voice_no_model;
                    }
                    if (iOrdinal == 4) {
                        return R.string.settings_safety_applock_voice_no_ear;
                    }
                    throw new C6288nN();
                }
            }
