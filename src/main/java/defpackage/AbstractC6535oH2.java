package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: oH2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6535oH2 {
    public static final List a = AbstractC6820pM.i("whatsapp", "watsap", "vatsap", "message", "mesej", "massage", "msg", " sms", "bhej", "send", "post", "story", "status", "instagram", "insta ", "facebook", " fb ", "youtube", "telegram", " app ", " khol", "open", "type", "likh", "screenshot", "report", "email", "mail", "group", "reply", "jawab");
    public static final List b = AbstractC6820pM.i(" kholna", " khol lena", " khol dena");
    public static final List c = AbstractC6820pM.i(" nahi", " nahin", " nahee", " nhi ", " nai ", " no ", " nope", " mat ", " mana ", " rehne do", " rahne do", " dont", " don t", " do not", " never", " cancel", " kabhi nahi", " bilkul nahi");
    public static final List d = AbstractC6820pM.i(" kyun nahi ", " kyu nahi ", " kyon nahi ", " kyon naheen ", " why not ", " koi dikkat nahi ", " koi dikkat nahin ", " koi dikkat naheen ", " dikkat nahi ", " dikkat nahin ", " dikkat naheen ", " koi problem nahi ", " koi problem nahin ", " problem nahi ", " problem nahin ", " problem naheen ", " koi pareshani nahi ", " pareshani nahi ", " no problem ", " no issues ", " no issue ", " koi issue nahi ");
    public static final List e = AbstractC6820pM.i(" bhoolna mat ", " bhulna mat ", " bhoolana mat ", " bhulana mat ", " mat bhoolna ", " mat bhulna ", " mat bhoolana ", " bhool mat jana ", " bhul mat jana ", " bhool mat ", " bhul mat ", " chinta mat karo ", " chinta mat ", " fikar mat karo ", " fikr mat karo ", " fikar mat ", " fikr mat ", " tension mat lo ", " tension mat ", " tension nahi ", " don t worry ", " dont worry ");
    public static final C3208br2 f = new C3208br2(C8823wp2.p0);

    public static boolean a(String str) {
        String strE = AbstractC6079mb1.e(" ", AbstractC6392nk2.m(AbstractC6392nk2.i(str)), " ");
        Iterator it = ((List) f.getValue()).iterator();
        while (it.hasNext()) {
            strE = AbstractC8011tn2.r(strE, (String) it.next(), " ", false);
        }
        List list = c;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            if (AbstractC5868ln2.x(strE, (String) it2.next(), false)) {
                return true;
            }
        }
        return false;
    }
}
