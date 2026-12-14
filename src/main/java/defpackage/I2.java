package defpackage;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
public final class I2 {
    public final /* synthetic */ int a;

    public /* synthetic */ I2(int i) {
        this.a = i;
    }

    public static final void a(Y92 y92, C7775sv2 c7775sv2, C7775sv2 c7775sv3, C7639sQ c7639sQ, int i) {
        int i2;
        C7866tF2 c7866tF2;
        c7639sQ.d0(1664162127);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(y92) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(c7775sv2) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.i(c7775sv3) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            if (AbstractC2894ag3.b(y92, W92.a)) {
                c7866tF2 = new C7866tF2(Integer.valueOf(R.string.system_tapsend_share_paid_title), Integer.valueOf(R.string.system_tapsend_share_paid_text), Boolean.TRUE);
            } else if (AbstractC2894ag3.b(y92, V92.a)) {
                c7866tF2 = new C7866tF2(Integer.valueOf(R.string.system_tapsend_failed_send_title), Integer.valueOf(R.string.system_tapsend_share_no_space), Boolean.TRUE);
            } else if (AbstractC2894ag3.b(y92, X92.a)) {
                c7866tF2 = new C7866tF2(Integer.valueOf(R.string.system_tapsend_failed_send_title), Integer.valueOf(R.string.system_tapsend_share_unreadable), Boolean.FALSE);
            } else if (y92 instanceof R92) {
                c7866tF2 = new C7866tF2(Integer.valueOf(R.string.system_tapsend_share_cannot_title), Integer.valueOf(D73.c(((R92) y92).a)), Boolean.TRUE);
            } else {
                if (!(AbstractC2894ag3.b(y92, U92.a) ? true : AbstractC2894ag3.b(y92, S92.a) ? true : AbstractC2894ag3.b(y92, T92.a))) {
                    throw new C6288nN();
                }
                c7866tF2 = new C7866tF2(Integer.valueOf(R.string.system_tapsend_failed_send_title), Integer.valueOf(R.string.system_tapsend_share_nothing), Boolean.FALSE);
            }
            int iIntValue = ((Number) c7866tF2.O).intValue();
            int iIntValue2 = ((Number) c7866tF2.P).intValue();
            boolean zBooleanValue = ((Boolean) c7866tF2.Q).booleanValue();
            C6986pz0 c6986pz0C = Mf3.c();
            String strI = AbstractC5952m63.i(iIntValue, c7639sQ);
            String strI2 = AbstractC5952m63.i(iIntValue2, c7639sQ);
            C4506gi.a.a();
            AbstractC9647zu2.e(c6986pz0C, strI, strI2, null, C4506gi.c().m, null, c7639sQ, 0, 40);
            AbstractC9647zu2.a(ZF2.m(-41473740, c7639sQ, new H80(zBooleanValue, c7775sv3, c7775sv2, 4)), c7639sQ, 6);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7259r01((Object) y92, (InterfaceC0035Ai0) c7775sv2, (InterfaceC0347Di0) c7775sv3, i, 22);
        }
    }

    public static final void b(Y92 y92, C7775sv2 c7775sv2, C7775sv2 c7775sv3, C7775sv2 c7775sv4, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(960529646);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(y92) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(c7775sv2) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.i(c7775sv3) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= c7639sQ.i(c7775sv4) ? 2048 : 1024;
        }
        if ((i2 & 5851) == 1170 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            A03.i(null, false, 0.0f, 0.0f, null, ZF2.m(-940883272, c7639sQ, new C8880x3(y92, c7775sv3, c7775sv4, c7775sv2)), c7639sQ, 196608, 31);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new T8((Object) y92, (Object) c7775sv2, (InterfaceC0347Di0) c7775sv3, (InterfaceC0347Di0) c7775sv4, i, 20);
        }
    }

    public static final boolean c(C0751Hf0 c0751Hf0, A1 a1) {
        int iOrdinal = c0751Hf0.R0().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                C0751Hf0 c0751Hf0L = W83.l(c0751Hf0);
                if (c0751Hf0L == null) {
                    throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
                }
                int iOrdinal2 = c0751Hf0L.R0().ordinal();
                if (iOrdinal2 != 0) {
                    if (iOrdinal2 != 1) {
                        if (iOrdinal2 != 2) {
                            if (iOrdinal2 != 3) {
                                throw new C6288nN();
                            }
                            throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
                        }
                    } else if (!c(c0751Hf0L, a1) && !i(c0751Hf0, c0751Hf0L, 2, a1) && (!c0751Hf0L.Q0().a || !((Boolean) a1.k(c0751Hf0L)).booleanValue())) {
                        return false;
                    }
                }
                return i(c0751Hf0, c0751Hf0L, 2, a1);
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    throw new C6288nN();
                }
                if (!m(c0751Hf0, a1)) {
                    if (!(c0751Hf0.Q0().a ? ((Boolean) a1.k(c0751Hf0)).booleanValue() : false)) {
                        return false;
                    }
                }
            }
            return true;
        }
        return m(c0751Hf0, a1);
    }

    public static final InterfaceC6123mk1 d(InterfaceC9308ye0 interfaceC9308ye0, Object obj, C7639sQ c7639sQ, int i) {
        InterfaceC6289nN0 interfaceC6289nN0 = (InterfaceC6289nN0) c7639sQ.l(AbstractC8176uQ0.a);
        return e(interfaceC9308ye0, obj, interfaceC6289nN0.f(), EnumC3344cN0.R, O50.O, c7639sQ, 8 | (i & 112));
    }

    public static final InterfaceC6123mk1 e(InterfaceC9308ye0 interfaceC9308ye0, Object obj, C6825pN0 c6825pN0, EnumC3344cN0 enumC3344cN0, PU pu, C7639sQ c7639sQ, int i) {
        Object[] objArr = {interfaceC9308ye0, c6825pN0, enumC3344cN0, pu};
        boolean zI = ((((i & 7168) ^ 3072) > 2048 && c7639sQ.g(enumC3344cN0)) || (i & 3072) == 2048) | c7639sQ.i(c6825pN0) | c7639sQ.i(pu) | c7639sQ.i(interfaceC9308ye0);
        Object objQ = c7639sQ.Q();
        if (zI || objQ == C6300nQ.a) {
            objQ = new C0435Ee0(c6825pN0, enumC3344cN0, pu, interfaceC9308ye0, null);
            c7639sQ.l0(objQ);
        }
        return T03.n(obj, objArr, (InterfaceC0555Fi0) objQ, c7639sQ);
    }

    public static final InterfaceC6123mk1 f(InterfaceC2336Wl2 interfaceC2336Wl2, C7639sQ c7639sQ) {
        InterfaceC6289nN0 interfaceC6289nN0 = (InterfaceC6289nN0) c7639sQ.l(AbstractC8176uQ0.a);
        return e(interfaceC2336Wl2, interfaceC2336Wl2.getValue(), interfaceC6289nN0.f(), EnumC3344cN0.R, O50.O, c7639sQ, 8);
    }

    public static final boolean h(C0751Hf0 c0751Hf0, A1 a1) {
        int iOrdinal = c0751Hf0.R0().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                C0751Hf0 c0751Hf0L = W83.l(c0751Hf0);
                if (c0751Hf0L != null) {
                    return h(c0751Hf0L, a1) || i(c0751Hf0, c0751Hf0L, 1, a1);
                }
                throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
            }
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return c0751Hf0.Q0().a ? ((Boolean) a1.k(c0751Hf0)).booleanValue() : n(c0751Hf0, a1);
                }
                throw new C6288nN();
            }
        }
        return n(c0751Hf0, a1);
    }

    public static final boolean i(C0751Hf0 c0751Hf0, C0751Hf0 c0751Hf1, int i, A1 a1) {
        if (o(c0751Hf0, c0751Hf1, i, a1)) {
            return true;
        }
        Boolean bool = (Boolean) Ue3.g(c0751Hf0, i, new QY(i, 2, a1, c0751Hf0, c0751Hf1));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final boolean m(C0751Hf0 c0751Hf0, A1 a1) {
        Object[] objArrCopyOf = new C0751Hf0[16];
        AbstractC2902ai1 abstractC2902ai1 = c0751Hf0.O;
        if (!abstractC2902ai1.a0) {
            throw new IllegalStateException("visitChildren called on an unattached node".toString());
        }
        C8266uk1 c8266uk1 = new C8266uk1(new AbstractC2902ai1[16]);
        AbstractC2902ai1 abstractC2902ai2 = abstractC2902ai1.T;
        if (abstractC2902ai2 == null) {
            S03.a(c8266uk1, abstractC2902ai1);
        } else {
            c8266uk1.c(abstractC2902ai2);
        }
        int i = 0;
        while (c8266uk1.m()) {
            AbstractC2902ai1 abstractC2902ai1B = (AbstractC2902ai1) c8266uk1.o(c8266uk1.Q - 1);
            if ((abstractC2902ai1B.R & 1024) == 0) {
                S03.a(c8266uk1, abstractC2902ai1B);
            } else {
                while (abstractC2902ai1B != null) {
                    if ((abstractC2902ai1B.Q & 1024) != 0) {
                        C8266uk1 c8266uk2 = null;
                        while (abstractC2902ai1B != null) {
                            if (abstractC2902ai1B instanceof C0751Hf0) {
                                C0751Hf0 c0751Hf1 = (C0751Hf0) abstractC2902ai1B;
                                int i2 = i + 1;
                                if (objArrCopyOf.length < i2) {
                                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, Math.max(i2, objArrCopyOf.length * 2));
                                }
                                objArrCopyOf[i] = c0751Hf1;
                                i = i2;
                            } else if ((abstractC2902ai1B.Q & 1024) != 0 && (abstractC2902ai1B instanceof AbstractC5260jY)) {
                                int i3 = 0;
                                for (AbstractC2902ai1 abstractC2902ai3 = ((AbstractC5260jY) abstractC2902ai1B).c0; abstractC2902ai3 != null; abstractC2902ai3 = abstractC2902ai3.T) {
                                    if ((abstractC2902ai3.Q & 1024) != 0) {
                                        i3++;
                                        if (i3 == 1) {
                                            abstractC2902ai1B = abstractC2902ai3;
                                        } else {
                                            if (c8266uk2 == null) {
                                                c8266uk2 = new C8266uk1(new AbstractC2902ai1[16]);
                                            }
                                            if (abstractC2902ai1B != null) {
                                                c8266uk2.c(abstractC2902ai1B);
                                                abstractC2902ai1B = null;
                                            }
                                            c8266uk2.c(abstractC2902ai3);
                                        }
                                    }
                                }
                                if (i3 == 1) {
                                }
                            }
                            abstractC2902ai1B = S03.b(c8266uk2);
                        }
                        break;
                    }
                    abstractC2902ai1B = abstractC2902ai1B.T;
                }
            }
        }
        Arrays.sort(objArrCopyOf, 0, i, C8751wa.e);
        if (i > 0) {
            int i4 = i - 1;
            do {
                C0751Hf0 c0751Hf2 = (C0751Hf0) objArrCopyOf[i4];
                if (W83.m(c0751Hf2) && c(c0751Hf2, a1)) {
                    return true;
                }
                i4--;
            } while (i4 >= 0);
        }
        return false;
    }

    public static final boolean n(C0751Hf0 c0751Hf0, A1 a1) {
        Object[] objArrCopyOf = new C0751Hf0[16];
        AbstractC2902ai1 abstractC2902ai1 = c0751Hf0.O;
        if (!abstractC2902ai1.a0) {
            throw new IllegalStateException("visitChildren called on an unattached node".toString());
        }
        C8266uk1 c8266uk1 = new C8266uk1(new AbstractC2902ai1[16]);
        AbstractC2902ai1 abstractC2902ai2 = abstractC2902ai1.T;
        if (abstractC2902ai2 == null) {
            S03.a(c8266uk1, abstractC2902ai1);
        } else {
            c8266uk1.c(abstractC2902ai2);
        }
        int i = 0;
        while (c8266uk1.m()) {
            AbstractC2902ai1 abstractC2902ai1B = (AbstractC2902ai1) c8266uk1.o(c8266uk1.Q - 1);
            if ((abstractC2902ai1B.R & 1024) == 0) {
                S03.a(c8266uk1, abstractC2902ai1B);
            } else {
                while (abstractC2902ai1B != null) {
                    if ((abstractC2902ai1B.Q & 1024) != 0) {
                        C8266uk1 c8266uk2 = null;
                        while (abstractC2902ai1B != null) {
                            if (abstractC2902ai1B instanceof C0751Hf0) {
                                C0751Hf0 c0751Hf1 = (C0751Hf0) abstractC2902ai1B;
                                int i2 = i + 1;
                                if (objArrCopyOf.length < i2) {
                                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, Math.max(i2, objArrCopyOf.length * 2));
                                }
                                objArrCopyOf[i] = c0751Hf1;
                                i = i2;
                            } else if ((abstractC2902ai1B.Q & 1024) != 0 && (abstractC2902ai1B instanceof AbstractC5260jY)) {
                                int i3 = 0;
                                for (AbstractC2902ai1 abstractC2902ai3 = ((AbstractC5260jY) abstractC2902ai1B).c0; abstractC2902ai3 != null; abstractC2902ai3 = abstractC2902ai3.T) {
                                    if ((abstractC2902ai3.Q & 1024) != 0) {
                                        i3++;
                                        if (i3 == 1) {
                                            abstractC2902ai1B = abstractC2902ai3;
                                        } else {
                                            if (c8266uk2 == null) {
                                                c8266uk2 = new C8266uk1(new AbstractC2902ai1[16]);
                                            }
                                            if (abstractC2902ai1B != null) {
                                                c8266uk2.c(abstractC2902ai1B);
                                                abstractC2902ai1B = null;
                                            }
                                            c8266uk2.c(abstractC2902ai3);
                                        }
                                    }
                                }
                                if (i3 == 1) {
                                }
                            }
                            abstractC2902ai1B = S03.b(c8266uk2);
                        }
                        break;
                    }
                    abstractC2902ai1B = abstractC2902ai1B.T;
                }
            }
        }
        Arrays.sort(objArrCopyOf, 0, i, C8751wa.e);
        if (i <= 0) {
            return false;
        }
        int i4 = 0;
        do {
            C0751Hf0 c0751Hf2 = (C0751Hf0) objArrCopyOf[i4];
            if (W83.m(c0751Hf2) && h(c0751Hf2, a1)) {
                return true;
            }
            i4++;
        } while (i4 < i);
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:128:0x01a3  */
    public static final boolean o(C0751Hf0 c0751Hf0, C0751Hf0 c0751Hf1, int i, A1 a1) {
        AbstractC2902ai1 abstractC2902ai1;
        C8711wQ c8711wQ;
        if (c0751Hf0.R0() != EnumC0647Gf0.P) {
            throw new IllegalStateException("This function should only be used within a parent that has focus.".toString());
        }
        Object[] objArrCopyOf = new C0751Hf0[16];
        AbstractC2902ai1 abstractC2902ai2 = c0751Hf0.O;
        if (!abstractC2902ai2.a0) {
            throw new IllegalStateException("visitChildren called on an unattached node".toString());
        }
        C8266uk1 c8266uk1 = new C8266uk1(new AbstractC2902ai1[16]);
        AbstractC2902ai1 abstractC2902ai3 = abstractC2902ai2.T;
        if (abstractC2902ai3 == null) {
            S03.a(c8266uk1, abstractC2902ai2);
        } else {
            c8266uk1.c(abstractC2902ai3);
        }
        int i2 = 0;
        while (c8266uk1.m()) {
            AbstractC2902ai1 abstractC2902ai1B = (AbstractC2902ai1) c8266uk1.o(c8266uk1.Q - 1);
            if ((abstractC2902ai1B.R & 1024) == 0) {
                S03.a(c8266uk1, abstractC2902ai1B);
            } else {
                while (abstractC2902ai1B != null) {
                    if ((abstractC2902ai1B.Q & 1024) != 0) {
                        C8266uk1 c8266uk2 = null;
                        while (abstractC2902ai1B != null) {
                            if (abstractC2902ai1B instanceof C0751Hf0) {
                                C0751Hf0 c0751Hf2 = (C0751Hf0) abstractC2902ai1B;
                                int i3 = i2 + 1;
                                if (objArrCopyOf.length < i3) {
                                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, Math.max(i3, objArrCopyOf.length * 2));
                                }
                                objArrCopyOf[i2] = c0751Hf2;
                                i2 = i3;
                            } else if ((abstractC2902ai1B.Q & 1024) != 0 && (abstractC2902ai1B instanceof AbstractC5260jY)) {
                                int i4 = 0;
                                for (AbstractC2902ai1 abstractC2902ai4 = ((AbstractC5260jY) abstractC2902ai1B).c0; abstractC2902ai4 != null; abstractC2902ai4 = abstractC2902ai4.T) {
                                    if ((abstractC2902ai4.Q & 1024) != 0) {
                                        i4++;
                                        if (i4 == 1) {
                                            abstractC2902ai1B = abstractC2902ai4;
                                        } else {
                                            if (c8266uk2 == null) {
                                                c8266uk2 = new C8266uk1(new AbstractC2902ai1[16]);
                                            }
                                            if (abstractC2902ai1B != null) {
                                                c8266uk2.c(abstractC2902ai1B);
                                                abstractC2902ai1B = null;
                                            }
                                            c8266uk2.c(abstractC2902ai4);
                                        }
                                    }
                                }
                                if (i4 == 1) {
                                }
                            }
                            abstractC2902ai1B = S03.b(c8266uk2);
                        }
                        break;
                    }
                    abstractC2902ai1B = abstractC2902ai1B.T;
                }
            }
        }
        Arrays.sort(objArrCopyOf, 0, i2, C8751wa.e);
        if (C6366nf0.a(i, 1)) {
            int i5 = new ZB0(0, i2 - 1, 1).P;
            if (i5 >= 0) {
                boolean z = false;
                int i6 = 0;
                while (true) {
                    if (z) {
                        C0751Hf0 c0751Hf3 = (C0751Hf0) objArrCopyOf[i6];
                        if (W83.m(c0751Hf3) && h(c0751Hf3, a1)) {
                            return true;
                        }
                    }
                    if (AbstractC2894ag3.b(objArrCopyOf[i6], c0751Hf1)) {
                        z = true;
                    }
                    if (i6 == i5) {
                        break;
                    }
                    i6++;
                }
            }
        } else {
            if (!C6366nf0.a(i, 2)) {
                throw new IllegalStateException("This function should only be used for 1-D focus search".toString());
            }
            int i7 = new ZB0(0, i2 - 1, 1).P;
            if (i7 >= 0) {
                boolean z2 = false;
                while (true) {
                    if (z2) {
                        C0751Hf0 c0751Hf4 = (C0751Hf0) objArrCopyOf[i7];
                        if (W83.m(c0751Hf4) && c(c0751Hf4, a1)) {
                            return true;
                        }
                    }
                    if (AbstractC2894ag3.b(objArrCopyOf[i7], c0751Hf1)) {
                        z2 = true;
                    }
                    if (i7 == 0) {
                        break;
                    }
                    i7--;
                }
            }
        }
        if (!C6366nf0.a(i, 1) && c0751Hf0.Q0().a) {
            AbstractC2902ai1 abstractC2902ai5 = c0751Hf0.O;
            if (!abstractC2902ai5.a0) {
                throw new IllegalStateException("visitAncestors called on an unattached node".toString());
            }
            AbstractC2902ai1 abstractC2902ai6 = abstractC2902ai5.S;
            HI0 hi0H = S03.h(c0751Hf0);
            while (hi0H != null) {
                if ((((AbstractC2902ai1) hi0H.k0.f).R & 1024) != 0) {
                    while (abstractC2902ai6 != null) {
                        if ((abstractC2902ai6.Q & 1024) != 0) {
                            AbstractC2902ai1 abstractC2902ai1B2 = abstractC2902ai6;
                            C8266uk1 c8266uk3 = null;
                            while (abstractC2902ai1B2 != null) {
                                if (abstractC2902ai1B2 instanceof C0751Hf0) {
                                    abstractC2902ai1 = abstractC2902ai1B2;
                                    if (abstractC2902ai1 != null) {
                                        return ((Boolean) a1.k(c0751Hf0)).booleanValue();
                                    }
                                } else {
                                    if ((abstractC2902ai1B2.Q & 1024) != 0 && (abstractC2902ai1B2 instanceof AbstractC5260jY)) {
                                        int i8 = 0;
                                        for (AbstractC2902ai1 abstractC2902ai7 = ((AbstractC5260jY) abstractC2902ai1B2).c0; abstractC2902ai7 != null; abstractC2902ai7 = abstractC2902ai7.T) {
                                            if ((abstractC2902ai7.Q & 1024) != 0) {
                                                i8++;
                                                if (i8 == 1) {
                                                    abstractC2902ai1B2 = abstractC2902ai7;
                                                } else {
                                                    if (c8266uk3 == null) {
                                                        c8266uk3 = new C8266uk1(new AbstractC2902ai1[16]);
                                                    }
                                                    if (abstractC2902ai1B2 != null) {
                                                        c8266uk3.c(abstractC2902ai1B2);
                                                        abstractC2902ai1B2 = null;
                                                    }
                                                    c8266uk3.c(abstractC2902ai7);
                                                }
                                            }
                                        }
                                        if (i8 == 1) {
                                        }
                                    }
                                    abstractC2902ai1B2 = S03.b(c8266uk3);
                                }
                            }
                        }
                        abstractC2902ai6 = abstractC2902ai6.S;
                    }
                }
                hi0H = hi0H.s();
                abstractC2902ai6 = (hi0H == null || (c8711wQ = hi0H.k0) == null) ? null : (C2568Yr2) c8711wQ.e;
            }
            abstractC2902ai1 = null;
            if (abstractC2902ai1 != null) {
                return ((Boolean) a1.k(c0751Hf0)).booleanValue();
            }
        }
        return false;
    }

    public final Intent g(Object obj) {
        switch (this.a) {
            case 0:
                return new Intent("android.intent.action.CREATE_DOCUMENT").setType("application/json").putExtra("android.intent.extra.TITLE", (String) obj);
            case 1:
                return new Intent("android.intent.action.GET_CONTENT").addCategory("android.intent.category.OPENABLE").setType((String) obj);
            case 2:
                return new Intent("android.intent.action.OPEN_DOCUMENT").putExtra("android.intent.extra.MIME_TYPES", (String[]) obj).setType("*/*");
            case 3:
                Uri uri = (Uri) obj;
                Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT_TREE");
                if (uri != null) {
                    intent.putExtra("android.provider.extra.INITIAL_URI", uri);
                }
                return intent;
            case 4:
                return new Intent("android.intent.action.OPEN_DOCUMENT").putExtra("android.intent.extra.MIME_TYPES", (String[]) obj).putExtra("android.intent.extra.ALLOW_MULTIPLE", true).setType("*/*");
            case 5:
                return new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", (String[]) obj);
            case 6:
                return new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", new String[]{(String) obj});
            default:
                return (Intent) obj;
        }
    }

    public C3514d1 j(Context context, Object obj) {
        switch (this.a) {
            case 0:
                return null;
            case 1:
                return null;
            case 2:
                return null;
            case 3:
                return null;
            case 4:
                return null;
            case 5:
                String[] strArr = (String[]) obj;
                if (strArr.length == 0) {
                    return new C3514d1(R50.O);
                }
                for (String str : strArr) {
                    if (AbstractC4986iW.d(context, str) != 0) {
                        return null;
                    }
                }
                int iF = PU0.f(strArr.length);
                if (iF < 16) {
                    iF = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iF);
                for (String str2 : strArr) {
                    linkedHashMap.put(str2, Boolean.TRUE);
                }
                return new C3514d1(linkedHashMap);
            case 6:
                if (AbstractC4986iW.d(context, (String) obj) == 0) {
                    return new C3514d1(Boolean.TRUE);
                }
                return null;
            default:
                return k(context, obj);
        }
    }

    public final C3514d1 k(Context context, Object obj) {
        return null;
    }

    public final Object l(Intent intent, int i) {
        switch (this.a) {
            case 0:
                if (i != -1) {
                    intent = null;
                }
                if (intent != null) {
                    return intent.getData();
                }
                return null;
            case 1:
                if (i != -1) {
                    intent = null;
                }
                if (intent != null) {
                    return intent.getData();
                }
                return null;
            case 2:
                if (i != -1) {
                    intent = null;
                }
                if (intent != null) {
                    return intent.getData();
                }
                return null;
            case 3:
                if (i != -1) {
                    intent = null;
                }
                if (intent != null) {
                    return intent.getData();
                }
                return null;
            case 4:
                if (i != -1) {
                    intent = null;
                }
                Q50 q50 = Q50.O;
                if (intent == null) {
                    return q50;
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Uri data = intent.getData();
                if (data != null) {
                    linkedHashSet.add(data);
                }
                ClipData clipData = intent.getClipData();
                if (clipData == null && linkedHashSet.isEmpty()) {
                    return q50;
                }
                if (clipData != null) {
                    int itemCount = clipData.getItemCount();
                    for (int i2 = 0; i2 < itemCount; i2++) {
                        Uri uri = clipData.getItemAt(i2).getUri();
                        if (uri != null) {
                            linkedHashSet.add(uri);
                        }
                    }
                }
                return new ArrayList(linkedHashSet);
            case 5:
                R50 r50 = R50.O;
                if (i != -1 || intent == null) {
                    return r50;
                }
                String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
                if (intArrayExtra == null || stringArrayExtra == null) {
                    return r50;
                }
                ArrayList arrayList = new ArrayList(intArrayExtra.length);
                for (int i3 : intArrayExtra) {
                    arrayList.add(Boolean.valueOf(i3 == 0));
                }
                return PU0.k(AbstractC6552oM.w0(AbstractC0450Ei.A(stringArrayExtra), arrayList));
            case 6:
                if (intent == null || i != -1) {
                    return Boolean.FALSE;
                }
                int[] intArrayExtra2 = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
                boolean z = false;
                if (intArrayExtra2 != null) {
                    for (int i4 : intArrayExtra2) {
                        if (i4 == 0) {
                            z = true;
                        }
                    }
                }
                return Boolean.valueOf(z);
            default:
                return new G2(intent, i);
        }
    }
}
