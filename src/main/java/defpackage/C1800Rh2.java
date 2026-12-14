package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: Rh2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1800Rh2 {
    public static final Set a = B52.i("preference", "project");
    public static final Set b = B52.i("password", "otp", "pin", "card", "cvv", "upi", "account", "bank", "salary", "loan", "emi", "rent", "paisa", "paise", "rupees", "lakh", "crore", "address", "phone", "number", "email", "gmail", "flat", "house", "colony", "pincode", "aadhaar", "aadhar", "pan", "wife", "husband", "girlfriend", "boyfriend", "mummy", "papa", "mother", "father", "sister", "brother", "beti", "beta", "biwi", "gf", "bf", "doctor", "medicine", "tablet", "surgery", "hospital", "depression", "anxiety", "fight", "ladai", "problem");
    public static final List c = AbstractC6820pM.i(new C5911ly1(new C1696Qh2("fitness", "discipline and showing up every day"), AbstractC6820pM.i("gym", "workout", "fitness", "running", "run", "yoga", "exercise", "cardio", "protein", "weights", "kasrat")), new C5911ly1(new C1696Qh2("study", "focus and steady preparation"), AbstractC6820pM.i("study", "exam", "padhai", "college", "upsc", "neet", "jee", "semester", "notes", "syllabus")), new C5911ly1(new C1696Qh2("coding", "building things and solving hard problems"), AbstractC6820pM.i("coding", "code", "programming", "developer", "app", "python", "kotlin", "android", "javascript", "project")), new C5911ly1(new C1696Qh2("business", "patience and long-term thinking"), AbstractC6820pM.i("business", "startup", "shop", "dukaan", "trading", "stocks", "market", "client", "freelance")), new C5911ly1(new C1696Qh2("music", "expression and finding your own voice"), AbstractC6820pM.i("music", "gaana", "song", "guitar", "singing", "sangeet")), new C5911ly1(new C1696Qh2("cricket", "practice, teamwork and comebacks"), AbstractC6820pM.i("cricket", "football", "sports", "match", "khel", "kabaddi")), new C5911ly1(new C1696Qh2("travel", "curiosity and seeing the world"), AbstractC6820pM.i("travel", "trip", "ghumna", "mountains", "trek", "bike ride")), new C5911ly1(new C1696Qh2("food", "simple pleasures and taking care of yourself"), AbstractC6820pM.i("cooking", "khana", "recipe", "chai", "coffee", "food")), new C5911ly1(new C1696Qh2("photography", "noticing what others walk past"), AbstractC6820pM.i("photo", "photography", "camera", "editing", "reels")));
    public static final C1696Qh2 d = new C1696Qh2("general", "quiet motivation for an ordinary working day");

    public static String a(C1696Qh2 c1696Qh2) {
        return NK.h(AbstractC2868ab2.b("Write ONE short original motivational line in ", "Hinglish", ", about "), c1696Qh2.b, ". Two lines maximum, under 90 characters total. Plain words, no hashtags, no emoji, no quotation marks, no author name. It must read like something a real person would put on their story, not like a greeting card.");
    }

    public static C1696Qh2 b(int i, List list) {
        List listSingletonList;
        C1696Qh2 c1696Qh2;
        boolean z;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1592Ph2 c1592Ph2 = (C1592Ph2) it.next();
            if (a.contains(c1592Ph2.b)) {
                String str = c1592Ph2.a;
                Set setC = c(str);
                if (!(setC instanceof Collection) || !setC.isEmpty()) {
                    Iterator it2 = setC.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (b.contains((String) it2.next())) {
                            }
                        }
                    }
                }
                Set setC2 = c(str);
                Iterator it3 = c.iterator();
                do {
                    if (!it3.hasNext()) {
                        c1696Qh2 = null;
                        break;
                    }
                    C5911ly1 c5911ly1 = (C5911ly1) it3.next();
                    c1696Qh2 = (C1696Qh2) c5911ly1.O;
                    List list2 = (List) c5911ly1.P;
                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                        Iterator it4 = list2.iterator();
                        while (true) {
                            if (!it4.hasNext()) {
                                z = false;
                                break;
                            }
                            String str2 = (String) it4.next();
                            if (AbstractC5868ln2.y(str2, ' ') ? AbstractC5868ln2.x(str.toLowerCase(Locale.ROOT), str2, false) : setC2.contains(str2)) {
                                z = true;
                                break;
                            }
                        }
                    } else {
                        z = false;
                        break;
                        break;
                    }
                } while (!z);
                if (c1696Qh2 != null) {
                    Integer num = (Integer) linkedHashMap.get(c1696Qh2);
                    if (num == null) {
                        num = 0;
                    }
                    linkedHashMap.put(c1696Qh2, Integer.valueOf(num.intValue() + 1));
                }
            }
        }
        boolean zIsEmpty = linkedHashMap.isEmpty();
        C1696Qh2 c1696Qh3 = d;
        if (zIsEmpty) {
            listSingletonList = Collections.singletonList(c1696Qh3);
        } else {
            List listL0 = AbstractC6552oM.l0(AbstractC6552oM.k0(linkedHashMap.entrySet(), new O92(3)), 5);
            ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listL0, 10));
            Iterator it5 = listL0.iterator();
            while (it5.hasNext()) {
                arrayList.add((C1696Qh2) ((Map.Entry) it5.next()).getKey());
            }
            listSingletonList = arrayList;
        }
        return listSingletonList.isEmpty() ? c1696Qh3 : (C1696Qh2) listSingletonList.get(Math.floorMod(i, listSingletonList.size()));
    }

    public static Set c(String str) {
        List listO = AbstractC0094Ax.o("[^\\p{L}\\p{Nd}]+", 0, str.toLowerCase(Locale.ROOT));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listO) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return AbstractC6552oM.t0(arrayList);
    }
}
