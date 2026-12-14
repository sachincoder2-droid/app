package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: hU0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4711hU0 implements InterfaceC3035bC2 {
    public static final List c = AbstractC6820pM.i("record_macro", "save_macro", "undo_last_step", "cancel_recording", "play_macro", "list_macros", "show_macro", "delete_macro");
    public final C5930m21 a;
    public final List b = c;

    public C4711hU0(C5930m21 c5930m21) {
        this.a = c5930m21;
    }

    public static Map d(String str) {
        String string = AbstractC5868ln2.s0(str).toString();
        if (string.length() == 0) {
            return R50.O;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = (AbstractC5868ln2.y(string, '=') ? AbstractC5868ln2.d0(string, new char[]{';'}, 0, 6) : Collections.singletonList(string)).iterator();
        while (it.hasNext()) {
            String string2 = AbstractC5868ln2.s0((String) it.next()).toString();
            if (string2.length() != 0) {
                int iK = AbstractC5868ln2.K(string2, '=', 0, false, 6);
                if (iK > 0) {
                    String string3 = AbstractC5868ln2.s0(string2.substring(0, iK)).toString();
                    String string4 = AbstractC5868ln2.s0(string2.substring(iK + 1)).toString();
                    if (string3.length() > 0 && string4.length() > 0) {
                        linkedHashMap.put(string3, string4);
                    }
                } else {
                    linkedHashMap.put("*", string2);
                }
            }
        }
        return linkedHashMap;
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        return this.b;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.InterfaceC3035bC2
    public final Object b(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        String strE;
        String strI;
        C5911ly1 c5911ly1;
        int i = 0;
        String strH = null;
        C4175fU0 c4175fU0 = null;
        switch (str.hashCode()) {
            case -2115491234:
                if (str.equals("record_macro")) {
                    String strJ = AbstractC0094Ax.j("name", jSONObject);
                    if (strJ.length() == 0) {
                        return AbstractC0094Ax.r("success", "message", "Task ka naam bata do — kis naam se yaad rakhun?", false);
                    }
                    String strJ2 = AbstractC0094Ax.j("intent", jSONObject);
                    List listD0 = AbstractC5868ln2.d0(jSONObject.optString("param_name"), new char[]{',', ';'}, 0, 6);
                    ArrayList arrayList = new ArrayList();
                    Iterator it = listD0.iterator();
                    while (it.hasNext()) {
                        String string = AbstractC5868ln2.s0((String) it.next()).toString();
                        if (string.length() == 0) {
                            string = null;
                        }
                        if (string != null) {
                            arrayList.add(string);
                        }
                    }
                    String strT = this.a.t(strJ, strJ2, arrayList);
                    return strT == null ? AbstractC0094Ax.r("success", "message", "Theek hai, dekh rahi hoon 👀 — ab kar ke dikhao, main seekh rahi hoon.", true) : AbstractC0094Ax.r("success", "message", strT, false);
                }
                break;
            case -423471048:
                if (str.equals("delete_macro")) {
                    String strJ3 = AbstractC0094Ax.j("name", jSONObject);
                    MayaForegroundService mayaForegroundService = this.a.a;
                    C3907eU0 c3907eU0 = mayaForegroundService.u1;
                    if (c3907eU0 == null) {
                        c3907eU0 = null;
                    }
                    C2837aU0 c2837aU0E = c3907eU0.e(strJ3);
                    if (c2837aU0E == null) {
                        strH = AbstractC6079mb1.e("'", strJ3, "' naam ka task mila hi nahi.");
                    } else if (c2837aU0E.i) {
                        strH = NK.h(new StringBuilder("'"), c2837aU0E.b, "' built-in task hai — ye app ke saath aata hai aur delete nahi hota. Badalna ho to isi naam se dobara sikha do.");
                    } else {
                        C3907eU0 c3907eU1 = mayaForegroundService.u1;
                        if (c3907eU1 == null) {
                            c3907eU1 = null;
                        }
                        c3907eU1.d(c2837aU0E.a);
                    }
                    return strH == null ? AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", strJ3, "' wala task hata diya."), true) : AbstractC0094Ax.r("success", "message", strH, false);
                }
                break;
            case 274128104:
                if (str.equals("list_macros")) {
                    C3907eU0 c3907eU2 = this.a.a.u1;
                    List listA = (c3907eU2 != null ? c3907eU2 : null).a();
                    return AbstractC0094Ax.r("success", "message", listA.isEmpty() ? "Abhi tak koi task nahi sikhaya hai. Bolo 'ye task seekho' kuch sikhane ke liye." : AbstractC6079mb1.e("Ye tasks aate hain mujhe: ", AbstractC6552oM.Q(listA, ", ", null, null, C6724p01.Z, 30), "."), true);
                }
                break;
            case 1119676426:
                if (str.equals("show_macro")) {
                    C5930m21 c5930m21 = this.a;
                    String strJ4 = AbstractC0094Ax.j("name", jSONObject);
                    C3907eU0 c3907eU3 = c5930m21.a.u1;
                    if (c3907eU3 == null) {
                        c3907eU3 = null;
                    }
                    C2837aU0 c2837aU0E2 = c3907eU3.e(strJ4);
                    if (c2837aU0E2 == null) {
                        strI = AbstractC6079mb1.e("'", strJ4, "' naam ka task mila nahi — list_macros se dekho kya kya sikhaya hai.");
                    } else {
                        List list = c2837aU0E2.e;
                        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(list, 10));
                        for (Object obj : list) {
                            int i2 = i + 1;
                            if (i < 0) {
                                AbstractC6820pM.q();
                                throw null;
                            }
                            arrayList2.add(i2 + ") " + MayaForegroundService.V1((C4175fU0) obj));
                            i = i2;
                        }
                        String strQ = AbstractC6552oM.Q(arrayList2, "; ", null, null, null, 62);
                        List listB = c2837aU0E2.b();
                        List list2 = listB.isEmpty() ^ true ? listB : null;
                        if (list2 == null || (strE = AbstractC6079mb1.e(" Har baar poochhne wali cheezein: ", AbstractC6552oM.Q(list2, ", ", null, null, null, 62), ".")) == null) {
                            strE = "";
                        }
                        int size = list.size();
                        StringBuilder sb = new StringBuilder("'");
                        NK.i(size, c2837aU0E2.b, "' (", " steps): ", sb);
                        strI = AbstractC1329Mu.i(strQ, ".", strE, sb);
                    }
                    return AbstractC0094Ax.r("success", "message", strI, true);
                }
                break;
            case 1301239404:
                if (str.equals("cancel_recording")) {
                    C5911ly1 c5911ly1A = this.a.a();
                    return AbstractC0094Ax.r("success", "message", (String) c5911ly1A.P, ((Boolean) c5911ly1A.O).booleanValue());
                }
                break;
            case 1406529162:
                if (str.equals("save_macro")) {
                    return AbstractC5030if3.h(C1303Mn1.P, new C4443gU0(this, jSONObject, null), interfaceC4174fU);
                }
                break;
            case 1719230778:
                if (str.equals("undo_last_step")) {
                    MayaForegroundService mayaForegroundService2 = this.a.a;
                    synchronized (mayaForegroundService2.w1) {
                        try {
                            if (mayaForegroundService2.x1) {
                                synchronized (mayaForegroundService2.B1) {
                                    if (!mayaForegroundService2.B1.isEmpty()) {
                                        List list3 = mayaForegroundService2.B1;
                                        c4175fU0 = (C4175fU0) list3.remove(list3.size() - 1);
                                        break;
                                    }
                                }
                                if (c4175fU0 == null) {
                                    c5911ly1 = new C5911ly1(Boolean.FALSE, "Abhi tak koi step record hi nahi hua — seedha sahi wala action karo.");
                                } else {
                                    MayaForegroundService.l0(mayaForegroundService2);
                                    mayaForegroundService2.Y2();
                                    MayaForegroundService.F2("undo → " + MayaForegroundService.V1(c4175fU0));
                                    c5911ly1 = new C5911ly1(Boolean.TRUE, "Aakhri step (" + MayaForegroundService.V1(c4175fU0) + ") hata diya — ab wo step sahi se karke dikhao.");
                                }
                            } else {
                                c5911ly1 = new C5911ly1(Boolean.FALSE, "Abhi koi task record nahi ho raha.");
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return AbstractC0094Ax.r("success", "message", (String) c5911ly1.P, ((Boolean) c5911ly1.O).booleanValue());
                }
                break;
            case 1919832833:
                if (str.equals("play_macro")) {
                    String strJ5 = AbstractC0094Ax.j("name", jSONObject);
                    C7586sC2 c7586sC2N = this.a.n(strJ5, d(jSONObject.optString("param")));
                    if (c7586sC2N == null) {
                        return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Chalu kar rahi hoon '", strJ5, "' ✨"), true);
                    }
                    String str2 = c7586sC2N.a;
                    String str3 = c7586sC2N.b;
                    JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", str2, false);
                    if (str3 == null || AbstractC8011tn2.o(str3)) {
                        return jSONObjectR;
                    }
                    jSONObjectR.put("_reason", str3);
                    return jSONObjectR;
                }
                break;
        }
        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List c() {
        return AbstractC6820pM.i(C7854tC2.a("record_macro"), C7854tC2.a("save_macro"), C7854tC2.a("undo_last_step"), C7854tC2.a("cancel_recording"), C7854tC2.a("play_macro"), C7854tC2.a("list_macros"), C7854tC2.a("show_macro"), C7854tC2.a("delete_macro"));
    }
}
