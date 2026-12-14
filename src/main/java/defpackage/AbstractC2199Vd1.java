package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: Vd1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2199Vd1 {
    public static final LQ1 a;
    public static final LQ1 b;

    static {
        MQ1 mq1 = MQ1.IGNORE_CASE;
        a = new LQ1("[\"']?action[\"']?\\s*:\\s*[\"']?(replace|duplicate|new)[\"']?", mq1);
        b = new LQ1("[\"']?target_id[\"']?\\s*:\\s*[\"']?(\\d+)[\"']?", mq1);
    }

    public static C3952ee1 a(C3952ee1 c3952ee1, C3952ee1 c3952ee2, long j) {
        int iMax = Math.max(c3952ee1.g, c3952ee2.g);
        String str = c3952ee2.h;
        if (!AbstractC2894ag3.b(str, "explicit")) {
            str = c3952ee1.h;
        }
        return C3952ee1.a(c3952ee1, 0L, null, null, 0L, null, iMax, str, 0L, j, 0, null, 0L, 0L, null, 0L, null, false, 261439);
    }

    public static String b(String str, List list) {
        StringBuilder sbB = AbstractC2868ab2.b("New fact: \"", str, "\"\n\nExisting facts:\n");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C3952ee1 c3952ee1 = (C3952ee1) it.next();
            sbB.append(c3952ee1.a);
            sbB.append(": ");
            sbB.append(c3952ee1.b);
            sbB.append('\n');
        }
        sbB.append("\nDoes the new fact REPLACE any existing one (same subject, updated or contradicting value), DUPLICATE one (same meaning, nothing new), or is it NEW (unrelated, or extra detail worth keeping alongside)?\nRespond with only JSON:\n{\"action\": \"replace\"|\"duplicate\"|\"new\", \"target_id\": <id>|null}");
        return sbB.toString();
    }

    public static List c(C3952ee1 c3952ee1, List list, long j) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            C3952ee1 c3952ee2 = (C3952ee1) obj;
            if (c3952ee2.a != c3952ee1.a && AbstractC2894ag3.b(c3952ee2.f, c3952ee1.f) && !c3952ee2.b()) {
                arrayList.add(obj);
            }
        }
        return AbstractC6552oM.l0(AbstractC6552oM.k0(arrayList, new EL0(1, j)), 30);
    }

    public static C2095Ud1 d(String str, List list) {
        C6869pY0 c6869pY0B;
        String str2;
        C6869pY0 c6869pY0B2;
        String str3;
        Long lK;
        String string = str != null ? AbstractC5868ln2.s0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        int length = string.length();
        C2095Ud1 c2095Ud1 = C2095Ud1.c;
        if (length == 0 || (c6869pY0B = LQ1.b(a, string)) == null || (str2 = (String) ((C6333nY0) c6869pY0B.a()).get(1)) == null) {
            return c2095Ud1;
        }
        String lowerCase = str2.toLowerCase(Locale.ROOT);
        if (lowerCase.equals("new") || (c6869pY0B2 = LQ1.b(b, string)) == null || (str3 = (String) ((C6333nY0) c6869pY0B2.a()).get(1)) == null || (lK = AbstractC7743sn2.k(str3)) == null) {
            return c2095Ud1;
        }
        long jLongValue = lK.longValue();
        if (list.isEmpty()) {
            return c2095Ud1;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((C3952ee1) it.next()).a == jLongValue) {
                if (lowerCase.equals("replace")) {
                    return new C2095Ud1(1, lK);
                }
                return lowerCase.equals("duplicate") ? new C2095Ud1(2, lK) : c2095Ud1;
            }
        }
        return c2095Ud1;
    }
}
