package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class B53 {
    public static final C2659Zo1 a;
    public static final C2659Zo1 b;

    static {
        int i = 7;
        a = new C2659Zo1("NULL", i);
        b = new C2659Zo1("UNINITIALIZED", i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(InterfaceC2722a30 interfaceC2722a30) {
        if (((AbstractC2902ai1) interfaceC2722a30).O.a0) {
            S03.f(interfaceC2722a30, 1).f1();
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0045  */
    public static String b(ArrayList arrayList, int i) {
        char c;
        String strJ;
        String str;
        char c2 = 2;
        if (i == 2 || i == 4) {
            c = 1;
        } else {
            c = 5;
            if (i == 5) {
                c = 1;
            } else if (!arrayList.isEmpty()) {
                int i2 = 0;
                if (!arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (((C7443rg1) it.next()).c != null && (i2 = i2 + 1) < 0) {
                            AbstractC6820pM.p();
                            throw null;
                        }
                    }
                }
                if (i2 != arrayList.size()) {
                    c2 = i2 == 0 ? (char) 3 : (char) 4;
                }
                c = c2;
            }
        }
        String strQ = AbstractC6552oM.Q(arrayList, ",", null, null, C1371Ne1.R, 30);
        if (AbstractC8011tn2.o(strQ)) {
            strQ = "-";
        }
        int size = arrayList.size();
        switch (i) {
            case 0:
                strJ = "normal";
                break;
            case 1:
                strJ = "ringtone";
                break;
            case 2:
                strJ = "in_call";
                break;
            case 3:
                strJ = "in_communication";
                break;
            case 4:
                strJ = "call_screening";
                break;
            case 5:
                strJ = "call_redirect";
                break;
            case 6:
                strJ = "communication_redirect";
                break;
            default:
                strJ = AbstractC6494o8.j("mode", i);
                break;
        }
        StringBuilder sb = new StringBuilder("holders at the first busy: verdict=");
        if (c == 1) {
            str = "call";
        } else if (c == 2) {
            str = "ours";
        } else if (c == 3) {
            str = "other";
        } else if (c == 4) {
            str = "ours+other";
        } else {
            if (c != 5) {
                throw null;
            }
            str = "none_visible";
        }
        sb.append(str);
        sb.append(" n=");
        sb.append(size);
        sb.append(" who=");
        return AbstractC1329Mu.i(strQ, " mode=", strJ, sb);
    }

    public static C5592kl2 c(String str, List list) {
        return ((list.isEmpty() ^ true) && AbstractC2894ag3.b(e(list), str)) ? new C5592kl2(str, list) : d(str);
    }

    public static C5592kl2 d(String str) {
        return new C5592kl2(str, Q50.O);
    }

    public static String e(List list) {
        StringBuilder sb = new StringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AD1 ad1 = (AD1) it.next();
            String strA = F53.a(new C2316Wg2(ad1, 3), ad1.a.b);
            if (strA == null) {
                return null;
            }
            sb.append(strA);
        }
        return sb.toString();
    }
}
