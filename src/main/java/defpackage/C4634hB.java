package defpackage;

import org.json.JSONObject;

/* JADX INFO: renamed from: hB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4634hB implements InterfaceC3977ej1 {
    public static final C4634hB b = new C4634hB(0);
    public static final C4634hB c = new C4634hB(1);
    public static final C4634hB d = new C4634hB(2);
    public static final C4634hB e = new C4634hB(3);
    public final /* synthetic */ int a;

    public /* synthetic */ C4634hB(int i) {
        this.a = i;
    }

    /* JADX WARN: Code duplicated, block: B:165:0x023c  */
    /* JADX WARN: Code duplicated, block: B:26:0x005a  */
    @Override // defpackage.InterfaceC3977ej1
    public final boolean a(FW1 fw1, C7397rW1 c7397rW1) {
        Object nu1;
        C6879pa2 c6879pa2;
        Integer numA;
        int iIntValue;
        Integer numE;
        String strD;
        C4513gj1 c4513gj1C;
        C8184uS0 c8184uS0D;
        C5911ly1 c5911ly1A;
        String str;
        String string;
        Integer numC;
        Integer numValueOf;
        Integer numD;
        switch (this.a) {
            case 0:
                if (Bg3.e(fw1) != 0) {
                    return false;
                }
                C3032bC c3032bCF = Bg3.f(fw1.a, fw1.g);
                if (!c3032bCF.b) {
                    return false;
                }
                C8387vC c8387vC = c3032bCF.a;
                if (c8387vC.b()) {
                    return false;
                }
                try {
                    nu1 = new JSONObject(c7397rW1.c);
                    break;
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                C4513gj1 c4513gj1 = null;
                if (nu1 instanceof NU1) {
                    nu1 = null;
                }
                JSONObject jSONObject = (JSONObject) nu1;
                if (jSONObject == null || (numA = AbstractC9331yi3.a("x", jSONObject)) == null) {
                    c6879pa2 = null;
                } else {
                    int iIntValue2 = numA.intValue();
                    Integer numA2 = AbstractC9331yi3.a("angle", jSONObject);
                    if (numA2 != null) {
                        int iIntValue3 = numA2.intValue();
                        Integer numA3 = AbstractC9331yi3.a("power", jSONObject);
                        if (numA3 != null) {
                            c6879pa2 = new C6879pa2(iIntValue2, iIntValue3, numA3.intValue());
                            if (!c6879pa2.a()) {
                                c6879pa2 = null;
                            }
                        } else {
                            c6879pa2 = null;
                        }
                    } else {
                        c6879pa2 = null;
                    }
                }
                if (c6879pa2 == null) {
                    return false;
                }
                String str2 = c7397rW1.b;
                if (str2.length() == 0) {
                    str2 = fw1.e;
                }
                Integer numE2 = Fg3.e(str2);
                if (numE2 == null || (iIntValue = numE2.intValue()) != c8387vC.f) {
                    return false;
                }
                AbstractC4638hC abstractC4638hCA = C4906iC.a(c8387vC, iIntValue, c6879pa2, false);
                C4102fC c4102fC = abstractC4638hCA instanceof C4102fC ? (C4102fC) abstractC4638hCA : null;
                if (c4102fC == null) {
                    return false;
                }
                C8387vC c8387vC2 = c4102fC.a;
                if (!c8387vC2.c().equalsIgnoreCase(AbstractC5868ln2.s0(c7397rW1.d).toString())) {
                    return false;
                }
                String str3 = c7397rW1.g;
                if (str3 != null && ((numE = Fg3.e(str3)) == null || numE.intValue() != c8387vC2.f)) {
                    return false;
                }
                C4513gj1 c4513gj2 = c7397rW1.f;
                if (c4513gj2 != null) {
                    int i = c8387vC2.g;
                    if (i >= 0) {
                        c4513gj1 = new C4513gj1(i == 1 ? "1" : "0", "pocketed");
                    }
                    if (c4513gj1 == null || !AbstractC2894ag3.b(c4513gj2.a, c4513gj1.a) || !AbstractC2894ag3.b(c4513gj2.b, c4513gj1.b)) {
                        return false;
                    }
                }
                return true;
            case 1:
                C2780aG c2780aGE = AbstractC4505gh3.e(fw1.g);
                if (!c2780aGE.b) {
                    return false;
                }
                C5850lj0 c5850lj0 = c2780aGE.a;
                if (AbstractC1258Mc0.b(c5850lj0.f()) || (strD = AbstractC5575kh3.d(c7397rW1.c)) == null) {
                    return false;
                }
                String str4 = c7397rW1.b;
                if (str4.length() == 0) {
                    str4 = fw1.e;
                }
                Integer numA4 = AbstractC5575kh3.a(str4);
                if (numA4 == null) {
                    return false;
                }
                int iIntValue4 = numA4.intValue();
                OJ1 oj1 = c5850lj0.b;
                if (iIntValue4 != oj1.b || c5850lj0.c(strD) == null || !AbstractC5575kh3.c(oj1).equalsIgnoreCase(AbstractC5868ln2.s0(c7397rW1.d).toString())) {
                    return false;
                }
                C4513gj1 c4513gj3 = c7397rW1.f;
                return c4513gj3 == null || ((c4513gj1C = AbstractC4505gh3.c(c5850lj0, str4)) != null && AbstractC2894ag3.b(c4513gj3.b, c4513gj1C.b) && AbstractC2894ag3.b(c4513gj3.a, c4513gj1C.a));
            case 2:
                C5509kT0 c5509kT0D = Ji3.d(fw1);
                if (!c5509kT0D.b) {
                    return false;
                }
                FT0 ft0 = c5509kT0D.a;
                if (ft0.e() || (c8184uS0D = XV.d(c7397rW1.c)) == null) {
                    return false;
                }
                String str5 = c7397rW1.b;
                if (str5.length() == 0) {
                    str5 = fw1.e;
                }
                Integer numF = XV.f(str5);
                if (numF == null || numF.intValue() != ft0.c || (c5911ly1A = ft0.a(c8184uS0D)) == null) {
                    return false;
                }
                FT0 ft1 = (FT0) c5911ly1A.O;
                C8720wS0 c8720wS0 = (C8720wS0) c5911ly1A.P;
                if (!ft1.f().equalsIgnoreCase(AbstractC5868ln2.s0(c7397rW1.d).toString()) || (str = c7397rW1.g) == null || (string = AbstractC5868ln2.s0(str).toString()) == null) {
                    return false;
                }
                Integer numF2 = XV.f(string);
                int i2 = c8720wS0.f;
                if (numF2 == null || numF2.intValue() != i2) {
                    return false;
                }
                C4513gj1 c4513gj4 = c7397rW1.f;
                if (c4513gj4 != null) {
                    C4513gj1 c4513gj5 = ft1.e() ? new C4513gj1(String.valueOf(ft1.e), "home") : null;
                    if (c4513gj5 == null || !AbstractC2894ag3.b(c4513gj4.b, c4513gj5.b) || !AbstractC2894ag3.b(c4513gj4.a, c4513gj5.a)) {
                        return false;
                    }
                }
                return true;
            default:
                Integer numB = AbstractC8784wg2.b(fw1);
                if (numB == null) {
                    return false;
                }
                C2520Yf2 c2520Yf2G = AbstractC8333v03.g(numB.intValue(), fw1.g, AbstractC8333v03.d(fw1));
                if (!c2520Yf2G.d) {
                    return false;
                }
                C4499gg2 c4499gg2 = c2520Yf2G.a;
                if (c4499gg2.b() || (numC = AbstractC8784wg2.c(c7397rW1.c)) == null) {
                    return false;
                }
                int iIntValue5 = numC.intValue();
                String str6 = c7397rW1.b;
                if (str6.length() == 0) {
                    str6 = fw1.e;
                }
                Integer numD2 = AbstractC8784wg2.d(str6);
                if (numD2 == null) {
                    return false;
                }
                C5438kB1 c5438kB1 = fw1.y;
                if (c5438kB1 == null) {
                    numValueOf = null;
                } else {
                    if (c5438kB1.a != c7397rW1.a) {
                        c5438kB1 = null;
                    }
                    if (c5438kB1 != null) {
                        numValueOf = Integer.valueOf(c5438kB1.c);
                    } else {
                        numValueOf = null;
                    }
                }
                if (numValueOf != null && numValueOf.intValue() != iIntValue5) {
                    return false;
                }
                A03 a03E = C1799Rh1.e(c4499gg2, iIntValue5, numD2);
                C3161bg2 c3161bg2 = a03E instanceof C3161bg2 ? (C3161bg2) a03E : null;
                if (c3161bg2 == null) {
                    return false;
                }
                C7739sm2 c7739sm2 = c3161bg2.b;
                C4499gg2 c4499gg3 = c7739sm2.j;
                if (!c4499gg3.c().equalsIgnoreCase(AbstractC5868ln2.s0(c7397rW1.d).toString())) {
                    return false;
                }
                String str7 = c7397rW1.g;
                if (str7 != null && ((numD = AbstractC8784wg2.d(str7)) == null || numD.intValue() != c4499gg3.c)) {
                    return false;
                }
                C4513gj1 c4513gj6 = c7397rW1.f;
                if (c4513gj6 != null) {
                    C4513gj1 c4513gj7 = c7739sm2.i ? new C4513gj1(String.valueOf(c7739sm2.a), "hundred") : null;
                    if (c4513gj7 == null || !AbstractC2894ag3.b(c4513gj6.b, c4513gj7.b) || !AbstractC2894ag3.b(c4513gj6.a, c4513gj7.a)) {
                        return false;
                    }
                }
                return true;
        }
    }
}
