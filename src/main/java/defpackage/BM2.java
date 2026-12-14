package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class BM2 {
    public static final List a;
    public static final ArrayList b;
    public static final ArrayList c;

    static {
        List listI = AbstractC6820pM.i(new YO2("Aoede", "Breezy", true), new YO2("Kore", "Firm", true), new YO2("Leda", "Youthful", true), new YO2("Zephyr", "Bright", true), new YO2("Laomedeia", "Upbeat", true), new YO2("Despina", "Smooth", true), new YO2("Erinome", "Clear", true), new YO2("Callirrhoe", "Easy-going", true), new YO2("Autonoe", "Bright", true), new YO2("Gacrux", "Mature", true), new YO2("Pulcherrima", "Forward", true), new YO2("Sulafat", "Warm", true), new YO2("Vindemiatrix", "Gentle", true), new YO2("Algenib", "Gravelly", false), new YO2("Charon", "Informative", false), new YO2("Fenrir", "Excitable", false), new YO2("Puck", "Upbeat", false), new YO2("Orus", "Firm", false), new YO2("Enceladus", "Breathy", false), new YO2("Iapetus", "Clear", false), new YO2("Umbriel", "Easy-going", false), new YO2("Algieba", "Smooth", false), new YO2("Rasalgethi", "Informative", false), new YO2("Alnilam", "Firm", false), new YO2("Schedar", "Even", false), new YO2("Achird", "Friendly", false), new YO2("Zubenelgenubi", "Casual", false), new YO2("Sadachbia", "Lively", false), new YO2("Sadaltager", "Knowledgeable", false), new YO2("Achernar", "Soft", false));
        a = listI;
        ArrayList arrayList = new ArrayList();
        for (Object obj : listI) {
            if (((YO2) obj).c) {
                arrayList.add(obj);
            }
        }
        b = arrayList;
        List list = a;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            if (!((YO2) obj2).c) {
                arrayList2.add(obj2);
            }
        }
        c = arrayList2;
    }

    public static YO2 a(String str) {
        Object next;
        Iterator it = a.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (AbstractC2894ag3.b(((YO2) next).a, str)) {
                return (YO2) next;
            }
        }
        next = null;
        return (YO2) next;
    }

    public static String b(EnumC4104fC1 enumC4104fC1, String str) {
        return AbstractC1329Mu.j(new StringBuilder("voices/"), enumC4104fC1.O, "_", str, ".ogg");
    }
}
