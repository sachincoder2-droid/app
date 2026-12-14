package defpackage;

import java.time.Instant;
import java.time.ZoneId;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class PK {
    public static final LQ1 a = new LQ1("until ([0-9]{10,})");

    public static boolean a(int i) {
        return i == 1;
    }

    public static String b(int i, int i2, int i3, int i4, String str) {
        String strF = f(i3, i4);
        int iC = AbstractC0094Ax.C(i);
        if (iC == 0) {
            return str + " ek jawab ki had se badi ban rahi thi, aur " + i2 + " hisson me likhne ke baad bhi aage nahi badh rahi" + strF + ". Baaki jo bana wo safe hai. Isse 2-3 chhoti files ya pages me baant kar banaun?";
        }
        if (iC != 1) {
            throw new C6288nN();
        }
        return str + " bahut badi ban rahi hai - " + i2 + " hisson ke baad bhi poori nahi hui" + strF + ". Baaki jo bana wo safe hai. Website ko 2-3 chhote pages me baant kar banaun?";
    }

    public static String c(OK ok, int i, int i2) {
        String str;
        String str2;
        ZoneId zoneIdOf = ZoneId.of("Asia/Kolkata");
        String strF = f(i, i2);
        int iC = AbstractC0094Ax.C(ok.a);
        if (iC == 0) {
            str = "Ye kaam bada hai: ab tak ka hissa ban gaya";
            str2 = " aur jo bana wo safe hai. Ek kaam ki had poori hui, isliye poochh rahi hoon - aage banati rahun?";
        } else if (iC == 1) {
            str = "Aaj ka Agentic limit poora ho gaya, isliye kaam yahin ruka";
            str2 = ". Jo bana wo safe hai. Raat 12 baje ke baad 'website aage banao' bolna, wahin se aage banaungi.";
        } else {
            if (iC == 2) {
                long j = ok.b;
                return AbstractC6079mb1.f("Is hafte ka Agentic limit poora ho gaya, isliye kaam yahin ruka", strF, ". Jo bana wo safe hai. ", j > 0 ? AbstractC0094Ax.e(Instant.ofEpochMilli(j).atZone(zoneIdOf).getDayOfMonth(), " tarikh ke baad") : "Limit khulne ke baad", " 'website aage banao' bolna, wahin se aage banaungi.");
            }
            if (iC == 3) {
                str = "Agentic plan khatam ho gaya hai, isliye coding ruk gayi";
                str2 = ". Jo bana wo safe hai; plan lene ke baad 'website aage banao' bolna, wahin se aage banaungi.";
            } else if (iC == 4) {
                str = "Coding wale model ne is kaam pe likhne se mana kar diya";
                str2 = ". Jo bana wo safe hai. Request thodi alag tarah bolo, ya Settings me doosra sub-agent provider daal do.";
            } else {
                if (iC != 5) {
                    throw new C6288nN();
                }
                str = "Coding brain se abhi jawab nahi aa raha";
                str2 = ". Jo bana wo safe hai - thodi der baad bolo, wahin se aage badhaungi.";
            }
        }
        return AbstractC6079mb1.e(str, strF, str2);
    }

    public static OK d(List list) {
        OK ok;
        String strQ = AbstractC6552oM.Q(list, "\n", null, null, null, 62);
        if (AbstractC5868ln2.x(strQ, "task_budget", false)) {
            return new OK(1);
        }
        if (AbstractC5868ln2.x(strQ, "budget_daily", false)) {
            ok = new OK(2, e("budget_daily", list));
        } else {
            if (!AbstractC5868ln2.x(strQ, "budget_weekly", false)) {
                if (AbstractC5868ln2.x(strQ, "plan_expired", false) || AbstractC5868ln2.x(strQ, "plan_none", false)) {
                    return new OK(4);
                }
                return (AbstractC5868ln2.x(strQ, "blocked", true) || AbstractC5868ln2.x(strQ, "PROHIBITED", false) || AbstractC5868ln2.x(strQ, "SAFETY", false)) ? new OK(5) : new OK(6);
            }
            ok = new OK(3, e("budget_weekly", list));
        }
        return ok;
    }

    public static final long e(String str, List list) {
        Long lK;
        Object next;
        String str2;
        Iterator it = list.iterator();
        do {
            lK = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!AbstractC5868ln2.x((String) next, str, false));
        String str3 = (String) next;
        if (str3 != null) {
            C6869pY0 c6869pY0B = LQ1.b(a, str3);
            if (c6869pY0B != null && (str2 = (String) ((C6333nY0) c6869pY0B.a()).get(1)) != null) {
                lK = AbstractC7743sn2.k(str2);
            }
            if (lK != null) {
                return lK.longValue();
            }
        }
        return 0L;
    }

    public static String f(int i, int i2) {
        return i2 > 0 ? AbstractC1329Mu.e(i, i2, " (", "/", " step bane)") : "";
    }
}
