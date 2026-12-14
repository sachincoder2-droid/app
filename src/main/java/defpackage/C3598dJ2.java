package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: dJ2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3598dJ2 implements InterfaceC3035bC2 {
    public final Context a;
    public final long b = 2000;
    public final List c = Collections.singletonList("set_user_name");

    public C3598dJ2(Context context) {
        this.a = context;
    }

    /* JADX WARN: Code duplicated, block: B:111:0x020b  */
    /* JADX WARN: Code duplicated, block: B:120:0x0237  */
    /* JADX WARN: Code duplicated, block: B:122:0x023f  */
    /* JADX WARN: Code duplicated, block: B:211:0x0261 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    public static C3183bl1 e(String str) {
        C3183bl1 c3183bl1;
        String str2;
        int i;
        String str3;
        String str4;
        boolean z;
        long jCurrentTimeMillis = System.currentTimeMillis();
        UH0 uh0 = UH0.a;
        ArrayList<String> arrayListC0 = AbstractC6552oM.c0(AbstractC6820pM.j(UH0.c(60000L, jCurrentTimeMillis)), UH0.a(60000L, jCurrentTimeMillis));
        String strF = UH0.f(60000L, jCurrentTimeMillis);
        C3450cl1 c3450cl1 = C3450cl1.a;
        boolean z2 = strF != null && UH0.f >= UH0.c;
        String strS = C0675Gm0.S(1, jCurrentTimeMillis);
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(arrayListC0, 10));
        for (String str5 : arrayListC0) {
            C3450cl1 c3450cl2 = C3450cl1.a;
            arrayList.add(C3450cl1.b(str5));
        }
        ArrayList<List> arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (!((List) obj).isEmpty()) {
                arrayList2.add(obj);
            }
        }
        if (z2) {
            return new C3183bl1(2);
        }
        if (arrayList2.isEmpty()) {
            return new C3183bl1(1);
        }
        Object obj2 = null;
        String string = strS != null ? AbstractC5868ln2.s0(strS).toString() : null;
        String str6 = "";
        if (string == null) {
            string = "";
        }
        int length = string.length();
        Set set = C3450cl1.b;
        if (length != 0) {
            ArrayList arrayListB = C3450cl1.b(string);
            if (AbstractC5868ln2.y(string, '?')) {
                z = true;
            } else {
                if (!arrayListB.isEmpty()) {
                    Iterator it = arrayListB.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (C3450cl1.f.contains((String) it.next())) {
                                z = true;
                            }
                        }
                    }
                }
                z = false;
            }
            int size = arrayListB.size();
            int i2 = 0;
            while (true) {
                if (i2 < size) {
                    if (!set.contains(arrayListB.get(i2)) || !z || AbstractC6552oM.B(C3450cl1.e, AbstractC6552oM.L(i2 - 1, arrayListB))) {
                        if (AbstractC8011tn2.u((String) arrayListB.get(i2), "bula", false) && !arrayListB.isEmpty()) {
                            Iterator it2 = arrayListB.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    continue;
                                } else if (C3450cl1.g.contains((String) it2.next())) {
                                }
                            }
                        }
                        i2++;
                    }
                } else if (arrayListB.contains("call") && ((arrayListB.contains("you") || arrayListB.contains("u")) && z)) {
                }
                if (((List) AbstractC6552oM.R(arrayList2)).size() <= 8) {
                    return new C3183bl1(3);
                }
            }
        }
        ArrayList arrayListS = AbstractC7088qM.s(arrayList2);
        LQ1 lq1 = AbstractC0899Iq0.a;
        if (!AbstractC0899Iq0.d.a(AbstractC6392nk2.m(AbstractC6392nk2.i(AbstractC6552oM.Q(arrayListC0, " . ", null, null, null, 62))))) {
            int size2 = arrayListS.size();
            int i3 = 0;
            while (true) {
                Set set2 = C3450cl1.d;
                Set set3 = C3450cl1.c;
                if (i3 >= size2) {
                    ArrayList arrayListB2 = C3450cl1.b(str);
                    for (Object obj3 : arrayListB2) {
                        if (!C3450cl1.n.contains((String) obj3)) {
                            obj2 = obj3;
                            break;
                        }
                    }
                    String str7 = (String) obj2;
                    if (str7 == null) {
                        String str8 = (String) AbstractC6552oM.K(arrayListB2);
                        if (str8 != null) {
                            str6 = str8;
                        }
                    } else {
                        str6 = str7;
                    }
                    int i4 = 7;
                    if (str6.length() == 0) {
                        c3183bl1 = new C3183bl1(7);
                    } else {
                        boolean z3 = false;
                        boolean z4 = false;
                        for (List list : arrayList2) {
                            int size3 = list.size();
                            for (int i5 = 0; i5 < size3; i5++) {
                                Map map = AbstractC6392nk2.a;
                                if (AbstractC6392nk2.h(str6, Collections.singletonList(list.get(i5)))) {
                                    int i6 = i5 + 1;
                                    while (AbstractC6552oM.B(C3450cl1.l, AbstractC6552oM.L(i6, list))) {
                                        i6++;
                                    }
                                    if (!AbstractC6552oM.B(C3450cl1.k, AbstractC6552oM.L(i6, list)) && !AbstractC6552oM.B(C3450cl1.m, AbstractC6552oM.L(i5 - 1, list))) {
                                        Iterable iterableE = AbstractC6820pM.e(list);
                                        if (!(iterableE instanceof Collection) || !((Collection) iterableE).isEmpty()) {
                                            YB0 it3 = iterableE.iterator();
                                            while (true) {
                                                if (it3.Q) {
                                                    int iA = it3.a();
                                                    if (set.contains(list.get(iA))) {
                                                        int i7 = iA - 1;
                                                        if (AbstractC6552oM.B(set3, AbstractC6552oM.L(i7, list)) || AbstractC6552oM.B(set2, AbstractC6552oM.L(i7, list))) {
                                                            break;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        return new C3183bl1(5);
                                    }
                                    z3 = true;
                                    z4 = true;
                                }
                            }
                        }
                        if (z3 && z4) {
                            i4 = 6;
                        }
                        c3183bl1 = new C3183bl1(i4);
                    }
                    return c3183bl1;
                }
                String str9 = (String) arrayListS.get(i3);
                if (!set.contains(str9) || ((str4 = (String) AbstractC6552oM.L(i3 - 1, arrayListS)) != null && (set3.contains(str4) || set2.contains(str4)))) {
                    boolean zB = AbstractC2894ag3.b(str9, "main");
                    Set set4 = C3450cl1.j;
                    if (zB || AbstractC2894ag3.b(str9, "mai")) {
                        for (int i8 = 1; i8 < 3; i8++) {
                            if (AbstractC6552oM.B(C3450cl1.h, AbstractC6552oM.L(i3 + i8 + 1, arrayListS))) {
                                Iterable zb0 = new ZB0(1, i8, 1);
                                if (!(zb0 instanceof Collection) || !((Collection) zb0).isEmpty()) {
                                    YB0 it4 = zb0.iterator();
                                    do {
                                        if (it4.Q) {
                                        }
                                    } while (!set4.contains(arrayListS.get(it4.a() + i3)));
                                }
                            }
                        }
                        if (AbstractC2894ag3.b(str9, "i")) {
                            i = i3 + 1;
                            if ((AbstractC2894ag3.b(AbstractC6552oM.L(i, arrayListS), "am") && !AbstractC2894ag3.b(AbstractC6552oM.L(i, arrayListS), "m")) || (str3 = (String) AbstractC6552oM.L(i3 + 2, arrayListS)) == null || set4.contains(str3)) {
                                if (AbstractC2894ag3.b(str9, "bol") || !AbstractC6552oM.B(C3450cl1.i, AbstractC6552oM.L(i3 + 1, arrayListS)) || (str2 = (String) AbstractC6552oM.L(i3 - 1, arrayListS)) == null || set4.contains(str2)) {
                                    i3++;
                                }
                            }
                        } else {
                            if (AbstractC2894ag3.b(str9, "bol")) {
                            }
                            i3++;
                        }
                    } else if (AbstractC2894ag3.b(str9, "i")) {
                        i = i3 + 1;
                        if (AbstractC2894ag3.b(AbstractC6552oM.L(i, arrayListS), "am")) {
                        }
                    } else {
                        if (AbstractC2894ag3.b(str9, "bol")) {
                        }
                        i3++;
                    }
                }
            }
        }
        return new C3183bl1(4);
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        return this.c;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.InterfaceC3035bC2
    public final Object b(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C3330cJ2 c3330cJ2;
        String strJ;
        C3598dJ2 c3598dJ2;
        ZI2 zi2;
        if (interfaceC4174fU instanceof C3330cJ2) {
            c3330cJ2 = (C3330cJ2) interfaceC4174fU;
            int i = c3330cJ2.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3330cJ2.V = i - Integer.MIN_VALUE;
            } else {
                c3330cJ2 = new C3330cJ2(this, interfaceC4174fU);
            }
        } else {
            c3330cJ2 = new C3330cJ2(this, interfaceC4174fU);
        }
        Object objD = c3330cJ2.T;
        XU xu = XU.O;
        int i2 = c3330cJ2.V;
        if (i2 != 0) {
            if (i2 == 1) {
                strJ = c3330cJ2.S;
                c3598dJ2 = (C3598dJ2) c3330cJ2.R;
                Gg3.i(objD);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                zi2 = (ZI2) c3330cJ2.R;
                Gg3.i(objD);
            }
            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Naam save ho gaya: ", ((XI2) zi2).a, ". Ab se isi naam se bulao."), true);
        }
        Gg3.i(objD);
        if (!AbstractC2894ag3.b(str, "set_user_name")) {
            return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("Unknown tool: ", str), false);
        }
        strJ = AbstractC0094Ax.j("name", jSONObject);
        if (strJ.length() == 0 || strJ.length() > 30) {
            return AbstractC0094Ax.r("success", "message", "Naam khaali ya bahut lamba hai — user se seedha ek naam pucho.", false);
        }
        String strD = UH0.d(UH0.a, 0L, 3);
        if (AbstractC0899Iq0.a(strD)) {
            Map map = AbstractC6392nk2.a;
            if (strD == null) {
                strD = "";
            }
            if (!AbstractC0899Iq0.d.a(AbstractC6392nk2.m(AbstractC6392nk2.i(strD)))) {
                AbstractC3806e6.c("NAME set_user_name refused: the user's words name the assistant");
                JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "Ye naam ('" + strJ + "') user ne TUMHARA rakha hai, apna nahi - isliye user ka naam NAHI badla, kuch save nahi hua. Tumhara naam badalne ka tool alag hai: run_tool(tool=\"maya_settings\", args_json='{\"action\":\"set\",\"key\":\"assistant_name\",\"value\":\"" + strJ + "\"}'). ABHI wahi chalao aur uska result batao. (User ne sach me apna naam bataya tha to ek baar pooch lo 'aapka naam?' aur phir ye tool chalao.)", false);
                if (!AbstractC8011tn2.o("needs_input")) {
                    jSONObjectR.put("_reason", "needs_input");
                }
                return jSONObjectR;
            }
        }
        c3330cJ2.R = this;
        c3330cJ2.S = strJ;
        c3330cJ2.V = 1;
        objD = d(strJ, c3330cJ2);
        if (objD == xu) {
            return xu;
        }
        c3598dJ2 = this;
        if (!AbstractC6079mb1.a(((C3183bl1) objD).a)) {
            C3450cl1 c3450cl1 = C3450cl1.a;
            JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Naam save NAHI hua: user ne ye naam ('", strJ, "') bola hi nahi, isliye user ka naam waisa hi hai jaisa tha. User ko ye mat batao ki naam badla ya badal rahi ho. Agar sach me naam chahiye to ek baar pooch lo 'aapka naam?' aur jawab milne par hi ye tool dobara chalao; warna baat wahin se jaari rakho."), false);
            if (!AbstractC8011tn2.o("needs_input")) {
                jSONObjectR2.put("_reason", "needs_input");
            }
            return jSONObjectR2;
        }
        S72 s72D = S72.g.d(c3598dJ2.a);
        Map map2 = AbstractC2795aJ2.a;
        ZI2 zi2A = AbstractC2795aJ2.a(strJ, AbstractC6822pM1.a("ownerMode"));
        if (zi2A.equals(YI2.a)) {
            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", strJ, "' naam reserved hai — ye Maya ke creator ka naam hai aur sirf unke apne phone pe set ho sakta hai. Pyaar se bolo ki ye naam nahi rakh sakti, aur koi aur naam ya nickname pucho. Isko yaad me bhi mat likho."), false);
        }
        if (!(zi2A instanceof XI2)) {
            throw new C6288nN();
        }
        c3330cJ2.R = zi2A;
        c3330cJ2.S = null;
        c3330cJ2.V = 2;
        if (s72D.S(((XI2) zi2A).a, c3330cJ2) == xu) {
            return xu;
        }
        zi2 = zi2A;
        return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Naam save ho gaya: ", ((XI2) zi2).a, ". Ab se isi naam se bulao."), true);
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List c() {
        return Collections.singletonList(C7854tC2.a("set_user_name"));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x005a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:22:0x006f  */
    /* JADX WARN: Code duplicated, block: B:23:0x0072  */
    /* JADX WARN: Code duplicated, block: B:26:0x0088  */
    /* JADX WARN: Code duplicated, block: B:28:0x0099 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x009a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x009a -> B:30:0x009c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object d(java.lang.String r20, defpackage.InterfaceC4174fU r21) {
        /*
            Method dump skipped, instruction units count: 248
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C3598dJ2.d(java.lang.String, fU):java.lang.Object");
    }
}
