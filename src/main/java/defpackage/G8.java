package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class G8 {
    public static final G8 a = new G8();
    public static final List b = AbstractC6820pM.i(" mat ", " nahi ", " nahin ", " nahee ", " na ", " band ", " bandh ", "chhod", " chod ", "rehne d", "rahane d", "rahne d", " stop", " dont ", " don t ", " do not ", " chup", "disturb", " tang ", "pareshan", " off ", " of kar", " bas ", " naheen ", " nhi ");
    public static final List c = AbstractC6820pM.i(" bata", " bol", " suna", " padh", " parh", "inform", "announce", " khabar", " tell ", " read ");
    public static final List d = AbstractC6820pM.i("message", "messej", "mesej", "maisej", "masej", "massage", " msg", "whatsapp", "vhats", "vats", "sandesh");
    public static final List e = AbstractC6820pM.i("alert", "alart", "notif");

    public static F8 a(List list, boolean z) {
        boolean z2;
        boolean z3;
        String string = AbstractC5868ln2.s0(AbstractC6552oM.Q(list, " ", null, null, G1.k0, 30)).toString();
        if (string.length() == 0) {
            return new F8(true, 1);
        }
        String strE = AbstractC6079mb1.e(" ", string, " ");
        if (!z) {
            List list2 = b;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    if (AbstractC5868ln2.x(strE, (String) it.next(), false)) {
                        return new F8(true, 2);
                    }
                }
            }
            return new F8(false, 4);
        }
        List list3 = c;
        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
            Iterator it2 = list3.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z2 = false;
                    break;
                }
                if (AbstractC5868ln2.x(strE, (String) it2.next(), false)) {
                    z2 = true;
                    break;
                }
            }
        } else {
            z2 = false;
            break;
        }
        List list4 = d;
        if (!(list4 instanceof Collection) || !list4.isEmpty()) {
            Iterator it3 = list4.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    z3 = false;
                    break;
                }
                if (AbstractC5868ln2.x(strE, (String) it3.next(), false)) {
                    z3 = true;
                    break;
                }
            }
        } else {
            z3 = false;
            break;
        }
        if (!z2 || !z3) {
            List list5 = e;
            if (!(list5 instanceof Collection) || !list5.isEmpty()) {
                Iterator it4 = list5.iterator();
                while (it4.hasNext()) {
                    if (AbstractC5868ln2.x(strE, (String) it4.next(), false)) {
                    }
                }
            }
            return new F8(false, 4);
        }
        return new F8(true, 3);
    }
}
