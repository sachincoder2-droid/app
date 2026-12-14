package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: renamed from: Vb0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2190Vb0 {
    public static final long a = Qh3.d(4281652121L);
    public static final List b = AbstractC6820pM.i("family", "child", "friend", "partner", "colleague", "other");

    public static final void a(InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0555Fi0 interfaceC0555Fi0, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(936498373);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.i(interfaceC0035Ai0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(interfaceC0555Fi0) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            c7639sQ.b0(-2128102460);
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            H53 h53 = H53.Y;
            if (objQ == c6536oI) {
                objQ = T03.h("", h53);
                c7639sQ.l0(objQ);
            }
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
            Object objI = AbstractC9355yo2.i(-2128100905, c7639sQ, false);
            if (objI == c6536oI) {
                objI = T03.h("family", h53);
                c7639sQ.l0(objI);
            }
            InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objI;
            Object objI2 = AbstractC9355yo2.i(-2128098681, c7639sQ, false);
            if (objI2 == c6536oI) {
                objI2 = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objI2);
            }
            InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objI2;
            c7639sQ.r(false);
            Q93.a(interfaceC0035Ai0, ZF2.m(-159498883, c7639sQ, new Z6(interfaceC0555Fi0, interfaceC6123mk1, interfaceC6123mk3, interfaceC6123mk2, 8)), null, ZF2.m(-744270533, c7639sQ, new C5933m3(10, interfaceC0035Ai0)), null, AO.u, ZF2.m(-1621428008, c7639sQ, new C1874Sa0(interfaceC6123mk1, interfaceC6123mk2, interfaceC6123mk3, 1)), null, 0L, 0L, 0L, 0L, 0.0f, null, c7639sQ, (i3 & 14) | 1772592, 0, 16276);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C8602w1(interfaceC0035Ai0, interfaceC0555Fi0, i, 20);
        }
    }

    public static final void b(XZ0 xz0, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
        int i2;
        Object next;
        InterfaceC6123mk1 interfaceC6123mk1;
        C6536oI c6536oI;
        boolean z;
        InterfaceC0035Ai0 interfaceC0035Ai1;
        InterfaceC6123mk1 interfaceC6123mk2;
        InterfaceC0035Ai0 interfaceC0035Ai2;
        C6536oI c6536oI2;
        int i3;
        C7639sQ c7639sQ2;
        boolean z2;
        InterfaceC6123mk1 interfaceC6123mk3;
        InterfaceC6123mk1 interfaceC6123mk4;
        InterfaceC6123mk1 interfaceC6123mk5;
        InterfaceC6123mk1 interfaceC6123mk6;
        InterfaceC6123mk1 interfaceC6123mk7;
        c7639sQ.d0(-989181363);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.i(xz0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? 32 : 16;
        }
        int i4 = i2;
        if ((i4 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
            interfaceC0035Ai2 = interfaceC0035Ai0;
        } else {
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI3 = C6300nQ.a;
            if (objQ == c6536oI3) {
                objQ = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
            }
            WU wu = ((DQ) objQ).O;
            InterfaceC6123mk1 interfaceC6123mk1F = I2.f(AbstractC6078mb0.f, c7639sQ);
            c7639sQ.b0(-27940396);
            Object objQ2 = c7639sQ.Q();
            if (objQ2 == c6536oI3) {
                objQ2 = AbstractC3708dj.h(c7639sQ);
            }
            C2628Zg2 c2628Zg2 = (C2628Zg2) objQ2;
            Object objI = AbstractC9355yo2.i(-27938179, c7639sQ, false);
            H53 h53 = H53.Y;
            if (objI == c6536oI3) {
                objI = AbstractC1329Mu.b(context.getSharedPreferences("maya_faces", 0).getLong("consent_v1", 0L) > 0, h53, c7639sQ);
            }
            InterfaceC6123mk1 interfaceC6123mk8 = (InterfaceC6123mk1) objI;
            Object objI2 = AbstractC9355yo2.i(-27935517, c7639sQ, false);
            if (objI2 == c6536oI3) {
                objI2 = T03.h(null, h53);
                c7639sQ.l0(objI2);
            }
            InterfaceC6123mk1 interfaceC6123mk9 = (InterfaceC6123mk1) objI2;
            Object objI3 = AbstractC9355yo2.i(-27932729, c7639sQ, false);
            if (objI3 == c6536oI3) {
                objI3 = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objI3);
            }
            InterfaceC6123mk1 interfaceC6123mk10 = (InterfaceC6123mk1) objI3;
            Object objI4 = AbstractC9355yo2.i(-27930873, c7639sQ, false);
            if (objI4 == c6536oI3) {
                objI4 = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objI4);
            }
            InterfaceC6123mk1 interfaceC6123mk11 = (InterfaceC6123mk1) objI4;
            Object objI5 = AbstractC9355yo2.i(-27928939, c7639sQ, false);
            if (objI5 == c6536oI3) {
                objI5 = T03.h(null, h53);
                c7639sQ.l0(objI5);
            }
            InterfaceC6123mk1 interfaceC6123mk12 = (InterfaceC6123mk1) objI5;
            Object objI6 = AbstractC9355yo2.i(-27926763, c7639sQ, false);
            if (objI6 == c6536oI3) {
                objI6 = T03.h(null, h53);
                c7639sQ.l0(objI6);
            }
            InterfaceC6123mk1 interfaceC6123mk13 = (InterfaceC6123mk1) objI6;
            Object objI7 = AbstractC9355yo2.i(-27924473, c7639sQ, false);
            if (objI7 == c6536oI3) {
                objI7 = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objI7);
            }
            InterfaceC6123mk1 interfaceC6123mk14 = (InterfaceC6123mk1) objI7;
            c7639sQ.r(false);
            C3639dU c3639dU = (C3639dU) wu;
            InterfaceC6123mk1 interfaceC6123mk15 = interfaceC6123mk9;
            InterfaceC6123mk1 interfaceC6123mk16 = interfaceC6123mk8;
            A03.e(c7639sQ, new C1462Ob0(c3639dU, c2628Zg2, context, interfaceC6123mk14, null), UG2.a);
            ListIterator listIterator = c2628Zg2.listIterator();
            while (true) {
                C2042Tq0 c2042Tq0 = (C2042Tq0) listIterator;
                if (!c2042Tq0.hasNext()) {
                    next = null;
                    break;
                }
                next = c2042Tq0.next();
                C1404Nm2 c1404Nm2 = (C1404Nm2) next;
                if (AbstractC2894ag3.b(c1404Nm2.c, "boss") && AbstractC2894ag3.b(c1404Nm2.d, "yunet640-sfacew8-v1")) {
                    break;
                }
            }
            C1404Nm2 c1404Nm3 = (C1404Nm2) next;
            boolean z3 = ((InterfaceC5008ib0) interfaceC6123mk1F.getValue()) instanceof C4740hb0;
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            float f = 0;
            InterfaceC6123mk1 interfaceC6123mk17 = interfaceC6123mk13;
            AbstractC4743hb3.b(d.d(c2527Yh1, 1.0f), null, null, 0L, null, 0.0f, new C2175Ux1(f, f, f, f), ZF2.m(-1354236771, c7639sQ, new C6780pC(z3, c2628Zg2, xz0, interfaceC6123mk16, interfaceC6123mk15, c1404Nm3)), c7639sQ, 14155782, 62);
            c7639sQ.b0(-27761139);
            if (!z3) {
                AbstractC4743hb3.b(AbstractC9355yo2.f(c2527Yh1, 12, c7639sQ, c2527Yh1, 1.0f), null, null, 0L, null, 0.0f, null, ZF2.m(-2064576990, c7639sQ, new C7010q4(1, interfaceC6123mk1F, context)), c7639sQ, 12582918, 126);
            }
            if (((Boolean) AbstractC6494o8.h(c7639sQ, false, -27690045, interfaceC6123mk14)).booleanValue()) {
                String strD = PU1.d(c2527Yh1, 8, c7639sQ, R.string.settings_safety_faces_read_problem, c7639sQ);
                C4506gi.a.a();
                DA2.b(strD, null, C4506gi.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
            }
            c7639sQ.r(false);
            float f2 = 20;
            String strD2 = PU1.d(c2527Yh1, f2, c7639sQ, R.string.settings_safety_faces_people_label, c7639sQ);
            C4506gi.a.a();
            DA2.b(strD2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.P(), c7639sQ, 0, 0, 65530);
            float f3 = 8;
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f3));
            c7639sQ.b0(-27675486);
            if (c2628Zg2.isEmpty()) {
                AbstractC4743hb3.b(d.d(c2527Yh1, 1.0f), null, null, 0L, null, 0.0f, null, AO.e, c7639sQ, 12582918, 126);
            }
            c7639sQ.r(false);
            c7639sQ.b0(-27661907);
            ListIterator listIterator2 = c2628Zg2.listIterator();
            while (true) {
                C2042Tq0 c2042Tq1 = (C2042Tq0) listIterator2;
                if (!c2042Tq1.hasNext()) {
                    break;
                }
                C1404Nm2 c1404Nm4 = (C1404Nm2) c2042Tq1.next();
                InterfaceC6123mk1 interfaceC6123mk18 = interfaceC6123mk15;
                InterfaceC6123mk1 interfaceC6123mk19 = interfaceC6123mk16;
                ListIterator listIterator3 = listIterator2;
                InterfaceC6123mk1 interfaceC6123mk20 = interfaceC6123mk17;
                c(c1404Nm4, new C8637w8(c1404Nm4, xz0, interfaceC6123mk19, interfaceC6123mk18), new C1774Rb0(c1404Nm4, interfaceC6123mk12, 0), new C1774Rb0(c1404Nm4, interfaceC6123mk20, 1), c7639sQ, 8);
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f3));
                interfaceC6123mk15 = interfaceC6123mk18;
                interfaceC6123mk16 = interfaceC6123mk19;
                interfaceC6123mk17 = interfaceC6123mk20;
                listIterator2 = listIterator3;
            }
            InterfaceC6123mk1 interfaceC6123mk21 = interfaceC6123mk17;
            InterfaceC6123mk1 interfaceC6123mk22 = interfaceC6123mk16;
            InterfaceC6123mk1 interfaceC6123mk23 = interfaceC6123mk15;
            c7639sQ.r(false);
            InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh1, 1.0f);
            c7639sQ.b0(-27645572);
            if (c1404Nm3 != null) {
                c7639sQ.b0(-27644963);
                Object objQ3 = c7639sQ.Q();
                c6536oI = c6536oI3;
                if (objQ3 == c6536oI) {
                    interfaceC6123mk1 = interfaceC6123mk10;
                    objQ3 = new C1151Lb0(interfaceC6123mk1, 2);
                    c7639sQ.l0(objQ3);
                } else {
                    interfaceC6123mk1 = interfaceC6123mk10;
                }
                z = false;
                c7639sQ.r(false);
                interfaceC0035Ai1 = (InterfaceC0035Ai0) objQ3;
            } else {
                interfaceC6123mk1 = interfaceC6123mk10;
                c6536oI = c6536oI3;
                z = false;
                interfaceC0035Ai1 = null;
            }
            c7639sQ.r(z);
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            InterfaceC6123mk1 interfaceC6123mk24 = interfaceC6123mk1;
            long jB = C8427vM.b(c1404Nm3 != null ? 0.1f : 0.04f, C4506gi.c().k);
            c4506gi.a();
            AbstractC4743hb3.b(interfaceC3170bi1D, interfaceC0035Ai1, null, jB, new C8427vM(C8427vM.b(c1404Nm3 != null ? 0.6f : 0.2f, C4506gi.c().k)), 0.0f, null, ZF2.m(171738054, c7639sQ, new C1670Qb0(c1404Nm3, 1)), c7639sQ, 12582918, 100);
            String strD3 = PU1.d(c2527Yh1, f2, c7639sQ, R.string.settings_safety_faces_use_label, c7639sQ);
            c4506gi.a();
            DA2.b(strD3, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.P(), c7639sQ, 0, 0, 65530);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f3));
            AbstractC2904ai3.h(AbstractC3707di3.d(), AbstractC5952m63.i(R.string.settings_safety_flset_title, c7639sQ), AbstractC5952m63.i(R.string.settings_safety_faces_facelock_sub, c7639sQ), interfaceC0035Ai0, null, 0L, "page.face_lock", c7639sQ, ((i4 << 6) & 7168) | 1572864);
            AbstractC4743hb3.b(AbstractC9355yo2.f(c2527Yh1, f2, c7639sQ, c2527Yh1, 1.0f), null, null, 0L, null, 0.0f, null, ZF2.m(-2142067163, c7639sQ, new C3698dh(interfaceC6123mk11, 9)), c7639sQ, 12582918, 126);
            C6232n90 c6232n90 = (C6232n90) interfaceC6123mk23.getValue();
            c7639sQ.b0(-27567518);
            if (c6232n90 == null) {
                interfaceC6123mk4 = interfaceC6123mk21;
                i3 = 4;
                z2 = false;
                interfaceC0035Ai2 = interfaceC0035Ai0;
                c7639sQ2 = c7639sQ;
                c6536oI2 = c6536oI;
                interfaceC6123mk3 = interfaceC6123mk23;
            } else {
                c7639sQ.b0(225411549);
                Object objQ4 = c7639sQ.Q();
                if (objQ4 == c6536oI) {
                    interfaceC6123mk2 = interfaceC6123mk23;
                    objQ4 = new C1151Lb0(interfaceC6123mk2, 4);
                    c7639sQ.l0(objQ4);
                } else {
                    interfaceC6123mk2 = interfaceC6123mk23;
                }
                c7639sQ.r(false);
                interfaceC0035Ai2 = interfaceC0035Ai0;
                c6536oI2 = c6536oI;
                i3 = 4;
                c7639sQ2 = c7639sQ;
                z2 = false;
                interfaceC6123mk3 = interfaceC6123mk2;
                interfaceC6123mk4 = interfaceC6123mk21;
                Q93.a((InterfaceC0035Ai0) objQ4, ZF2.m(-483526165, c7639sQ, new QZ(context, c6232n90, xz0, interfaceC6123mk22, interfaceC6123mk2, 1)), null, ZF2.m(419394413, c7639sQ, new C7808t3(interfaceC6123mk2, 18)), null, AO.i, AO.j, null, 0L, 0L, 0L, 0L, 0.0f, null, c7639sQ, 1772598, 0, 16276);
            }
            if (((Boolean) AbstractC6494o8.h(c7639sQ2, z2, -27541241, interfaceC6123mk24)).booleanValue()) {
                c7639sQ2.b0(-27539362);
                Object objQ5 = c7639sQ.Q();
                if (objQ5 == c6536oI2) {
                    objQ5 = new C7879tJ(interfaceC6123mk24, 26);
                    c7639sQ2.l0(objQ5);
                }
                InterfaceC0035Ai0 interfaceC0035Ai3 = (InterfaceC0035Ai0) objQ5;
                c7639sQ2.r(z2);
                c7639sQ2.b0(-27537661);
                boolean z4 = (i4 & 14) != i3 ? z2 : true;
                Object objQ6 = c7639sQ.Q();
                if (z4 || objQ6 == c6536oI2) {
                    interfaceC6123mk5 = interfaceC6123mk22;
                    objQ6 = new C2041Tq(interfaceC6123mk24, xz0, interfaceC6123mk5, interfaceC6123mk3);
                    c7639sQ2.l0(objQ6);
                } else {
                    interfaceC6123mk5 = interfaceC6123mk22;
                }
                c7639sQ2.r(z2);
                a(interfaceC0035Ai3, (InterfaceC0555Fi0) objQ6, c7639sQ2, 6);
            } else {
                interfaceC6123mk5 = interfaceC6123mk22;
            }
            c7639sQ2.r(z2);
            C1404Nm2 c1404Nm5 = (C1404Nm2) interfaceC6123mk12.getValue();
            c7639sQ2.b0(-27527754);
            if (c1404Nm5 != null) {
                c7639sQ2.b0(225451228);
                Object objQ7 = c7639sQ.Q();
                if (objQ7 == c6536oI2) {
                    interfaceC6123mk6 = interfaceC6123mk12;
                    objQ7 = new C7879tJ(interfaceC6123mk6, 27);
                    c7639sQ2.l0(objQ7);
                } else {
                    interfaceC6123mk6 = interfaceC6123mk12;
                }
                c7639sQ2.r(z2);
                Q93.a((InterfaceC0035Ai0) objQ7, ZF2.m(811225093, c7639sQ2, new C3945ed(c3639dU, interfaceC6123mk6, c1404Nm5, c2628Zg2, context, interfaceC6123mk14)), null, ZF2.m(737640515, c7639sQ2, new C7808t3(interfaceC6123mk6, 16)), null, ZF2.m(664055937, c7639sQ2, new C0839Ib0(c1404Nm5, 0)), ZF2.m(-1520220000, c7639sQ2, new C0839Ib0(c1404Nm5, 1)), null, 0L, 0L, 0L, 0L, 0.0f, null, c7639sQ, 1772598, 0, 16276);
            }
            c7639sQ2.r(z2);
            C1404Nm2 c1404Nm6 = (C1404Nm2) interfaceC6123mk4.getValue();
            c7639sQ2.b0(-27500525);
            if (c1404Nm6 != null) {
                c7639sQ2.b0(225478902);
                Object objQ8 = c7639sQ.Q();
                if (objQ8 == c6536oI2) {
                    objQ8 = new C7879tJ(interfaceC6123mk4, 29);
                    c7639sQ2.l0(objQ8);
                }
                c7639sQ2.r(z2);
                AbstractC6384ni3.a((InterfaceC0035Ai0) objQ8, new C2045Tr(c3639dU, interfaceC6123mk4, c1404Nm6, c2628Zg2, context, interfaceC6123mk14, 2), false, c7639sQ, 6, 4);
            }
            c7639sQ2.r(z2);
            if (((Boolean) 
            /*  JADX ERROR: Method code generation error
                jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r6v6 mk1
                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                */
            /*
                Method dump skipped, instruction units count: 1732
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: defpackage.AbstractC2190Vb0.b(XZ0, Ai0, sQ, int):void");
        }

        public static final void c(C1404Nm2 c1404Nm2, C8637w8 c8637w8, C1774Rb0 c1774Rb0, C1774Rb0 c1774Rb1, C7639sQ c7639sQ, int i) {
            c7639sQ.d0(-1040173276);
            boolean z = !AbstractC2894ag3.b(c1404Nm2.d, "yunet640-sfacew8-v1");
            float f = 14;
            AbstractC4743hb3.b(d.d(C2527Yh1.b, 1.0f), null, null, 0L, null, 0.0f, new C2175Ux1(f, f, f, f), ZF2.m(-600510092, c7639sQ, new C7076qJ(h(c1404Nm2.c), c1774Rb1, c8637w8, c1774Rb0, c1404Nm2, z)), c7639sQ, 14155782, 62);
            BO1 bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new T8((Object) c1404Nm2, (Object) c8637w8, (InterfaceC0347Di0) c1774Rb0, (InterfaceC0347Di0) c1774Rb1, i, 3);
            }
        }

        public static final void d(XZ0 xz0, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, C6232n90 c6232n90) {
            if (c6232n90.a == 1 && !((Boolean) interfaceC6123mk1.getValue()).booleanValue()) {
                interfaceC6123mk2.setValue(c6232n90);
                return;
            }
            C2544Yl2 c2544Yl2 = AbstractC6500o90.a;
            c2544Yl2.getClass();
            c2544Yl2.j(null, c6232n90);
            xz0.a();
        }

        public static final void e(WU wu, C2628Zg2 c2628Zg2, Context context, InterfaceC6123mk1 interfaceC6123mk1) {
            AbstractC5030if3.f(wu, null, 0, new C1982Tb0(c2628Zg2, context, interfaceC6123mk1, null), 3);
        }

        public static final void f(C6986pz0 c6986pz0, String str, long j, C7639sQ c7639sQ, int i, int i2) {
            int i3;
            long j2;
            long j3;
            c7639sQ.d0(1677550926);
            if ((i & 14) == 0) {
                i3 = (c7639sQ.g(c6986pz0) ? 4 : 2) | i;
            } else {
                i3 = i;
            }
            if ((i & 112) == 0) {
                i3 |= c7639sQ.g(str) ? 32 : 16;
            }
            if ((i & 896) == 0) {
                if ((i2 & 4) == 0) {
                    j2 = j;
                    int i4 = c7639sQ.f(j2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
                    i3 |= i4;
                } else {
                    j2 = j;
                }
                i3 |= i4;
            } else {
                j2 = j;
            }
            if ((i3 & 731) == 146 && c7639sQ.F()) {
                c7639sQ.V();
                j3 = j2;
            } else {
                c7639sQ.X();
                if ((i & 1) != 0 && !c7639sQ.D()) {
                    c7639sQ.V();
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                    }
                } else if ((i2 & 4) != 0) {
                    C4506gi.a.a();
                    j2 = C4506gi.c().p;
                    i3 &= -897;
                }
                int i5 = i3;
                long j4 = j2;
                c7639sQ.s();
                C2527Yh1 c2527Yh1 = C2527Yh1.b;
                float f = 5;
                InterfaceC3170bi1 interfaceC3170bi1N = a.n(androidx.compose.foundation.a.b(AbstractC7183qh3.a(c2527Yh1, RW1.a()), C8427vM.b(0.08f, C8427vM.d), AbstractC5416k63.a), 10, f);
                C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
                int i6 = c7639sQ.P;
                AB1 ab1N = c7639sQ.n();
                InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N);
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
                Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B);
                Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                MP mp = C4962iQ.g;
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i6))) {
                    AbstractC6494o8.n(i6, c7639sQ, i6, mp);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                c7639sQ.b0(-350372605);
                if (c6986pz0 != null) {
                    AbstractC3760dw0.a(c6986pz0, null, d.l(c2527Yh1, 14), j4, c7639sQ, (i5 & 14) | 432 | ((i5 << 3) & 7168), 0);
                    AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, f));
                }
                c7639sQ.r(false);
                DA2.b(str, null, j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, ((i5 >> 3) & 14) | (i5 & 896), 0, 65530);
                c7639sQ.r(true);
                j3 = j4;
            }
            BO1 bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C2086Ub0(c6986pz0, str, j3, i, i2);
            }
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:27:0x0051 A[RETURN, SYNTHETIC] */
        public static final int g(String str) {
            switch (str) {
                case "friend":
                    return R.string.settings_safety_faces_role_friend;
                case "partner":
                    return R.string.settings_safety_faces_role_partner;
                case "boss":
                    return R.string.settings_safety_faces_role_you;
                case "child":
                    return R.string.settings_safety_faces_role_kid;
                case "other":
                    return R.string.settings_safety_faces_role_other;
                case "colleague":
                    return R.string.settings_safety_faces_role_colleague;
                default:
                    return R.string.settings_safety_faces_role_family;
            }
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public static final long h(String str) {
            switch (str.hashCode()) {
                case -1266283874:
                    if (str.equals("friend")) {
                        return Qh3.d(4281652121L);
                    }
                    break;
                case -792929080:
                    if (str.equals("partner")) {
                        return Qh3.d(4294210230L);
                    }
                    break;
                case 3029869:
                    if (str.equals("boss")) {
                        return Qh3.d(4283399423L);
                    }
                    break;
                case 94631196:
                    if (str.equals("child")) {
                        return Qh3.d(4281908728L);
                    }
                    break;
                case 106069776:
                    if (str.equals("other")) {
                        return Qh3.d(4287931320L);
                    }
                    break;
                case 1883419567:
                    if (str.equals("colleague")) {
                        return Qh3.d(4294688548L);
                    }
                    break;
            }
            return Qh3.d(4289170426L);
        }
    }
