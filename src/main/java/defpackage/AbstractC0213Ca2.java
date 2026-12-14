package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: Ca2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0213Ca2 {
    public static final FU0 a;
    public static final Set b;
    public static final Set c;

    static {
        FU0 fu0 = new FU0();
        Iterator it = AbstractC6820pM.i("jio", "jiyo", "reliance", "rjio").iterator();
        while (it.hasNext()) {
            fu0.put((String) it.next(), "jio");
        }
        Iterator it2 = AbstractC6820pM.i("airtel", "eyaratel", "bharti", "airtl").iterator();
        while (it2.hasNext()) {
            fu0.put((String) it2.next(), "airtel");
        }
        Iterator it3 = AbstractC6820pM.i("vi", "vodafone", "vodafon", "voda", "idea", "aaidiya", "vodaidea").iterator();
        while (it3.hasNext()) {
            fu0.put((String) it3.next(), "vi");
        }
        Iterator it4 = AbstractC6820pM.i("bsnl", "cellone").iterator();
        while (it4.hasNext()) {
            fu0.put((String) it4.next(), "bsnl");
        }
        fu0.put("mtnl", "mtnl");
        a = fu0.b();
        b = B52.i("pehla", "pehli", "pehle", "pahla", "pahli", "pahle", "pahala", "pahalee", "pahale", "first", "1st", "one", "ek");
        c = B52.i("doosra", "doosri", "doosre", "dusra", "dusri", "dusre", "doosara", "doosaree", "doosare", "second", "2nd", "two", "do");
    }

    public static String a(List list) {
        String string;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            String strC = null;
            if (i < 0) {
                AbstractC6820pM.q();
                throw null;
            }
            String str = (String) obj;
            if (str != null && (string = AbstractC5868ln2.s0(str).toString()) != null) {
                if (string.length() <= 0) {
                    string = null;
                }
                if (string != null) {
                    strC = AbstractC6079mb1.c(i2, "SIM ", " = ", string);
                }
            }
            if (strC != null) {
                arrayList.add(strC);
            }
            i = i2;
        }
        return (arrayList.size() == list.size() && (arrayList.isEmpty() ^ true)) ? AbstractC6552oM.Q(arrayList, ", ", null, null, null, 62) : "";
    }

    public static ArrayList b(String str) {
        List listD0 = AbstractC5868ln2.d0(AbstractC6392nk2.m(AbstractC6392nk2.i(str)), new char[]{' '}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
