package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: yg3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9321yg3 {
    public static AbstractC2807aM2 a(Class cls) {
        try {
            return (AbstractC2807aM2) cls.getDeclaredConstructor(null).newInstance(null);
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Cannot create an instance of " + cls, e);
        } catch (InstantiationException e2) {
            throw new RuntimeException("Cannot create an instance of " + cls, e2);
        } catch (NoSuchMethodException e3) {
            throw new RuntimeException("Cannot create an instance of " + cls, e3);
        }
    }

    public static String b(HashMap map, Set set) {
        String string;
        Iterator it = set.iterator();
        do {
            string = null;
            if (!it.hasNext()) {
                break;
            }
            StringBuilder sb = (StringBuilder) map.get((String) it.next());
            if (sb != null) {
                string = sb.toString();
            }
        } while (string == null);
        if (string == null) {
            string = "";
        }
        return AbstractC5868ln2.s0(AbstractC5868ln2.t0(AbstractC5868ln2.s0(string).toString(), '\"', 8220, 8221)).toString();
    }

    public static String c(String str, ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            JU2 ju2 = (JU2) it.next();
            arrayList2.add(new C5911ly1(ju2, AbstractC5868ln2.p0(110, AbstractC5868ln2.s0(AbstractC5868ln2.X("-", AbstractC5868ln2.s0(Pattern.compile("\\s+").matcher(ju2.b.replace('\n', ' ').replace('\r', ' ')).replaceAll(" ")).toString())).toString())));
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList2) {
            if (!AbstractC8011tn2.o((String) ((C5911ly1) obj).P)) {
                arrayList3.add(obj);
            }
        }
        return arrayList3.isEmpty() ? "" : AbstractC6079mb1.f("\n\n## 📚 TUMHARI APNI NOTEBOOK (", str, " ke baare me)\nYe tumne khud likhi hai — roz raat ko, jo hua usse. Neeche sirf **index** hai:\nhar page ka naam aur ek line summary.\n\n", AbstractC6552oM.Q(arrayList3, "\n", null, null, C5779lT2.Z, 30), "\n\n**Poora page padhna ho to `read_page` tool chalao** (jaise `read_page(\"routine\")`).\nIndex me jo likha hai bas utna hi maan kar mat chalo — page me detail hai. Aur jo\npage me hai wo **guess mat karo**: jab kisi topic pe depth chahiye, page kholo.\n");
    }
}
