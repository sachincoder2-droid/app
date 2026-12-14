package defpackage;

import android.app.NotificationManager;
import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public abstract class Dg3 {
    public static final void a(String str, String str2, TZ0 tz0, C7639sQ c7639sQ, int i) {
        int i2;
        String str3;
        C6536oI c6536oI;
        C3639dU c3639dU;
        boolean z;
        InterfaceC6123mk1 interfaceC6123mk1;
        InterfaceC6123mk1 interfaceC6123mk2;
        c7639sQ.d0(1026105256);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.g(str2) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.i(tz0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            A03.e(c7639sQ, new C5172jC((Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b), null), UG2.a);
            InterfaceC6123mk1 interfaceC6123mk1F = I2.f(C4098fB.i, c7639sQ);
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI2 = C6300nQ.a;
            if (objQ == c6536oI2) {
                objQ = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
            }
            WU wu = ((DQ) objQ).O;
            c7639sQ.b0(-41817122);
            String string = AbstractC5868ln2.s0(str).toString();
            if (AbstractC8011tn2.o(string)) {
                string = AbstractC5952m63.i(R.string.toolsui_chess_you, c7639sQ);
            }
            String str4 = string;
            c7639sQ.r(false);
            String string2 = AbstractC5868ln2.s0(str2).toString();
            if (AbstractC8011tn2.o(string2)) {
                string2 = "Maya";
            }
            String str5 = string2;
            c7639sQ.b0(-41813046);
            Object objQ2 = c7639sQ.Q();
            H53 h53 = H53.Y;
            if (objQ2 == c6536oI2) {
                objQ2 = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objQ2);
            }
            InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objQ2;
            Object objI = AbstractC9355yo2.i(-41811190, c7639sQ, false);
            if (objI == c6536oI2) {
                objI = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objI);
            }
            InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) objI;
            Object objI2 = AbstractC9355yo2.i(-41809462, c7639sQ, false);
            if (objI2 == c6536oI2) {
                objI2 = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objI2);
            }
            c7639sQ.r(false);
            C3639dU c3639dU2 = (C3639dU) wu;
            AbstractC7956tb3.f(AbstractC5952m63.i(R.string.toolsui_carrom_title, c7639sQ), tz0, AbstractC5952m63.i(R.string.toolsui_gz_back, c7639sQ), null, false, null, AbstractC3615dO.a, ZF2.m(-1367725872, c7639sQ, new C7530s1(str5, str4, interfaceC6123mk1F, c3639dU2, (InterfaceC6123mk1) objI2, interfaceC6123mk3, interfaceC6123mk4)), c7639sQ, ((i2 >> 3) & 112) | 14155776, 56);
            c7639sQ.b0(-41648538);
            if (((Boolean) interfaceC6123mk3.getValue()).booleanValue()) {
                String strI = AbstractC5952m63.i(R.string.toolsui_carrom_new_title, c7639sQ);
                c7639sQ.b0(-41645157);
                Object objQ3 = c7639sQ.Q();
                c6536oI = c6536oI2;
                if (objQ3 == c6536oI) {
                    interfaceC6123mk2 = interfaceC6123mk3;
                    objQ3 = new MB(interfaceC6123mk2, 6);
                    c7639sQ.l0(objQ3);
                } else {
                    interfaceC6123mk2 = interfaceC6123mk3;
                }
                c7639sQ.r(false);
                c3639dU = c3639dU2;
                str3 = str5;
                z = false;
                AbstractC9564zb3.b(strI, (InterfaceC0035Ai0) objQ3, AbstractC5952m63.i(R.string.toolsui_proom_cancel, c7639sQ), ZF2.m(1363412002, c7639sQ, new Z6(str5, interfaceC6123mk1F, c3639dU2, interfaceC6123mk2)), null, null, false, c7639sQ, 3120, 112);
            } else {
                str3 = str5;
                c6536oI = c6536oI2;
                c3639dU = c3639dU2;
                z = false;
            }
            c7639sQ.r(z);
            if (((Boolean) interfaceC6123mk4.getValue()).booleanValue()) {
                String strJ = AbstractC5952m63.j(R.string.toolsui_carrom_quit_confirm, new Object[]{str3}, c7639sQ);
                c7639sQ.b0(-41621121);
                Object objQ4 = c7639sQ.Q();
                if (objQ4 == c6536oI) {
                    interfaceC6123mk1 = interfaceC6123mk4;
                    objQ4 = new MB(interfaceC6123mk1, 7);
                    c7639sQ.l0(objQ4);
                } else {
                    interfaceC6123mk1 = interfaceC6123mk4;
                }
                c7639sQ.r(z);
                AbstractC9564zb3.b(strJ, (InterfaceC0035Ai0) objQ4, AbstractC5952m63.i(R.string.toolsui_proom_cancel, c7639sQ), null, AbstractC5952m63.i(R.string.toolsui_carrom_quit_yes, c7639sQ), new OB(c3639dU, interfaceC6123mk1, 1), true, c7639sQ, 1572912, 8);
            }
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7583sC(str, str2, tz0, i, 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x005b  */
    /* JADX WARN: Code duplicated, block: B:36:0x005f  */
    /* JADX WARN: Code duplicated, block: B:40:0x008e  */
    /* JADX WARN: Code duplicated, block: B:42:? A[RETURN, SYNTHETIC] */
    public static final void b(C7328rF0 c7328rF0, String str, InterfaceC0139Bi0 interfaceC0139Bi0, C7639sQ c7639sQ, int i, int i2) {
        int i3;
        Object obj;
        Object obj2;
        Object obj3;
        BO1 bo1V;
        c7639sQ.d0(-597928621);
        if ((i & 14) == 0) {
            i3 = (c7639sQ.g(c7328rF0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= c7639sQ.g(str) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 == 0) {
            if ((i & 896) == 0) {
                obj = interfaceC0139Bi0;
                i3 |= c7639sQ.i(obj) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
            }
            if ((i3 & 731) == 146 || !c7639sQ.F()) {
                if (i4 != 0) {
                    obj2 = C0283Cs0.h0;
                } else {
                    obj2 = obj;
                }
                A03.f(c7328rF0.c(), Integer.valueOf(c7328rF0.e.h()), new AF0(c7328rF0, (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b), str, T03.o(obj2, c7639sQ), null), c7639sQ);
                obj3 = obj2;
            } else {
                c7639sQ.V();
                obj3 = obj;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C2185Va(c7328rF0, str, obj3, i, i2, 5);
            }
        }
        i3 |= 384;
        obj = interfaceC0139Bi0;
        if ((i3 & 731) == 146) {
            if (i4 != 0) {
                obj2 = C0283Cs0.h0;
            } else {
                obj2 = obj;
            }
            A03.f(c7328rF0.c(), Integer.valueOf(c7328rF0.e.h()), new AF0(c7328rF0, (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b), str, T03.o(obj2, c7639sQ), null), c7639sQ);
            obj3 = obj2;
        } else {
            if (i4 != 0) {
                obj2 = C0283Cs0.h0;
            } else {
                obj2 = obj;
            }
            A03.f(c7328rF0.c(), Integer.valueOf(c7328rF0.e.h()), new AF0(c7328rF0, (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b), str, T03.o(obj2, c7639sQ), null), c7639sQ);
            obj3 = obj2;
        }
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C2185Va(c7328rF0, str, obj3, i, i2, 5);
        }
    }

    public static final void c(NM nm, C7328rF0 c7328rF0, String str, C7639sQ c7639sQ, int i) {
        int i2;
        C7639sQ c7639sQ2;
        C2527Yh1 c2527Yh1;
        boolean z;
        c7639sQ.d0(65750571);
        if ((i & 112) == 0) {
            i2 = (c7639sQ.g(c7328rF0) ? 32 : 16) | i;
        } else {
            i2 = i;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.g(str) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i3 = i2;
        if ((i3 & 721) == 144 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            InterfaceC6268nI interfaceC6268nI = (InterfaceC6268nI) c7639sQ.l(CQ.d);
            c7639sQ.b0(364296932);
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (objQ == c6536oI) {
                objQ = T03.h(Boolean.FALSE, H53.Y);
                c7639sQ.l0(objQ);
            }
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
            c7639sQ.r(false);
            b(c7328rF0, str, null, c7639sQ, (i3 >> 3) & 126, 4);
            e(1, AbstractC5952m63.i(R.string.shell_setup_guide_step1, c7639sQ), c7639sQ, 6);
            e(2, AbstractC5952m63.i(R.string.shell_setup_guide_step2, c7639sQ), c7639sQ, 6);
            e(3, AbstractC5952m63.i(R.string.shell_setup_guide_step3, c7639sQ), c7639sQ, 6);
            e(4, AbstractC5952m63.i(R.string.shell_setup_guide_step4, c7639sQ), c7639sQ, 6);
            C2527Yh1 c2527Yh2 = C2527Yh1.b;
            AbstractC3248c11.c(PU1.d(c2527Yh2, AbstractC7156qc1.a, c7639sQ, R.string.shell_common_get_free_key, c7639sQ), new BF0(0, context, str), d.d(c2527Yh2, 1.0f), AbstractC6726p03.a0(), false, 0L, c7639sQ, 384, 48);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh2, AbstractC7156qc1.e));
            IH.i(c7328rF0.c(), new C5670l4(c7328rF0, context, str, interfaceC6123mk1), d.d(c2527Yh2, 1.0f), false, false, null, null, GO.a, null, ZF2.m(-2090092952, c7639sQ, new DF0(c7328rF0, 1)), null, null, null, false, c7328rF0.d() ? Rg3.e0 : new C0412Dy1(), null, null, true, 0, 0, null, AbstractC2904ai3.n(c7639sQ), c7639sQ, 817889664, 12582912, 0, 1949048);
            float f = AbstractC7156qc1.b;
            AbstractC3248c11.c(PU1.d(c2527Yh2, f, c7639sQ, R.string.shell_common_paste, c7639sQ), new C2397Xb((Object) interfaceC6268nI, (Object) context, str, (Object) c7328rF0, interfaceC6123mk1, 11), d.d(c2527Yh2, 1.0f), AbstractC6726p03.R(), false, 0L, c7639sQ, 384, 48);
            C3809e62 c3809e62 = S72.g;
            String strC = c7328rF0.c();
            c3809e62.getClass();
            String strB = C3809e62.b(strC);
            C5453kF0 c5453kF0A = c7328rF0.a();
            boolean zBooleanValue = ((Boolean) interfaceC6123mk1.getValue()).booleanValue();
            EnumC4567gx enumC4567gx = EnumC4567gx.P;
            if (zBooleanValue) {
                c7639sQ2 = c7639sQ;
                c7639sQ2.b0(-1589016207);
                c2527Yh1 = c2527Yh2;
                AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, f));
                AbstractC2904ai3.a(AbstractC5952m63.i(R.string.shell_setup_nothing_to_paste, c7639sQ2), null, enumC4567gx, c7639sQ, 384, 2);
                c7639sQ2.r(false);
            } else {
                c7639sQ2 = c7639sQ;
                c2527Yh1 = c2527Yh2;
                EnumC4567gx enumC4567gx2 = EnumC4567gx.Q;
                if (strB != null) {
                    c7639sQ2.b0(-1588783831);
                    AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, f));
                    AbstractC2904ai3.a(strB, null, enumC4567gx2, c7639sQ, 384, 2);
                    c7639sQ2.r(false);
                } else {
                    boolean zBooleanValue2 = ((Boolean) c7328rF0.c.getValue()).booleanValue();
                    EnumC4567gx enumC4567gx3 = EnumC4567gx.O;
                    if (zBooleanValue2) {
                        c7639sQ2.b0(-1588637821);
                        AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, f));
                        AbstractC2904ai3.a(AbstractC5952m63.i(R.string.shell_setup_checking_key, c7639sQ2), null, enumC4567gx3, c7639sQ, 384, 2);
                        c7639sQ2.r(false);
                    } else if (c5453kF0A != null) {
                        c7639sQ2.b0(-1588440878);
                        AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, f));
                        int i4 = c5453kF0A.b;
                        int iC = AbstractC0094Ax.C(i4);
                        if (iC != 0) {
                            z = true;
                            if (iC != 1) {
                                if (iC != 2) {
                                    throw new C6288nN();
                                }
                                enumC4567gx2 = enumC4567gx;
                            }
                        } else {
                            z = true;
                            enumC4567gx2 = enumC4567gx3;
                        }
                        AbstractC2904ai3.a(c5453kF0A.c, null, enumC4567gx2, c7639sQ, 0, 2);
                        if (i4 == 3) {
                            String strD = PU1.d(c2527Yh1, f, c7639sQ2, R.string.shell_setup_check_again, c7639sQ2);
                            C6986pz0 c6986pz0I0 = AbstractC6726p03.i0();
                            InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh1, 1.0f);
                            c7639sQ2.b0(364416053);
                            if ((i3 & 112) != 32) {
                                z = false;
                            }
                            Object objQ2 = c7639sQ.Q();
                            if (z || objQ2 == c6536oI) {
                                objQ2 = new CF0(c7328rF0, 1);
                                c7639sQ2.l0(objQ2);
                            }
                            c7639sQ2.r(false);
                            AbstractC3248c11.c(strD, (InterfaceC0035Ai0) objQ2, interfaceC3170bi1D, c6986pz0I0, false, 0L, c7639sQ, 384, 48);
                        }
                        c7639sQ2.r(false);
                    } else {
                        c7639sQ2 = c7639sQ2;
                        c2527Yh1 = c2527Yh1;
                        c7639sQ2.b0(-1587837184);
                        c7639sQ2.r(false);
                    }
                    float f2 = AbstractC7156qc1.d;
                    String strD2 = PU1.d(c2527Yh1, f2, c7639sQ2, R.string.shell_setup_key_privacy, c7639sQ2);
                    ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    C4506gi.a.a();
                    DA2.b(strD2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 0, 0, 65530);
                    AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, f2));
                }
            }
            c7639sQ2 = c7639sQ2;
            c2527Yh1 = c2527Yh1;
            float f3 = AbstractC7156qc1.d;
            String strD3 = PU1.d(c2527Yh1, f3, c7639sQ2, R.string.shell_setup_key_privacy, c7639sQ2);
            ZA2 za2B1 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
            C4506gi.a.a();
            DA2.b(strD3, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, c7639sQ, 0, 0, 65530);
            AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, f3));
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new B1(nm, c7328rF0, str, i, 22);
        }
    }

    public static final void d(S72 s72, MZ0 mz0, C2397Xb c2397Xb, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(835194868);
        Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
        Object objQ = c7639sQ.Q();
        C6536oI c6536oI = C6300nQ.a;
        if (objQ == c6536oI) {
            objQ = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
        }
        WU wu = ((DQ) objQ).O;
        C7328rF0 c7328rF0J = j(c7639sQ);
        InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) AbstractC6374ng3.d(new Object[0], null, C4643hD0.Z, c7639sQ, 3080, 6);
        c7639sQ.b0(-127851186);
        Object objQ2 = c7639sQ.Q();
        H53 h53 = H53.Y;
        if (objQ2 == c6536oI) {
            objQ2 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objQ2);
        }
        InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objQ2;
        Object objI = AbstractC9355yo2.i(-127849474, c7639sQ, false);
        if (objI == c6536oI) {
            objI = T03.h(null, h53);
            c7639sQ.l0(objI);
        }
        InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objI;
        c7639sQ.r(false);
        InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) AbstractC6374ng3.d(new Object[0], null, C4643hD0.b0, c7639sQ, 3080, 6);
        InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) AbstractC6374ng3.d(new Object[0], null, C4643hD0.c0, c7639sQ, 3080, 6);
        c7639sQ.b0(-127840850);
        Object objQ3 = c7639sQ.Q();
        if (objQ3 == c6536oI) {
            objQ3 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objQ3);
        }
        InterfaceC6123mk1 interfaceC6123mk6 = (InterfaceC6123mk1) objQ3;
        Object objI2 = AbstractC9355yo2.i(-127838945, c7639sQ, false);
        if (objI2 == c6536oI) {
            objI2 = T03.h(null, h53);
            c7639sQ.l0(objI2);
        }
        InterfaceC6123mk1 interfaceC6123mk7 = (InterfaceC6123mk1) objI2;
        c7639sQ.r(false);
        InterfaceC6123mk1 interfaceC6123mk8 = (InterfaceC6123mk1) AbstractC6374ng3.d(new Object[0], null, C4643hD0.a0, c7639sQ, 3080, 6);
        c7639sQ.b0(-127834418);
        Object objQ4 = c7639sQ.Q();
        if (objQ4 == c6536oI) {
            objQ4 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objQ4);
        }
        InterfaceC6123mk1 interfaceC6123mk9 = (InterfaceC6123mk1) objQ4;
        Object objI3 = AbstractC9355yo2.i(-127832695, c7639sQ, false);
        if (objI3 == c6536oI) {
            objI3 = new AtomicBoolean(false);
            c7639sQ.l0(objI3);
        }
        c7639sQ.r(false);
        UG2 ug2 = UG2.a;
        A03.e(c7639sQ, new GF0(context, interfaceC6123mk1, interfaceC6123mk3, interfaceC6123mk2, interfaceC6123mk4, interfaceC6123mk8, interfaceC6123mk6, interfaceC6123mk7, interfaceC6123mk9, null), ug2);
        A03.a(ug2, new C6742p4(context, 6), c7639sQ);
        A03.i(null, false, 0.0f, 0.0f, null, ZF2.m(1323064298, c7639sQ, new C9590zh(mz0, c7328rF0J, interfaceC6123mk2, interfaceC6123mk4, interfaceC6123mk8, interfaceC6123mk5, interfaceC6123mk3, interfaceC6123mk7, interfaceC6123mk6, interfaceC6123mk9, interfaceC6123mk1, (C3639dU) wu, context, s72, (AtomicBoolean) objI3, c2397Xb)), c7639sQ, 196608, 31);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new B1((Object) s72, (InterfaceC0035Ai0) mz0, (InterfaceC0347Di0) c2397Xb, i, 23);
        }
    }

    public static final void e(int i, String str, C7639sQ c7639sQ, int i2) {
        int i3;
        c7639sQ.d0(-833281578);
        if ((i2 & 14) == 0) {
            i3 = (c7639sQ.e(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 112) == 0) {
            i3 |= c7639sQ.g(str) ? 32 : 16;
        }
        int i4 = i3;
        if ((i4 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            float f = AbstractC7156qc1.c;
            InterfaceC3170bi1 interfaceC3170bi1Q = a.q(c2527Yh1, 0.0f, 0.0f, 0.0f, f, 7);
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.X, c7639sQ, 0);
            int i5 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1Q);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            boolean z = c7639sQ.a instanceof InterfaceC5041ii;
            if (!z) {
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
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                AbstractC6494o8.n(i5, c7639sQ, i5, mp3);
            }
            MP mp4 = C4962iQ.d;
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
            InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(d.l(c2527Yh1, 22), RW1.a);
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            InterfaceC3170bi1 interfaceC3170bi1B = androidx.compose.foundation.a.b(interfaceC3170bi1A, C8427vM.b(0.16f, C4506gi.c().k), AbstractC5416k63.a);
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
            int i6 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B);
            if (!z) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp, interfaceC2611Zc1E);
            Ve3.g(c7639sQ, mp2, ab1N2);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i6))) {
                AbstractC6494o8.n(i6, c7639sQ, i6, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
            String strValueOf = String.valueOf(i);
            ZA2 za2R = C6536oI.R();
            c4506gi.a();
            DA2.b(strValueOf, null, C4506gi.c().k, 0L, null, null, null, 0L, null, new C9131xz2(3), 0L, 0, false, 0, 0, null, za2R, c7639sQ, 0, 0, 65018);
            c7639sQ.r(true);
            AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, f));
            ZA2 za2B0 = C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f);
            c4506gi.a();
            DA2.b(str, null, C8427vM.b(0.92f, C4506gi.c().p), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, (i4 >> 3) & 14, 0, 65530);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new K90(i, str, i2);
        }
    }

    public static final void f(String str, String str2, MZ0 mz0, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-1220150054);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.g(str2) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.i(mz0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i3 = i2;
        if ((i3 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1Q = a.q(d.d(c2527Yh1, 1.0f), 0.0f, AbstractC7156qc1.f, 0.0f, 0.0f, 13);
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.b0, c7639sQ, 48);
            int i4 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1Q);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            boolean z = c7639sQ.a instanceof InterfaceC5041ii;
            if (!z) {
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
            Ve3.g(c7639sQ, mp, mmA);
            MP mp2 = C4962iQ.e;
            Ve3.g(c7639sQ, mp2, ab1N);
            MP mp3 = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
            }
            MP mp4 = C4962iQ.d;
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
            InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(d.l(c2527Yh1, 56), RW1.a);
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            InterfaceC3170bi1 interfaceC3170bi1B = androidx.compose.foundation.a.b(interfaceC3170bi1A, C8427vM.b(0.14f, C4506gi.c().n), AbstractC5416k63.a);
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
            int i5 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B);
            if (!z) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp, interfaceC2611Zc1E);
            Ve3.g(c7639sQ, mp2, ab1N2);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                AbstractC6494o8.n(i5, c7639sQ, i5, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
            C6986pz0 c6986pz0N = AbstractC6726p03.n();
            c4506gi.a();
            AbstractC3760dw0.a(c6986pz0N, null, d.l(c2527Yh1, 28), C4506gi.c().n, c7639sQ, 432, 0);
            c7639sQ.r(true);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, AbstractC7156qc1.d));
            ZA2 za2S = C6536oI.S();
            c4506gi.a();
            DA2.b(str, null, C4506gi.c().p, 0L, null, null, null, 0L, null, new C9131xz2(3), 0L, 0, false, 0, 0, null, za2S, c7639sQ, i3 & 14, 0, 65018);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, AbstractC7156qc1.b));
            ZA2 za2B0 = C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f);
            c4506gi.a();
            int i6 = i3 >> 3;
            DA2.b(str2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, new C9131xz2(3), 0L, 0, false, 0, 0, null, za2B0, c7639sQ, i6 & 14, 0, 65018);
            AbstractC3248c11.a(PU1.d(c2527Yh1, AbstractC7156qc1.e, c7639sQ, R.string.shell_setup_go_home, c7639sQ), mz0, d.d(c2527Yh1, 1.0f), AbstractC6726p03.J(), false, 0L, c7639sQ, (i6 & 112) | 384, 48);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7583sC(str, str2, mz0, i, 2);
        }
    }

    public static final void g(EnumC4366gB enumC4366gB, String str, InterfaceC0555Fi0 interfaceC0555Fi0, C7639sQ c7639sQ, int i) {
        int i2;
        int i3;
        c7639sQ.d0(-829082771);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(enumC4366gB) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.g(str) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.i(interfaceC0555Fi0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i4 = i2;
        if ((i4 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            c7639sQ.b0(2019434102);
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            H53 h53 = H53.Y;
            if (objQ == c6536oI) {
                objQ = T03.h(enumC4366gB, h53);
                c7639sQ.l0(objQ);
            }
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
            Object objI = AbstractC9355yo2.i(2019435923, c7639sQ, false);
            if (objI == c6536oI) {
                objI = T03.h(Boolean.TRUE, h53);
                c7639sQ.l0(objI);
            }
            InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objI;
            c7639sQ.r(false);
            List listI = AbstractC6820pM.i(new C5911ly1(EnumC4366gB.EASY, Integer.valueOf(R.string.toolsui_carrom_level_easy)), new C5911ly1(EnumC4366gB.MEDIUM, Integer.valueOf(R.string.toolsui_carrom_level_medium)), new C5911ly1(EnumC4366gB.HARD, Integer.valueOf(R.string.toolsui_carrom_level_hard)));
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh1, 1.0f);
            MM mmA = KM.a(AbstractC8255ui.g(10), C8289uq0.b0, c7639sQ, 54);
            int i5 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D);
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
            Ve3.g(c7639sQ, C4962iQ.f, mmA);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                AbstractC6494o8.n(i5, c7639sQ, i5, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            AbstractC7956tb3.g(AbstractC5952m63.j(R.string.toolsui_carrom_level, new Object[]{str}, c7639sQ), null, 0L, c7639sQ, 0);
            c7639sQ.b0(860814428);
            ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listI, 10));
            Iterator it = listI.iterator();
            while (it.hasNext()) {
                arrayList.add(new C7477ro0(AbstractC5952m63.i(((Number) ((C5911ly1) it.next()).P).intValue(), c7639sQ), null));
            }
            c7639sQ.r(false);
            Iterator it2 = listI.iterator();
            int i6 = 0;
            while (true) {
                if (!it2.hasNext()) {
                    i3 = -1;
                    break;
                } else {
                    if (((C5911ly1) it2.next()).O == ((EnumC4366gB) interfaceC6123mk1.getValue())) {
                        i3 = i6;
                        break;
                    }
                    i6++;
                }
            }
            AbstractC7956tb3.c(arrayList, i3, new C7851tC(listI, interfaceC6123mk1, 0), null, null, c7639sQ, 8, 24);
            AbstractC7956tb3.g(AbstractC5952m63.i(R.string.toolsui_carrom_first, c7639sQ), null, 0L, c7639sQ, 0);
            List listI2 = AbstractC6820pM.i(new C7477ro0(AbstractC5952m63.i(R.string.toolsui_carrom_first_me, c7639sQ), null), new C7477ro0(str, null));
            int i7 = !((Boolean) interfaceC6123mk2.getValue()).booleanValue() ? 1 : 0;
            c7639sQ.b0(860827943);
            Object objQ2 = c7639sQ.Q();
            if (objQ2 == c6536oI) {
                objQ2 = new C7540s3(interfaceC6123mk2, 16);
                c7639sQ.l0(objQ2);
            }
            c7639sQ.r(false);
            AbstractC7956tb3.c(listI2, i7, (InterfaceC0139Bi0) objQ2, null, null, c7639sQ, 384, 24);
            String strD = PU1.d(c2527Yh1, 4, c7639sQ, R.string.toolsui_carrom_start, c7639sQ);
            c7639sQ.b0(860832461);
            boolean z = (i4 & 896) == 256;
            Object objQ3 = c7639sQ.Q();
            if (z || objQ3 == c6536oI) {
                objQ3 = new C8119uC(interfaceC0555Fi0, interfaceC6123mk1, interfaceC6123mk2, 0);
                c7639sQ.l0(objQ3);
            }
            c7639sQ.r(false);
            AbstractC7956tb3.q(strD, (InterfaceC0035Ai0) objQ3, null, null, false, c7639sQ, 0, 28);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new B1((Object) enumC4366gB, (Object) str, (Object) interfaceC0555Fi0, i, 9);
        }
    }

    public static final InterfaceC3170bi1 h(InterfaceC3170bi1 interfaceC3170bi1) {
        return AbstractC3172bi3.a(interfaceC3170bi1, new TP(3, 27));
    }

    public static final InterfaceC3170bi1 i(InterfaceC3170bi1 interfaceC3170bi1) {
        return AbstractC3172bi3.a(interfaceC3170bi1, new TP(3, 28));
    }

    public static final C7328rF0 j(C7639sQ c7639sQ) {
        Object objG = AbstractC6494o8.g(-481527649, 42751098, c7639sQ);
        if (objG == C6300nQ.a) {
            objG = new C7328rF0();
            c7639sQ.l0(objG);
        }
        C7328rF0 c7328rF0 = (C7328rF0) objG;
        c7639sQ.r(false);
        c7639sQ.r(false);
        return c7328rF0;
    }

    public static final Resources k(C7639sQ c7639sQ) {
        c7639sQ.l(AndroidCompositionLocals_androidKt.a);
        return ((Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b)).getResources();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object l(Context context, S72 s72, C7328rF0 c7328rF0, String str, InterfaceC4174fU interfaceC4174fU) {
        LF0 lf0;
        String str2;
        EnumC5721lF0 enumC5721lF0;
        if (interfaceC4174fU instanceof LF0) {
            lf0 = (LF0) interfaceC4174fU;
            int i = lf0.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                lf0.W = i - Integer.MIN_VALUE;
            } else {
                lf0 = new LF0(interfaceC4174fU);
            }
        } else {
            lf0 = new LF0(interfaceC4174fU);
        }
        Object obj = lf0.V;
        XU xu = XU.O;
        int i2 = lf0.W;
        if (i2 == 0) {
            Gg3.i(obj);
            String strC = c7328rF0.c();
            if (AbstractC8011tn2.o(strC)) {
                c7328rF0.a.setValue("");
                c7328rF0.d.setValue(null);
                c7328rF0.e(false);
                Boolean bool = Boolean.FALSE;
                c7328rF0.f.setValue(bool);
                return bool;
            }
            C5453kF0 c5453kF0A = c7328rF0.a();
            if (c5453kF0A == null || (enumC5721lF0 = c5453kF0A.a) == null || (str2 = enumC5721lF0.O) == null) {
                str2 = "none";
            }
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            MF0 mf0 = new MF0(s72, strC, context, null);
            lf0.R = context;
            lf0.S = c7328rF0;
            lf0.T = str;
            lf0.U = str2;
            lf0.W = 1;
            if (AbstractC5030if3.h(executorC8203uX, mf0, lf0) == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str3 = lf0.U;
            str = lf0.T;
            c7328rF0 = lf0.S;
            Context context2 = lf0.R;
            Gg3.i(obj);
            str2 = str3;
            context = context2;
        }
        GD0 gd0 = MayaForegroundService.T5;
        GD0.j();
        C3639dU c3639dU = AbstractC7065qG0.a;
        try {
            ((NotificationManager) context.getApplicationContext().getSystemService("notification")).cancel(7361);
        } catch (Throwable unused) {
        }
        C3639dU c3639dU2 = AbstractC1698Qi0.a;
        AbstractC1698Qi0.b(context, "KEYGUIDE saved from=" + str + " checked=" + str2);
        c7328rF0.a.setValue("");
        c7328rF0.d.setValue(null);
        c7328rF0.e(false);
        c7328rF0.f.setValue(Boolean.FALSE);
        return Boolean.TRUE;
    }

    public static final String m(String str) {
        if (AbstractC8011tn2.o(str)) {
            return "empty";
        }
        S72.g.getClass();
        return C3809e62.b(str) == null ? "key" : "not_a_key";
    }

    public static final InterfaceC3170bi1 n(InterfaceC3170bi1 interfaceC3170bi1) {
        return AbstractC3172bi3.a(interfaceC3170bi1, new C8466vV2(3, 1));
    }
}
