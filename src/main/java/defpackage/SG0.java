package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class SG0 {
    public static final HashSet a;
    public static final Set b;
    public static final Set c;

    static {
        HashSet hashSetB = b("user users यूज़र");
        a = hashSetB;
        b = B52.e(b("what which who whom whose where when why how is am are was were be been do does did done my mine me i you your yours it its the a an of to in on at for about tell know please remember us we our mera meri mere mujhe mujhko maine mai main hum humara hamara humari hamari humare hamare tum tumhe tumko tumhara tumhari tumhare aap aapko aapka aapki aapke apna apni apne pata batao bata bataiye bolo bol kaunsa kaunsi kaunse konsa konsi konse kon kis kise kisne kisko kiska kiski kiske kitna kitni kitne kaisa kaisi kaise kyun kyu kahan kaha kab kya hai hain ho tha thi the ka ki ke ko se me mein par pe ne bhi toh to na nahi haan ab abhi sa si do de hu hun hoon raha rahi rahe मेरा मेरी मेरे मुझे मैंने मैं हम तुम तुम्हें तुमको आप आपको पता बताओ बता बोलो कौन कौनसा कौनसी कब कहाँ कहां क्या क्यों कितना कितनी कितने कैसे है हैं था थी थे का की के को से में पर ने भी तो ना नहीं हाँ अब अभी"), hashSetB);
        c = B52.e(b("maya maaya haan han ha hmm hm ok okay okk theek thik accha acha achha ji nahi na no yes yeah bye thanks thank shukriya sahi hello hi hey oye suno bolo chalo done good nice wah waah"), hashSetB);
    }

    public static ArrayList a(List list, int i, boolean z, InterfaceC0139Bi0 interfaceC0139Bi0) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            RG0 rg0 = (RG0) obj;
            if (!(a.contains(rg0.a) || (i >= 10 && ((double) ((Number) interfaceC0139Bi0.k(rg0.a)).intValue()) / ((double) i) > 0.4d))) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            RG0 rg1 = (RG0) obj2;
            if (!b.contains(rg1.a) && (!z || !c.contains(rg1.a))) {
                arrayList2.add(obj2);
            }
        }
        if (z) {
            return arrayList2;
        }
        if (!arrayList2.isEmpty()) {
            arrayList = arrayList2;
        }
        return arrayList;
    }

    public static HashSet b(String str) {
        List listD0 = AbstractC5868ln2.d0(str, new char[]{' '}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD0) {
            if (!AbstractC8011tn2.o((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(QA2.b(QA2.e((String) it.next())));
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList2) {
            if (((String) obj2).length() > 0) {
                arrayList3.add(obj2);
            }
        }
        return AbstractC6552oM.o0(arrayList3);
    }

    public static InterfaceC0139Bi0 c(String str, int i, InterfaceC0139Bi0 interfaceC0139Bi0, boolean z, C2650Zm0 c2650Zm0) {
        ArrayList arrayListA = a(d(str), i, z, interfaceC0139Bi0);
        if (arrayListA.isEmpty()) {
            return C0283Cs0.q0;
        }
        int iCeil = (int) Math.ceil(((double) arrayListA.size()) * 0.5d);
        if (iCeil < 1) {
            iCeil = 1;
        }
        return new C8269ul0(c2650Zm0, arrayListA, iCeil, 1);
    }

    public static List d(String str) {
        String str2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = QA2.g(QA2.e(str).toLowerCase(Locale.ROOT)).iterator();
        while (it.hasNext()) {
            String strB = QA2.b((String) it.next());
            if (strB.length() != 0 && !QA2.f.contains(strB) && !linkedHashMap.containsKey(strB)) {
                if (strB.length() < 2) {
                    int i = 0;
                    while (true) {
                        if (i < strB.length()) {
                            char cCharAt = strB.charAt(i);
                            if ('0' > cCharAt || cCharAt >= ':') {
                                str2 = null;
                            } else {
                                i++;
                            }
                        } else {
                            str2 = strB;
                        }
                    }
                } else {
                    str2 = strB;
                }
                String strF = QA2.f(strB);
                String strConcat = strF.length() >= 2 ? "#".concat(strF) : null;
                if (str2 != null || strConcat != null) {
                    linkedHashMap.put(strB, new RG0(strB, str2, strConcat));
                }
            }
        }
        return AbstractC6552oM.q0(linkedHashMap.values());
    }
}
