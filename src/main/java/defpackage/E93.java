package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class E93 {
    public static C6986pz0 a;

    public static String a(int i, String str, String str2, List list, boolean z) {
        String str3 = z ? "(Ye wahi command hai jo pehle se chal rahi thi — maine ise dobara nahi chalaya.)\n" : "";
        String strQ = AbstractC6552oM.Q(list, ", ", null, null, null, 62);
        String strConcat = "kill ".concat(AbstractC6552oM.Q(list, " ", null, null, null, 62));
        StringBuilder sb = new StringBuilder();
        sb.append(str3);
        sb.append("'");
        sb.append(str);
        sb.append("' ");
        sb.append(i);
        AbstractC0707Gu0.p(sb, " second baad bhi ", str2, " me chal rahi hai — maine dekha, iska process zinda hai (PID ", strQ);
        return AbstractC1329Mu.i("). Ye fail NAHI hui hai, bas abhi khatam nahi hui; iska output mujhe tabhi milega jab ye khatam hogi.\n\nAB KYA KARNA HAI — do me se ek:\n1. Lamba par khatam hone wala kaam hai (install, build, download): user ko ek chhote vaakya me batao ki abhi chal raha hai, phir YAHI command bilkul waise hi dobara bhejo. Main ise dobara nahi chalaungi — usi ke khatam hone ka intezaar karungi. Zyada der rukna ho to timeout_sec badha do.\n2. Server ya koi aisi cheez hai jo khud kabhi khatam nahi hoti: pehle ise band karo — `", strConcat, "` — phir wahi command background=true ke saath chalao. Tab PID, port ka check aur log turant milega.", sb);
    }

    public static String b(String str, String str2, String str3, int i, boolean z) {
        String str4 = z ? "zabardasti " : "";
        String strConcat = AbstractC8011tn2.o(str3) ? " Rukne se pehle kuch print nahi hua tha." : "\n\nRukne se pehle ka output:\n".concat(str3);
        StringBuilder sbN = AbstractC0094Ax.n("User ne Maya ke Terminal page pe STOP daba ke '", str, "' ko ", str4, "rok diya (");
        NK.i(i, str2, ", exit ", "). Ye galti NAHI hai aur command me kuch theek nahi karna — ise apne aap dobara MAT chalao. User ko ek chhote vaakya me batao ki command ruk gayi, aur poochho aage kya karna hai.", sbN);
        sbN.append(strConcat);
        return sbN.toString();
    }
}
