package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class B93 {
    public static final void a(int i, C7639sQ c7639sQ, String str) {
        int i2;
        c7639sQ.d0(-339864695);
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
            long j = C4506gi.c().q;
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            DA2.b(str, a.q(c2527Yh1, 0.0f, 0.0f, 0.0f, 6, 7), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, (i2 & 14) | 48, 0, 65528);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 2));
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7005q3(str, i, 14);
        }
    }

    public static final void b(int i, C7639sQ c7639sQ) {
        int i2;
        int i3;
        String strF;
        boolean z;
        boolean z2;
        c7639sQ.d0(-2017373353);
        if (i == 0 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            InterfaceC6289nN0 interfaceC6289nN0 = (InterfaceC6289nN0) c7639sQ.l(AbstractC8176uQ0.a);
            InterfaceC6123mk1 interfaceC6123mk1F = I2.f(C3770dy2.d, c7639sQ);
            A03.a(interfaceC6289nN0, new C5891lt1(28, interfaceC6289nN0, context), c7639sQ);
            BU0 bu0G = AbstractC7837t83.g(new I2(7), new C6742p4(context, 18), c7639sQ, 8);
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            float f = 6;
            InterfaceC3170bi1 interfaceC3170bi1N = a.n(d.d(c2527Yh1, 1.0f), 4, f);
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
            int i4 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            boolean z3 = c7639sQ.a instanceof InterfaceC5041ii;
            if (!z3) {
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
            AbstractC2176Ux2 abstractC2176Ux2 = (AbstractC2176Ux2) interfaceC6123mk1F.getValue();
            if (AbstractC2894ag3.b(abstractC2176Ux2, C1864Rx2.b)) {
                c7639sQ.b0(1438526267);
                a(0, c7639sQ, AbstractC5952m63.i(R.string.toolsui_term_get_note, c7639sQ));
                IH.c(new C3557d92(context, 10), null, false, null, null, null, null, null, null, FP.a, c7639sQ, 805306368, 510);
                c7639sQ.r(false);
            } else if (AbstractC2894ag3.b(abstractC2176Ux2, C1864Rx2.a)) {
                c7639sQ.b0(2124624194);
                a(0, c7639sQ, AbstractC5952m63.i(R.string.toolsui_term_get_finding, c7639sQ));
                c7639sQ.r(false);
            } else {
                if (abstractC2176Ux2 instanceof C1656Px2) {
                    c7639sQ.b0(1438962499);
                    C1656Px2 c1656Px2 = (C1656Px2) abstractC2176Ux2;
                    long j = 1048576;
                    long j2 = c1656Px2.a / j;
                    long j3 = c1656Px2.b;
                    if (j3 > 0) {
                        strF = j2 + " / " + (j3 / j) + " MB";
                    } else {
                        strF = AbstractC1329Mu.f(j2, " MB");
                    }
                    a(0, c7639sQ, AbstractC5952m63.j(R.string.toolsui_term_get_downloading, new Object[]{strF}, c7639sQ));
                    c7639sQ.b0(2124635385);
                    if (j3 > 0) {
                        c7639sQ.b0(2124638173);
                        boolean zG = c7639sQ.g(abstractC2176Ux2);
                        Object objQ = c7639sQ.Q();
                        if (zG || objQ == C6300nQ.a) {
                            objQ = new C4956iO1((C1656Px2) abstractC2176Ux2, 28);
                            c7639sQ.l0(objQ);
                        }
                        c7639sQ.r(false);
                        z = true;
                        IH.e((InterfaceC0035Ai0) objQ, a.o(d.d(c2527Yh1, 1.0f), 0.0f, f, 1), 0L, 0L, c7639sQ, 48, 12);
                    } else {
                        z = true;
                    }
                    c7639sQ.r(false);
                    z2 = z;
                    IH.g(new C3557d92(context, 11), null, false, null, null, null, null, null, null, FP.b, c7639sQ, 805306368, 510);
                    c7639sQ.r(false);
                } else {
                    if (abstractC2176Ux2 instanceof C2072Tx2 ? true : abstractC2176Ux2 instanceof C1968Sx2) {
                        c7639sQ.b0(1439767538);
                        if (context.getPackageManager().canRequestPackageInstalls()) {
                            i3 = abstractC2176Ux2 instanceof C1968Sx2 ? R.string.toolsui_term_get_installing : R.string.toolsui_term_get_ready;
                        } else {
                            i3 = R.string.toolsui_term_get_permission;
                        }
                        a(0, c7639sQ, AbstractC5952m63.i(i3, c7639sQ));
                        C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
                        int i5 = c7639sQ.P;
                        AB1 ab1N2 = c7639sQ.n();
                        InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                        if (!z3) {
                            AbstractC2904ai3.m();
                            throw null;
                        }
                        c7639sQ.f0();
                        if (c7639sQ.O) {
                            c7639sQ.m(c4643hD0);
                        } else {
                            c7639sQ.o0();
                        }
                        Ve3.g(c7639sQ, mp, c3118bX1B);
                        Ve3.g(c7639sQ, mp2, ab1N2);
                        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                            AbstractC6494o8.n(i5, c7639sQ, i5, mp3);
                        }
                        Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
                        IH.c(new C8117uB1(context, bu0G), null, false, null, null, null, null, null, null, ZF2.m(-883757124, c7639sQ, new C6995q1(context, 4)), c7639sQ, 805306368, 510);
                        AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, 8));
                        IH.g(new C3557d92(context, 12), null, false, null, null, null, null, null, null, FP.c, c7639sQ, 805306368, 510);
                        c7639sQ.r(true);
                        c7639sQ.r(false);
                    } else if (AbstractC2894ag3.b(abstractC2176Ux2, C1864Rx2.c)) {
                        c7639sQ.b0(2124693343);
                        a(0, c7639sQ, AbstractC5952m63.i(R.string.toolsui_term_get_done, c7639sQ));
                        c7639sQ.r(false);
                    } else if (abstractC2176Ux2 instanceof C1760Qx2) {
                        c7639sQ.b0(1441084108);
                        switch (AbstractC0094Ax.C(((C1760Qx2) abstractC2176Ux2).a)) {
                            case 0:
                                i2 = R.string.toolsui_term_get_failed_offline;
                                break;
                            case 1:
                                i2 = R.string.toolsui_term_get_failed_release;
                                break;
                            case 2:
                                i2 = R.string.toolsui_term_get_failed_download;
                                break;
                            case 3:
                                i2 = R.string.toolsui_term_get_failed_space;
                                break;
                            case 4:
                                i2 = R.string.toolsui_term_get_failed_downloader;
                                break;
                            case 5:
                                i2 = R.string.toolsui_term_get_failed_installer;
                                break;
                            case 6:
                                i2 = R.string.toolsui_term_get_cancelled;
                                break;
                            default:
                                throw new C6288nN();
                        }
                        a(0, c7639sQ, AbstractC5952m63.i(i2, c7639sQ));
                        IH.c(new C3557d92(context, 13), null, false, null, null, null, null, null, null, FP.d, c7639sQ, 805306368, 510);
                        c7639sQ.r(false);
                    } else {
                        c7639sQ.b0(1441350615);
                        c7639sQ.r(false);
                    }
                }
                c7639sQ.r(z2);
            }
            z2 = true;
            c7639sQ.r(z2);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C6233n91(i, 19);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006d  */
    /* JADX WARN: Code duplicated, block: B:31:0x0078 A[LOOP:0: B:27:0x006b->B:31:0x0078, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x007b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x0055 A[EDGE_INSN: B:35:0x0055->B:23:0x0055 BREAK  A[LOOP:0: B:27:0x006b->B:31:0x0078], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x005f -> B:26:0x0062). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object c(defpackage.C3204bq2 r7, defpackage.InterfaceC4174fU r8) {
        /*
            boolean r0 = r8 instanceof defpackage.C2106Ug0
            if (r0 == 0) goto L13
            r0 = r8
            Ug0 r0 = (defpackage.C2106Ug0) r0
            int r1 = r0.T
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.T = r1
            goto L18
        L13:
            Ug0 r0 = new Ug0
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.S
            XU r1 = defpackage.XU.O
            int r2 = r0.T
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            bq2 r7 = r0.R
            defpackage.Gg3.i(r8)
            goto L62
        L2a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L32:
            defpackage.Gg3.i(r8)
            dq2 r8 = r7.S
            sJ1 r8 = r8.g0
            java.util.List r8 = r8.a
            int r2 = r8.size()
            r5 = r4
        L40:
            if (r5 >= r2) goto L51
            java.lang.Object r6 = r8.get(r5)
            zJ1 r6 = (defpackage.C9489zJ1) r6
            boolean r6 = r6.d
            if (r6 == 0) goto L4e
            r8 = r3
            goto L52
        L4e:
            int r5 = r5 + 1
            goto L40
        L51:
            r8 = r4
        L52:
            r8 = r8 ^ r3
            if (r8 != 0) goto L7b
        L55:
            tJ1 r8 = defpackage.EnumC7881tJ1.Q
            r0.R = r7
            r0.T = r3
            java.lang.Object r8 = r7.b(r8, r0)
            if (r8 != r1) goto L62
            return r1
        L62:
            sJ1 r8 = (defpackage.C7613sJ1) r8
            java.util.List r8 = r8.a
            int r2 = r8.size()
            r5 = r4
        L6b:
            if (r5 >= r2) goto L7b
            java.lang.Object r6 = r8.get(r5)
            zJ1 r6 = (defpackage.C9489zJ1) r6
            boolean r6 = r6.d
            if (r6 == 0) goto L78
            goto L55
        L78:
            int r5 = r5 + 1
            goto L6b
        L7b:
            UG2 r7 = defpackage.UG2.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.B93.c(bq2, fU):java.lang.Object");
    }

    public static final Object d(C3738dq2 c3738dq2, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC4174fU interfaceC4174fU) {
        Object objQ0 = c3738dq2.Q0(new C2210Vg0(interfaceC4174fU.h(), interfaceC0555Fi0, null), interfaceC4174fU);
        return objQ0 == XU.O ? objQ0 : UG2.a;
    }

    public static void e(long j, C0702Gt c0702Gt, int i, ArrayList arrayList, int i2, int i3, ArrayList arrayList2) {
        int i4;
        int i5;
        int i6;
        int i7 = i;
        if (i2 >= i3) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        for (int i8 = i2; i8 < i3; i8++) {
            if (((C1849Ru) arrayList.get(i8)).d() < i7) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
        }
        C1849Ru c1849Ru = (C1849Ru) arrayList.get(i2);
        C1849Ru c1849Ru2 = (C1849Ru) arrayList.get(i3 - 1);
        int i9 = -1;
        if (i7 == c1849Ru.d()) {
            int iIntValue = ((Number) arrayList2.get(i2)).intValue();
            int i10 = i2 + 1;
            C1849Ru c1849Ru3 = (C1849Ru) arrayList.get(i10);
            i4 = i10;
            i5 = iIntValue;
            c1849Ru = c1849Ru3;
        } else {
            i4 = i2;
            i5 = -1;
        }
        if (c1849Ru.i(i7) == c1849Ru2.i(i7)) {
            int iMin = Math.min(c1849Ru.d(), c1849Ru2.d());
            int i11 = 0;
            for (int i12 = i7; i12 < iMin && c1849Ru.i(i12) == c1849Ru2.i(i12); i12++) {
                i11++;
            }
            long j2 = 4;
            long j3 = (c0702Gt.P / j2) + j + ((long) 2) + ((long) i11) + 1;
            c0702Gt.s0(-i11);
            c0702Gt.s0(i5);
            int i13 = i11 + i7;
            while (i7 < i13) {
                c0702Gt.s0(c1849Ru.i(i7) & 255);
                i7++;
            }
            if (i4 + 1 == i3) {
                if (i13 != ((C1849Ru) arrayList.get(i4)).d()) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                c0702Gt.s0(((Number) arrayList2.get(i4)).intValue());
                return;
            } else {
                C0702Gt c0702Gt2 = new C0702Gt();
                c0702Gt.s0(((int) ((c0702Gt2.P / j2) + j3)) * (-1));
                e(j3, c0702Gt2, i13, arrayList, i4, i3, arrayList2);
                c0702Gt.S(c0702Gt2);
                return;
            }
        }
        int i14 = 1;
        for (int i15 = i4 + 1; i15 < i3; i15++) {
            if (((C1849Ru) arrayList.get(i15 - 1)).i(i7) != ((C1849Ru) arrayList.get(i15)).i(i7)) {
                i14++;
            }
        }
        long j4 = 4;
        long j5 = (c0702Gt.P / j4) + j + ((long) 2) + ((long) (i14 * 2));
        c0702Gt.s0(i14);
        c0702Gt.s0(i5);
        for (int i16 = i4; i16 < i3; i16++) {
            int i17 = ((C1849Ru) arrayList.get(i16)).i(i7);
            if (i16 == i4 || i17 != ((C1849Ru) arrayList.get(i16 - 1)).i(i7)) {
                c0702Gt.s0(i17 & 255);
            }
        }
        C0702Gt c0702Gt3 = new C0702Gt();
        int i18 = i4;
        while (i18 < i3) {
            byte bI = ((C1849Ru) arrayList.get(i18)).i(i7);
            int i19 = i18 + 1;
            int i20 = i19;
            while (true) {
                if (i20 >= i3) {
                    i6 = i3;
                    break;
                } else {
                    if (bI != ((C1849Ru) arrayList.get(i20)).i(i7)) {
                        i6 = i20;
                        break;
                    }
                    i20++;
                }
            }
            if (i19 == i6 && i7 + 1 == ((C1849Ru) arrayList.get(i18)).d()) {
                c0702Gt.s0(((Number) arrayList2.get(i18)).intValue());
            } else {
                c0702Gt.s0(((int) ((c0702Gt3.P / j4) + j5)) * i9);
                e(j5, c0702Gt3, i7 + 1, arrayList, i18, i6, arrayList2);
            }
            c0702Gt3 = c0702Gt3;
            i18 = i6;
            i9 = -1;
        }
        c0702Gt.S(c0702Gt3);
    }
}
