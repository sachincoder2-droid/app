package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

/* JADX INFO: renamed from: Ct, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0286Ct {
    public static final List a = AbstractC6820pM.i(10000L, 30000L, 60000L);
    public static final Set b = B52.i(7, 26);

    /* JADX WARN: Code duplicated, block: B:10:0x0038  */
    public static String a(C8836wt c8836wt, int i, List list, ArrayList arrayList, String str) {
        String strI;
        String str2 = c8836wt.a() ? "on" : "off";
        String strD = AbstractC3708dj.d(c8836wt.a);
        String strD2 = d(list);
        String strD3 = d(arrayList);
        C9104xt c9104xt = c8836wt.b;
        if (c9104xt != null) {
            strI = AbstractC1329Mu.i(c9104xt.b, " type=", e(Integer.valueOf(c9104xt.a)), new StringBuilder(" dev="));
            if (strI == null) {
                strI = "";
            }
        } else {
            strI = "";
        }
        StringBuilder sbN = AbstractC0094Ax.n("AUDIO bt_voice decide=", str2, " why=", strD, " at=");
        NK.i(i, str, " sdk=", " ext=", sbN);
        return AbstractC1329Mu.j(sbN, strD2, " comm_types=", strD3, strI);
    }

    public static Map b(long j, String str) {
        if (str == null || AbstractC8011tn2.o(str)) {
            return R50.O;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str2 : AbstractC5868ln2.d0(str, new char[]{','}, 0, 6)) {
            int iK = AbstractC5868ln2.K(str2, ':', 0, false, 6);
            if (iK > 0) {
                String string = AbstractC5868ln2.s0(str2.substring(0, iK)).toString();
                Long lK = AbstractC7743sn2.k(AbstractC5868ln2.s0(str2.substring(iK + 1)).toString());
                if (lK != null) {
                    long jLongValue = lK.longValue();
                    if (string.length() != 0 && jLongValue > j) {
                        linkedHashMap.put(string, Long.valueOf(Math.min(jLongValue, 86400000 + j)));
                    }
                }
            }
        }
        return linkedHashMap;
    }

    public static LinkedHashMap c(long j, String str, Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            String str2 = (String) entry.getKey();
            long jLongValue = ((Number) entry.getValue()).longValue();
            if (jLongValue > j && !AbstractC2894ag3.b(str2, str)) {
                linkedHashMap.put(str2, Long.valueOf(jLongValue));
            }
        }
        linkedHashMap.put(str, Long.valueOf(j + 86400000));
        if (linkedHashMap.size() <= 16) {
            return linkedHashMap;
        }
        List<Map.Entry> listL0 = AbstractC6552oM.l0(AbstractC6552oM.k0(linkedHashMap.entrySet(), new C8751wa(14)), 16);
        int iF = PU0.f(AbstractC7088qM.r(listL0, 10));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iF >= 16 ? iF : 16);
        for (Map.Entry entry2 : listL0) {
            linkedHashMap2.put(entry2.getKey(), entry2.getValue());
        }
        return linkedHashMap2;
    }

    public static String d(List list) {
        if (list.isEmpty()) {
            return "none";
        }
        TreeSet treeSet = new TreeSet();
        AbstractC6552oM.n0(list, treeSet);
        return AbstractC6552oM.Q(treeSet, ",", null, null, C9616zn.b0, 30);
    }

    public static String e(Integer num) {
        if (num == null) {
            return "none";
        }
        if (num.intValue() == 1) {
            return "earpiece";
        }
        if (num.intValue() == 2) {
            return "speaker";
        }
        if (num.intValue() == 3) {
            return "wired_headset";
        }
        if (num.intValue() == 4) {
            return "wired_headphones";
        }
        if (num.intValue() == 7) {
            return "bt_sco";
        }
        if (num.intValue() == 8) {
            return "bt_a2dp";
        }
        if (num.intValue() == 9) {
            return "hdmi";
        }
        if (num.intValue() == 11) {
            return "usb_device";
        }
        if (num.intValue() == 13) {
            return "dock";
        }
        if (num.intValue() == 15) {
            return "builtin_mic";
        }
        if (num.intValue() == 18) {
            return "telephony";
        }
        if (num.intValue() == 19) {
            return "aux";
        }
        if (num.intValue() == 22) {
            return "usb_headset";
        }
        if (num.intValue() == 23) {
            return "hearing_aid";
        }
        if (num.intValue() == 25) {
            return "remote_submix";
        }
        if (num.intValue() == 26) {
            return "ble_headset";
        }
        if (num.intValue() == 27) {
            return "ble_speaker";
        }
        return "t" + num;
    }
}
