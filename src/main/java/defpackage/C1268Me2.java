package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: renamed from: Me2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1268Me2 implements InterfaceC3035bC2 {
    public static final Set c = B52.i("smart_home_control", "smart_home_query", "smart_home_list");
    public final C0853Ie2 a;
    public final List b = AbstractC6820pM.i("smart_home_control", "smart_home_query", "smart_home_list");

    public C1268Me2(Context context) {
        this.a = C0853Ie2.I.o(context);
    }

    public static String e(long j) {
        String str;
        if (j < 90) {
            str = " second";
        } else {
            if (j >= 5400) {
                return String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(j / 3600.0d)}, 1)).concat(" ghante");
            }
            j = (j + ((long) 30)) / ((long) 60);
            str = " minute";
        }
        return AbstractC1329Mu.f(j, str);
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        return this.b;
    }

    @Override // defpackage.InterfaceC3035bC2
    public final Object b(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        int iHashCode = str.hashCode();
        if (iHashCode != -220180216) {
            if (iHashCode != -204081997) {
                if (iHashCode == 1769309598 && str.equals("smart_home_query")) {
                    return g(jSONObject.optString("target"), interfaceC4174fU);
                }
            } else if (str.equals("smart_home_control")) {
                String strOptString = jSONObject.optString("target");
                String strOptString2 = jSONObject.optString("action", "toggle");
                Double d = new Double(jSONObject.optDouble("interval_sec", 0.0d));
                if (!(!Double.isNaN(d.doubleValue()))) {
                    d = null;
                }
                double dDoubleValue = d != null ? d.doubleValue() : 0.0d;
                Double d2 = new Double(jSONObject.optDouble("delay_sec", 0.0d));
                Double d3 = Double.isNaN(d2.doubleValue()) ^ true ? d2 : null;
                return d(strOptString, strOptString2, dDoubleValue, d3 != null ? d3.doubleValue() : 0.0d, jSONObject.optInt("times", 3), interfaceC4174fU);
            }
        } else if (str.equals("smart_home_list")) {
            return f(interfaceC4174fU);
        }
        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List c() {
        return AbstractC6820pM.i(C7854tC2.a("smart_home_control"), C7854tC2.a("smart_home_query"), C7854tC2.a("smart_home_list"));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:178:0x0362  */
    /* JADX WARN: Code duplicated, block: B:181:0x036c  */
    /* JADX WARN: Code duplicated, block: B:184:0x0382 A[LOOP:22: B:179:0x0366->B:184:0x0382, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:324:0x0706  */
    /* JADX WARN: Code duplicated, block: B:326:0x072a  */
    /* JADX WARN: Code duplicated, block: B:328:0x0733  */
    /* JADX WARN: Code duplicated, block: B:330:0x0760 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:331:0x0761  */
    /* JADX WARN: Code duplicated, block: B:334:0x0772  */
    /* JADX WARN: Code duplicated, block: B:335:0x078b  */
    /* JADX WARN: Code duplicated, block: B:337:0x078f  */
    /* JADX WARN: Code duplicated, block: B:338:0x07a0  */
    /* JADX WARN: Code duplicated, block: B:340:0x07b5  */
    /* JADX WARN: Code duplicated, block: B:342:0x07bd  */
    /* JADX WARN: Code duplicated, block: B:343:0x07c0  */
    /* JADX WARN: Code duplicated, block: B:345:0x07c8  */
    /* JADX WARN: Code duplicated, block: B:346:0x07ca  */
    /* JADX WARN: Code duplicated, block: B:349:0x07d2  */
    /* JADX WARN: Code duplicated, block: B:34:0x00db  */
    /* JADX WARN: Code duplicated, block: B:350:0x07f8  */
    /* JADX WARN: Code duplicated, block: B:352:0x0800  */
    /* JADX WARN: Code duplicated, block: B:357:0x082e  */
    /* JADX WARN: Code duplicated, block: B:359:0x0834  */
    /* JADX WARN: Code duplicated, block: B:362:0x0840  */
    /* JADX WARN: Code duplicated, block: B:364:0x0846  */
    /* JADX WARN: Code duplicated, block: B:367:0x0852  */
    /* JADX WARN: Code duplicated, block: B:369:0x0858  */
    /* JADX WARN: Code duplicated, block: B:372:0x0863  */
    /* JADX WARN: Code duplicated, block: B:374:0x0869  */
    /* JADX WARN: Code duplicated, block: B:377:0x0874  */
    /* JADX WARN: Code duplicated, block: B:379:0x087a  */
    /* JADX WARN: Code duplicated, block: B:382:0x0885  */
    /* JADX WARN: Code duplicated, block: B:384:0x088b  */
    /* JADX WARN: Code duplicated, block: B:387:0x0896  */
    /* JADX WARN: Code duplicated, block: B:389:0x089c  */
    /* JADX WARN: Code duplicated, block: B:392:0x08a7  */
    /* JADX WARN: Code duplicated, block: B:394:0x08ad  */
    /* JADX WARN: Code duplicated, block: B:397:0x08b8  */
    /* JADX WARN: Code duplicated, block: B:39:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:401:0x08cd  */
    /* JADX WARN: Code duplicated, block: B:402:0x08d1  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:45:0x0102  */
    /* JADX WARN: Code duplicated, block: B:489:0x0bbd  */
    /* JADX WARN: Code duplicated, block: B:50:0x0118  */
    /* JADX WARN: Code duplicated, block: B:53:0x011f  */
    /* JADX WARN: Code duplicated, block: B:556:0x035f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:557:0x0380 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:560:0x0184 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:561:0x0182 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:562:? A[LOOP:24: B:76:0x016f->B:562:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:563:0x015e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:564:0x015c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:565:? A[LOOP:25: B:65:0x0149->B:565:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:566:0x0138 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:567:0x0136 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:568:? A[LOOP:26: B:54:0x0123->B:568:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:569:0x0112 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x0129  */
    /* JADX WARN: Code duplicated, block: B:570:0x010f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:571:? A[LOOP:27: B:43:0x00fc->B:571:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:572:0x00eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:573:0x00e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:574:? A[LOOP:28: B:32:0x00d5->B:574:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:582:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x013e  */
    /* JADX WARN: Code duplicated, block: B:64:0x0145  */
    /* JADX WARN: Code duplicated, block: B:67:0x014f  */
    /* JADX WARN: Code duplicated, block: B:72:0x0164  */
    /* JADX WARN: Code duplicated, block: B:75:0x016b  */
    /* JADX WARN: Code duplicated, block: B:78:0x0175  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:331:0x0761 -> B:332:0x076c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object d(java.lang.String r38, java.lang.String r39, double r40, double r42, int r44, defpackage.InterfaceC4174fU r45) {
        /*
            Method dump skipped, instruction units count: 3142
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C1268Me2.d(java.lang.String, java.lang.String, double, double, int, fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(InterfaceC4174fU interfaceC4174fU) {
        C1061Ke2 c1061Ke2;
        C1268Me2 c1268Me2;
        List<C5286jd2> list;
        if (interfaceC4174fU instanceof C1061Ke2) {
            c1061Ke2 = (C1061Ke2) interfaceC4174fU;
            int i = c1061Ke2.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c1061Ke2.V = i - Integer.MIN_VALUE;
            } else {
                c1061Ke2 = new C1061Ke2(this, interfaceC4174fU);
            }
        } else {
            c1061Ke2 = new C1061Ke2(this, interfaceC4174fU);
        }
        Object objC = c1061Ke2.T;
        XU xu = XU.O;
        int i2 = c1061Ke2.V;
        if (i2 == 0) {
            Gg3.i(objC);
            C0853Ie2 c0853Ie2 = this.a;
            List list2 = (List) c0853Ie2.j.O.getValue();
            if (list2.isEmpty()) {
                return AbstractC0094Ax.r("success", "message", "Is phone se abhi koi Maya Home box juda nahi hai, isliye light, fan ya plug main on/off nahi kar sakti. Ye kharabi nahi hai, box add karna baaki hai. Box jodne ka tareeka: app ka side menu kholo, 'Maya Home' pe jao, box ki power on karo aur Scan wala button dabao (phone aur box ek hi WiFi pe hon), ya Bluetooth se add karne wala button dabao (WiFi nahi chahiye). User ne TV ya AC kaha ho to sach batao: unhe remote (IR) ki tarah main nahi chala sakti, box ke plug se sirf unki power on/off hoti hai. User ko yahi seedha batao, aur box judne tak ye dobara mat chalao.", true);
            }
            ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((C5286jd2) it.next()).a);
            }
            c1061Ke2.R = this;
            c1061Ke2.S = list2;
            c1061Ke2.V = 1;
            objC = c0853Ie2.C(arrayList, 8000L, c1061Ke2);
            if (objC == xu) {
                return xu;
            }
            c1268Me2 = this;
            list = list2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = c1061Ke2.S;
            c1268Me2 = c1061Ke2.R;
            Gg3.i(objC);
        }
        Map map = (Map) objC;
        boolean zF = c1268Me2.a.F();
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(list, 10));
        for (C5286jd2 c5286jd2 : list) {
            String str = map.containsKey(c5286jd2.a) ? "online" : !zF ? "pata nahi (WiFi pe nahi ho)" : "offline";
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : c5286jd2.m) {
                C5020id2 c5020id2 = (C5020id2) obj;
                if (c5020id2.g && (!AbstractC8011tn2.o(c5020id2.d))) {
                    arrayList3.add(obj);
                }
            }
            String strQ = AbstractC6552oM.Q(arrayList3, ", ", null, null, C5395k22.p0, 30);
            if (AbstractC8011tn2.o(strQ)) {
                strQ = "(koi label nahi)";
            }
            arrayList2.add(AbstractC1258Mc0.k(c5286jd2.b(), " [", str, "]: ", strQ));
        }
        return AbstractC0094Ax.r("success", "message", "Saved devices:\n".concat(AbstractC6552oM.Q(arrayList2, "\n", null, null, null, 62)), true);
    }

    /* JADX WARN: Code duplicated, block: B:121:0x02db  */
    /* JADX WARN: Code duplicated, block: B:123:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:124:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:126:0x0300  */
    /* JADX WARN: Code duplicated, block: B:127:0x0316  */
    /* JADX WARN: Code duplicated, block: B:130:0x0333  */
    /* JADX WARN: Code duplicated, block: B:151:0x039c  */
    /* JADX WARN: Code duplicated, block: B:154:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:169:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:170:0x0413  */
    /* JADX WARN: Code duplicated, block: B:223:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Instruction removed from duplicated block: B:169:0x03f1, please report this as an issue */
    public final Object g(String str, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C1165Le2 c1165Le2;
        int i;
        List<C5286jd2> list;
        C1268Me2 c1268Me2;
        InterfaceC0745Hd2 c0433Ed2;
        int i2;
        Set set;
        InterfaceC0745Hd2 interfaceC0745Hd2;
        C1268Me2 c1268Me3;
        Map map;
        String str2;
        JSONObject jSONObjectR;
        Map map2;
        String str3;
        String str4;
        if (interfaceC4174fU instanceof C1165Le2) {
            c1165Le2 = (C1165Le2) interfaceC4174fU;
            int i3 = c1165Le2.V;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c1165Le2.V = i3 - Integer.MIN_VALUE;
            } else {
                c1165Le2 = new C1165Le2(this, interfaceC4174fU);
            }
        } else {
            c1165Le2 = new C1165Le2(this, interfaceC4174fU);
        }
        Object obj = c1165Le2.T;
        XU xu = XU.O;
        int i4 = c1165Le2.V;
        if (i4 != 0) {
            if (i4 == 1) {
                interfaceC0745Hd2 = (InterfaceC0745Hd2) c1165Le2.S;
                c1268Me3 = c1165Le2.R;
                Gg3.i(obj);
                map = (Map) obj;
                if (map != null || (str2 = (String) map.get(new Integer(((C0641Gd2) interfaceC0745Hd2).b.b))) == null) {
                    str2 = ((C0641Gd2) interfaceC0745Hd2).b.f;
                }
                if (map != null) {
                    return AbstractC0094Ax.r("success", "message", AbstractC7055qD2.k(((C0641Gd2) interfaceC0745Hd2).b.d, " abhi ", str2, " hai."), true);
                }
                if (!c1268Me3.a.F()) {
                    return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("Ghar ke WiFi pe nahi ho, isliye live state nahi padh payi — ", ((C0641Gd2) interfaceC0745Hd2).b.d, " last time ", str2, " tha. On/off karna ho to bol do, wo cloud se ho jayega."), true);
                }
                jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC7055qD2.k(((C0641Gd2) interfaceC0745Hd2).b.d, " reachable nahi hai (last known: ", str2, ") — device ka power aur WiFi check karo."), false);
                if (AbstractC8011tn2.o("unreachable")) {
                    return jSONObjectR;
                }
                jSONObjectR.put("_reason", "unreachable");
                return jSONObjectR;
            }
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) c1165Le2.S;
            c1268Me2 = c1165Le2.R;
            Gg3.i(obj);
            i = 0;
            map2 = (Map) obj;
            int i5 = i;
            for (C5286jd2 c5286jd2 : list) {
                Map map3 = (Map) map2.get(c5286jd2.a);
                for (C5020id2 c5020id2 : c5286jd2.m) {
                    if (!c5020id2.g && !AbstractC8011tn2.o(c5020id2.d)) {
                        i++;
                        if (map3 == null || (str4 = (String) map3.get(new Integer(c5020id2.b))) == null) {
                            str4 = c5020id2.f;
                        }
                        if (AbstractC2894ag3.b(str4, "on")) {
                            i5++;
                        }
                    }
                }
            }
            if (c1268Me2.a.F()) {
                str3 = list.size() + " me se " + map2.size() + " reachable hain.";
            } else {
                str3 = "Ghar ke WiFi pe nahi ho, to ye last known hai — live nahi.";
            }
            return AbstractC0094Ax.r("success", "message", i5 + " device on hain (total " + i + " labelled), " + str3, true);
        }
        Gg3.i(obj);
        boolean z = !AbstractC8011tn2.o(str);
        C0853Ie2 c0853Ie2 = this.a;
        if (!z) {
            i = 0;
            List list2 = (List) c0853Ie2.j.O.getValue();
            if (list2.isEmpty()) {
                return AbstractC0094Ax.r("success", "message", "Is phone se abhi koi Maya Home box juda nahi hai, isliye light, fan ya plug main on/off nahi kar sakti. Ye kharabi nahi hai, box add karna baaki hai. Box jodne ka tareeka: app ka side menu kholo, 'Maya Home' pe jao, box ki power on karo aur Scan wala button dabao (phone aur box ek hi WiFi pe hon), ya Bluetooth se add karne wala button dabao (WiFi nahi chahiye). User ne TV ya AC kaha ho to sach batao: unhe remote (IR) ki tarah main nahi chala sakti, box ke plug se sirf unki power on/off hoti hai. User ko yahi seedha batao, aur box judne tak ye dobara mat chalao.", true);
            }
            ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((C5286jd2) it.next()).a);
            }
            c1165Le2.R = this;
            c1165Le2.S = list2;
            c1165Le2.V = 2;
            Object objC = c0853Ie2.C(arrayList, 8000L, c1165Le2);
            if (objC == xu) {
                return xu;
            }
            list = list2;
            obj = objC;
            c1268Me2 = this;
            map2 = (Map) obj;
            int i6 = i;
            while (r4.hasNext()) {
                Map map4 = (Map) map2.get(c5286jd2.a);
                while (r7.hasNext()) {
                    if (!c5020id2.g) {
                    }
                }
            }
            if (c1268Me2.a.F()) {
                str3 = list.size() + " me se " + map2.size() + " reachable hain.";
            } else {
                str3 = "Ghar ke WiFi pe nahi ho, to ye last known hai — live nahi.";
            }
            return AbstractC0094Ax.r("success", "message", i6 + " device on hain (total " + i + " labelled), " + str3, true);
        }
        c0853Ie2.getClass();
        Set setQ = C0853Ie2.Q(str);
        boolean zIsEmpty = setQ.isEmpty();
        C0537Fd2 c0537Fd2 = C0537Fd2.a;
        if (zIsEmpty) {
            c0433Ed2 = c0537Fd2;
        } else {
            C3348cO0 c3348cO0 = new C3348cO0();
            Iterator it2 = c0853Ie2.b.b().iterator();
            while (it2.hasNext()) {
                C5286jd2 c5286jd3 = (C5286jd2) it2.next();
                for (C5020id2 c5020id3 : c5286jd3.m) {
                    if (c5020id3.g) {
                        String str5 = c5020id3.d;
                        if (AbstractC8011tn2.o(str5)) {
                            continue;
                        } else {
                            C0537Fd2 c0537Fd3 = c0537Fd2;
                            Iterator it3 = it2;
                            List listI = AbstractC6820pM.i(str5, c5020id3.e, c5286jd3.d, c5286jd3.b());
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj2 : listI) {
                                if (!AbstractC8011tn2.o((String) obj2)) {
                                    arrayList2.add(obj2);
                                }
                            }
                            Set setQ2 = C0853Ie2.Q(AbstractC6552oM.Q(arrayList2, " ", null, null, null, 62));
                            Set<String> set2 = setQ;
                            if ((set2 instanceof Collection) && set2.isEmpty()) {
                                set = setQ;
                                i2 = 0;
                            } else {
                                i2 = 0;
                                for (String str6 : set2) {
                                    Set set3 = setQ;
                                    Set set4 = setQ2;
                                    Set set5 = setQ2;
                                    if (!(set4 instanceof Collection) || !set4.isEmpty()) {
                                        Iterator it4 = set4.iterator();
                                        while (true) {
                                            if (it4.hasNext()) {
                                                String str7 = (String) it4.next();
                                                if (!AbstractC2894ag3.b(str7, str6)) {
                                                    Iterator it5 = it4;
                                                    if (!AbstractC5868ln2.x(str7, str6, false) && !AbstractC5868ln2.x(str6, str7, false)) {
                                                        it4 = it5;
                                                    }
                                                }
                                                i2++;
                                                if (i2 < 0) {
                                                    AbstractC6820pM.p();
                                                    throw null;
                                                }
                                            } else {
                                                continue;
                                            }
                                        }
                                    }
                                    setQ = set3;
                                    setQ2 = set5;
                                }
                                set = setQ;
                            }
                            if (i2 > 0) {
                                c3348cO0.add(new C7866tF2(c5286jd3, c5020id3, Integer.valueOf(i2)));
                            }
                            c0537Fd2 = c0537Fd3;
                            it2 = it3;
                            setQ = set;
                        }
                    }
                }
            }
            C0537Fd2 c0537Fd4 = c0537Fd2;
            C3348cO0 c3348cO0C = AbstractC6820pM.c(c3348cO0);
            if (c3348cO0C.isEmpty()) {
                c0433Ed2 = c0537Fd4;
            } else {
                C2042Tq0 c2042Tq0 = (C2042Tq0) c3348cO0C.listIterator(0);
                if (!c2042Tq0.hasNext()) {
                    throw new NoSuchElementException();
                }
                int iIntValue = ((Number) ((C7866tF2) c2042Tq0.next()).Q).intValue();
                while (c2042Tq0.hasNext()) {
                    int iIntValue2 = ((Number) ((C7866tF2) c2042Tq0.next()).Q).intValue();
                    if (iIntValue < iIntValue2) {
                        iIntValue = iIntValue2;
                    }
                }
                ArrayList<C7866tF2> arrayList3 = new ArrayList();
                ListIterator listIterator = c3348cO0C.listIterator(0);
                while (true) {
                    C2042Tq0 c2042Tq1 = (C2042Tq0) listIterator;
                    if (!c2042Tq1.hasNext()) {
                        break;
                    }
                    Object next = c2042Tq1.next();
                    if (((Number) ((C7866tF2) next).Q).intValue() == iIntValue) {
                        arrayList3.add(next);
                    }
                }
                if (arrayList3.size() == 1) {
                    c0433Ed2 = new C0641Gd2((C5286jd2) ((C7866tF2) arrayList3.get(0)).O, (C5020id2) ((C7866tF2) arrayList3.get(0)).P);
                } else {
                    ArrayList arrayList4 = new ArrayList(AbstractC7088qM.r(arrayList3, 10));
                    for (C7866tF2 c7866tF2 : arrayList3) {
                        arrayList4.add(new C5911ly1(c7866tF2.O, c7866tF2.P));
                    }
                    c0433Ed2 = new C0433Ed2(arrayList4);
                }
            }
        }
        if (c0433Ed2 instanceof C0537Fd2) {
            if (((List) c0853Ie2.j.O.getValue()).isEmpty()) {
                return AbstractC1743Qt1.a();
            }
            JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", str, "' naam ka koi device nahi mila. Dashboard (Maya Home) me label check karo."), false);
            if (AbstractC8011tn2.o("not_found")) {
                return jSONObjectR2;
            }
            jSONObjectR2.put("_reason", "not_found");
            return jSONObjectR2;
        }
        if (c0433Ed2 instanceof C0433Ed2) {
            JSONObject jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Ek se zyada match: ", AbstractC6552oM.Q(((C0433Ed2) c0433Ed2).a, ", ", null, null, C5395k22.q0, 30), ". Konsa wala?"), false);
            if (AbstractC8011tn2.o("ambiguous")) {
                return jSONObjectR3;
            }
            jSONObjectR3.put("_reason", "ambiguous");
            return jSONObjectR3;
        }
        if (!(c0433Ed2 instanceof C0641Gd2)) {
            throw new C6288nN();
        }
        String str8 = ((C0641Gd2) c0433Ed2).a.a;
        c1165Le2.R = this;
        c1165Le2.S = c0433Ed2;
        c1165Le2.V = 1;
        Object objB = c0853Ie2.B(str8, c1165Le2);
        if (objB == xu) {
            return xu;
        }
        interfaceC0745Hd2 = c0433Ed2;
        obj = objB;
        c1268Me3 = this;
        map = (Map) obj;
        if (map != null) {
            str2 = ((C0641Gd2) interfaceC0745Hd2).b.f;
        } else {
            str2 = ((C0641Gd2) interfaceC0745Hd2).b.f;
        }
        if (map != null) {
            return AbstractC0094Ax.r("success", "message", AbstractC7055qD2.k(((C0641Gd2) interfaceC0745Hd2).b.d, " abhi ", str2, " hai."), true);
        }
        if (!c1268Me3.a.F()) {
            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("Ghar ke WiFi pe nahi ho, isliye live state nahi padh payi — ", ((C0641Gd2) interfaceC0745Hd2).b.d, " last time ", str2, " tha. On/off karna ho to bol do, wo cloud se ho jayega."), true);
        }
        jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC7055qD2.k(((C0641Gd2) interfaceC0745Hd2).b.d, " reachable nahi hai (last known: ", str2, ") — device ka power aur WiFi check karo."), false);
        if (AbstractC8011tn2.o("unreachable")) {
            return jSONObjectR;
        }
        jSONObjectR.put("_reason", "unreachable");
        return jSONObjectR;
    }
}
