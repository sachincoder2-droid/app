package defpackage;

import android.content.Context;
import android.widget.Toast;
import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: renamed from: n03, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6190n03 {
    public static final int[] a = new int[0];
    public static final long[] b = new long[0];
    public static final Object[] c = new Object[0];

    public static final void a(C5286jd2 c5286jd2, EnumC1057Kd2 enumC1057Kd2, boolean z, C3166bh2 c3166bh2, C7840t91 c7840t91, C1562Pa0 c1562Pa0, C7840t91 c7840t92, QZ qz, C8637w8 c8637w8, C7840t91 c7840t93, C8644w91 c8644w91, C8644w91 c8644w92, TW0 tw0, C7639sQ c7639sQ, int i, int i2) {
        c7639sQ.d0(-141872376);
        int iD = c5286jd2.d();
        boolean z2 = iD == 1;
        C4506gi.a.a();
        IH.f(d.d(C2527Yh1.b, 1.0f), RW1.b(20), AbstractC6642og3.b(C4506gi.c().h, c7639sQ), null, null, ZF2.m(-115220100, c7639sQ, new C4895i91(iD, c5286jd2, z2, enumC1057Kd2, c7840t91, z, c8644w92, c8644w91, c3166bh2, c1562Pa0, qz, c7840t92, c8637w8, tw0, c7840t93)), c7639sQ, 196614, 24);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C5161j91(c5286jd2, enumC1057Kd2, z, c3166bh2, c7840t91, c1562Pa0, c7840t92, qz, c8637w8, c7840t93, c8644w91, c8644w92, tw0, i, i2);
        }
    }

    public static final void b(C5020id2 c5020id2, InterfaceC0035Ai0 interfaceC0035Ai0, C5670l4 c5670l4, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-1729987475);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(c5020id2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.i(c5670l4) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i3 = i2;
        if ((i3 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            c7639sQ.b0(182396979);
            Object objQ = c7639sQ.Q();
            if (objQ == C6300nQ.a) {
                objQ = T03.h(c5020id2.d, H53.Y);
                c7639sQ.l0(objQ);
            }
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
            c7639sQ.r(false);
            C4506gi.a.a();
            Q93.a(interfaceC0035Ai0, ZF2.m(-577937627, c7639sQ, new C1354Na0(c5670l4, interfaceC6123mk1, 2)), null, ZF2.m(1581146467, c7639sQ, new C5933m3(16, interfaceC0035Ai0)), null, ZF2.m(-554736735, c7639sQ, new C5429k91(c5020id2, 0)), ZF2.m(524805312, c7639sQ, new C7808t3(interfaceC6123mk1, 24)), null, C4506gi.c().h, 0L, 0L, 0L, 0.0f, null, c7639sQ, ((i3 >> 3) & 14) | 1772592, 0, 16020);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7259r01((Object) c5020id2, interfaceC0035Ai0, (InterfaceC0347Di0) c5670l4, i, 2);
        }
    }

    public static final void c(C5286jd2 c5286jd2, InterfaceC0035Ai0 interfaceC0035Ai0, U7 u7, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(-1774638130);
        c7639sQ.b0(-1103003602);
        Object objQ = c7639sQ.Q();
        C6536oI c6536oI = C6300nQ.a;
        H53 h53 = H53.Y;
        if (objQ == c6536oI) {
            objQ = T03.h(c5286jd2.c, h53);
            c7639sQ.l0(objQ);
        }
        InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
        Object objI = AbstractC9355yo2.i(-1103001592, c7639sQ, false);
        if (objI == c6536oI) {
            objI = T03.h(c5286jd2.d, h53);
            c7639sQ.l0(objI);
        }
        InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objI;
        c7639sQ.r(false);
        C4506gi.a.a();
        Q93.a(interfaceC0035Ai0, ZF2.m(1194155142, c7639sQ, new U7(u7, interfaceC6123mk1, interfaceC6123mk2, 8)), null, ZF2.m(1612043844, c7639sQ, new C5933m3(17, interfaceC0035Ai0)), null, RO.m, ZF2.m(91393249, c7639sQ, new C6469o3(interfaceC6123mk1, interfaceC6123mk2, 1)), null, C4506gi.c().h, 0L, 0L, 0L, 0.0f, null, c7639sQ, ((i >> 3) & 14) | 1772592, 0, 16020);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7259r01((Object) c5286jd2, interfaceC0035Ai0, (InterfaceC0347Di0) u7, i, 3);
        }
    }

    public static final void d(int i, C7639sQ c7639sQ) {
        c7639sQ.d0(856722847);
        if (i == 0 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C4506gi.a.a();
            IH.f(d.d(C2527Yh1.b, 1.0f), RW1.b(20), AbstractC6642og3.b(C4506gi.c().h, c7639sQ), null, null, RO.j, c7639sQ, 196614, 24);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7524s(i, 29);
        }
    }

    public static final void e(C5286jd2 c5286jd2, InterfaceC0035Ai0 interfaceC0035Ai0, C5670l4 c5670l4, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(-1398643270);
        c7639sQ.b0(1461087901);
        Object obj = c5286jd2.a;
        boolean zG = c7639sQ.g(obj);
        Object objQ = c7639sQ.Q();
        Object obj2 = C6300nQ.a;
        List<C5020id2> list = c5286jd2.m;
        Object obj3 = objQ;
        if (zG || objQ == obj2) {
            C3166bh2 c3166bh2 = new C3166bh2();
            for (C5020id2 c5020id2 : list) {
                c3166bh2.put(Integer.valueOf(c5020id2.b), Boolean.valueOf(c5020id2.g));
            }
            c7639sQ.l0(c3166bh2);
            obj3 = c3166bh2;
        }
        C3166bh2 c3166bh3 = (C3166bh2) obj3;
        c7639sQ.r(false);
        c7639sQ.b0(1461092826);
        boolean zG2 = c7639sQ.g(obj);
        Object objQ2 = c7639sQ.Q();
        Object obj4 = objQ2;
        if (zG2 || objQ2 == obj2) {
            C3166bh2 c3166bh4 = new C3166bh2();
            for (C5020id2 c5020id3 : list) {
                c3166bh4.put(Integer.valueOf(c5020id3.b), c5020id3.d);
            }
            c7639sQ.l0(c3166bh4);
            obj4 = c3166bh4;
        }
        C3166bh2 c3166bh5 = (C3166bh2) obj4;
        c7639sQ.r(false);
        List listK0 = AbstractC6552oM.k0(list, new C6793pF0(13));
        C4506gi.a.a();
        Q93.a(interfaceC0035Ai0, ZF2.m(1914665586, c7639sQ, new Z6(c5670l4, listK0, c3166bh3, c3166bh5, 10)), null, ZF2.m(-1969691344, c7639sQ, new C5933m3(18, interfaceC0035Ai0)), null, ZF2.m(-1559080978, c7639sQ, new C1525Or(c5286jd2, 2)), ZF2.m(793707853, c7639sQ, new U7(listK0, c3166bh3, c3166bh5, 9)), null, C4506gi.c().h, 0L, 0L, 0L, 0.0f, null, c7639sQ, ((i >> 3) & 14) | 1772592, 0, 16020);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7259r01((Object) c5286jd2, interfaceC0035Ai0, (InterfaceC0347Di0) c5670l4, i, 4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0469  */
    /* JADX WARN: Code duplicated, block: B:102:0x047c  */
    /* JADX WARN: Code duplicated, block: B:105:0x0492  */
    /* JADX WARN: Code duplicated, block: B:107:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:112:0x0580  */
    /* JADX WARN: Code duplicated, block: B:113:0x0586  */
    /* JADX WARN: Code duplicated, block: B:115:0x0594  */
    /* JADX WARN: Code duplicated, block: B:116:0x05a1  */
    /* JADX WARN: Code duplicated, block: B:121:0x05c8  */
    /* JADX WARN: Code duplicated, block: B:123:0x05dd  */
    /* JADX WARN: Code duplicated, block: B:124:0x05ea  */
    /* JADX WARN: Code duplicated, block: B:128:0x0614  */
    /* JADX WARN: Code duplicated, block: B:129:0x061a  */
    /* JADX WARN: Code duplicated, block: B:132:0x062a  */
    /* JADX WARN: Code duplicated, block: B:139:0x0643  */
    /* JADX WARN: Code duplicated, block: B:142:0x0650  */
    /* JADX WARN: Code duplicated, block: B:143:0x065d  */
    /* JADX WARN: Code duplicated, block: B:147:0x0681  */
    /* JADX WARN: Code duplicated, block: B:149:0x0686  */
    /* JADX WARN: Code duplicated, block: B:151:0x06af  */
    /* JADX WARN: Code duplicated, block: B:152:0x06bc  */
    /* JADX WARN: Code duplicated, block: B:157:0x0704  */
    /* JADX WARN: Code duplicated, block: B:163:0x072b  */
    /* JADX WARN: Code duplicated, block: B:165:0x0731  */
    /* JADX WARN: Code duplicated, block: B:166:0x0747  */
    /* JADX WARN: Code duplicated, block: B:169:0x077b  */
    /* JADX WARN: Code duplicated, block: B:170:0x0788  */
    /* JADX WARN: Code duplicated, block: B:174:0x07c9  */
    /* JADX WARN: Code duplicated, block: B:176:0x07e6  */
    /* JADX WARN: Code duplicated, block: B:180:0x0827  */
    /* JADX WARN: Code duplicated, block: B:182:0x082c  */
    /* JADX WARN: Code duplicated, block: B:185:0x083c  */
    /* JADX WARN: Code duplicated, block: B:192:0x0855  */
    /* JADX WARN: Code duplicated, block: B:195:0x0873  */
    /* JADX WARN: Code duplicated, block: B:196:0x0880  */
    /* JADX WARN: Code duplicated, block: B:201:0x08c0  */
    /* JADX WARN: Code duplicated, block: B:204:0x08d0  */
    /* JADX WARN: Code duplicated, block: B:211:0x08e9  */
    /* JADX WARN: Code duplicated, block: B:214:0x08f6  */
    /* JADX WARN: Code duplicated, block: B:215:0x0903  */
    /* JADX WARN: Code duplicated, block: B:219:0x092f  */
    /* JADX WARN: Code duplicated, block: B:221:0x093b  */
    /* JADX WARN: Code duplicated, block: B:222:0x0948  */
    /* JADX WARN: Code duplicated, block: B:228:0x096d  */
    /* JADX WARN: Code duplicated, block: B:238:0x08e2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:241:0x084e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:244:0x063c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:249:0x04b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x028e  */
    /* JADX WARN: Code duplicated, block: B:78:0x0295  */
    /* JADX WARN: Code duplicated, block: B:79:0x0299  */
    /* JADX WARN: Code duplicated, block: B:84:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:87:0x0368  */
    /* JADX WARN: Code duplicated, block: B:88:0x0375  */
    /* JADX WARN: Code duplicated, block: B:91:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:92:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:95:0x0404  */
    /* JADX WARN: Code duplicated, block: B:98:0x0418 A[LOOP:1: B:96:0x0412->B:98:0x0418, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v12, types: [sQ] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v8, types: [sQ] */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v2, types: [sQ] */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v6 */
    public static final void f(int i, C7639sQ c7639sQ) {
        InterfaceC6123mk1 interfaceC6123mk1;
        MP mp;
        MM mmA;
        int i2;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        C3166bh2 c3166bh2;
        InterfaceC6123mk1 interfaceC6123mk2;
        Context context;
        C0853Ie2 c0853Ie2;
        ?? r14;
        Object objQ;
        InterfaceC6123mk1 interfaceC6123mk3;
        InterfaceC6123mk1 interfaceC6123mk4;
        ?? r0;
        Object objQ2;
        InterfaceC6123mk1 interfaceC6123mk5;
        InterfaceC6123mk1 interfaceC6123mk6;
        InterfaceC6123mk1 interfaceC6123mk7;
        InterfaceC6123mk1 interfaceC6123mk8;
        Iterator it;
        ?? r15;
        C0853Ie2 c0853Ie3;
        Context context2;
        EnumC1057Kd2 enumC1057Kd2;
        ?? r1;
        C5286jd2 c5286jd2;
        Object objQ3;
        C6536oI c6536oI;
        InterfaceC6123mk1 interfaceC6123mk9;
        boolean z;
        C0853Ie2 c0853Ie4;
        C5911ly1 c5911ly1;
        Object objQ4;
        InterfaceC6123mk1 interfaceC6123mk10;
        C5286jd2 c5286jd3;
        Iterator it2;
        Object next;
        C5286jd2 c5286jd4;
        Object objQ5;
        InterfaceC6123mk1 interfaceC6123mk11;
        boolean z2;
        Context context3;
        C4045f00 c4045f00;
        Object objQ6;
        InterfaceC6123mk1 interfaceC6123mk12;
        C5286jd2 c5286jd5;
        C5286jd2 c5286jd6;
        Iterator it3;
        Object next2;
        C5286jd2 c5286jd7;
        Object objQ7;
        InterfaceC6123mk1 interfaceC6123mk13;
        InterfaceC6123mk1 interfaceC6123mk14;
        C5286jd2 c5286jd8;
        Iterator it4;
        Object next3;
        C5286jd2 c5286jd9;
        Object objQ8;
        InterfaceC6123mk1 interfaceC6123mk15;
        Object objQ9;
        InterfaceC6123mk1 interfaceC6123mk16;
        Object objQ10;
        String strJ;
        Object objQ11;
        InterfaceC6123mk1 interfaceC6123mk17;
        c7639sQ.d0(-400176766);
        if (i == 0 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Context context4 = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            c7639sQ.b0(-526991867);
            Object objQ12 = c7639sQ.Q();
            C6536oI c6536oI2 = C6300nQ.a;
            if (objQ12 == c6536oI2) {
                objQ12 = C0853Ie2.I.o(context4);
                c7639sQ.l0(objQ12);
            }
            C0853Ie2 c0853Ie5 = (C0853Ie2) objQ12;
            c7639sQ.r(false);
            Object objQ13 = c7639sQ.Q();
            if (objQ13 == c6536oI2) {
                objQ13 = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
            }
            WU wu = ((DQ) objQ13).O;
            InterfaceC6123mk1 interfaceC6123mk1F = I2.f(c0853Ie5.f, c7639sQ);
            InterfaceC6123mk1 interfaceC6123mk1F2 = I2.f(c0853Ie5.h, c7639sQ);
            InterfaceC6123mk1 interfaceC6123mk1F3 = I2.f(c0853Ie5.j, c7639sQ);
            InterfaceC6123mk1 interfaceC6123mk1F4 = I2.f(c0853Ie5.A, c7639sQ);
            A03.e(c7639sQ, new C6501o91(c0853Ie5, null), UG2.a);
            InterfaceC6289nN0 interfaceC6289nN0 = (InterfaceC6289nN0) c7639sQ.l(AbstractC8176uQ0.a);
            A03.e(c7639sQ, new C7037q91(interfaceC6289nN0, c0853Ie5, null), interfaceC6289nN0);
            List list = (List) interfaceC6123mk1F2.getValue();
            ArrayList<C4045f00> arrayList = new ArrayList();
            for (Object obj : list) {
                if (!((C4045f00) obj).d) {
                    arrayList.add(obj);
                }
            }
            c7639sQ.b0(-526942679);
            Object objQ14 = c7639sQ.Q();
            if (objQ14 == c6536oI2) {
                objQ14 = new C3166bh2();
                c7639sQ.l0(objQ14);
            }
            C3166bh2 c3166bh3 = (C3166bh2) objQ14;
            Object objI = AbstractC9355yo2.i(-526939570, c7639sQ, false);
            H53 h53 = H53.Y;
            if (objI == c6536oI2) {
                objI = T03.h(null, h53);
                c7639sQ.l0(objI);
            }
            InterfaceC6123mk1 interfaceC6123mk18 = (InterfaceC6123mk1) objI;
            Object objI2 = AbstractC9355yo2.i(-526937278, c7639sQ, false);
            if (objI2 == c6536oI2) {
                objI2 = T03.h(null, h53);
                c7639sQ.l0(objI2);
            }
            InterfaceC6123mk1 interfaceC6123mk19 = (InterfaceC6123mk1) objI2;
            Object objI3 = AbstractC9355yo2.i(-526934354, c7639sQ, false);
            if (objI3 == c6536oI2) {
                objI3 = T03.h(null, h53);
                c7639sQ.l0(objI3);
            }
            InterfaceC6123mk1 interfaceC6123mk20 = (InterfaceC6123mk1) objI3;
            Object objI4 = AbstractC9355yo2.i(-526931935, c7639sQ, false);
            if (objI4 == c6536oI2) {
                objI4 = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objI4);
            }
            InterfaceC6123mk1 interfaceC6123mk21 = (InterfaceC6123mk1) objI4;
            Object objI5 = AbstractC9355yo2.i(-526930079, c7639sQ, false);
            if (objI5 == c6536oI2) {
                objI5 = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objI5);
            }
            InterfaceC6123mk1 interfaceC6123mk22 = (InterfaceC6123mk1) objI5;
            Object objI6 = AbstractC9355yo2.i(-526925933, c7639sQ, false);
            if (objI6 == c6536oI2) {
                objI6 = T03.h(null, h53);
                c7639sQ.l0(objI6);
            }
            InterfaceC6123mk1 interfaceC6123mk23 = (InterfaceC6123mk1) objI6;
            Object objI7 = AbstractC9355yo2.i(-526921330, c7639sQ, false);
            if (objI7 == c6536oI2) {
                objI7 = T03.h(null, h53);
                c7639sQ.l0(objI7);
            }
            InterfaceC6123mk1 interfaceC6123mk24 = (InterfaceC6123mk1) objI7;
            Object objI8 = AbstractC9355yo2.i(-526919122, c7639sQ, false);
            if (objI8 == c6536oI2) {
                objI8 = T03.h(null, h53);
                c7639sQ.l0(objI8);
            }
            InterfaceC6123mk1 interfaceC6123mk25 = (InterfaceC6123mk1) objI8;
            Object objI9 = AbstractC9355yo2.i(-526916946, c7639sQ, false);
            if (objI9 == c6536oI2) {
                objI9 = T03.h(null, h53);
                c7639sQ.l0(objI9);
            }
            InterfaceC6123mk1 interfaceC6123mk26 = (InterfaceC6123mk1) objI9;
            Object objI10 = AbstractC9355yo2.i(-526911935, c7639sQ, false);
            if (objI10 == c6536oI2) {
                objI10 = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objI10);
            }
            InterfaceC6123mk1 interfaceC6123mk27 = (InterfaceC6123mk1) objI10;
            Object objI11 = AbstractC9355yo2.i(-526910263, c7639sQ, false);
            if (objI11 == c6536oI2) {
                objI11 = T03.h(null, h53);
                c7639sQ.l0(objI11);
            }
            InterfaceC6123mk1 interfaceC6123mk28 = (InterfaceC6123mk1) objI11;
            Object objI12 = AbstractC9355yo2.i(-526905815, c7639sQ, false);
            if (objI12 == c6536oI2) {
                objI12 = new C3166bh2();
                c7639sQ.l0(objI12);
            }
            C3166bh2 c3166bh4 = (C3166bh2) objI12;
            c7639sQ.r(false);
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            FillElement fillElement = d.c;
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            C8427vM c8427vM = new C8427vM(C4506gi.c().f);
            c4506gi.a();
            InterfaceC3170bi1 interfaceC3170bi1A = a.a(fillElement, C0675Gm0.d0(AbstractC6820pM.i(c8427vM, new C8427vM(C4506gi.c().s)), 0.0f, 0.0f, 14), null, 6);
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
            int i3 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1A);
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
            MP mp2 = C4962iQ.f;
            Ve3.g(c7639sQ, mp2, interfaceC2611Zc1E);
            MP mp3 = C4962iQ.e;
            Ve3.g(c7639sQ, mp3, ab1N2);
            MP mp4 = C4962iQ.g;
            if (c7639sQ.O) {
                interfaceC6123mk1 = interfaceC6123mk23;
            } else {
                interfaceC6123mk1 = interfaceC6123mk23;
                if (!AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                }
                mp = C4962iQ.d;
                Ve3.g(c7639sQ, mp, interfaceC3170bi1C2);
                InterfaceC3170bi1 interfaceC3170bi1M = androidx.compose.foundation.layout.a.m(AbstractC9058xh3.d(Dg3.h(fillElement), AbstractC9058xh3.c(0, c7639sQ, 0, 1)), 16);
                mmA = KM.a(AbstractC8255ui.g(14), C8289uq0.a0, c7639sQ, 6);
                i2 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1M);
                if (z3) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, mp2, mmA);
                Ve3.g(c7639sQ, mp3, ab1N);
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i2))) {
                    AbstractC6494o8.n(i2, c7639sQ, i2, mp4);
                }
                Ve3.g(c7639sQ, mp, interfaceC3170bi1C);
                String strJ2 = AbstractC5952m63.j(R.string.toolsui_home_intro, new Object[]{"admin"}, c7639sQ);
                c4506gi.a();
                c3166bh2 = c3166bh4;
                interfaceC6123mk2 = interfaceC6123mk26;
                context = context4;
                DA2.b(strJ2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
                c0853Ie2 = c0853Ie5;
                r14 = c7639sQ;
                j(((Boolean) interfaceC6123mk1F.getValue()).booleanValue(), new C7304r91(c0853Ie2, 0), r14, 0);
                r14.b0(-760532104);
                objQ = c7639sQ.Q();
                if (objQ == c6536oI2) {
                    interfaceC6123mk3 = interfaceC6123mk21;
                    objQ = new YS0(interfaceC6123mk3, 19);
                    r14.l0(objQ);
                } else {
                    interfaceC6123mk3 = interfaceC6123mk21;
                }
                r14.r(false);
                interfaceC6123mk4 = interfaceC6123mk3;
                r0 = 0;
                AbstractC6905pf3.c((InterfaceC0035Ai0) objQ, d.d(c2527Yh1, 1.0f), false, null, null, null, null, null, null, RO.a, c7639sQ, 805306422, 508);
                r14.b0(-760521983);
                objQ2 = c7639sQ.Q();
                if (objQ2 == c6536oI2) {
                    interfaceC6123mk5 = interfaceC6123mk28;
                    interfaceC6123mk6 = interfaceC6123mk22;
                    objQ2 = new C6643oh(interfaceC6123mk5, interfaceC6123mk6, 9);
                    r14.l0(objQ2);
                } else {
                    interfaceC6123mk5 = interfaceC6123mk28;
                    interfaceC6123mk6 = interfaceC6123mk22;
                }
                r14.r(false);
                interfaceC6123mk7 = interfaceC6123mk5;
                interfaceC6123mk8 = interfaceC6123mk6;
                AbstractC6905pf3.c((InterfaceC0035Ai0) objQ2, d.d(c2527Yh1, 1.0f), false, null, null, null, null, null, null, RO.b, c7639sQ, 805306422, 508);
                r14.b0(-760513848);
                if (!arrayList.isEmpty()) {
                    k(0, r14, AbstractC5952m63.i(R.string.toolsui_home_new_found, r14));
                    r0 = r0;
                    for (C4045f00 c4045f01 : arrayList) {
                        C3166bh2 c3166bh5 = c3166bh2;
                        i(c4045f01, AbstractC2894ag3.b(c3166bh5.get(c4045f01.a.a), Boolean.TRUE), new C3430ch(c3166bh5, c4045f01, (C3639dU) wu, c0853Ie2, context, interfaceC6123mk20, interfaceC6123mk7, interfaceC6123mk1), r14, 8);
                        c3166bh2 = c3166bh5;
                        r0 = 0;
                    }
                }
                r14.r(r0);
                k(r0, r14, AbstractC5952m63.i(R.string.toolsui_home_my_devices, r14));
                if (((List) interfaceC6123mk1F3.getValue()).isEmpty()) {
                    r14.b0(-2099585927);
                    d(r0, r14);
                    r14.r(r0);
                    r1 = r14;
                    c0853Ie3 = c0853Ie2;
                    context2 = context;
                } else {
                    r14.b0(-2099462640);
                    it = ((List) interfaceC6123mk1F3.getValue()).iterator();
                    r15 = r14;
                    while (it.hasNext()) {
                        C5286jd2 c5286jd10 = (C5286jd2) it.next();
                        enumC1057Kd2 = (EnumC1057Kd2) ((Map) interfaceC6123mk1F4.getValue()).get(c5286jd10.a.toLowerCase(Locale.ROOT));
                        if (enumC1057Kd2 == null) {
                            enumC1057Kd2 = EnumC1057Kd2.S;
                        }
                        boolean zBooleanValue = ((Boolean) interfaceC6123mk1F.getValue()).booleanValue();
                        C7840t91 c7840t91 = new C7840t91(c5286jd10, interfaceC6123mk18, 0);
                        C1562Pa0 c1562Pa0 = new C1562Pa0(19, c5286jd10, interfaceC6123mk19);
                        C7840t91 c7840t92 = new C7840t91(c5286jd10, interfaceC6123mk20, 1);
                        C3639dU c3639dU = (C3639dU) wu;
                        Context context5 = context;
                        QZ qz = new QZ(c5286jd10, c3166bh3, c3639dU, c0853Ie2, context5, 4);
                        C8637w8 c8637w8 = new C8637w8(c3639dU, c0853Ie2, c5286jd10, context5);
                        InterfaceC6123mk1 interfaceC6123mk29 = interfaceC6123mk2;
                        interfaceC6123mk2 = interfaceC6123mk29;
                        a(c5286jd10, enumC1057Kd2, zBooleanValue, c3166bh3, c7840t91, c1562Pa0, c7840t92, qz, c8637w8, new C7840t91(c5286jd10, interfaceC6123mk29, 2), new C8644w91(c5286jd10, interfaceC6123mk7, interfaceC6123mk24, 0), new C8644w91(c5286jd10, interfaceC6123mk7, interfaceC6123mk25, 1), new TW0((Object) c0853Ie2, (Object) c5286jd10, context5, 5), c7639sQ, 3080, 0);
                        r15 = c7639sQ;
                        it = it;
                        context = context5;
                        c0853Ie2 = c0853Ie2;
                    }
                    ?? r2 = r15;
                    c0853Ie3 = c0853Ie2;
                    context2 = context;
                    r2.r(false);
                    r1 = r2;
                }
                AbstractC4857i13.a(r1, d.f(c2527Yh1, 24));
                r1.r(true);
                r1.r(true);
                c5286jd2 = (C5286jd2) interfaceC6123mk18.getValue();
                r1.b0(-526693422);
                if (c5286jd2 == null) {
                    c6536oI = c6536oI2;
                    c0853Ie4 = c0853Ie3;
                    z = false;
                } else {
                    r1.b0(-1180397069);
                    objQ3 = c7639sQ.Q();
                    c6536oI = c6536oI2;
                    if (objQ3 == c6536oI) {
                        interfaceC6123mk9 = interfaceC6123mk18;
                        objQ3 = new YS0(interfaceC6123mk9, 20);
                        r1.l0(objQ3);
                    } else {
                        interfaceC6123mk9 = interfaceC6123mk18;
                    }
                    z = false;
                    r1.r(false);
                    c0853Ie4 = c0853Ie3;
                    c(c5286jd2, (InterfaceC0035Ai0) objQ3, new U7(c0853Ie4, c5286jd2, interfaceC6123mk9, 10), r1, 56);
                }
                r1.r(z);
                c5911ly1 = (C5911ly1) interfaceC6123mk19.getValue();
                r1.b0(-526682032);
                if (c5911ly1 != null) {
                    C5286jd2 c5286jd11 = (C5286jd2) c5911ly1.O;
                    C5020id2 c5020id2 = (C5020id2) c5911ly1.P;
                    r1.b0(-1180385196);
                    objQ4 = c7639sQ.Q();
                    if (objQ4 == c6536oI) {
                        interfaceC6123mk10 = interfaceC6123mk19;
                        objQ4 = new YS0(interfaceC6123mk10, 21);
                        r1.l0(objQ4);
                    } else {
                        interfaceC6123mk10 = interfaceC6123mk19;
                    }
                    r1.r(false);
                    b(c5020id2, (InterfaceC0035Ai0) objQ4, new C5670l4((Object) c0853Ie4, (Object) c5286jd11, (Object) c5020id2, interfaceC6123mk10, 17), r1, 48);
                }
                r1.r(false);
                c5286jd3 = (C5286jd2) interfaceC6123mk20.getValue();
                r1.b0(-526671297);
                if (c5286jd3 == null) {
                    interfaceC6123mk11 = interfaceC6123mk20;
                    context3 = context2;
                    z2 = false;
                } else {
                    it2 = ((List) interfaceC6123mk1F3.getValue()).iterator();
                    do {
                        if (it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (!AbstractC2894ag3.b(((C5286jd2) next).a, c5286jd3.a));
                    c5286jd4 = (C5286jd2) next;
                    if (c5286jd4 != null) {
                        c5286jd3 = c5286jd4;
                    }
                    r1.b0(-1180370219);
                    objQ5 = c7639sQ.Q();
                    if (objQ5 == c6536oI) {
                        interfaceC6123mk11 = interfaceC6123mk20;
                        objQ5 = new YS0(interfaceC6123mk11, 22);
                        r1.l0(objQ5);
                    } else {
                        interfaceC6123mk11 = interfaceC6123mk20;
                    }
                    z2 = false;
                    r1.r(false);
                    context3 = context2;
                    e(c5286jd3, (InterfaceC0035Ai0) objQ5, new C5670l4(context3, c0853Ie4, c5286jd3, interfaceC6123mk11), r1, 56);
                }
                r1.r(z2);
                c4045f00 = (C4045f00) interfaceC6123mk1.getValue();
                r1.b0(-526648129);
                if (c4045f00 == null) {
                    String str = c4045f00.a.b;
                    String strI = AbstractC5952m63.i(R.string.toolsui_home_has_pw_intro, r1);
                    boolean zBooleanValue2 = ((Boolean) interfaceC6123mk27.getValue()).booleanValue();
                    String str2 = (String) interfaceC6123mk7.getValue();
                    r1.b0(-1180347689);
                    objQ6 = c7639sQ.Q();
                    if (objQ6 == c6536oI) {
                        interfaceC6123mk12 = interfaceC6123mk1;
                        objQ6 = new YS0(interfaceC6123mk12, 23);
                        r1.l0(objQ6);
                    } else {
                        interfaceC6123mk12 = interfaceC6123mk1;
                    }
                    r1.r(false);
                    AbstractC1629Pr.b(str, strI, zBooleanValue2, str2, (InterfaceC0035Ai0) objQ6, new C2209Vg(c0853Ie4, c4045f00, interfaceC6123mk12, context3, interfaceC6123mk11, (C3639dU) wu, interfaceC6123mk27, interfaceC6123mk7, 3), c7639sQ, 24576);
                }
                r1.r(false);
                c5286jd5 = (C5286jd2) interfaceC6123mk24.getValue();
                r1.b0(-526631555);
                if (c5286jd5 != null) {
                    String strB = c5286jd5.b();
                    if (c5286jd5.d() != 2 && c5286jd5.k) {
                        r1.b0(-1180331253);
                        strJ = AbstractC5952m63.j(R.string.toolsui_home_reset_intro, new Object[]{"admin"}, r1);
                        r1.r(false);
                    } else if (c5286jd5.d() == 2) {
                        r1.b0(-1180325683);
                        strJ = AbstractC5952m63.j(R.string.toolsui_home_changed_intro, new Object[]{"admin"}, r1);
                        r1.r(false);
                    } else {
                        r1.b0(-1180322355);
                        strJ = AbstractC5952m63.j(R.string.toolsui_home_type_pw_intro, new Object[]{"admin"}, r1);
                        r1.r(false);
                    }
                    String str3 = strJ;
                    boolean zBooleanValue3 = ((Boolean) interfaceC6123mk27.getValue()).booleanValue();
                    String str4 = (String) interfaceC6123mk7.getValue();
                    r1.b0(-1180316935);
                    objQ11 = c7639sQ.Q();
                    if (objQ11 == c6536oI) {
                        interfaceC6123mk17 = interfaceC6123mk24;
                        objQ11 = new YS0(interfaceC6123mk17, 24);
                        r1.l0(objQ11);
                    } else {
                        interfaceC6123mk17 = interfaceC6123mk24;
                    }
                    r1.r(false);
                    AbstractC1629Pr.b(strB, str3, zBooleanValue3, str4, (InterfaceC0035Ai0) objQ11, new C2209Vg(c0853Ie4, c5286jd5, interfaceC6123mk17, context3, interfaceC6123mk11, (C3639dU) wu, interfaceC6123mk27, interfaceC6123mk7, 4), c7639sQ, 24576);
                }
                if (((Boolean) AbstractC6494o8.h(r1, false, -526601329, interfaceC6123mk8)).booleanValue()) {
                    boolean zBooleanValue4 = ((Boolean) interfaceC6123mk27.getValue()).booleanValue();
                    String str5 = (String) interfaceC6123mk7.getValue();
                    r1.b0(-526597898);
                    objQ10 = c7639sQ.Q();
                    if (objQ10 == c6536oI) {
                        objQ10 = new YS0(interfaceC6123mk8, 25);
                        r1.l0(objQ10);
                    }
                    r1.r(false);
                    AbstractC1629Pr.a(zBooleanValue4, str5, (InterfaceC0035Ai0) objQ10, new C7599sG(c0853Ie4, interfaceC6123mk8, context3, interfaceC6123mk11, (C3639dU) wu, interfaceC6123mk27, interfaceC6123mk7), c7639sQ, 384);
                }
                r1.r(false);
                c5286jd6 = (C5286jd2) interfaceC6123mk25.getValue();
                r1.b0(-526588414);
                if (c5286jd6 == null) {
                    interfaceC6123mk14 = interfaceC6123mk25;
                } else {
                    it3 = ((List) interfaceC6123mk1F3.getValue()).iterator();
                    do {
                        if (it3.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it3.next();
                    } while (!AbstractC2894ag3.b(((C5286jd2) next2).a, c5286jd6.a));
                    c5286jd7 = (C5286jd2) next2;
                    if (c5286jd7 != null) {
                        c5286jd6 = c5286jd7;
                    }
                    boolean zBooleanValue5 = ((Boolean) interfaceC6123mk27.getValue()).booleanValue();
                    String str6 = (String) interfaceC6123mk7.getValue();
                    r1.b0(-1180288270);
                    objQ7 = c7639sQ.Q();
                    if (objQ7 == c6536oI) {
                        interfaceC6123mk13 = interfaceC6123mk25;
                        objQ7 = new YS0(interfaceC6123mk13, 16);
                        r1.l0(objQ7);
                    } else {
                        interfaceC6123mk13 = interfaceC6123mk25;
                    }
                    r1.r(false);
                    interfaceC6123mk14 = interfaceC6123mk13;
                    AbstractC1629Pr.c(c5286jd6, zBooleanValue5, str6, (InterfaceC0035Ai0) objQ7, new C7599sG((C3639dU) wu, interfaceC6123mk27, interfaceC6123mk7, c0853Ie4, c5286jd6, context3, interfaceC6123mk13), c7639sQ, 3080);
                }
                r1.r(false);
                c5286jd8 = (C5286jd2) interfaceC6123mk2.getValue();
                r1.b0(-526556736);
                if (c5286jd8 != null) {
                    it4 = ((List) interfaceC6123mk1F3.getValue()).iterator();
                    do {
                        if (it4.hasNext()) {
                            next3 = null;
                            break;
                        }
                        next3 = it4.next();
                    } while (!AbstractC2894ag3.b(((C5286jd2) next3).a, c5286jd8.a));
                    c5286jd9 = (C5286jd2) next3;
                    if (c5286jd9 != null) {
                        c5286jd8 = c5286jd9;
                    }
                    r1.b0(-1180257807);
                    objQ8 = c7639sQ.Q();
                    if (objQ8 == c6536oI) {
                        interfaceC6123mk15 = interfaceC6123mk2;
                        objQ8 = new YS0(interfaceC6123mk15, 17);
                        r1.l0(objQ8);
                    } else {
                        interfaceC6123mk15 = interfaceC6123mk2;
                    }
                    r1.r(false);
                    AbstractC1629Pr.d(c5286jd8, (InterfaceC0035Ai0) objQ8, new C8637w8((Object) c5286jd8, interfaceC6123mk15, interfaceC6123mk7, interfaceC6123mk14, 25), r1, 56);
                }
                r1.r(false);
                if (((Boolean) interfaceC6123mk4.getValue()).booleanValue()) {
                    r1.b0(-526543173);
                    objQ9 = c7639sQ.Q();
                    if (objQ9 == c6536oI) {
                        interfaceC6123mk16 = interfaceC6123mk4;
                        objQ9 = new YS0(interfaceC6123mk16, 18);
                        r1.l0(objQ9);
                    } else {
                        interfaceC6123mk16 = interfaceC6123mk4;
                    }
                    r1.r(false);
                    Xe3.a((InterfaceC0035Ai0) objQ9, new C3842eE(2, interfaceC6123mk16, interfaceC6123mk11, context3), r1, 6);
                }
            }
            AbstractC6494o8.n(i3, c7639sQ, i3, mp4);
            mp = C4962iQ.d;
            Ve3.g(c7639sQ, mp, interfaceC3170bi1C2);
            InterfaceC3170bi1 interfaceC3170bi1M2 = androidx.compose.foundation.layout.a.m(AbstractC9058xh3.d(Dg3.h(fillElement), AbstractC9058xh3.c(0, c7639sQ, 0, 1)), 16);
            mmA = KM.a(AbstractC8255ui.g(14), C8289uq0.a0, c7639sQ, 6);
            i2 = c7639sQ.P;
            ab1N = c7639sQ.n();
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1M2);
            if (z3) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp2, mmA);
            Ve3.g(c7639sQ, mp3, ab1N);
            if (c7639sQ.O) {
                AbstractC6494o8.n(i2, c7639sQ, i2, mp4);
            } else {
                AbstractC6494o8.n(i2, c7639sQ, i2, mp4);
            }
            Ve3.g(c7639sQ, mp, interfaceC3170bi1C);
            String strJ3 = AbstractC5952m63.j(R.string.toolsui_home_intro, new Object[]{"admin"}, c7639sQ);
            c4506gi.a();
            c3166bh2 = c3166bh4;
            interfaceC6123mk2 = interfaceC6123mk26;
            context = context4;
            DA2.b(strJ3, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
            c0853Ie2 = c0853Ie5;
            r14 = c7639sQ;
            j(((Boolean) interfaceC6123mk1F.getValue()).booleanValue(), new C7304r91(c0853Ie2, 0), r14, 0);
            r14.b0(-760532104);
            objQ = c7639sQ.Q();
            if (objQ == c6536oI2) {
                interfaceC6123mk3 = interfaceC6123mk21;
                objQ = new YS0(interfaceC6123mk3, 19);
                r14.l0(objQ);
            } else {
                interfaceC6123mk3 = interfaceC6123mk21;
            }
            r14.r(false);
            interfaceC6123mk4 = interfaceC6123mk3;
            r0 = 0;
            AbstractC6905pf3.c((InterfaceC0035Ai0) objQ, d.d(c2527Yh1, 1.0f), false, null, null, null, null, null, null, RO.a, c7639sQ, 805306422, 508);
            r14.b0(-760521983);
            objQ2 = c7639sQ.Q();
            if (objQ2 == c6536oI2) {
                interfaceC6123mk5 = interfaceC6123mk28;
                interfaceC6123mk6 = interfaceC6123mk22;
                objQ2 = new C6643oh(interfaceC6123mk5, interfaceC6123mk6, 9);
                r14.l0(objQ2);
            } else {
                interfaceC6123mk5 = interfaceC6123mk28;
                interfaceC6123mk6 = interfaceC6123mk22;
            }
            r14.r(false);
            interfaceC6123mk7 = interfaceC6123mk5;
            interfaceC6123mk8 = interfaceC6123mk6;
            AbstractC6905pf3.c((InterfaceC0035Ai0) objQ2, d.d(c2527Yh1, 1.0f), false, null, null, null, null, null, null, RO.b, c7639sQ, 805306422, 508);
            r14.b0(-760513848);
            if (!arrayList.isEmpty()) {
                k(0, r14, AbstractC5952m63.i(R.string.toolsui_home_new_found, r14));
                r0 = r0;
                while (r1.hasNext()) {
                    C3166bh2 c3166bh6 = c3166bh2;
                    i(c4045f01, AbstractC2894ag3.b(c3166bh6.get(c4045f01.a.a), Boolean.TRUE), new C3430ch(c3166bh6, c4045f01, (C3639dU) wu, c0853Ie2, context, interfaceC6123mk20, interfaceC6123mk7, interfaceC6123mk1), r14, 8);
                    c3166bh2 = c3166bh6;
                    r0 = 0;
                }
            }
            r14.r(r0);
            k(r0, r14, AbstractC5952m63.i(R.string.toolsui_home_my_devices, r14));
            if (((List) interfaceC6123mk1F3.getValue()).isEmpty()) {
                r14.b0(-2099585927);
                d(r0, r14);
                r14.r(r0);
                r1 = r14;
                c0853Ie3 = c0853Ie2;
                context2 = context;
            } else {
                r14.b0(-2099462640);
                it = ((List) interfaceC6123mk1F3.getValue()).iterator();
                r15 = r14;
                while (it.hasNext()) {
                    C5286jd2 c5286jd12 = (C5286jd2) it.next();
                    enumC1057Kd2 = (EnumC1057Kd2) ((Map) interfaceC6123mk1F4.getValue()).get(c5286jd12.a.toLowerCase(Locale.ROOT));
                    if (enumC1057Kd2 == null) {
                        enumC1057Kd2 = EnumC1057Kd2.S;
                    }
                    boolean zBooleanValue6 = ((Boolean) interfaceC6123mk1F.getValue()).booleanValue();
                    C7840t91 c7840t93 = new C7840t91(c5286jd12, interfaceC6123mk18, 0);
                    C1562Pa0 c1562Pa1 = new C1562Pa0(19, c5286jd12, interfaceC6123mk19);
                    C7840t91 c7840t94 = new C7840t91(c5286jd12, interfaceC6123mk20, 1);
                    C3639dU c3639dU2 = (C3639dU) wu;
                    Context context6 = context;
                    QZ qz2 = new QZ(c5286jd12, c3166bh3, c3639dU2, c0853Ie2, context6, 4);
                    C8637w8 c8637w9 = new C8637w8(c3639dU2, c0853Ie2, c5286jd12, context6);
                    InterfaceC6123mk1 interfaceC6123mk210 = interfaceC6123mk2;
                    interfaceC6123mk2 = interfaceC6123mk210;
                    a(c5286jd12, enumC1057Kd2, zBooleanValue6, c3166bh3, c7840t93, c1562Pa1, c7840t94, qz2, c8637w9, new C7840t91(c5286jd12, interfaceC6123mk210, 2), new C8644w91(c5286jd12, interfaceC6123mk7, interfaceC6123mk24, 0), new C8644w91(c5286jd12, interfaceC6123mk7, interfaceC6123mk25, 1), new TW0((Object) c0853Ie2, (Object) c5286jd12, context6, 5), c7639sQ, 3080, 0);
                    r15 = c7639sQ;
                    it = it;
                    context = context6;
                    c0853Ie2 = c0853Ie2;
                }
                ?? r3 = r15;
                c0853Ie3 = c0853Ie2;
                context2 = context;
                r3.r(false);
                r1 = r3;
            }
            AbstractC4857i13.a(r1, d.f(c2527Yh1, 24));
            r1.r(true);
            r1.r(true);
            c5286jd2 = (C5286jd2) interfaceC6123mk18.getValue();
            r1.b0(-526693422);
            if (c5286jd2 == null) {
                c6536oI = c6536oI2;
                c0853Ie4 = c0853Ie3;
                z = false;
            } else {
                r1.b0(-1180397069);
                objQ3 = c7639sQ.Q();
                c6536oI = c6536oI2;
                if (objQ3 == c6536oI) {
                    interfaceC6123mk9 = interfaceC6123mk18;
                    objQ3 = new YS0(interfaceC6123mk9, 20);
                    r1.l0(objQ3);
                } else {
                    interfaceC6123mk9 = interfaceC6123mk18;
                }
                z = false;
                r1.r(false);
                c0853Ie4 = c0853Ie3;
                c(c5286jd2, (InterfaceC0035Ai0) objQ3, new U7(c0853Ie4, c5286jd2, interfaceC6123mk9, 10), r1, 56);
            }
            r1.r(z);
            c5911ly1 = (C5911ly1) interfaceC6123mk19.getValue();
            r1.b0(-526682032);
            if (c5911ly1 != null) {
                C5286jd2 c5286jd13 = (C5286jd2) c5911ly1.O;
                C5020id2 c5020id3 = (C5020id2) c5911ly1.P;
                r1.b0(-1180385196);
                objQ4 = c7639sQ.Q();
                if (objQ4 == c6536oI) {
                    interfaceC6123mk10 = interfaceC6123mk19;
                    objQ4 = new YS0(interfaceC6123mk10, 21);
                    r1.l0(objQ4);
                } else {
                    interfaceC6123mk10 = interfaceC6123mk19;
                }
                r1.r(false);
                b(c5020id3, (InterfaceC0035Ai0) objQ4, new C5670l4((Object) c0853Ie4, (Object) c5286jd13, (Object) c5020id3, interfaceC6123mk10, 17), r1, 48);
            }
            r1.r(false);
            c5286jd3 = (C5286jd2) interfaceC6123mk20.getValue();
            r1.b0(-526671297);
            if (c5286jd3 == null) {
                interfaceC6123mk11 = interfaceC6123mk20;
                context3 = context2;
                z2 = false;
            } else {
                it2 = ((List) interfaceC6123mk1F3.getValue()).iterator();
                do {
                    if (it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!AbstractC2894ag3.b(((C5286jd2) next).a, c5286jd3.a));
                c5286jd4 = (C5286jd2) next;
                if (c5286jd4 != null) {
                    c5286jd3 = c5286jd4;
                }
                r1.b0(-1180370219);
                objQ5 = c7639sQ.Q();
                if (objQ5 == c6536oI) {
                    interfaceC6123mk11 = interfaceC6123mk20;
                    objQ5 = new YS0(interfaceC6123mk11, 22);
                    r1.l0(objQ5);
                } else {
                    interfaceC6123mk11 = interfaceC6123mk20;
                }
                z2 = false;
                r1.r(false);
                context3 = context2;
                e(c5286jd3, (InterfaceC0035Ai0) objQ5, new C5670l4(context3, c0853Ie4, c5286jd3, interfaceC6123mk11), r1, 56);
            }
            r1.r(z2);
            c4045f00 = (C4045f00) interfaceC6123mk1.getValue();
            r1.b0(-526648129);
            if (c4045f00 == null) {
                String str7 = c4045f00.a.b;
                String strI2 = AbstractC5952m63.i(R.string.toolsui_home_has_pw_intro, r1);
                boolean zBooleanValue7 = ((Boolean) interfaceC6123mk27.getValue()).booleanValue();
                String str8 = (String) interfaceC6123mk7.getValue();
                r1.b0(-1180347689);
                objQ6 = c7639sQ.Q();
                if (objQ6 == c6536oI) {
                    interfaceC6123mk12 = interfaceC6123mk1;
                    objQ6 = new YS0(interfaceC6123mk12, 23);
                    r1.l0(objQ6);
                } else {
                    interfaceC6123mk12 = interfaceC6123mk1;
                }
                r1.r(false);
                AbstractC1629Pr.b(str7, strI2, zBooleanValue7, str8, (InterfaceC0035Ai0) objQ6, new C2209Vg(c0853Ie4, c4045f00, interfaceC6123mk12, context3, interfaceC6123mk11, (C3639dU) wu, interfaceC6123mk27, interfaceC6123mk7, 3), c7639sQ, 24576);
            }
            r1.r(false);
            c5286jd5 = (C5286jd2) interfaceC6123mk24.getValue();
            r1.b0(-526631555);
            if (c5286jd5 != null) {
                String strB2 = c5286jd5.b();
                if (c5286jd5.d() != 2) {
                    if (c5286jd5.d() == 2) {
                        r1.b0(-1180325683);
                        strJ = AbstractC5952m63.j(R.string.toolsui_home_changed_intro, new Object[]{"admin"}, r1);
                        r1.r(false);
                    } else {
                        r1.b0(-1180322355);
                        strJ = AbstractC5952m63.j(R.string.toolsui_home_type_pw_intro, new Object[]{"admin"}, r1);
                        r1.r(false);
                    }
                } else if (c5286jd5.d() == 2) {
                    r1.b0(-1180325683);
                    strJ = AbstractC5952m63.j(R.string.toolsui_home_changed_intro, new Object[]{"admin"}, r1);
                    r1.r(false);
                } else {
                    r1.b0(-1180322355);
                    strJ = AbstractC5952m63.j(R.string.toolsui_home_type_pw_intro, new Object[]{"admin"}, r1);
                    r1.r(false);
                }
                String str9 = strJ;
                boolean zBooleanValue8 = ((Boolean) interfaceC6123mk27.getValue()).booleanValue();
                String str10 = (String) interfaceC6123mk7.getValue();
                r1.b0(-1180316935);
                objQ11 = c7639sQ.Q();
                if (objQ11 == c6536oI) {
                    interfaceC6123mk17 = interfaceC6123mk24;
                    objQ11 = new YS0(interfaceC6123mk17, 24);
                    r1.l0(objQ11);
                } else {
                    interfaceC6123mk17 = interfaceC6123mk24;
                }
                r1.r(false);
                AbstractC1629Pr.b(strB2, str9, zBooleanValue8, str10, (InterfaceC0035Ai0) objQ11, new C2209Vg(c0853Ie4, c5286jd5, interfaceC6123mk17, context3, interfaceC6123mk11, (C3639dU) wu, interfaceC6123mk27, interfaceC6123mk7, 4), c7639sQ, 24576);
            }
            if (((Boolean) AbstractC6494o8.h(r1, false, -526601329, interfaceC6123mk8)).booleanValue()) {
                boolean zBooleanValue9 = ((Boolean) interfaceC6123mk27.getValue()).booleanValue();
                String str11 = (String) interfaceC6123mk7.getValue();
                r1.b0(-526597898);
                objQ10 = c7639sQ.Q();
                if (objQ10 == c6536oI) {
                    objQ10 = new YS0(interfaceC6123mk8, 25);
                    r1.l0(objQ10);
                }
                r1.r(false);
                AbstractC1629Pr.a(zBooleanValue9, str11, (InterfaceC0035Ai0) objQ10, new C7599sG(c0853Ie4, interfaceC6123mk8, context3, interfaceC6123mk11, (C3639dU) wu, interfaceC6123mk27, interfaceC6123mk7), c7639sQ, 384);
            }
            r1.r(false);
            c5286jd6 = (C5286jd2) interfaceC6123mk25.getValue();
            r1.b0(-526588414);
            if (c5286jd6 == null) {
                interfaceC6123mk14 = interfaceC6123mk25;
            } else {
                it3 = ((List) interfaceC6123mk1F3.getValue()).iterator();
                do {
                    if (it3.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it3.next();
                } while (!AbstractC2894ag3.b(((C5286jd2) next2).a, c5286jd6.a));
                c5286jd7 = (C5286jd2) next2;
                if (c5286jd7 != null) {
                    c5286jd6 = c5286jd7;
                }
                boolean zBooleanValue10 = ((Boolean) interfaceC6123mk27.getValue()).booleanValue();
                String str12 = (String) interfaceC6123mk7.getValue();
                r1.b0(-1180288270);
                objQ7 = c7639sQ.Q();
                if (objQ7 == c6536oI) {
                    interfaceC6123mk13 = interfaceC6123mk25;
                    objQ7 = new YS0(interfaceC6123mk13, 16);
                    r1.l0(objQ7);
                } else {
                    interfaceC6123mk13 = interfaceC6123mk25;
                }
                r1.r(false);
                interfaceC6123mk14 = interfaceC6123mk13;
                AbstractC1629Pr.c(c5286jd6, zBooleanValue10, str12, (InterfaceC0035Ai0) objQ7, new C7599sG((C3639dU) wu, interfaceC6123mk27, interfaceC6123mk7, c0853Ie4, c5286jd6, context3, interfaceC6123mk13), c7639sQ, 3080);
            }
            r1.r(false);
            c5286jd8 = (C5286jd2) interfaceC6123mk2.getValue();
            r1.b0(-526556736);
            if (c5286jd8 != null) {
                it4 = ((List) interfaceC6123mk1F3.getValue()).iterator();
                do {
                    if (it4.hasNext()) {
                        next3 = null;
                        break;
                    }
                    next3 = it4.next();
                } while (!AbstractC2894ag3.b(((C5286jd2) next3).a, c5286jd8.a));
                c5286jd9 = (C5286jd2) next3;
                if (c5286jd9 != null) {
                    c5286jd8 = c5286jd9;
                }
                r1.b0(-1180257807);
                objQ8 = c7639sQ.Q();
                if (objQ8 == c6536oI) {
                    interfaceC6123mk15 = interfaceC6123mk2;
                    objQ8 = new YS0(interfaceC6123mk15, 17);
                    r1.l0(objQ8);
                } else {
                    interfaceC6123mk15 = interfaceC6123mk2;
                }
                r1.r(false);
                AbstractC1629Pr.d(c5286jd8, (InterfaceC0035Ai0) objQ8, new C8637w8((Object) c5286jd8, interfaceC6123mk15, interfaceC6123mk7, interfaceC6123mk14, 25), r1, 56);
            }
            r1.r(false);
            if (((Boolean) interfaceC6123mk4.getValue()).booleanValue()) {
                r1.b0(-526543173);
                objQ9 = c7639sQ.Q();
                if (objQ9 == c6536oI) {
                    interfaceC6123mk16 = interfaceC6123mk4;
                    objQ9 = new YS0(interfaceC6123mk16, 18);
                    r1.l0(objQ9);
                } else {
                    interfaceC6123mk16 = interfaceC6123mk4;
                }
                r1.r(false);
                Xe3.a((InterfaceC0035Ai0) objQ9, new C3842eE(2, interfaceC6123mk16, interfaceC6123mk11, context3), r1, 6);
            }
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C6233n91(i, 0);
        }
    }

    public static final void g(InterfaceC6123mk1 interfaceC6123mk1, boolean z) {
        interfaceC6123mk1.setValue(Boolean.valueOf(z));
    }

    public static final void h(Context context, String str) {
        Toast.makeText(context, str, 0).show();
    }

    public static final void i(C4045f00 c4045f00, boolean z, C3430ch c3430ch, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(1033741695);
        C4506gi c4506gi = C4506gi.a;
        c4506gi.a();
        DA daB = AbstractC6642og3.b(C4506gi.c().h, c7639sQ);
        float f = 20;
        QW1 qw1B = RW1.b(f);
        InterfaceC3170bi1 interfaceC3170bi1D = d.d(C2527Yh1.b, 1.0f);
        c4506gi.a();
        IH.f(C4401gJ2.b(1, C8427vM.b(0.35f, C4506gi.c().k), interfaceC3170bi1D, RW1.b(f)), qw1B, daB, null, null, ZF2.m(649619699, c7639sQ, new H80(c4045f00, c3430ch, z, 2)), c7639sQ, 196608, 24);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new BR(c4045f00, z, c3430ch, i, 3);
        }
    }

    public static final void j(boolean z, C7304r91 c7304r91, C7639sQ c7639sQ, int i) {
        int i2;
        int i3 = 2;
        c7639sQ.d0(-1484708212);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(c7304r91) ? 32 : 16;
        }
        int i4 = i2;
        if ((i4 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            InterfaceC3170bi1 interfaceC3170bi1F = d.f(d.d(C2527Yh1.b, 1.0f), 50);
            QW1 qw1B = RW1.b(16);
            C2175Ux1 c2175Ux1 = AbstractC0186Bu.a;
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            long j = C4506gi.c().k;
            c4506gi.a();
            IH.c(c7304r91, interfaceC3170bi1F, !z, qw1B, AbstractC0186Bu.a(j, 0L, C8427vM.b(0.4f, C4506gi.c().k), 0L, c7639sQ, 10), null, null, null, null, ZF2.m(-440373320, c7639sQ, new C0862Ih(z, i3)), c7639sQ, ((i4 >> 3) & 14) | 805306416, 480);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new L4(z, c7304r91, i, 3);
        }
    }

    public static final void k(int i, C7639sQ c7639sQ, String str) {
        int i2;
        c7639sQ.d0(2007402685);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C4506gi.a.a();
            DA2.b(str, androidx.compose.foundation.layout.a.q(C2527Yh1.b, 0.0f, 4, 0.0f, 0.0f, 13), C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.L(), c7639sQ, (i2 & 14) | 48, 0, 65528);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7005q3(str, i, 8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:54:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:56:0x0102  */
    /* JADX WARN: Code duplicated, block: B:57:0x0106  */
    /* JADX WARN: Code duplicated, block: B:62:0x0121  */
    /* JADX WARN: Code duplicated, block: B:65:0x0137  */
    /* JADX WARN: Code duplicated, block: B:67:0x014a  */
    /* JADX WARN: Code duplicated, block: B:70:0x0156  */
    /* JADX WARN: Code duplicated, block: B:72:0x0164  */
    /* JADX WARN: Code duplicated, block: B:75:0x022d  */
    /* JADX WARN: Code duplicated, block: B:77:0x0235  */
    /* JADX WARN: Code duplicated, block: B:84:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:86:0x02d1  */
    public static final void l(C5020id2 c5020id2, boolean z, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0139Bi0 interfaceC0139Bi0, C7639sQ c7639sQ, int i) {
        int i2;
        int i3;
        MP mp;
        MM mmA;
        int i4;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        String str;
        boolean zO;
        int i5;
        String strJ;
        long j;
        String str2;
        C4506gi c4506gi;
        int i6;
        c7639sQ.d0(-1001380413);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(c5020id2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.h(z) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= c7639sQ.i(interfaceC0139Bi0) ? 2048 : 1024;
        }
        if ((i2 & 5851) == 1170 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1O = androidx.compose.foundation.layout.a.o(d.d(c2527Yh1, 1.0f), 0.0f, 4, 1);
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
            int i7 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1O);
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
            MP mp2 = C4962iQ.f;
            Ve3.g(c7639sQ, mp2, c3118bX1B);
            MP mp3 = C4962iQ.e;
            Ve3.g(c7639sQ, mp3, ab1N2);
            MP mp4 = C4962iQ.g;
            if (c7639sQ.O) {
                i3 = i2;
            } else {
                i3 = i2;
                if (!AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i7))) {
                }
                mp = C4962iQ.d;
                Ve3.g(c7639sQ, mp, interfaceC3170bi1C2);
                if (1.0f > 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
                mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
                i4 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, layoutWeightElement);
                if (z2) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, mp2, mmA);
                Ve3.g(c7639sQ, mp3, ab1N);
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                    AbstractC6494o8.n(i4, c7639sQ, i4, mp4);
                }
                Ve3.g(c7639sQ, mp, interfaceC3170bi1C);
                c7639sQ.b0(1119960383);
                str = c5020id2.d;
                zO = AbstractC8011tn2.o(str);
                i5 = c5020id2.b;
                if (zO) {
                    strJ = AbstractC5952m63.j(R.string.toolsui_home_channel_n, new Object[]{String.valueOf(i5)}, c7639sQ);
                } else {
                    strJ = str;
                }
                c7639sQ.r(false);
                if (AbstractC8011tn2.o(str)) {
                    C4506gi.a.a();
                    j = C4506gi.c().q;
                } else {
                    C4506gi.a.a();
                    j = C4506gi.c().p;
                }
                DA2.b(strJ, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f), c7639sQ, 0, 0, 65530);
                StringBuilder sbH = AbstractC6079mb1.h("ch ", i5, " • ");
                str2 = c5020id2.c;
                sbH.append(str2);
                String string = sbH.toString();
                c4506gi = C4506gi.a;
                c4506gi.a();
                DA2.b(string, null, C8427vM.b(0.7f, C4506gi.c().q), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.R(), c7639sQ, 0, 0, 65530);
                c7639sQ.r(true);
                i6 = i3 >> 6;
                AbstractC6905pf3.c(interfaceC0035Ai0, null, false, null, null, null, null, null, null, RO.i, c7639sQ, (i6 & 14) | 805306368, 510);
                c7639sQ.b0(76119758);
                if (AbstractC2894ag3.b(str2, "relay")) {
                    c7639sQ.b0(76120691);
                    if (z) {
                        c4506gi.a();
                        AbstractC3341cM1.a(d.l(androidx.compose.foundation.layout.a.q(c2527Yh1, 0.0f, 0.0f, 8, 0.0f, 11), 16), C4506gi.c().k, 2, 0L, 0, c7639sQ, 390, 24);
                    }
                    c7639sQ.r(false);
                    c4506gi.a();
                    long j2 = C4506gi.c().k;
                    c4506gi.a();
                    IH.h(AbstractC8011tn2.n(c5020id2.f, "on"), interfaceC0139Bi0, null, null, !z, AbstractC4887i73.c(j2, C8427vM.b(0.4f, C4506gi.c().k), 0L, 0L, 0L, 0L, c7639sQ, 65532), null, c7639sQ, i6 & 112, 76);
                }
                c7639sQ.r(false);
                c7639sQ.r(true);
            }
            AbstractC6494o8.n(i7, c7639sQ, i7, mp4);
            mp = C4962iQ.d;
            Ve3.g(c7639sQ, mp, interfaceC3170bi1C2);
            if (1.0f > 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement2 = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
            mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
            i4 = c7639sQ.P;
            ab1N = c7639sQ.n();
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, layoutWeightElement2);
            if (z2) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp2, mmA);
            Ve3.g(c7639sQ, mp3, ab1N);
            if (c7639sQ.O) {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp4);
            } else {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp4);
            }
            Ve3.g(c7639sQ, mp, interfaceC3170bi1C);
            c7639sQ.b0(1119960383);
            str = c5020id2.d;
            zO = AbstractC8011tn2.o(str);
            i5 = c5020id2.b;
            if (zO) {
                strJ = AbstractC5952m63.j(R.string.toolsui_home_channel_n, new Object[]{String.valueOf(i5)}, c7639sQ);
            } else {
                strJ = str;
            }
            c7639sQ.r(false);
            if (AbstractC8011tn2.o(str)) {
                C4506gi.a.a();
                j = C4506gi.c().q;
            } else {
                C4506gi.a.a();
                j = C4506gi.c().p;
            }
            DA2.b(strJ, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f), c7639sQ, 0, 0, 65530);
            StringBuilder sbH2 = AbstractC6079mb1.h("ch ", i5, " • ");
            str2 = c5020id2.c;
            sbH2.append(str2);
            String string2 = sbH2.toString();
            c4506gi = C4506gi.a;
            c4506gi.a();
            DA2.b(string2, null, C8427vM.b(0.7f, C4506gi.c().q), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.R(), c7639sQ, 0, 0, 65530);
            c7639sQ.r(true);
            i6 = i3 >> 6;
            AbstractC6905pf3.c(interfaceC0035Ai0, null, false, null, null, null, null, null, null, RO.i, c7639sQ, (i6 & 14) | 805306368, 510);
            c7639sQ.b0(76119758);
            if (AbstractC2894ag3.b(str2, "relay")) {
                c7639sQ.b0(76120691);
                if (z) {
                    c4506gi.a();
                    AbstractC3341cM1.a(d.l(androidx.compose.foundation.layout.a.q(c2527Yh1, 0.0f, 0.0f, 8, 0.0f, 11), 16), C4506gi.c().k, 2, 0L, 0, c7639sQ, 390, 24);
                }
                c7639sQ.r(false);
                c4506gi.a();
                long j3 = C4506gi.c().k;
                c4506gi.a();
                IH.h(AbstractC8011tn2.n(c5020id2.f, "on"), interfaceC0139Bi0, null, null, !z, AbstractC4887i73.c(j3, C8427vM.b(0.4f, C4506gi.c().k), 0L, 0L, 0L, 0L, c7639sQ, 65532), null, c7639sQ, i6 & 112, 76);
            }
            c7639sQ.r(false);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C9173y8(c5020id2, z, interfaceC0035Ai0, interfaceC0139Bi0, i, 7);
        }
    }

    public static final void m(Context context, InterfaceC6123mk1 interfaceC6123mk1, C7697sd2 c7697sd2) {
        boolean z = c7697sd2.b;
        C5286jd2 c5286jd2 = c7697sd2.a;
        if (!z) {
            h(context, AbstractC8765wc3.h(context, R.string.toolsui_home_ready, c5286jd2.b()));
        } else {
            h(context, AbstractC8765wc3.h(context, R.string.toolsui_home_added, c5286jd2.b()));
            interfaceC6123mk1.setValue(c5286jd2);
        }
    }

    public static final void n(C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0139Bi0 interfaceC0139Bi1) {
        interfaceC6123mk1.setValue(Boolean.TRUE);
        interfaceC6123mk2.setValue(null);
        AbstractC5030if3.f(c3639dU, null, 0, new C8912x91(interfaceC0139Bi0, interfaceC0139Bi1, interfaceC6123mk1, interfaceC6123mk2, null), 3);
    }

    public static final int o(int i, int i2, int[] iArr) {
        int i3 = i - 1;
        int i4 = 0;
        while (i4 <= i3) {
            int i5 = (i4 + i3) >>> 1;
            int i6 = iArr[i5];
            if (i6 < i2) {
                i4 = i5 + 1;
            } else {
                if (i6 <= i2) {
                    return i5;
                }
                i3 = i5 - 1;
            }
        }
        return ~i4;
    }

    public static final int p(long[] jArr, int i, long j) {
        int i2 = i - 1;
        int i3 = 0;
        while (i3 <= i2) {
            int i4 = (i3 + i2) >>> 1;
            long j2 = jArr[i4];
            if (j2 < j) {
                i3 = i4 + 1;
            } else {
                if (j2 <= j) {
                    return i4;
                }
                i2 = i4 - 1;
            }
        }
        return ~i3;
    }

    public static ArrayList q(C7739sm2 c7739sm2, C4499gg2 c4499gg2) {
        ArrayList arrayList = new ArrayList();
        int iC = AbstractC0094Ax.C(c7739sm2.f);
        int i = c7739sm2.d;
        int i2 = c7739sm2.e;
        if (iC == 1) {
            arrayList.add(EnumC5846li1.Q);
            if (i2 - i >= 30) {
                arrayList.add(EnumC5846li1.R);
            }
        } else if (iC == 2) {
            arrayList.add(EnumC5846li1.O);
            if (i - i2 >= 30) {
                arrayList.add(EnumC5846li1.P);
            }
        }
        int iC2 = AbstractC0094Ax.C(c7739sm2.g);
        if (iC2 == 1) {
            arrayList.add(EnumC5846li1.U);
        } else if (iC2 == 2) {
            arrayList.add(EnumC5846li1.T);
        }
        if (c7739sm2.i) {
            arrayList.add(EnumC5846li1.Y);
            return arrayList;
        }
        if (c7739sm2.h) {
            arrayList.add(EnumC5846li1.S);
        }
        if (i2 >= 90) {
            arrayList.add(EnumC5846li1.V);
        }
        Integer numR = r(c4499gg2.b);
        Integer numR2 = r(c7739sm2.j.b);
        int i3 = c7739sm2.a;
        if (numR2 != null && numR2.intValue() == i3 && ((numR == null || numR.intValue() != i3) && i2 > 0)) {
            arrayList.add(EnumC5846li1.W);
        }
        if (numR != null && numR.intValue() == i3 && (numR2 == null || numR2.intValue() != i3)) {
            arrayList.add(EnumC5846li1.X);
        }
        return arrayList;
    }

    public static Integer r(List list) {
        Integer num = (Integer) AbstractC6552oM.T(list);
        if (num == null) {
            return null;
        }
        int iIntValue = num.intValue();
        ZB0 zb0E = AbstractC6820pM.e(list);
        ArrayList arrayList = new ArrayList();
        YB0 it = zb0E.iterator();
        while (it.Q) {
            Object next = it.next();
            if (((Number) list.get(((Number) next).intValue())).intValue() == iIntValue) {
                arrayList.add(next);
            }
        }
        return (Integer) AbstractC6552oM.i0(arrayList);
    }

    public static C6052mV s(List list, long j, long j2) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            long j3 = ((C5784lV) obj).b;
            if (j3 > j2 && j3 <= 60000 + j) {
                arrayList.add(obj);
            }
        }
        List listL0 = AbstractC6552oM.l0(AbstractC6552oM.k0(arrayList, new BT(2)), 3);
        if (listL0.size() < 3) {
            return new C6052mV(0L, 0L, false);
        }
        long j4 = ((C5784lV) AbstractC6552oM.I(listL0)).b - ((C5784lV) AbstractC6552oM.R(listL0)).b;
        long jC = AbstractC9316yf3.c(j - ((C5784lV) AbstractC6552oM.I(listL0)).b, 0L);
        if (listL0.isEmpty()) {
            z = j4 > 600000 && jC <= 300000;
        } else {
            Iterator it = listL0.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (!((C5784lV) it.next()).a) {
                    }
                } else if (j4 > 600000) {
                }
            }
        }
        return new C6052mV(j4, jC, z);
    }
}
