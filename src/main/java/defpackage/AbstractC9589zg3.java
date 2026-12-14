package defpackage;

import android.content.Context;
import android.os.Build;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.b;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.R;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* JADX INFO: renamed from: zg3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9589zg3 {
    public static boolean a = false;
    public static Method b;

    /* JADX WARN: Code duplicated, block: B:224:0x0708  */
    /* JADX WARN: Code duplicated, block: B:227:0x0718  */
    /* JADX WARN: Code duplicated, block: B:228:0x0723  */
    /* JADX WARN: Code duplicated, block: B:231:0x0739  */
    /* JADX WARN: Code duplicated, block: B:232:0x073f  */
    /* JADX WARN: Code duplicated, block: B:234:0x0752  */
    /* JADX WARN: Code duplicated, block: B:236:0x0766  */
    /* JADX WARN: Code duplicated, block: B:238:0x076c  */
    /* JADX WARN: Code duplicated, block: B:239:0x077e  */
    /* JADX WARN: Code duplicated, block: B:240:0x078a  */
    /* JADX WARN: Code duplicated, block: B:242:0x0796  */
    /* JADX WARN: Code duplicated, block: B:244:0x07a2  */
    /* JADX WARN: Code duplicated, block: B:245:0x07aa  */
    /* JADX WARN: Code duplicated, block: B:246:0x07b6  */
    /* JADX WARN: Code duplicated, block: B:247:0x07c1  */
    /* JADX WARN: Code duplicated, block: B:249:0x07d2  */
    /* JADX WARN: Code duplicated, block: B:251:0x07d9  */
    /* JADX WARN: Code duplicated, block: B:253:0x07ec  */
    /* JADX WARN: Code duplicated, block: B:255:0x07f1  */
    /* JADX WARN: Code duplicated, block: B:262:0x0809  */
    /* JADX WARN: Code duplicated, block: B:264:0x0812  */
    /* JADX WARN: Code duplicated, block: B:265:0x081b  */
    /* JADX WARN: Code duplicated, block: B:267:0x0823  */
    /* JADX WARN: Code duplicated, block: B:268:0x0839  */
    /* JADX WARN: Code duplicated, block: B:270:0x0848  */
    /* JADX WARN: Code duplicated, block: B:272:0x0851  */
    /* JADX WARN: Code duplicated, block: B:274:0x085c  */
    /* JADX WARN: Code duplicated, block: B:276:0x0864  */
    /* JADX WARN: Code duplicated, block: B:277:0x086b  */
    /* JADX WARN: Code duplicated, block: B:279:0x0873  */
    /* JADX WARN: Code duplicated, block: B:284:0x0893  */
    /* JADX WARN: Code duplicated, block: B:288:0x08a6  */
    /* JADX WARN: Code duplicated, block: B:290:0x08af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:291:0x08b1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:292:0x08b3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:293:0x08b5  */
    /* JADX WARN: Code duplicated, block: B:294:0x08c1  */
    /* JADX WARN: Code duplicated, block: B:296:0x08ca  */
    /* JADX WARN: Code duplicated, block: B:297:0x08d6  */
    /* JADX WARN: Code duplicated, block: B:298:0x08ec  */
    /* JADX WARN: Code duplicated, block: B:302:0x0906  */
    /* JADX WARN: Code duplicated, block: B:304:0x0910  */
    /* JADX WARN: Code duplicated, block: B:306:0x091d  */
    /* JADX WARN: Code duplicated, block: B:309:0x0932  */
    /* JADX WARN: Code duplicated, block: B:310:0x0934  */
    /* JADX WARN: Code duplicated, block: B:317:0x099d  */
    /* JADX WARN: Code duplicated, block: B:320:0x09b3  */
    /* JADX WARN: Code duplicated, block: B:322:0x09cc  */
    /* JADX WARN: Code duplicated, block: B:323:0x09d7  */
    /* JADX WARN: Code duplicated, block: B:326:0x0a06  */
    /* JADX WARN: Code duplicated, block: B:329:0x0a18 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x00da  */
    /* JADX WARN: Code duplicated, block: B:330:0x0a1a  */
    /* JADX WARN: Code duplicated, block: B:331:0x0a20  */
    /* JADX WARN: Code duplicated, block: B:334:0x0a34  */
    /* JADX WARN: Code duplicated, block: B:338:0x0a6f  */
    /* JADX WARN: Code duplicated, block: B:340:0x0a85  */
    /* JADX WARN: Code duplicated, block: B:372:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00f2  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v171 */
    /* JADX WARN: Type inference failed for: r0v89 */
    /* JADX WARN: Type inference failed for: r0v90, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v114 */
    /* JADX WARN: Type inference failed for: r1v77, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v96 */
    public static final void a(FW1 fw1, C5730lH1 c5730lH1, String str, boolean z, boolean z2, C7639sQ c7639sQ, int i) {
        String str2;
        String str3;
        int i2;
        EnumC8377v92 enumC8377v92;
        boolean z3;
        String strJ;
        InterfaceC6123mk1 interfaceC6123mk1;
        Object obj;
        String strJ2;
        String str4;
        String str5;
        ?? r0;
        int i3;
        int i4;
        AbstractC9321yg3 abstractC9321yg3;
        int i5;
        boolean z4;
        int i6;
        int i7;
        String strC;
        String str6;
        int iHashCode;
        boolean z5;
        int i8;
        boolean z6;
        int i9;
        int i10;
        ?? r1;
        String str7;
        int i11;
        int iC;
        boolean z7;
        String strC2;
        String str8;
        String strW;
        String str9;
        boolean z8;
        boolean z9;
        C6536oI c6536oI;
        BO1 bo1V;
        String string;
        Object objQ;
        Object obj2;
        Object objQ2;
        InterfaceC6123mk1 interfaceC6123mk2;
        Object obj3;
        String str10;
        String str11;
        c7639sQ.d0(-1070467397);
        A03.e(c7639sQ, new QB((Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b), null), UG2.a);
        HB hb = HB.a;
        C3834eC c3834eC = (C3834eC) I2.f(HB.i, c7639sQ).getValue();
        c7639sQ.b0(-764259701);
        if (c3834eC != null) {
            String str12 = c3834eC.a;
            if (AbstractC2894ag3.b(str12, fw1.a)) {
                c7639sQ.r(false);
                InterfaceC6123mk1 interfaceC6123mk1F = I2.f(HB.k, c7639sQ);
                InterfaceC6123mk1 interfaceC6123mk1F2 = I2.f(c5730lH1.k, c7639sQ);
                Object objQ3 = c7639sQ.Q();
                C6536oI c6536oI2 = C6300nQ.a;
                Object objJ = objQ3;
                if (objQ3 == c6536oI2) {
                    objJ = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
                }
                WU wu = ((DQ) objJ).O;
                c7639sQ.b0(-764251077);
                Object objQ4 = c7639sQ.Q();
                H53 h53 = H53.Y;
                Object obj4 = objQ4;
                if (objQ4 == c6536oI2) {
                    C9126xy1 c9126xy1H = T03.h(Boolean.FALSE, h53);
                    c7639sQ.l0(c9126xy1H);
                    obj4 = c9126xy1H;
                }
                InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) obj4;
                Object objI = AbstractC9355yo2.i(-764249317, c7639sQ, false);
                Object obj5 = objI;
                if (objI == c6536oI2) {
                    C9126xy1 c9126xy1H2 = T03.h(Boolean.FALSE, h53);
                    c7639sQ.l0(c9126xy1H2);
                    obj5 = c9126xy1H2;
                }
                InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) obj5;
                Object objI2 = AbstractC9355yo2.i(-764247677, c7639sQ, false);
                Object obj6 = objI2;
                if (objI2 == c6536oI2) {
                    C9126xy1 c9126xy1H3 = T03.h(null, h53);
                    c7639sQ.l0(c9126xy1H3);
                    obj6 = c9126xy1H3;
                }
                InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) obj6;
                Object objI3 = AbstractC9355yo2.i(-764245701, c7639sQ, false);
                Object obj7 = objI3;
                if (objI3 == c6536oI2) {
                    C9126xy1 c9126xy1H4 = T03.h(Boolean.FALSE, h53);
                    c7639sQ.l0(c9126xy1H4);
                    obj7 = c9126xy1H4;
                }
                InterfaceC6123mk1 interfaceC6123mk6 = (InterfaceC6123mk1) obj7;
                c7639sQ.r(false);
                C8201uW1 c8201uW1 = c3834eC.e;
                if (c8201uW1 == null || (str11 = c8201uW1.b) == null) {
                    str2 = "?";
                } else {
                    if (AbstractC8011tn2.o(str11)) {
                        str11 = c8201uW1.a;
                    }
                    if (str11 == null) {
                        str2 = "?";
                    } else {
                        str2 = str11;
                    }
                }
                C8201uW1 c8201uW2 = c3834eC.d;
                if (c8201uW2 == null || (str10 = c8201uW2.b) == null) {
                    str3 = "?";
                } else {
                    if (AbstractC8011tn2.o(str10)) {
                        str10 = c8201uW2.a;
                    }
                    if (str10 == null) {
                        str3 = "?";
                    } else {
                        str3 = str10;
                    }
                }
                int iB = c3834eC.b();
                int i12 = 1 - iB;
                c7639sQ.b0(-764236734);
                Object objQ5 = c7639sQ.Q();
                Object objH = objQ5;
                if (objQ5 == c6536oI2) {
                    objH = AbstractC3708dj.h(c7639sQ);
                }
                C2628Zg2 c2628Zg2 = (C2628Zg2) objH;
                c7639sQ.r(false);
                c7639sQ.b0(-764234707);
                boolean zG = c7639sQ.g(str12);
                Object objQ6 = c7639sQ.Q();
                Object obj8 = objQ6;
                if (zG || objQ6 == c6536oI2) {
                    C8322uy1 c8322uy1D = R03.d(((List) interfaceC6123mk1F2.getValue()).size());
                    c7639sQ.l0(c8322uy1D);
                    obj8 = c8322uy1D;
                }
                c7639sQ.r(false);
                Map mapV = AbstractC6086mc3.v(c7639sQ);
                A03.e(c7639sQ, new RB(mapV, c2628Zg2, str, c3834eC, interfaceC6123mk1F2, (C8322uy1) obj8, null), Integer.valueOf(((List) interfaceC6123mk1F2.getValue()).size()));
                InterfaceC6123mk1 interfaceC6123mk1K = T03.k(c7639sQ, new VB(2, null), Long.valueOf(System.currentTimeMillis()));
                List list = c3834eC.g;
                EW1 ew1 = (EW1) AbstractC6552oM.S(list);
                C7147qa2 c7147qa2 = ((C7847tB) interfaceC6123mk1F.getValue()).f;
                long jA = c7147qa2 != null ? c7147qa2.a() : 0L;
                List list2 = (List) interfaceC6123mk1F2.getValue();
                Integer num = c3834eC.c;
                String string2 = num != null ? num.toString() : null;
                int i13 = i & 896;
                AbstractC4738ha3.d(c3834eC.a, list2, str, string2, c3834eC.h, c3834eC.a(), jA + 150, c7639sQ, i13 | 64);
                C3567dC c3567dC = c3834eC.j;
                String str13 = c3567dC != null ? str12 : null;
                int i14 = c3567dC != null ? c3567dC.a : 0;
                int i15 = i14 == 0 ? -1 : WB.a[AbstractC0094Ax.C(i14)];
                if (i15 != 1) {
                    i2 = 2;
                    enumC8377v92 = i15 != 2 ? null : EnumC8377v92.i0;
                } else {
                    i2 = 2;
                    enumC8377v92 = EnumC8377v92.h0;
                }
                AbstractC4738ha3.a(str13, enumC8377v92, jA, c7639sQ, 0);
                C8387vC c8387vC = c3834eC.f;
                int iD = c8387vC.d(i12);
                boolean z10 = c3834eC.a() && !c8387vC.b() && c8387vC.f == i12;
                c7639sQ.b0(-764182976);
                if (ew1 != null && ew1.d && ew1.b == i12) {
                    strJ = AbstractC5952m63.j(R.string.toolsui_carrom_by_maya, new Object[]{str2}, c7639sQ);
                    z3 = false;
                } else {
                    z3 = false;
                    strJ = null;
                }
                c7639sQ.r(z3);
                int i16 = i2;
                AbstractC8785wg3.a(str2, i12, iD, z10, strJ, c3834eC.k, c7639sQ, 0, 0);
                c7639sQ.b0(-764177828);
                if (c3834eC.k && c3834eC.a()) {
                    AbstractC6622oc3.c(AbstractC5952m63.j(R.string.toolsui_proom_away, new Object[]{str2}, c7639sQ), false, c7639sQ, 0, i16);
                    long j = c3834eC.l;
                    boolean z11 = j == 0 || ((Number) interfaceC6123mk1K.getValue()).longValue() >= j;
                    String strI = AbstractC5952m63.i(R.string.toolsui_proom_claim_wait, c7639sQ);
                    if (z11) {
                        AbstractC7956tb3.r(AbstractC5952m63.i(R.string.toolsui_proom_claim, c7639sQ), new TB(wu, strI, interfaceC6123mk5, 0), null, AbstractC6726p03.s(), null, false, c7639sQ, 0, 52);
                    }
                }
                c7639sQ.r(false);
                C2527Yh1 c2527Yh1 = C2527Yh1.b;
                InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
                int i17 = c7639sQ.P;
                AB1 ab1N = c7639sQ.n();
                InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                InterfaceC5228jQ.g.getClass();
                C4643hD0 c4643hD0 = C4962iQ.b;
                InterfaceC5041ii interfaceC5041ii = c7639sQ.a;
                if (!(interfaceC5041ii instanceof InterfaceC5041ii)) {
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
                Ve3.g(c7639sQ, mp, interfaceC2611Zc1E);
                MP mp2 = C4962iQ.e;
                Ve3.g(c7639sQ, mp2, ab1N);
                MP mp3 = C4962iQ.g;
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i17))) {
                    AbstractC6494o8.n(i17, c7639sQ, i17, mp3);
                }
                MP mp4 = C4962iQ.d;
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                b bVar = b.a;
                C7147qa2 c7147qa3 = ((C7847tB) interfaceC6123mk1F.getValue()).f;
                boolean z12 = c3834eC.h;
                boolean z13 = (!z12 || ((C7847tB) interfaceC6123mk1F.getValue()).a || ((C7847tB) interfaceC6123mk1F.getValue()).b || ((Boolean) interfaceC6123mk6.getValue()).booleanValue()) ? false : true;
                C9616zn c9616zn = C9616zn.j0;
                C6879pa2 c6879pa2 = ((C7847tB) interfaceC6123mk1F.getValue()).c;
                if (((C7847tB) interfaceC6123mk1F.getValue()).d != list.size()) {
                    c6879pa2 = null;
                }
                String strI2 = AbstractC5952m63.i(R.string.toolsui_carrom_board_desc, c7639sQ);
                c7639sQ.b0(579441192);
                Object objQ7 = c7639sQ.Q();
                if (objQ7 == c6536oI2) {
                    interfaceC6123mk1 = interfaceC6123mk6;
                    C7540s3 c7540s3 = new C7540s3(interfaceC6123mk1, 14);
                    c7639sQ.l0(c7540s3);
                    obj = c7540s3;
                } else {
                    interfaceC6123mk1 = interfaceC6123mk6;
                    obj = objQ7;
                }
                c7639sQ.r(false);
                boolean z14 = z13;
                InterfaceC6123mk1 interfaceC6123mk7 = interfaceC6123mk1;
                Eg3.a(c3834eC.f, iB, c7147qa3, z14, c9616zn, null, null, 0, c6879pa2, strI2, (InterfaceC0139Bi0) obj, c7639sQ, 25096, 6, 224);
                AbstractC8785wg3.b(((C7847tB) interfaceC6123mk1F.getValue()).f, bVar.a(), c7639sQ, 8);
                InterfaceC3170bi1 interfaceC3170bi1M = a.m(bVar.a(), 8);
                C6648oi c6648oi = AbstractC8255ui.g;
                C1206Lp c1206Lp = C8289uq0.a0;
                MM mmA = KM.a(c6648oi, c1206Lp, c7639sQ, 6);
                int i18 = c7639sQ.P;
                AB1 ab1N2 = c7639sQ.n();
                InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1M);
                if (!(interfaceC5041ii instanceof InterfaceC5041ii)) {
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
                Ve3.g(c7639sQ, mp2, ab1N2);
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i18))) {
                    AbstractC6494o8.n(i18, c7639sQ, i18, mp3);
                }
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
                ArrayList arrayList = new ArrayList();
                ListIterator listIterator = c2628Zg2.listIterator();
                while (true) {
                    C2042Tq0 c2042Tq0 = (C2042Tq0) listIterator;
                    if (!c2042Tq0.hasNext()) {
                        break;
                    }
                    Object next = c2042Tq0.next();
                    if (((Number) interfaceC6123mk1K.getValue()).longValue() - ((C0390Dt) next).d < 4500) {
                        arrayList.add(next);
                    }
                }
                MM mmA2 = KM.a(AbstractC8255ui.c, c1206Lp, c7639sQ, 0);
                int i19 = c7639sQ.P;
                AB1 ab1N3 = c7639sQ.n();
                InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                InterfaceC5228jQ.g.getClass();
                C4643hD0 c4643hD1 = C4962iQ.b;
                if (!(interfaceC5041ii instanceof InterfaceC5041ii)) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD1);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, C4962iQ.f, mmA2);
                Ve3.g(c7639sQ, C4962iQ.e, ab1N3);
                MP mp5 = C4962iQ.g;
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i19))) {
                    AbstractC6494o8.n(i19, c7639sQ, i19, mp5);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C3);
                c7639sQ.b0(-96915655);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj9 : arrayList) {
                    if (!((C0390Dt) obj9).c) {
                        arrayList2.add(obj9);
                    }
                }
                Iterator it = AbstractC6552oM.m0(2, arrayList2).iterator();
                while (it.hasNext()) {
                    AbstractC6086mc3.a((C0390Dt) it.next(), ((Number) interfaceC6123mk1K.getValue()).longValue(), c7639sQ, 0);
                }
                c7639sQ.r(false);
                c7639sQ.r(true);
                InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh1, 1.0f);
                MM mmA3 = KM.a(AbstractC8255ui.c, C8289uq0.c0, c7639sQ, 48);
                int i20 = c7639sQ.P;
                AB1 ab1N4 = c7639sQ.n();
                InterfaceC3170bi1 interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D);
                InterfaceC5228jQ.g.getClass();
                C4643hD0 c4643hD2 = C4962iQ.b;
                if (!(interfaceC5041ii instanceof InterfaceC5041ii)) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD2);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, C4962iQ.f, mmA3);
                Ve3.g(c7639sQ, C4962iQ.e, ab1N4);
                MP mp6 = C4962iQ.g;
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i20))) {
                    AbstractC6494o8.n(i20, c7639sQ, i20, mp6);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C4);
                c7639sQ.b0(-96910599);
                ArrayList arrayList3 = new ArrayList();
                for (Object obj10 : arrayList) {
                    if (((C0390Dt) obj10).c) {
                        arrayList3.add(obj10);
                    }
                }
                Iterator it2 = AbstractC6552oM.m0(2, arrayList3).iterator();
                while (it2.hasNext()) {
                    AbstractC6086mc3.a((C0390Dt) it2.next(), ((Number) interfaceC6123mk1K.getValue()).longValue(), c7639sQ, 0);
                }
                c7639sQ.r(false);
                c7639sQ.r(true);
                c7639sQ.r(true);
                c7639sQ.r(true);
                AbstractC8785wg3.a(AbstractC5952m63.j(R.string.toolsui_proom_you, new Object[]{str3}, c7639sQ), iB, c8387vC.d(iB), c3834eC.h, null, false, c7639sQ, 0, 48);
                c7639sQ.b0(-764123408);
                int i21 = c3834eC.q;
                String strC3 = i21 == 0 ? null : c(i21, c7639sQ);
                c7639sQ.r(false);
                if (c3834eC.a()) {
                    if (strC3 != null) {
                        c7639sQ.b0(2082184868);
                        c7639sQ.r(false);
                    } else {
                        if (((Boolean) interfaceC6123mk7.getValue()).booleanValue()) {
                            strJ2 = PU1.c(c7639sQ, -764115928, R.string.toolsui_carrom_rolling, c7639sQ, false);
                        } else if (((C7847tB) interfaceC6123mk1F.getValue()).b) {
                            strJ2 = PU1.c(c7639sQ, -764113656, R.string.toolsui_proom_thinking, c7639sQ, false);
                        } else if (((C7847tB) interfaceC6123mk1F.getValue()).a) {
                            strJ2 = PU1.c(c7639sQ, -764111416, R.string.toolsui_carrom_sending, c7639sQ, false);
                        } else if (z12) {
                            c7639sQ.b0(-764109185);
                            strJ2 = AbstractC5952m63.i(R.string.toolsui_proom_turn_mine, c7639sQ) + " · " + AbstractC5952m63.i(R.string.toolsui_carrom_how, c7639sQ);
                            c7639sQ.r(false);
                        } else {
                            c7639sQ.b0(-764105420);
                            strJ2 = AbstractC5952m63.j(R.string.toolsui_proom_turn_theirs, new Object[]{str2}, c7639sQ);
                            c7639sQ.r(false);
                        }
                        str4 = strJ2;
                    }
                    str5 = strC3;
                    Bb3.d(d.d(c2527Yh1, 1.0f), 0.0f, 0L, null, null, AbstractC8255ui.g(4), C8289uq0.b0, ZF2.m(-1424785878, c7639sQ, new UB(str4, c3834eC, iB, str2, interfaceC6123mk1F, 0)), c7639sQ, 14352390, 30);
                    c7639sQ.b0(-764084158);
                    if (str5 == null && c3834eC.a()) {
                        r0 = 0;
                        i3 = 48;
                        AbstractC6622oc3.c(str5, true, c7639sQ, 48, 0);
                    } else {
                        r0 = 0;
                        i3 = 48;
                    }
                    c7639sQ.r(r0);
                    c7639sQ.b0(-764081642);
                    if (c3834eC.i) {
                        i4 = R.string.toolsui_carrom_history_bad;
                    } else {
                        i4 = R.string.toolsui_carrom_history_bad;
                        AbstractC6622oc3.c(AbstractC5952m63.i(R.string.toolsui_carrom_history_bad, c7639sQ), true, c7639sQ, i3, r0);
                    }
                    c7639sQ.r(r0);
                    abstractC9321yg3 = ((C7847tB) interfaceC6123mk1F.getValue()).e;
                    c7639sQ.b0(-764078232);
                    if (abstractC9321yg3 == null) {
                        r1 = 0;
                        i5 = R.string.toolsui_carrom_rated;
                    } else {
                        c7639sQ.b0(1709476751);
                        if (abstractC9321yg3 instanceof C7044qB) {
                            c7639sQ.b0(-616441751);
                            i8 = ((C7044qB) abstractC9321yg3).a;
                            switch (AbstractC0094Ax.C(i8)) {
                                case 0:
                                case 2:
                                    z6 = false;
                                    i5 = R.string.toolsui_carrom_rated;
                                    strC = PU1.c(c7639sQ, -1266794260, R.string.toolsui_play_err_room_closed, c7639sQ, false);
                                    c7639sQ.r(z6);
                                    z4 = false;
                                    break;
                                case 1:
                                    z6 = false;
                                    i5 = R.string.toolsui_carrom_rated;
                                    i9 = -1266791162;
                                    i4 = R.string.toolsui_play_room_none;
                                    strC = PU1.c(c7639sQ, i9, i4, c7639sQ, z6);
                                    c7639sQ.r(z6);
                                    z4 = false;
                                    break;
                                case 3:
                                    z6 = false;
                                    i5 = R.string.toolsui_carrom_rated;
                                    strC = PU1.c(c7639sQ, -1266810038, R.string.toolsui_proom_err_not_turn, c7639sQ, false);
                                    c7639sQ.r(z6);
                                    z4 = false;
                                    break;
                                case 4:
                                    z6 = false;
                                    i5 = R.string.toolsui_carrom_rated;
                                    i10 = -1266801174;
                                    strC = PU1.c(c7639sQ, i10, R.string.toolsui_carrom_err_blocked, c7639sQ, z6);
                                    c7639sQ.r(z6);
                                    z4 = false;
                                    break;
                                case 5:
                                    z6 = false;
                                    i5 = R.string.toolsui_carrom_rated;
                                    i10 = -1266798230;
                                    strC = PU1.c(c7639sQ, i10, R.string.toolsui_carrom_err_blocked, c7639sQ, z6);
                                    c7639sQ.r(z6);
                                    z4 = false;
                                    break;
                                case 6:
                                    z6 = false;
                                    i5 = R.string.toolsui_carrom_rated;
                                    i9 = -1266804342;
                                    strC = PU1.c(c7639sQ, i9, i4, c7639sQ, z6);
                                    c7639sQ.r(z6);
                                    z4 = false;
                                    break;
                                case 7:
                                    z6 = false;
                                    i5 = R.string.toolsui_carrom_rated;
                                    strC = PU1.c(c7639sQ, -1266807196, R.string.toolsui_carrom_rated, c7639sQ, false);
                                    c7639sQ.r(z6);
                                    z4 = false;
                                    break;
                                case 8:
                                case 9:
                                    z6 = false;
                                    c7639sQ.b0(-1266787095);
                                    strC = c(i8, c7639sQ);
                                    c7639sQ.r(false);
                                    i5 = R.string.toolsui_carrom_rated;
                                    c7639sQ.r(z6);
                                    z4 = false;
                                    break;
                                default:
                                    throw AbstractC3708dj.f(-1267219913, c7639sQ, false);
                            }
                        } else {
                            i5 = R.string.toolsui_carrom_rated;
                            if (abstractC9321yg3 instanceof C7311rB) {
                                c7639sQ.b0(-615622948);
                                str6 = ((C7311rB) abstractC9321yg3).a;
                                iHashCode = str6.hashCode();
                                if (iHashCode != -346628827) {
                                    if (iHashCode != 90385053) {
                                        if (iHashCode != 247578960 && str6.equals("room_closed")) {
                                            z5 = false;
                                            strC = PU1.c(c7639sQ, -1266777620, R.string.toolsui_play_err_room_closed, c7639sQ, false);
                                        } else {
                                            c7639sQ.b0(-1266775376);
                                            strC = AbstractC5952m63.j(R.string.toolsui_proom_err_server, new Object[]{str6}, c7639sQ);
                                            z5 = false;
                                            c7639sQ.r(false);
                                        }
                                    } else if (str6.equals("not_your_turn")) {
                                        strC = PU1.c(c7639sQ, -1266783286, R.string.toolsui_proom_err_not_turn, c7639sQ, false);
                                        z5 = false;
                                    } else {
                                        c7639sQ.b0(-1266775376);
                                        strC = AbstractC5952m63.j(R.string.toolsui_proom_err_server, new Object[]{str6}, c7639sQ);
                                        z5 = false;
                                        c7639sQ.r(false);
                                    }
                                } else if (str6.equals("bad_seq")) {
                                    z5 = false;
                                    strC = PU1.c(c7639sQ, -1266780503, R.string.toolsui_proom_err_bad_seq, c7639sQ, false);
                                } else {
                                    c7639sQ.b0(-1266775376);
                                    strC = AbstractC5952m63.j(R.string.toolsui_proom_err_server, new Object[]{str6}, c7639sQ);
                                    z5 = false;
                                    c7639sQ.r(false);
                                }
                                c7639sQ.r(z5);
                                z4 = z5;
                            } else {
                                z4 = false;
                                if (abstractC9321yg3.equals(C6776pB.b)) {
                                    i6 = -1266772248;
                                    i7 = R.string.toolsui_play_err_offline;
                                } else if (abstractC9321yg3.equals(C6776pB.c)) {
                                    i6 = -1266769528;
                                    i7 = R.string.toolsui_play_err_timeout;
                                } else {
                                    if (abstractC9321yg3.equals(C6776pB.a)) {
                                        throw AbstractC3708dj.f(-1267219913, c7639sQ, false);
                                    }
                                    i6 = -1266766618;
                                    i7 = R.string.toolsui_carrom_err_bot;
                                }
                                strC = PU1.c(c7639sQ, i6, i7, c7639sQ, false);
                            }
                        }
                        c7639sQ.r(z4);
                        AbstractC6622oc3.c(strC, true, c7639sQ, i3, z4 ? 1 : 0);
                        r1 = z4;
                    }
                    c7639sQ.r(r1);
                    str7 = (String) interfaceC6123mk5.getValue();
                    c7639sQ.b0(-764076403);
                    if (str7 != null) {
                        AbstractC6622oc3.c(str7, r1, c7639sQ, r1, 2);
                    }
                    c7639sQ.r(r1);
                    c7639sQ.b0(-764073793);
                    if (c3567dC != null) {
                        i11 = c3567dC.a;
                        iC = AbstractC0094Ax.C(i11);
                        if (iC != 0) {
                            z7 = false;
                            strC2 = PU1.c(c7639sQ, 579515113, R.string.toolsui_proom_result_won, c7639sQ, false);
                        } else if (iC != 1) {
                            z7 = false;
                            c7639sQ.b0(579518003);
                            strC2 = AbstractC5952m63.j(R.string.toolsui_proom_result_lost, new Object[]{str2}, c7639sQ);
                            c7639sQ.r(false);
                        } else if (iC != 2) {
                            z7 = false;
                            strC2 = PU1.c(c7639sQ, 579521293, R.string.toolsui_proom_result_aborted, c7639sQ, false);
                        } else {
                            if (iC == 3) {
                                throw AbstractC3708dj.f(579222200, c7639sQ, false);
                            }
                            z7 = false;
                            strC2 = PU1.c(c7639sQ, 579524331, R.string.toolsui_proom_result_ended, c7639sQ, false);
                        }
                        if (str5 == null && i11 == 3) {
                            c7639sQ.b0(579529571);
                            c7639sQ.r(z7);
                            str9 = str5;
                        } else {
                            str8 = c3567dC.b;
                            if (AbstractC2894ag3.b(str8, "pocketed")) {
                                strW = PU1.c(c7639sQ, 579531279, R.string.toolsui_carrom_reason_pocketed, c7639sQ, false);
                            } else {
                                c7639sQ.b0(579533678);
                                strW = AbstractC6086mc3.w(str8, c7639sQ);
                                c7639sQ.r(false);
                            }
                            str9 = strW;
                        }
                        C6986pz0 c6986pz0S = AbstractC6726p03.s();
                        if (i11 == 1) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        AbstractC7956tb3.d(strC2, c6986pz0S, z8, null, str9, ZF2.m(1278390115, c7639sQ, new C8880x3(c3567dC, c3834eC, str2, wu, 6)), c7639sQ, 196608, 8);
                    }
                    c7639sQ.r(false);
                    AbstractC7956tb3.a(null, ZF2.m(-950758575, c7639sQ, new C7530s1(2, interfaceC6123mk1F, interfaceC6123mk7, interfaceC6123mk3, interfaceC6123mk4, c3834eC, fw1, wu)), c7639sQ, i3);
                    c7639sQ.b0(-763994006);
                    if (c3834eC.a() || !c3834eC.p) {
                        z9 = false;
                    } else {
                        z9 = false;
                        AbstractC6622oc3.c(AbstractC5952m63.i(i5, c7639sQ), false, c7639sQ, 0, 2);
                    }
                    c7639sQ.r(z9);
                    c7639sQ.b0(-763990841);
                    if (((Boolean) interfaceC6123mk3.getValue()).booleanValue()) {
                        String strJ3 = AbstractC5952m63.j(R.string.toolsui_proom_resign_confirm, new Object[]{str2}, c7639sQ);
                        c7639sQ.b0(-763986574);
                        objQ2 = c7639sQ.Q();
                        c6536oI = c6536oI2;
                        if (objQ2 == c6536oI) {
                            interfaceC6123mk2 = interfaceC6123mk3;
                            MB mb = new MB(interfaceC6123mk2, 1);
                            c7639sQ.l0(mb);
                            obj3 = mb;
                        } else {
                            interfaceC6123mk2 = interfaceC6123mk3;
                            obj3 = objQ2;
                        }
                        c7639sQ.r(false);
                        AbstractC9564zb3.b(strJ3, (InterfaceC0035Ai0) obj3, AbstractC5952m63.i(R.string.toolsui_proom_cancel, c7639sQ), null, AbstractC5952m63.i(R.string.toolsui_proom_resign_yes, c7639sQ), new OB(wu, interfaceC6123mk2, 0), true, c7639sQ, 1572912, 8);
                    } else {
                        c6536oI = c6536oI2;
                    }
                    c7639sQ.r(false);
                    if (((Boolean) interfaceC6123mk4.getValue()).booleanValue()) {
                        if (num != null) {
                            string = num.toString();
                        } else {
                            string = null;
                        }
                        List list3 = (List) interfaceC6123mk1F2.getValue();
                        c7639sQ.b0(-763972947);
                        objQ = c7639sQ.Q();
                        obj2 = objQ;
                        if (objQ == c6536oI) {
                            MB mb2 = new MB(interfaceC6123mk4, 2);
                            c7639sQ.l0(mb2);
                            obj2 = mb2;
                        }
                        c7639sQ.r(false);
                        int i22 = i << 6;
                        AbstractC6086mc3.b(fw1, c5730lH1, str, string, str2, z, z2, list3, mapV, (InterfaceC0035Ai0) obj2, c7639sQ, i13 | 956301384 | (458752 & i22) | (i22 & 3670016));
                    }
                    bo1V = c7639sQ.v();
                    if (bo1V != null) {
                        bo1V.d = new PB(fw1, c5730lH1, str, z, z2, i, 0);
                        return;
                    }
                    return;
                }
                c7639sQ.b0(2082046980);
                c7639sQ.r(false);
                str4 = null;
                str5 = strC3;
                Bb3.d(d.d(c2527Yh1, 1.0f), 0.0f, 0L, null, null, AbstractC8255ui.g(4), C8289uq0.b0, ZF2.m(-1424785878, c7639sQ, new UB(str4, c3834eC, iB, str2, interfaceC6123mk1F, 0)), c7639sQ, 14352390, 30);
                c7639sQ.b0(-764084158);
                if (str5 == null) {
                    r0 = 0;
                    i3 = 48;
                } else {
                    r0 = 0;
                    i3 = 48;
                }
                c7639sQ.r(r0);
                c7639sQ.b0(-764081642);
                if (c3834eC.i) {
                    i4 = R.string.toolsui_carrom_history_bad;
                    AbstractC6622oc3.c(AbstractC5952m63.i(R.string.toolsui_carrom_history_bad, c7639sQ), true, c7639sQ, i3, r0);
                } else {
                    i4 = R.string.toolsui_carrom_history_bad;
                }
                c7639sQ.r(r0);
                abstractC9321yg3 = ((C7847tB) interfaceC6123mk1F.getValue()).e;
                c7639sQ.b0(-764078232);
                if (abstractC9321yg3 == null) {
                    r1 = 0;
                    i5 = R.string.toolsui_carrom_rated;
                } else {
                    c7639sQ.b0(1709476751);
                    if (abstractC9321yg3 instanceof C7044qB) {
                        c7639sQ.b0(-616441751);
                        i8 = ((C7044qB) abstractC9321yg3).a;
                        switch (AbstractC0094Ax.C(i8)) {
                            case 0:
                            case 2:
                                z6 = false;
                                i5 = R.string.toolsui_carrom_rated;
                                strC = PU1.c(c7639sQ, -1266794260, R.string.toolsui_play_err_room_closed, c7639sQ, false);
                                c7639sQ.r(z6);
                                z4 = false;
                                break;
                            case 1:
                                z6 = false;
                                i5 = R.string.toolsui_carrom_rated;
                                i9 = -1266791162;
                                i4 = R.string.toolsui_play_room_none;
                                strC = PU1.c(c7639sQ, i9, i4, c7639sQ, z6);
                                c7639sQ.r(z6);
                                z4 = false;
                                break;
                            case 3:
                                z6 = false;
                                i5 = R.string.toolsui_carrom_rated;
                                strC = PU1.c(c7639sQ, -1266810038, R.string.toolsui_proom_err_not_turn, c7639sQ, false);
                                c7639sQ.r(z6);
                                z4 = false;
                                break;
                            case 4:
                                z6 = false;
                                i5 = R.string.toolsui_carrom_rated;
                                i10 = -1266801174;
                                strC = PU1.c(c7639sQ, i10, R.string.toolsui_carrom_err_blocked, c7639sQ, z6);
                                c7639sQ.r(z6);
                                z4 = false;
                                break;
                            case 5:
                                z6 = false;
                                i5 = R.string.toolsui_carrom_rated;
                                i10 = -1266798230;
                                strC = PU1.c(c7639sQ, i10, R.string.toolsui_carrom_err_blocked, c7639sQ, z6);
                                c7639sQ.r(z6);
                                z4 = false;
                                break;
                            case 6:
                                z6 = false;
                                i5 = R.string.toolsui_carrom_rated;
                                i9 = -1266804342;
                                strC = PU1.c(c7639sQ, i9, i4, c7639sQ, z6);
                                c7639sQ.r(z6);
                                z4 = false;
                                break;
                            case 7:
                                z6 = false;
                                i5 = R.string.toolsui_carrom_rated;
                                strC = PU1.c(c7639sQ, -1266807196, R.string.toolsui_carrom_rated, c7639sQ, false);
                                c7639sQ.r(z6);
                                z4 = false;
                                break;
                            case 8:
                            case 9:
                                z6 = false;
                                c7639sQ.b0(-1266787095);
                                strC = c(i8, c7639sQ);
                                c7639sQ.r(false);
                                i5 = R.string.toolsui_carrom_rated;
                                c7639sQ.r(z6);
                                z4 = false;
                                break;
                            default:
                                throw AbstractC3708dj.f(-1267219913, c7639sQ, false);
                        }
                    } else {
                        i5 = R.string.toolsui_carrom_rated;
                        if (abstractC9321yg3 instanceof C7311rB) {
                            c7639sQ.b0(-615622948);
                            str6 = ((C7311rB) abstractC9321yg3).a;
                            iHashCode = str6.hashCode();
                            if (iHashCode != -346628827) {
                                if (iHashCode != 90385053) {
                                    if (iHashCode != 247578960) {
                                        c7639sQ.b0(-1266775376);
                                        strC = AbstractC5952m63.j(R.string.toolsui_proom_err_server, new Object[]{str6}, c7639sQ);
                                        z5 = false;
                                        c7639sQ.r(false);
                                    } else {
                                        z5 = false;
                                        strC = PU1.c(c7639sQ, -1266777620, R.string.toolsui_play_err_room_closed, c7639sQ, false);
                                    }
                                } else if (str6.equals("not_your_turn")) {
                                    strC = PU1.c(c7639sQ, -1266783286, R.string.toolsui_proom_err_not_turn, c7639sQ, false);
                                    z5 = false;
                                } else {
                                    c7639sQ.b0(-1266775376);
                                    strC = AbstractC5952m63.j(R.string.toolsui_proom_err_server, new Object[]{str6}, c7639sQ);
                                    z5 = false;
                                    c7639sQ.r(false);
                                }
                            } else if (str6.equals("bad_seq")) {
                                c7639sQ.b0(-1266775376);
                                strC = AbstractC5952m63.j(R.string.toolsui_proom_err_server, new Object[]{str6}, c7639sQ);
                                z5 = false;
                                c7639sQ.r(false);
                            } else {
                                z5 = false;
                                strC = PU1.c(c7639sQ, -1266780503, R.string.toolsui_proom_err_bad_seq, c7639sQ, false);
                            }
                            c7639sQ.r(z5);
                            z4 = z5;
                        } else {
                            z4 = false;
                            if (abstractC9321yg3.equals(C6776pB.b)) {
                                i6 = -1266772248;
                                i7 = R.string.toolsui_play_err_offline;
                            } else if (abstractC9321yg3.equals(C6776pB.c)) {
                                i6 = -1266769528;
                                i7 = R.string.toolsui_play_err_timeout;
                            } else {
                                if (abstractC9321yg3.equals(C6776pB.a)) {
                                    throw AbstractC3708dj.f(-1267219913, c7639sQ, false);
                                }
                                i6 = -1266766618;
                                i7 = R.string.toolsui_carrom_err_bot;
                            }
                            strC = PU1.c(c7639sQ, i6, i7, c7639sQ, false);
                        }
                    }
                    c7639sQ.r(z4);
                    AbstractC6622oc3.c(strC, true, c7639sQ, i3, z4 ? 1 : 0);
                    r1 = z4;
                }
                c7639sQ.r(r1);
                str7 = (String) interfaceC6123mk5.getValue();
                c7639sQ.b0(-764076403);
                if (str7 != null) {
                    AbstractC6622oc3.c(str7, r1, c7639sQ, r1, 2);
                }
                c7639sQ.r(r1);
                c7639sQ.b0(-764073793);
                if (c3567dC != null) {
                    i11 = c3567dC.a;
                    iC = AbstractC0094Ax.C(i11);
                    if (iC != 0) {
                        z7 = false;
                        strC2 = PU1.c(c7639sQ, 579515113, R.string.toolsui_proom_result_won, c7639sQ, false);
                    } else if (iC != 1) {
                        z7 = false;
                        c7639sQ.b0(579518003);
                        strC2 = AbstractC5952m63.j(R.string.toolsui_proom_result_lost, new Object[]{str2}, c7639sQ);
                        c7639sQ.r(false);
                    } else if (iC != 2) {
                        z7 = false;
                        strC2 = PU1.c(c7639sQ, 579521293, R.string.toolsui_proom_result_aborted, c7639sQ, false);
                    } else {
                        if (iC == 3) {
                            throw AbstractC3708dj.f(579222200, c7639sQ, false);
                        }
                        z7 = false;
                        strC2 = PU1.c(c7639sQ, 579524331, R.string.toolsui_proom_result_ended, c7639sQ, false);
                    }
                    if (str5 == null) {
                        str8 = c3567dC.b;
                        if (AbstractC2894ag3.b(str8, "pocketed")) {
                            strW = PU1.c(c7639sQ, 579531279, R.string.toolsui_carrom_reason_pocketed, c7639sQ, false);
                        } else {
                            c7639sQ.b0(579533678);
                            strW = AbstractC6086mc3.w(str8, c7639sQ);
                            c7639sQ.r(false);
                        }
                        str9 = strW;
                    } else {
                        str8 = c3567dC.b;
                        if (AbstractC2894ag3.b(str8, "pocketed")) {
                            strW = PU1.c(c7639sQ, 579531279, R.string.toolsui_carrom_reason_pocketed, c7639sQ, false);
                        } else {
                            c7639sQ.b0(579533678);
                            strW = AbstractC6086mc3.w(str8, c7639sQ);
                            c7639sQ.r(false);
                        }
                        str9 = strW;
                    }
                    C6986pz0 c6986pz0S2 = AbstractC6726p03.s();
                    if (i11 == 1) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    AbstractC7956tb3.d(strC2, c6986pz0S2, z8, null, str9, ZF2.m(1278390115, c7639sQ, new C8880x3(c3567dC, c3834eC, str2, wu, 6)), c7639sQ, 196608, 8);
                }
                c7639sQ.r(false);
                AbstractC7956tb3.a(null, ZF2.m(-950758575, c7639sQ, new C7530s1(2, interfaceC6123mk1F, interfaceC6123mk7, interfaceC6123mk3, interfaceC6123mk4, c3834eC, fw1, wu)), c7639sQ, i3);
                c7639sQ.b0(-763994006);
                if (c3834eC.a()) {
                    z9 = false;
                } else {
                    z9 = false;
                }
                c7639sQ.r(z9);
                c7639sQ.b0(-763990841);
                if (((Boolean) interfaceC6123mk3.getValue()).booleanValue()) {
                    String strJ4 = AbstractC5952m63.j(R.string.toolsui_proom_resign_confirm, new Object[]{str2}, c7639sQ);
                    c7639sQ.b0(-763986574);
                    objQ2 = c7639sQ.Q();
                    c6536oI = c6536oI2;
                    if (objQ2 == c6536oI) {
                        interfaceC6123mk2 = interfaceC6123mk3;
                        MB mb3 = new MB(interfaceC6123mk2, 1);
                        c7639sQ.l0(mb3);
                        obj3 = mb3;
                    } else {
                        interfaceC6123mk2 = interfaceC6123mk3;
                        obj3 = objQ2;
                    }
                    c7639sQ.r(false);
                    AbstractC9564zb3.b(strJ4, (InterfaceC0035Ai0) obj3, AbstractC5952m63.i(R.string.toolsui_proom_cancel, c7639sQ), null, AbstractC5952m63.i(R.string.toolsui_proom_resign_yes, c7639sQ), new OB(wu, interfaceC6123mk2, 0), true, c7639sQ, 1572912, 8);
                } else {
                    c6536oI = c6536oI2;
                }
                c7639sQ.r(false);
                if (((Boolean) interfaceC6123mk4.getValue()).booleanValue()) {
                    if (num != null) {
                        string = num.toString();
                    } else {
                        string = null;
                    }
                    List list4 = (List) interfaceC6123mk1F2.getValue();
                    c7639sQ.b0(-763972947);
                    objQ = c7639sQ.Q();
                    obj2 = objQ;
                    if (objQ == c6536oI) {
                        MB mb4 = new MB(interfaceC6123mk4, 2);
                        c7639sQ.l0(mb4);
                        obj2 = mb4;
                    }
                    c7639sQ.r(false);
                    int i23 = i << 6;
                    AbstractC6086mc3.b(fw1, c5730lH1, str, string, str2, z, z2, list4, mapV, (InterfaceC0035Ai0) obj2, c7639sQ, i13 | 956301384 | (458752 & i23) | (i23 & 3670016));
                }
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new PB(fw1, c5730lH1, str, z, z2, i, 0);
                    return;
                }
                return;
            }
        }
        AbstractC7956tb3.p(0, c7639sQ, r6);
        c7639sQ.r(false);
        BO1 bo1V2 = c7639sQ.v();
        if (bo1V2 != null) {
            bo1V2.d = new PB(fw1, c5730lH1, str, z, z2, i, 1);
        }
    }

    public static boolean b(View view, KeyEvent keyEvent) {
        WeakReference weakReference;
        ArrayList arrayList;
        int size;
        int iIndexOfKey;
        Field field = EL2.a;
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        ArrayList arrayList2 = DL2.d;
        DL2 dl2 = (DL2) view.getTag(R.id.tag_unhandled_key_event_manager);
        if (dl2 == null) {
            dl2 = new DL2();
            dl2.a = null;
            dl2.b = null;
            dl2.c = null;
            view.setTag(R.id.tag_unhandled_key_event_manager, dl2);
        }
        WeakReference weakReference2 = dl2.c;
        if (weakReference2 != null && weakReference2.get() == keyEvent) {
            return false;
        }
        dl2.c = new WeakReference(keyEvent);
        if (dl2.b == null) {
            dl2.b = new SparseArray();
        }
        SparseArray sparseArray = dl2.b;
        if (keyEvent.getAction() != 1 || (iIndexOfKey = sparseArray.indexOfKey(keyEvent.getKeyCode())) < 0) {
            weakReference = null;
        } else {
            weakReference = (WeakReference) sparseArray.valueAt(iIndexOfKey);
            sparseArray.removeAt(iIndexOfKey);
        }
        if (weakReference == null) {
            weakReference = (WeakReference) sparseArray.get(keyEvent.getKeyCode());
        }
        if (weakReference == null) {
            return false;
        }
        View view2 = (View) weakReference.get();
        if (view2 == null || !view2.isAttachedToWindow() || (arrayList = (ArrayList) view2.getTag(R.id.tag_unhandled_key_listeners)) == null || (size = arrayList.size() - 1) < 0) {
            return true;
        }
        AbstractC9355yo2.m(arrayList.get(size));
        throw null;
    }

    public static final String c(int i, C7639sQ c7639sQ) {
        int i2;
        int i3;
        c7639sQ.b0(331070986);
        if (i == 9) {
            i2 = 318067113;
            i3 = R.string.toolsui_carrom_physics_older;
        } else {
            i2 = 318069129;
            i3 = R.string.toolsui_carrom_physics_newer;
        }
        String strC = PU1.c(c7639sQ, i2, i3, c7639sQ, false);
        c7639sQ.r(false);
        return strC;
    }

    public static String d(String str) {
        int iK;
        String string = AbstractC5868ln2.s0(str).toString();
        if (!AbstractC8011tn2.u(string, "```", false) || (iK = AbstractC5868ln2.K(string, '\n', 0, false, 6)) < 0) {
            return string;
        }
        int iO = AbstractC5868ln2.O(6, string, "```", false);
        return iO <= iK ? AbstractC5868ln2.s0(string.substring(iK + 1)).toString() : AbstractC5868ln2.s0(string.substring(iK + 1, iO)).toString();
    }

    public static String e(KU2 ku2, String str, String str2, ArrayList arrayList, List list) {
        String strC;
        String strQ;
        String string = AbstractC5868ln2.s0(str2).toString();
        if (AbstractC8011tn2.o(string)) {
            C3302cC2 c3302cC2 = C3302cC2.a;
            string = C3302cC2.c("wikiEmptyPage", new C5911ly1[0]);
            if (string == null) {
                return null;
            }
        }
        if (list.isEmpty()) {
            strC = "";
        } else {
            C3302cC2 c3302cC3 = C3302cC2.a;
            strC = C3302cC2.c("wikiFacts", new C5911ly1("lines", AbstractC6552oM.Q(list, "\n", null, null, C5779lT2.d0, 30)));
            if (strC == null) {
                return null;
            }
        }
        if (arrayList.isEmpty()) {
            C3302cC2 c3302cC4 = C3302cC2.a;
            strQ = C3302cC2.c("wikiNoEvidence", new C5911ly1[0]);
            if (strQ == null) {
                return null;
            }
        } else {
            strQ = AbstractC6552oM.Q(arrayList, "\n", null, null, C5779lT2.c0, 30);
        }
        C3302cC2 c3302cC5 = C3302cC2.a;
        String strC2 = C3302cC2.c("wikiUser", new C5911ly1("key", ku2.O), new C5911ly1("title", ku2.P), new C5911ly1("brief", ku2.Q), new C5911ly1("callName", str), new C5911ly1("current", string), new C5911ly1("facts", strC), new C5911ly1("evidence", strQ));
        if (strC2 != null) {
            return AbstractC5868ln2.s0(strC2).toString();
        }
        return null;
    }
}
