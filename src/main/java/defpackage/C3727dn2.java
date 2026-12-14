package defpackage;

import android.content.Context;
import android.net.Uri;
import java.io.File;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: dn2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3727dn2 implements InterfaceC3035bC2 {
    public static final C1716Qm2 d = new C1716Qm2();
    public final Context a;
    public final C6174mx0 b;
    public final List c = Collections.singletonList("post_story");

    public C3727dn2(Context context, C6174mx0 c6174mx0) {
        this.a = context;
        this.b = c6174mx0;
    }

    public static void d(String str, List list) {
        File file = AbstractC3806e6.a;
        AbstractC0094Ax.v("STORY outcome=", str, list.isEmpty() ? "" : " app_reasons=".concat(AbstractC6552oM.Q(list, ",", null, null, C0653Gg2.m0, 30)));
    }

    public static /* synthetic */ void e(C3727dn2 c3727dn2, String str) {
        Q50 q50 = Q50.O;
        c3727dn2.getClass();
        d(str, q50);
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        return this.c;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x022b  */
    /* JADX WARN: Code duplicated, block: B:108:0x0247  */
    /* JADX WARN: Code duplicated, block: B:111:0x0251  */
    /* JADX WARN: Code duplicated, block: B:116:0x0264  */
    /* JADX WARN: Code duplicated, block: B:119:0x026b  */
    /* JADX WARN: Code duplicated, block: B:122:0x0275  */
    /* JADX WARN: Code duplicated, block: B:128:0x029b  */
    /* JADX WARN: Code duplicated, block: B:130:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:136:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:144:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:145:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:148:0x0300  */
    /* JADX WARN: Code duplicated, block: B:150:0x030e  */
    /* JADX WARN: Code duplicated, block: B:190:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:194:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:234:0x045e  */
    /* JADX WARN: Code duplicated, block: B:248:0x047b  */
    /* JADX WARN: Code duplicated, block: B:535:0x0a88  */
    /* JADX WARN: Code duplicated, block: B:537:0x0a94  */
    /* JADX WARN: Code duplicated, block: B:539:0x0a97  */
    /* JADX WARN: Code duplicated, block: B:541:0x0a9a  */
    /* JADX WARN: Code duplicated, block: B:543:0x0ab5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:544:0x0ab6  */
    /* JADX WARN: Code duplicated, block: B:546:0x0aca  */
    /* JADX WARN: Code duplicated, block: B:548:0x0ad0  */
    /* JADX WARN: Code duplicated, block: B:550:0x0aed A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:551:0x0aee  */
    /* JADX WARN: Code duplicated, block: B:553:0x0afd  */
    /* JADX WARN: Code duplicated, block: B:555:0x0b1a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:556:0x0b1b  */
    /* JADX WARN: Code duplicated, block: B:559:0x0b2a  */
    /* JADX WARN: Code duplicated, block: B:563:0x0b31  */
    /* JADX WARN: Code duplicated, block: B:566:0x0b3b  */
    /* JADX WARN: Code duplicated, block: B:676:0x01ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:677:0x01eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:678:? A[LOOP:13: B:74:0x01d9->B:678:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:682:0x02bc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:684:0x02b6 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:694:0x0286 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:695:0x0281 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:696:? A[LOOP:19: B:120:0x026f->B:696:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:697:0x0281 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:698:0x025e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:699:? A[LOOP:20: B:109:0x024b->B:699:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:700:0x023c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:701:0x0237 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:702:? A[LOOP:21: B:98:0x0225->B:702:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:76:0x01df  */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX WARN: Code duplicated, block: B:97:0x0221  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:544:0x0ab6 -> B:545:0x0abd). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.InterfaceC3035bC2
    public final java.lang.Object b(java.lang.String r25, org.json.JSONObject r26, defpackage.InterfaceC4174fU r27) {
        /*
            Method dump skipped, instruction units count: 3217
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C3727dn2.b(java.lang.String, org.json.JSONObject, fU):java.lang.Object");
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List c() {
        return Collections.singletonList(C7854tC2.a("post_story"));
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00e4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:42:0x0111 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x0112  */
    /* JADX WARN: Code duplicated, block: B:46:0x0118 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:47:0x0119  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object f(String str, boolean z, String str2, C2296Wb2 c2296Wb2, InterfaceC4174fU interfaceC4174fU) {
        C2652Zm2 c2652Zm2;
        C3727dn2 c3727dn2;
        String str3;
        Object obj;
        String strE;
        byte[] bArr;
        Object objN;
        byte[] bArr2;
        C3727dn2 c3727dn3;
        C2296Wb2 c2296Wb3;
        String str4;
        C2296Wb2 c2296Wb4;
        String str5;
        String str6;
        C2296Wb2 c2296Wb5 = c2296Wb2;
        if (interfaceC4174fU instanceof C2652Zm2) {
            c2652Zm2 = (C2652Zm2) interfaceC4174fU;
            int i = c2652Zm2.Y;
            if ((i & Integer.MIN_VALUE) != 0) {
                c2652Zm2.Y = i - Integer.MIN_VALUE;
            } else {
                c2652Zm2 = new C2652Zm2(this, interfaceC4174fU);
            }
        } else {
            c2652Zm2 = new C2652Zm2(this, interfaceC4174fU);
        }
        Object objH = c2652Zm2.W;
        XU xu = XU.O;
        int i2 = c2652Zm2.Y;
        if (i2 != 0) {
            if (i2 == 1) {
                String str7 = c2652Zm2.U;
                C2296Wb2 c2296Wb6 = (C2296Wb2) c2652Zm2.T;
                str3 = (String) c2652Zm2.S;
                c3727dn2 = (C3727dn2) c2652Zm2.R;
                Gg3.i(objH);
                strE = str7;
                c2296Wb5 = c2296Wb6;
                obj = objH;
            } else if (i2 == 2) {
                byte[] bArr3 = c2652Zm2.V;
                String str8 = c2652Zm2.U;
                c2296Wb3 = (C2296Wb2) c2652Zm2.T;
                String str9 = (String) c2652Zm2.S;
                C3727dn2 c3727dn4 = (C3727dn2) c2652Zm2.R;
                Gg3.i(objH);
                bArr2 = bArr3;
                str4 = str8;
                c3727dn3 = c3727dn4;
                str3 = str9;
                String str10 = (String) objH;
                ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
                C2924an2 c2924an2 = new C2924an2(bArr2, str3, c3727dn3, str10, c2296Wb3, null);
                c2652Zm2.R = str3;
                c2652Zm2.S = c2296Wb3;
                c2652Zm2.T = str4;
                c2652Zm2.U = null;
                c2652Zm2.V = null;
                c2652Zm2.Y = 3;
                objH = AbstractC5030if3.h(executorC8203uX, c2924an2, c2652Zm2);
                if (objH == xu) {
                    return xu;
                }
                c2296Wb4 = c2296Wb3;
                str5 = str3;
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str4 = (String) c2652Zm2.T;
                c2296Wb4 = (C2296Wb2) c2652Zm2.S;
                str5 = (String) c2652Zm2.R;
                Gg3.i(objH);
            }
            str6 = (String) objH;
            if (str6 == null) {
                return null;
            }
            C6446ny0.a.b(str6, "story: ".concat(AbstractC5868ln2.p0(60, str5)), c2296Wb4);
            return new C2444Xm2(str6, str4);
        }
        Gg3.i(objH);
        if (z) {
            String str11 = AbstractC8011tn2.o(str2) ? str : str2;
            c2652Zm2.R = this;
            c2652Zm2.S = str;
            c2652Zm2.T = c2296Wb5;
            c2652Zm2.U = "";
            c2652Zm2.Y = 1;
            Object objI = C6174mx0.i(this.b, str11, c2296Wb5, c2652Zm2);
            if (objI == xu) {
                return xu;
            }
            c3727dn2 = this;
            str3 = str;
            obj = objI;
            strE = "";
        } else {
            str3 = str;
            c3727dn2 = this;
            strE = "";
        }
        bArr = null;
        C7191qj1 c7191qj1 = C7191qj1.d0;
        Context context = c3727dn2.a;
        c2652Zm2.R = c3727dn2;
        c2652Zm2.S = str3;
        c2652Zm2.T = c2296Wb5;
        c2652Zm2.U = strE;
        c2652Zm2.V = bArr;
        c2652Zm2.Y = 2;
        objN = c7191qj1.N(c2652Zm2, context, "");
        if (objN == xu) {
            return xu;
        }
        bArr2 = bArr;
        c3727dn3 = c3727dn2;
        c2296Wb3 = c2296Wb5;
        str4 = strE;
        objH = objN;
        String str12 = (String) objH;
        ExecutorC8203uX executorC8203uX2 = AbstractC5651l00.b;
        C2924an2 c2924an3 = new C2924an2(bArr2, str3, c3727dn3, str12, c2296Wb3, null);
        c2652Zm2.R = str3;
        c2652Zm2.S = c2296Wb3;
        c2652Zm2.T = str4;
        c2652Zm2.U = null;
        c2652Zm2.V = null;
        c2652Zm2.Y = 3;
        objH = AbstractC5030if3.h(executorC8203uX2, c2924an3, c2652Zm2);
        if (objH == xu) {
            return xu;
        }
        c2296Wb4 = c2296Wb3;
        str5 = str3;
        str6 = (String) objH;
        if (str6 == null) {
            return null;
        }
        C6446ny0.a.b(str6, "story: ".concat(AbstractC5868ln2.p0(60, str5)), c2296Wb4);
        return new C2444Xm2(str6, str4);
        AbstractC5370jx0 abstractC5370jx0 = (AbstractC5370jx0) obj;
        if (abstractC5370jx0 instanceof C5102ix0) {
            bArr = ((C5102ix0) abstractC5370jx0).a;
        } else {
            if (!(abstractC5370jx0 instanceof C4836hx0)) {
                throw new C6288nN();
            }
            strE = AbstractC6079mb1.e(" (image nahi bani — ", AbstractC5868ln2.p0(60, ((C4836hx0) abstractC5370jx0).a), ", isliye colourful quote poster lagaya)");
            bArr = null;
        }
        C7191qj1 c7191qj2 = C7191qj1.d0;
        Context context2 = c3727dn2.a;
        c2652Zm2.R = c3727dn2;
        c2652Zm2.S = str3;
        c2652Zm2.T = c2296Wb5;
        c2652Zm2.U = strE;
        c2652Zm2.V = bArr;
        c2652Zm2.Y = 2;
        objN = c7191qj2.N(c2652Zm2, context2, "");
        if (objN == xu) {
            return xu;
        }
        bArr2 = bArr;
        c3727dn3 = c3727dn2;
        c2296Wb3 = c2296Wb5;
        str4 = strE;
        objH = objN;
        String str13 = (String) objH;
        ExecutorC8203uX executorC8203uX3 = AbstractC5651l00.b;
        C2924an2 c2924an4 = new C2924an2(bArr2, str3, c3727dn3, str13, c2296Wb3, null);
        c2652Zm2.R = str3;
        c2652Zm2.S = c2296Wb3;
        c2652Zm2.T = str4;
        c2652Zm2.U = null;
        c2652Zm2.V = null;
        c2652Zm2.Y = 3;
        objH = AbstractC5030if3.h(executorC8203uX3, c2924an4, c2652Zm2);
        if (objH == xu) {
            return xu;
        }
        c2296Wb4 = c2296Wb3;
        str5 = str3;
        str6 = (String) objH;
        if (str6 == null) {
            return null;
        }
        C6446ny0.a.b(str6, "story: ".concat(AbstractC5868ln2.p0(60, str5)), c2296Wb4);
        return new C2444Xm2(str6, str4);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object g(Uri uri, EnumC2778aF1 enumC2778aF1, InterfaceC4174fU interfaceC4174fU) {
        C3192bn2 c3192bn2;
        C3973ei2 c3973ei2;
        if (interfaceC4174fU instanceof C3192bn2) {
            c3192bn2 = (C3192bn2) interfaceC4174fU;
            int i = c3192bn2.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3192bn2.U = i - Integer.MIN_VALUE;
            } else {
                c3192bn2 = new C3192bn2(this, interfaceC4174fU);
            }
        } else {
            c3192bn2 = new C3192bn2(this, interfaceC4174fU);
        }
        C3192bn2 c3192bn3 = c3192bn2;
        Object objE = c3192bn3.S;
        XU xu = XU.O;
        int i2 = c3192bn3.U;
        if (i2 == 0) {
            Gg3.i(objE);
            List list = C3973ei2.j;
            C3973ei2 c3973ei2D = AbstractC3518d13.d(enumC2778aF1, 1);
            C9062xi2 c9062xi2 = new C9062xi2(this.a);
            c3192bn3.R = c3973ei2D;
            c3192bn3.U = 1;
            objE = C9062xi2.e(c9062xi2, uri, c3973ei2D, null, c3192bn3, 4);
            if (objE == xu) {
                return xu;
            }
            c3973ei2 = c3973ei2D;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c3973ei2 = c3192bn3.R;
            Gg3.i(objE);
        }
        AbstractC6651oi2 abstractC6651oi2 = (AbstractC6651oi2) objE;
        if (abstractC6651oi2 instanceof C6115mi2) {
            return new C2340Wm2(AbstractC3708dj.j(c3973ei2.a(), ": laga di."));
        }
        if (abstractC6651oi2 instanceof C5847li2) {
            return new C2340Wm2(AbstractC7055qD2.k(c3973ei2.a(), ": ", ((C5847li2) abstractC6651oi2).b, " (post NAHI kiya - button user khud dabaye)."), "needs_input", false);
        }
        if (abstractC6651oi2 instanceof C5044ii2) {
            return new C2340Wm2(AbstractC3708dj.j(c3973ei2.a.P, " phone me hai hi nahi."), "not_found", false);
        }
        if (abstractC6651oi2 instanceof C5579ki2) {
            return new C2340Wm2(AbstractC3708dj.j(c3973ei2.a(), ": app khuli hi nahi — NAHI laga."), "blocked_by_os", false);
        }
        if (abstractC6651oi2 instanceof C6383ni2) {
            return new C2340Wm2(AbstractC3708dj.j(c3973ei2.a(), ": Share daba diya par confirm nahi hua — app me dekh lo, dobara nahi dabaungi."), "unverified", false);
        }
        if (!(abstractC6651oi2 instanceof C5311ji2)) {
            throw new C6288nN();
        }
        C5311ji2 c5311ji2 = (C5311ji2) abstractC6651oi2;
        return new C2340Wm2(NK.g(c3973ei2.a(), ": ", c5311ji2.b), AbstractC5868ln2.x(c5311ji2.b, "lock", true) ? "blocked_by_os" : "needs_permission", false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(Uri uri, InterfaceC4174fU interfaceC4174fU) {
        C3459cn2 c3459cn2;
        if (interfaceC4174fU instanceof C3459cn2) {
            c3459cn2 = (C3459cn2) interfaceC4174fU;
            int i = c3459cn2.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3459cn2.T = i - Integer.MIN_VALUE;
            } else {
                c3459cn2 = new C3459cn2(this, interfaceC4174fU);
            }
        } else {
            c3459cn2 = new C3459cn2(this, interfaceC4174fU);
        }
        Object objF = c3459cn2.R;
        XU xu = XU.O;
        int i2 = c3459cn2.T;
        if (i2 == 0) {
            Gg3.i(objF);
            ET2 et2 = new ET2(this.a);
            c3459cn2.T = 1;
            objF = et2.F(uri, "image/jpeg", c3459cn2);
            if (objF == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objF);
        }
        TS2 ts2 = (TS2) objF;
        if (ts2 instanceof SS2) {
            return new C2340Wm2("WhatsApp status: laga diya.");
        }
        if (!(ts2 instanceof RS2)) {
            throw new C6288nN();
        }
        RS2 rs2 = (RS2) ts2;
        String strH = AbstractC1329Mu.h("WhatsApp status: ", rs2.a);
        List list = AbstractC1508Om2.a;
        String str = rs2.e;
        if (str == null || AbstractC8011tn2.o(str)) {
            if (rs2.b) {
                str = "needs_input";
            } else if (rs2.d) {
                str = "ambiguous";
            } else if (rs2.c) {
                str = "not_found";
            } else {
                str = AbstractC5868ln2.x(rs2.a, "confirm", true) ? "unverified" : "error";
            }
        }
        return new C2340Wm2(strH, str, false);
    }
}
