package defpackage;

import android.app.Activity;
import android.app.FragmentManager;
import android.os.Build;
import android.view.View;
import android.view.Window;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class Bg3 {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Activity activity, EnumC3077bN0 enumC3077bN0) {
        if (activity instanceof InterfaceC6289nN0) {
            C6825pN0 c6825pN0F = ((InterfaceC6289nN0) activity).f();
            if (c6825pN0F instanceof C6825pN0) {
                c6825pN0F.d(enumC3077bN0);
            }
        }
    }

    public static final boolean b(int i, int i2) {
        return i == i2;
    }

    public static void c(Activity activity) {
        if (Build.VERSION.SDK_INT >= 29) {
            C8189uT1.Companion.getClass();
            activity.registerActivityLifecycleCallbacks(new C8189uT1());
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager.beginTransaction().add(new FragmentC8457vT1(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager.executePendingTransactions();
        }
    }

    public static int d(FW1 fw1, String str) {
        if (fw1 == null || !AbstractC2894ag3.b(fw1.b, "carrom")) {
            return 1;
        }
        String strJ = fw1.j(str);
        if (strJ == null) {
            return 2;
        }
        if (fw1.h != GW1.PLAYING) {
            return 3;
        }
        int iE = e(fw1);
        if (iE != 0) {
            return iE;
        }
        String str2 = fw1.e;
        return (str2.length() <= 0 || str2.equals(strJ)) ? 0 : 4;
    }

    public static int e(FW1 fw1) {
        Object nu1;
        Integer num;
        Set set = AbstractC6508oB.a;
        String str = fw1.d;
        Integer numValueOf = null;
        if (str != null) {
            try {
                if (!(!AbstractC8011tn2.o(str))) {
                    str = null;
                }
                if (str == null) {
                    str = "{}";
                }
                nu1 = new JSONObject(str);
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
        } else {
            str = "{}";
            nu1 = new JSONObject(str);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        JSONObject jSONObject = (JSONObject) nu1;
        if (jSONObject == null || !jSONObject.has("physics") || jSONObject.isNull("physics")) {
            num = 1;
        } else {
            Object objOpt = jSONObject.opt("physics");
            if (objOpt instanceof Integer) {
                numValueOf = (Integer) objOpt;
            } else if (objOpt instanceof Long) {
                Number number = (Number) objOpt;
                if (number.longValue() >= -2147483648L && number.longValue() <= 2147483647L) {
                    numValueOf = Integer.valueOf((int) number.longValue());
                }
            }
            num = numValueOf;
        }
        int i = 3;
        if (num != null) {
            int iIntValue = num.intValue();
            Set set2 = AbstractC6508oB.a;
            if (set2.contains(num)) {
                i = 1;
            } else if (iIntValue <= ((Number) AbstractC6552oM.W(set2)).intValue()) {
                i = 2;
            }
        }
        int iC = AbstractC0094Ax.C(i);
        if (iC == 0) {
            return 0;
        }
        if (iC == 1) {
            return 9;
        }
        if (iC == 2) {
            return 10;
        }
        throw new C6288nN();
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:72:0x011e  */
    public static C3032bC f(String str, List list) {
        ArrayList arrayList;
        C8387vC c8387vCB;
        C8387vC c8387vCB2;
        C3032bC c3032bC;
        Object nu1;
        Integer numA;
        C6879pa2 c6879pa2;
        Integer numValueOf;
        C4102fC c4102fC;
        synchronized (C3299cC.a) {
            try {
                List listK0 = AbstractC6552oM.k0(list, new C8751wa(16));
                if (!AbstractC2894ag3.b(C3299cC.b, str)) {
                    C3299cC.b = str;
                    C3299cC.c.clear();
                }
                boolean z = false;
                int i = 0;
                while (true) {
                    ArrayList arrayList2 = C3299cC.c;
                    if (i < arrayList2.size() && i < listK0.size()) {
                        XB xb = (XB) arrayList2.get(i);
                        C7397rW1 c7397rW1 = (C7397rW1) listK0.get(i);
                        if (xb.a != c7397rW1.a || !AbstractC2894ag3.b(xb.b, c7397rW1.b) || !AbstractC2894ag3.b(xb.c, c7397rW1.c)) {
                            break;
                            break;
                            break;
                        }
                        i++;
                    } else {
                        break;
                    }
                }
                while (true) {
                    arrayList = C3299cC.c;
                    if (arrayList.size() <= i) {
                        break;
                    }
                    arrayList.remove(arrayList.size() - 1);
                }
                XB xb2 = (XB) AbstractC6552oM.S(arrayList);
                if (xb2 == null || (c8387vCB = xb2.d) == null) {
                    List list2 = C4906iC.a;
                    c8387vCB = C4906iC.b();
                }
                int size = listK0.size();
                C8387vC c8387vC = c8387vCB;
                int i2 = i;
                while (true) {
                    c8387vCB2 = null;
                    if (i2 >= size) {
                        z = true;
                        break;
                    }
                    C7397rW1 c7397rW2 = (C7397rW1) listK0.get(i2);
                    try {
                        nu1 = new JSONObject(c7397rW2.c);
                    } catch (Throwable th) {
                        nu1 = new NU1(th);
                    }
                    boolean z2 = nu1 instanceof NU1;
                    Object obj = nu1;
                    if (z2) {
                        obj = null;
                    }
                    JSONObject jSONObject = (JSONObject) obj;
                    if (jSONObject == null || (numA = AbstractC9331yi3.a("x", jSONObject)) == null) {
                        c6879pa2 = null;
                    } else {
                        int iIntValue = numA.intValue();
                        Integer numA2 = AbstractC9331yi3.a("angle", jSONObject);
                        if (numA2 != null) {
                            int iIntValue2 = numA2.intValue();
                            Integer numA3 = AbstractC9331yi3.a("power", jSONObject);
                            if (numA3 != null) {
                                C6879pa2 c6879pa3 = new C6879pa2(iIntValue, iIntValue2, numA3.intValue());
                                if (!c6879pa3.a()) {
                                    c6879pa3 = null;
                                }
                                c6879pa2 = c6879pa3;
                            } else {
                                c6879pa2 = null;
                            }
                        } else {
                            c6879pa2 = null;
                        }
                    }
                    String str2 = c7397rW2.b;
                    String string = str2 != null ? AbstractC5868ln2.s0(str2).toString() : null;
                    if (AbstractC2894ag3.b(string, "0")) {
                        numValueOf = Integer.valueOf(z ? 1 : 0);
                    } else {
                        numValueOf = AbstractC2894ag3.b(string, "1") ? 1 : null;
                    }
                    if (c6879pa2 == null || numValueOf == null) {
                        c4102fC = null;
                    } else {
                        List list3 = C4906iC.a;
                        AbstractC4638hC abstractC4638hCA = C4906iC.a(c8387vC, numValueOf.intValue(), c6879pa2, z);
                        if (abstractC4638hCA instanceof C4102fC) {
                            c4102fC = (C4102fC) abstractC4638hCA;
                        } else {
                            c4102fC = null;
                        }
                    }
                    if (c4102fC == null) {
                        break;
                    }
                    ArrayList arrayList3 = C3299cC.c;
                    int i3 = c7397rW2.a;
                    arrayList3.add(new XB(i3, c7397rW2.b, c7397rW2.c, c4102fC.a, new EW1(i3, numValueOf.intValue(), c6879pa2, c7397rW2.e, c4102fC.b)));
                    c8387vC = c4102fC.a;
                    i2++;
                    z = false;
                }
                ArrayList arrayList4 = C3299cC.c;
                ArrayList arrayList5 = new ArrayList(AbstractC7088qM.r(arrayList4, 10));
                Iterator it = arrayList4.iterator();
                while (it.hasNext()) {
                    arrayList5.add(((XB) it.next()).e);
                }
                ArrayList arrayList6 = C3299cC.c;
                if (arrayList6.size() >= 2) {
                    c8387vCB2 = ((XB) arrayList6.get(arrayList6.size() - 2)).d;
                } else if (arrayList6.size() == 1) {
                    List list4 = C4906iC.a;
                    c8387vCB2 = C4906iC.b();
                }
                c3032bC = new C3032bC(c8387vC, z, arrayList5, c8387vCB2);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c3032bC;
    }

    public static void g(Window window, boolean z) {
        if (Build.VERSION.SDK_INT >= 30) {
            RU2.a(window, z);
            return;
        }
        View decorView = window.getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        decorView.setSystemUiVisibility(z ? systemUiVisibility & (-1793) : systemUiVisibility | 1792);
    }
}
