package defpackage;

import android.content.Context;
import android.widget.Toast;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: Tb2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1984Tb2 {
    public static final C2175Ux1 a;

    static {
        float f = 14;
        float f2 = 8;
        a = new C2175Ux1(f, f2, f, f2);
    }

    public static final void a(C3671db2 c3671db2, C7955tb2 c7955tb2, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0035Ai0 interfaceC0035Ai1, C7639sQ c7639sQ, int i) {
        InterfaceC6123mk1 interfaceC6123mk1;
        InterfaceC6123mk1 interfaceC6123mk2;
        c7639sQ.d0(42720681);
        Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
        Object objQ = c7639sQ.Q();
        C6536oI c6536oI = C6300nQ.a;
        if (objQ == c6536oI) {
            objQ = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
        }
        WU wu = ((DQ) objQ).O;
        c7639sQ.b0(964168770);
        Object objQ2 = c7639sQ.Q();
        H53 h53 = H53.Y;
        if (objQ2 == c6536oI) {
            objQ2 = T03.h(null, h53);
            c7639sQ.l0(objQ2);
        }
        InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objQ2;
        Object objI = AbstractC9355yo2.i(964171158, c7639sQ, false);
        if (objI == c6536oI) {
            objI = T03.h(C2292Wa2.a, h53);
            c7639sQ.l0(objI);
        }
        InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) objI;
        Object objI2 = AbstractC9355yo2.i(964174186, c7639sQ, false);
        if (objI2 == c6536oI) {
            objI2 = R03.d(0);
            c7639sQ.l0(objI2);
        }
        C8322uy1 c8322uy1 = (C8322uy1) objI2;
        Object objI3 = AbstractC9355yo2.i(964176011, c7639sQ, false);
        if (objI3 == c6536oI) {
            objI3 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objI3);
        }
        InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) objI3;
        Object objI4 = AbstractC9355yo2.i(964177922, c7639sQ, false);
        if (objI4 == c6536oI) {
            objI4 = T03.h(null, h53);
            c7639sQ.l0(objI4);
        }
        InterfaceC6123mk1 interfaceC6123mk6 = (InterfaceC6123mk1) objI4;
        Object objI5 = AbstractC9355yo2.i(964180395, c7639sQ, false);
        if (objI5 == c6536oI) {
            objI5 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objI5);
        }
        InterfaceC6123mk1 interfaceC6123mk7 = (InterfaceC6123mk1) objI5;
        c7639sQ.r(false);
        A03.f((C1980Ta2) interfaceC6123mk3.getValue(), Integer.valueOf(c8322uy1.h()), new C0321Db2(context, c7955tb2, c3671db2, interfaceC6123mk4, interfaceC6123mk3, null), c7639sQ);
        C3639dU c3639dU = (C3639dU) wu;
        Q93.a(interfaceC0035Ai0, ZF2.m(426544113, c7639sQ, new C5933m3(22, interfaceC0035Ai0)), null, ZF2.m(-521507853, c7639sQ, new C7808t3(interfaceC6123mk3, 27)), null, ZF2.m(-1469559819, c7639sQ, new C7808t3(interfaceC6123mk3, 28)), ZF2.m(-1943585802, c7639sQ, new HV0(c3671db2, interfaceC6123mk4, c8322uy1, interfaceC6123mk3, context, c3639dU, interfaceC6123mk5, c7955tb2, interfaceC6123mk6)), null, 0L, 0L, 0L, 0L, 0.0f, null, c7639sQ, ((i >> 6) & 14) | 1772592, 0, 16276);
        C1980Ta2 c1980Ta2 = (C1980Ta2) interfaceC6123mk6.getValue();
        if (c1980Ta2 != null) {
            c7639sQ.b0(1367012174);
            Object objQ3 = c7639sQ.Q();
            if (objQ3 == c6536oI) {
                interfaceC6123mk1 = interfaceC6123mk6;
                interfaceC6123mk2 = interfaceC6123mk7;
                objQ3 = new C6643oh(interfaceC6123mk2, interfaceC6123mk1, 15);
                c7639sQ.l0(objQ3);
            } else {
                interfaceC6123mk1 = interfaceC6123mk6;
                interfaceC6123mk2 = interfaceC6123mk7;
            }
            c7639sQ.r(false);
            Q93.a((InterfaceC0035Ai0) objQ3, ZF2.m(-12404046, c7639sQ, new C9244yP0(c3639dU, interfaceC6123mk2, context, c7955tb2, c3671db2, c1980Ta2, interfaceC0035Ai1, interfaceC6123mk1, interfaceC6123mk3, c8322uy1, 2)), null, ZF2.m(-260372240, c7639sQ, new C6469o3(interfaceC6123mk1, interfaceC6123mk2, 2)), null, AbstractC8171uP.z, ZF2.m(1515159117, c7639sQ, new C9009xX1(c1980Ta2, 3)), null, 0L, 0L, 0L, 0L, 0.0f, null, c7639sQ, 1772598, 0, 16276);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new T8((Object) c3671db2, (Object) c7955tb2, interfaceC0035Ai0, (InterfaceC0347Di0) interfaceC0035Ai1, i, 17);
        }
    }

    public static final void b(boolean z, JN jn, C7639sQ c7639sQ, int i, int i2) {
        int i3;
        boolean z2;
        c7639sQ.d0(1772717603);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 14) == 0) {
            i3 = (c7639sQ.h(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= c7639sQ.i(jn) ? 32 : 16;
        }
        if ((i3 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
            z2 = z;
        } else {
            z2 = i4 != 0 ? false : z;
            C4506gi.a.a();
            IH.f(d.d(C2527Yh1.b, 1.0f), RW1.b(16), AbstractC6642og3.b(C4506gi.c().h, c7639sQ), null, null, ZF2.m(1199924887, c7639sQ, new C7689sc(z2, jn, 5)), c7639sQ, 196614, 24);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C5333jo(z2, jn, i, i2, 4);
        }
    }

    public static final void c(C4206fb2 c4206fb2, boolean z, TW0 tw0, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(-1300728965);
        b(false, ZF2.m(-1435463501, c7639sQ, new C0694Gr(c4206fb2.a, c4206fb2, tw0, z, interfaceC0035Ai0)), c7639sQ, 48, 1);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C9173y8(c4206fb2, z, tw0, interfaceC0035Ai0, i, 11);
        }
    }

    public static final void d(C3671db2 c3671db2, C0633Gb2 c0633Gb2, C0633Gb2 c0633Gb3, C7038q92 c7038q92, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0035Ai0 interfaceC0035Ai1, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-1514912153);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(c3671db2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(c0633Gb2) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.i(c0633Gb3) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= c7639sQ.i(c7038q92) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? 16384 : 8192;
        }
        if ((458752 & i) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai1) ? 131072 : 65536;
        }
        if ((i2 & 374491) == 74898 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            b(true, ZF2.m(-76812753, c7639sQ, new C7599sG(c3671db2, (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b), c0633Gb2, interfaceC0035Ai0, c0633Gb3, c7038q92, interfaceC0035Ai1)), c7639sQ, 54, 0);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C5665l3(c3671db2, c0633Gb2, c0633Gb3, c7038q92, interfaceC0035Ai0, interfaceC0035Ai1, i, 13);
        }
    }

    /* JADX WARN: Code duplicated, block: B:111:0x05e0  */
    /* JADX WARN: Code duplicated, block: B:116:0x05f7  */
    /* JADX WARN: Code duplicated, block: B:118:0x0647  */
    /* JADX WARN: Code duplicated, block: B:121:0x065f A[LOOP:3: B:119:0x0659->B:121:0x065f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:125:0x0697  */
    /* JADX WARN: Code duplicated, block: B:126:0x069c  */
    /* JADX WARN: Code duplicated, block: B:128:0x06b0  */
    /* JADX WARN: Code duplicated, block: B:131:0x06b5  */
    /* JADX WARN: Code duplicated, block: B:134:0x06bd  */
    /* JADX WARN: Code duplicated, block: B:136:0x06ca  */
    /* JADX WARN: Code duplicated, block: B:140:0x06ea  */
    /* JADX WARN: Code duplicated, block: B:142:0x06ee  */
    /* JADX WARN: Code duplicated, block: B:144:0x06f4  */
    /* JADX WARN: Code duplicated, block: B:145:0x06f7  */
    /* JADX WARN: Code duplicated, block: B:147:0x06ff  */
    /* JADX WARN: Code duplicated, block: B:148:0x0702  */
    /* JADX WARN: Code duplicated, block: B:151:0x0709  */
    /* JADX WARN: Code duplicated, block: B:153:0x0711  */
    /* JADX WARN: Code duplicated, block: B:156:0x0716  */
    /* JADX WARN: Code duplicated, block: B:163:0x072c  */
    /* JADX WARN: Code duplicated, block: B:164:0x072f  */
    /* JADX WARN: Code duplicated, block: B:166:0x0733  */
    /* JADX WARN: Code duplicated, block: B:167:0x0736  */
    /* JADX WARN: Code duplicated, block: B:169:0x073a  */
    /* JADX WARN: Code duplicated, block: B:172:0x0742  */
    /* JADX WARN: Code duplicated, block: B:181:0x0762 A[EDGE_INSN: B:181:0x0762->B:182:0x0763 BREAK  A[LOOP:1: B:176:0x074d->B:215:?]] */
    /* JADX WARN: Code duplicated, block: B:184:0x076f  */
    /* JADX WARN: Code duplicated, block: B:188:0x07f3  */
    /* JADX WARN: Code duplicated, block: B:189:0x07f9  */
    /* JADX WARN: Code duplicated, block: B:191:0x0805  */
    /* JADX WARN: Code duplicated, block: B:192:0x0812  */
    /* JADX WARN: Code duplicated, block: B:197:0x0892  */
    /* JADX WARN: Code duplicated, block: B:199:0x089e  */
    /* JADX WARN: Code duplicated, block: B:202:0x08b5  */
    /* JADX WARN: Code duplicated, block: B:206:0x08d8  */
    /* JADX WARN: Code duplicated, block: B:208:0x05ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:211:0x05da A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:216:0x0720 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:224:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r12v93 */
    /* JADX WARN: Type inference failed for: r12v96 */
    /* JADX WARN: Type inference failed for: r15v21 */
    /* JADX WARN: Type inference failed for: r15v22 */
    /* JADX WARN: Type inference failed for: r15v36 */
    /* JADX WARN: Type inference failed for: r15v41 */
    /* JADX WARN: Type inference failed for: r5v19, types: [boolean] */
    /* JADX WARN: Type inference failed for: r62v0, types: [sQ] */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v29, types: [sQ] */
    /* JADX WARN: Type inference failed for: r6v30 */
    public static final void e(List list, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
        Object obj;
        ?? r12;
        Context context;
        C8322uy1 c8322uy1;
        InterfaceC6123mk1 interfaceC6123mk1;
        InterfaceC6123mk1 interfaceC6123mk2;
        InterfaceC6123mk1 interfaceC6123mk3;
        C6536oI c6536oI;
        float f;
        boolean z;
        int i2;
        Object obj2;
        boolean z2;
        boolean z3;
        Object obj3;
        ?? r15;
        C2527Yh1 c2527Yh1;
        ?? r5;
        Context context2;
        boolean z4;
        InterfaceC6123mk1 interfaceC6123mk4;
        float f2;
        int i3;
        float f3;
        ArrayList arrayList;
        boolean z5;
        Iterator it;
        InterfaceC6123mk1 interfaceC6123mk5;
        C3064bK c3064bK;
        boolean zG;
        Object objQ;
        String str;
        C6536oI c6536oI2;
        String strG;
        Object obj4;
        String strG2;
        int i4;
        String str2;
        char cCharAt;
        String str3;
        InterfaceC5276jb2 interfaceC5276jb2;
        C4206fb2 c4206fb2;
        List list2;
        Object objQ2;
        Object obj5;
        boolean z6;
        C3671db2 c3671db2;
        Object objQ3;
        InterfaceC6123mk1 interfaceC6123mk6;
        Object obj6;
        int i5;
        ?? r6;
        C6536oI c6536oI3;
        boolean z7;
        C3671db2 c3671db3;
        BO1 bo1V;
        Object objQ4;
        Object obj7;
        Object objI;
        Object obj8;
        c7639sQ.d0(-1975797043);
        Context context3 = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
        Object objQ5 = c7639sQ.Q();
        C6536oI c6536oI4 = C6300nQ.a;
        Object objJ = objQ5;
        if (objQ5 == c6536oI4) {
            objJ = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
        }
        WU wu = ((DQ) objJ).O;
        c7639sQ.b0(-837188120);
        Object objQ6 = c7639sQ.Q();
        Object obj9 = objQ6;
        if (objQ6 == c6536oI4) {
            C7955tb2 c7955tb2 = new C7955tb2(context3);
            c7639sQ.l0(c7955tb2);
            obj9 = c7955tb2;
        }
        C7955tb2 c7955tb3 = (C7955tb2) obj9;
        Object objI2 = AbstractC9355yo2.i(-837186390, c7639sQ, false);
        Object obj10 = objI2;
        if (objI2 == c6536oI4) {
            C4410gM c4410gM = new C4410gM(context3);
            c7639sQ.l0(c4410gM);
            obj10 = c4410gM;
        }
        C4410gM c4410gM2 = (C4410gM) obj10;
        Object objI3 = AbstractC9355yo2.i(-837184660, c7639sQ, false);
        C4474gb2 c4474gb2 = C4474gb2.a;
        H53 h53 = H53.Y;
        Object obj11 = objI3;
        if (objI3 == c6536oI4) {
            C9126xy1 c9126xy1H = T03.h(c4474gb2, h53);
            c7639sQ.l0(c9126xy1H);
            obj11 = c9126xy1H;
        }
        InterfaceC6123mk1 interfaceC6123mk7 = (InterfaceC6123mk1) obj11;
        Object objI4 = AbstractC9355yo2.i(-837181880, c7639sQ, false);
        Object obj12 = objI4;
        if (objI4 == c6536oI4) {
            C8322uy1 c8322uy1D = R03.d(0);
            c7639sQ.l0(c8322uy1D);
            obj12 = c8322uy1D;
        }
        C8322uy1 c8322uy2 = (C8322uy1) obj12;
        Object objI5 = AbstractC9355yo2.i(-837180087, c7639sQ, false);
        Object obj13 = objI5;
        if (objI5 == c6536oI4) {
            C9126xy1 c9126xy1H2 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(c9126xy1H2);
            obj13 = c9126xy1H2;
        }
        InterfaceC6123mk1 interfaceC6123mk8 = (InterfaceC6123mk1) obj13;
        c7639sQ.r(false);
        InterfaceC6123mk1 interfaceC6123mk1B = T03.b(C0217Cb2.b, c7639sQ);
        c7639sQ.b0(-837176746);
        Object objQ7 = c7639sQ.Q();
        Object obj14 = objQ7;
        if (objQ7 == c6536oI4) {
            C9126xy1 c9126xy1H3 = T03.h(null, h53);
            c7639sQ.l0(c9126xy1H3);
            obj14 = c9126xy1H3;
        }
        InterfaceC6123mk1 interfaceC6123mk9 = (InterfaceC6123mk1) obj14;
        Object objI6 = AbstractC9355yo2.i(-837174502, c7639sQ, false);
        Object obj15 = objI6;
        if (objI6 == c6536oI4) {
            C9126xy1 c9126xy1H4 = T03.h(null, h53);
            c7639sQ.l0(c9126xy1H4);
            obj15 = c9126xy1H4;
        }
        InterfaceC6123mk1 interfaceC6123mk10 = (InterfaceC6123mk1) obj15;
        Object objI7 = AbstractC9355yo2.i(-837172215, c7639sQ, false);
        Object obj16 = objI7;
        if (objI7 == c6536oI4) {
            C9126xy1 c9126xy1H5 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(c9126xy1H5);
            obj16 = c9126xy1H5;
        }
        InterfaceC6123mk1 interfaceC6123mk11 = (InterfaceC6123mk1) obj16;
        Object objI8 = AbstractC9355yo2.i(-837170406, c7639sQ, false);
        Object obj17 = objI8;
        if (objI8 == c6536oI4) {
            C9126xy1 c9126xy1H6 = T03.h(null, h53);
            c7639sQ.l0(c9126xy1H6);
            obj17 = c9126xy1H6;
        }
        InterfaceC6123mk1 interfaceC6123mk12 = (InterfaceC6123mk1) obj17;
        c7639sQ.r(false);
        String strI = AbstractC5952m63.i(R.string.toolsui_sites_no_browser, c7639sQ);
        String strI2 = AbstractC5952m63.i(R.string.toolsui_sites_link_copied, c7639sQ);
        H53 h54 = h53;
        A03.e(c7639sQ, new C0945Jb2(c7955tb3, interfaceC6123mk8, interfaceC6123mk7, null), Integer.valueOf(c8322uy2.h()));
        InterfaceC9027xb2 interfaceC9027xb2 = (InterfaceC9027xb2) interfaceC6123mk1B.getValue();
        c7639sQ.b0(-837146378);
        boolean zG2 = c7639sQ.g(interfaceC6123mk1B) | ((((i & 112) ^ 48) > 32 && c7639sQ.g(interfaceC0035Ai0)) || (i & 48) == 32);
        Object objQ8 = c7639sQ.Q();
        if (zG2 || objQ8 == c6536oI4) {
            C1049Kb2 c1049Kb2 = new C1049Kb2(interfaceC0035Ai0, interfaceC6123mk1B, c8322uy2, null);
            c7639sQ.l0(c1049Kb2);
            obj = c1049Kb2;
        } else {
            obj = objQ8;
        }
        c7639sQ.r(false);
        A03.e(c7639sQ, (InterfaceC0555Fi0) obj, interfaceC9027xb2);
        InterfaceC6289nN0 interfaceC6289nN0 = (InterfaceC6289nN0) c7639sQ.l(AbstractC8176uQ0.a);
        A03.a(interfaceC6289nN0, new C4585h1(interfaceC6289nN0, c8322uy2, 3), c7639sQ);
        String strJ = AbstractC5952m63.j(R.string.toolsui_sites_intro, new Object[]{"getmaya.cloud"}, c7639sQ);
        C4506gi c4506gi = C4506gi.a;
        c4506gi.a();
        DA2.b(strJ, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
        C2527Yh1 c2527Yh2 = C2527Yh1.b;
        InterfaceC9027xb2 interfaceC9027xb3 = (InterfaceC9027xb2) AbstractC6494o8.i(c2527Yh2, 14, c7639sQ, interfaceC6123mk1B);
        if (interfaceC9027xb3 instanceof C8759wb2) {
            c7639sQ.b0(-180958196);
            b(false, ZF2.m(-778944131, c7639sQ, new C9009xX1((C8759wb2) interfaceC9027xb3, 4)), c7639sQ, 48, 1);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh2, 12));
            c7639sQ.r(false);
            r12 = 0;
        } else if (interfaceC9027xb3 instanceof C8223ub2) {
            c7639sQ.b0(-180390834);
            JN jnM = ZF2.m(-822023578, c7639sQ, new QZ((C8223ub2) interfaceC9027xb3, context3, strI, strI2, interfaceC6123mk7, 7));
            r12 = 0;
            b(false, jnM, c7639sQ, 48, 1);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh2, 12));
            c7639sQ.r(false);
        } else {
            r12 = 0;
            r12 = 0;
            if (AbstractC2894ag3.b(interfaceC9027xb3, C8491vb2.a)) {
                c7639sQ.b0(-837044117);
                c7639sQ.r(false);
            } else {
                c7639sQ.b0(-178554053);
                c7639sQ.r(false);
            }
        }
        InterfaceC5276jb2 interfaceC5276jb3 = (InterfaceC5276jb2) interfaceC6123mk7.getValue();
        if (!AbstractC2894ag3.b(interfaceC5276jb3, c4474gb2)) {
            if (AbstractC2894ag3.b(interfaceC5276jb3, C4742hb2.a)) {
                c7639sQ.b0(-837034285);
                b(r12, AbstractC8171uP.f, c7639sQ, 48, 1);
                c7639sQ.r(r12);
            } else {
                if (interfaceC5276jb3 instanceof C3938eb2) {
                    c7639sQ.b0(-837021170);
                    b(r12, ZF2.m(-1399644164, c7639sQ, new C1256Mb2((C3938eb2) interfaceC5276jb3, c8322uy2, interfaceC6123mk8, r12)), c7639sQ, 48, 1);
                    c7639sQ.r(r12);
                } else {
                    int i6 = 1;
                    if (interfaceC5276jb3 instanceof C5010ib2) {
                        c7639sQ.b0(-837005368);
                        b(false, ZF2.m(2085835675, c7639sQ, new C1256Mb2((C5010ib2) interfaceC5276jb3, c8322uy2, interfaceC6123mk8, i6)), c7639sQ, 48, 1);
                        c7639sQ.r(false);
                    } else {
                        if (interfaceC5276jb3 instanceof C4206fb2) {
                            c7639sQ.b0(-176836808);
                            C4206fb2 c4206fb3 = (C4206fb2) interfaceC5276jb3;
                            boolean zBooleanValue = ((Boolean) interfaceC6123mk8.getValue()).booleanValue();
                            TW0 tw0 = new TW0(context3, (C4206fb2) interfaceC5276jb3, strI, 28);
                            c7639sQ.b0(-836985549);
                            Object objQ9 = c7639sQ.Q();
                            if (objQ9 == c6536oI4) {
                                C1360Nb2 c1360Nb2 = new C1360Nb2(1, c8322uy2);
                                c7639sQ.l0(c1360Nb2);
                                obj2 = c1360Nb2;
                            } else {
                                obj2 = objQ9;
                            }
                            c7639sQ.r(false);
                            context = context3;
                            String str4 = strI;
                            String str5 = strI2;
                            c8322uy1 = c8322uy2;
                            c(c4206fb3, zBooleanValue, tw0, (InterfaceC0035Ai0) obj2, c7639sQ, 3080);
                            String strD = PU1.d(c2527Yh2, 16, c7639sQ, R.string.toolsui_sites_online_now, c7639sQ);
                            c4506gi.a();
                            interfaceC6123mk3 = interfaceC6123mk10;
                            c6536oI = c6536oI4;
                            interfaceC6123mk1 = interfaceC6123mk9;
                            interfaceC6123mk2 = interfaceC6123mk12;
                            DA2.b(strD, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.L(), c7639sQ, 0, 0, 65530);
                            float f4 = 8;
                            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh2, f4));
                            List list3 = c4206fb3.c;
                            if (list3 == null) {
                                c7639sQ.b0(-836975245);
                                b(false, ZF2.m(-216489294, c7639sQ, new C3599dK(1, interfaceC6123mk8, c8322uy1)), c7639sQ, 48, 1);
                                c7639sQ.r(false);
                                f = 18.0f;
                            } else {
                                int i7 = 1;
                                if (list3.isEmpty()) {
                                    c7639sQ.b0(-836960559);
                                    String strC = AbstractC2894ag3.b(c4206fb3.a.a, "active") ? PU1.c(c7639sQ, -836959334, R.string.toolsui_sites_nothing_pick, c7639sQ, false) : PU1.c(c7639sQ, -836956875, R.string.toolsui_sites_nothing, c7639sQ, false);
                                    c4506gi.a();
                                    DA2.b(strC, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
                                    c7639sQ.r(false);
                                    f = 18.0f;
                                } else {
                                    float f5 = 18.0f;
                                    c7639sQ.b0(-175668976);
                                    Iterator it2 = list3.iterator();
                                    while (it2.hasNext()) {
                                        C3671db2 c3671db4 = (C3671db2) it2.next();
                                        Context context4 = context;
                                        String str6 = str4;
                                        C0633Gb2 c0633Gb2 = new C0633Gb2(context4, c3671db4, str6, 0);
                                        C2527Yh1 c2527Yh3 = c2527Yh2;
                                        String str7 = str5;
                                        C0633Gb2 c0633Gb3 = new C0633Gb2(context4, c3671db4, str7, i7);
                                        Iterator it3 = it2;
                                        C7038q92 c7038q92 = new C7038q92(3, context4, c3671db4);
                                        c7639sQ.b0(-646056326);
                                        boolean zG3 = c7639sQ.g(c3671db4);
                                        Object objQ10 = c7639sQ.Q();
                                        if (zG3 || objQ10 == c6536oI) {
                                            z3 = false;
                                            C0737Hb2 c0737Hb2 = new C0737Hb2(c3671db4, interfaceC6123mk2, 0);
                                            c7639sQ.l0(c0737Hb2);
                                            obj3 = c0737Hb2;
                                        } else {
                                            z3 = false;
                                            obj3 = objQ10;
                                        }
                                        InterfaceC0035Ai0 interfaceC0035Ai1 = (InterfaceC0035Ai0) obj3;
                                        c7639sQ.r(z3);
                                        c7639sQ.b0(-646054437);
                                        boolean zG4 = c7639sQ.g(c3671db4);
                                        InterfaceC6123mk1 interfaceC6123mk13 = interfaceC6123mk2;
                                        Object objQ11 = c7639sQ.Q();
                                        if (zG4 || objQ11 == c6536oI) {
                                            objQ11 = new C0737Hb2(c3671db4, interfaceC6123mk3, 1);
                                            c7639sQ.l0(objQ11);
                                        }
                                        c7639sQ.r(false);
                                        context = context4;
                                        d(c3671db4, c0633Gb2, c0633Gb3, c7038q92, interfaceC0035Ai1, (InterfaceC0035Ai0) objQ11, c7639sQ, 0);
                                        AbstractC4857i13.a(c7639sQ, d.f(c2527Yh3, f4));
                                        str4 = str6;
                                        c2527Yh2 = c2527Yh3;
                                        interfaceC6123mk3 = interfaceC6123mk3;
                                        f5 = 18.0f;
                                        str5 = str7;
                                        it2 = it3;
                                        c8322uy1 = c8322uy1;
                                        interfaceC6123mk2 = interfaceC6123mk13;
                                        c6536oI = c6536oI;
                                        h54 = h54;
                                        i7 = 1;
                                    }
                                    interfaceC6123mk2 = interfaceC6123mk2;
                                    f = f5;
                                    c6536oI = c6536oI;
                                    interfaceC6123mk3 = interfaceC6123mk3;
                                    c8322uy1 = c8322uy1;
                                    c2527Yh2 = c2527Yh2;
                                    h54 = h54;
                                    z2 = false;
                                    c7639sQ.r(false);
                                }
                                c7639sQ.r(z2);
                                z = z2;
                            }
                            z2 = false;
                            c7639sQ.r(z2);
                            z = z2;
                        } else {
                            context = context3;
                            c8322uy1 = c8322uy2;
                            c2527Yh2 = c2527Yh2;
                            interfaceC6123mk1 = interfaceC6123mk9;
                            interfaceC6123mk2 = interfaceC6123mk12;
                            interfaceC6123mk3 = interfaceC6123mk10;
                            h54 = h54;
                            c6536oI = c6536oI4;
                            f = 18.0f;
                            z = false;
                            c7639sQ.b0(-175075109);
                            c7639sQ.r(false);
                        }
                        i2 = 16;
                        r15 = z;
                    }
                }
                context = context3;
                interfaceC6123mk1B = interfaceC6123mk1B;
                c8322uy1 = c8322uy2;
                c2527Yh2 = c2527Yh2;
                interfaceC6123mk1 = interfaceC6123mk9;
                interfaceC6123mk2 = interfaceC6123mk12;
                interfaceC6123mk3 = interfaceC6123mk10;
                h54 = h54;
                c6536oI = c6536oI4;
                i2 = 16;
                f = 18.0f;
                r15 = 0;
            }
            String strD2 = PU1.d(c2527Yh2, i2, c7639sQ, R.string.toolsui_sites_put_online, c7639sQ);
            C4506gi.a.a();
            c2527Yh1 = c2527Yh2;
            r5 = r15;
            context2 = context;
            z4 = true;
            interfaceC6123mk4 = interfaceC6123mk3;
            f2 = f;
            DA2.b(strD2, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.L(), c7639sQ, 0, 0, 65530);
            i3 = 8;
            f3 = 8;
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f3));
            arrayList = new ArrayList();
            for (Object obj18 : list) {
                if (((C3064bK) obj18).c()) {
                    arrayList.add(obj18);
                }
            }
            if (arrayList.isEmpty()) {
                c7639sQ.b0(-174785414);
                String strI3 = AbstractC5952m63.i(R.string.toolsui_sites_no_web, c7639sQ);
                C4506gi.a.a();
                DA2.b(strI3, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, f2, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
                c7639sQ.r(r5);
                interfaceC6123mk5 = interfaceC6123mk1;
            } else {
                c7639sQ.b0(-174587045);
                z5 = ((InterfaceC9027xb2) interfaceC6123mk1B.getValue()) instanceof C8759wb2;
                it = arrayList.iterator();
                while (it.hasNext()) {
                    InterfaceC6123mk1 interfaceC6123mk14 = interfaceC6123mk1;
                    b(r5, ZF2.m(-919233154, c7639sQ, new C2034To0(z5, (C3064bK) it.next(), interfaceC6123mk14)), c7639sQ, 48, 1);
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f3));
                    interfaceC6123mk1 = interfaceC6123mk14;
                }
                interfaceC6123mk5 = interfaceC6123mk1;
                c7639sQ.r(r5);
            }
            c3064bK = (C3064bK) AbstractC6494o8.i(c2527Yh1, 12, c7639sQ, interfaceC6123mk5);
            c7639sQ.b0(-836870809);
            if (c3064bK == null) {
                z6 = r5 == true ? 1 : 0;
                c6536oI2 = c6536oI;
            } else {
                c7639sQ.b0(-645990622);
                zG = c7639sQ.g(c3064bK.a);
                objQ = c7639sQ.Q();
                str = c3064bK.j;
                if (zG) {
                    c6536oI2 = c6536oI;
                } else {
                    c6536oI2 = c6536oI;
                    obj4 = objQ;
                    if (objQ == c6536oI2) {
                    }
                    InterfaceC6123mk1 interfaceC6123mk15 = (InterfaceC6123mk1) obj4;
                    c7639sQ.r(r5);
                    LQ1 lq1 = C5544kb2.a;
                    strG2 = AbstractC6888pc1.g((String) interfaceC6123mk15.getValue());
                    if (strG2.length() == 0) {
                        str3 = "Use English letters and numbers, like riya-portfolio.";
                    } else if (strG2.length() < 3) {
                        str3 = "At least 3 characters.";
                    } else {
                        if (strG2.length() > 30) {
                            i4 = r5 == true ? 1 : 0;
                            while (true) {
                                if (i4 < strG2.length()) {
                                    str2 = "It needs at least one letter.";
                                    break;
                                }
                                cCharAt = strG2.charAt(i4);
                                if (('0' <= cCharAt || cCharAt >= ':') && cCharAt != '-') {
                                    str2 = null;
                                    break;
                                }
                                i4++;
                            }
                        } else {
                            str3 = "At most 30 characters.";
                        }
                        interfaceC5276jb2 = (InterfaceC5276jb2) interfaceC6123mk7.getValue();
                        if (interfaceC5276jb2 instanceof C4206fb2) {
                            c4206fb2 = (C4206fb2) interfaceC5276jb2;
                        } else {
                            c4206fb2 = null;
                        }
                        if (c4206fb2 != null) {
                            list2 = c4206fb2.c;
                        } else {
                            list2 = null;
                        }
                        if (list2 == null) {
                            list2 = Q50.O;
                        }
                        if (strG2.equals(str) && !list2.isEmpty()) {
                            Iterator it4 = list2.iterator();
                            do {
                                if (!it4.hasNext()) {
                                    z4 = r5 == true ? 1 : 0;
                                    break;
                                }
                            } while (!AbstractC2894ag3.b(((C3671db2) it4.next()).a, strG2));
                        } else {
                            z4 = r5 == true ? 1 : 0;
                            break;
                        }
                        c7639sQ.b0(-645977317);
                        objQ2 = c7639sQ.Q();
                        obj5 = objQ2;
                        if (objQ2 == c6536oI2) {
                            C9176y82 c9176y82 = new C9176y82(interfaceC6123mk5, i3);
                            c7639sQ.l0(c9176y82);
                            obj5 = c9176y82;
                        }
                        c7639sQ.r(r5);
                        InterfaceC6123mk1 interfaceC6123mk16 = interfaceC6123mk5;
                        Q93.a((InterfaceC0035Ai0) obj5, ZF2.m(-416406780, c7639sQ, new QZ(str2, context2, c3064bK, strG2, interfaceC6123mk16, 6)), null, ZF2.m(-2141015102, c7639sQ, new C7808t3(interfaceC6123mk16, 29)), null, ZF2.m(429343872, c7639sQ, new C6540oJ(c3064bK, 2)), ZF2.m(-432960289, c7639sQ, new C0590Fr(interfaceC6123mk15, str2, strG2, z4)), null, 0L, 0L, 0L, 0L, 0.0f, null, c7639sQ, 1772598, 0, 16276);
                        z6 = false;
                    }
                    str2 = str3;
                    interfaceC5276jb2 = (InterfaceC5276jb2) interfaceC6123mk7.getValue();
                    if (interfaceC5276jb2 instanceof C4206fb2) {
                        c4206fb2 = (C4206fb2) interfaceC5276jb2;
                    } else {
                        c4206fb2 = null;
                    }
                    if (c4206fb2 != null) {
                        list2 = c4206fb2.c;
                    } else {
                        list2 = null;
                    }
                    if (list2 == null) {
                        list2 = Q50.O;
                    }
                    if (strG2.equals(str)) {
                        z4 = r5 == true ? 1 : 0;
                        break;
                    } else {
                        z4 = r5 == true ? 1 : 0;
                        break;
                    }
                    c7639sQ.b0(-645977317);
                    objQ2 = c7639sQ.Q();
                    obj5 = objQ2;
                    if (objQ2 == c6536oI2) {
                        C9176y82 c9176y83 = new C9176y82(interfaceC6123mk5, i3);
                        c7639sQ.l0(c9176y83);
                        obj5 = c9176y83;
                    }
                    c7639sQ.r(r5);
                    InterfaceC6123mk1 interfaceC6123mk17 = interfaceC6123mk5;
                    Q93.a((InterfaceC0035Ai0) obj5, ZF2.m(-416406780, c7639sQ, new QZ(str2, context2, c3064bK, strG2, interfaceC6123mk17, 6)), null, ZF2.m(-2141015102, c7639sQ, new C7808t3(interfaceC6123mk17, 29)), null, ZF2.m(429343872, c7639sQ, new C6540oJ(c3064bK, 2)), ZF2.m(-432960289, c7639sQ, new C0590Fr(interfaceC6123mk15, str2, strG2, z4)), null, 0L, 0L, 0L, 0L, 0.0f, null, c7639sQ, 1772598, 0, 16276);
                    z6 = false;
                }
                if (AbstractC8011tn2.o(str)) {
                    LQ1 lq2 = C5544kb2.a;
                    Set set = AbstractC6888pc1.a;
                    strG = AbstractC6888pc1.g(c3064bK.b);
                } else {
                    strG = str;
                }
                C9126xy1 c9126xy1H7 = T03.h(strG, h54);
                c7639sQ.l0(c9126xy1H7);
                obj4 = c9126xy1H7;
                InterfaceC6123mk1 interfaceC6123mk18 = (InterfaceC6123mk1) obj4;
                c7639sQ.r(r5);
                LQ1 lq3 = C5544kb2.a;
                strG2 = AbstractC6888pc1.g((String) interfaceC6123mk18.getValue());
                if (strG2.length() == 0) {
                    str3 = "Use English letters and numbers, like riya-portfolio.";
                } else if (strG2.length() < 3) {
                    str3 = "At least 3 characters.";
                } else {
                    if (strG2.length() > 30) {
                        i4 = r5 == true ? 1 : 0;
                        while (true) {
                            if (i4 < strG2.length()) {
                                str2 = "It needs at least one letter.";
                                break;
                            }
                            cCharAt = strG2.charAt(i4);
                            if ('0' <= cCharAt) {
                                str2 = null;
                                break;
                            } else {
                                str2 = null;
                                break;
                            }
                            i4++;
                        }
                    } else {
                        str3 = "At most 30 characters.";
                    }
                    interfaceC5276jb2 = (InterfaceC5276jb2) interfaceC6123mk7.getValue();
                    if (interfaceC5276jb2 instanceof C4206fb2) {
                        c4206fb2 = (C4206fb2) interfaceC5276jb2;
                    } else {
                        c4206fb2 = null;
                    }
                    if (c4206fb2 != null) {
                        list2 = c4206fb2.c;
                    } else {
                        list2 = null;
                    }
                    if (list2 == null) {
                        list2 = Q50.O;
                    }
                    if (strG2.equals(str)) {
                        z4 = r5 == true ? 1 : 0;
                        break;
                    } else {
                        z4 = r5 == true ? 1 : 0;
                        break;
                    }
                    c7639sQ.b0(-645977317);
                    objQ2 = c7639sQ.Q();
                    obj5 = objQ2;
                    if (objQ2 == c6536oI2) {
                        C9176y82 c9176y84 = new C9176y82(interfaceC6123mk5, i3);
                        c7639sQ.l0(c9176y84);
                        obj5 = c9176y84;
                    }
                    c7639sQ.r(r5);
                    InterfaceC6123mk1 interfaceC6123mk19 = interfaceC6123mk5;
                    Q93.a((InterfaceC0035Ai0) obj5, ZF2.m(-416406780, c7639sQ, new QZ(str2, context2, c3064bK, strG2, interfaceC6123mk19, 6)), null, ZF2.m(-2141015102, c7639sQ, new C7808t3(interfaceC6123mk19, 29)), null, ZF2.m(429343872, c7639sQ, new C6540oJ(c3064bK, 2)), ZF2.m(-432960289, c7639sQ, new C0590Fr(interfaceC6123mk18, str2, strG2, z4)), null, 0L, 0L, 0L, 0L, 0.0f, null, c7639sQ, 1772598, 0, 16276);
                    z6 = false;
                }
                str2 = str3;
                interfaceC5276jb2 = (InterfaceC5276jb2) interfaceC6123mk7.getValue();
                if (interfaceC5276jb2 instanceof C4206fb2) {
                    c4206fb2 = (C4206fb2) interfaceC5276jb2;
                } else {
                    c4206fb2 = null;
                }
                if (c4206fb2 != null) {
                    list2 = c4206fb2.c;
                } else {
                    list2 = null;
                }
                if (list2 == null) {
                    list2 = Q50.O;
                }
                if (strG2.equals(str)) {
                    z4 = r5 == true ? 1 : 0;
                    break;
                } else {
                    z4 = r5 == true ? 1 : 0;
                    break;
                }
                c7639sQ.b0(-645977317);
                objQ2 = c7639sQ.Q();
                obj5 = objQ2;
                if (objQ2 == c6536oI2) {
                    C9176y82 c9176y85 = new C9176y82(interfaceC6123mk5, i3);
                    c7639sQ.l0(c9176y85);
                    obj5 = c9176y85;
                }
                c7639sQ.r(r5);
                InterfaceC6123mk1 interfaceC6123mk110 = interfaceC6123mk5;
                Q93.a((InterfaceC0035Ai0) obj5, ZF2.m(-416406780, c7639sQ, new QZ(str2, context2, c3064bK, strG2, interfaceC6123mk110, 6)), null, ZF2.m(-2141015102, c7639sQ, new C7808t3(interfaceC6123mk110, 29)), null, ZF2.m(429343872, c7639sQ, new C6540oJ(c3064bK, 2)), ZF2.m(-432960289, c7639sQ, new C0590Fr(interfaceC6123mk18, str2, strG2, z4)), null, 0L, 0L, 0L, 0L, 0.0f, null, c7639sQ, 1772598, 0, 16276);
                z6 = false;
            }
            c7639sQ.r(z6);
            c3671db2 = (C3671db2) interfaceC6123mk4.getValue();
            c7639sQ.b0(-836780278);
            if (c3671db2 == null) {
                c6536oI3 = c6536oI2;
                r6 = c7639sQ;
                z7 = false;
                i5 = 3;
            } else {
                c7639sQ.b0(-645898294);
                objQ3 = c7639sQ.Q();
                if (objQ3 == c6536oI2) {
                    interfaceC6123mk6 = interfaceC6123mk11;
                    C6643oh c6643oh = new C6643oh(interfaceC6123mk6, interfaceC6123mk4, 16);
                    c7639sQ.l0(c6643oh);
                    obj6 = c6643oh;
                } else {
                    interfaceC6123mk6 = interfaceC6123mk11;
                    obj6 = objQ3;
                }
                c7639sQ.r(false);
                i5 = 3;
                r6 = c7639sQ;
                c6536oI3 = c6536oI2;
                Q93.a((InterfaceC0035Ai0) obj6, ZF2.m(-97474362, c7639sQ, new HV0((C3639dU) wu, interfaceC6123mk6, context2, c7955tb3, c4410gM2, c3671db2, interfaceC0035Ai0, interfaceC6123mk4, c8322uy1)), null, ZF2.m(247353800, c7639sQ, new C6469o3(interfaceC6123mk4, interfaceC6123mk6, 3)), null, AbstractC8171uP.n, ZF2.m(764596043, c7639sQ, new GA1(5, c3671db2, context2)), null, 0L, 0L, 0L, 0L, 0.0f, null, c7639sQ, 1772598, 0, 16276);
                z7 = false;
            }
            r6.r(z7);
            c3671db3 = (C3671db2) interfaceC6123mk2.getValue();
            if (c3671db3 != null) {
                r6.b0(-645836390);
                objQ4 = c7639sQ.Q();
                obj7 = objQ4;
                if (objQ4 == c6536oI3) {
                    C9176y82 c9176y86 = new C9176y82(interfaceC6123mk2, 11);
                    r6.l0(c9176y86);
                    obj7 = c9176y86;
                }
                InterfaceC0035Ai0 interfaceC0035Ai2 = (InterfaceC0035Ai0) obj7;
                objI = AbstractC9355yo2.i(-645832174, r6, z7);
                obj8 = objI;
                if (objI == c6536oI3) {
                    C8250uh c8250uh = new C8250uh(28, c8322uy1);
                    r6.l0(c8250uh);
                    obj8 = c8250uh;
                }
                r6.r(z7);
                a(c3671db3, c7955tb3, interfaceC0035Ai2, (InterfaceC0035Ai0) obj8, c7639sQ, 3520);
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C0603Fu0(list, interfaceC0035Ai0, i, i5);
            }
        }
        c7639sQ.b0(-837040325);
        b(r12, AbstractC8171uP.e, c7639sQ, 48, 1);
        c7639sQ.r(r12);
        context = context3;
        interfaceC6123mk1B = interfaceC6123mk1B;
        c8322uy1 = c8322uy2;
        r15 = r12;
        interfaceC6123mk1 = interfaceC6123mk9;
        interfaceC6123mk2 = interfaceC6123mk12;
        interfaceC6123mk3 = interfaceC6123mk10;
        h54 = h54;
        c6536oI = c6536oI4;
        i2 = 16;
        f = 18.0f;
        c2527Yh2 = c2527Yh2;
        String strD3 = PU1.d(c2527Yh2, i2, c7639sQ, R.string.toolsui_sites_put_online, c7639sQ);
        C4506gi.a.a();
        c2527Yh1 = c2527Yh2;
        r5 = r15;
        context2 = context;
        z4 = true;
        interfaceC6123mk4 = interfaceC6123mk3;
        f2 = f;
        DA2.b(strD3, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.L(), c7639sQ, 0, 0, 65530);
        i3 = 8;
        f3 = 8;
        AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f3));
        arrayList = new ArrayList();
        while (r12.hasNext()) {
            if (((C3064bK) obj18).c()) {
                arrayList.add(obj18);
            }
        }
        if (arrayList.isEmpty()) {
            c7639sQ.b0(-174785414);
            String strI4 = AbstractC5952m63.i(R.string.toolsui_sites_no_web, c7639sQ);
            C4506gi.a.a();
            DA2.b(strI4, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, f2, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
            c7639sQ.r(r5);
            interfaceC6123mk5 = interfaceC6123mk1;
        } else {
            c7639sQ.b0(-174587045);
            z5 = ((InterfaceC9027xb2) interfaceC6123mk1B.getValue()) instanceof C8759wb2;
            it = arrayList.iterator();
            while (it.hasNext()) {
                InterfaceC6123mk1 interfaceC6123mk111 = interfaceC6123mk1;
                b(r5, ZF2.m(-919233154, c7639sQ, new C2034To0(z5, (C3064bK) it.next(), interfaceC6123mk111)), c7639sQ, 48, 1);
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f3));
                interfaceC6123mk1 = interfaceC6123mk111;
            }
            interfaceC6123mk5 = interfaceC6123mk1;
            c7639sQ.r(r5);
        }
        c3064bK = (C3064bK) AbstractC6494o8.i(c2527Yh1, 12, c7639sQ, interfaceC6123mk5);
        c7639sQ.b0(-836870809);
        if (c3064bK == null) {
            z6 = r5 == true ? 1 : 0;
            c6536oI2 = c6536oI;
        } else {
            c7639sQ.b0(-645990622);
            zG = c7639sQ.g(c3064bK.a);
            objQ = c7639sQ.Q();
            str = c3064bK.j;
            if (zG) {
                c6536oI2 = c6536oI;
                obj4 = objQ;
                if (objQ == c6536oI2) {
                }
                InterfaceC6123mk1 interfaceC6123mk112 = (InterfaceC6123mk1) obj4;
                c7639sQ.r(r5);
                LQ1 lq4 = C5544kb2.a;
                strG2 = AbstractC6888pc1.g((String) interfaceC6123mk112.getValue());
                if (strG2.length() == 0) {
                    str3 = "Use English letters and numbers, like riya-portfolio.";
                } else if (strG2.length() < 3) {
                    str3 = "At least 3 characters.";
                } else {
                    if (strG2.length() > 30) {
                        i4 = r5 == true ? 1 : 0;
                        while (true) {
                            if (i4 < strG2.length()) {
                                str2 = "It needs at least one letter.";
                                break;
                            }
                            cCharAt = strG2.charAt(i4);
                            if ('0' <= cCharAt) {
                                str2 = null;
                                break;
                            } else {
                                str2 = null;
                                break;
                            }
                            i4++;
                        }
                    } else {
                        str3 = "At most 30 characters.";
                    }
                    interfaceC5276jb2 = (InterfaceC5276jb2) interfaceC6123mk7.getValue();
                    if (interfaceC5276jb2 instanceof C4206fb2) {
                        c4206fb2 = (C4206fb2) interfaceC5276jb2;
                    } else {
                        c4206fb2 = null;
                    }
                    if (c4206fb2 != null) {
                        list2 = c4206fb2.c;
                    } else {
                        list2 = null;
                    }
                    if (list2 == null) {
                        list2 = Q50.O;
                    }
                    if (strG2.equals(str)) {
                        z4 = r5 == true ? 1 : 0;
                        break;
                    } else {
                        z4 = r5 == true ? 1 : 0;
                        break;
                    }
                    c7639sQ.b0(-645977317);
                    objQ2 = c7639sQ.Q();
                    obj5 = objQ2;
                    if (objQ2 == c6536oI2) {
                        C9176y82 c9176y87 = new C9176y82(interfaceC6123mk5, i3);
                        c7639sQ.l0(c9176y87);
                        obj5 = c9176y87;
                    }
                    c7639sQ.r(r5);
                    InterfaceC6123mk1 interfaceC6123mk113 = interfaceC6123mk5;
                    Q93.a((InterfaceC0035Ai0) obj5, ZF2.m(-416406780, c7639sQ, new QZ(str2, context2, c3064bK, strG2, interfaceC6123mk113, 6)), null, ZF2.m(-2141015102, c7639sQ, new C7808t3(interfaceC6123mk113, 29)), null, ZF2.m(429343872, c7639sQ, new C6540oJ(c3064bK, 2)), ZF2.m(-432960289, c7639sQ, new C0590Fr(interfaceC6123mk112, str2, strG2, z4)), null, 0L, 0L, 0L, 0L, 0.0f, null, c7639sQ, 1772598, 0, 16276);
                    z6 = false;
                }
                str2 = str3;
                interfaceC5276jb2 = (InterfaceC5276jb2) interfaceC6123mk7.getValue();
                if (interfaceC5276jb2 instanceof C4206fb2) {
                    c4206fb2 = (C4206fb2) interfaceC5276jb2;
                } else {
                    c4206fb2 = null;
                }
                if (c4206fb2 != null) {
                    list2 = c4206fb2.c;
                } else {
                    list2 = null;
                }
                if (list2 == null) {
                    list2 = Q50.O;
                }
                if (strG2.equals(str)) {
                    z4 = r5 == true ? 1 : 0;
                    break;
                } else {
                    z4 = r5 == true ? 1 : 0;
                    break;
                }
                c7639sQ.b0(-645977317);
                objQ2 = c7639sQ.Q();
                obj5 = objQ2;
                if (objQ2 == c6536oI2) {
                    C9176y82 c9176y88 = new C9176y82(interfaceC6123mk5, i3);
                    c7639sQ.l0(c9176y88);
                    obj5 = c9176y88;
                }
                c7639sQ.r(r5);
                InterfaceC6123mk1 interfaceC6123mk114 = interfaceC6123mk5;
                Q93.a((InterfaceC0035Ai0) obj5, ZF2.m(-416406780, c7639sQ, new QZ(str2, context2, c3064bK, strG2, interfaceC6123mk114, 6)), null, ZF2.m(-2141015102, c7639sQ, new C7808t3(interfaceC6123mk114, 29)), null, ZF2.m(429343872, c7639sQ, new C6540oJ(c3064bK, 2)), ZF2.m(-432960289, c7639sQ, new C0590Fr(interfaceC6123mk112, str2, strG2, z4)), null, 0L, 0L, 0L, 0L, 0.0f, null, c7639sQ, 1772598, 0, 16276);
                z6 = false;
            } else {
                c6536oI2 = c6536oI;
            }
            if (AbstractC8011tn2.o(str)) {
                LQ1 lq5 = C5544kb2.a;
                Set set2 = AbstractC6888pc1.a;
                strG = AbstractC6888pc1.g(c3064bK.b);
            } else {
                strG = str;
            }
            C9126xy1 c9126xy1H8 = T03.h(strG, h54);
            c7639sQ.l0(c9126xy1H8);
            obj4 = c9126xy1H8;
            InterfaceC6123mk1 interfaceC6123mk115 = (InterfaceC6123mk1) obj4;
            c7639sQ.r(r5);
            LQ1 lq6 = C5544kb2.a;
            strG2 = AbstractC6888pc1.g((String) interfaceC6123mk115.getValue());
            if (strG2.length() == 0) {
                str3 = "Use English letters and numbers, like riya-portfolio.";
            } else if (strG2.length() < 3) {
                str3 = "At least 3 characters.";
            } else {
                if (strG2.length() > 30) {
                    i4 = r5 == true ? 1 : 0;
                    while (true) {
                        if (i4 < strG2.length()) {
                            str2 = "It needs at least one letter.";
                            break;
                        }
                        cCharAt = strG2.charAt(i4);
                        if ('0' <= cCharAt) {
                            str2 = null;
                            break;
                        } else {
                            str2 = null;
                            break;
                        }
                        i4++;
                    }
                } else {
                    str3 = "At most 30 characters.";
                }
                interfaceC5276jb2 = (InterfaceC5276jb2) interfaceC6123mk7.getValue();
                if (interfaceC5276jb2 instanceof C4206fb2) {
                    c4206fb2 = (C4206fb2) interfaceC5276jb2;
                } else {
                    c4206fb2 = null;
                }
                if (c4206fb2 != null) {
                    list2 = c4206fb2.c;
                } else {
                    list2 = null;
                }
                if (list2 == null) {
                    list2 = Q50.O;
                }
                if (strG2.equals(str)) {
                    z4 = r5 == true ? 1 : 0;
                    break;
                } else {
                    z4 = r5 == true ? 1 : 0;
                    break;
                }
                c7639sQ.b0(-645977317);
                objQ2 = c7639sQ.Q();
                obj5 = objQ2;
                if (objQ2 == c6536oI2) {
                    C9176y82 c9176y89 = new C9176y82(interfaceC6123mk5, i3);
                    c7639sQ.l0(c9176y89);
                    obj5 = c9176y89;
                }
                c7639sQ.r(r5);
                InterfaceC6123mk1 interfaceC6123mk116 = interfaceC6123mk5;
                Q93.a((InterfaceC0035Ai0) obj5, ZF2.m(-416406780, c7639sQ, new QZ(str2, context2, c3064bK, strG2, interfaceC6123mk116, 6)), null, ZF2.m(-2141015102, c7639sQ, new C7808t3(interfaceC6123mk116, 29)), null, ZF2.m(429343872, c7639sQ, new C6540oJ(c3064bK, 2)), ZF2.m(-432960289, c7639sQ, new C0590Fr(interfaceC6123mk115, str2, strG2, z4)), null, 0L, 0L, 0L, 0L, 0.0f, null, c7639sQ, 1772598, 0, 16276);
                z6 = false;
            }
            str2 = str3;
            interfaceC5276jb2 = (InterfaceC5276jb2) interfaceC6123mk7.getValue();
            if (interfaceC5276jb2 instanceof C4206fb2) {
                c4206fb2 = (C4206fb2) interfaceC5276jb2;
            } else {
                c4206fb2 = null;
            }
            if (c4206fb2 != null) {
                list2 = c4206fb2.c;
            } else {
                list2 = null;
            }
            if (list2 == null) {
                list2 = Q50.O;
            }
            if (strG2.equals(str)) {
                z4 = r5 == true ? 1 : 0;
                break;
            } else {
                z4 = r5 == true ? 1 : 0;
                break;
            }
            c7639sQ.b0(-645977317);
            objQ2 = c7639sQ.Q();
            obj5 = objQ2;
            if (objQ2 == c6536oI2) {
                C9176y82 c9176y810 = new C9176y82(interfaceC6123mk5, i3);
                c7639sQ.l0(c9176y810);
                obj5 = c9176y810;
            }
            c7639sQ.r(r5);
            InterfaceC6123mk1 interfaceC6123mk117 = interfaceC6123mk5;
            Q93.a((InterfaceC0035Ai0) obj5, ZF2.m(-416406780, c7639sQ, new QZ(str2, context2, c3064bK, strG2, interfaceC6123mk117, 6)), null, ZF2.m(-2141015102, c7639sQ, new C7808t3(interfaceC6123mk117, 29)), null, ZF2.m(429343872, c7639sQ, new C6540oJ(c3064bK, 2)), ZF2.m(-432960289, c7639sQ, new C0590Fr(interfaceC6123mk115, str2, strG2, z4)), null, 0L, 0L, 0L, 0L, 0.0f, null, c7639sQ, 1772598, 0, 16276);
            z6 = false;
        }
        c7639sQ.r(z6);
        c3671db2 = (C3671db2) interfaceC6123mk4.getValue();
        c7639sQ.b0(-836780278);
        if (c3671db2 == null) {
            c6536oI3 = c6536oI2;
            r6 = c7639sQ;
            z7 = false;
            i5 = 3;
        } else {
            c7639sQ.b0(-645898294);
            objQ3 = c7639sQ.Q();
            if (objQ3 == c6536oI2) {
                interfaceC6123mk6 = interfaceC6123mk11;
                C6643oh c6643oh2 = new C6643oh(interfaceC6123mk6, interfaceC6123mk4, 16);
                c7639sQ.l0(c6643oh2);
                obj6 = c6643oh2;
            } else {
                interfaceC6123mk6 = interfaceC6123mk11;
                obj6 = objQ3;
            }
            c7639sQ.r(false);
            i5 = 3;
            r6 = c7639sQ;
            c6536oI3 = c6536oI2;
            Q93.a((InterfaceC0035Ai0) obj6, ZF2.m(-97474362, c7639sQ, new HV0((C3639dU) wu, interfaceC6123mk6, context2, c7955tb3, c4410gM2, c3671db2, interfaceC0035Ai0, interfaceC6123mk4, c8322uy1)), null, ZF2.m(247353800, c7639sQ, new C6469o3(interfaceC6123mk4, interfaceC6123mk6, 3)), null, AbstractC8171uP.n, ZF2.m(764596043, c7639sQ, new GA1(5, c3671db2, context2)), null, 0L, 0L, 0L, 0L, 0.0f, null, c7639sQ, 1772598, 0, 16276);
            z7 = false;
        }
        r6.r(z7);
        c3671db3 = (C3671db2) interfaceC6123mk2.getValue();
        if (c3671db3 != null) {
            r6.b0(-645836390);
            objQ4 = c7639sQ.Q();
            obj7 = objQ4;
            if (objQ4 == c6536oI3) {
                C9176y82 c9176y811 = new C9176y82(interfaceC6123mk2, 11);
                r6.l0(c9176y811);
                obj7 = c9176y811;
            }
            InterfaceC0035Ai0 interfaceC0035Ai3 = (InterfaceC0035Ai0) obj7;
            objI = AbstractC9355yo2.i(-645832174, r6, z7);
            obj8 = objI;
            if (objI == c6536oI3) {
                C8250uh c8250uh2 = new C8250uh(28, c8322uy1);
                r6.l0(c8250uh2);
                obj8 = c8250uh2;
            }
            r6.r(z7);
            a(c3671db3, c7955tb3, interfaceC0035Ai3, (InterfaceC0035Ai0) obj8, c7639sQ, 3520);
        }
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C0603Fu0(list, interfaceC0035Ai0, i, i5);
        }
    }

    public static final void f(int i, C8322uy1 c8322uy1) {
        c8322uy1.i(i);
    }

    public static final void g(Context context, String str) {
        Toast.makeText(context, str, 0).show();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static final Serializable h(Context context, C7955tb2 c7955tb2, String str, String str2, InterfaceC4174fU interfaceC4174fU) throws IOException {
        C1464Ob2 c1464Ob2;
        if (interfaceC4174fU instanceof C1464Ob2) {
            c1464Ob2 = (C1464Ob2) interfaceC4174fU;
            int i = c1464Ob2.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c1464Ob2.V = i - Integer.MIN_VALUE;
            } else {
                c1464Ob2 = new C1464Ob2(interfaceC4174fU);
            }
        } else {
            c1464Ob2 = new C1464Ob2(interfaceC4174fU);
        }
        C1464Ob2 c1464Ob3 = c1464Ob2;
        Object objB = c1464Ob3.U;
        XU xu = XU.O;
        int i2 = c1464Ob3.V;
        if (i2 == 0) {
            Gg3.i(objB);
            if (AbstractC8011tn2.o(str2)) {
                return new C5911ly1(Boolean.FALSE, AbstractC8765wc3.h(context, R.string.toolsui_sites_no_collection, new Object[0]));
            }
            c1464Ob3.R = context;
            c1464Ob3.S = str;
            c1464Ob3.T = str2;
            c1464Ob3.V = 1;
            objB = C7955tb2.b(c7955tb2, str, "clear", str2, c1464Ob3, 24);
            if (objB == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = c1464Ob3.T;
            str = c1464Ob3.S;
            context = c1464Ob3.R;
            Gg3.i(objB);
        }
        InterfaceC6884pb2 interfaceC6884pb2 = (InterfaceC6884pb2) objB;
        if (interfaceC6884pb2 instanceof C6080mb2) {
            JSONObject jSONObject = ((C6080mb2) interfaceC6884pb2).a;
            LQ1 lq1 = C5544kb2.a;
            Integer numValueOf = jSONObject.optBoolean("success", false) ? Integer.valueOf(jSONObject.optInt("removed", 0)) : null;
            File file = AbstractC3806e6.a;
            String strM = m(str2);
            int iIntValue = numValueOf != null ? numValueOf.intValue() : -1;
            StringBuilder sbN = AbstractC0094Ax.n("SITES ui data name=", str, " op=clear collection=", strM, " removed=");
            sbN.append(iIntValue);
            AbstractC3806e6.c(sbN.toString());
            return numValueOf == null ? new C5911ly1(Boolean.FALSE, C5544kb2.b(jSONObject)) : new C5911ly1(Boolean.TRUE, AbstractC8765wc3.h(context, R.string.toolsui_sites_deleted_n, AbstractC8765wc3.g(context, R.plurals.toolsui_sites_entries, numValueOf.intValue(), numValueOf.toString())));
        }
        if (interfaceC6884pb2 instanceof C6348nb2) {
            Boolean bool = Boolean.FALSE;
            LQ1 lq2 = C5544kb2.a;
            return new C5911ly1(bool, C5544kb2.a(AbstractC6494o8.t(((C6348nb2) interfaceC6884pb2).a), false));
        }
        if (interfaceC6884pb2 instanceof C6616ob2) {
            Boolean bool2 = Boolean.FALSE;
            LQ1 lq3 = C5544kb2.a;
            return new C5911ly1(bool2, ((C6616ob2) interfaceC6884pb2).a ? "The answer could not be trusted because this phone's date or time is wrong. Set the time to automatic and try again." : "Something answered that could not prove it was Maya's server. Try another network.");
        }
        if (AbstractC2894ag3.b(interfaceC6884pb2, C5812lb2.a)) {
            return new C5911ly1(Boolean.FALSE, AbstractC8765wc3.h(context, R.string.toolsui_sites_no_key, new Object[0]));
        }
        throw new C6288nN();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public static final Object i(C7955tb2 c7955tb2, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C1568Pb2 c1568Pb2;
        ArrayList arrayList;
        C3671db2 c3671db2;
        if (interfaceC4174fU instanceof C1568Pb2) {
            c1568Pb2 = (C1568Pb2) interfaceC4174fU;
            int i = c1568Pb2.S;
            if ((i & Integer.MIN_VALUE) != 0) {
                c1568Pb2.S = i - Integer.MIN_VALUE;
            } else {
                c1568Pb2 = new C1568Pb2(interfaceC4174fU);
            }
        } else {
            c1568Pb2 = new C1568Pb2(interfaceC4174fU);
        }
        C1568Pb2 c1568Pb3 = c1568Pb2;
        Object objA = c1568Pb3.R;
        Object obj = XU.O;
        int i2 = c1568Pb3.S;
        if (i2 == 0) {
            Gg3.i(objA);
            c1568Pb3.S = 1;
            objA = c7955tb2.a("status", 25000L, C5395k22.i0, c1568Pb3);
            if (objA == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objA);
        }
        InterfaceC6884pb2 interfaceC6884pb2 = (InterfaceC6884pb2) objA;
        if (!(interfaceC6884pb2 instanceof C6080mb2)) {
            if (AbstractC2894ag3.b(interfaceC6884pb2, C5812lb2.a)) {
                return C4742hb2.a;
            }
            if (interfaceC6884pb2 instanceof C6348nb2) {
                LQ1 lq1 = C5544kb2.a;
                return new C3938eb2(C5544kb2.a(AbstractC6494o8.t(((C6348nb2) interfaceC6884pb2).a), false));
            }
            if (!(interfaceC6884pb2 instanceof C6616ob2)) {
                throw new C6288nN();
            }
            LQ1 lq2 = C5544kb2.a;
            return new C3938eb2(((C6616ob2) interfaceC6884pb2).a ? "The answer could not be trusted because this phone's date or time is wrong. Set the time to automatic and try again." : "Something answered that could not prove it was Maya's server. Try another network.");
        }
        LQ1 lq3 = C5544kb2.a;
        JSONObject jSONObject = ((C6080mb2) interfaceC6884pb2).a;
        if (!jSONObject.optBoolean("success", false)) {
            return new C5010ib2(C5544kb2.d(AbstractC6888pc1.d(jSONObject)).c);
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("plan");
        C6352nc1 c6352nc1D = S03.d(jSONObjectOptJSONObject);
        if (c6352nc1D == null) {
            return new C5010ib2("The server's answer had no plan in it.");
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.isNull("sites") ? null : jSONObject.optJSONArray("sites");
        if (jSONArrayOptJSONArray != null) {
            ZB0 zb0O = AbstractC9316yf3.o(0, jSONArrayOptJSONArray.length());
            ArrayList<JSONObject> arrayList2 = new ArrayList();
            YB0 it = zb0O.iterator();
            while (it.Q) {
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(it.a());
                if (jSONObjectOptJSONObject2 != null) {
                    arrayList2.add(jSONObjectOptJSONObject2);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            for (JSONObject jSONObject2 : arrayList2) {
                String strOptString = jSONObject2.optString("name");
                if (AbstractC8011tn2.o(strOptString)) {
                    c3671db2 = null;
                } else {
                    String strOptString2 = jSONObject2.optString("url");
                    if (AbstractC8011tn2.o(strOptString2)) {
                        strOptString2 = AbstractC6888pc1.i(strOptString);
                    }
                    String str = strOptString2;
                    String strOptString3 = jSONObject2.optString("title");
                    String strOptString4 = jSONObject2.optString("status", "live");
                    String strOptString5 = jSONObject2.optString("status_reason");
                    long jOptLong = jSONObject2.optLong("bytes", 0L);
                    LQ1 lq4 = C5544kb2.a;
                    c3671db2 = new C3671db2(strOptString, str, strOptString3, strOptString4, strOptString5, jOptLong, C5544kb2.e(jSONObject2.optDouble("updated_at", 0.0d)), jSONObject2.optLong("db_bytes", 0L), jSONObject2.optInt("db_docs", 0));
                }
                arrayList3 = arrayList3;
                if (c3671db2 != null) {
                    arrayList3.add(c3671db2);
                }
            }
            arrayList = arrayList3;
        } else {
            arrayList = null;
        }
        return new C4206fb2(c6352nc1D, C5544kb2.e(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optDouble("expires_at", 0.0d) : 0.0d), arrayList, jSONObject.optBoolean("blocked", false), jSONObject.optString("blocked_reason"));
    }

    /* JADX WARN: Failed to calculate best type for var: r0v25 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v25 ??, new type: java.lang.StringBuilder
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r13v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v2 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r13v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v3 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r13v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v4 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r13v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v4 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v4 ??, new type: boolean
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    public static final java.lang.Object j(android.content.Context r26, defpackage.C7955tb2 r27, java.lang.String r28, java.lang.String r29, java.lang.String r30, defpackage.InterfaceC4174fU r31) {
        /*
            Method dump skipped, instruction units count: 1010
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.AbstractC1984Tb2.j(android.content.Context, tb2, java.lang.String, java.lang.String, java.lang.String, fU):java.lang.Object");
    }

    public static final boolean k(Context context, String str) {
        Object nu1;
        try {
            C2713a11 c2713a11 = C2713a11.a;
            C2713a11.k(context, str);
            nu1 = UG2.a;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return !(nu1 instanceof NU1);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object l(Context context, C7955tb2 c7955tb2, C4410gM c4410gM, String str, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C1776Rb2 c1776Rb2;
        String strH;
        if (interfaceC4174fU instanceof C1776Rb2) {
            c1776Rb2 = (C1776Rb2) interfaceC4174fU;
            int i = c1776Rb2.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c1776Rb2.V = i - Integer.MIN_VALUE;
            } else {
                c1776Rb2 = new C1776Rb2(interfaceC4174fU);
            }
        } else {
            c1776Rb2 = new C1776Rb2(interfaceC4174fU);
        }
        Object objA = c1776Rb2.U;
        Object obj = XU.O;
        int i2 = c1776Rb2.V;
        if (i2 != 0) {
            if (i2 == 1) {
                str = c1776Rb2.T;
                c4410gM = c1776Rb2.S;
                context = c1776Rb2.R;
                Gg3.i(objA);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                context = c1776Rb2.R;
                Gg3.i(objA);
            }
            return AbstractC8765wc3.h(context, R.string.toolsui_sites_taken_offline, new Object[0]);
        }
        Gg3.i(objA);
        c1776Rb2.R = context;
        c1776Rb2.S = c4410gM;
        c1776Rb2.T = str;
        c1776Rb2.V = 1;
        c7955tb2.getClass();
        objA = c7955tb2.a("delete", 25000L, new C7419rb2(str, 0), c1776Rb2);
        if (objA == obj) {
            return obj;
        }
        InterfaceC6884pb2 interfaceC6884pb2 = (InterfaceC6884pb2) objA;
        if (interfaceC6884pb2 instanceof C6080mb2) {
            JSONObject jSONObject = ((C6080mb2) interfaceC6884pb2).a;
            boolean zOptBoolean = jSONObject.optBoolean("success", false);
            File file = AbstractC3806e6.a;
            String strOptString = jSONObject.optString("error");
            if (AbstractC8011tn2.o(strOptString)) {
                strOptString = "-";
            }
            AbstractC3806e6.c("SITES ui offline name=" + str + " done=" + zOptBoolean + " error=" + ((Object) strOptString));
            if (zOptBoolean) {
                ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
                C1880Sb2 c1880Sb2 = new C1880Sb2(c4410gM, str, null);
                c1776Rb2.R = context;
                c1776Rb2.S = null;
                c1776Rb2.T = null;
                c1776Rb2.V = 2;
                if (AbstractC5030if3.h(executorC8203uX, c1880Sb2, c1776Rb2) == obj) {
                    return obj;
                }
                return AbstractC8765wc3.h(context, R.string.toolsui_sites_taken_offline, new Object[0]);
            }
            if (AbstractC2894ag3.b(jSONObject.optString("error"), "not_found")) {
                strH = AbstractC8765wc3.h(context, R.string.toolsui_sites_gone, new Object[0]);
            } else {
                LQ1 lq1 = C5544kb2.a;
                strH = C5544kb2.d(AbstractC6888pc1.d(jSONObject)).b;
            }
        } else {
            if (interfaceC6884pb2 instanceof C6348nb2) {
                LQ1 lq2 = C5544kb2.a;
                return C5544kb2.a(AbstractC6494o8.t(((C6348nb2) interfaceC6884pb2).a), false);
            }
            if (!(interfaceC6884pb2 instanceof C6616ob2)) {
                if (AbstractC2894ag3.b(interfaceC6884pb2, C5812lb2.a)) {
                    return AbstractC8765wc3.h(context, R.string.toolsui_sites_no_key, new Object[0]);
                }
                throw new C6288nN();
            }
            LQ1 lq3 = C5544kb2.a;
            strH = ((C6616ob2) interfaceC6884pb2).a ? "The answer could not be trusted because this phone's date or time is wrong. Set the time to automatic and try again." : "Something answered that could not prove it was Maya's server. Try another network.";
        }
        return strH;
    }

    public static final String m(String str) throws IOException {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (('a' <= cCharAt && cCharAt < '{') || (('A' <= cCharAt && cCharAt < '[') || (('0' <= cCharAt && cCharAt < ':') || cCharAt == '_' || cCharAt == '-'))) {
                sb.append(cCharAt);
            }
        }
        return AbstractC5868ln2.p0(40, sb.toString());
    }
}
