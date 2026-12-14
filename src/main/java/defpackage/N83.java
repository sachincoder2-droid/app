package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.ui.focus.b;
import com.google.android.gms.common.api.Status;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class N83 {
    public static final boolean a(C0751Hf0 c0751Hf0, boolean z, boolean z2) {
        int iOrdinal = c0751Hf0.R0().ordinal();
        EnumC0647Gf0 enumC0647Gf0 = EnumC0647Gf0.Q;
        if (iOrdinal == 0) {
            c0751Hf0.V0(enumC0647Gf0);
            if (z2) {
                AbstractC9445z83.c(c0751Hf0);
            }
        } else if (iOrdinal == 1) {
            C0751Hf0 c0751Hf0L = W83.l(c0751Hf0);
            if (!(c0751Hf0L != null ? a(c0751Hf0L, z, z2) : true)) {
                return false;
            }
            c0751Hf0.V0(enumC0647Gf0);
            if (z2) {
                AbstractC9445z83.c(c0751Hf0);
            }
        } else {
            if (iOrdinal == 2) {
                if (!z) {
                    return z;
                }
                c0751Hf0.V0(enumC0647Gf0);
                if (!z2) {
                    return z;
                }
                AbstractC9445z83.c(c0751Hf0);
                return z;
            }
            if (iOrdinal != 3) {
                throw new C6288nN();
            }
        }
        return true;
    }

    public static final void b(C0751Hf0 c0751Hf0) {
        N73.c(c0751Hf0, new C0959Jf0(c0751Hf0, 0));
        int iOrdinal = c0751Hf0.R0().ordinal();
        if (iOrdinal == 1 || iOrdinal == 3) {
            c0751Hf0.V0(EnumC0647Gf0.O);
        }
    }

    public static final int c(C0751Hf0 c0751Hf0, int i) {
        int iOrdinal = c0751Hf0.R0().ordinal();
        int i2 = 1;
        if (iOrdinal == 0) {
            return 1;
        }
        if (iOrdinal == 1) {
            C0751Hf0 c0751Hf0L = W83.l(c0751Hf0);
            if (c0751Hf0L == null) {
                throw new IllegalArgumentException("ActiveParent with no focused child".toString());
            }
            int iC = c(c0751Hf0L, i);
            if (iC == 1) {
                iC = 0;
            }
            if (iC != 0) {
                return iC;
            }
            if (c0751Hf0.b0) {
                return 1;
            }
            c0751Hf0.b0 = true;
            try {
                C0335Df0 c0335Df0 = (C0335Df0) c0751Hf0.Q0().k.k(new C6366nf0(i));
                if (c0335Df0 != C0335Df0.b) {
                    if (c0335Df0 != C0335Df0.c) {
                        i2 = c0335Df0.a(Z80.q0) ? 3 : 4;
                    }
                }
                return i2;
            } finally {
                c0751Hf0.b0 = false;
            }
        }
        if (iOrdinal != 2) {
            if (iOrdinal == 3) {
                return 1;
            }
            throw new C6288nN();
        }
        return 2;
    }

    public static final int d(C0751Hf0 c0751Hf0, int i) {
        if (!c0751Hf0.c0) {
            c0751Hf0.c0 = true;
            try {
                C0335Df0 c0335Df0 = (C0335Df0) c0751Hf0.Q0().j.k(new C6366nf0(i));
                if (c0335Df0 != C0335Df0.b) {
                    if (c0335Df0 == C0335Df0.c) {
                        return 2;
                    }
                    return c0335Df0.a(Z80.q0) ? 3 : 4;
                }
            } finally {
                c0751Hf0.c0 = false;
            }
        }
        return 1;
    }

    public static final int e(C0751Hf0 c0751Hf0, int i) {
        AbstractC2902ai1 abstractC2902ai1;
        C8711wQ c8711wQ;
        int iOrdinal = c0751Hf0.R0().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                C0751Hf0 c0751Hf0L = W83.l(c0751Hf0);
                if (c0751Hf0L != null) {
                    return c(c0751Hf0L, i);
                }
                throw new IllegalArgumentException("ActiveParent with no focused child".toString());
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    throw new C6288nN();
                }
                AbstractC2902ai1 abstractC2902ai2 = c0751Hf0.O;
                if (!abstractC2902ai2.a0) {
                    throw new IllegalStateException("visitAncestors called on an unattached node".toString());
                }
                AbstractC2902ai1 abstractC2902ai3 = abstractC2902ai2.S;
                HI0 hi0H = S03.h(c0751Hf0);
                loop0: while (true) {
                    abstractC2902ai1 = null;
                    if (hi0H == null) {
                        break;
                    }
                    if ((((AbstractC2902ai1) hi0H.k0.f).R & 1024) != 0) {
                        while (abstractC2902ai3 != null) {
                            if ((abstractC2902ai3.Q & 1024) != 0) {
                                AbstractC2902ai1 abstractC2902ai1B = abstractC2902ai3;
                                C8266uk1 c8266uk1 = null;
                                while (abstractC2902ai1B != null) {
                                    if (abstractC2902ai1B instanceof C0751Hf0) {
                                        abstractC2902ai1 = abstractC2902ai1B;
                                        break loop0;
                                    }
                                    if ((abstractC2902ai1B.Q & 1024) != 0 && (abstractC2902ai1B instanceof AbstractC5260jY)) {
                                        int i2 = 0;
                                        for (AbstractC2902ai1 abstractC2902ai4 = ((AbstractC5260jY) abstractC2902ai1B).c0; abstractC2902ai4 != null; abstractC2902ai4 = abstractC2902ai4.T) {
                                            if ((abstractC2902ai4.Q & 1024) != 0) {
                                                i2++;
                                                if (i2 == 1) {
                                                    abstractC2902ai1B = abstractC2902ai4;
                                                } else {
                                                    if (c8266uk1 == null) {
                                                        c8266uk1 = new C8266uk1(new AbstractC2902ai1[16]);
                                                    }
                                                    if (abstractC2902ai1B != null) {
                                                        c8266uk1.c(abstractC2902ai1B);
                                                        abstractC2902ai1B = null;
                                                    }
                                                    c8266uk1.c(abstractC2902ai4);
                                                }
                                            }
                                        }
                                        if (i2 == 1) {
                                        }
                                    }
                                    abstractC2902ai1B = S03.b(c8266uk1);
                                }
                            }
                            abstractC2902ai3 = abstractC2902ai3.S;
                        }
                    }
                    hi0H = hi0H.s();
                    abstractC2902ai3 = (hi0H == null || (c8711wQ = hi0H.k0) == null) ? null : (C2568Yr2) c8711wQ.e;
                }
                C0751Hf0 c0751Hf1 = (C0751Hf0) abstractC2902ai1;
                if (c0751Hf1 == null) {
                    return 1;
                }
                int iOrdinal2 = c0751Hf1.R0().ordinal();
                if (iOrdinal2 == 0) {
                    return d(c0751Hf1, i);
                }
                if (iOrdinal2 == 1) {
                    return e(c0751Hf1, i);
                }
                if (iOrdinal2 == 2) {
                    return 2;
                }
                if (iOrdinal2 != 3) {
                    throw new C6288nN();
                }
                int iE = e(c0751Hf1, i);
                int i3 = iE == 1 ? 0 : iE;
                return i3 == 0 ? d(c0751Hf1, i) : i3;
            }
        }
        return 1;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x00c8  */
    public static final boolean f(C0751Hf0 c0751Hf0) {
        AbstractC2902ai1 abstractC2902ai1B;
        C8711wQ c8711wQ;
        int iOrdinal = c0751Hf0.R0().ordinal();
        boolean zJ = true;
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                C0751Hf0 c0751Hf0L = W83.l(c0751Hf0);
                if (c0751Hf0L != null ? a(c0751Hf0L, false, true) : true) {
                    b(c0751Hf0);
                } else {
                    zJ = false;
                }
            } else if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    throw new C6288nN();
                }
                AbstractC2902ai1 abstractC2902ai1 = c0751Hf0.O;
                if (!abstractC2902ai1.a0) {
                    throw new IllegalStateException("visitAncestors called on an unattached node".toString());
                }
                AbstractC2902ai1 abstractC2902ai2 = abstractC2902ai1.S;
                HI0 hi0H = S03.h(c0751Hf0);
                loop0: while (true) {
                    if (hi0H == null) {
                        abstractC2902ai1B = null;
                        break;
                    }
                    if ((((AbstractC2902ai1) hi0H.k0.f).R & 1024) != 0) {
                        while (abstractC2902ai2 != null) {
                            if ((abstractC2902ai2.Q & 1024) != 0) {
                                abstractC2902ai1B = abstractC2902ai2;
                                C8266uk1 c8266uk1 = null;
                                while (abstractC2902ai1B != null) {
                                    if (abstractC2902ai1B instanceof C0751Hf0) {
                                        break loop0;
                                    }
                                    if ((abstractC2902ai1B.Q & 1024) != 0 && (abstractC2902ai1B instanceof AbstractC5260jY)) {
                                        int i = 0;
                                        for (AbstractC2902ai1 abstractC2902ai3 = ((AbstractC5260jY) abstractC2902ai1B).c0; abstractC2902ai3 != null; abstractC2902ai3 = abstractC2902ai3.T) {
                                            if ((abstractC2902ai3.Q & 1024) != 0) {
                                                i++;
                                                if (i == 1) {
                                                    abstractC2902ai1B = abstractC2902ai3;
                                                } else {
                                                    if (c8266uk1 == null) {
                                                        c8266uk1 = new C8266uk1(new AbstractC2902ai1[16]);
                                                    }
                                                    if (abstractC2902ai1B != null) {
                                                        c8266uk1.c(abstractC2902ai1B);
                                                        abstractC2902ai1B = null;
                                                    }
                                                    c8266uk1.c(abstractC2902ai3);
                                                }
                                            }
                                        }
                                        if (i == 1) {
                                        }
                                    }
                                    abstractC2902ai1B = S03.b(c8266uk1);
                                }
                            }
                            abstractC2902ai2 = abstractC2902ai2.S;
                        }
                    }
                    hi0H = hi0H.s();
                    abstractC2902ai2 = (hi0H == null || (c8711wQ = hi0H.k0) == null) ? null : (C2568Yr2) c8711wQ.e;
                }
                C0751Hf0 c0751Hf1 = (C0751Hf0) abstractC2902ai1B;
                if (c0751Hf1 != null) {
                    EnumC0647Gf0 enumC0647Gf0R0 = c0751Hf1.R0();
                    zJ = j(c0751Hf1, c0751Hf0);
                    if (zJ && enumC0647Gf0R0 != c0751Hf1.R0()) {
                        AbstractC9445z83.c(c0751Hf1);
                    }
                } else if (((Boolean) ((b) ((C6608oa) S03.i(c0751Hf0)).getFocusOwner()).a.j(null, null)).booleanValue()) {
                    b(c0751Hf0);
                } else {
                    zJ = false;
                }
            }
        }
        if (zJ) {
            AbstractC9445z83.c(c0751Hf0);
        }
        return zJ;
    }

    public static float g(float f) {
        if (f <= 1.0E-12f) {
            return -120.0f;
        }
        return (float) (Math.log10(f) * 10.0d);
    }

    public static final boolean h(C0751Hf0 c0751Hf0) {
        Boolean boolI = i(c0751Hf0, 7);
        if (boolI != null) {
            return boolI.booleanValue();
        }
        return false;
    }

    public static final Boolean i(C0751Hf0 c0751Hf0, int i) {
        Boolean boolValueOf;
        C7416rb c7416rbV = L83.v(c0751Hf0);
        C0959Jf0 c0959Jf0 = new C0959Jf0(c0751Hf0, 1);
        try {
            if (c7416rbV.P) {
                C7416rb.d(c7416rbV);
            }
            c7416rbV.P = true;
            ((C8266uk1) c7416rbV.R).c(c0959Jf0);
            int iC = AbstractC0094Ax.C(e(c0751Hf0, i));
            if (iC == 0) {
                boolValueOf = Boolean.valueOf(f(c0751Hf0));
            } else if (iC == 1) {
                boolValueOf = null;
            } else if (iC == 2) {
                boolValueOf = Boolean.TRUE;
            } else {
                if (iC != 3) {
                    throw new C6288nN();
                }
                boolValueOf = null;
            }
            C7416rb.f(c7416rbV);
            return boolValueOf;
        } catch (Throwable th) {
            C7416rb.f(c7416rbV);
            throw th;
        }
    }

    public static final boolean j(C0751Hf0 c0751Hf0, C0751Hf0 c0751Hf1) {
        AbstractC2902ai1 abstractC2902ai1B;
        AbstractC2902ai1 abstractC2902ai1B2;
        C8711wQ c8711wQ;
        C8711wQ c8711wQ2;
        AbstractC2902ai1 abstractC2902ai1 = c0751Hf1.O;
        if (!abstractC2902ai1.a0) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        AbstractC2902ai1 abstractC2902ai2 = abstractC2902ai1.S;
        HI0 hi0H = S03.h(c0751Hf1);
        loop0: while (true) {
            if (hi0H == null) {
                abstractC2902ai1B = null;
                break;
            }
            if ((((AbstractC2902ai1) hi0H.k0.f).R & 1024) != 0) {
                while (abstractC2902ai2 != null) {
                    if ((abstractC2902ai2.Q & 1024) != 0) {
                        abstractC2902ai1B = abstractC2902ai2;
                        C8266uk1 c8266uk1 = null;
                        while (abstractC2902ai1B != null) {
                            if (abstractC2902ai1B instanceof C0751Hf0) {
                                break loop0;
                            }
                            if ((abstractC2902ai1B.Q & 1024) != 0 && (abstractC2902ai1B instanceof AbstractC5260jY)) {
                                int i = 0;
                                for (AbstractC2902ai1 abstractC2902ai3 = ((AbstractC5260jY) abstractC2902ai1B).c0; abstractC2902ai3 != null; abstractC2902ai3 = abstractC2902ai3.T) {
                                    if ((abstractC2902ai3.Q & 1024) != 0) {
                                        i++;
                                        if (i == 1) {
                                            abstractC2902ai1B = abstractC2902ai3;
                                        } else {
                                            if (c8266uk1 == null) {
                                                c8266uk1 = new C8266uk1(new AbstractC2902ai1[16]);
                                            }
                                            if (abstractC2902ai1B != null) {
                                                c8266uk1.c(abstractC2902ai1B);
                                                abstractC2902ai1B = null;
                                            }
                                            c8266uk1.c(abstractC2902ai3);
                                        }
                                    }
                                }
                                if (i == 1) {
                                }
                            }
                            abstractC2902ai1B = S03.b(c8266uk1);
                        }
                    }
                    abstractC2902ai2 = abstractC2902ai2.S;
                }
            }
            hi0H = hi0H.s();
            abstractC2902ai2 = (hi0H == null || (c8711wQ2 = hi0H.k0) == null) ? null : (C2568Yr2) c8711wQ2.e;
        }
        if (!AbstractC2894ag3.b(abstractC2902ai1B, c0751Hf0)) {
            throw new IllegalStateException("Non child node cannot request focus.".toString());
        }
        int iOrdinal = c0751Hf0.R0().ordinal();
        EnumC0647Gf0 enumC0647Gf0 = EnumC0647Gf0.P;
        if (iOrdinal == 0) {
            b(c0751Hf1);
            c0751Hf0.V0(enumC0647Gf0);
        } else if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                return false;
            }
            if (iOrdinal != 3) {
                throw new C6288nN();
            }
            AbstractC2902ai1 abstractC2902ai4 = c0751Hf0.O;
            if (!abstractC2902ai4.a0) {
                throw new IllegalStateException("visitAncestors called on an unattached node".toString());
            }
            AbstractC2902ai1 abstractC2902ai5 = abstractC2902ai4.S;
            HI0 hi0H2 = S03.h(c0751Hf0);
            loop4: while (true) {
                if (hi0H2 == null) {
                    abstractC2902ai1B2 = null;
                    break;
                }
                if ((((AbstractC2902ai1) hi0H2.k0.f).R & 1024) != 0) {
                    while (abstractC2902ai5 != null) {
                        if ((abstractC2902ai5.Q & 1024) != 0) {
                            abstractC2902ai1B2 = abstractC2902ai5;
                            C8266uk1 c8266uk2 = null;
                            while (abstractC2902ai1B2 != null) {
                                if (abstractC2902ai1B2 instanceof C0751Hf0) {
                                    break loop4;
                                }
                                if ((abstractC2902ai1B2.Q & 1024) != 0 && (abstractC2902ai1B2 instanceof AbstractC5260jY)) {
                                    int i2 = 0;
                                    for (AbstractC2902ai1 abstractC2902ai6 = ((AbstractC5260jY) abstractC2902ai1B2).c0; abstractC2902ai6 != null; abstractC2902ai6 = abstractC2902ai6.T) {
                                        if ((abstractC2902ai6.Q & 1024) != 0) {
                                            i2++;
                                            if (i2 == 1) {
                                                abstractC2902ai1B2 = abstractC2902ai6;
                                            } else {
                                                if (c8266uk2 == null) {
                                                    c8266uk2 = new C8266uk1(new AbstractC2902ai1[16]);
                                                }
                                                if (abstractC2902ai1B2 != null) {
                                                    c8266uk2.c(abstractC2902ai1B2);
                                                    abstractC2902ai1B2 = null;
                                                }
                                                c8266uk2.c(abstractC2902ai6);
                                            }
                                        }
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                abstractC2902ai1B2 = S03.b(c8266uk2);
                            }
                        }
                        abstractC2902ai5 = abstractC2902ai5.S;
                    }
                }
                hi0H2 = hi0H2.s();
                abstractC2902ai5 = (hi0H2 == null || (c8711wQ = hi0H2.k0) == null) ? null : (C2568Yr2) c8711wQ.e;
            }
            C0751Hf0 c0751Hf2 = (C0751Hf0) abstractC2902ai1B2;
            if (c0751Hf2 != null || !((Boolean) ((b) ((C6608oa) S03.i(c0751Hf0)).getFocusOwner()).a.j(null, null)).booleanValue()) {
                if (c0751Hf2 == null || !j(c0751Hf2, c0751Hf0)) {
                    return false;
                }
                boolean zJ = j(c0751Hf0, c0751Hf1);
                if (c0751Hf0.R0() != enumC0647Gf0) {
                    throw new IllegalStateException("Deactivated node is focused".toString());
                }
                if (!zJ) {
                    return zJ;
                }
                AbstractC9445z83.c(c0751Hf2);
                return zJ;
            }
            b(c0751Hf1);
            c0751Hf0.V0(enumC0647Gf0);
        } else {
            if (W83.l(c0751Hf0) == null) {
                throw new IllegalArgumentException("ActiveParent with no focused child".toString());
            }
            C0751Hf0 c0751Hf0L = W83.l(c0751Hf0);
            if (!(c0751Hf0L != null ? a(c0751Hf0L, false, true) : true)) {
                return false;
            }
            b(c0751Hf1);
        }
        return true;
    }

    public static void k(Context context) {
        Object nu1;
        try {
            nu1 = C2772aE.k.i(context).f();
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Q50.O;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        List list = (List) nu1;
        if (list.isEmpty()) {
            return;
        }
        C4561gv1 c4561gv1G = C4561gv1.g.g(context);
        Iterator it = list.iterator();
        int i = 0;
        long j = 0;
        int i2 = 0;
        long j2 = 0;
        while (it.hasNext()) {
            for (C3040bE c3040bE : ((C5244jU) it.next()).c) {
                long j3 = c3040bE.c;
                if (j3 > j) {
                    if (i2 >= 2000) {
                        context.getSharedPreferences("maya_ops_backfill", i).edit().putLong("chats_at", j2).apply();
                        return;
                    }
                    if (j3 > j2) {
                        j2 = j3;
                    }
                    boolean z = c3040bE.a;
                    c4561gv1G.a(new C3223bv1(j3, "convo", z ? "maya" : "user", (Boolean) null, PU0.g(new C5911ly1("from_maya", String.valueOf(z)), new C5911ly1("text", AbstractC5868ln2.p0(400, c3040bE.b))), 24));
                    i2++;
                    i = 0;
                    j = 0;
                }
            }
        }
        context.getSharedPreferences("maya_ops_backfill", i).edit().putLong("chats_at", j2).apply();
    }

    public static void l(Context context, long j, int i) {
        Long l;
        long j2 = j;
        List listS = C6630oe1.r.f(context).s();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listS) {
            if (((C3952ee1) obj).i > j2) {
                arrayList.add(obj);
            }
        }
        List<C3952ee1> listL0 = AbstractC6552oM.l0(AbstractC6552oM.k0(arrayList, new C9086xo1(4)), i);
        try {
            m(context, listS);
        } catch (Throwable unused) {
        }
        File file = AbstractC3806e6.a;
        int size = listS.size();
        int size2 = listL0.size();
        Iterator it = listS.iterator();
        if (it.hasNext()) {
            Long lValueOf = Long.valueOf(((C3952ee1) it.next()).i);
            while (it.hasNext()) {
                Long lValueOf2 = Long.valueOf(((C3952ee1) it.next()).i);
                if (lValueOf.compareTo(lValueOf2) < 0) {
                    lValueOf = lValueOf2;
                }
            }
            l = lValueOf;
        } else {
            l = null;
        }
        long jLongValue = l != null ? l.longValue() : 0L;
        StringBuilder sbK = AbstractC1329Mu.k(size, size2, "OPS memories: store=", " newer_than_mark=", " mark=");
        sbK.append(j2);
        sbK.append(" newest_in_store=");
        sbK.append(jLongValue);
        AbstractC3806e6.c(sbK.toString());
        if (listL0.isEmpty()) {
            return;
        }
        C4561gv1 c4561gv1G = C4561gv1.g.g(context);
        for (C3952ee1 c3952ee1 : listL0) {
            long j3 = c3952ee1.i;
            if (j3 > j2) {
                j2 = j3;
            }
            c4561gv1G.a(new C3223bv1(j3, "memory", c3952ee1.c, (Boolean) null, PU0.g(new C5911ly1("fact_id", String.valueOf(c3952ee1.a)), new C5911ly1("text", c3952ee1.b), new C5911ly1("category", c3952ee1.c), new C5911ly1("importance", String.valueOf(c3952ee1.g)), new C5911ly1("updated_at", String.valueOf(c3952ee1.i / 1000.0d))), 24));
            j2 = j2;
        }
        context.getSharedPreferences("maya_ops_backfill", 0).edit().putLong("facts_at", j2).apply();
    }

    public static void m(Context context, List list) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("maya_ops_backfill", 0);
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i = sharedPreferences.getInt("fact_count", -1);
        long j = sharedPreferences.getLong("fact_index_at", 0L);
        if (list.size() != i || jCurrentTimeMillis - j >= 86400000) {
            C4561gv1.g.g(context).a(new C3223bv1(jCurrentTimeMillis, "memory_index", "index", (Boolean) null, PU0.g(new C5911ly1("count", String.valueOf(list.size())), new C5911ly1("ids", AbstractC6552oM.Q(list, ",", null, null, C2683Zu1.Q, 30))), 24));
            File file = AbstractC3806e6.a;
            AbstractC3806e6.c("OPS memory index sent: " + list.size() + " facts (was " + i + ")");
            sharedPreferences.edit().putInt("fact_count", list.size()).putLong("fact_index_at", jCurrentTimeMillis).apply();
        }
    }

    public static void n(Context context) {
        Object nu1;
        if (!C8097u70.d.q(context).a()) {
            AbstractC3806e6.c("OPS syncDelta skipped: diagnostics off");
            return;
        }
        try {
            l(context, context.getSharedPreferences("maya_ops_backfill", 0).getLong("facts_at", 0L), 300);
            nu1 = UG2.a;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Throwable thA = OU1.a(nu1);
        if (thA != null) {
            File file = AbstractC3806e6.a;
            AbstractC7896tN0.l("OPS memories FAILED: ", thA.getClass().getSimpleName(), ": ", thA.getMessage());
        }
    }

    public static void o(Status status, Object obj, C2272Vv2 c2272Vv2) {
        if (status.O <= 0) {
            c2272Vv2.a.n(obj);
        } else {
            c2272Vv2.c(status.Q != null ? new C5514kU1(status) : new C8771we(status));
        }
    }
}
