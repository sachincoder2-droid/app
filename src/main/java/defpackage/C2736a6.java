package defpackage;

import android.content.Context;
import android.util.Base64;
import com.getmaya.android.MayaApplication;
import com.getmaya.android.automation.MayaAccessibilityService;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: a6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2736a6 {
    public static final Set l = B52.i("tap_id", "tap_text", "tap_coords", "type", "swipe", "scroll", "open_app", "go_back", "go_home");
    public final WU a;
    public final C6783pC2 b;
    public final C2240Vn2 c;
    public final InterfaceC0035Ai0 d;
    public final String e;
    public final InterfaceC0139Bi0 f;
    public final InterfaceC0555Fi0 g;
    public C2020Tk2 h;
    public volatile C3004b6 i;
    public volatile InterfaceC4414gN j;
    public volatile String k;

    public C2736a6(C3639dU c3639dU, C6783pC2 c6783pC2, C2240Vn2 c2240Vn2, C2986b21 c2986b21, String str, C11 c11, C2718a21 c2718a21) {
        this.a = c3639dU;
        this.b = c6783pC2;
        this.c = c2240Vn2;
        this.d = c2986b21;
        this.e = str;
        this.f = c11;
        this.g = c2718a21;
    }

    public static final /* synthetic */ InterfaceC0139Bi0 a(C2736a6 c2736a6) {
        c2736a6.getClass();
        return C6724p01.f0;
    }

    public static String j(String str) {
        String string;
        int length;
        String string2 = AbstractC5868ln2.s0(AbstractC5868ln2.v0(AbstractC5868ln2.s0(str).toString(), '.', '!', 8230)).toString();
        C6869pY0 c6869pY0A = AbstractC3697dg3.a(Pattern.compile("^open (?:the )?(.+?)(?: app)?(?: from .+)?$", C7324rE0.i(2)).matcher(string2), 0, string2);
        String str2 = c6869pY0A != null ? (String) ((C6333nY0) c6869pY0A.a()).get(1) : null;
        C6869pY0 c6869pY0A2 = AbstractC3697dg3.a(Pattern.compile("^(.+?)(?: app| application)?(?: ko)? ?(?:kholo|khol do|open karo)$", C7324rE0.i(2)).matcher(string2), 0, string2);
        String str3 = c6869pY0A2 != null ? (String) ((C6333nY0) c6869pY0A2.a()).get(1) : null;
        if (str2 == null) {
            str2 = str3;
        }
        if (str2 == null || (string = AbstractC5868ln2.s0(str2).toString()) == null || 2 > (length = string.length()) || length >= 31) {
            return null;
        }
        String strE = AbstractC6079mb1.e(" ", string.toLowerCase(Locale.ROOT), " ");
        List listI = AbstractC6820pM.i(" and ", " aur ", " then ", " phir ");
        if (!listI.isEmpty()) {
            Iterator it = listI.iterator();
            while (it.hasNext()) {
                if (AbstractC5868ln2.x(strE, (String) it.next(), false)) {
                    return null;
                }
            }
        }
        List listI2 = AbstractC6820pM.i("input", "box", "button", "menu", "keyboard", "drawer", "notification", "panel", "dialog", "option", "tab", "link", "field", "prompt", "chat screen", "message", "website", "browser tab", "new chat");
        if (!listI2.isEmpty()) {
            Iterator it2 = listI2.iterator();
            while (it2.hasNext()) {
                if (AbstractC5868ln2.x(string, (String) it2.next(), true)) {
                    return null;
                }
            }
        }
        return string;
    }

    public static ArrayList n(List list, int i, int i2) {
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            E5 e5A = (E5) it.next();
            if (e5A.a == i) {
                e5A = E5.a(e5A, 0, i2, 3);
            }
            arrayList.add(e5A);
        }
        return arrayList;
    }

    public static boolean o(String str) {
        HE2 he2R = AbstractC5868ln2.R(str);
        Iterator it = he2R.a.iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            String str2 = (String) he2R.b.k(it.next());
            if (AbstractC8011tn2.u(str2, "#", false)) {
                i++;
                if (AbstractC5868ln2.x(str2, "(no label)", false)) {
                    i2++;
                }
            }
        }
        return i >= 4 && i2 * 2 > i;
    }

    public static JSONObject r(String str) {
        String strJ;
        if (str == null || (strJ = B52.j(str)) == null) {
            return null;
        }
        int iK = AbstractC5868ln2.K(strJ, '{', 0, false, 6);
        int iP = AbstractC5868ln2.P(strJ, '}', 0, 6);
        if (iK < 0 || iP <= iK) {
            return null;
        }
        try {
            return new JSONObject(strJ.substring(iK, iP + 1));
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean w() {
        Context context = MayaApplication.O;
        Context context2 = MayaApplication.O;
        if (context2 == null) {
            return false;
        }
        return !AbstractC4510gi3.j(context2);
    }

    public static boolean y(String str, String str2) {
        String string = AbstractC5868ln2.s0(str).toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string.toLowerCase(locale);
        String lowerCase2 = AbstractC5868ln2.s0(str2).toString().toLowerCase(locale);
        if (lowerCase.equals(lowerCase2)) {
            return true;
        }
        Set setZ = z(lowerCase);
        Set setZ2 = z(lowerCase2);
        if (setZ.isEmpty() || setZ2.isEmpty()) {
            return false;
        }
        Set set = setZ;
        Set set2 = setZ2;
        double size = AbstractC6552oM.N(set, set2).size();
        Set setS0 = AbstractC6552oM.s0(set);
        AbstractC8159uM.u(set2, setS0);
        double size2 = setS0.size();
        return size2 > 0.0d && size / size2 >= 0.8d;
    }

    public static final Set z(String str) {
        List listO = AbstractC0094Ax.o("[^\\p{L}\\p{N}]+", 0, str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listO) {
            if (((String) obj).length() > 1) {
                arrayList.add(obj);
            }
        }
        return AbstractC6552oM.t0(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0095  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:46:0x00db  */
    /* JADX WARN: Code duplicated, block: B:52:0x0101 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x0102  */
    /* JADX WARN: Code duplicated, block: B:56:0x0107  */
    /* JADX WARN: Code duplicated, block: B:58:0x010a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Instruction removed from duplicated block: B:58:0x010a, please report this as an issue */
    public final Object A(String str, InterfaceC4174fU interfaceC4174fU) {
        Y5 y5;
        byte[] bArr;
        String str2;
        C2736a6 c2736a6;
        String strEncodeToString;
        C3004b6 c3004b6;
        C2240Vn2 c2240Vn2;
        String strC;
        String strC2;
        String str3;
        String str4;
        if (interfaceC4174fU instanceof Y5) {
            y5 = (Y5) interfaceC4174fU;
            int i = y5.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                y5.V = i - Integer.MIN_VALUE;
            } else {
                y5 = new Y5(this, interfaceC4174fU);
            }
        } else {
            y5 = new Y5(this, interfaceC4174fU);
        }
        Object objA = y5.T;
        XU xu = XU.O;
        int i2 = y5.V;
        if (i2 != 0) {
            if (i2 == 1) {
                str2 = y5.S;
                c2736a6 = (C2736a6) y5.R;
                Gg3.i(objA);
            } else {
                if (i2 == 2) {
                    str2 = y5.S;
                    c2736a6 = (C2736a6) y5.R;
                    Gg3.i(objA);
                    bArr = (byte[]) objA;
                    if (bArr == null) {
                        return Boolean.FALSE;
                    }
                    strEncodeToString = Base64.encodeToString(bArr, 2);
                    c3004b6 = c2736a6.i;
                    if (c3004b6 == null) {
                        c3004b6 = new C3004b6(1, 56, "", null, Q50.O);
                    }
                    C3004b6 c3004b6A = C3004b6.a(c3004b6, null, 0, "Screen dekh ke check kar rahi hoon…", null, null, 55);
                    c2736a6.i = c3004b6A;
                    MayaForegroundService.T6.i(c3004b6A);
                    c2240Vn2 = c2736a6.c;
                    C3302cC2 c3302cC2 = C3302cC2.a;
                    strC = C3302cC2.c("agentVisionCheckSystem", new C5911ly1[0]);
                    if (strC == null && (strC2 = C3302cC2.c("agentVisionCheckUser", new C5911ly1("condition", str2))) != null) {
                        List listSingletonList = Collections.singletonList(strEncodeToString);
                        y5.R = str2;
                        y5.S = null;
                        y5.V = 3;
                        objA = c2240Vn2.s(strC, strC2, listSingletonList, y5);
                        if (objA == xu) {
                            return xu;
                        }
                        str3 = str2;
                    }
                    return Boolean.FALSE;
                }
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str3 = (String) y5.R;
                Gg3.i(objA);
            }
            str4 = (String) objA;
            if (str4 == null) {
                return Boolean.FALSE;
            }
            boolean zU = AbstractC8011tn2.u(AbstractC5868ln2.s0(str4).toString().toUpperCase(Locale.ROOT), "YES", false);
            File file = AbstractC3806e6.a;
            AbstractC3806e6.c("  WAIT VISION-CHECK '" + str3 + "' -> " + AbstractC0094Ax.g(str4, 80));
            return Boolean.valueOf(zU);
        }
        Gg3.i(objA);
        if (!this.c.m()) {
            return Boolean.FALSE;
        }
        bArr = (byte[]) this.d.a();
        if (bArr == null) {
            C3775e c3775e = C3775e.a;
            y5.R = this;
            str2 = str;
            y5.S = str2;
            y5.V = 1;
            objA = C3775e.a.a(2500L, y5);
            if (objA == xu) {
                return xu;
            }
            c2736a6 = this;
        } else {
            str2 = str;
            c2736a6 = this;
        }
        strEncodeToString = Base64.encodeToString(bArr, 2);
        c3004b6 = c2736a6.i;
        if (c3004b6 == null) {
            c3004b6 = new C3004b6(1, 56, "", null, Q50.O);
        }
        C3004b6 c3004b6A2 = C3004b6.a(c3004b6, null, 0, "Screen dekh ke check kar rahi hoon…", null, null, 55);
        c2736a6.i = c3004b6A2;
        MayaForegroundService.T6.i(c3004b6A2);
        c2240Vn2 = c2736a6.c;
        C3302cC2 c3302cC3 = C3302cC2.a;
        strC = C3302cC2.c("agentVisionCheckSystem", new C5911ly1[0]);
        if (strC == null) {
            return Boolean.FALSE;
        }
        List listSingletonList2 = Collections.singletonList(strEncodeToString);
        y5.R = str2;
        y5.S = null;
        y5.V = 3;
        objA = c2240Vn2.s(strC, strC2, listSingletonList2, y5);
        if (objA == xu) {
            return xu;
        }
        str3 = str2;
        str4 = (String) objA;
        if (str4 == null) {
            return Boolean.FALSE;
        }
        boolean zU2 = AbstractC8011tn2.u(AbstractC5868ln2.s0(str4).toString().toUpperCase(Locale.ROOT), "YES", false);
        File file2 = AbstractC3806e6.a;
        AbstractC3806e6.c("  WAIT VISION-CHECK '" + str3 + "' -> " + AbstractC0094Ax.g(str4, 80));
        return Boolean.valueOf(zU2);
        MayaAccessibilityService mayaAccessibilityService = (MayaAccessibilityService) objA;
        if (mayaAccessibilityService != null) {
            y5.R = c2736a6;
            y5.S = str2;
            y5.V = 2;
            objA = MayaAccessibilityService.N(mayaAccessibilityService, y5);
            if (objA == xu) {
                return xu;
            }
            bArr = (byte[]) objA;
        } else {
            bArr = null;
        }
        if (bArr == null) {
            return Boolean.FALSE;
        }
        strEncodeToString = Base64.encodeToString(bArr, 2);
        c3004b6 = c2736a6.i;
        if (c3004b6 == null) {
            c3004b6 = new C3004b6(1, 56, "", null, Q50.O);
        }
        C3004b6 c3004b6A3 = C3004b6.a(c3004b6, null, 0, "Screen dekh ke check kar rahi hoon…", null, null, 55);
        c2736a6.i = c3004b6A3;
        MayaForegroundService.T6.i(c3004b6A3);
        c2240Vn2 = c2736a6.c;
        C3302cC2 c3302cC4 = C3302cC2.a;
        strC = C3302cC2.c("agentVisionCheckSystem", new C5911ly1[0]);
        if (strC == null) {
            return Boolean.FALSE;
        }
        List listSingletonList3 = Collections.singletonList(strEncodeToString);
        y5.R = str2;
        y5.S = null;
        y5.V = 3;
        objA = c2240Vn2.s(strC, strC2, listSingletonList3, y5);
        if (objA == xu) {
            return xu;
        }
        str3 = str2;
        str4 = (String) objA;
        if (str4 == null) {
            return Boolean.FALSE;
        }
        boolean zU3 = AbstractC8011tn2.u(AbstractC5868ln2.s0(str4).toString().toUpperCase(Locale.ROOT), "YES", false);
        File file3 = AbstractC3806e6.a;
        AbstractC3806e6.c("  WAIT VISION-CHECK '" + str3 + "' -> " + AbstractC0094Ax.g(str4, 80));
        return Boolean.valueOf(zU3);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:41:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:50:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:57:0x0134 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:61:0x0145 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x0132 -> B:19:0x004f). Please report as a decompilation issue!!! */
    public final Object B(String str, long j, InterfaceC4174fU interfaceC4174fU) {
        Z5 z5;
        C2736a6 c2736a6;
        long jCurrentTimeMillis;
        int i;
        C2736a6 c2736a7;
        String str2;
        C2736a6 c2736a8;
        String str3;
        C3004b6 c3004b6;
        if (interfaceC4174fU instanceof Z5) {
            z5 = (Z5) interfaceC4174fU;
            int i2 = z5.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                z5.X = i2 - Integer.MIN_VALUE;
                c2736a6 = this;
            } else {
                c2736a6 = this;
                z5 = new Z5(c2736a6, interfaceC4174fU);
            }
        } else {
            c2736a6 = this;
            z5 = new Z5(c2736a6, interfaceC4174fU);
        }
        Object objA = z5.V;
        XU xu = XU.O;
        int i3 = z5.X;
        int i4 = 3;
        if (i3 == 0) {
            Gg3.i(objA);
            if (!AbstractC8011tn2.o(str)) {
                jCurrentTimeMillis = System.currentTimeMillis() + AbstractC9316yf3.j(j, 2000L, 120000L);
                i = 0;
                c2736a7 = c2736a6;
                str2 = str;
                if (System.currentTimeMillis() < jCurrentTimeMillis) {
                }
                z5.R = null;
                z5.S = null;
                z5.X = 5;
                objA = c2736a7.A(str2, z5);
                if (objA == xu) {
                    return xu;
                }
                return objA;
            }
            z5.X = 1;
            if (R03.b(2000L, z5) == xu) {
                return xu;
            }
        } else {
            if (i3 != 1) {
                if (i3 == 2) {
                    i = z5.U;
                    jCurrentTimeMillis = z5.T;
                    str3 = z5.S;
                    c2736a8 = z5.R;
                    Gg3.i(objA);
                    if (AbstractC5868ln2.x(((F5) objA).a, str3, true)) {
                        return Boolean.TRUE;
                    }
                    i++;
                    if (i % 3 == 0) {
                        z5.R = c2736a8;
                        z5.S = str3;
                        z5.T = jCurrentTimeMillis;
                        z5.U = i;
                        z5.X = i4;
                        objA = c2736a8.A(str3, z5);
                        if (objA == xu) {
                            return xu;
                        }
                        if (((Boolean) objA).booleanValue()) {
                            return Boolean.TRUE;
                        }
                    }
                    c3004b6 = c2736a8.i;
                    if (c3004b6 == null) {
                        c3004b6 = new C3004b6(1, 56, "", null, Q50.O);
                    }
                    C3004b6 c3004b6A = C3004b6.a(c3004b6, null, 0, AbstractC6079mb1.e("Wait: ", str3, "…"), null, null, 55);
                    c2736a8.i = c3004b6A;
                    MayaForegroundService.T6.i(c3004b6A);
                    z5.R = c2736a8;
                    z5.S = str3;
                    z5.T = jCurrentTimeMillis;
                    z5.U = i;
                    z5.X = 4;
                    if (R03.b(2000L, z5) == xu) {
                        return xu;
                    }
                    str2 = str3;
                    c2736a7 = c2736a8;
                    i4 = 3;
                    if (System.currentTimeMillis() < jCurrentTimeMillis) {
                    }
                    z5.R = null;
                    z5.S = null;
                    z5.X = 5;
                    objA = c2736a7.A(str2, z5);
                    if (objA == xu) {
                        return xu;
                    }
                } else if (i3 == 3) {
                    i = z5.U;
                    jCurrentTimeMillis = z5.T;
                    str3 = z5.S;
                    c2736a8 = z5.R;
                    Gg3.i(objA);
                    if (((Boolean) objA).booleanValue()) {
                        return Boolean.TRUE;
                    }
                    c3004b6 = c2736a8.i;
                    if (c3004b6 == null) {
                        c3004b6 = new C3004b6(1, 56, "", null, Q50.O);
                    }
                    C3004b6 c3004b6A2 = C3004b6.a(c3004b6, null, 0, AbstractC6079mb1.e("Wait: ", str3, "…"), null, null, 55);
                    c2736a8.i = c3004b6A2;
                    MayaForegroundService.T6.i(c3004b6A2);
                    z5.R = c2736a8;
                    z5.S = str3;
                    z5.T = jCurrentTimeMillis;
                    z5.U = i;
                    z5.X = 4;
                    if (R03.b(2000L, z5) == xu) {
                        return xu;
                    }
                    str2 = str3;
                    c2736a7 = c2736a8;
                    i4 = 3;
                    if (System.currentTimeMillis() < jCurrentTimeMillis) {
                    }
                    z5.R = null;
                    z5.S = null;
                    z5.X = 5;
                    objA = c2736a7.A(str2, z5);
                    if (objA == xu) {
                        return xu;
                    }
                } else if (i3 == 4) {
                    i = z5.U;
                    jCurrentTimeMillis = z5.T;
                    str3 = z5.S;
                    c2736a8 = z5.R;
                    Gg3.i(objA);
                    str2 = str3;
                    c2736a7 = c2736a8;
                    i4 = 3;
                    if (System.currentTimeMillis() < jCurrentTimeMillis || !AbstractC8746wY2.j(c2736a7.a)) {
                        z5.R = null;
                        z5.S = null;
                        z5.X = 5;
                        objA = c2736a7.A(str2, z5);
                        if (objA == xu) {
                            return xu;
                        }
                    } else {
                        z5.R = c2736a7;
                        z5.S = str2;
                        z5.T = jCurrentTimeMillis;
                        z5.U = i;
                        z5.X = 2;
                        Object objP = c2736a7.p(z5);
                        if (objP == xu) {
                            return xu;
                        }
                        C2736a6 c2736a9 = c2736a7;
                        str3 = str2;
                        objA = objP;
                        c2736a8 = c2736a9;
                        if (AbstractC5868ln2.x(((F5) objA).a, str3, true)) {
                            return Boolean.TRUE;
                        }
                        i++;
                        if (i % 3 == 0) {
                            z5.R = c2736a8;
                            z5.S = str3;
                            z5.T = jCurrentTimeMillis;
                            z5.U = i;
                            z5.X = i4;
                            objA = c2736a8.A(str3, z5);
                            if (objA == xu) {
                                return xu;
                            }
                            if (((Boolean) objA).booleanValue()) {
                                return Boolean.TRUE;
                            }
                        }
                        c3004b6 = c2736a8.i;
                        if (c3004b6 == null) {
                            c3004b6 = new C3004b6(1, 56, "", null, Q50.O);
                        }
                        C3004b6 c3004b6A3 = C3004b6.a(c3004b6, null, 0, AbstractC6079mb1.e("Wait: ", str3, "…"), null, null, 55);
                        c2736a8.i = c3004b6A3;
                        MayaForegroundService.T6.i(c3004b6A3);
                        z5.R = c2736a8;
                        z5.S = str3;
                        z5.T = jCurrentTimeMillis;
                        z5.U = i;
                        z5.X = 4;
                        if (R03.b(2000L, z5) == xu) {
                            return xu;
                        }
                        str2 = str3;
                        c2736a7 = c2736a8;
                        i4 = 3;
                        if (System.currentTimeMillis() < jCurrentTimeMillis) {
                        }
                        z5.R = null;
                        z5.S = null;
                        z5.X = 5;
                        objA = c2736a7.A(str2, z5);
                        if (objA == xu) {
                            return xu;
                        }
                    }
                } else {
                    if (i3 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(objA);
                }
                return objA;
            }
            Gg3.i(objA);
        }
        return Boolean.TRUE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object d(String str, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        M5 m5;
        C2736a6 c2736a6;
        if (interfaceC4174fU instanceof M5) {
            m5 = (M5) interfaceC4174fU;
            int i = m5.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                m5.U = i - Integer.MIN_VALUE;
            } else {
                m5 = new M5(this, interfaceC4174fU);
            }
        } else {
            m5 = new M5(this, interfaceC4174fU);
        }
        Object objA = m5.S;
        XU xu = XU.O;
        int i2 = m5.U;
        if (i2 == 0) {
            Gg3.i(objA);
            C4682hN c4682hNA = Th3.a();
            this.j = c4682hNA;
            C3004b6 c3004b6 = this.i;
            if (c3004b6 == null) {
                c3004b6 = new C3004b6(1, 56, "", null, Q50.O);
            }
            C3004b6 c3004b6A = C3004b6.a(c3004b6, null, 3, "Caption confirm karo", null, str, 19);
            this.i = c3004b6A;
            MayaForegroundService.T6.i(c3004b6A);
            this.f.k("Caption ready hai — screen pe dekh lo. Confirm karoge to post kar doon?");
            try {
                m5.R = this;
                m5.U = 1;
                objA = c4682hNA.A(m5);
                if (objA == xu) {
                    return xu;
                }
                c2736a6 = this;
            } catch (Throwable th) {
                th = th;
                c2736a6 = this;
                c2736a6.j = null;
                throw th;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c2736a6 = m5.R;
            try {
                Gg3.i(objA);
            } catch (Throwable th2) {
                th = th2;
                c2736a6.j = null;
                throw th;
            }
        }
        Boolean bool = (Boolean) objA;
        bool.getClass();
        c2736a6.j = null;
        return bool;
    }

    public final void e() {
        InterfaceC4414gN interfaceC4414gN = this.j;
        if (interfaceC4414gN != null) {
            ((C4682hN) interfaceC4414gN).j0(Boolean.FALSE);
        }
        C2020Tk2 c2020Tk2 = this.h;
        if (c2020Tk2 != null) {
            c2020Tk2.g(null);
        }
        this.h = null;
        if (this.i != null) {
            C3004b6 c3004b6 = this.i;
            if (c3004b6 == null) {
                c3004b6 = new C3004b6(1, 56, "", null, Q50.O);
            }
            C3004b6 c3004b6A = C3004b6.a(c3004b6, null, 6, "Cancelled", null, null, 51);
            this.i = c3004b6A;
            MayaForegroundService.T6.i(c3004b6A);
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:52:0x01de A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x01df  */
    /* JADX WARN: Code duplicated, block: B:56:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:58:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:61:0x0247 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:62:0x0248  */
    /* JADX WARN: Code duplicated, block: B:64:0x0252  */
    /* JADX WARN: Code duplicated, block: B:65:0x0259  */
    /* JADX WARN: Code duplicated, block: B:68:0x0264  */
    /* JADX WARN: Code duplicated, block: B:69:0x0266  */
    /* JADX WARN: Code duplicated, block: B:72:0x026a  */
    /* JADX WARN: Code duplicated, block: B:73:0x026d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x026f  */
    /* JADX WARN: Code duplicated, block: B:75:0x0272  */
    /* JADX WARN: Code duplicated, block: B:77:0x0275  */
    /* JADX WARN: Code duplicated, block: B:78:0x0277  */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    /* JADX WARN: Code duplicated, block: B:81:0x027e  */
    /* JADX WARN: Code duplicated, block: B:83:0x0281 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x0283 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x0285  */
    /* JADX WARN: Code duplicated, block: B:87:0x0292  */
    /* JADX WARN: Code duplicated, block: B:89:0x0298  */
    /* JADX WARN: Code duplicated, block: B:91:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:92:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:94:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:96:0x02db A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:62:0x0248 -> B:13:0x0056). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object f(java.lang.String r36, java.util.List r37, defpackage.E5 r38, defpackage.F5 r39, java.lang.String r40, int r41, java.lang.String r42, java.util.List r43, defpackage.InterfaceC4174fU r44) {
        /*
            Method dump skipped, instruction units count: 739
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C2736a6.f(java.lang.String, java.util.List, E5, F5, java.lang.String, int, java.lang.String, java.util.List, fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a8 A[ADDED_TO_REGION, RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:42:0x00bf A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:50:0x0113 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x011e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(String str, E5 e5, F5 f5, InterfaceC4174fU interfaceC4174fU) {
        O5 o5;
        byte[] bArr;
        F5 f6;
        E5 e6;
        String str2;
        C2736a6 c2736a6;
        C2736a6 c2736a7;
        String strEncodeToString;
        String strC;
        String strC2;
        String strC3;
        if (interfaceC4174fU instanceof O5) {
            o5 = (O5) interfaceC4174fU;
            int i = o5.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                o5.X = i - Integer.MIN_VALUE;
            } else {
                o5 = new O5(this, interfaceC4174fU);
            }
        } else {
            o5 = new O5(this, interfaceC4174fU);
        }
        Object objA = o5.V;
        XU xu = XU.O;
        int i2 = o5.X;
        if (i2 == 0) {
            Gg3.i(objA);
            byte[] bArr2 = (byte[]) this.d.a();
            if (bArr2 == null) {
                C3775e c3775e = C3775e.a;
                o5.R = this;
                o5.S = str;
                o5.T = e5;
                o5.U = f5;
                o5.X = 1;
                objA = C3775e.a.a(2500L, o5);
                if (objA == xu) {
                    return xu;
                }
                c2736a7 = this;
            } else {
                bArr = bArr2;
                f6 = f5;
                e6 = e5;
                str2 = str;
                c2736a6 = this;
            }
            if (bArr != null) {
                strEncodeToString = Base64.encodeToString(bArr, 2);
            } else {
                strEncodeToString = null;
            }
            if (strEncodeToString != null) {
                return null;
            }
            C3302cC2 c3302cC2 = C3302cC2.a;
            strC = C3302cC2.c("agentVisionSystem", new C5911ly1[0]);
            if (strC == null) {
                return null;
            }
            C5911ly1 c5911ly1 = new C5911ly1("task", str2);
            C5911ly1 c5911ly2 = new C5911ly1("step", e6.b);
            C5911ly1 c5911ly3 = new C5911ly1("elements", f6.a);
            strC2 = C3302cC2.c("agentActionProtocol", new C5911ly1[0]);
            if (strC2 == null) {
                strC2 = "";
            }
            strC3 = C3302cC2.c("agentVisionUser", c5911ly1, c5911ly2, c5911ly3, new C5911ly1("protocol", strC2));
            if (strC3 == null) {
                return null;
            }
            String strG = AbstractC6136mn2.g(strC3);
            List listSingletonList = Collections.singletonList(strEncodeToString);
            o5.R = c2736a6;
            o5.S = null;
            o5.T = null;
            o5.U = null;
            o5.X = 3;
            objA = c2736a6.c.s(strC, strG, listSingletonList, o5);
            if (objA == xu) {
                return xu;
            }
            c2736a6.getClass();
            return r((String) objA);
        }
        if (i2 == 1) {
            f5 = o5.U;
            e5 = o5.T;
            str = o5.S;
            c2736a7 = o5.R;
            Gg3.i(objA);
        } else if (i2 == 2) {
            F5 f7 = o5.U;
            e5 = o5.T;
            String str3 = o5.S;
            c2736a7 = o5.R;
            Gg3.i(objA);
            f5 = f7;
            str = str3;
            E5 e7 = e5;
            str2 = str;
            c2736a6 = c2736a7;
            bArr = (byte[]) objA;
            f6 = f5;
            e6 = e7;
            if (bArr != null) {
                strEncodeToString = Base64.encodeToString(bArr, 2);
            } else {
                strEncodeToString = null;
            }
            if (strEncodeToString != null || !c2736a6.c.m()) {
                return null;
            }
            C3302cC2 c3302cC3 = C3302cC2.a;
            strC = C3302cC2.c("agentVisionSystem", new C5911ly1[0]);
            if (strC == null) {
                return null;
            }
            C5911ly1 c5911ly4 = new C5911ly1("task", str2);
            C5911ly1 c5911ly5 = new C5911ly1("step", e6.b);
            C5911ly1 c5911ly6 = new C5911ly1("elements", f6.a);
            strC2 = C3302cC2.c("agentActionProtocol", new C5911ly1[0]);
            if (strC2 == null) {
                strC2 = "";
            }
            strC3 = C3302cC2.c("agentVisionUser", c5911ly4, c5911ly5, c5911ly6, new C5911ly1("protocol", strC2));
            if (strC3 == null) {
                return null;
            }
            String strG2 = AbstractC6136mn2.g(strC3);
            List listSingletonList2 = Collections.singletonList(strEncodeToString);
            o5.R = c2736a6;
            o5.S = null;
            o5.T = null;
            o5.U = null;
            o5.X = 3;
            objA = c2736a6.c.s(strC, strG2, listSingletonList2, o5);
            if (objA == xu) {
                return xu;
            }
        } else {
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c2736a6 = o5.R;
            Gg3.i(objA);
        }
        c2736a6.getClass();
        return r((String) objA);
        MayaAccessibilityService mayaAccessibilityService = (MayaAccessibilityService) objA;
        if (mayaAccessibilityService != null) {
            o5.R = c2736a7;
            o5.S = str;
            o5.T = e5;
            o5.U = f5;
            o5.X = 2;
            objA = MayaAccessibilityService.N(mayaAccessibilityService, o5);
            if (objA == xu) {
                return xu;
            }
            E5 e8 = e5;
            str2 = str;
            c2736a6 = c2736a7;
            bArr = (byte[]) objA;
            f6 = f5;
            e6 = e8;
        } else {
            f6 = f5;
            e6 = e5;
            str2 = str;
            c2736a6 = c2736a7;
            bArr = null;
        }
        if (bArr != null) {
            strEncodeToString = Base64.encodeToString(bArr, 2);
        } else {
            strEncodeToString = null;
        }
        if (strEncodeToString != null) {
            return null;
        }
        C3302cC2 c3302cC4 = C3302cC2.a;
        strC = C3302cC2.c("agentVisionSystem", new C5911ly1[0]);
        if (strC == null) {
            return null;
        }
        C5911ly1 c5911ly7 = new C5911ly1("task", str2);
        C5911ly1 c5911ly8 = new C5911ly1("step", e6.b);
        C5911ly1 c5911ly9 = new C5911ly1("elements", f6.a);
        strC2 = C3302cC2.c("agentActionProtocol", new C5911ly1[0]);
        if (strC2 == null) {
            strC2 = "";
        }
        strC3 = C3302cC2.c("agentVisionUser", c5911ly7, c5911ly8, c5911ly9, new C5911ly1("protocol", strC2));
        if (strC3 == null) {
            return null;
        }
        String strG3 = AbstractC6136mn2.g(strC3);
        List listSingletonList3 = Collections.singletonList(strEncodeToString);
        o5.R = c2736a6;
        o5.S = null;
        o5.T = null;
        o5.U = null;
        o5.X = 3;
        objA = c2736a6.c.s(strC, strG3, listSingletonList3, o5);
        if (objA == xu) {
            return xu;
        }
        c2736a6.getClass();
        return r((String) objA);
    }

    public final Object h(String str, JSONObject jSONObject, AbstractC4710hU abstractC4710hU) {
        return AbstractC5030if3.h(AbstractC5651l00.a, new P5(this, str, jSONObject, null), abstractC4710hU);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:109:0x026f  */
    /* JADX WARN: Code duplicated, block: B:110:0x0272  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final Object i(JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        Q5 q5;
        JSONObject jSONObjectPut;
        int iIntValue;
        String str;
        if (interfaceC4174fU instanceof Q5) {
            q5 = (Q5) interfaceC4174fU;
            int i = q5.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                q5.T = i - Integer.MIN_VALUE;
            } else {
                q5 = new Q5(this, interfaceC4174fU);
            }
        } else {
            q5 = new Q5(this, interfaceC4174fU);
        }
        Object objH = q5.R;
        Object obj = XU.O;
        switch (q5.T) {
            case 0:
                Gg3.i(objH);
                String strOptString = jSONObject.optString("verb");
                String strOptString2 = jSONObject.optString("say");
                String str2 = AbstractC8011tn2.o(strOptString2) ^ true ? strOptString2 : null;
                if (str2 != null) {
                    C3004b6 c3004b6 = this.i;
                    if (c3004b6 == null) {
                        c3004b6 = new C3004b6(1, 56, "", null, Q50.O);
                    }
                    C3004b6 c3004b6A = C3004b6.a(c3004b6, null, 0, str2, null, null, 55);
                    this.i = c3004b6A;
                    MayaForegroundService.T6.i(c3004b6A);
                }
                if (strOptString != null) {
                    switch (strOptString.hashCode()) {
                        case -1570171846:
                            if (strOptString.equals("tap_coords")) {
                                JSONObject jSONObjectPut2 = new JSONObject().put("x", jSONObject.optDouble("x")).put("y", jSONObject.optDouble("y")).put("space", jSONObject.optString("space", "device"));
                                q5.T = 3;
                                objH = h("tap_coordinates", jSONObjectPut2, q5);
                                if (objH == obj) {
                                    return obj;
                                }
                                jSONObjectPut = (JSONObject) objH;
                            }
                            if (jSONObjectPut.optBoolean("success")) {
                                str = "ok";
                            } else {
                                str = "failed";
                            }
                            return jSONObjectPut.optString("message", str);
                        case -907680051:
                            if (strOptString.equals("scroll")) {
                                JSONObject jSONObjectPut3 = new JSONObject().put("direction", jSONObject.optString("direction", "down"));
                                q5.T = 6;
                                objH = h("scroll_screen", jSONObjectPut3, q5);
                                if (objH == obj) {
                                    return obj;
                                }
                                jSONObjectPut = (JSONObject) objH;
                            }
                            if (jSONObjectPut.optBoolean("success")) {
                                str = "ok";
                            } else {
                                str = "failed";
                            }
                            return jSONObjectPut.optString("message", str);
                        case -880973001:
                            if (strOptString.equals("tap_id")) {
                                JSONObject jSONObject2 = new JSONObject();
                                int iOptInt = jSONObject.optInt("id", 0);
                                Integer numValueOf = iOptInt > 0 ? Integer.valueOf(iOptInt) : null;
                                if (numValueOf != null) {
                                    iIntValue = numValueOf.intValue();
                                } else {
                                    Integer numJ = AbstractC7743sn2.j(10, AbstractC5868ln2.x0(AbstractC0094Ax.j("text", jSONObject), '#'));
                                    iIntValue = numJ != null ? numJ.intValue() : 0;
                                }
                                JSONObject jSONObjectPut4 = jSONObject2.put("id", iIntValue);
                                q5.T = 1;
                                objH = h("tap_element", jSONObjectPut4, q5);
                                if (objH == obj) {
                                    return obj;
                                }
                                jSONObjectPut = (JSONObject) objH;
                            }
                            if (jSONObjectPut.optBoolean("success")) {
                                str = "ok";
                            } else {
                                str = "failed";
                            }
                            return jSONObjectPut.optString("message", str);
                        case -506164151:
                            if (strOptString.equals("tap_text")) {
                                JSONObject jSONObjectPut5 = new JSONObject().put("text", jSONObject.optString("text"));
                                q5.T = 2;
                                objH = h("tap_text", jSONObjectPut5, q5);
                                if (objH == obj) {
                                    return obj;
                                }
                                jSONObjectPut = (JSONObject) objH;
                            }
                            if (jSONObjectPut.optBoolean("success")) {
                                str = "ok";
                            } else {
                                str = "failed";
                            }
                            return jSONObjectPut.optString("message", str);
                        case -504325460:
                            if (strOptString.equals("open_app")) {
                                String strOptString3 = jSONObject.optString("text");
                                q5.T = 7;
                                objH = q(strOptString3, q5);
                                if (objH == obj) {
                                    return obj;
                                }
                                jSONObjectPut = (JSONObject) objH;
                            }
                            if (jSONObjectPut.optBoolean("success")) {
                                str = "ok";
                            } else {
                                str = "failed";
                            }
                            return jSONObjectPut.optString("message", str);
                        case 3575610:
                            if (strOptString.equals("type")) {
                                JSONObject jSONObjectPut6 = new JSONObject().put("text", jSONObject.optString("text")).put("realistic", jSONObject.optBoolean("realistic", false));
                                q5.T = 4;
                                objH = h("type_text", jSONObjectPut6, q5);
                                if (objH == obj) {
                                    return obj;
                                }
                                jSONObjectPut = (JSONObject) objH;
                            }
                            if (jSONObjectPut.optBoolean("success")) {
                                str = "ok";
                            } else {
                                str = "failed";
                            }
                            return jSONObjectPut.optString("message", str);
                        case 109854522:
                            if (strOptString.equals("swipe")) {
                                JSONObject jSONObjectPut7 = new JSONObject().put("direction", jSONObject.optString("direction", "up"));
                                q5.T = 5;
                                objH = h("swipe_screen", jSONObjectPut7, q5);
                                if (objH == obj) {
                                    return obj;
                                }
                                jSONObjectPut = (JSONObject) objH;
                            }
                            if (jSONObjectPut.optBoolean("success")) {
                                str = "ok";
                            } else {
                                str = "failed";
                            }
                            return jSONObjectPut.optString("message", str);
                        case 192184798:
                            if (strOptString.equals("go_back")) {
                                JSONObject jSONObject3 = new JSONObject();
                                q5.T = 8;
                                objH = h("go_back", jSONObject3, q5);
                                if (objH == obj) {
                                    return obj;
                                }
                                jSONObjectPut = (JSONObject) objH;
                            }
                            if (jSONObjectPut.optBoolean("success")) {
                                str = "ok";
                            } else {
                                str = "failed";
                            }
                            return jSONObjectPut.optString("message", str);
                        case 192377302:
                            if (strOptString.equals("go_home")) {
                                JSONObject jSONObject4 = new JSONObject();
                                q5.T = 9;
                                objH = h("go_home", jSONObject4, q5);
                                if (objH == obj) {
                                    return obj;
                                }
                                jSONObjectPut = (JSONObject) objH;
                            }
                            if (jSONObjectPut.optBoolean("success")) {
                                str = "ok";
                            } else {
                                str = "failed";
                            }
                            return jSONObjectPut.optString("message", str);
                    }
                }
                jSONObjectPut = new JSONObject().put("success", false).put("message", "Unknown verb: " + strOptString);
                if (jSONObjectPut.optBoolean("success")) {
                    str = "ok";
                } else {
                    str = "failed";
                }
                return jSONObjectPut.optString("message", str);
            case 1:
                Gg3.i(objH);
                jSONObjectPut = (JSONObject) objH;
                if (jSONObjectPut.optBoolean("success")) {
                    str = "ok";
                } else {
                    str = "failed";
                }
                return jSONObjectPut.optString("message", str);
            case 2:
                Gg3.i(objH);
                jSONObjectPut = (JSONObject) objH;
                if (jSONObjectPut.optBoolean("success")) {
                    str = "ok";
                } else {
                    str = "failed";
                }
                return jSONObjectPut.optString("message", str);
            case 3:
                Gg3.i(objH);
                jSONObjectPut = (JSONObject) objH;
                if (jSONObjectPut.optBoolean("success")) {
                    str = "ok";
                } else {
                    str = "failed";
                }
                return jSONObjectPut.optString("message", str);
            case 4:
                Gg3.i(objH);
                jSONObjectPut = (JSONObject) objH;
                if (jSONObjectPut.optBoolean("success")) {
                    str = "ok";
                } else {
                    str = "failed";
                }
                return jSONObjectPut.optString("message", str);
            case 5:
                Gg3.i(objH);
                jSONObjectPut = (JSONObject) objH;
                if (jSONObjectPut.optBoolean("success")) {
                    str = "ok";
                } else {
                    str = "failed";
                }
                return jSONObjectPut.optString("message", str);
            case 6:
                Gg3.i(objH);
                jSONObjectPut = (JSONObject) objH;
                if (jSONObjectPut.optBoolean("success")) {
                    str = "ok";
                } else {
                    str = "failed";
                }
                return jSONObjectPut.optString("message", str);
            case 7:
                Gg3.i(objH);
                jSONObjectPut = (JSONObject) objH;
                if (jSONObjectPut.optBoolean("success")) {
                    str = "ok";
                } else {
                    str = "failed";
                }
                return jSONObjectPut.optString("message", str);
            case 8:
                Gg3.i(objH);
                jSONObjectPut = (JSONObject) objH;
                if (jSONObjectPut.optBoolean("success")) {
                    str = "ok";
                } else {
                    str = "failed";
                }
                return jSONObjectPut.optString("message", str);
            case 9:
                Gg3.i(objH);
                jSONObjectPut = (JSONObject) objH;
                if (jSONObjectPut.optBoolean("success")) {
                    str = "ok";
                } else {
                    str = "failed";
                }
                return jSONObjectPut.optString("message", str);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void k(String str, List list, boolean z) {
        File file = AbstractC3806e6.a;
        AbstractC3806e6.c("FINISH success=" + z + ": " + str);
        C3004b6 c3004b6 = this.i;
        if (c3004b6 == null) {
            c3004b6 = new C3004b6(1, 56, "", null, Q50.O);
        }
        C3004b6 c3004b6A = C3004b6.a(c3004b6, list, z ? 4 : 5, str, null, null, 1);
        this.i = c3004b6A;
        MayaForegroundService.T6.i(c3004b6A);
        this.g.j(Boolean.valueOf(z), str);
    }

    public final String l() {
        String str = this.e;
        if (AbstractC8011tn2.o(str)) {
            return "";
        }
        C3302cC2 c3302cC2 = C3302cC2.a;
        String strC = C3302cC2.c("agentSkillsPreamble", new C5911ly1("skills", str));
        return strC == null ? "" : strC;
    }

    public final boolean m() {
        C2020Tk2 c2020Tk2 = this.h;
        return c2020Tk2 != null && c2020Tk2.c();
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:57:0x014c  */
    /* JADX WARN: Code duplicated, block: B:61:0x0169 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:62:0x016a  */
    /* JADX WARN: Code duplicated, block: B:65:0x0187 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:68:0x0194  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x0139 -> B:15:0x005f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x0185 -> B:66:0x0188). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object p(defpackage.InterfaceC4174fU r18) {
        /*
            Method dump skipped, instruction units count: 456
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C2736a6.p(fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0104  */
    /* JADX WARN: Code duplicated, block: B:64:0x0159 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x0142 -> B:61:0x0143). Please report as a decompilation issue!!! */
    public final Object q(String str, InterfaceC4174fU interfaceC4174fU) {
        S5 s5;
        String str2;
        Object objA;
        C2736a6 c2736a6;
        String str3;
        MayaAccessibilityService mayaAccessibilityService;
        String str4;
        JSONObject jSONObject;
        C2736a6 c2736a7;
        String str5;
        int i;
        JSONObject jSONObject2;
        S5 s6;
        MayaAccessibilityService mayaAccessibilityService2;
        String str6;
        long jCurrentTimeMillis;
        String strK;
        if (interfaceC4174fU instanceof S5) {
            s5 = (S5) interfaceC4174fU;
            int i2 = s5.a0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                s5.a0 = i2 - Integer.MIN_VALUE;
            } else {
                s5 = new S5(this, interfaceC4174fU);
            }
        } else {
            s5 = new S5(this, interfaceC4174fU);
        }
        Object obj = s5.Y;
        XU xu = XU.O;
        int i3 = s5.a0;
        int i4 = 3;
        if (i3 != 0) {
            if (i3 == 1) {
                String str7 = s5.S;
                C2736a6 c2736a8 = (C2736a6) s5.R;
                Gg3.i(obj);
                c2736a6 = c2736a8;
                objA = obj;
                str2 = str7;
            } else if (i3 == 2) {
                str4 = s5.U;
                mayaAccessibilityService = s5.T;
                str3 = s5.S;
                c2736a6 = (C2736a6) s5.R;
                Gg3.i(obj);
                jSONObject = (JSONObject) obj;
                if (!jSONObject.optBoolean("success") && mayaAccessibilityService != null) {
                    int i5 = (!AbstractC5868ln2.y(str3, '.') || AbstractC5868ln2.y(str3, ' ')) ? 0 : 1;
                    if (i5 != 0 && AbstractC2894ag3.b(str4, AbstractC5868ln2.s0(str3).toString())) {
                        return jSONObject;
                    }
                    c2736a7 = c2736a6;
                    str5 = str4;
                    i = i5;
                    S5 s7 = s5;
                    jSONObject2 = jSONObject;
                    s6 = s7;
                    mayaAccessibilityService2 = mayaAccessibilityService;
                    str6 = str3;
                    jCurrentTimeMillis = System.currentTimeMillis() + ((long) 3500);
                    if (System.currentTimeMillis() < jCurrentTimeMillis) {
                    }
                    s6.R = jSONObject2;
                    s6.S = null;
                    s6.T = null;
                    s6.U = null;
                    s6.V = null;
                    s6.a0 = 4;
                    if (R03.b(500L, s6) == xu) {
                        return xu;
                    }
                }
            } else if (i3 == 3) {
                jCurrentTimeMillis = s5.X;
                i = s5.W;
                JSONObject jSONObject3 = s5.V;
                str5 = s5.U;
                mayaAccessibilityService2 = s5.T;
                str6 = s5.S;
                c2736a7 = (C2736a6) s5.R;
                Gg3.i(obj);
                s6 = s5;
                jSONObject2 = jSONObject3;
                i4 = 3;
                if (System.currentTimeMillis() < jCurrentTimeMillis || !AbstractC8746wY2.j(c2736a7.a) || (!((strK = mayaAccessibilityService2.k()) == null || strK.equals(str5)) || (i != 0 && AbstractC2894ag3.b(strK, AbstractC5868ln2.s0(str6).toString())))) {
                    s6.R = jSONObject2;
                    s6.S = null;
                    s6.T = null;
                    s6.U = null;
                    s6.V = null;
                    s6.a0 = 4;
                    if (R03.b(500L, s6) == xu) {
                        return xu;
                    }
                } else {
                    s6.R = c2736a7;
                    s6.S = str6;
                    s6.T = mayaAccessibilityService2;
                    s6.U = str5;
                    s6.V = jSONObject2;
                    s6.W = i;
                    s6.X = jCurrentTimeMillis;
                    s6.a0 = i4;
                    long j = jCurrentTimeMillis;
                    if (R03.b(300L, s6) == xu) {
                        return xu;
                    }
                    jCurrentTimeMillis = j;
                    i4 = 3;
                    if (System.currentTimeMillis() < jCurrentTimeMillis) {
                    }
                    s6.R = jSONObject2;
                    s6.S = null;
                    s6.T = null;
                    s6.U = null;
                    s6.V = null;
                    s6.a0 = 4;
                    if (R03.b(500L, s6) == xu) {
                        return xu;
                    }
                }
            } else {
                if (i3 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jSONObject2 = (JSONObject) s5.R;
                Gg3.i(obj);
            }
            return jSONObject2;
        }
        Gg3.i(obj);
        C3775e c3775e = C3775e.a;
        s5.R = this;
        str2 = str;
        s5.S = str2;
        s5.a0 = 1;
        objA = C3775e.a.a(2500L, s5);
        if (objA == xu) {
            return xu;
        }
        c2736a6 = this;
        MayaAccessibilityService mayaAccessibilityService3 = (MayaAccessibilityService) objA;
        String strK2 = mayaAccessibilityService3 != null ? mayaAccessibilityService3.k() : null;
        JSONObject jSONObjectP = AbstractC0094Ax.p("name", str2);
        s5.R = c2736a6;
        s5.S = str2;
        s5.T = mayaAccessibilityService3;
        s5.U = strK2;
        s5.a0 = 2;
        Object objH = c2736a6.h("open_app_by_name", jSONObjectP, s5);
        if (objH == xu) {
            return xu;
        }
        String str8 = strK2;
        str3 = str2;
        obj = objH;
        mayaAccessibilityService = mayaAccessibilityService3;
        str4 = str8;
        jSONObject = (JSONObject) obj;
        return !jSONObject.optBoolean("success") ? jSONObject : jSONObject;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable s(String str, InterfaceC4174fU interfaceC4174fU) {
        T5 t5;
        C2736a6 c2736a6;
        if (interfaceC4174fU instanceof T5) {
            t5 = (T5) interfaceC4174fU;
            int i = t5.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                t5.U = i - Integer.MIN_VALUE;
            } else {
                t5 = new T5(this, interfaceC4174fU);
            }
        } else {
            t5 = new T5(this, interfaceC4174fU);
        }
        Object objQ = t5.S;
        XU xu = XU.O;
        int i2 = t5.U;
        Q50 q50 = Q50.O;
        if (i2 == 0) {
            Gg3.i(objQ);
            C3302cC2 c3302cC2 = C3302cC2.a;
            String strC = C3302cC2.c("agentPlanSystem", new C5911ly1[0]);
            if (strC == null) {
                return q50;
            }
            String strConcat = l().concat(strC);
            t5.R = this;
            t5.U = 1;
            objQ = C2240Vn2.q(this.c, strConcat, str, t5);
            if (objQ == xu) {
                return xu;
            }
            c2736a6 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c2736a6 = t5.R;
            Gg3.i(objQ);
        }
        String str2 = (String) objQ;
        if (str2 == null) {
            return q50;
        }
        c2736a6.getClass();
        List listF = B52.f(str2);
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listF, 10));
        Iterator it = listF.iterator();
        while (it.hasNext()) {
            AbstractC0094Ax.w((String) it.next(), arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x035c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:104:0x035d  */
    /* JADX WARN: Code duplicated, block: B:107:0x0387  */
    /* JADX WARN: Code duplicated, block: B:111:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:126:0x044b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:127:0x044c  */
    /* JADX WARN: Code duplicated, block: B:130:0x0458  */
    /* JADX WARN: Code duplicated, block: B:133:0x046b  */
    /* JADX WARN: Code duplicated, block: B:139:0x0491  */
    /* JADX WARN: Code duplicated, block: B:141:0x049a A[LOOP:1: B:137:0x048b->B:141:0x049a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:147:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:149:0x04c9 A[LOOP:2: B:145:0x04ba->B:149:0x04c9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:154:0x0506  */
    /* JADX WARN: Code duplicated, block: B:161:0x0477 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:163:0x0465 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:0x04a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:0x04db A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:0x02e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:0x02ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x01a9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:38:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:39:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:41:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:43:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:45:0x01cc A[PHI: r6
  0x01cc: PHI (r6v6 java.lang.String) = (r6v4 java.lang.String), (r6v4 java.lang.String), (r6v8 java.lang.String) binds: [B:59:0x0233, B:44:0x01ca, B:56:0x0225] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:46:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:48:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:63:0x0254  */
    /* JADX WARN: Code duplicated, block: B:78:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0025  */
    /* JADX WARN: Code duplicated, block: B:83:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:84:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:87:0x030d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:88:0x030e  */
    /* JADX WARN: Code duplicated, block: B:91:0x0328 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:94:0x0336  */
    /* JADX WARN: Code duplicated, block: B:96:0x033a  */
    /* JADX WARN: Code duplicated, block: B:97:0x033f  */
    /* JADX WARN: Code duplicated, block: B:99:0x0342  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v27, types: [java.io.Serializable, java.lang.Object, ly1[]] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v63 */
    /* JADX WARN: Type inference failed for: r2v64 */
    /* JADX WARN: Type inference failed for: r5v45 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [ly1[]] */
    public final Object t(String str, E5 e5, int i, List list, String str2, HashSet hashSet, int i2, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        U5 u5;
        int i3;
        String str3;
        C2736a6 c2736a6;
        int i4;
        List list2;
        String str4;
        C2736a6 c2736a7;
        C2736a6 c2736a8;
        C2736a6 c2736a9;
        String str5;
        JSONObject jSONObject;
        String strOptString;
        String strC;
        C3302cC2 c3302cC2;
        String str6;
        ?? r5;
        int i5;
        String strC2;
        ?? r2;
        MayaAccessibilityService mayaAccessibilityService;
        ArrayList arrayList;
        Iterator it;
        String str7;
        String strK;
        JSONObject jSONObject2;
        C2736a6 c2736a10;
        String str8;
        String str9;
        String str10;
        MayaAccessibilityService mayaAccessibilityService2;
        String strJ;
        String strC3;
        String strK2;
        String str11;
        String str12;
        String strC4;
        String strC5;
        List list3;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i6;
        ArrayList arrayList4;
        int i7;
        String strC6;
        int i8;
        int i9;
        String str13 = str;
        E5 e6 = e5;
        int i10 = i;
        List list4 = list;
        String str14 = str2;
        Set set = hashSet;
        if (interfaceC4174fU instanceof U5) {
            u5 = (U5) interfaceC4174fU;
            int i11 = u5.a0;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                u5.a0 = i11 - Integer.MIN_VALUE;
            } else {
                u5 = new U5(this, interfaceC4174fU);
            }
        } else {
            u5 = new U5(this, interfaceC4174fU);
        }
        Object objP = u5.Y;
        XU xu = XU.O;
        String str15 = "result";
        switch (u5.a0) {
            case 0:
                Gg3.i(objP);
                boolean zM = this.c.m();
                Q50 q50 = Q50.O;
                if (zM && set.add(G5.O)) {
                    File file = AbstractC3806e6.a;
                    AbstractC3806e6.c("  RECOVER(1/3 vision) step " + e6.a + ": " + AbstractC5868ln2.p0(100, str14));
                    C3004b6 c3004b6 = this.i;
                    if (c3004b6 == null) {
                        c3004b6 = new C3004b6(1, 56, "", null, q50);
                    }
                    C3004b6 c3004b6A = C3004b6.a(c3004b6, null, 0, "Ruko, screen dhyan se dekh rahi hoon…", null, null, 55);
                    this.i = c3004b6A;
                    MayaForegroundService.T6.i(c3004b6A);
                    u5.R = this;
                    u5.S = str13;
                    u5.T = e6;
                    u5.U = str14;
                    u5.a0 = 1;
                    objP = p(u5);
                    if (objP == xu) {
                        return xu;
                    }
                    c2736a8 = this;
                    u5.R = c2736a8;
                    u5.S = str14;
                    u5.T = null;
                    u5.U = null;
                    u5.a0 = 2;
                    objP = c2736a8.g(str13, e6, (F5) objP, u5);
                    if (objP == xu) {
                        return xu;
                    }
                    c2736a9 = c2736a8;
                    str5 = str14;
                    jSONObject = (JSONObject) objP;
                    if (jSONObject != null) {
                        strOptString = jSONObject.optString("verb");
                    } else {
                        strOptString = null;
                    }
                    if (strOptString == null) {
                        strOptString = "";
                    }
                    if (jSONObject == null) {
                        C3302cC2 c3302cC3 = C3302cC2.a;
                        strC = C3302cC2.c("agentRecoveryNoFrame", new C5911ly1[0]);
                        if (strC == null) {
                            strC = "";
                        }
                    } else if (!strOptString.equals("step_done") || strOptString.equals("task_done")) {
                        C3302cC2 c3302cC4 = C3302cC2.a;
                        strC = C3302cC2.c("agentRecoveryAlreadyDone", new C5911ly1[0]);
                        if (strC == null) {
                            strC = "";
                        }
                    } else {
                        File file2 = AbstractC3806e6.a;
                        AbstractC3806e6.c("  RECOVER vision action: " + jSONObject);
                        c3302cC2 = C3302cC2.a;
                        ?? r1 = new C5911ly1[1];
                        u5.R = str5;
                        u5.S = r1;
                        u5.T = c3302cC2;
                        str6 = "agentRecoveryLooked";
                        u5.U = "agentRecoveryLooked";
                        u5.V = r1;
                        u5.W = "result";
                        u5.X = 0;
                        u5.a0 = 3;
                        objP = c2736a9.i(jSONObject, u5);
                        if (objP == xu) {
                            return xu;
                        }
                        ?? r3 = r1;
                        r5 = r3;
                        i5 = 0;
                        r2 = r3;
                        r2[i5] = new C5911ly1(str15, objP);
                        c3302cC2.getClass();
                        strC = C3302cC2.c(str6, r5);
                        if (strC == null) {
                            strC = "";
                        }
                    }
                    C3302cC2 c3302cC5 = C3302cC2.a;
                    strC2 = C3302cC2.c("agentRecoveryRetry", new C5911ly1("note", strC), new C5911ly1("failed", AbstractC5868ln2.p0(100, str5)));
                    if (strC2 == null) {
                        strC2 = "";
                    }
                    return new J5(strC2);
                }
                if (set.add(G5.P)) {
                    File file3 = AbstractC3806e6.a;
                    AbstractC3806e6.c("  RECOVER(2/3 reset) step " + e6.a);
                    C3004b6 c3004b7 = this.i;
                    if (c3004b7 == null) {
                        c3004b7 = new C3004b6(1, 56, "", null, q50);
                    }
                    C3004b6 c3004b6A2 = C3004b6.a(c3004b7, null, 0, "Peeche jaake saaf screen se dobara shuru kar rahi hoon…", null, null, 55);
                    this.i = c3004b6A2;
                    MayaForegroundService.T6.i(c3004b6A2);
                    C3775e c3775e = C3775e.a;
                    u5.R = this;
                    u5.S = list4;
                    u5.T = str14;
                    u5.X = i10;
                    u5.a0 = 4;
                    objP = C3775e.a.a(2500L, u5);
                    if (objP == xu) {
                        return xu;
                    }
                    i4 = i10;
                    list2 = list4;
                    str4 = str14;
                    c2736a7 = this;
                    mayaAccessibilityService = (MayaAccessibilityService) objP;
                    List listL0 = AbstractC6552oM.l0(list2, i4 + 1);
                    arrayList = new ArrayList();
                    it = listL0.iterator();
                    while (it.hasNext()) {
                        String str16 = ((E5) it.next()).b;
                        c2736a7.getClass();
                        strJ = j(str16);
                        if (strJ != null) {
                            arrayList.add(strJ);
                        }
                    }
                    str7 = (String) AbstractC6552oM.S(arrayList);
                    if (mayaAccessibilityService != null) {
                        strK = mayaAccessibilityService.k();
                    } else {
                        strK = null;
                    }
                    jSONObject2 = new JSONObject();
                    u5.R = c2736a7;
                    u5.S = str4;
                    u5.T = mayaAccessibilityService;
                    u5.U = str7;
                    u5.V = strK;
                    u5.a0 = 5;
                    if (c2736a7.h("go_back", jSONObject2, u5) == xu) {
                        return xu;
                    }
                    c2736a10 = c2736a7;
                    str8 = str4;
                    str9 = str7;
                    str10 = strK;
                    mayaAccessibilityService2 = mayaAccessibilityService;
                    u5.R = c2736a10;
                    u5.S = str8;
                    u5.T = mayaAccessibilityService2;
                    u5.U = str9;
                    u5.V = str10;
                    u5.a0 = 6;
                    if (R03.b(700L, u5) == xu) {
                        return xu;
                    }
                    C3302cC2 c3302cC6 = C3302cC2.a;
                    strC3 = C3302cC2.c("agentRecoveryBack", new C5911ly1[0]);
                    if (strC3 == null) {
                        strC3 = "";
                    }
                    if (mayaAccessibilityService2 != null) {
                        strK2 = mayaAccessibilityService2.k();
                    } else {
                        strK2 = null;
                    }
                    if (str9 != null && !AbstractC2894ag3.b(strK2, str10)) {
                        u5.R = str8;
                        u5.S = str9;
                        u5.T = strC3;
                        u5.U = null;
                        u5.V = null;
                        u5.a0 = 7;
                        objP = c2736a10.q(str9, u5);
                        if (objP == xu) {
                            return xu;
                        }
                        str11 = str8;
                        str12 = strC3;
                        C3302cC2 c3302cC7 = C3302cC2.a;
                        strC5 = C3302cC2.c("agentRecoveryReopened", new C5911ly1("app", str9), new C5911ly1("result", AbstractC5868ln2.p0(60, ((JSONObject) objP).optString("message"))));
                        if (strC5 == null) {
                            strC5 = "";
                        }
                        strC3 = AbstractC3708dj.j(str12, strC5);
                        str8 = str11;
                    }
                    C3302cC2 c3302cC8 = C3302cC2.a;
                    strC4 = C3302cC2.c("agentRecoveryReset", new C5911ly1("note", strC3), new C5911ly1("failed", AbstractC5868ln2.p0(100, str8)));
                    if (strC4 == null) {
                        strC4 = "";
                    }
                    return new J5(strC4);
                }
                if (i2 <= 0 || !set.add(G5.Q)) {
                    i3 = i10;
                    str3 = str14;
                } else {
                    File file4 = AbstractC3806e6.a;
                    AbstractC3806e6.c("  RECOVER(3/3 replan) step " + e6.a + ", " + i2 + " left");
                    C3004b6 c3004b8 = this.i;
                    if (c3004b8 == null) {
                        c3004b8 = new C3004b6(1, 56, "", null, q50);
                    }
                    C3004b6 c3004b6A3 = C3004b6.a(c3004b8, null, 0, "Plan hi galat lag raha hai — naya plan bana rahi hoon…", null, null, 55);
                    this.i = c3004b6A3;
                    MayaForegroundService.T6.i(c3004b6A3);
                    u5.R = this;
                    u5.S = str13;
                    u5.T = e6;
                    u5.U = list4;
                    u5.V = str14;
                    u5.W = set;
                    u5.X = i10;
                    u5.a0 = 8;
                    objP = p(u5);
                    if (objP == xu) {
                        return xu;
                    }
                    c2736a6 = this;
                    u5.R = e6;
                    u5.S = list4;
                    u5.T = str14;
                    u5.U = set;
                    u5.V = null;
                    u5.W = null;
                    u5.X = i10;
                    u5.a0 = 9;
                    objP = c2736a6.u(str13, list4, i10, str14, (F5) objP, u5);
                    if (objP == xu) {
                        return xu;
                    }
                    i3 = i10;
                    str3 = str14;
                    list3 = (List) objP;
                    if (!list3.isEmpty()) {
                        List listL1 = AbstractC6552oM.l0(list4, i3);
                        arrayList2 = new ArrayList();
                        for (Object obj : listL1) {
                            if (((E5) obj).c == 3) {
                                arrayList2.add(obj);
                            }
                        }
                        arrayList3 = new ArrayList(AbstractC7088qM.r(arrayList2, 10));
                        i6 = 0;
                        for (Object obj2 : arrayList2) {
                            i9 = i6 + 1;
                            if (i6 < 0) {
                                AbstractC6820pM.q();
                                throw null;
                            }
                            arrayList3.add(E5.a((E5) obj2, i9, 0, 6));
                            i6 = i9;
                        }
                        arrayList4 = new ArrayList(AbstractC7088qM.r(list3, 10));
                        i7 = 0;
                        for (Object obj3 : list3) {
                            i8 = i7 + 1;
                            if (i7 < 0) {
                                AbstractC6820pM.q();
                                throw null;
                            }
                            arrayList4.add(new E5(arrayList2.size() + i7 + 1, (String) obj3, 1));
                            i7 = i8;
                        }
                        ArrayList arrayListC0 = AbstractC6552oM.c0(arrayList4, arrayList3);
                        File file5 = AbstractC3806e6.a;
                        AbstractC3806e6.c("  RECOVER replanned: " + list3);
                        C3302cC2 c3302cC9 = C3302cC2.a;
                        strC6 = C3302cC2.c("agentRecoveryReplanned", new C5911ly1[0]);
                        if (strC6 == null) {
                            strC6 = "";
                        }
                        return new I5(strC6, arrayListC0);
                    }
                }
                return new H5(AbstractC1329Mu.j(AbstractC0094Ax.k("Step ", i3 + 1, " pe atak gayi: ", e6.b, ". Ye sab try kiya — "), AbstractC6552oM.Q(set, ", ", null, null, G1.Y, 30), " — phir bhi aage nahi badh paayi. ", AbstractC5868ln2.p0(160, str3), " Us screen tak khud le jao ya dobara bolo, main wahin se pick up kar loongi."));
            case 1:
                String str17 = (String) u5.U;
                e6 = (E5) u5.T;
                String str18 = (String) u5.S;
                c2736a8 = (C2736a6) u5.R;
                Gg3.i(objP);
                str14 = str17;
                str13 = str18;
                u5.R = c2736a8;
                u5.S = str14;
                u5.T = null;
                u5.U = null;
                u5.a0 = 2;
                objP = c2736a8.g(str13, e6, (F5) objP, u5);
                if (objP == xu) {
                    return xu;
                }
                c2736a9 = c2736a8;
                str5 = str14;
                jSONObject = (JSONObject) objP;
                if (jSONObject != null) {
                    strOptString = jSONObject.optString("verb");
                } else {
                    strOptString = null;
                }
                if (strOptString == null) {
                    strOptString = "";
                }
                if (jSONObject == null) {
                    if (strOptString.equals("step_done")) {
                    }
                    C3302cC2 c3302cC10 = C3302cC2.a;
                    strC = C3302cC2.c("agentRecoveryAlreadyDone", new C5911ly1[0]);
                    if (strC == null) {
                        strC = "";
                    }
                    break;
                } else {
                    C3302cC2 c3302cC11 = C3302cC2.a;
                    strC = C3302cC2.c("agentRecoveryNoFrame", new C5911ly1[0]);
                    if (strC == null) {
                        strC = "";
                    }
                }
                C3302cC2 c3302cC12 = C3302cC2.a;
                strC2 = C3302cC2.c("agentRecoveryRetry", new C5911ly1("note", strC), new C5911ly1("failed", AbstractC5868ln2.p0(100, str5)));
                if (strC2 == null) {
                    strC2 = "";
                }
                return new J5(strC2);
            case 2:
                String str19 = (String) u5.S;
                c2736a9 = (C2736a6) u5.R;
                Gg3.i(objP);
                str5 = str19;
                jSONObject = (JSONObject) objP;
                if (jSONObject != null) {
                    strOptString = jSONObject.optString("verb");
                } else {
                    strOptString = null;
                }
                if (strOptString == null) {
                    strOptString = "";
                }
                if (jSONObject == null) {
                    if (strOptString.equals("step_done")) {
                    }
                    C3302cC2 c3302cC13 = C3302cC2.a;
                    strC = C3302cC2.c("agentRecoveryAlreadyDone", new C5911ly1[0]);
                    if (strC == null) {
                        strC = "";
                    }
                    break;
                } else {
                    C3302cC2 c3302cC14 = C3302cC2.a;
                    strC = C3302cC2.c("agentRecoveryNoFrame", new C5911ly1[0]);
                    if (strC == null) {
                        strC = "";
                    }
                }
                C3302cC2 c3302cC15 = C3302cC2.a;
                strC2 = C3302cC2.c("agentRecoveryRetry", new C5911ly1("note", strC), new C5911ly1("failed", AbstractC5868ln2.p0(100, str5)));
                if (strC2 == null) {
                    strC2 = "";
                }
                return new J5(strC2);
            case 3:
                i5 = u5.X;
                str15 = (String) u5.W;
                C5911ly1[] c5911ly1Arr = (C5911ly1[]) u5.V;
                str6 = (String) u5.U;
                c3302cC2 = (C3302cC2) u5.T;
                C5911ly1[] c5911ly1Arr2 = (C5911ly1[]) u5.S;
                str5 = (String) u5.R;
                Gg3.i(objP);
                r2 = c5911ly1Arr;
                r5 = c5911ly1Arr2;
                r2[i5] = new C5911ly1(str15, objP);
                c3302cC2.getClass();
                strC = C3302cC2.c(str6, r5);
                if (strC == null) {
                    strC = "";
                }
                C3302cC2 c3302cC16 = C3302cC2.a;
                strC2 = C3302cC2.c("agentRecoveryRetry", new C5911ly1("note", strC), new C5911ly1("failed", AbstractC5868ln2.p0(100, str5)));
                if (strC2 == null) {
                    strC2 = "";
                }
                return new J5(strC2);
            case 4:
                i4 = u5.X;
                str4 = (String) u5.T;
                list2 = (List) u5.S;
                c2736a7 = (C2736a6) u5.R;
                Gg3.i(objP);
                mayaAccessibilityService = (MayaAccessibilityService) objP;
                List listL2 = AbstractC6552oM.l0(list2, i4 + 1);
                arrayList = new ArrayList();
                it = listL2.iterator();
                while (it.hasNext()) {
                    String str110 = ((E5) it.next()).b;
                    c2736a7.getClass();
                    strJ = j(str110);
                    if (strJ != null) {
                        arrayList.add(strJ);
                    }
                }
                str7 = (String) AbstractC6552oM.S(arrayList);
                if (mayaAccessibilityService != null) {
                    strK = mayaAccessibilityService.k();
                } else {
                    strK = null;
                }
                jSONObject2 = new JSONObject();
                u5.R = c2736a7;
                u5.S = str4;
                u5.T = mayaAccessibilityService;
                u5.U = str7;
                u5.V = strK;
                u5.a0 = 5;
                if (c2736a7.h("go_back", jSONObject2, u5) == xu) {
                    return xu;
                }
                c2736a10 = c2736a7;
                str8 = str4;
                str9 = str7;
                str10 = strK;
                mayaAccessibilityService2 = mayaAccessibilityService;
                u5.R = c2736a10;
                u5.S = str8;
                u5.T = mayaAccessibilityService2;
                u5.U = str9;
                u5.V = str10;
                u5.a0 = 6;
                if (R03.b(700L, u5) == xu) {
                    return xu;
                }
                C3302cC2 c3302cC17 = C3302cC2.a;
                strC3 = C3302cC2.c("agentRecoveryBack", new C5911ly1[0]);
                if (strC3 == null) {
                    strC3 = "";
                }
                if (mayaAccessibilityService2 != null) {
                    strK2 = mayaAccessibilityService2.k();
                } else {
                    strK2 = null;
                }
                if (str9 != null) {
                    u5.R = str8;
                    u5.S = str9;
                    u5.T = strC3;
                    u5.U = null;
                    u5.V = null;
                    u5.a0 = 7;
                    objP = c2736a10.q(str9, u5);
                    if (objP == xu) {
                        return xu;
                    }
                    str11 = str8;
                    str12 = strC3;
                    C3302cC2 c3302cC18 = C3302cC2.a;
                    strC5 = C3302cC2.c("agentRecoveryReopened", new C5911ly1("app", str9), new C5911ly1("result", AbstractC5868ln2.p0(60, ((JSONObject) objP).optString("message"))));
                    if (strC5 == null) {
                        strC5 = "";
                    }
                    strC3 = AbstractC3708dj.j(str12, strC5);
                    str8 = str11;
                }
                C3302cC2 c3302cC19 = C3302cC2.a;
                strC4 = C3302cC2.c("agentRecoveryReset", new C5911ly1("note", strC3), new C5911ly1("failed", AbstractC5868ln2.p0(100, str8)));
                if (strC4 == null) {
                    strC4 = "";
                }
                return new J5(strC4);
            case 5:
                str10 = (String) u5.V;
                str9 = (String) u5.U;
                mayaAccessibilityService2 = (MayaAccessibilityService) u5.T;
                str8 = (String) u5.S;
                c2736a10 = (C2736a6) u5.R;
                Gg3.i(objP);
                u5.R = c2736a10;
                u5.S = str8;
                u5.T = mayaAccessibilityService2;
                u5.U = str9;
                u5.V = str10;
                u5.a0 = 6;
                if (R03.b(700L, u5) == xu) {
                    return xu;
                }
                C3302cC2 c3302cC110 = C3302cC2.a;
                strC3 = C3302cC2.c("agentRecoveryBack", new C5911ly1[0]);
                if (strC3 == null) {
                    strC3 = "";
                }
                if (mayaAccessibilityService2 != null) {
                    strK2 = mayaAccessibilityService2.k();
                } else {
                    strK2 = null;
                }
                if (str9 != null) {
                    u5.R = str8;
                    u5.S = str9;
                    u5.T = strC3;
                    u5.U = null;
                    u5.V = null;
                    u5.a0 = 7;
                    objP = c2736a10.q(str9, u5);
                    if (objP == xu) {
                        return xu;
                    }
                    str11 = str8;
                    str12 = strC3;
                    C3302cC2 c3302cC111 = C3302cC2.a;
                    strC5 = C3302cC2.c("agentRecoveryReopened", new C5911ly1("app", str9), new C5911ly1("result", AbstractC5868ln2.p0(60, ((JSONObject) objP).optString("message"))));
                    if (strC5 == null) {
                        strC5 = "";
                    }
                    strC3 = AbstractC3708dj.j(str12, strC5);
                    str8 = str11;
                }
                C3302cC2 c3302cC112 = C3302cC2.a;
                strC4 = C3302cC2.c("agentRecoveryReset", new C5911ly1("note", strC3), new C5911ly1("failed", AbstractC5868ln2.p0(100, str8)));
                if (strC4 == null) {
                    strC4 = "";
                }
                return new J5(strC4);
            case 6:
                str10 = (String) u5.V;
                str9 = (String) u5.U;
                mayaAccessibilityService2 = (MayaAccessibilityService) u5.T;
                str8 = (String) u5.S;
                c2736a10 = (C2736a6) u5.R;
                Gg3.i(objP);
                C3302cC2 c3302cC113 = C3302cC2.a;
                strC3 = C3302cC2.c("agentRecoveryBack", new C5911ly1[0]);
                if (strC3 == null) {
                    strC3 = "";
                }
                if (mayaAccessibilityService2 != null) {
                    strK2 = mayaAccessibilityService2.k();
                } else {
                    strK2 = null;
                }
                if (str9 != null) {
                    u5.R = str8;
                    u5.S = str9;
                    u5.T = strC3;
                    u5.U = null;
                    u5.V = null;
                    u5.a0 = 7;
                    objP = c2736a10.q(str9, u5);
                    if (objP == xu) {
                        return xu;
                    }
                    str11 = str8;
                    str12 = strC3;
                    C3302cC2 c3302cC114 = C3302cC2.a;
                    strC5 = C3302cC2.c("agentRecoveryReopened", new C5911ly1("app", str9), new C5911ly1("result", AbstractC5868ln2.p0(60, ((JSONObject) objP).optString("message"))));
                    if (strC5 == null) {
                        strC5 = "";
                    }
                    strC3 = AbstractC3708dj.j(str12, strC5);
                    str8 = str11;
                }
                C3302cC2 c3302cC115 = C3302cC2.a;
                strC4 = C3302cC2.c("agentRecoveryReset", new C5911ly1("note", strC3), new C5911ly1("failed", AbstractC5868ln2.p0(100, str8)));
                if (strC4 == null) {
                    strC4 = "";
                }
                return new J5(strC4);
            case 7:
                str12 = (String) u5.T;
                str9 = (String) u5.S;
                str11 = (String) u5.R;
                Gg3.i(objP);
                C3302cC2 c3302cC116 = C3302cC2.a;
                strC5 = C3302cC2.c("agentRecoveryReopened", new C5911ly1("app", str9), new C5911ly1("result", AbstractC5868ln2.p0(60, ((JSONObject) objP).optString("message"))));
                if (strC5 == null) {
                    strC5 = "";
                }
                strC3 = AbstractC3708dj.j(str12, strC5);
                str8 = str11;
                C3302cC2 c3302cC117 = C3302cC2.a;
                strC4 = C3302cC2.c("agentRecoveryReset", new C5911ly1("note", strC3), new C5911ly1("failed", AbstractC5868ln2.p0(100, str8)));
                if (strC4 == null) {
                    strC4 = "";
                }
                return new J5(strC4);
            case 8:
                int i12 = u5.X;
                Set set2 = (Set) u5.W;
                String str20 = (String) u5.V;
                list4 = (List) u5.U;
                E5 e7 = (E5) u5.T;
                String str21 = (String) u5.S;
                c2736a6 = (C2736a6) u5.R;
                Gg3.i(objP);
                i10 = i12;
                str13 = str21;
                set = set2;
                e6 = e7;
                str14 = str20;
                u5.R = e6;
                u5.S = list4;
                u5.T = str14;
                u5.U = set;
                u5.V = null;
                u5.W = null;
                u5.X = i10;
                u5.a0 = 9;
                objP = c2736a6.u(str13, list4, i10, str14, (F5) objP, u5);
                if (objP == xu) {
                    return xu;
                }
                i3 = i10;
                str3 = str14;
                list3 = (List) objP;
                if (!list3.isEmpty()) {
                    List listL3 = AbstractC6552oM.l0(list4, i3);
                    arrayList2 = new ArrayList();
                    while (r1.hasNext()) {
                        if (((E5) obj).c == 3) {
                            arrayList2.add(obj);
                        }
                    }
                    arrayList3 = new ArrayList(AbstractC7088qM.r(arrayList2, 10));
                    i6 = 0;
                    while (r4.hasNext()) {
                        i9 = i6 + 1;
                        if (i6 < 0) {
                            AbstractC6820pM.q();
                            throw null;
                        }
                        arrayList3.add(E5.a((E5) obj2, i9, 0, 6));
                        i6 = i9;
                    }
                    arrayList4 = new ArrayList(AbstractC7088qM.r(list3, 10));
                    i7 = 0;
                    while (r3.hasNext()) {
                        i8 = i7 + 1;
                        if (i7 < 0) {
                            AbstractC6820pM.q();
                            throw null;
                        }
                        arrayList4.add(new E5(arrayList2.size() + i7 + 1, (String) obj3, 1));
                        i7 = i8;
                    }
                    ArrayList arrayListC1 = AbstractC6552oM.c0(arrayList4, arrayList3);
                    File file6 = AbstractC3806e6.a;
                    AbstractC3806e6.c("  RECOVER replanned: " + list3);
                    C3302cC2 c3302cC20 = C3302cC2.a;
                    strC6 = C3302cC2.c("agentRecoveryReplanned", new C5911ly1[0]);
                    if (strC6 == null) {
                        strC6 = "";
                    }
                    return new I5(strC6, arrayListC1);
                }
                return new H5(AbstractC1329Mu.j(AbstractC0094Ax.k("Step ", i3 + 1, " pe atak gayi: ", e6.b, ". Ye sab try kiya — "), AbstractC6552oM.Q(set, ", ", null, null, G1.Y, 30), " — phir bhi aage nahi badh paayi. ", AbstractC5868ln2.p0(160, str3), " Us screen tak khud le jao ya dobara bolo, main wahin se pick up kar loongi."));
            case 9:
                i3 = u5.X;
                Set set3 = (Set) u5.U;
                str3 = (String) u5.T;
                list4 = (List) u5.S;
                E5 e8 = (E5) u5.R;
                Gg3.i(objP);
                set = set3;
                e6 = e8;
                list3 = (List) objP;
                if (!list3.isEmpty()) {
                    List listL4 = AbstractC6552oM.l0(list4, i3);
                    arrayList2 = new ArrayList();
                    while (r1.hasNext()) {
                        if (((E5) obj).c == 3) {
                            arrayList2.add(obj);
                        }
                    }
                    arrayList3 = new ArrayList(AbstractC7088qM.r(arrayList2, 10));
                    i6 = 0;
                    while (r4.hasNext()) {
                        i9 = i6 + 1;
                        if (i6 < 0) {
                            AbstractC6820pM.q();
                            throw null;
                        }
                        arrayList3.add(E5.a((E5) obj2, i9, 0, 6));
                        i6 = i9;
                    }
                    arrayList4 = new ArrayList(AbstractC7088qM.r(list3, 10));
                    i7 = 0;
                    while (r3.hasNext()) {
                        i8 = i7 + 1;
                        if (i7 < 0) {
                            AbstractC6820pM.q();
                            throw null;
                        }
                        arrayList4.add(new E5(arrayList2.size() + i7 + 1, (String) obj3, 1));
                        i7 = i8;
                    }
                    ArrayList arrayListC2 = AbstractC6552oM.c0(arrayList4, arrayList3);
                    File file7 = AbstractC3806e6.a;
                    AbstractC3806e6.c("  RECOVER replanned: " + list3);
                    C3302cC2 c3302cC21 = C3302cC2.a;
                    strC6 = C3302cC2.c("agentRecoveryReplanned", new C5911ly1[0]);
                    if (strC6 == null) {
                        strC6 = "";
                    }
                    return new I5(strC6, arrayListC2);
                }
                return new H5(AbstractC1329Mu.j(AbstractC0094Ax.k("Step ", i3 + 1, " pe atak gayi: ", e6.b, ". Ye sab try kiya — "), AbstractC6552oM.Q(set, ", ", null, null, G1.Y, 30), " — phir bhi aage nahi badh paayi. ", AbstractC5868ln2.p0(160, str3), " Us screen tak khud le jao ya dobara bolo, main wahin se pick up kar loongi."));
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object u(String str, List list, int i, String str2, F5 f5, InterfaceC4174fU interfaceC4174fU) {
        V5 v5;
        String str3;
        C2736a6 c2736a6;
        if (interfaceC4174fU instanceof V5) {
            v5 = (V5) interfaceC4174fU;
            int i2 = v5.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                v5.U = i2 - Integer.MIN_VALUE;
            } else {
                v5 = new V5(this, interfaceC4174fU);
            }
        } else {
            v5 = new V5(this, interfaceC4174fU);
        }
        Object objQ = v5.S;
        XU xu = XU.O;
        int i3 = v5.U;
        Q50 q50 = Q50.O;
        if (i3 == 0) {
            Gg3.i(objQ);
            List listL0 = AbstractC6552oM.l0(list, i);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listL0) {
                if (((E5) obj).c == 3) {
                    arrayList.add(obj);
                }
            }
            String strQ = AbstractC6552oM.Q(arrayList, "\n", null, null, G1.Z, 30);
            if (AbstractC8011tn2.o(strQ)) {
                strQ = "(nothing yet)";
            }
            C3302cC2 c3302cC2 = C3302cC2.a;
            String strC = C3302cC2.c("agentReplanSystem", new C5911ly1[0]);
            if (strC == null) {
                return q50;
            }
            C5911ly1 c5911ly1 = new C5911ly1("task", str);
            C5911ly1 c5911ly2 = new C5911ly1("done", strQ);
            E5 e5 = (E5) AbstractC6552oM.L(i, list);
            if (e5 == null || (str3 = e5.b) == null) {
                str3 = "(unknown)";
            }
            C5911ly1 c5911ly3 = new C5911ly1("step", str3);
            C5911ly1 c5911ly4 = new C5911ly1("reason", AbstractC5868ln2.p0(300, str2));
            String str4 = f5.b;
            if (str4 == null) {
                str4 = "unknown";
            }
            String strC2 = C3302cC2.c("agentReplanUser", c5911ly1, c5911ly2, c5911ly3, c5911ly4, new C5911ly1("app", str4), new C5911ly1("elements", AbstractC5868ln2.p0(2000, f5.a)));
            if (strC2 == null) {
                return q50;
            }
            String strG = AbstractC6136mn2.g(strC2);
            String strConcat = l().concat(strC);
            v5.R = this;
            v5.U = 1;
            objQ = C2240Vn2.q(this.c, strConcat, strG, v5);
            if (objQ == xu) {
                return xu;
            }
            c2736a6 = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c2736a6 = v5.R;
            Gg3.i(objQ);
        }
        String str5 = (String) objQ;
        if (str5 == null) {
            return q50;
        }
        c2736a6.getClass();
        List listF = B52.f(str5);
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(listF, 10));
        Iterator it = listF.iterator();
        while (it.hasNext()) {
            AbstractC0094Ax.w((String) it.next(), arrayList2);
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList2) {
            if (((String) obj2).length() > 0) {
                arrayList3.add(obj2);
            }
        }
        return AbstractC6552oM.l0(arrayList3, 4);
    }

    /* JADX WARN: Code duplicated, block: B:147:0x0edf  */
    /* JADX WARN: Code duplicated, block: B:261:0x168c  */
    /* JADX WARN: Code duplicated, block: B:263:0x1693  */
    /* JADX WARN: Code duplicated, block: B:264:0x1695 A[PHI: r57
  0x1695: PHI (r57v31 java.lang.String) = (r57v29 java.lang.String), (r57v36 java.lang.String), (r57v37 java.lang.String), (r57v38 java.lang.String) binds: [B:263:0x1693, B:275:0x16fc, B:271:0x16d7, B:266:0x16af] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:265:0x16a7  */
    /* JADX WARN: Code duplicated, block: B:268:0x16b2  */
    /* JADX WARN: Code duplicated, block: B:270:0x16cf  */
    /* JADX WARN: Code duplicated, block: B:273:0x16da  */
    /* JADX WARN: Code duplicated, block: B:274:0x16f3  */
    /* JADX WARN: Code duplicated, block: B:277:0x16ff  */
    /* JADX WARN: Code duplicated, block: B:279:0x176b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:280:0x176c  */
    /* JADX WARN: Code duplicated, block: B:283:0x178d  */
    /* JADX WARN: Code duplicated, block: B:284:0x1790  */
    /* JADX WARN: Code duplicated, block: B:286:0x17bf  */
    /* JADX WARN: Code duplicated, block: B:288:0x17d6 A[PHI: r6 r12 r14 r18 r43 r44 r57
  0x17d6: PHI (r6v54 int) = (r6v47 int), (r6v56 int) binds: [B:295:0x181f, B:287:0x17d4] A[DONT_GENERATE, DONT_INLINE]
  0x17d6: PHI (r12v46 wi) = (r12v45 wi), (r12v47 wi) binds: [B:295:0x181f, B:287:0x17d4] A[DONT_GENERATE, DONT_INLINE]
  0x17d6: PHI (r14v44 int) = (r14v41 int), (r14v46 int) binds: [B:295:0x181f, B:287:0x17d4] A[DONT_GENERATE, DONT_INLINE]
  0x17d6: PHI (r18v19 java.lang.String) = (r18v17 java.lang.String), (r18v20 java.lang.String) binds: [B:295:0x181f, B:287:0x17d4] A[DONT_GENERATE, DONT_INLINE]
  0x17d6: PHI (r43v27 java.lang.String) = (r43v26 java.lang.String), (r43v29 java.lang.String) binds: [B:295:0x181f, B:287:0x17d4] A[DONT_GENERATE, DONT_INLINE]
  0x17d6: PHI (r44v24 L5) = (r44v23 L5), (r44v25 L5) binds: [B:295:0x181f, B:287:0x17d4] A[DONT_GENERATE, DONT_INLINE]
  0x17d6: PHI (r57v34 java.lang.String) = (r57v33 java.lang.String), (r57v35 java.lang.String) binds: [B:295:0x181f, B:287:0x17d4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:289:0x17e6  */
    /* JADX WARN: Code duplicated, block: B:291:0x1804  */
    /* JADX WARN: Code duplicated, block: B:294:0x180b  */
    /* JADX WARN: Code duplicated, block: B:297:0x1822  */
    /* JADX WARN: Code duplicated, block: B:299:0x1877 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:300:0x1878  */
    /* JADX WARN: Code duplicated, block: B:303:0x1899  */
    /* JADX WARN: Code duplicated, block: B:305:0x18f1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:306:0x18f2  */
    /* JADX WARN: Code duplicated, block: B:308:0x1921  */
    /* JADX WARN: Code duplicated, block: B:310:0x1963  */
    /* JADX WARN: Code duplicated, block: B:312:0x1979  */
    /* JADX WARN: Code duplicated, block: B:313:0x197f  */
    /* JADX WARN: Code duplicated, block: B:315:0x198b  */
    /* JADX WARN: Code duplicated, block: B:318:0x1995  */
    /* JADX WARN: Code duplicated, block: B:320:0x19ac  */
    /* JADX WARN: Code duplicated, block: B:322:0x19c6  */
    /* JADX WARN: Code duplicated, block: B:326:0x1a34 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:327:0x1a35  */
    /* JADX WARN: Code duplicated, block: B:331:0x1a89  */
    /* JADX WARN: Code duplicated, block: B:332:0x1a94  */
    /* JADX WARN: Code duplicated, block: B:336:0x1ac7 A[LOOP:5: B:334:0x1ac0->B:336:0x1ac7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:339:0x1b3d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:340:0x1b3e  */
    /* JADX WARN: Code duplicated, block: B:375:0x1d95  */
    /* JADX WARN: Code duplicated, block: B:378:0x1da4 A[LOOP:8: B:373:0x1d8f->B:378:0x1da4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:402:0x1eb4  */
    /* JADX WARN: Code duplicated, block: B:405:0x1ebf  */
    /* JADX WARN: Code duplicated, block: B:408:0x1ec9  */
    /* JADX WARN: Code duplicated, block: B:413:0x1edf  */
    /* JADX WARN: Code duplicated, block: B:416:0x1eea  */
    /* JADX WARN: Code duplicated, block: B:419:0x1ef5  */
    /* JADX WARN: Code duplicated, block: B:436:0x1ed7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:437:? A[LOOP:6: B:406:0x1ec3->B:437:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:439:0x1f02 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:442:0x1eef A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:444:0x1da7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:445:0x1da2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x0a54  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:104:0x0c26 -> B:73:0x0a42). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:130:0x0ded -> B:73:0x0a42). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:223:0x1450 -> B:146:0x0edd). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:356:0x1c98 -> B:357:0x1caf). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:399:0x1e58 -> B:73:0x0a42). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object v(java.lang.String r127, java.lang.String r128, java.util.List r129, java.lang.String r130, defpackage.InterfaceC4174fU r131) {
        /*
            Method dump skipped, instruction units count: 8068
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C2736a6.v(java.lang.String, java.lang.String, java.util.List, java.lang.String, fU):java.lang.Object");
    }

    public final boolean x(String str, String str2, String str3, List list) {
        if (m()) {
            return false;
        }
        boolean zL = this.c.l();
        InterfaceC0555Fi0 interfaceC0555Fi0 = this.g;
        if (!zL) {
            interfaceC0555Fi0.j(Boolean.FALSE, "Autonomous tasks ke liye ek API key chahiye — Gemini key Settings > Advanced me daal do (ya Groq/OpenRouter).");
            return false;
        }
        C3302cC2 c3302cC2 = C3302cC2.a;
        if (C3302cC2.c("agentReasonerSystem", new C5911ly1[0]) == null) {
            interfaceC0555Fi0.j(Boolean.FALSE, "Autonomous task abhi nahi chal sakta - iske instructions is phone pe nahi aaye. Thodi der baad dobara bolo.");
            return false;
        }
        String strN = Ub3.n("task-" + Long.toString(System.currentTimeMillis(), 36) + "-" + ((int) (Math.random() * ((double) 46656))));
        if (strN == null) {
            strN = "task";
        }
        this.h = AbstractC5030if3.f(this.a, new QE1(strN), 0, new X5(this, str, str2, list, str3, null), 2);
        return true;
    }
}
