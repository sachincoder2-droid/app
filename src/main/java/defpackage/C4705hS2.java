package defpackage;

import android.app.DownloadManager;
import android.content.Context;
import android.database.Cursor;
import android.os.Build;
import android.os.SystemClock;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.regex.Matcher;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: hS2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4705hS2 implements InterfaceC3035bC2 {
    public static final List d = AbstractC6820pM.i("web_open", "web_read", "web_fill", "web_click", "web_submit", "web_close");
    public final Context a;
    public final List b = d;
    public final C0772Hk1 c = AbstractC9162y53.a();

    public C4705hS2(Context context) {
        this.a = context;
    }

    public static JSONObject i() throws JSONException {
        JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "Ye 'Sign in with Google' hai - Google apna sign-in kisi app ke andar wale browser me nahi chalne deta. User se poochho 'Chrome me kholun?'; haan pe web_open(in_chrome=true). Chrome me main sirf normal screen tools se madad kar sakti hun.", false);
        if (!AbstractC8011tn2.o("blocked_by_os")) {
            jSONObjectR.put("_reason", "blocked_by_os");
        }
        return jSONObjectR;
    }

    public static String j(C4973iS2 c4973iS2, boolean z) {
        String str;
        if (z) {
            return "password";
        }
        int iC = c4973iS2.c();
        if (iC == 1) {
            str = "FIELD";
        } else if (iC == 2) {
            str = "CHOICE";
        } else if (iC == 3) {
            str = "SELECT";
        } else if (iC == 4) {
            str = "BUTTON";
        } else {
            if (iC != 5) {
                throw null;
            }
            str = "LINK";
        }
        StringBuilder sbI = AbstractC6079mb1.i(str.toLowerCase(Locale.ROOT), "/");
        sbI.append(c4973iS2.c);
        return sbI.toString();
    }

    public static JSONObject k() throws JSONException {
        JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "Maya ka browser abhi khula nahi hai - pehle web_open se website kholo.", false);
        if (!AbstractC8011tn2.o("nothing_to_do")) {
            jSONObjectR.put("_reason", "nothing_to_do");
        }
        return jSONObjectR;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0042  */
    public static JSONObject o(C4973iS2 c4973iS2, String str) throws JSONException {
        String strA;
        String str2;
        String strE;
        int iHashCode = str.hashCode();
        if (iHashCode != 109757337) {
            if (iHashCode == 270940796) {
                if (str.equals("disabled")) {
                    strA = c4973iS2.a();
                    str2 = "' abhi band (disabled) hai - shayad koi zaroori field khaali hai. Kuch dabaya nahi.";
                }
                strE = AbstractC6079mb1.e("'", strA, str2);
            } else if (iHashCode == 1069449574 && str.equals("missing")) {
                strE = AbstractC1329Mu.g("Page badal gaya, #", c4973iS2.a, " nahi mila - kuch dabaya nahi. web_read karo.");
            }
            strA = c4973iS2.a();
            str2 = "' daba nahi paayi (page ne jawab nahi diya).";
            strE = AbstractC6079mb1.e("'", strA, str2);
        } else if (str.equals("stale")) {
            strE = AbstractC1329Mu.g("Page badal gaya, #", c4973iS2.a, " nahi mila - kuch dabaya nahi. web_read karo.");
        } else {
            strA = c4973iS2.a();
            str2 = "' daba nahi paayi (page ne jawab nahi diya).";
            strE = AbstractC6079mb1.e("'", strA, str2);
        }
        String str3 = str.equals("disabled") ? "nothing_to_do" : "stale";
        JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", strE, false);
        if (!AbstractC8011tn2.o(str3)) {
            jSONObjectR.put("_reason", str3);
        }
        return jSONObjectR;
    }

    public static String p(String str, int i, String str2) {
        return NK.h(AbstractC0094Ax.k("#", i, " '", str, "' ("), str2, ") - ye field aap khud bharo. Maine use screen pe highlight kar diya hai. User se iski value BOLNE ko mat kaho aur khud kabhi mat bharna; bas bolo 'ye field aap khud bhar do', phir aage badho.");
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        return this.b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // defpackage.InterfaceC3035bC2
    public final Object b(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        XR2 xr2;
        Object obj;
        C4705hS2 c4705hS2;
        Object nu1;
        String str2;
        String str3;
        if (interfaceC4174fU instanceof XR2) {
            xr2 = (XR2) interfaceC4174fU;
            int i = xr2.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                xr2.U = i - Integer.MIN_VALUE;
            } else {
                xr2 = new XR2(this, interfaceC4174fU);
            }
        } else {
            xr2 = new XR2(this, interfaceC4174fU);
        }
        Object obj2 = xr2.S;
        XU xu = XU.O;
        int i2 = xr2.U;
        if (i2 == 0) {
            Gg3.i(obj2);
            xr2.R = this;
            xr2.U = 1;
            Object objF = f(str, jSONObject, xr2);
            if (objF == xu) {
                return xu;
            }
            obj = objF;
            c4705hS2 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C4705hS2 c4705hS3 = xr2.R;
            Gg3.i(obj2);
            obj = obj2;
            c4705hS2 = c4705hS3;
        }
        JSONObject jSONObject2 = (JSONObject) obj;
        CopyOnWriteArrayList copyOnWriteArrayList = AbstractC6961pt.a;
        Context context = c4705hS2.a;
        CopyOnWriteArrayList copyOnWriteArrayList2 = AbstractC6961pt.a;
        ArrayList arrayList = new ArrayList();
        Iterator it = copyOnWriteArrayList2.iterator();
        while (true) {
            String strE = null;
            if (!it.hasNext()) {
                strE = arrayList.isEmpty() ? null : AbstractC6079mb1.e("Download: ", AbstractC6552oM.Q(arrayList, "; ", null, null, null, 62), ".");
                if (strE != null) {
                    jSONObject2.put("message", jSONObject2.optString("message") + "\n\n" + strE);
                }
                return obj;
            }
            C6693ot c6693ot = (C6693ot) it.next();
            CopyOnWriteArrayList copyOnWriteArrayList3 = AbstractC6961pt.a;
            String str4 = Build.VERSION.SDK_INT >= 29 ? "ho gaya, phone ke Download folder me hai" : "ho gaya, Maya app ke Download folder me hai";
            if (c6693ot.b < 0) {
                Boolean bool = c6693ot.c;
                str3 = str4;
                if (!AbstractC2894ag3.b(bool, Boolean.TRUE)) {
                    if (AbstractC2894ag3.b(bool, Boolean.FALSE)) {
                        str3 = "nahi hua (site ne file nahi di)";
                    } else {
                        if (bool != null) {
                            throw new C6288nN();
                        }
                        str3 = "save ho raha hai";
                    }
                }
            } else {
                Object systemService = context.getSystemService("download");
                DownloadManager downloadManager = systemService instanceof DownloadManager ? (DownloadManager) systemService : null;
                String str5 = "pata nahi";
                if (downloadManager == null) {
                    str3 = "pata nahi";
                } else {
                    try {
                        Cursor cursorQuery = downloadManager.query(new DownloadManager.Query().setFilterById(c6693ot.b));
                        if (cursorQuery != null) {
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    int i3 = cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow("status"));
                                    if (i3 != 4) {
                                        str2 = str4;
                                        if (i3 != 8) {
                                            str2 = i3 != 16 ? "chal raha hai" : "fail ho gaya (site ne file nahi di ya network gaya)";
                                        }
                                    } else {
                                        str2 = "ruka hua hai (network ka intezaar)";
                                    }
                                } else {
                                    str2 = "cancel ho gaya";
                                }
                                AbstractC8254uh3.a(cursorQuery, null);
                                nu1 = str2;
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    AbstractC8254uh3.a(cursorQuery, th);
                                    throw th2;
                                }
                            }
                        } else {
                            nu1 = "pata nahi";
                        }
                    } catch (Throwable th3) {
                        nu1 = new NU1(th3);
                    }
                    Object obj3 = str5;
                    if (!(nu1 instanceof NU1)) {
                        obj3 = nu1;
                    }
                    str3 = (String) obj3;
                }
            }
            if (!str3.equals(c6693ot.d)) {
                c6693ot.d = str3;
                strE = AbstractC1258Mc0.j("'", c6693ot.a, "' - ", str3);
            }
            if (strE != null) {
                arrayList.add(strE);
            }
        }
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List c() {
        return AbstractC6820pM.i(C7854tC2.a("web_open"), C7854tC2.a("web_read"), C7854tC2.a("web_fill"), C7854tC2.a("web_click"), C7854tC2.a("web_submit"), C7854tC2.a("web_close"));
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0118 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object d(Integer num, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        UR2 ur2;
        C4705hS2 c4705hS2;
        GS2 gs2;
        C4705hS2 c4705hS3;
        C4973iS2 c4973iS2;
        if (interfaceC4174fU instanceof UR2) {
            ur2 = (UR2) interfaceC4174fU;
            int i = ur2.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                ur2.W = i - Integer.MIN_VALUE;
            } else {
                ur2 = new UR2(this, interfaceC4174fU);
            }
        } else {
            ur2 = new UR2(this, interfaceC4174fU);
        }
        Object objR = ur2.U;
        XU xu = XU.O;
        int i2 = ur2.W;
        if (i2 == 0) {
            Gg3.i(objR);
            ur2.R = this;
            ur2.W = 1;
            objR = r(num, ur2);
            if (objR == xu) {
                return xu;
            }
            c4705hS2 = this;
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    Gg3.i(objR);
                }
                if (i2 == 3) {
                    c4973iS2 = ur2.T;
                    gs2 = ur2.S;
                    c4705hS3 = ur2.R;
                    Gg3.i(objR);
                    ur2.R = null;
                    ur2.S = null;
                    ur2.T = null;
                    ur2.W = 4;
                    objR = c4705hS3.m(gs2, c4973iS2, ur2);
                    if (objR == xu) {
                        return xu;
                    }
                } else {
                    if (i2 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(objR);
                }
                return objR;
            }
            c4705hS2 = ur2.R;
            Gg3.i(objR);
        }
        TR2 tr2 = (TR2) objR;
        if (tr2 instanceof RR2) {
            return ((RR2) tr2).a;
        }
        SR2 sr2 = (SR2) tr2;
        C4973iS2 c4973iS3 = sr2.b;
        boolean zB = c4973iS3.b();
        int i3 = c4973iS3.a;
        if (zB && c4973iS3.c() != 2) {
            JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC1329Mu.g("#", i3, " field hai, button nahi - isme likhna ho to web_fill."), false);
            if (!AbstractC8011tn2.o("needs_input")) {
                jSONObjectR.put("_reason", "needs_input");
            }
            return jSONObjectR;
        }
        Set set = AbstractC0015Ad0.a;
        GS2 gs3 = sr2.a;
        C9571zd0 c9571zd0A = AbstractC0015Ad0.a(c4973iS3, gs3);
        if (c9571zd0A.a == 3) {
            c4705hS2.getClass();
            return i();
        }
        if (c9571zd0A.a()) {
            if (c9571zd0A.b) {
                JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.l(AbstractC0094Ax.k("#", i3, " '", c4973iS3.a(), "' FINAL button hai - web_click se nahi dabaungi. web_submit(id="), i3, ") chalao: wo pehle user ko preview sunayega aur unki haan ke baad hi dabega."), false);
                if (!AbstractC8011tn2.o("needs_input")) {
                    jSONObjectR2.put("_reason", "needs_input");
                }
                return jSONObjectR2;
            }
            ur2.R = null;
            ur2.W = 2;
            objR = c4705hS2.n(gs3, c4973iS3, "cod", ur2);
            return objR == xu ? xu : objR;
        }
        C2713a11 c2713a11 = C2713a11.a;
        Context context = c4705hS2.a;
        ur2.R = c4705hS2;
        ur2.S = gs3;
        ur2.T = c4973iS3;
        ur2.W = 3;
        if (c2713a11.c(context, ur2) == xu) {
            return xu;
        }
        gs2 = gs3;
        c4705hS3 = c4705hS2;
        c4973iS2 = c4973iS3;
        ur2.R = null;
        ur2.S = null;
        ur2.T = null;
        ur2.W = 4;
        objR = c4705hS3.m(gs2, c4973iS2, ur2);
        if (objR == xu) {
            return xu;
        }
        return objR;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(InterfaceC4174fU interfaceC4174fU) throws JSONException {
        VR2 vr2;
        if (interfaceC4174fU instanceof VR2) {
            vr2 = (VR2) interfaceC4174fU;
            int i = vr2.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                vr2.T = i - Integer.MIN_VALUE;
            } else {
                vr2 = new VR2(this, interfaceC4174fU);
            }
        } else {
            vr2 = new VR2(this, interfaceC4174fU);
        }
        Object objD = vr2.R;
        XU xu = XU.O;
        int i2 = vr2.T;
        if (i2 == 0) {
            Gg3.i(objD);
            C2713a11 c2713a11 = C2713a11.a;
            vr2.T = 1;
            objD = c2713a11.d(vr2);
            if (objD == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objD);
        }
        boolean zBooleanValue = ((Boolean) objD).booleanValue();
        File file = AbstractC3806e6.a;
        AbstractC6079mb1.k("WEB close was_open=", zBooleanValue);
        if (zBooleanValue) {
            return AbstractC0094Ax.r("success", "message", "Browser band kar diya. Login wale sites yaad rahenge.", true);
        }
        JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "Browser pehle se band hai.", true);
        if (AbstractC8011tn2.o("nothing_to_do")) {
            return jSONObjectR;
        }
        jSONObjectR.put("_reason", "nothing_to_do");
        return jSONObjectR;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:101:0x01da A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:115:0x0213 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:129:0x0266 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:60:0x0117 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:74:0x014f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:87:0x019e A[RETURN] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v34 */
    /* JADX WARN: Type inference failed for: r7v41 */
    /* JADX WARN: Type inference failed for: r7v47 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v53 */
    /* JADX WARN: Type inference failed for: r7v59 */
    /* JADX WARN: Type inference failed for: r7v66 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v71 */
    /* JADX WARN: Type inference failed for: r7v72 */
    /* JADX WARN: Type inference failed for: r7v74 */
    /* JADX WARN: Type inference failed for: r7v75 */
    /* JADX WARN: Type inference failed for: r7v77 */
    /* JADX WARN: Type inference failed for: r7v78 */
    /* JADX WARN: Type inference failed for: r7v80 */
    /* JADX WARN: Type inference failed for: r7v81 */
    /* JADX WARN: Type inference failed for: r7v83 */
    /* JADX WARN: Type inference failed for: r7v84 */
    /* JADX WARN: Type inference failed for: r7v86 */
    /* JADX WARN: Type inference failed for: r7v87 */
    /* JADX WARN: Type inference failed for: r7v9 */
    public final Object f(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        WR2 wr2;
        C0772Hk1 c0772Hk1;
        C4705hS2 c4705hS2;
        C4705hS2 c4705hS3;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        C0772Hk1 c0772Hk2;
        C4705hS2 c4705hS4;
        C0772Hk1 c0772Hk3;
        C4705hS2 c4705hS5;
        C4705hS2 c4705hS6;
        InterfaceC0460Ek1 interfaceC0460Ek2;
        C0772Hk1 c0772Hk4;
        C4705hS2 c4705hS7;
        if (interfaceC4174fU instanceof WR2) {
            wr2 = (WR2) interfaceC4174fU;
            int i = wr2.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                wr2.W = i - Integer.MIN_VALUE;
            } else {
                wr2 = new WR2(this, interfaceC4174fU);
            }
        } else {
            wr2 = new WR2(this, interfaceC4174fU);
        }
        Object objL = wr2.U;
        XU xu = XU.O;
        try {
            try {
                try {
                    try {
                        try {
                            try {
                                switch (wr2.W) {
                                    case 0:
                                        Gg3.i(objL);
                                        int iHashCode = str.hashCode();
                                        C0772Hk1 c0772Hk5 = this.c;
                                        switch (iHashCode) {
                                            case -812964643:
                                                if (str.equals("web_click")) {
                                                    wr2.R = this;
                                                    wr2.S = jSONObject;
                                                    wr2.T = c0772Hk5;
                                                    wr2.W = 7;
                                                    if (c0772Hk5.d(wr2, null) == xu) {
                                                        return xu;
                                                    }
                                                    c0772Hk1 = c0772Hk5;
                                                    c4705hS2 = this;
                                                    Set set = AbstractC6043mS2.a;
                                                    Integer numC = AbstractC6043mS2.c(jSONObject.opt("id"));
                                                    wr2.R = c0772Hk1;
                                                    wr2.S = null;
                                                    wr2.T = null;
                                                    wr2.W = 8;
                                                    objL = c4705hS2.d(numC, wr2);
                                                    str = c0772Hk1;
                                                    if (objL == xu) {
                                                        return xu;
                                                    }
                                                    JSONObject jSONObject2 = (JSONObject) objL;
                                                    ((C0772Hk1) str).f(null);
                                                    return jSONObject2;
                                                }
                                                return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                                            case -812958387:
                                                if (str.equals("web_close")) {
                                                    wr2.R = this;
                                                    wr2.S = c0772Hk5;
                                                    wr2.W = 11;
                                                    if (c0772Hk5.d(wr2, null) == xu) {
                                                        return xu;
                                                    }
                                                    c4705hS3 = this;
                                                    interfaceC0460Ek1 = c0772Hk5;
                                                    wr2.R = interfaceC0460Ek1;
                                                    wr2.S = null;
                                                    wr2.W = 12;
                                                    objL = c4705hS3.e(wr2);
                                                    str = interfaceC0460Ek1;
                                                    if (objL == xu) {
                                                        return xu;
                                                    }
                                                    JSONObject jSONObject3 = (JSONObject) objL;
                                                    ((C0772Hk1) str).f(null);
                                                    return jSONObject3;
                                                }
                                                return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                                            case -718874738:
                                                if (str.equals("web_fill")) {
                                                    wr2.R = this;
                                                    wr2.S = jSONObject;
                                                    wr2.T = c0772Hk5;
                                                    wr2.W = 5;
                                                    if (c0772Hk5.d(wr2, null) == xu) {
                                                        return xu;
                                                    }
                                                    c0772Hk2 = c0772Hk5;
                                                    c4705hS4 = this;
                                                    wr2.R = c0772Hk2;
                                                    wr2.S = null;
                                                    wr2.T = null;
                                                    wr2.W = 6;
                                                    objL = c4705hS4.g(jSONObject, wr2);
                                                    str = c0772Hk2;
                                                    if (objL == xu) {
                                                        return xu;
                                                    }
                                                    JSONObject jSONObject4 = (JSONObject) objL;
                                                    ((C0772Hk1) str).f(null);
                                                    return jSONObject4;
                                                }
                                                return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                                            case -718600107:
                                                if (str.equals("web_open")) {
                                                    wr2.R = this;
                                                    wr2.S = jSONObject;
                                                    wr2.T = c0772Hk5;
                                                    wr2.W = 1;
                                                    if (c0772Hk5.d(wr2, null) == xu) {
                                                        return xu;
                                                    }
                                                    c0772Hk3 = c0772Hk5;
                                                    c4705hS5 = this;
                                                    String string = AbstractC5868ln2.s0(jSONObject.optString("url")).toString();
                                                    boolean zOptBoolean = jSONObject.optBoolean("in_chrome", false);
                                                    wr2.R = c0772Hk3;
                                                    wr2.S = null;
                                                    wr2.T = null;
                                                    wr2.W = 2;
                                                    objL = c4705hS5.l(wr2, string, zOptBoolean);
                                                    str = c0772Hk3;
                                                    if (objL == xu) {
                                                        return xu;
                                                    }
                                                    JSONObject jSONObject5 = (JSONObject) objL;
                                                    ((C0772Hk1) str).f(null);
                                                    return jSONObject5;
                                                }
                                                return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                                            case -718521439:
                                                if (str.equals("web_read")) {
                                                    wr2.R = this;
                                                    wr2.S = c0772Hk5;
                                                    wr2.W = 3;
                                                    if (c0772Hk5.d(wr2, null) == xu) {
                                                        return xu;
                                                    }
                                                    c4705hS6 = this;
                                                    interfaceC0460Ek2 = c0772Hk5;
                                                    wr2.R = interfaceC0460Ek2;
                                                    wr2.S = null;
                                                    wr2.W = 4;
                                                    objL = c4705hS6.q(wr2);
                                                    str = interfaceC0460Ek2;
                                                    if (objL == xu) {
                                                        return xu;
                                                    }
                                                    JSONObject jSONObject6 = (JSONObject) objL;
                                                    ((C0772Hk1) str).f(null);
                                                    return jSONObject6;
                                                }
                                                return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                                            case 1034079075:
                                                if (str.equals("web_submit")) {
                                                    wr2.R = this;
                                                    wr2.S = jSONObject;
                                                    wr2.T = c0772Hk5;
                                                    wr2.W = 9;
                                                    if (c0772Hk5.d(wr2, null) == xu) {
                                                        return xu;
                                                    }
                                                    c0772Hk4 = c0772Hk5;
                                                    c4705hS7 = this;
                                                    Set set2 = AbstractC6043mS2.a;
                                                    Integer numC2 = AbstractC6043mS2.c(jSONObject.opt("id"));
                                                    boolean zOptBoolean2 = jSONObject.optBoolean("confirmed", false);
                                                    wr2.R = c0772Hk4;
                                                    wr2.S = null;
                                                    wr2.T = null;
                                                    wr2.W = 10;
                                                    objL = c4705hS7.t(numC2, zOptBoolean2, wr2);
                                                    str = c0772Hk4;
                                                    if (objL == xu) {
                                                        return xu;
                                                    }
                                                    JSONObject jSONObject7 = (JSONObject) objL;
                                                    ((C0772Hk1) str).f(null);
                                                    return jSONObject7;
                                                }
                                                return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                                            default:
                                                return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                                        }
                                    case 1:
                                        C0772Hk1 c0772Hk6 = wr2.T;
                                        jSONObject = (JSONObject) wr2.S;
                                        c4705hS5 = (C4705hS2) wr2.R;
                                        Gg3.i(objL);
                                        c0772Hk3 = c0772Hk6;
                                        String string2 = AbstractC5868ln2.s0(jSONObject.optString("url")).toString();
                                        boolean zOptBoolean3 = jSONObject.optBoolean("in_chrome", false);
                                        wr2.R = c0772Hk3;
                                        wr2.S = null;
                                        wr2.T = null;
                                        wr2.W = 2;
                                        objL = c4705hS5.l(wr2, string2, zOptBoolean3);
                                        str = c0772Hk3;
                                        if (objL == xu) {
                                            return xu;
                                        }
                                        JSONObject jSONObject8 = (JSONObject) objL;
                                        ((C0772Hk1) str).f(null);
                                        return jSONObject8;
                                    case 2:
                                        InterfaceC0460Ek1 interfaceC0460Ek3 = (InterfaceC0460Ek1) wr2.R;
                                        Gg3.i(objL);
                                        str = interfaceC0460Ek3;
                                        JSONObject jSONObject9 = (JSONObject) objL;
                                        ((C0772Hk1) str).f(null);
                                        return jSONObject9;
                                    case 3:
                                        InterfaceC0460Ek1 interfaceC0460Ek4 = (InterfaceC0460Ek1) wr2.S;
                                        c4705hS6 = (C4705hS2) wr2.R;
                                        Gg3.i(objL);
                                        interfaceC0460Ek2 = interfaceC0460Ek4;
                                        wr2.R = interfaceC0460Ek2;
                                        wr2.S = null;
                                        wr2.W = 4;
                                        objL = c4705hS6.q(wr2);
                                        str = interfaceC0460Ek2;
                                        if (objL == xu) {
                                            return xu;
                                        }
                                        JSONObject jSONObject10 = (JSONObject) objL;
                                        ((C0772Hk1) str).f(null);
                                        return jSONObject10;
                                    case 4:
                                        InterfaceC0460Ek1 interfaceC0460Ek5 = (InterfaceC0460Ek1) wr2.R;
                                        Gg3.i(objL);
                                        str = interfaceC0460Ek5;
                                        JSONObject jSONObject11 = (JSONObject) objL;
                                        ((C0772Hk1) str).f(null);
                                        return jSONObject11;
                                    case 5:
                                        C0772Hk1 c0772Hk7 = wr2.T;
                                        jSONObject = (JSONObject) wr2.S;
                                        c4705hS4 = (C4705hS2) wr2.R;
                                        Gg3.i(objL);
                                        c0772Hk2 = c0772Hk7;
                                        wr2.R = c0772Hk2;
                                        wr2.S = null;
                                        wr2.T = null;
                                        wr2.W = 6;
                                        objL = c4705hS4.g(jSONObject, wr2);
                                        str = c0772Hk2;
                                        if (objL == xu) {
                                            return xu;
                                        }
                                        JSONObject jSONObject12 = (JSONObject) objL;
                                        ((C0772Hk1) str).f(null);
                                        return jSONObject12;
                                    case 6:
                                        InterfaceC0460Ek1 interfaceC0460Ek6 = (InterfaceC0460Ek1) wr2.R;
                                        Gg3.i(objL);
                                        str = interfaceC0460Ek6;
                                        JSONObject jSONObject13 = (JSONObject) objL;
                                        ((C0772Hk1) str).f(null);
                                        return jSONObject13;
                                    case 7:
                                        C0772Hk1 c0772Hk8 = wr2.T;
                                        jSONObject = (JSONObject) wr2.S;
                                        c4705hS2 = (C4705hS2) wr2.R;
                                        Gg3.i(objL);
                                        c0772Hk1 = c0772Hk8;
                                        Set set3 = AbstractC6043mS2.a;
                                        Integer numC3 = AbstractC6043mS2.c(jSONObject.opt("id"));
                                        wr2.R = c0772Hk1;
                                        wr2.S = null;
                                        wr2.T = null;
                                        wr2.W = 8;
                                        objL = c4705hS2.d(numC3, wr2);
                                        str = c0772Hk1;
                                        if (objL == xu) {
                                            return xu;
                                        }
                                        JSONObject jSONObject14 = (JSONObject) objL;
                                        ((C0772Hk1) str).f(null);
                                        return jSONObject14;
                                    case 8:
                                        InterfaceC0460Ek1 interfaceC0460Ek7 = (InterfaceC0460Ek1) wr2.R;
                                        Gg3.i(objL);
                                        str = interfaceC0460Ek7;
                                        JSONObject jSONObject15 = (JSONObject) objL;
                                        ((C0772Hk1) str).f(null);
                                        return jSONObject15;
                                    case 9:
                                        C0772Hk1 c0772Hk9 = wr2.T;
                                        jSONObject = (JSONObject) wr2.S;
                                        c4705hS7 = (C4705hS2) wr2.R;
                                        Gg3.i(objL);
                                        c0772Hk4 = c0772Hk9;
                                        Set set4 = AbstractC6043mS2.a;
                                        Integer numC4 = AbstractC6043mS2.c(jSONObject.opt("id"));
                                        boolean zOptBoolean4 = jSONObject.optBoolean("confirmed", false);
                                        wr2.R = c0772Hk4;
                                        wr2.S = null;
                                        wr2.T = null;
                                        wr2.W = 10;
                                        objL = c4705hS7.t(numC4, zOptBoolean4, wr2);
                                        str = c0772Hk4;
                                        if (objL == xu) {
                                            return xu;
                                        }
                                        JSONObject jSONObject16 = (JSONObject) objL;
                                        ((C0772Hk1) str).f(null);
                                        return jSONObject16;
                                    case 10:
                                        InterfaceC0460Ek1 interfaceC0460Ek8 = (InterfaceC0460Ek1) wr2.R;
                                        Gg3.i(objL);
                                        str = interfaceC0460Ek8;
                                        JSONObject jSONObject17 = (JSONObject) objL;
                                        ((C0772Hk1) str).f(null);
                                        return jSONObject17;
                                    case 11:
                                        InterfaceC0460Ek1 interfaceC0460Ek9 = (InterfaceC0460Ek1) wr2.S;
                                        c4705hS3 = (C4705hS2) wr2.R;
                                        Gg3.i(objL);
                                        interfaceC0460Ek1 = interfaceC0460Ek9;
                                        wr2.R = interfaceC0460Ek1;
                                        wr2.S = null;
                                        wr2.W = 12;
                                        objL = c4705hS3.e(wr2);
                                        str = interfaceC0460Ek1;
                                        if (objL == xu) {
                                            return xu;
                                        }
                                        JSONObject jSONObject18 = (JSONObject) objL;
                                        ((C0772Hk1) str).f(null);
                                        return jSONObject18;
                                    case 12:
                                        InterfaceC0460Ek1 interfaceC0460Ek10 = (InterfaceC0460Ek1) wr2.R;
                                        Gg3.i(objL);
                                        str = interfaceC0460Ek10;
                                        JSONObject jSONObject19 = (JSONObject) objL;
                                        ((C0772Hk1) str).f(null);
                                        return jSONObject19;
                                    default:
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                            } catch (Throwable th) {
                                ((C0772Hk1) str).f(null);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            ((C0772Hk1) str).f(null);
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        ((C0772Hk1) str).f(null);
                        throw th3;
                    }
                } catch (Throwable th4) {
                    ((C0772Hk1) str).f(null);
                    throw th4;
                }
            } catch (Throwable th5) {
                ((C0772Hk1) str).f(null);
                throw th5;
            }
        } catch (Throwable th6) {
            ((C0772Hk1) str).f(null);
            throw th6;
        }
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0159  */
    /* JADX WARN: Code duplicated, block: B:60:0x0185 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:61:0x0186  */
    /* JADX WARN: Code duplicated, block: B:64:0x018f  */
    /* JADX WARN: Code duplicated, block: B:68:0x0198  */
    /* JADX WARN: Code duplicated, block: B:70:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:73:0x01bb A[LOOP:0: B:71:0x01b5->B:73:0x01bb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:89:0x0229 A[RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x0186 -> B:62:0x018b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object g(org.json.JSONObject r19, defpackage.InterfaceC4174fU r20) {
        /*
            Method dump skipped, instruction units count: 555
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C4705hS2.g(org.json.JSONObject, fU):java.lang.Object");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:140:0x0301  */
    /* JADX WARN: Code duplicated, block: B:145:0x0322  */
    /* JADX WARN: Code duplicated, block: B:147:0x033e  */
    /* JADX WARN: Code duplicated, block: B:149:0x034a  */
    /* JADX WARN: Code duplicated, block: B:197:0x0428 A[EDGE_INSN: B:197:0x0428->B:198:0x042a BREAK  A[LOOP:16: B:186:0x0401->B:191:0x0412]] */
    /* JADX WARN: Code duplicated, block: B:206:0x0481  */
    /* JADX WARN: Code duplicated, block: B:248:0x05ad  */
    /* JADX WARN: Code duplicated, block: B:269:0x0640  */
    /* JADX WARN: Code duplicated, block: B:274:0x066c  */
    /* JADX WARN: Code duplicated, block: B:275:0x0675  */
    /* JADX WARN: Code duplicated, block: B:279:0x068f  */
    /* JADX WARN: Code duplicated, block: B:325:0x07ad  */
    /* JADX WARN: Code duplicated, block: B:326:0x07b0 A[PHI: r21
  0x07b0: PHI (r21v5 java.lang.String) = (r21v3 java.lang.String), (r21v6 java.lang.String) binds: [B:331:0x07c3, B:324:0x07ab] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:348:0x0802  */
    /* JADX WARN: Code duplicated, block: B:353:0x0815  */
    /* JADX WARN: Code duplicated, block: B:354:0x0817  */
    /* JADX WARN: Code duplicated, block: B:416:0x0932  */
    /* JADX WARN: Code duplicated, block: B:417:0x093a  */
    /* JADX WARN: Code duplicated, block: B:419:0x093e  */
    /* JADX WARN: Code duplicated, block: B:420:0x0941  */
    /* JADX WARN: Code duplicated, block: B:424:0x0969  */
    /* JADX WARN: Code duplicated, block: B:427:0x0972  */
    /* JADX WARN: Code duplicated, block: B:430:0x097b  */
    /* JADX WARN: Code duplicated, block: B:433:0x0984  */
    /* JADX WARN: Code duplicated, block: B:435:0x098c  */
    /* JADX WARN: Code duplicated, block: B:437:0x0992  */
    /* JADX WARN: Code duplicated, block: B:438:0x0999  */
    /* JADX WARN: Code duplicated, block: B:442:0x09ad  */
    /* JADX WARN: Code duplicated, block: B:461:0x064f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:463:0x063a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:488:0x03e4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:502:0x034d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x017b  */
    /* JADX WARN: Code duplicated, block: B:71:0x01af  */
    /* JADX WARN: Code duplicated, block: B:75:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object h(InterfaceC4174fU interfaceC4174fU, Integer num, String str) throws JSONException {
        ZR2 zr2;
        String str2;
        Object objR;
        C4705hS2 c4705hS2;
        C4973iS2 c4973iS2;
        String str3;
        String str4;
        String str5;
        CharSequence charSequence;
        int i;
        String str6;
        boolean z;
        String str7;
        String str8;
        boolean zA;
        C1083Kk0 c1083Kk0;
        String str9;
        String str10;
        int length;
        EnumC8762wc0 enumC8762wc0;
        String strGroup;
        StringBuilder sb;
        int length2;
        int i2;
        String string;
        char cCharAt;
        char cCharAt2;
        int i3;
        int i4;
        String str11;
        String str12;
        C4973iS2 c4973iS3;
        ZR2 zr3;
        C4705hS2 c4705hS3;
        XU xu;
        String strE;
        C8396vE0 c8396vE0;
        C4973iS2 c4973iS4;
        boolean z2;
        String str13;
        C4705hS2 c4705hS4;
        String str14;
        int iIntValue;
        int i5;
        ArrayList arrayList;
        String strE2;
        JSONObject jSONObjectR;
        EnumC8762wc0 enumC8762wc1;
        C4705hS2 c4705hS5;
        String str15;
        C4973iS2 c4973iS5;
        EnumC8762wc0 enumC8762wc2;
        C4705hS2 c4705hS6;
        String str16;
        JSONObject jSONObjectR2;
        JSONObject jSONObjectR3;
        JSONObject jSONObjectR4;
        JSONObject jSONObjectA;
        String str17;
        String str18;
        String str19;
        String strOptString;
        String str20;
        int i6;
        String strH;
        JSONObject jSONObjectR5;
        String str21;
        CharSequence charSequence2;
        String str22;
        int i7;
        int i8;
        String str23;
        List list;
        if (interfaceC4174fU instanceof ZR2) {
            zr2 = (ZR2) interfaceC4174fU;
            int i9 = zr2.Z;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zr2.Z = i9 - Integer.MIN_VALUE;
            } else {
                zr2 = new ZR2(this, interfaceC4174fU);
            }
        } else {
            zr2 = new ZR2(this, interfaceC4174fU);
        }
        Object objJ = zr2.X;
        XU xu2 = XU.O;
        int i10 = zr2.Z;
        String str24 = "blocked_by_policy";
        String str25 = "WEB fill #";
        String str26 = "_reason";
        String str27 = "success";
        if (i10 == 0) {
            Gg3.i(objJ);
            zr2.R = this;
            str2 = str;
            zr2.S = str2;
            zr2.Z = 1;
            objR = r(num, zr2);
            if (objR == xu2) {
                return xu2;
            }
            c4705hS2 = this;
        } else {
            if (i10 != 1) {
                if (i10 == 2) {
                    enumC8762wc2 = (EnumC8762wc0) zr2.U;
                    str16 = (String) zr2.T;
                    c4973iS2 = (C4973iS2) zr2.S;
                    c4705hS6 = (C4705hS2) zr2.R;
                    Gg3.i(objJ);
                    File file = AbstractC3806e6.a;
                    AbstractC3806e6.c("WEB fill #" + c4973iS2.a + " REFUSED protected=" + enumC8762wc2.name());
                    c4705hS6.getClass();
                    jSONObjectR2 = AbstractC0094Ax.r("success", "message", p(str16, c4973iS2.a, enumC8762wc2.O), false);
                    if (!AbstractC8011tn2.o("blocked_by_policy")) {
                        jSONObjectR2.put("_reason", "blocked_by_policy");
                    }
                    return jSONObjectR2;
                }
                if (i10 == 3) {
                    c4973iS5 = (C4973iS2) zr2.R;
                    Gg3.i(objJ);
                    jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC1329Mu.g("#", c4973iS5.a, " password field hai. User ne password bola nahi, to wo field pe tap karke apne password manager (autofill) se bhar le - maine field screen pe highlight kar diya hai."), false);
                    if (!AbstractC8011tn2.o("needs_input")) {
                        jSONObjectR3.put("_reason", "needs_input");
                    }
                    return jSONObjectR3;
                }
                if (i10 == 4) {
                    enumC8762wc1 = (EnumC8762wc0) zr2.U;
                    str15 = (String) zr2.T;
                    c4973iS2 = (C4973iS2) zr2.S;
                    c4705hS5 = (C4705hS2) zr2.R;
                    Gg3.i(objJ);
                    str9 = "success";
                    str7 = "blocked_by_policy";
                    str8 = "_reason";
                    File file2 = AbstractC3806e6.a;
                    AbstractC3806e6.c("WEB fill #" + c4973iS2.a + " REFUSED value=" + enumC8762wc1.name());
                    c4705hS5.getClass();
                    int i11 = c4973iS2.a;
                    String str28 = enumC8762wc1.O;
                    jSONObjectR4 = AbstractC0094Ax.r(str9, "message", AbstractC1258Mc0.j("Ye value ", str28, " jaisi hai - aisi cheez main kahin nahi bharti. ", p(str15, i11, str28)), false);
                    if (!AbstractC8011tn2.o(str7)) {
                        jSONObjectR4.put(str8, str7);
                    }
                    return jSONObjectR4;
                }
                if (i10 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                boolean z3 = zr2.W;
                c8396vE0 = zr2.V;
                str14 = (String) zr2.U;
                C4973iS2 c4973iS6 = (C4973iS2) zr2.T;
                str13 = (String) zr2.S;
                c4705hS4 = (C4705hS2) zr2.R;
                Gg3.i(objJ);
                str3 = " '";
                c4973iS4 = c4973iS6;
                str5 = "#";
                str10 = "";
                str25 = "WEB fill #";
                str4 = null;
                z2 = z3;
                str11 = "_reason";
                c8396vE0.getClass();
                jSONObjectA = C8396vE0.a((String) objJ);
                if (jSONObjectA != null || !jSONObjectA.optBoolean("ok")) {
                    str17 = str11;
                    String str29 = str25;
                    str18 = str3;
                    str19 = str5;
                    if (jSONObjectA != null) {
                        strOptString = jSONObjectA.optString("why");
                    } else {
                        strOptString = str4;
                    }
                    if (strOptString == null) {
                        str20 = str10;
                    } else {
                        str20 = strOptString;
                    }
                    File file3 = AbstractC3806e6.a;
                    int i12 = c4973iS4.a;
                    c4705hS4.getClass();
                    StringBuilder sbK = AbstractC0094Ax.k(str29, i12, " kind=", j(c4973iS4, z2), " FAILED why=");
                    sbK.append(str20);
                    AbstractC3806e6.c(sbK.toString());
                    i6 = c4973iS4.a;
                    switch (str20) {
                        case "stale":
                            strH = AbstractC1329Mu.g("Page badal gaya, #", i6, " nahi mila. web_read karke dobara karo.");
                            break;
                        case "disabled":
                            strH = AbstractC0094Ax.h(str19, i6, str18, str14, "' band hai, isme nahi bhar sakti.");
                            break;
                        case "changed":
                        case "missing":
                            strH = AbstractC1329Mu.g("Page badal gaya, #", i6, " nahi mila. web_read karke dobara karo.");
                            break;
                        default:
                            strH = AbstractC0094Ax.h(str19, i6, str18, str14, "' me bhar nahi paayi (page ne jawab nahi diya).");
                            break;
                    }
                    jSONObjectR5 = AbstractC0094Ax.r(str27, "message", strH, false);
                    if (!AbstractC8011tn2.o("stale")) {
                        jSONObjectR5.put(str17, "stale");
                    }
                    return jSONObjectR5;
                }
                JSONObject jSONObjectOptJSONObject = jSONObjectA.optJSONObject("el");
                C4973iS2 c4973iS2E = jSONObjectOptJSONObject != null ? AbstractC5838lg3.e(jSONObjectOptJSONObject) : str4;
                if (z2) {
                    boolean z4 = c4973iS2E != 0 && c4973iS2E.m;
                    File file4 = AbstractC3806e6.a;
                    AbstractC3806e6.c(str25 + c4973iS4.a + " kind=password ok=" + z4);
                    int i13 = c4973iS4.a;
                    if (z4) {
                        return AbstractC0094Ax.r(str27, "message", AbstractC0094Ax.h(str5, i13, str3, str14, "' me password bhar diya. Password kabhi dohrana mat."), true);
                    }
                    JSONObject jSONObjectR6 = AbstractC0094Ax.r(str27, "message", AbstractC0094Ax.h(str5, i13, str3, str14, "' me password gaya nahi dikh raha. User se kaho khud bhar le."), false);
                    if (AbstractC8011tn2.o("unverified")) {
                        return jSONObjectR6;
                    }
                    jSONObjectR6.put(str11, "unverified");
                    return jSONObjectR6;
                }
                String str30 = str25;
                String str31 = str3;
                String str32 = str5;
                int iC = AbstractC0094Ax.C(c4973iS4.c());
                if (iC == 1) {
                    str21 = c4973iS2E != 0 ? AbstractC2894ag3.b(c4973iS2E.n, Boolean.TRUE) : false ? "tick" : "untick";
                } else if (iC != 2) {
                    if (c4973iS2E != 0) {
                        str4 = c4973iS2E.l;
                    }
                    if (str4 == null) {
                        str21 = str10;
                    } else {
                        str21 = str4;
                    }
                } else {
                    if (c4973iS2E != 0 && (list = c4973iS2E.w) != null) {
                        str4 = (String) AbstractC6552oM.L(c4973iS2E.x, list);
                    }
                    if (str4 == null) {
                        str21 = str10;
                    } else {
                        str21 = str4;
                    }
                }
                if (c4973iS2E == 0) {
                    charSequence2 = "unverified";
                    str22 = str11;
                    i7 = 2;
                } else if (c4973iS4.c() == 3 || c4973iS4.c() == 2) {
                    charSequence2 = "unverified";
                    str22 = str11;
                    i7 = 1;
                } else {
                    String strF = AbstractC6043mS2.f(c4973iS4, str13);
                    if (c4973iS2E.c() == 2) {
                        charSequence2 = "unverified";
                        str22 = str11;
                        i8 = 1;
                    } else {
                        C9030xc0 c9030xc0 = C9030xc0.a;
                        boolean zC = C9030xc0.c(c4973iS2E);
                        boolean z5 = c4973iS2E.m;
                        if (zC) {
                            if (z5) {
                                i8 = 1;
                            } else {
                                i8 = 2;
                            }
                            charSequence2 = "unverified";
                            str22 = str11;
                        } else {
                            String str33 = c4973iS2E.l;
                            String strB = AbstractC6043mS2.b(str33);
                            if (strB.length() == 0) {
                                if (z5) {
                                    i8 = 1;
                                } else {
                                    i8 = 2;
                                }
                                charSequence2 = "unverified";
                                str22 = str11;
                            } else {
                                String strB2 = AbstractC6043mS2.b(strF);
                                if (strB.equals(strB2)) {
                                    charSequence2 = "unverified";
                                    str22 = str11;
                                } else {
                                    str22 = str11;
                                    charSequence2 = "unverified";
                                    if (strB.length() < 200 || !AbstractC8011tn2.u(strB2, strB, false)) {
                                        StringBuilder sb2 = new StringBuilder();
                                        int length3 = strF.length();
                                        for (int i14 = 0; i14 < length3; i14++) {
                                            char cCharAt3 = strF.charAt(i14);
                                            if (Character.isDigit(cCharAt3)) {
                                                sb2.append(cCharAt3);
                                            }
                                        }
                                        String string2 = sb2.toString();
                                        if (string2.length() >= 6) {
                                            StringBuilder sb3 = new StringBuilder();
                                            int length4 = str33.length();
                                            for (int i15 = 0; i15 < length4; i15++) {
                                                char cCharAt4 = str33.charAt(i15);
                                                if (Character.isDigit(cCharAt4)) {
                                                    sb3.append(cCharAt4);
                                                }
                                            }
                                            if (string2.equals(sb3.toString())) {
                                            }
                                        }
                                        i8 = 3;
                                    }
                                }
                                i8 = 1;
                            }
                        }
                    }
                    i7 = i8;
                }
                File file5 = AbstractC3806e6.a;
                c4705hS4.getClass();
                String strJ = j(c4973iS4, false);
                StringBuilder sb4 = new StringBuilder(str30);
                int i16 = c4973iS4.a;
                AbstractC0094Ax.s(i16, " kind=", strJ, " verdict=", sb4);
                if (i7 == 1) {
                    str23 = "OK";
                } else if (i7 != 2) {
                    str23 = i7 != 3 ? "null" : "DIFFERENT";
                } else {
                    str23 = "EMPTY";
                }
                sb4.append(str23);
                AbstractC3806e6.c(sb4.toString());
                int iC2 = AbstractC0094Ax.C(i7);
                if (iC2 == 0) {
                    return AbstractC0094Ax.r(str27, "message", NK.h(AbstractC0094Ax.k(str32, i16, str31, str14, "' = '"), str21, "' (field me ab yahi dikh raha hai)."), true);
                }
                if (iC2 != 1) {
                    if (iC2 != 2) {
                        throw new C6288nN();
                    }
                    JSONObject jSONObjectR7 = AbstractC0094Ax.r(str27, "message", NK.h(AbstractC0094Ax.k(str32, i16, str31, str14, "' me bhara, par field me ab '"), str21, "' dikh raha hai - jo bola tha wo nahi. User ko batao."), false);
                    if (AbstractC8011tn2.o(charSequence2)) {
                        return jSONObjectR7;
                    }
                    jSONObjectR7.put(str22, charSequence2);
                    return jSONObjectR7;
                }
                CharSequence charSequence3 = charSequence2;
                String str34 = str22;
                JSONObject jSONObjectR8 = AbstractC0094Ax.r(str27, "message", AbstractC0094Ax.h(str32, i16, str31, str14, "' me bhara, par field khaali dikh raha hai - site ne value nahi li. User ko batao."), false);
                if (AbstractC8011tn2.o(charSequence3)) {
                    return jSONObjectR8;
                }
                jSONObjectR8.put(str34, charSequence3);
                return jSONObjectR8;
            }
            String str35 = (String) zr2.S;
            c4705hS2 = (C4705hS2) zr2.R;
            Gg3.i(objJ);
            objR = objJ;
            str2 = str35;
        }
        TR2 tr2 = (TR2) objR;
        if (tr2 instanceof RR2) {
            return ((RR2) tr2).a;
        }
        SR2 sr2 = (SR2) tr2;
        c4973iS2 = sr2.b;
        String strA = c4973iS2.a();
        boolean zO = AbstractC8011tn2.o(strA);
        int i17 = c4973iS2.a;
        if (zO) {
            strA = AbstractC6494o8.j("#", i17);
        }
        String str36 = strA;
        if (!c4973iS2.b()) {
            JSONObject jSONObjectR9 = AbstractC0094Ax.r("success", "message", AbstractC0094Ax.h("#", i17, " '", str36, "' field nahi, button/link hai - use web_click se dabao."), false);
            if (!AbstractC8011tn2.o("needs_input")) {
                jSONObjectR9.put("_reason", "needs_input");
            }
            return jSONObjectR9;
        }
        str3 = " '";
        if (c4973iS2.q || c4973iS2.r) {
            JSONObject jSONObjectR10 = AbstractC0094Ax.r("success", "message", AbstractC0094Ax.h("#", i17, str3, str36, "' band hai (disabled), isme kuch nahi bhar sakti."), false);
            if (!AbstractC8011tn2.o("nothing_to_do")) {
                jSONObjectR10.put("_reason", "nothing_to_do");
            }
            return jSONObjectR10;
        }
        GS2 gs2 = sr2.a;
        ArrayList arrayListA = gs2.a(c4973iS2);
        C9030xc0 c9030xc1 = C9030xc0.a;
        EnumC8762wc0 enumC8762wc0B = C9030xc0.b(c4973iS2, arrayListA);
        if (enumC8762wc0B != null) {
            zr2.R = c4705hS2;
            zr2.S = c4973iS2;
            zr2.T = str36;
            zr2.U = enumC8762wc0B;
            zr2.Z = 2;
            if (c4705hS2.s(gs2, c4973iS2, zr2) == xu2) {
                return xu2;
            }
            enumC8762wc2 = enumC8762wc0B;
            c4705hS6 = c4705hS2;
            str16 = str36;
            File file6 = AbstractC3806e6.a;
            AbstractC3806e6.c("WEB fill #" + c4973iS2.a + " REFUSED protected=" + enumC8762wc2.name());
            c4705hS6.getClass();
            jSONObjectR2 = AbstractC0094Ax.r("success", "message", p(str16, c4973iS2.a, enumC8762wc2.O), false);
            if (!AbstractC8011tn2.o("blocked_by_policy")) {
                jSONObjectR2.put("_reason", "blocked_by_policy");
            }
            return jSONObjectR2;
        }
        boolean zC2 = C9030xc0.c(c4973iS2);
        if (zC2 && AbstractC8011tn2.o(str2)) {
            zr2.R = c4973iS2;
            zr2.S = null;
            zr2.Z = 3;
            if (c4705hS2.s(gs2, c4973iS2, zr2) == xu2) {
                return xu2;
            }
            c4973iS5 = c4973iS2;
            jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC1329Mu.g("#", c4973iS5.a, " password field hai. User ne password bola nahi, to wo field pe tap karke apne password manager (autofill) se bhar le - maine field screen pe highlight kar diya hai."), false);
            if (!AbstractC8011tn2.o("needs_input")) {
                jSONObjectR3.put("_reason", "needs_input");
            }
            return jSONObjectR3;
        }
        str4 = null;
        str5 = "#";
        if (C9030xc0.c(c4973iS2)) {
            i = i17;
            str6 = str2;
            str9 = "success";
            z = zC2;
            str7 = "blocked_by_policy";
            str8 = "_reason";
            charSequence = "needs_input";
            enumC8762wc0 = null;
            str10 = "";
        } else {
            String string3 = AbstractC5868ln2.s0(str2).toString();
            if (string3.length() != 0) {
                charSequence = "needs_input";
                String strG = AbstractC6642og3.g(c4973iS2.d());
                i = i17;
                if (!C9030xc0.e.a(string3)) {
                    str6 = str2;
                    if (!AbstractC6642og3.e(strG, "imei")) {
                        C1083Kk0 c1083Kk1 = new C1083Kk0(LQ1.c(C9030xc0.f, string3));
                        while (true) {
                            if (!c1083Kk1.hasNext()) {
                                z = zC2;
                                str7 = str24;
                                str8 = str26;
                                if (!AbstractC2894ag3.b(c4973iS2.c, "tel") || AbstractC2894ag3.b(c4973iS2.k, "tel")) {
                                    zA = true;
                                } else {
                                    List listJ = AbstractC6642og3.j(c4973iS2.j);
                                    if (!listJ.isEmpty()) {
                                        Iterator it = listJ.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                String str37 = (String) it.next();
                                                if (AbstractC2894ag3.b(str37, "tel") || AbstractC8011tn2.u(str37, "tel", false)) {
                                                    zA = true;
                                                }
                                            }
                                        }
                                    }
                                    zA = AbstractC6642og3.a(AbstractC6642og3.g(c4973iS2.d()), C5037ih0.g);
                                }
                                c1083Kk0 = new C1083Kk0(LQ1.c(C9030xc0.g, string3));
                                while (true) {
                                    if (c1083Kk0.hasNext()) {
                                        str9 = str27;
                                        str10 = "";
                                        String strR = AbstractC8011tn2.r(AbstractC8011tn2.r(string3, " ", str10, false), "-", str10, false);
                                        length = strR.length();
                                        if (4 <= length && length < 9) {
                                            int i18 = 0;
                                            while (true) {
                                                if (i18 >= strR.length()) {
                                                    if (AbstractC6642og3.a(strG, C9030xc0.c) && !AbstractC6642og3.a(strG, C9030xc0.d)) {
                                                        enumC8762wc0 = EnumC8762wc0.OTP;
                                                        break;
                                                    }
                                                    break;
                                                }
                                                if (Character.isDigit(strR.charAt(i18))) {
                                                    i18++;
                                                }
                                                enumC8762wc0 = null;
                                                break;
                                            }
                                        }
                                        enumC8762wc0 = null;
                                        break;
                                    }
                                    Matcher matcher = ((C6869pY0) c1083Kk0.next()).a;
                                    strGroup = matcher.group();
                                    sb = new StringBuilder();
                                    C1083Kk0 c1083Kk2 = c1083Kk0;
                                    length2 = strGroup.length();
                                    str9 = str27;
                                    i2 = 0;
                                    while (i2 < length2) {
                                        int i19 = length2;
                                        cCharAt2 = strGroup.charAt(i2);
                                        if (Character.isDigit(cCharAt2)) {
                                            sb.append(cCharAt2);
                                        }
                                        i2++;
                                        length2 = i19;
                                    }
                                    string = sb.toString();
                                    if (string.length() != 12 && '2' <= (cCharAt = string.charAt(0)) && cCharAt < ':') {
                                        boolean zE = C9030xc0.h.e(matcher.group());
                                        EnumC8762wc0 enumC8762wc3 = EnumC8762wc0.AADHAAR;
                                        if (!zE) {
                                            if (matcher.group().length() == 12 && !zA && !AbstractC8011tn2.u(string, "91", false) && string.length() != 0) {
                                                int i20 = 0;
                                                while (true) {
                                                    if (i20 >= string.length()) {
                                                        String string4 = new StringBuilder((CharSequence) string).reverse().toString();
                                                        int length5 = string4.length();
                                                        int i21 = 0;
                                                        for (int i22 = 0; i22 < length5; i22++) {
                                                            i21 = C9030xc0.i[i21][C9030xc0.j[i22 % 8][string4.charAt(i22) - '0']];
                                                        }
                                                        if (i21 == 0) {
                                                        }
                                                    } else if (Character.isDigit(string.charAt(i20))) {
                                                        i20++;
                                                    }
                                                }
                                            }
                                        }
                                        enumC8762wc0 = enumC8762wc3;
                                    }
                                    c1083Kk0 = c1083Kk2;
                                    str27 = str9;
                                }
                            } else {
                                String strGroup2 = ((C6869pY0) c1083Kk1.next()).a.group();
                                C1083Kk0 c1083Kk3 = c1083Kk1;
                                StringBuilder sb5 = new StringBuilder();
                                z = zC2;
                                int length6 = strGroup2.length();
                                str8 = str26;
                                int i23 = 0;
                                while (i23 < length6) {
                                    int i24 = length6;
                                    char cCharAt5 = strGroup2.charAt(i23);
                                    if (Character.isDigit(cCharAt5)) {
                                        sb5.append(cCharAt5);
                                    }
                                    i23++;
                                    length6 = i24;
                                }
                                String string5 = sb5.toString();
                                int length7 = string5.length();
                                if (13 > length7 || length7 >= 20 || string5.length() == 0) {
                                    str7 = str24;
                                } else {
                                    int i25 = 0;
                                    while (true) {
                                        if (i25 >= string5.length()) {
                                            int length8 = string5.length() - 1;
                                            str7 = str24;
                                            if (length8 >= 0) {
                                                i4 = 0;
                                                int i26 = length8;
                                                boolean z6 = false;
                                                while (true) {
                                                    int i27 = i26 - 1;
                                                    int iCharAt = string5.charAt(i26) - '0';
                                                    if (z6 && (iCharAt = iCharAt * 2) > 9) {
                                                        iCharAt -= 9;
                                                    }
                                                    i4 += iCharAt;
                                                    z6 = !z6;
                                                    if (i27 < 0) {
                                                        break;
                                                    }
                                                    i26 = i27;
                                                }
                                                i3 = 10;
                                            } else {
                                                i3 = 10;
                                                i4 = 0;
                                            }
                                            if (i4 % i3 == 0) {
                                                enumC8762wc0 = EnumC8762wc0.CARD;
                                                str9 = "success";
                                            }
                                        } else if (Character.isDigit(string5.charAt(i25))) {
                                            i25++;
                                        } else {
                                            str7 = str24;
                                        }
                                    }
                                }
                                c1083Kk1 = c1083Kk3;
                                zC2 = z;
                                str26 = str8;
                                str24 = str7;
                            }
                        }
                    } else {
                        z = zC2;
                        str7 = str24;
                        str8 = str26;
                        if (AbstractC2894ag3.b(c4973iS2.c, "tel")) {
                            zA = true;
                        } else {
                            zA = true;
                        }
                        c1083Kk0 = new C1083Kk0(LQ1.c(C9030xc0.g, string3));
                        while (true) {
                            if (c1083Kk0.hasNext()) {
                                str9 = str27;
                                str10 = "";
                                String strR2 = AbstractC8011tn2.r(AbstractC8011tn2.r(string3, " ", str10, false), "-", str10, false);
                                length = strR2.length();
                                if (4 <= length) {
                                    enumC8762wc0 = null;
                                    break;
                                }
                                enumC8762wc0 = null;
                                break;
                            }
                            Matcher matcher2 = ((C6869pY0) c1083Kk0.next()).a;
                            strGroup = matcher2.group();
                            sb = new StringBuilder();
                            C1083Kk0 c1083Kk4 = c1083Kk0;
                            length2 = strGroup.length();
                            str9 = str27;
                            i2 = 0;
                            while (i2 < length2) {
                                int i110 = length2;
                                cCharAt2 = strGroup.charAt(i2);
                                if (Character.isDigit(cCharAt2)) {
                                    sb.append(cCharAt2);
                                }
                                i2++;
                                length2 = i110;
                            }
                            string = sb.toString();
                            if (string.length() != 12) {
                            }
                            c1083Kk0 = c1083Kk4;
                            str27 = str9;
                        }
                    }
                } else {
                    enumC8762wc0 = EnumC8762wc0.PAN;
                    str6 = str2;
                    str9 = "success";
                    z = zC2;
                    str7 = "blocked_by_policy";
                    str8 = "_reason";
                }
            } else {
                i = i17;
                str6 = str2;
                str9 = "success";
                z = zC2;
                str7 = "blocked_by_policy";
                str8 = "_reason";
                charSequence = "needs_input";
                enumC8762wc0 = null;
            }
            str10 = "";
        }
        if (enumC8762wc0 != null) {
            zr2.R = c4705hS2;
            zr2.S = c4973iS2;
            zr2.T = str36;
            zr2.U = enumC8762wc0;
            zr2.Z = 4;
            if (c4705hS2.s(gs2, c4973iS2, zr2) == xu2) {
                return xu2;
            }
            enumC8762wc1 = enumC8762wc0;
            c4705hS5 = c4705hS2;
            str15 = str36;
            File file7 = AbstractC3806e6.a;
            AbstractC3806e6.c("WEB fill #" + c4973iS2.a + " REFUSED value=" + enumC8762wc1.name());
            c4705hS5.getClass();
            int i111 = c4973iS2.a;
            String str210 = enumC8762wc1.O;
            jSONObjectR4 = AbstractC0094Ax.r(str9, "message", AbstractC1258Mc0.j("Ye value ", str210, " jaisi hai - aisi cheez main kahin nahi bharti. ", p(str15, i111, str210)), false);
            if (!AbstractC8011tn2.o(str7)) {
                jSONObjectR4.put(str8, str7);
            }
            return jSONObjectR4;
        }
        str11 = str8;
        str27 = str9;
        int iC3 = AbstractC0094Ax.C(c4973iS2.c());
        String str38 = gs2.c;
        if (iC3 == 1) {
            str12 = str6;
            c4973iS3 = c4973iS2;
            zr3 = zr2;
            c4705hS3 = c4705hS2;
            int i28 = i;
            CharSequence charSequence4 = charSequence;
            xu = xu2;
            String strB3 = AbstractC6043mS2.b(str12);
            Boolean bool = AbstractC6043mS2.a.contains(strB3) ? Boolean.TRUE : AbstractC6043mS2.b.contains(strB3) ? Boolean.FALSE : null;
            if (bool == null) {
                JSONObject jSONObjectR11 = AbstractC0094Ax.r(str27, "message", AbstractC0094Ax.h(str5, i28, str3, str36, "' checkbox hai - 'haan' (tick) ya 'nahi' bhejo."), false);
                if (!AbstractC8011tn2.o(charSequence4)) {
                    jSONObjectR11.put(str11, charSequence4);
                }
                return jSONObjectR11;
            }
            boolean zBooleanValue = bool.booleanValue();
            StringBuilder sbK2 = AbstractC0094Ax.k("var f=find(", i28, ",", AbstractC5570kg3.c(str38), ");if(!f.el)return {ok:false,why:f.why};var el=f.el;if(el.disabled)return {ok:false,why:'disabled'};var cur=(el.tagName==='INPUT')?!!el.checked:A(el,'aria-checked')==='true';try{el.scrollIntoView({block:'center'});}catch(e){}if(cur!==");
            sbK2.append(zBooleanValue);
            sbK2.append(")el.click();return {ok:true,page:W.__mayaPage,el:desc(el,false)};");
            strE = AbstractC5570kg3.e(sbK2.toString());
        } else {
            if (iC3 == 2) {
                str12 = str6;
                int i29 = i;
                String strB4 = AbstractC6043mS2.b(str12);
                int length9 = strB4.length();
                List list2 = c4973iS2.w;
                if (length9 == 0) {
                    c4973iS3 = c4973iS2;
                    zr3 = zr2;
                    xu = xu2;
                    c4705hS3 = c4705hS2;
                } else {
                    xu = xu2;
                    ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(list2, 10));
                    for (Iterator it2 = list2.iterator(); it2.hasNext(); it2 = it2) {
                        arrayList2.add(AbstractC6043mS2.b((String) it2.next()));
                    }
                    Iterator it3 = arrayList2.iterator();
                    int i30 = 0;
                    while (true) {
                        if (!it3.hasNext()) {
                            i30 = -1;
                            break;
                        }
                        Iterator it4 = it3;
                        if (AbstractC2894ag3.b((String) it3.next(), strB4)) {
                            break;
                        }
                        i30++;
                        it3 = it4;
                    }
                    if (i30 >= 0) {
                        zr3 = zr2;
                        c4705hS3 = c4705hS2;
                        i5 = -2;
                        int i31 = i30;
                        c4973iS3 = c4973iS2;
                        iIntValue = i31;
                    } else {
                        ZB0 zb0E = AbstractC6820pM.e(arrayList2);
                        c4973iS3 = c4973iS2;
                        ArrayList arrayList3 = new ArrayList();
                        YB0 it5 = zb0E.iterator();
                        zr3 = zr2;
                        while (it5.Q) {
                            Object next = it5.next();
                            YB0 yb0 = it5;
                            C4705hS2 c4705hS7 = c4705hS2;
                            if (AbstractC8011tn2.u((String) arrayList2.get(((Number) next).intValue()), strB4, false)) {
                                arrayList3.add(next);
                            }
                            it5 = yb0;
                            c4705hS2 = c4705hS7;
                        }
                        c4705hS3 = c4705hS2;
                        if (arrayList3.size() == 1) {
                            iIntValue = ((Number) arrayList3.get(0)).intValue();
                        } else if (arrayList3.size() > 1) {
                            iIntValue = -2;
                        } else {
                            ZB0 zb0E2 = AbstractC6820pM.e(arrayList2);
                            ArrayList arrayList4 = new ArrayList();
                            YB0 it6 = zb0E2.iterator();
                            while (it6.Q) {
                                Object next2 = it6.next();
                                YB0 yb1 = it6;
                                if (AbstractC5868ln2.x((CharSequence) arrayList2.get(((Number) next2).intValue()), strB4, false)) {
                                    arrayList4.add(next2);
                                }
                                it6 = yb1;
                            }
                            int size = arrayList4.size();
                            if (size != 0) {
                                if (size != 1) {
                                    iIntValue = -2;
                                } else {
                                    iIntValue = ((Number) arrayList4.get(0)).intValue();
                                }
                            }
                        }
                        i5 = -2;
                    }
                    if (iIntValue != i5 || iIntValue == -1) {
                        arrayList = new ArrayList();
                        for (Object obj : list2) {
                            if (!AbstractC8011tn2.o((String) obj)) {
                                arrayList.add(obj);
                            }
                        }
                        String strQ = AbstractC6552oM.Q(AbstractC6552oM.l0(arrayList, 15), ", ", null, null, null, 62);
                        if (iIntValue == -1) {
                            strE2 = AbstractC6079mb1.f("'", str12, "' option '", str36, "' me nahi mila.");
                        } else {
                            strE2 = AbstractC6079mb1.e("'", str12, "' kai options se milta hai.");
                        }
                        jSONObjectR = AbstractC0094Ax.r(str27, "message", AbstractC7055qD2.k(strE2, " Options: ", strQ, ". Sahi option ka naam bhejo."), false);
                        if (!AbstractC8011tn2.o(charSequence)) {
                            jSONObjectR.put(str11, charSequence);
                        }
                        return jSONObjectR;
                    }
                    String str39 = (String) list2.get(iIntValue);
                    String strC = AbstractC5570kg3.c(str38);
                    String strC2 = AbstractC5570kg3.c(str39);
                    StringBuilder sbK3 = AbstractC0094Ax.k("var f=find(", i29, ",", strC, ");if(!f.el)return {ok:false,why:f.why};var el=f.el;if(el.disabled)return {ok:false,why:'disabled'};if(!el.options||");
                    AbstractC0094Ax.x(sbK3, iIntValue, ">=el.options.length||T(el.options[", iIntValue, "].text,50)!==");
                    NK.i(iIntValue, strC2, ")return {ok:false,why:'changed'};try{el.scrollIntoView({block:'center'});}catch(e){}var ds=Object.getOwnPropertyDescriptor(HTMLSelectElement.prototype,'value');if(ds&&ds.set)ds.set.call(el,el.options[", "].value);el.selectedIndex=", sbK3);
                    sbK3.append(iIntValue);
                    sbK3.append(";el.dispatchEvent(new Event('input',{bubbles:true}));el.dispatchEvent(new Event('change',{bubbles:true}));return {ok:true,page:W.__mayaPage,el:desc(el,false)};");
                    strE = AbstractC5570kg3.e(sbK3.toString());
                }
                iIntValue = -1;
                i5 = -2;
                if (iIntValue != i5) {
                }
                arrayList = new ArrayList();
                while (r2.hasNext()) {
                    if (!AbstractC8011tn2.o((String) obj)) {
                        arrayList.add(obj);
                    }
                }
                String strQ2 = AbstractC6552oM.Q(AbstractC6552oM.l0(arrayList, 15), ", ", null, null, null, 62);
                if (iIntValue == -1) {
                    strE2 = AbstractC6079mb1.f("'", str12, "' option '", str36, "' me nahi mila.");
                } else {
                    strE2 = AbstractC6079mb1.e("'", str12, "' kai options se milta hai.");
                }
                jSONObjectR = AbstractC0094Ax.r(str27, "message", AbstractC7055qD2.k(strE2, " Options: ", strQ2, ". Sahi option ka naam bhejo."), false);
                if (!AbstractC8011tn2.o(charSequence)) {
                    jSONObjectR.put(str11, charSequence);
                }
                return jSONObjectR;
            }
            str12 = str6;
            String strF2 = z ? str12 : AbstractC6043mS2.f(c4973iS2, str12);
            String strC3 = AbstractC5570kg3.c(str38);
            String strC4 = AbstractC5570kg3.c(strF2);
            StringBuilder sbK4 = AbstractC0094Ax.k("var f=find(", i, ",", strC3, ");if(!f.el)return {ok:false,why:f.why};var el=f.el,V=");
            sbK4.append(strC4);
            sbK4.append(";if(el.disabled||el.readOnly)return {ok:false,why:'disabled'};try{el.scrollIntoView({block:'center'});}catch(e){}try{el.focus();}catch(e){}if(el.isContentEditable&&el.tagName!=='INPUT'&&el.tagName!=='TEXTAREA'){try{D.execCommand('selectAll',false,null);if(!D.execCommand('insertText',false,V))el.innerText=V;}catch(e){el.innerText=V;}el.dispatchEvent(new Event('input',{bubbles:true}));}else{var pr=el.tagName==='TEXTAREA'?HTMLTextAreaElement.prototype:HTMLInputElement.prototype;var ds=Object.getOwnPropertyDescriptor(pr,'value');if(ds&&ds.set)ds.set.call(el,V);else el.value=V;el.dispatchEvent(new Event('input',{bubbles:true}));el.dispatchEvent(new Event('change',{bubbles:true}));}try{el.blur();}catch(e){}return {ok:true,page:W.__mayaPage,el:desc(el,false)};");
            strE = AbstractC5570kg3.e(sbK4.toString());
            c4973iS3 = c4973iS2;
            zr3 = zr2;
            xu = xu2;
            c4705hS3 = c4705hS2;
        }
        c8396vE0 = C8396vE0.a;
        C2713a11 c2713a11 = C2713a11.a;
        ZR2 zr4 = zr3;
        C4705hS2 c4705hS8 = c4705hS3;
        zr4.R = c4705hS8;
        zr4.S = str12;
        c4973iS4 = c4973iS3;
        zr4.T = c4973iS4;
        zr4.U = str36;
        zr4.V = c8396vE0;
        z2 = z;
        zr4.W = z2;
        zr4.Z = 5;
        objJ = C2713a11.j(c2713a11, strE, zr4);
        XU xu3 = xu;
        if (objJ == xu3) {
            return xu3;
        }
        str13 = str12;
        c4705hS4 = c4705hS8;
        str14 = str36;
        c8396vE0.getClass();
        jSONObjectA = C8396vE0.a((String) objJ);
        if (jSONObjectA != null) {
        }
        str17 = str11;
        String str211 = str25;
        str18 = str3;
        str19 = str5;
        if (jSONObjectA != null) {
            strOptString = jSONObjectA.optString("why");
        } else {
            strOptString = str4;
        }
        if (strOptString == null) {
            str20 = str10;
        } else {
            str20 = strOptString;
        }
        File file8 = AbstractC3806e6.a;
        int i112 = c4973iS4.a;
        c4705hS4.getClass();
        StringBuilder sbK5 = AbstractC0094Ax.k(str211, i112, " kind=", j(c4973iS4, z2), " FAILED why=");
        sbK5.append(str20);
        AbstractC3806e6.c(sbK5.toString());
        i6 = c4973iS4.a;
        switch (str20) {
            case 109757337:
                if (!str20.equals("stale")) {
                    strH = AbstractC0094Ax.h(str19, i6, str18, str14, "' me bhar nahi paayi (page ne jawab nahi diya).");
                } else {
                    strH = AbstractC1329Mu.g("Page badal gaya, #", i6, " nahi mila. web_read karke dobara karo.");
                }
                break;
            case 270940796:
                if (!str20.equals("disabled")) {
                    strH = AbstractC0094Ax.h(str19, i6, str18, str14, "' me bhar nahi paayi (page ne jawab nahi diya).");
                } else {
                    strH = AbstractC0094Ax.h(str19, i6, str18, str14, "' band hai, isme nahi bhar sakti.");
                }
                break;
            case 738943668:
                if (!str20.equals("changed")) {
                    strH = AbstractC1329Mu.g("Page badal gaya, #", i6, " nahi mila. web_read karke dobara karo.");
                } else {
                    strH = AbstractC0094Ax.h(str19, i6, str18, str14, "' me bhar nahi paayi (page ne jawab nahi diya).");
                }
                break;
            case 1069449574:
                if (!str20.equals("missing")) {
                    strH = AbstractC0094Ax.h(str19, i6, str18, str14, "' me bhar nahi paayi (page ne jawab nahi diya).");
                } else {
                    strH = AbstractC1329Mu.g("Page badal gaya, #", i6, " nahi mila. web_read karke dobara karo.");
                }
                break;
            default:
                strH = AbstractC0094Ax.h(str19, i6, str18, str14, "' me bhar nahi paayi (page ne jawab nahi diya).");
                break;
        }
        jSONObjectR5 = AbstractC0094Ax.r(str27, "message", strH, false);
        if (!AbstractC8011tn2.o("stale")) {
            jSONObjectR5.put(str17, "stale");
        }
        return jSONObjectR5;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0221  */
    /* JADX WARN: Code duplicated, block: B:107:0x024e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:108:0x0250  */
    /* JADX WARN: Code duplicated, block: B:109:0x0259  */
    /* JADX WARN: Code duplicated, block: B:111:0x025d  */
    /* JADX WARN: Code duplicated, block: B:115:0x026c  */
    /* JADX WARN: Code duplicated, block: B:117:0x0270  */
    /* JADX WARN: Code duplicated, block: B:121:0x0283 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:122:0x0285  */
    /* JADX WARN: Code duplicated, block: B:123:0x0288  */
    /* JADX WARN: Code duplicated, block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:45:0x0101 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x0103 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x0105  */
    /* JADX WARN: Code duplicated, block: B:49:0x0108  */
    /* JADX WARN: Code duplicated, block: B:52:0x0115  */
    /* JADX WARN: Code duplicated, block: B:53:0x0119  */
    /* JADX WARN: Code duplicated, block: B:55:0x011f  */
    /* JADX WARN: Code duplicated, block: B:58:0x012c  */
    /* JADX WARN: Code duplicated, block: B:59:0x0130  */
    /* JADX WARN: Code duplicated, block: B:62:0x013d  */
    /* JADX WARN: Code duplicated, block: B:63:0x0141  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:83:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:85:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:86:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:90:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:92:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:94:0x01e5 A[RETURN] */
    public final Object l(InterfaceC4174fU interfaceC4174fU, String str, boolean z) throws JSONException {
        C2831aS2 c2831aS2;
        long jElapsedRealtime;
        String str2;
        String str3;
        String str4;
        int iOrdinal;
        JSONObject jSONObjectR;
        JSONObject jSONObjectR2;
        JSONObject jSONObjectR3;
        L01 l01;
        String str5;
        String strE;
        JSONObject jSONObjectR4;
        String str6;
        String str7;
        L01 l02;
        String str8;
        GS2 gs2;
        int size;
        boolean z2;
        String strE2;
        String strE3;
        String str9;
        JSONObject jSONObjectR5;
        List list;
        if (interfaceC4174fU instanceof C2831aS2) {
            c2831aS2 = (C2831aS2) interfaceC4174fU;
            int i = c2831aS2.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                c2831aS2.X = i - Integer.MIN_VALUE;
            } else {
                c2831aS2 = new C2831aS2(this, interfaceC4174fU);
            }
        } else {
            c2831aS2 = new C2831aS2(this, interfaceC4174fU);
        }
        Object objG = c2831aS2.V;
        XU xu = XU.O;
        int i2 = c2831aS2.X;
        String str10 = "WEB open host=";
        if (i2 != 0) {
            if (i2 == 1) {
                str4 = c2831aS2.R;
                Gg3.i(objG);
                H01 h01 = (H01) objG;
                File file = AbstractC3806e6.a;
                AbstractC3806e6.c("WEB chrome host=" + AbstractC6043mS2.a(str4) + " -> " + h01);
                iOrdinal = h01.ordinal();
                if (iOrdinal != 0) {
                    return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Chrome me khol diya (", AbstractC6043mS2.a(str4), "). Chrome me main sirf normal screen tools (read_screen_elements, tap_element) se madad kar sakti hun - mere browser wale web_* tools wahan kaam nahi karte. Google sign-in user khud karega."), true);
                }
                if (iOrdinal != 1) {
                    jSONObjectR = AbstractC0094Ax.r("success", "message", "Chrome me kholne ko bhej diya, par screen dekh ke confirm nahi kar saki. Chrome me main sirf normal screen tools (read_screen_elements, tap_element) se madad kar sakti hun - mere browser wale web_* tools wahan kaam nahi karte. Google sign-in user khud karega.", true);
                    if (AbstractC8011tn2.o("unverified")) {
                        return jSONObjectR;
                    }
                    jSONObjectR.put("_reason", "unverified");
                    return jSONObjectR;
                }
                if (iOrdinal != 2) {
                    jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Chrome khulne ko bheja, par screen pe aaya nahi. User se poochho ki Chrome khula ya nahi.", false);
                    if (AbstractC8011tn2.o("unverified")) {
                        return jSONObjectR2;
                    }
                    jSONObjectR2.put("_reason", "unverified");
                    return jSONObjectR2;
                }
                if (iOrdinal == 3) {
                    throw new C6288nN();
                }
                jSONObjectR3 = AbstractC0094Ax.r("success", "message", "Is phone pe link kholne wala koi browser nahi mila.", false);
                if (AbstractC8011tn2.o("blocked_by_os")) {
                    return jSONObjectR3;
                }
                jSONObjectR3.put("_reason", "blocked_by_os");
                return jSONObjectR3;
            }
            if (i2 == 2) {
                long j = c2831aS2.U;
                String str11 = c2831aS2.R;
                Gg3.i(objG);
                str2 = str11;
                jElapsedRealtime = j;
                l01 = (L01) objG;
                if (l01 instanceof J01) {
                    File file2 = AbstractC3806e6.a;
                    J01 j01 = (J01) l01;
                    AbstractC7896tN0.l("WEB open host=", AbstractC6043mS2.a(str2), " NOT_SHOWN why=", j01.a);
                    str5 = j01.a;
                    if (str5 != null) {
                        strE = AbstractC6079mb1.e("Mera browser is phone pe nahi khul paya (WebView kaam nahi kar raha: ", str5, "). User se kaho Play Store se 'Android System WebView' update kar le, ya web_open(in_chrome=true) se Chrome me khol do.");
                    } else {
                        strE = "Browser ki screen samne nahi aa payi (phone ne background se kholne nahi diya). User se kaho Maya app ek baar khol le, phir dobara try karo.";
                    }
                    jSONObjectR4 = AbstractC0094Ax.r("success", "message", strE, false);
                    if (!AbstractC8011tn2.o("blocked_by_os")) {
                        jSONObjectR4.put("_reason", "blocked_by_os");
                    }
                    return jSONObjectR4;
                }
                c2831aS2.R = str2;
                c2831aS2.S = l01;
                c2831aS2.U = jElapsedRealtime;
                c2831aS2.X = 3;
                if (R03.b(600L, c2831aS2) == xu) {
                    return xu;
                }
            } else if (i2 == 3) {
                long j2 = c2831aS2.U;
                L01 l03 = c2831aS2.S;
                String str12 = c2831aS2.R;
                Gg3.i(objG);
                l01 = l03;
                str6 = "_reason";
                jElapsedRealtime = j2;
                str2 = str12;
            } else {
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                long j3 = c2831aS2.U;
                String str13 = c2831aS2.T;
                l02 = c2831aS2.S;
                str8 = c2831aS2.R;
                Gg3.i(objG);
                str10 = "WEB open host=";
                str7 = str13;
                str6 = "_reason";
                jElapsedRealtime = j3;
            }
            gs2 = (GS2) objG;
            File file3 = AbstractC3806e6.a;
            String strA = AbstractC6043mS2.a(str8);
            K01 k01 = (K01) l02;
            if (gs2 != null || (list = gs2.f) == null) {
                size = -1;
            } else {
                size = list.size();
            }
            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
            StringBuilder sbB = AbstractC2868ab2.b(str10, strA, " loaded=");
            z2 = k01.a;
            sbB.append(z2);
            sbB.append(" els=");
            sbB.append(size);
            sbB.append(" ms=");
            sbB.append(jElapsedRealtime2);
            AbstractC3806e6.c(sbB.toString());
            if (gs2 != null) {
                if (str7 == null && gs2.f.isEmpty()) {
                    strE2 = AbstractC6079mb1.e("Page load me dikkat: ", str7, ".");
                } else if (z2) {
                    strE2 = "Maya ke browser me khul gaya.";
                } else {
                    strE2 = "Page abhi poora load nahi hua, jo dikh raha hai wo ye hai.";
                }
                return AbstractC0094Ax.r("success", "message", C7191qj1.F(gs2, strE2), true);
            }
            if (str7 != null) {
                strE3 = AbstractC6079mb1.e("Page load nahi hua: ", str7, ". Internet check karke dobara try karo.");
            } else {
                strE3 = "Browser khul gaya par page abhi padh nahi paayi (load ho raha hai). Thodi der me web_read karo.";
            }
            str9 = str7 != null ? "unreachable" : "unverified";
            jSONObjectR5 = AbstractC0094Ax.r("success", "message", strE3, false);
            if (!AbstractC8011tn2.o(str9)) {
                jSONObjectR5.put(str6, str9);
            }
            return jSONObjectR5;
        }
        Gg3.i(objG);
        Context context = this.a;
        if (z) {
            if (!AbstractC8011tn2.o(str)) {
                AbstractC3429cg3 abstractC3429cg3E = AbstractC6043mS2.e(str);
                C5775lS2 c5775lS2 = abstractC3429cg3E instanceof C5775lS2 ? (C5775lS2) abstractC3429cg3E : null;
                if (c5775lS2 != null) {
                    str3 = c5775lS2.c;
                } else {
                    str3 = null;
                }
            } else {
                str3 = ((M01) C2713a11.c.O.getValue()).a;
                if (!AbstractC8011tn2.u(str3, "http", false)) {
                    str3 = null;
                }
            }
            if (str3 == null) {
                JSONObject jSONObjectR6 = AbstractC0094Ax.r("success", "message", "Chrome me kya kholna hai? Website ka naam ya link batao.", false);
                if (!AbstractC8011tn2.o("needs_input")) {
                    jSONObjectR6.put("_reason", "needs_input");
                }
                return jSONObjectR6;
            }
            C2713a11 c2713a11 = C2713a11.a;
            c2831aS2.R = str3;
            c2831aS2.X = 1;
            objG = c2713a11.h(c2831aS2, context, str3);
            if (objG == xu) {
                return xu;
            }
            str4 = str3;
            H01 h02 = (H01) objG;
            File file4 = AbstractC3806e6.a;
            AbstractC3806e6.c("WEB chrome host=" + AbstractC6043mS2.a(str4) + " -> " + h02);
            iOrdinal = h02.ordinal();
            if (iOrdinal != 0) {
                return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Chrome me khol diya (", AbstractC6043mS2.a(str4), "). Chrome me main sirf normal screen tools (read_screen_elements, tap_element) se madad kar sakti hun - mere browser wale web_* tools wahan kaam nahi karte. Google sign-in user khud karega."), true);
            }
            if (iOrdinal != 1) {
                jSONObjectR = AbstractC0094Ax.r("success", "message", "Chrome me kholne ko bhej diya, par screen dekh ke confirm nahi kar saki. Chrome me main sirf normal screen tools (read_screen_elements, tap_element) se madad kar sakti hun - mere browser wale web_* tools wahan kaam nahi karte. Google sign-in user khud karega.", true);
                if (AbstractC8011tn2.o("unverified")) {
                    return jSONObjectR;
                }
                jSONObjectR.put("_reason", "unverified");
                return jSONObjectR;
            }
            if (iOrdinal != 2) {
                jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Chrome khulne ko bheja, par screen pe aaya nahi. User se poochho ki Chrome khula ya nahi.", false);
                if (AbstractC8011tn2.o("unverified")) {
                    return jSONObjectR2;
                }
                jSONObjectR2.put("_reason", "unverified");
                return jSONObjectR2;
            }
            if (iOrdinal == 3) {
                throw new C6288nN();
            }
            jSONObjectR3 = AbstractC0094Ax.r("success", "message", "Is phone pe link kholne wala koi browser nahi mila.", false);
            if (AbstractC8011tn2.o("blocked_by_os")) {
                return jSONObjectR3;
            }
            jSONObjectR3.put("_reason", "blocked_by_os");
            return jSONObjectR3;
        }
        AbstractC3429cg3 abstractC3429cg3E2 = AbstractC6043mS2.e(str);
        if (abstractC3429cg3E2 instanceof C5507kS2) {
            JSONObject jSONObjectR7 = AbstractC0094Ax.r("success", "message", AbstractC8011tn2.o(str) ? "Kaunsi website kholni hai? Naam, link ya kya dhoondhna hai, batao." : NK.h(new StringBuilder("Ye address nahi khol sakti ("), ((C5507kS2) abstractC3429cg3E2).c, "). Website ka naam ya https link do."), false);
            if (!AbstractC8011tn2.o("needs_input")) {
                jSONObjectR7.put("_reason", "needs_input");
            }
            return jSONObjectR7;
        }
        if (!(abstractC3429cg3E2 instanceof C5775lS2)) {
            throw new C6288nN();
        }
        jElapsedRealtime = SystemClock.elapsedRealtime();
        C2713a11 c2713a12 = C2713a11.a;
        str2 = ((C5775lS2) abstractC3429cg3E2).c;
        c2831aS2.R = str2;
        c2831aS2.U = jElapsedRealtime;
        c2831aS2.X = 2;
        objG = c2713a12.g(c2831aS2, context, str2);
        if (objG == xu) {
            return xu;
        }
        l01 = (L01) objG;
        if (l01 instanceof J01) {
            File file5 = AbstractC3806e6.a;
            J01 j02 = (J01) l01;
            AbstractC7896tN0.l("WEB open host=", AbstractC6043mS2.a(str2), " NOT_SHOWN why=", j02.a);
            str5 = j02.a;
            if (str5 != null) {
                strE = AbstractC6079mb1.e("Mera browser is phone pe nahi khul paya (WebView kaam nahi kar raha: ", str5, "). User se kaho Play Store se 'Android System WebView' update kar le, ya web_open(in_chrome=true) se Chrome me khol do.");
            } else {
                strE = "Browser ki screen samne nahi aa payi (phone ne background se kholne nahi diya). User se kaho Maya app ek baar khol le, phir dobara try karo.";
            }
            jSONObjectR4 = AbstractC0094Ax.r("success", "message", strE, false);
            if (!AbstractC8011tn2.o("blocked_by_os")) {
                jSONObjectR4.put("_reason", "blocked_by_os");
            }
            return jSONObjectR4;
        }
        c2831aS2.R = str2;
        c2831aS2.S = l01;
        c2831aS2.U = jElapsedRealtime;
        c2831aS2.X = 3;
        if (R03.b(600L, c2831aS2) == xu) {
            return xu;
        }
        C2713a11 c2713a13 = C2713a11.a;
        str7 = ((M01) C2713a11.c.O.getValue()).e;
        c2831aS2.R = str2;
        c2831aS2.S = l01;
        c2831aS2.T = str7;
        c2831aS2.U = jElapsedRealtime;
        c2831aS2.X = 4;
        Object objI = c2713a13.i(c2831aS2);
        if (objI == xu) {
            return xu;
        }
        String str14 = str2;
        l02 = l01;
        objG = objI;
        str8 = str14;
        gs2 = (GS2) objG;
        File file6 = AbstractC3806e6.a;
        String strA2 = AbstractC6043mS2.a(str8);
        K01 k02 = (K01) l02;
        if (gs2 != null) {
            size = -1;
        } else {
            size = -1;
        }
        long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime;
        StringBuilder sbB2 = AbstractC2868ab2.b(str10, strA2, " loaded=");
        z2 = k02.a;
        sbB2.append(z2);
        sbB2.append(" els=");
        sbB2.append(size);
        sbB2.append(" ms=");
        sbB2.append(jElapsedRealtime3);
        AbstractC3806e6.c(sbB2.toString());
        if (gs2 != null) {
            if (str7 != null) {
                strE3 = AbstractC6079mb1.e("Page load nahi hua: ", str7, ". Internet check karke dobara try karo.");
            } else {
                strE3 = "Browser khul gaya par page abhi padh nahi paayi (load ho raha hai). Thodi der me web_read karo.";
            }
            if (str7 != null) {
            }
            jSONObjectR5 = AbstractC0094Ax.r("success", "message", strE3, false);
            if (!AbstractC8011tn2.o(str9)) {
                jSONObjectR5.put(str6, str9);
            }
            return jSONObjectR5;
        }
        if (str7 == null) {
            if (z2) {
                strE2 = "Page abhi poora load nahi hua, jo dikh raha hai wo ye hai.";
            } else {
                strE2 = "Maya ke browser me khul gaya.";
            }
        } else if (z2) {
            strE2 = "Page abhi poora load nahi hua, jo dikh raha hai wo ye hai.";
        } else {
            strE2 = "Maya ke browser me khul gaya.";
        }
        return AbstractC0094Ax.r("success", "message", C7191qj1.F(gs2, strE2), true);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00f3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x0104 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x0105  */
    /* JADX WARN: Code duplicated, block: B:42:0x011a  */
    /* JADX WARN: Code duplicated, block: B:43:0x011c  */
    /* JADX WARN: Code duplicated, block: B:46:0x0132  */
    /* JADX WARN: Code duplicated, block: B:48:0x0141  */
    /* JADX WARN: Code duplicated, block: B:57:0x016f  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final Object m(GS2 gs2, C4973iS2 c4973iS2, InterfaceC4174fU interfaceC4174fU) {
        C3099bS2 c3099bS2;
        C8396vE0 c8396vE0;
        long j;
        C4705hS2 c4705hS2;
        GS2 gs3;
        C4973iS2 c4973iS3;
        long j2;
        GS2 gs4;
        GS2 gs5;
        boolean z;
        String strA;
        String str;
        GS2 gs6 = gs2;
        C4973iS2 c4973iS4 = c4973iS2;
        if (interfaceC4174fU instanceof C3099bS2) {
            c3099bS2 = (C3099bS2) interfaceC4174fU;
            int i = c3099bS2.Y;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3099bS2.Y = i - Integer.MIN_VALUE;
            } else {
                c3099bS2 = new C3099bS2(this, interfaceC4174fU);
            }
        } else {
            c3099bS2 = new C3099bS2(this, interfaceC4174fU);
        }
        Object objJ = c3099bS2.W;
        XU xu = XU.O;
        int i2 = c3099bS2.Y;
        if (i2 != 0) {
            if (i2 == 1) {
                long j3 = c3099bS2.V;
                c8396vE0 = c3099bS2.U;
                C4973iS2 c4973iS5 = c3099bS2.T;
                GS2 gs7 = (GS2) c3099bS2.S;
                C4705hS2 c4705hS3 = (C4705hS2) c3099bS2.R;
                Gg3.i(objJ);
                c4973iS4 = c4973iS5;
                gs6 = gs7;
                c4705hS2 = c4705hS3;
                j = j3;
            } else if (i2 == 2) {
                j2 = c3099bS2.V;
                c4973iS3 = (C4973iS2) c3099bS2.S;
                gs3 = (GS2) c3099bS2.R;
                Gg3.i(objJ);
                c3099bS2.R = gs3;
                c3099bS2.S = c4973iS3;
                c3099bS2.V = j2;
                c3099bS2.Y = 3;
                if (R03.b(600L, c3099bS2) == xu) {
                    return xu;
                }
                C2713a11 c2713a11 = C2713a11.a;
                c3099bS2.R = gs3;
                c3099bS2.S = c4973iS3;
                c3099bS2.V = j2;
                c3099bS2.Y = 4;
                objJ = c2713a11.i(c3099bS2);
                if (objJ == xu) {
                    return xu;
                }
                gs4 = gs3;
            } else if (i2 == 3) {
                j2 = c3099bS2.V;
                c4973iS3 = (C4973iS2) c3099bS2.S;
                gs3 = (GS2) c3099bS2.R;
                Gg3.i(objJ);
                C2713a11 c2713a12 = C2713a11.a;
                c3099bS2.R = gs3;
                c3099bS2.S = c4973iS3;
                c3099bS2.V = j2;
                c3099bS2.Y = 4;
                objJ = c2713a12.i(c3099bS2);
                if (objJ == xu) {
                    return xu;
                }
                gs4 = gs3;
            } else {
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j2 = c3099bS2.V;
                c4973iS3 = (C4973iS2) c3099bS2.S;
                gs4 = (GS2) c3099bS2.R;
                Gg3.i(objJ);
            }
            gs5 = (GS2) objJ;
            File file = AbstractC3806e6.a;
            int i3 = c4973iS3.a;
            String strB = gs4.b();
            if (C2713a11.i.get() > j2) {
                z = true;
            } else {
                z = false;
            }
            AbstractC8442vP2.j(AbstractC0094Ax.k("WEB click #", i3, " host=", strB, " navigated="), z);
            if (gs5 == null) {
                return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", c4973iS3.a(), "' daba diya; naya page abhi load ho raha hai - thodi der me web_read karo."), true);
            }
            if (!AbstractC2894ag3.b(gs5.c, gs4.c) && AbstractC2894ag3.b(gs5.e, gs4.e) && gs5.f.size() == gs4.f.size()) {
                strA = c4973iS3.a();
                str = "' daba diya, par page pe kuch badla nahi dikha.";
            } else {
                strA = c4973iS3.a();
                str = "' daba diya.";
            }
            return AbstractC0094Ax.r("success", "message", C7191qj1.F(gs5, AbstractC6079mb1.e("'", strA, str)), true);
        }
        Gg3.i(objJ);
        C2713a11 c2713a13 = C2713a11.a;
        long j4 = C2713a11.i.get();
        c8396vE0 = C8396vE0.a;
        String strB2 = AbstractC5570kg3.b(c4973iS4.a, gs6.c);
        c3099bS2.R = this;
        c3099bS2.S = gs6;
        c3099bS2.T = c4973iS4;
        c3099bS2.U = c8396vE0;
        c3099bS2.V = j4;
        c3099bS2.Y = 1;
        objJ = C2713a11.j(c2713a13, strB2, c3099bS2);
        if (objJ == xu) {
            return xu;
        }
        j = j4;
        c4705hS2 = this;
        c8396vE0.getClass();
        JSONObject jSONObjectA = C8396vE0.a((String) objJ);
        if (jSONObjectA == null || !jSONObjectA.optBoolean("ok")) {
            String strOptString = jSONObjectA != null ? jSONObjectA.optString("why") : null;
            if (strOptString == null) {
                strOptString = "";
            }
            c4705hS2.getClass();
            return o(c4973iS4, strOptString);
        }
        C2713a11 c2713a14 = C2713a11.a;
        c3099bS2.R = gs6;
        c3099bS2.S = c4973iS4;
        c3099bS2.T = null;
        c3099bS2.U = null;
        c3099bS2.V = j;
        c3099bS2.Y = 2;
        long j5 = j;
        if (c2713a14.b(j, 6000L, c3099bS2) == xu) {
            return xu;
        }
        gs3 = gs6;
        c4973iS3 = c4973iS4;
        j2 = j5;
        c3099bS2.R = gs3;
        c3099bS2.S = c4973iS3;
        c3099bS2.V = j2;
        c3099bS2.Y = 3;
        if (R03.b(600L, c3099bS2) == xu) {
            return xu;
        }
        C2713a11 c2713a15 = C2713a11.a;
        c3099bS2.R = gs3;
        c3099bS2.S = c4973iS3;
        c3099bS2.V = j2;
        c3099bS2.Y = 4;
        objJ = c2713a15.i(c3099bS2);
        if (objJ == xu) {
            return xu;
        }
        gs4 = gs3;
        gs5 = (GS2) objJ;
        File file2 = AbstractC3806e6.a;
        int i4 = c4973iS3.a;
        String strB3 = gs4.b();
        if (C2713a11.i.get() > j2) {
            z = true;
        } else {
            z = false;
        }
        AbstractC8442vP2.j(AbstractC0094Ax.k("WEB click #", i4, " host=", strB3, " navigated="), z);
        if (gs5 == null) {
            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", c4973iS3.a(), "' daba diya; naya page abhi load ho raha hai - thodi der me web_read karo."), true);
        }
        if (!AbstractC2894ag3.b(gs5.c, gs4.c)) {
            strA = c4973iS3.a();
            str = "' daba diya.";
        } else {
            strA = c4973iS3.a();
            str = "' daba diya.";
        }
        return AbstractC0094Ax.r("success", "message", C7191qj1.F(gs5, AbstractC6079mb1.e("'", strA, str)), true);
    }

    /* JADX WARN: Code duplicated, block: B:208:0x04f4  */
    /* JADX WARN: Code duplicated, block: B:36:0x014b  */
    /* JADX WARN: Code duplicated, block: B:38:0x0168 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x0169  */
    /* JADX WARN: Code duplicated, block: B:42:0x017b  */
    /* JADX WARN: Code duplicated, block: B:44:0x0194 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x0195  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:208:0x04f4 -> B:49:0x01a1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x0195 -> B:46:0x019b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object n(defpackage.GS2 r29, defpackage.C4973iS2 r30, java.lang.String r31, defpackage.InterfaceC4174fU r32) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 1622
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C4705hS2.n(GS2, iS2, java.lang.String, fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:32:0x007f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x0080  */
    /* JADX WARN: Code duplicated, block: B:36:0x0087  */
    /* JADX WARN: Code duplicated, block: B:39:0x008e  */
    /* JADX WARN: Code duplicated, block: B:42:0x009f  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object q(InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C3634dS2 c3634dS2;
        GS2 gs2;
        Object objI;
        GS2 gs3;
        JSONObject jSONObjectR;
        if (interfaceC4174fU instanceof C3634dS2) {
            c3634dS2 = (C3634dS2) interfaceC4174fU;
            int i = c3634dS2.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3634dS2.U = i - Integer.MIN_VALUE;
            } else {
                c3634dS2 = new C3634dS2(this, interfaceC4174fU);
            }
        } else {
            c3634dS2 = new C3634dS2(this, interfaceC4174fU);
        }
        Object objI2 = c3634dS2.S;
        XU xu = XU.O;
        int i2 = c3634dS2.U;
        if (i2 != 0) {
            if (i2 == 1) {
                Gg3.i(objI2);
            } else if (i2 == 2) {
                GS2 gs4 = c3634dS2.R;
                Gg3.i(objI2);
                gs2 = gs4;
                C2713a11 c2713a11 = C2713a11.a;
                c3634dS2.R = gs2;
                c3634dS2.U = 3;
                objI = c2713a11.i(c3634dS2);
                if (objI == xu) {
                    return xu;
                }
                gs3 = gs2;
                objI2 = objI;
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                gs3 = c3634dS2.R;
                Gg3.i(objI2);
            }
            gs2 = (GS2) objI2;
            if (gs2 == null) {
                gs2 = gs3;
            }
            if (gs2 == null) {
                jSONObjectR = AbstractC0094Ax.r("success", "message", "Page abhi padh nahi paayi (load ho raha hai). Thodi der me dobara web_read karo.", false);
                if (!AbstractC8011tn2.o("unverified")) {
                    jSONObjectR.put("_reason", "unverified");
                }
                return jSONObjectR;
            }
            File file = AbstractC3806e6.a;
            StringBuilder sbL = AbstractC1329Mu.l("WEB read host=", gs2.f.size(), gs2.b(), " els=", " frames=");
            sbL.append(gs2.h);
            AbstractC3806e6.c(sbL.toString());
            return AbstractC0094Ax.r("success", "message", C7191qj1.F(gs2, ""), true);
        }
        Gg3.i(objI2);
        C2713a11 c2713a12 = C2713a11.a;
        if (C2713a11.e() == null) {
            return k();
        }
        c3634dS2.U = 1;
        objI2 = c2713a12.i(c3634dS2);
        if (objI2 == xu) {
            return xu;
        }
        gs2 = (GS2) objI2;
        if (gs2 == null || AbstractC2894ag3.b(gs2.d, "loading")) {
            C2713a11 c2713a13 = C2713a11.a;
            c3634dS2.R = gs2;
            c3634dS2.U = 2;
            if (c2713a13.a(6000L, c3634dS2) == xu) {
                return xu;
            }
            C2713a11 c2713a14 = C2713a11.a;
            c3634dS2.R = gs2;
            c3634dS2.U = 3;
            objI = c2713a14.i(c3634dS2);
            if (objI == xu) {
                return xu;
            }
            gs3 = gs2;
            objI2 = objI;
            gs2 = (GS2) objI2;
            if (gs2 == null) {
                gs2 = gs3;
            }
        }
        if (gs2 == null) {
            jSONObjectR = AbstractC0094Ax.r("success", "message", "Page abhi padh nahi paayi (load ho raha hai). Thodi der me dobara web_read karo.", false);
            if (!AbstractC8011tn2.o("unverified")) {
                jSONObjectR.put("_reason", "unverified");
            }
            return jSONObjectR;
        }
        File file2 = AbstractC3806e6.a;
        StringBuilder sbL2 = AbstractC1329Mu.l("WEB read host=", gs2.f.size(), gs2.b(), " els=", " frames=");
        sbL2.append(gs2.h);
        AbstractC3806e6.c(sbL2.toString());
        return AbstractC0094Ax.r("success", "message", C7191qj1.F(gs2, ""), true);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object r(Integer num, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C3901eS2 c3901eS2;
        Object next;
        C4973iS2 c4973iS2;
        GS2 gs2;
        int i;
        Object sr2;
        JSONObject jSONObjectOptJSONObject;
        Integer num2 = num;
        if (interfaceC4174fU instanceof C3901eS2) {
            c3901eS2 = (C3901eS2) interfaceC4174fU;
            int i2 = c3901eS2.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c3901eS2.W = i2 - Integer.MIN_VALUE;
            } else {
                c3901eS2 = new C3901eS2(this, interfaceC4174fU);
            }
        } else {
            c3901eS2 = new C3901eS2(this, interfaceC4174fU);
        }
        Object objJ = c3901eS2.U;
        XU xu = XU.O;
        int i3 = c3901eS2.W;
        if (i3 == 0) {
            Gg3.i(objJ);
            C2713a11 c2713a11 = C2713a11.a;
            if (C2713a11.e() == null) {
                return new RR2(k());
            }
            if (num2 == null) {
                JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "Kaunsa? web_read me jo #id diya tha wo number bhejo (id).", false);
                if (!AbstractC8011tn2.o("needs_input")) {
                    jSONObjectR.put("_reason", "needs_input");
                }
                return new RR2(jSONObjectR);
            }
            GS2 gs3 = C2713a11.h;
            if (gs3 == null) {
                JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Pehle web_read karo, phir #id ke saath.", false);
                if (!AbstractC8011tn2.o("needs_input")) {
                    jSONObjectR2.put("_reason", "needs_input");
                }
                return new RR2(jSONObjectR2);
            }
            int iIntValue = num.intValue();
            Iterator it = gs3.f.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((C4973iS2) next).a != iIntValue);
            c4973iS2 = (C4973iS2) next;
            if (c4973iS2 == null) {
                JSONObject jSONObjectR3 = AbstractC0094Ax.r("success", "message", "#" + num2 + " is page ke last read me nahi hai. web_read karke sahi #id lo.", false);
                if (!AbstractC8011tn2.o("not_found")) {
                    jSONObjectR3.put("_reason", "not_found");
                }
                return new RR2(jSONObjectR3);
            }
            String strE = AbstractC5570kg3.e("var f=find(" + num.intValue() + "," + AbstractC5570kg3.c(gs3.c) + ");if(!f.el)return {page:W.__mayaPage,why:f.why};return {page:W.__mayaPage,found:true,el:desc(f.el,true)};");
            c3901eS2.R = num2;
            c3901eS2.S = gs3;
            c3901eS2.T = c4973iS2;
            c3901eS2.W = 1;
            objJ = C2713a11.j(c2713a11, strE, c3901eS2);
            if (objJ == xu) {
                return xu;
            }
            gs2 = gs3;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C4973iS2 c4973iS3 = c3901eS2.T;
            gs2 = c3901eS2.S;
            Integer num3 = c3901eS2.R;
            Gg3.i(objJ);
            c4973iS2 = c4973iS3;
            num2 = num3;
        }
        JSONObject jSONObjectA = C8396vE0.a((String) objJ);
        C4973iS2 c4973iS2E = (jSONObjectA == null || (jSONObjectOptJSONObject = jSONObjectA.optJSONObject("el")) == null) ? null : AbstractC5838lg3.e(jSONObjectOptJSONObject);
        Set set = AbstractC6043mS2.a;
        String str = gs2.c;
        String strOptString = jSONObjectA != null ? jSONObjectA.optString("page") : null;
        if (strOptString == null || strOptString.length() == 0 || !strOptString.equals(str)) {
            i = 2;
        } else if (c4973iS2E == null) {
            i = 3;
        } else {
            i = AbstractC2894ag3.b(AbstractC6043mS2.d(c4973iS2E), AbstractC6043mS2.d(c4973iS2)) ? 1 : 4;
        }
        int iC = AbstractC0094Ax.C(i);
        if (iC == 0) {
            if (c4973iS2E != null) {
                c4973iS2 = c4973iS2E;
            }
            sr2 = new SR2(c4973iS2, gs2);
        } else if (iC == 1) {
            JSONObject jSONObjectR4 = AbstractC0094Ax.r("success", "message", "Page badal gaya hai, purane #id ab kaam nahi karte. Pehle web_read karo.", false);
            if (!AbstractC8011tn2.o("stale")) {
                jSONObjectR4.put("_reason", "stale");
            }
            sr2 = new RR2(jSONObjectR4);
        } else if (iC == 2) {
            JSONObject jSONObjectR5 = AbstractC0094Ax.r("success", "message", "#" + num2 + " ab page pe nahi hai. web_read karke dobara dekho.", false);
            if (!AbstractC8011tn2.o("stale")) {
                jSONObjectR5.put("_reason", "stale");
            }
            sr2 = new RR2(jSONObjectR5);
        } else {
            if (iC != 3) {
                throw new C6288nN();
            }
            JSONObject jSONObjectR6 = AbstractC0094Ax.r("success", "message", "#" + num2 + " ki jagah ab kuch aur hai. web_read karke sahi #id lo.", false);
            if (!AbstractC8011tn2.o("stale")) {
                jSONObjectR6.put("_reason", "stale");
            }
            sr2 = new RR2(jSONObjectR6);
        }
        return sr2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object s(GS2 gs2, C4973iS2 c4973iS2, InterfaceC4174fU interfaceC4174fU) {
        C4169fS2 c4169fS2;
        if (interfaceC4174fU instanceof C4169fS2) {
            c4169fS2 = (C4169fS2) interfaceC4174fU;
            int i = c4169fS2.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4169fS2.U = i - Integer.MIN_VALUE;
            } else {
                c4169fS2 = new C4169fS2(this, interfaceC4174fU);
            }
        } else {
            c4169fS2 = new C4169fS2(this, interfaceC4174fU);
        }
        Object obj = c4169fS2.S;
        XU xu = XU.O;
        int i2 = c4169fS2.U;
        if (i2 == 0) {
            Gg3.i(obj);
            C2713a11 c2713a11 = C2713a11.a;
            int i3 = c4973iS2.a;
            String str = gs2.c;
            C4506gi.a.a();
            String str2 = String.format("#%06X", Arrays.copyOf(new Object[]{Integer.valueOf(Qh3.n(C4506gi.c().m) & 16777215)}, 1));
            String strC = AbstractC5570kg3.c(str);
            String strC2 = AbstractC5570kg3.c(str2);
            StringBuilder sbK = AbstractC0094Ax.k("var f=find(", i3, ",", strC, ");if(!f.el)return {ok:false,why:f.why};var el=f.el;if(W.__mayaHl&&W.__mayaHl!==el){try{W.__mayaHl.style.outline=W.__mayaHlWas||'';}catch(e){}}if(W.__mayaHl!==el){W.__mayaHlWas=el.style.outline;W.__mayaHl=el;}try{el.scrollIntoView({block:'center'});}catch(e){}el.style.outline='3px solid '+");
            sbK.append(strC2);
            sbK.append(";el.style.outlineOffset='2px';try{el.focus();}catch(e){}return {ok:true};");
            String strE = AbstractC5570kg3.e(sbK.toString());
            c4169fS2.R = c4973iS2;
            c4169fS2.U = 1;
            if (C2713a11.j(c2713a11, strE, c4169fS2) == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c4973iS2 = c4169fS2.R;
            Gg3.i(obj);
        }
        C2544Yl2 c2544Yl2 = C2713a11.d;
        String strA = c4973iS2.a();
        if (AbstractC8011tn2.o(strA)) {
            strA = "#" + c4973iS2.a;
        }
        F01 f01 = new F01(strA);
        c2544Yl2.getClass();
        c2544Yl2.j(null, f01);
        return UG2.a;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x026e  */
    /* JADX WARN: Code duplicated, block: B:102:0x0274  */
    /* JADX WARN: Code duplicated, block: B:103:0x0289  */
    /* JADX WARN: Code duplicated, block: B:104:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:106:0x02af  */
    /* JADX WARN: Code duplicated, block: B:108:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:110:0x02de A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:111:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:112:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:114:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:117:0x031b  */
    /* JADX WARN: Code duplicated, block: B:118:0x0321  */
    /* JADX WARN: Code duplicated, block: B:121:0x032b A[LOOP:2: B:119:0x0325->B:121:0x032b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:124:0x0342  */
    /* JADX WARN: Code duplicated, block: B:127:0x0376  */
    /* JADX WARN: Code duplicated, block: B:129:0x0396 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:130:0x0397  */
    /* JADX WARN: Code duplicated, block: B:132:0x039c  */
    /* JADX WARN: Code duplicated, block: B:135:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:137:0x03c1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:138:0x03c2 A[PHI: r1
  0x03c2: PHI (r1v39 java.lang.Object) = (r1v36 java.lang.Object), (r1v1 java.lang.Object) binds: [B:136:0x03bf, B:13:0x0056] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:139:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:141:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:143:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:145:0x03df  */
    /* JADX WARN: Code duplicated, block: B:146:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:148:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:149:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:152:0x040b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:153:0x040c  */
    /* JADX WARN: Code duplicated, block: B:156:0x041d  */
    /* JADX WARN: Code duplicated, block: B:159:0x0435  */
    /* JADX WARN: Code duplicated, block: B:162:0x0454  */
    /* JADX WARN: Code duplicated, block: B:163:0x0457 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:164:0x0459  */
    /* JADX WARN: Code duplicated, block: B:165:0x045c  */
    /* JADX WARN: Code duplicated, block: B:168:0x0128 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:177:0x0244 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:179:0x0244 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:29:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:31:0x00e8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:35:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:38:0x0107  */
    /* JADX WARN: Code duplicated, block: B:40:0x010b  */
    /* JADX WARN: Code duplicated, block: B:43:0x0119  */
    /* JADX WARN: Code duplicated, block: B:50:0x0130  */
    /* JADX WARN: Code duplicated, block: B:53:0x014a  */
    /* JADX WARN: Code duplicated, block: B:55:0x014e  */
    /* JADX WARN: Code duplicated, block: B:57:0x0157  */
    /* JADX WARN: Code duplicated, block: B:59:0x015f  */
    /* JADX WARN: Code duplicated, block: B:61:0x0165  */
    /* JADX WARN: Code duplicated, block: B:63:0x0177 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:64:0x0178  */
    /* JADX WARN: Code duplicated, block: B:67:0x018c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:68:0x018d A[PHI: r1
  0x018d: PHI (r1v27 java.lang.Object) = (r1v26 java.lang.Object), (r1v1 java.lang.Object) binds: [B:66:0x018a, B:16:0x0080] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:69:0x018e  */
    /* JADX WARN: Code duplicated, block: B:71:0x0193  */
    /* JADX WARN: Code duplicated, block: B:73:0x01a2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:74:0x01a3 A[PHI: r1
  0x01a3: PHI (r1v28 java.lang.Object) = (r1v21 java.lang.Object), (r1v1 java.lang.Object) binds: [B:72:0x01a0, B:15:0x007b] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:75:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:77:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:81:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:83:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:84:0x0210  */
    /* JADX WARN: Code duplicated, block: B:87:0x0223  */
    /* JADX WARN: Code duplicated, block: B:89:0x022e  */
    /* JADX WARN: Code duplicated, block: B:91:0x0234  */
    /* JADX WARN: Code duplicated, block: B:97:0x0251  */
    /* JADX WARN: Code duplicated, block: B:99:0x0259  */
    /* JADX WARN: Instruction removed from duplicated block: B:102:0x0274, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:103:0x0289, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:114:0x02f3, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:83:0x01ff, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:99:0x0259, please report this as an issue */
    public final Object t(Integer num, boolean z, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C4437gS2 c4437gS2;
        boolean z2;
        Object objR;
        C4705hS2 c4705hS2;
        TR2 tr2;
        C4973iS2 c4973iS2;
        Object objI;
        boolean z3;
        C4705hS2 c4705hS3;
        C4973iS2 c4973iS3;
        GS2 gs2;
        int i;
        Iterator it;
        Object next;
        C4973iS2 c4973iS4;
        C9571zd0 c9571zd0A;
        StringBuilder sb;
        String strA;
        boolean zO;
        int i2;
        ArrayList<C4973iS2> arrayListA;
        ArrayList<String> arrayList;
        ArrayList arrayList2;
        XU xu;
        String str;
        String str2;
        String str3;
        C4973iS2 c4973iS5;
        String string;
        String string2;
        XU xu2;
        C4973iS2 c4973iS6;
        F42 f42;
        Enum enumC;
        String strA2;
        String str4;
        String strH;
        int iC;
        XU xu3;
        C4973iS2 c4973iS7;
        boolean z4;
        String str5;
        boolean z5;
        String str6;
        C2713a11 c2713a11;
        Context context;
        C4705hS2 c4705hS4;
        C4973iS2 c4973iS8;
        GS2 gs3;
        JSONObject jSONObjectR;
        JSONObject jSONObjectR2;
        String str7;
        String str8;
        int i3;
        boolean z6;
        C2713a11 c2713a12;
        Context context2;
        String str9;
        C4973iS2 c4973iS9;
        GS2 gs4;
        String strA3;
        boolean zO2;
        int i4;
        String str10;
        if (interfaceC4174fU instanceof C4437gS2) {
            c4437gS2 = (C4437gS2) interfaceC4174fU;
            int i5 = c4437gS2.a0;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c4437gS2.a0 = i5 - Integer.MIN_VALUE;
            } else {
                c4437gS2 = new C4437gS2(this, interfaceC4174fU);
            }
        } else {
            c4437gS2 = new C4437gS2(this, interfaceC4174fU);
        }
        Object objN = c4437gS2.Y;
        XU xu4 = XU.O;
        String str11 = "";
        String str12 = "message";
        String str13 = "success";
        switch (c4437gS2.a0) {
            case 0:
                Gg3.i(objN);
                c4437gS2.R = this;
                z2 = z;
                c4437gS2.W = z2;
                c4437gS2.a0 = 1;
                objR = r(num, c4437gS2);
                if (objR == xu4) {
                    return xu4;
                }
                c4705hS2 = this;
                tr2 = (TR2) objR;
                if (tr2 instanceof RR2) {
                    return ((RR2) tr2).a;
                }
                C2713a11 c2713a13 = C2713a11.a;
                c4437gS2.R = c4705hS2;
                c4973iS2 = ((SR2) tr2).b;
                c4437gS2.S = c4973iS2;
                c4437gS2.W = z2;
                c4437gS2.a0 = 2;
                objI = c2713a13.i(c4437gS2);
                if (objI == xu4) {
                    return xu4;
                }
                z3 = z2;
                objN = objI;
                c4705hS3 = c4705hS2;
                c4973iS3 = c4973iS2;
                gs2 = (GS2) objN;
                if (gs2 == null) {
                    jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Page abhi padh nahi paayi. web_read karo.", false);
                    if (!AbstractC8011tn2.o("unverified")) {
                        jSONObjectR2.put("_reason", "unverified");
                    }
                    return jSONObjectR2;
                }
                i = c4973iS3.a;
                it = gs2.f.iterator();
                do {
                    if (it.hasNext()) {
                        next = it.next();
                    } else {
                        next = null;
                    }
                    c4973iS4 = (C4973iS2) next;
                    if (c4973iS4 == null) {
                        jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC3708dj.l(new StringBuilder("#"), c4973iS3.a, " ab page pe nahi hai. web_read karo."), false);
                        if (!AbstractC8011tn2.o("stale")) {
                            jSONObjectR.put("_reason", "stale");
                        }
                        return jSONObjectR;
                    }
                    c9571zd0A = AbstractC0015Ad0.a(c4973iS4, gs2);
                    if (c9571zd0A.a == 3) {
                        c4705hS3.getClass();
                        return i();
                    }
                    if (!c9571zd0A.a()) {
                        c2713a11 = C2713a11.a;
                        context = c4705hS3.a;
                        c4437gS2.R = c4705hS3;
                        c4437gS2.S = gs2;
                        c4437gS2.T = c4973iS4;
                        c4437gS2.a0 = 3;
                        if (c2713a11.c(context, c4437gS2) == xu4) {
                            return xu4;
                        }
                        c4705hS4 = c4705hS3;
                        c4973iS8 = c4973iS4;
                        gs3 = gs2;
                        c4437gS2.R = null;
                        c4437gS2.S = null;
                        c4437gS2.T = null;
                        c4437gS2.a0 = 4;
                        objN = c4705hS4.m(gs3, c4973iS8, c4437gS2);
                        if (objN == xu4) {
                            return xu4;
                        }
                        return objN;
                    }
                    if (!c9571zd0A.b) {
                        c4437gS2.R = null;
                        c4437gS2.S = null;
                        c4437gS2.a0 = 5;
                        objN = c4705hS3.n(gs2, c4973iS4, "cod", c4437gS2);
                        if (objN == xu4) {
                            return xu4;
                        }
                        return objN;
                    }
                    sb = new StringBuilder("Site: ");
                    sb.append(gs2.b());
                    sb.append("\nButton: \"");
                    strA = c4973iS4.a();
                    zO = AbstractC8011tn2.o(strA);
                    i2 = c4973iS4.a;
                    if (zO) {
                        strA = AbstractC6494o8.j("#", i2);
                    }
                    sb.append(C7191qj1.H(strA));
                    sb.append("\"\n");
                    arrayListA = gs2.a(c4973iS4);
                    arrayList = new ArrayList();
                    arrayList2 = new ArrayList();
                    for (C4973iS2 c4973iS10 : arrayListA) {
                        strA2 = c4973iS10.a();
                        str4 = str11;
                        if (AbstractC8011tn2.o(strA2)) {
                            strA2 = "#" + c4973iS10.a;
                        }
                        strH = C7191qj1.H(strA2);
                        iC = AbstractC0094Ax.C(c4973iS10.c());
                        String str14 = str13;
                        if (iC != 1) {
                            xu3 = xu4;
                            z4 = c4973iS10.o;
                            c4973iS7 = c4973iS4;
                            if (iC != 2) {
                                z5 = c4973iS10.m;
                                str6 = c4973iS10.l;
                                if (!z5 || (!AbstractC8011tn2.o(str6))) {
                                    C9030xc0 c9030xc0 = C9030xc0.a;
                                    if (C9030xc0.b(c4973iS10, arrayListA) != null) {
                                        arrayList.add(strH + ": aapne bhara");
                                    } else if (C9030xc0.c(c4973iS10)) {
                                        arrayList.add(strH + ": bhara hua (chhupa)");
                                    } else {
                                        arrayList.add(strH + ": " + C7191qj1.H(AbstractC5868ln2.p0(80, str6)));
                                    }
                                } else if (z4) {
                                    arrayList2.add(strH);
                                }
                            } else if (c4973iS10.e()) {
                                str5 = (String) AbstractC6552oM.L(c4973iS10.x, c4973iS10.w);
                                if (str5 == null) {
                                    str5 = str4;
                                }
                                arrayList.add(strH + ": " + C7191qj1.H(AbstractC5868ln2.p0(80, str5)));
                            } else if (z4) {
                                arrayList2.add(strH);
                            }
                        } else {
                            xu3 = xu4;
                            c4973iS7 = c4973iS4;
                            if (AbstractC2894ag3.b(c4973iS10.n, Boolean.TRUE)) {
                                arrayList.add("[x] " + strH);
                            }
                        }
                        c4973iS4 = c4973iS7;
                        str11 = str4;
                        str12 = str12;
                        str13 = str14;
                        xu4 = xu3;
                    }
                    xu = xu4;
                    str = str11;
                    str2 = str12;
                    str3 = str13;
                    c4973iS5 = c4973iS4;
                    sb.append("Bhara hua:");
                    if (arrayList.isEmpty()) {
                        sb.append(" kuch nahi");
                    } else {
                        for (String str15 : arrayList) {
                            sb.append("\n- ");
                            sb.append(str15);
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        sb.append("\nKhaali (zaroori): ");
                        sb.append(AbstractC6552oM.Q(arrayList2, ", ", null, null, null, 62));
                    }
                    string = sb.toString();
                    StringBuilder sbL = AbstractC1329Mu.l("web:", i2, gs2.b(), "#", "@");
                    sbL.append(gs2.c);
                    string2 = sbL.toString();
                    if (z3) {
                        K42 k42 = K42.a;
                        c4437gS2.R = c4705hS3;
                        c4437gS2.S = gs2;
                        c4437gS2.T = c4973iS5;
                        c4437gS2.U = string;
                        c4437gS2.V = string2;
                        c4437gS2.W = z3;
                        c4437gS2.a0 = 6;
                        enumC = K42.a.c(string2, string, "web_submit", 1500L, (24 & 16) != 0, c4437gS2);
                        xu2 = xu;
                        if (enumC == xu2) {
                            return xu2;
                        }
                        c4973iS6 = c4973iS5;
                        objN = enumC;
                        f42 = (F42) objN;
                    } else {
                        xu2 = xu;
                        c4973iS6 = c4973iS5;
                        f42 = null;
                    }
                    if (f42 == F42.O) {
                        C2713a11.d.i(null);
                        c4437gS2.R = null;
                        c4437gS2.S = null;
                        c4437gS2.T = null;
                        c4437gS2.U = null;
                        c4437gS2.V = null;
                        c4437gS2.a0 = 7;
                        objN = c4705hS3.n(gs2, c4973iS6, "confirmed", c4437gS2);
                        if (objN == xu2) {
                            return xu2;
                        }
                        return objN;
                    }
                    if (f42 == F42.P) {
                        return AbstractC0094Ax.r(str3, str2, K42.q(K42.a, string2, string), true);
                    }
                    str7 = str2;
                    str8 = str3;
                    if (f42 == F42.Q) {
                        i3 = 1;
                    } else {
                        i3 = 0;
                    }
                    if (i3 == 0) {
                        z6 = false;
                        K42.o(K42.a, string2, string, false, 12);
                    } else {
                        z6 = false;
                    }
                    c2713a12 = C2713a11.a;
                    context2 = c4705hS3.a;
                    c4437gS2.R = gs2;
                    c4437gS2.S = c4973iS6;
                    c4437gS2.T = string;
                    c4437gS2.U = null;
                    c4437gS2.V = null;
                    c4437gS2.W = z3;
                    c4437gS2.X = i3;
                    c4437gS2.a0 = 8;
                    if (c2713a12.c(context2, c4437gS2) == xu2) {
                        return xu2;
                    }
                    str9 = string;
                    c4973iS9 = c4973iS6;
                    gs4 = gs2;
                    C2544Yl2 c2544Yl2 = C2713a11.d;
                    strA3 = c4973iS9.a();
                    zO2 = AbstractC8011tn2.o(strA3);
                    i4 = c4973iS9.a;
                    if (zO2) {
                        strA3 = AbstractC6494o8.j("#", i4);
                    }
                    E01 e01 = new E01(strA3);
                    c2544Yl2.getClass();
                    c2544Yl2.j(null, e01);
                    File file = AbstractC3806e6.a;
                    String strB = gs4.b();
                    if (i3 != 0) {
                        z6 = true;
                    }
                    StringBuilder sbK = AbstractC0094Ax.k("WEB submit #", i4, " host=", strB, " STAGED confirmed_arg=");
                    sbK.append(z3);
                    sbK.append(" waiting=");
                    sbK.append(z6);
                    AbstractC3806e6.c(sbK.toString());
                    if (i3 != 0) {
                        str10 = " (User ne abhi kuch bola nahi hai - pehle unki haan suno.)";
                    } else if (z3) {
                        str10 = " (Page badal gaya ya ye pehli call thi - is preview pe nayi haan chahiye.)";
                    } else {
                        str10 = str;
                    }
                    return AbstractC0094Ax.r(str8, str7, AbstractC1258Mc0.j("CONFIRM_REQUIRED - abhi kuch dabaya NAHI hai. Ye hoga:\n\n", str9, "\n\nYe user ko sunao (PROTECTED aur password ki value kabhi mat bolna) aur poochho \"daba dun?\". Saaf 'haan' ke baad wahi tool dobara call karo - same id ke saath aur confirmed=true.", str10), true);
                } while (((C4973iS2) next).a != i);
                c4973iS4 = (C4973iS2) next;
                if (c4973iS4 == null) {
                    jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC3708dj.l(new StringBuilder("#"), c4973iS3.a, " ab page pe nahi hai. web_read karo."), false);
                    if (!AbstractC8011tn2.o("stale")) {
                        jSONObjectR.put("_reason", "stale");
                    }
                    return jSONObjectR;
                }
                c9571zd0A = AbstractC0015Ad0.a(c4973iS4, gs2);
                if (c9571zd0A.a == 3) {
                    c4705hS3.getClass();
                    return i();
                }
                if (!c9571zd0A.a()) {
                    c2713a11 = C2713a11.a;
                    context = c4705hS3.a;
                    c4437gS2.R = c4705hS3;
                    c4437gS2.S = gs2;
                    c4437gS2.T = c4973iS4;
                    c4437gS2.a0 = 3;
                    if (c2713a11.c(context, c4437gS2) == xu4) {
                        return xu4;
                    }
                    c4705hS4 = c4705hS3;
                    c4973iS8 = c4973iS4;
                    gs3 = gs2;
                    c4437gS2.R = null;
                    c4437gS2.S = null;
                    c4437gS2.T = null;
                    c4437gS2.a0 = 4;
                    objN = c4705hS4.m(gs3, c4973iS8, c4437gS2);
                    if (objN == xu4) {
                        return xu4;
                    }
                    return objN;
                }
                if (!c9571zd0A.b) {
                    c4437gS2.R = null;
                    c4437gS2.S = null;
                    c4437gS2.a0 = 5;
                    objN = c4705hS3.n(gs2, c4973iS4, "cod", c4437gS2);
                    if (objN == xu4) {
                        return xu4;
                    }
                    return objN;
                }
                sb = new StringBuilder("Site: ");
                sb.append(gs2.b());
                sb.append("\nButton: \"");
                strA = c4973iS4.a();
                zO = AbstractC8011tn2.o(strA);
                i2 = c4973iS4.a;
                if (zO) {
                    strA = AbstractC6494o8.j("#", i2);
                }
                sb.append(C7191qj1.H(strA));
                sb.append("\"\n");
                arrayListA = gs2.a(c4973iS4);
                arrayList = new ArrayList();
                arrayList2 = new ArrayList();
                while (r18.hasNext()) {
                    strA2 = c4973iS10.a();
                    str4 = str11;
                    if (AbstractC8011tn2.o(strA2)) {
                        strA2 = "#" + c4973iS10.a;
                    }
                    strH = C7191qj1.H(strA2);
                    iC = AbstractC0094Ax.C(c4973iS10.c());
                    String str16 = str13;
                    if (iC != 1) {
                        xu3 = xu4;
                        z4 = c4973iS10.o;
                        c4973iS7 = c4973iS4;
                        if (iC != 2) {
                            z5 = c4973iS10.m;
                            str6 = c4973iS10.l;
                            if (z5) {
                                C9030xc0 c9030xc1 = C9030xc0.a;
                                if (C9030xc0.b(c4973iS10, arrayListA) != null) {
                                    arrayList.add(strH + ": aapne bhara");
                                } else if (C9030xc0.c(c4973iS10)) {
                                    arrayList.add(strH + ": bhara hua (chhupa)");
                                } else {
                                    arrayList.add(strH + ": " + C7191qj1.H(AbstractC5868ln2.p0(80, str6)));
                                }
                            } else {
                                C9030xc0 c9030xc2 = C9030xc0.a;
                                if (C9030xc0.b(c4973iS10, arrayListA) != null) {
                                    arrayList.add(strH + ": aapne bhara");
                                } else if (C9030xc0.c(c4973iS10)) {
                                    arrayList.add(strH + ": bhara hua (chhupa)");
                                } else {
                                    arrayList.add(strH + ": " + C7191qj1.H(AbstractC5868ln2.p0(80, str6)));
                                }
                            }
                        } else if (c4973iS10.e()) {
                            str5 = (String) AbstractC6552oM.L(c4973iS10.x, c4973iS10.w);
                            if (str5 == null) {
                                str5 = str4;
                            }
                            arrayList.add(strH + ": " + C7191qj1.H(AbstractC5868ln2.p0(80, str5)));
                        } else if (z4) {
                            arrayList2.add(strH);
                        }
                    } else {
                        xu3 = xu4;
                        c4973iS7 = c4973iS4;
                        if (AbstractC2894ag3.b(c4973iS10.n, Boolean.TRUE)) {
                            arrayList.add("[x] " + strH);
                        }
                    }
                    c4973iS4 = c4973iS7;
                    str11 = str4;
                    str12 = str12;
                    str13 = str16;
                    xu4 = xu3;
                }
                xu = xu4;
                str = str11;
                str2 = str12;
                str3 = str13;
                c4973iS5 = c4973iS4;
                sb.append("Bhara hua:");
                if (arrayList.isEmpty()) {
                    sb.append(" kuch nahi");
                } else {
                    while (r0.hasNext()) {
                        sb.append("\n- ");
                        sb.append(str15);
                    }
                }
                if (!arrayList2.isEmpty()) {
                    sb.append("\nKhaali (zaroori): ");
                    sb.append(AbstractC6552oM.Q(arrayList2, ", ", null, null, null, 62));
                }
                string = sb.toString();
                StringBuilder sbL2 = AbstractC1329Mu.l("web:", i2, gs2.b(), "#", "@");
                sbL2.append(gs2.c);
                string2 = sbL2.toString();
                if (z3) {
                    K42 k43 = K42.a;
                    c4437gS2.R = c4705hS3;
                    c4437gS2.S = gs2;
                    c4437gS2.T = c4973iS5;
                    c4437gS2.U = string;
                    c4437gS2.V = string2;
                    c4437gS2.W = z3;
                    c4437gS2.a0 = 6;
                    enumC = K42.a.c(string2, string, "web_submit", 1500L, (24 & 16) != 0, c4437gS2);
                    xu2 = xu;
                    if (enumC == xu2) {
                        return xu2;
                    }
                    c4973iS6 = c4973iS5;
                    objN = enumC;
                    f42 = (F42) objN;
                } else {
                    xu2 = xu;
                    c4973iS6 = c4973iS5;
                    f42 = null;
                }
                if (f42 == F42.O) {
                    C2713a11.d.i(null);
                    c4437gS2.R = null;
                    c4437gS2.S = null;
                    c4437gS2.T = null;
                    c4437gS2.U = null;
                    c4437gS2.V = null;
                    c4437gS2.a0 = 7;
                    objN = c4705hS3.n(gs2, c4973iS6, "confirmed", c4437gS2);
                    if (objN == xu2) {
                        return xu2;
                    }
                    return objN;
                }
                if (f42 == F42.P) {
                    return AbstractC0094Ax.r(str3, str2, K42.q(K42.a, string2, string), true);
                }
                str7 = str2;
                str8 = str3;
                if (f42 == F42.Q) {
                    i3 = 1;
                } else {
                    i3 = 0;
                }
                if (i3 == 0) {
                    z6 = false;
                    K42.o(K42.a, string2, string, false, 12);
                } else {
                    z6 = false;
                }
                c2713a12 = C2713a11.a;
                context2 = c4705hS3.a;
                c4437gS2.R = gs2;
                c4437gS2.S = c4973iS6;
                c4437gS2.T = string;
                c4437gS2.U = null;
                c4437gS2.V = null;
                c4437gS2.W = z3;
                c4437gS2.X = i3;
                c4437gS2.a0 = 8;
                if (c2713a12.c(context2, c4437gS2) == xu2) {
                    return xu2;
                }
                str9 = string;
                c4973iS9 = c4973iS6;
                gs4 = gs2;
                C2544Yl2 c2544Yl3 = C2713a11.d;
                strA3 = c4973iS9.a();
                zO2 = AbstractC8011tn2.o(strA3);
                i4 = c4973iS9.a;
                if (zO2) {
                    strA3 = AbstractC6494o8.j("#", i4);
                }
                E01 e02 = new E01(strA3);
                c2544Yl3.getClass();
                c2544Yl3.j(null, e02);
                File file2 = AbstractC3806e6.a;
                String strB2 = gs4.b();
                if (i3 != 0) {
                    z6 = true;
                }
                StringBuilder sbK2 = AbstractC0094Ax.k("WEB submit #", i4, " host=", strB2, " STAGED confirmed_arg=");
                sbK2.append(z3);
                sbK2.append(" waiting=");
                sbK2.append(z6);
                AbstractC3806e6.c(sbK2.toString());
                if (i3 != 0) {
                    str10 = " (User ne abhi kuch bola nahi hai - pehle unki haan suno.)";
                } else if (z3) {
                    str10 = " (Page badal gaya ya ye pehli call thi - is preview pe nayi haan chahiye.)";
                } else {
                    str10 = str;
                }
                return AbstractC0094Ax.r(str8, str7, AbstractC1258Mc0.j("CONFIRM_REQUIRED - abhi kuch dabaya NAHI hai. Ye hoga:\n\n", str9, "\n\nYe user ko sunao (PROTECTED aur password ki value kabhi mat bolna) aur poochho \"daba dun?\". Saaf 'haan' ke baad wahi tool dobara call karo - same id ke saath aur confirmed=true.", str10), true);
            case 1:
                boolean z7 = c4437gS2.W;
                c4705hS2 = (C4705hS2) c4437gS2.R;
                Gg3.i(objN);
                objR = objN;
                z2 = z7;
                tr2 = (TR2) objR;
                if (tr2 instanceof RR2) {
                    return ((RR2) tr2).a;
                }
                C2713a11 c2713a14 = C2713a11.a;
                c4437gS2.R = c4705hS2;
                c4973iS2 = ((SR2) tr2).b;
                c4437gS2.S = c4973iS2;
                c4437gS2.W = z2;
                c4437gS2.a0 = 2;
                objI = c2713a14.i(c4437gS2);
                if (objI == xu4) {
                    return xu4;
                }
                z3 = z2;
                objN = objI;
                c4705hS3 = c4705hS2;
                c4973iS3 = c4973iS2;
                gs2 = (GS2) objN;
                if (gs2 == null) {
                    jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Page abhi padh nahi paayi. web_read karo.", false);
                    if (!AbstractC8011tn2.o("unverified")) {
                        jSONObjectR2.put("_reason", "unverified");
                    }
                    return jSONObjectR2;
                }
                i = c4973iS3.a;
                it = gs2.f.iterator();
                do {
                    if (it.hasNext()) {
                        next = it.next();
                    } else {
                        next = null;
                    }
                    c4973iS4 = (C4973iS2) next;
                    if (c4973iS4 == null) {
                        jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC3708dj.l(new StringBuilder("#"), c4973iS3.a, " ab page pe nahi hai. web_read karo."), false);
                        if (!AbstractC8011tn2.o("stale")) {
                            jSONObjectR.put("_reason", "stale");
                        }
                        return jSONObjectR;
                    }
                    c9571zd0A = AbstractC0015Ad0.a(c4973iS4, gs2);
                    if (c9571zd0A.a == 3) {
                        c4705hS3.getClass();
                        return i();
                    }
                    if (!c9571zd0A.a()) {
                        c2713a11 = C2713a11.a;
                        context = c4705hS3.a;
                        c4437gS2.R = c4705hS3;
                        c4437gS2.S = gs2;
                        c4437gS2.T = c4973iS4;
                        c4437gS2.a0 = 3;
                        if (c2713a11.c(context, c4437gS2) == xu4) {
                            return xu4;
                        }
                        c4705hS4 = c4705hS3;
                        c4973iS8 = c4973iS4;
                        gs3 = gs2;
                        c4437gS2.R = null;
                        c4437gS2.S = null;
                        c4437gS2.T = null;
                        c4437gS2.a0 = 4;
                        objN = c4705hS4.m(gs3, c4973iS8, c4437gS2);
                        if (objN == xu4) {
                            return xu4;
                        }
                        return objN;
                    }
                    if (!c9571zd0A.b) {
                        c4437gS2.R = null;
                        c4437gS2.S = null;
                        c4437gS2.a0 = 5;
                        objN = c4705hS3.n(gs2, c4973iS4, "cod", c4437gS2);
                        if (objN == xu4) {
                            return xu4;
                        }
                        return objN;
                    }
                    sb = new StringBuilder("Site: ");
                    sb.append(gs2.b());
                    sb.append("\nButton: \"");
                    strA = c4973iS4.a();
                    zO = AbstractC8011tn2.o(strA);
                    i2 = c4973iS4.a;
                    if (zO) {
                        strA = AbstractC6494o8.j("#", i2);
                    }
                    sb.append(C7191qj1.H(strA));
                    sb.append("\"\n");
                    arrayListA = gs2.a(c4973iS4);
                    arrayList = new ArrayList();
                    arrayList2 = new ArrayList();
                    while (r18.hasNext()) {
                        strA2 = c4973iS10.a();
                        str4 = str11;
                        if (AbstractC8011tn2.o(strA2)) {
                            strA2 = "#" + c4973iS10.a;
                        }
                        strH = C7191qj1.H(strA2);
                        iC = AbstractC0094Ax.C(c4973iS10.c());
                        String str17 = str13;
                        if (iC != 1) {
                            xu3 = xu4;
                            z4 = c4973iS10.o;
                            c4973iS7 = c4973iS4;
                            if (iC != 2) {
                                z5 = c4973iS10.m;
                                str6 = c4973iS10.l;
                                if (z5) {
                                    C9030xc0 c9030xc3 = C9030xc0.a;
                                    if (C9030xc0.b(c4973iS10, arrayListA) != null) {
                                        arrayList.add(strH + ": aapne bhara");
                                    } else if (C9030xc0.c(c4973iS10)) {
                                        arrayList.add(strH + ": bhara hua (chhupa)");
                                    } else {
                                        arrayList.add(strH + ": " + C7191qj1.H(AbstractC5868ln2.p0(80, str6)));
                                    }
                                } else {
                                    C9030xc0 c9030xc4 = C9030xc0.a;
                                    if (C9030xc0.b(c4973iS10, arrayListA) != null) {
                                        arrayList.add(strH + ": aapne bhara");
                                    } else if (C9030xc0.c(c4973iS10)) {
                                        arrayList.add(strH + ": bhara hua (chhupa)");
                                    } else {
                                        arrayList.add(strH + ": " + C7191qj1.H(AbstractC5868ln2.p0(80, str6)));
                                    }
                                }
                            } else if (c4973iS10.e()) {
                                str5 = (String) AbstractC6552oM.L(c4973iS10.x, c4973iS10.w);
                                if (str5 == null) {
                                    str5 = str4;
                                }
                                arrayList.add(strH + ": " + C7191qj1.H(AbstractC5868ln2.p0(80, str5)));
                            } else if (z4) {
                                arrayList2.add(strH);
                            }
                        } else {
                            xu3 = xu4;
                            c4973iS7 = c4973iS4;
                            if (AbstractC2894ag3.b(c4973iS10.n, Boolean.TRUE)) {
                                arrayList.add("[x] " + strH);
                            }
                        }
                        c4973iS4 = c4973iS7;
                        str11 = str4;
                        str12 = str12;
                        str13 = str17;
                        xu4 = xu3;
                    }
                    xu = xu4;
                    str = str11;
                    str2 = str12;
                    str3 = str13;
                    c4973iS5 = c4973iS4;
                    sb.append("Bhara hua:");
                    if (arrayList.isEmpty()) {
                        sb.append(" kuch nahi");
                    } else {
                        while (r0.hasNext()) {
                            sb.append("\n- ");
                            sb.append(str15);
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        sb.append("\nKhaali (zaroori): ");
                        sb.append(AbstractC6552oM.Q(arrayList2, ", ", null, null, null, 62));
                    }
                    string = sb.toString();
                    StringBuilder sbL3 = AbstractC1329Mu.l("web:", i2, gs2.b(), "#", "@");
                    sbL3.append(gs2.c);
                    string2 = sbL3.toString();
                    if (z3) {
                        K42 k44 = K42.a;
                        c4437gS2.R = c4705hS3;
                        c4437gS2.S = gs2;
                        c4437gS2.T = c4973iS5;
                        c4437gS2.U = string;
                        c4437gS2.V = string2;
                        c4437gS2.W = z3;
                        c4437gS2.a0 = 6;
                        enumC = K42.a.c(string2, string, "web_submit", 1500L, (24 & 16) != 0, c4437gS2);
                        xu2 = xu;
                        if (enumC == xu2) {
                            return xu2;
                        }
                        c4973iS6 = c4973iS5;
                        objN = enumC;
                        f42 = (F42) objN;
                    } else {
                        xu2 = xu;
                        c4973iS6 = c4973iS5;
                        f42 = null;
                    }
                    if (f42 == F42.O) {
                        C2713a11.d.i(null);
                        c4437gS2.R = null;
                        c4437gS2.S = null;
                        c4437gS2.T = null;
                        c4437gS2.U = null;
                        c4437gS2.V = null;
                        c4437gS2.a0 = 7;
                        objN = c4705hS3.n(gs2, c4973iS6, "confirmed", c4437gS2);
                        if (objN == xu2) {
                            return xu2;
                        }
                        return objN;
                    }
                    if (f42 == F42.P) {
                        return AbstractC0094Ax.r(str3, str2, K42.q(K42.a, string2, string), true);
                    }
                    str7 = str2;
                    str8 = str3;
                    if (f42 == F42.Q) {
                        i3 = 1;
                    } else {
                        i3 = 0;
                    }
                    if (i3 == 0) {
                        z6 = false;
                        K42.o(K42.a, string2, string, false, 12);
                    } else {
                        z6 = false;
                    }
                    c2713a12 = C2713a11.a;
                    context2 = c4705hS3.a;
                    c4437gS2.R = gs2;
                    c4437gS2.S = c4973iS6;
                    c4437gS2.T = string;
                    c4437gS2.U = null;
                    c4437gS2.V = null;
                    c4437gS2.W = z3;
                    c4437gS2.X = i3;
                    c4437gS2.a0 = 8;
                    if (c2713a12.c(context2, c4437gS2) == xu2) {
                        return xu2;
                    }
                    str9 = string;
                    c4973iS9 = c4973iS6;
                    gs4 = gs2;
                    C2544Yl2 c2544Yl4 = C2713a11.d;
                    strA3 = c4973iS9.a();
                    zO2 = AbstractC8011tn2.o(strA3);
                    i4 = c4973iS9.a;
                    if (zO2) {
                        strA3 = AbstractC6494o8.j("#", i4);
                    }
                    E01 e03 = new E01(strA3);
                    c2544Yl4.getClass();
                    c2544Yl4.j(null, e03);
                    File file3 = AbstractC3806e6.a;
                    String strB3 = gs4.b();
                    if (i3 != 0) {
                        z6 = true;
                    }
                    StringBuilder sbK3 = AbstractC0094Ax.k("WEB submit #", i4, " host=", strB3, " STAGED confirmed_arg=");
                    sbK3.append(z3);
                    sbK3.append(" waiting=");
                    sbK3.append(z6);
                    AbstractC3806e6.c(sbK3.toString());
                    if (i3 != 0) {
                        str10 = " (User ne abhi kuch bola nahi hai - pehle unki haan suno.)";
                    } else if (z3) {
                        str10 = " (Page badal gaya ya ye pehli call thi - is preview pe nayi haan chahiye.)";
                    } else {
                        str10 = str;
                    }
                    return AbstractC0094Ax.r(str8, str7, AbstractC1258Mc0.j("CONFIRM_REQUIRED - abhi kuch dabaya NAHI hai. Ye hoga:\n\n", str9, "\n\nYe user ko sunao (PROTECTED aur password ki value kabhi mat bolna) aur poochho \"daba dun?\". Saaf 'haan' ke baad wahi tool dobara call karo - same id ke saath aur confirmed=true.", str10), true);
                } while (((C4973iS2) next).a != i);
                c4973iS4 = (C4973iS2) next;
                if (c4973iS4 == null) {
                    jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC3708dj.l(new StringBuilder("#"), c4973iS3.a, " ab page pe nahi hai. web_read karo."), false);
                    if (!AbstractC8011tn2.o("stale")) {
                        jSONObjectR.put("_reason", "stale");
                    }
                    return jSONObjectR;
                }
                c9571zd0A = AbstractC0015Ad0.a(c4973iS4, gs2);
                if (c9571zd0A.a == 3) {
                    c4705hS3.getClass();
                    return i();
                }
                if (!c9571zd0A.a()) {
                    c2713a11 = C2713a11.a;
                    context = c4705hS3.a;
                    c4437gS2.R = c4705hS3;
                    c4437gS2.S = gs2;
                    c4437gS2.T = c4973iS4;
                    c4437gS2.a0 = 3;
                    if (c2713a11.c(context, c4437gS2) == xu4) {
                        return xu4;
                    }
                    c4705hS4 = c4705hS3;
                    c4973iS8 = c4973iS4;
                    gs3 = gs2;
                    c4437gS2.R = null;
                    c4437gS2.S = null;
                    c4437gS2.T = null;
                    c4437gS2.a0 = 4;
                    objN = c4705hS4.m(gs3, c4973iS8, c4437gS2);
                    if (objN == xu4) {
                        return xu4;
                    }
                    return objN;
                }
                if (!c9571zd0A.b) {
                    c4437gS2.R = null;
                    c4437gS2.S = null;
                    c4437gS2.a0 = 5;
                    objN = c4705hS3.n(gs2, c4973iS4, "cod", c4437gS2);
                    if (objN == xu4) {
                        return xu4;
                    }
                    return objN;
                }
                sb = new StringBuilder("Site: ");
                sb.append(gs2.b());
                sb.append("\nButton: \"");
                strA = c4973iS4.a();
                zO = AbstractC8011tn2.o(strA);
                i2 = c4973iS4.a;
                if (zO) {
                    strA = AbstractC6494o8.j("#", i2);
                }
                sb.append(C7191qj1.H(strA));
                sb.append("\"\n");
                arrayListA = gs2.a(c4973iS4);
                arrayList = new ArrayList();
                arrayList2 = new ArrayList();
                while (r18.hasNext()) {
                    strA2 = c4973iS10.a();
                    str4 = str11;
                    if (AbstractC8011tn2.o(strA2)) {
                        strA2 = "#" + c4973iS10.a;
                    }
                    strH = C7191qj1.H(strA2);
                    iC = AbstractC0094Ax.C(c4973iS10.c());
                    String str18 = str13;
                    if (iC != 1) {
                        xu3 = xu4;
                        z4 = c4973iS10.o;
                        c4973iS7 = c4973iS4;
                        if (iC != 2) {
                            z5 = c4973iS10.m;
                            str6 = c4973iS10.l;
                            if (z5) {
                                C9030xc0 c9030xc5 = C9030xc0.a;
                                if (C9030xc0.b(c4973iS10, arrayListA) != null) {
                                    arrayList.add(strH + ": aapne bhara");
                                } else if (C9030xc0.c(c4973iS10)) {
                                    arrayList.add(strH + ": bhara hua (chhupa)");
                                } else {
                                    arrayList.add(strH + ": " + C7191qj1.H(AbstractC5868ln2.p0(80, str6)));
                                }
                            } else {
                                C9030xc0 c9030xc6 = C9030xc0.a;
                                if (C9030xc0.b(c4973iS10, arrayListA) != null) {
                                    arrayList.add(strH + ": aapne bhara");
                                } else if (C9030xc0.c(c4973iS10)) {
                                    arrayList.add(strH + ": bhara hua (chhupa)");
                                } else {
                                    arrayList.add(strH + ": " + C7191qj1.H(AbstractC5868ln2.p0(80, str6)));
                                }
                            }
                        } else if (c4973iS10.e()) {
                            str5 = (String) AbstractC6552oM.L(c4973iS10.x, c4973iS10.w);
                            if (str5 == null) {
                                str5 = str4;
                            }
                            arrayList.add(strH + ": " + C7191qj1.H(AbstractC5868ln2.p0(80, str5)));
                        } else if (z4) {
                            arrayList2.add(strH);
                        }
                    } else {
                        xu3 = xu4;
                        c4973iS7 = c4973iS4;
                        if (AbstractC2894ag3.b(c4973iS10.n, Boolean.TRUE)) {
                            arrayList.add("[x] " + strH);
                        }
                    }
                    c4973iS4 = c4973iS7;
                    str11 = str4;
                    str12 = str12;
                    str13 = str18;
                    xu4 = xu3;
                }
                xu = xu4;
                str = str11;
                str2 = str12;
                str3 = str13;
                c4973iS5 = c4973iS4;
                sb.append("Bhara hua:");
                if (arrayList.isEmpty()) {
                    sb.append(" kuch nahi");
                } else {
                    while (r0.hasNext()) {
                        sb.append("\n- ");
                        sb.append(str15);
                    }
                }
                if (!arrayList2.isEmpty()) {
                    sb.append("\nKhaali (zaroori): ");
                    sb.append(AbstractC6552oM.Q(arrayList2, ", ", null, null, null, 62));
                }
                string = sb.toString();
                StringBuilder sbL4 = AbstractC1329Mu.l("web:", i2, gs2.b(), "#", "@");
                sbL4.append(gs2.c);
                string2 = sbL4.toString();
                if (z3) {
                    K42 k45 = K42.a;
                    c4437gS2.R = c4705hS3;
                    c4437gS2.S = gs2;
                    c4437gS2.T = c4973iS5;
                    c4437gS2.U = string;
                    c4437gS2.V = string2;
                    c4437gS2.W = z3;
                    c4437gS2.a0 = 6;
                    enumC = K42.a.c(string2, string, "web_submit", 1500L, (24 & 16) != 0, c4437gS2);
                    xu2 = xu;
                    if (enumC == xu2) {
                        return xu2;
                    }
                    c4973iS6 = c4973iS5;
                    objN = enumC;
                    f42 = (F42) objN;
                } else {
                    xu2 = xu;
                    c4973iS6 = c4973iS5;
                    f42 = null;
                }
                if (f42 == F42.O) {
                    C2713a11.d.i(null);
                    c4437gS2.R = null;
                    c4437gS2.S = null;
                    c4437gS2.T = null;
                    c4437gS2.U = null;
                    c4437gS2.V = null;
                    c4437gS2.a0 = 7;
                    objN = c4705hS3.n(gs2, c4973iS6, "confirmed", c4437gS2);
                    if (objN == xu2) {
                        return xu2;
                    }
                    return objN;
                }
                if (f42 == F42.P) {
                    return AbstractC0094Ax.r(str3, str2, K42.q(K42.a, string2, string), true);
                }
                str7 = str2;
                str8 = str3;
                if (f42 == F42.Q) {
                    i3 = 1;
                } else {
                    i3 = 0;
                }
                if (i3 == 0) {
                    z6 = false;
                    K42.o(K42.a, string2, string, false, 12);
                } else {
                    z6 = false;
                }
                c2713a12 = C2713a11.a;
                context2 = c4705hS3.a;
                c4437gS2.R = gs2;
                c4437gS2.S = c4973iS6;
                c4437gS2.T = string;
                c4437gS2.U = null;
                c4437gS2.V = null;
                c4437gS2.W = z3;
                c4437gS2.X = i3;
                c4437gS2.a0 = 8;
                if (c2713a12.c(context2, c4437gS2) == xu2) {
                    return xu2;
                }
                str9 = string;
                c4973iS9 = c4973iS6;
                gs4 = gs2;
                C2544Yl2 c2544Yl5 = C2713a11.d;
                strA3 = c4973iS9.a();
                zO2 = AbstractC8011tn2.o(strA3);
                i4 = c4973iS9.a;
                if (zO2) {
                    strA3 = AbstractC6494o8.j("#", i4);
                }
                E01 e04 = new E01(strA3);
                c2544Yl5.getClass();
                c2544Yl5.j(null, e04);
                File file4 = AbstractC3806e6.a;
                String strB4 = gs4.b();
                if (i3 != 0) {
                    z6 = true;
                }
                StringBuilder sbK4 = AbstractC0094Ax.k("WEB submit #", i4, " host=", strB4, " STAGED confirmed_arg=");
                sbK4.append(z3);
                sbK4.append(" waiting=");
                sbK4.append(z6);
                AbstractC3806e6.c(sbK4.toString());
                if (i3 != 0) {
                    str10 = " (User ne abhi kuch bola nahi hai - pehle unki haan suno.)";
                } else if (z3) {
                    str10 = " (Page badal gaya ya ye pehli call thi - is preview pe nayi haan chahiye.)";
                } else {
                    str10 = str;
                }
                return AbstractC0094Ax.r(str8, str7, AbstractC1258Mc0.j("CONFIRM_REQUIRED - abhi kuch dabaya NAHI hai. Ye hoga:\n\n", str9, "\n\nYe user ko sunao (PROTECTED aur password ki value kabhi mat bolna) aur poochho \"daba dun?\". Saaf 'haan' ke baad wahi tool dobara call karo - same id ke saath aur confirmed=true.", str10), true);
            case 2:
                z3 = c4437gS2.W;
                c4973iS3 = (C4973iS2) c4437gS2.S;
                c4705hS3 = (C4705hS2) c4437gS2.R;
                Gg3.i(objN);
                gs2 = (GS2) objN;
                if (gs2 == null) {
                    jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Page abhi padh nahi paayi. web_read karo.", false);
                    if (!AbstractC8011tn2.o("unverified")) {
                        jSONObjectR2.put("_reason", "unverified");
                    }
                    return jSONObjectR2;
                }
                i = c4973iS3.a;
                it = gs2.f.iterator();
                do {
                    if (it.hasNext()) {
                        next = it.next();
                    } else {
                        next = null;
                    }
                    c4973iS4 = (C4973iS2) next;
                    if (c4973iS4 == null) {
                        jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC3708dj.l(new StringBuilder("#"), c4973iS3.a, " ab page pe nahi hai. web_read karo."), false);
                        if (!AbstractC8011tn2.o("stale")) {
                            jSONObjectR.put("_reason", "stale");
                        }
                        return jSONObjectR;
                    }
                    c9571zd0A = AbstractC0015Ad0.a(c4973iS4, gs2);
                    if (c9571zd0A.a == 3) {
                        c4705hS3.getClass();
                        return i();
                    }
                    if (!c9571zd0A.a()) {
                        c2713a11 = C2713a11.a;
                        context = c4705hS3.a;
                        c4437gS2.R = c4705hS3;
                        c4437gS2.S = gs2;
                        c4437gS2.T = c4973iS4;
                        c4437gS2.a0 = 3;
                        if (c2713a11.c(context, c4437gS2) == xu4) {
                            return xu4;
                        }
                        c4705hS4 = c4705hS3;
                        c4973iS8 = c4973iS4;
                        gs3 = gs2;
                        c4437gS2.R = null;
                        c4437gS2.S = null;
                        c4437gS2.T = null;
                        c4437gS2.a0 = 4;
                        objN = c4705hS4.m(gs3, c4973iS8, c4437gS2);
                        if (objN == xu4) {
                            return xu4;
                        }
                        return objN;
                    }
                    if (!c9571zd0A.b) {
                        c4437gS2.R = null;
                        c4437gS2.S = null;
                        c4437gS2.a0 = 5;
                        objN = c4705hS3.n(gs2, c4973iS4, "cod", c4437gS2);
                        if (objN == xu4) {
                            return xu4;
                        }
                        return objN;
                    }
                    sb = new StringBuilder("Site: ");
                    sb.append(gs2.b());
                    sb.append("\nButton: \"");
                    strA = c4973iS4.a();
                    zO = AbstractC8011tn2.o(strA);
                    i2 = c4973iS4.a;
                    if (zO) {
                        strA = AbstractC6494o8.j("#", i2);
                    }
                    sb.append(C7191qj1.H(strA));
                    sb.append("\"\n");
                    arrayListA = gs2.a(c4973iS4);
                    arrayList = new ArrayList();
                    arrayList2 = new ArrayList();
                    while (r18.hasNext()) {
                        strA2 = c4973iS10.a();
                        str4 = str11;
                        if (AbstractC8011tn2.o(strA2)) {
                            strA2 = "#" + c4973iS10.a;
                        }
                        strH = C7191qj1.H(strA2);
                        iC = AbstractC0094Ax.C(c4973iS10.c());
                        String str19 = str13;
                        if (iC != 1) {
                            xu3 = xu4;
                            z4 = c4973iS10.o;
                            c4973iS7 = c4973iS4;
                            if (iC != 2) {
                                z5 = c4973iS10.m;
                                str6 = c4973iS10.l;
                                if (z5) {
                                    C9030xc0 c9030xc7 = C9030xc0.a;
                                    if (C9030xc0.b(c4973iS10, arrayListA) != null) {
                                        arrayList.add(strH + ": aapne bhara");
                                    } else if (C9030xc0.c(c4973iS10)) {
                                        arrayList.add(strH + ": bhara hua (chhupa)");
                                    } else {
                                        arrayList.add(strH + ": " + C7191qj1.H(AbstractC5868ln2.p0(80, str6)));
                                    }
                                } else {
                                    C9030xc0 c9030xc8 = C9030xc0.a;
                                    if (C9030xc0.b(c4973iS10, arrayListA) != null) {
                                        arrayList.add(strH + ": aapne bhara");
                                    } else if (C9030xc0.c(c4973iS10)) {
                                        arrayList.add(strH + ": bhara hua (chhupa)");
                                    } else {
                                        arrayList.add(strH + ": " + C7191qj1.H(AbstractC5868ln2.p0(80, str6)));
                                    }
                                }
                            } else if (c4973iS10.e()) {
                                str5 = (String) AbstractC6552oM.L(c4973iS10.x, c4973iS10.w);
                                if (str5 == null) {
                                    str5 = str4;
                                }
                                arrayList.add(strH + ": " + C7191qj1.H(AbstractC5868ln2.p0(80, str5)));
                            } else if (z4) {
                                arrayList2.add(strH);
                            }
                        } else {
                            xu3 = xu4;
                            c4973iS7 = c4973iS4;
                            if (AbstractC2894ag3.b(c4973iS10.n, Boolean.TRUE)) {
                                arrayList.add("[x] " + strH);
                            }
                        }
                        c4973iS4 = c4973iS7;
                        str11 = str4;
                        str12 = str12;
                        str13 = str19;
                        xu4 = xu3;
                    }
                    xu = xu4;
                    str = str11;
                    str2 = str12;
                    str3 = str13;
                    c4973iS5 = c4973iS4;
                    sb.append("Bhara hua:");
                    if (arrayList.isEmpty()) {
                        sb.append(" kuch nahi");
                    } else {
                        while (r0.hasNext()) {
                            sb.append("\n- ");
                            sb.append(str15);
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        sb.append("\nKhaali (zaroori): ");
                        sb.append(AbstractC6552oM.Q(arrayList2, ", ", null, null, null, 62));
                    }
                    string = sb.toString();
                    StringBuilder sbL5 = AbstractC1329Mu.l("web:", i2, gs2.b(), "#", "@");
                    sbL5.append(gs2.c);
                    string2 = sbL5.toString();
                    if (z3) {
                        K42 k46 = K42.a;
                        c4437gS2.R = c4705hS3;
                        c4437gS2.S = gs2;
                        c4437gS2.T = c4973iS5;
                        c4437gS2.U = string;
                        c4437gS2.V = string2;
                        c4437gS2.W = z3;
                        c4437gS2.a0 = 6;
                        enumC = K42.a.c(string2, string, "web_submit", 1500L, (24 & 16) != 0, c4437gS2);
                        xu2 = xu;
                        if (enumC == xu2) {
                            return xu2;
                        }
                        c4973iS6 = c4973iS5;
                        objN = enumC;
                        f42 = (F42) objN;
                    } else {
                        xu2 = xu;
                        c4973iS6 = c4973iS5;
                        f42 = null;
                    }
                    if (f42 == F42.O) {
                        C2713a11.d.i(null);
                        c4437gS2.R = null;
                        c4437gS2.S = null;
                        c4437gS2.T = null;
                        c4437gS2.U = null;
                        c4437gS2.V = null;
                        c4437gS2.a0 = 7;
                        objN = c4705hS3.n(gs2, c4973iS6, "confirmed", c4437gS2);
                        if (objN == xu2) {
                            return xu2;
                        }
                        return objN;
                    }
                    if (f42 == F42.P) {
                        return AbstractC0094Ax.r(str3, str2, K42.q(K42.a, string2, string), true);
                    }
                    str7 = str2;
                    str8 = str3;
                    if (f42 == F42.Q) {
                        i3 = 1;
                    } else {
                        i3 = 0;
                    }
                    if (i3 == 0) {
                        z6 = false;
                        K42.o(K42.a, string2, string, false, 12);
                    } else {
                        z6 = false;
                    }
                    c2713a12 = C2713a11.a;
                    context2 = c4705hS3.a;
                    c4437gS2.R = gs2;
                    c4437gS2.S = c4973iS6;
                    c4437gS2.T = string;
                    c4437gS2.U = null;
                    c4437gS2.V = null;
                    c4437gS2.W = z3;
                    c4437gS2.X = i3;
                    c4437gS2.a0 = 8;
                    if (c2713a12.c(context2, c4437gS2) == xu2) {
                        return xu2;
                    }
                    str9 = string;
                    c4973iS9 = c4973iS6;
                    gs4 = gs2;
                    C2544Yl2 c2544Yl6 = C2713a11.d;
                    strA3 = c4973iS9.a();
                    zO2 = AbstractC8011tn2.o(strA3);
                    i4 = c4973iS9.a;
                    if (zO2) {
                        strA3 = AbstractC6494o8.j("#", i4);
                    }
                    E01 e05 = new E01(strA3);
                    c2544Yl6.getClass();
                    c2544Yl6.j(null, e05);
                    File file5 = AbstractC3806e6.a;
                    String strB5 = gs4.b();
                    if (i3 != 0) {
                        z6 = true;
                    }
                    StringBuilder sbK5 = AbstractC0094Ax.k("WEB submit #", i4, " host=", strB5, " STAGED confirmed_arg=");
                    sbK5.append(z3);
                    sbK5.append(" waiting=");
                    sbK5.append(z6);
                    AbstractC3806e6.c(sbK5.toString());
                    if (i3 != 0) {
                        str10 = " (User ne abhi kuch bola nahi hai - pehle unki haan suno.)";
                    } else if (z3) {
                        str10 = " (Page badal gaya ya ye pehli call thi - is preview pe nayi haan chahiye.)";
                    } else {
                        str10 = str;
                    }
                    return AbstractC0094Ax.r(str8, str7, AbstractC1258Mc0.j("CONFIRM_REQUIRED - abhi kuch dabaya NAHI hai. Ye hoga:\n\n", str9, "\n\nYe user ko sunao (PROTECTED aur password ki value kabhi mat bolna) aur poochho \"daba dun?\". Saaf 'haan' ke baad wahi tool dobara call karo - same id ke saath aur confirmed=true.", str10), true);
                } while (((C4973iS2) next).a != i);
                c4973iS4 = (C4973iS2) next;
                if (c4973iS4 == null) {
                    jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC3708dj.l(new StringBuilder("#"), c4973iS3.a, " ab page pe nahi hai. web_read karo."), false);
                    if (!AbstractC8011tn2.o("stale")) {
                        jSONObjectR.put("_reason", "stale");
                    }
                    return jSONObjectR;
                }
                c9571zd0A = AbstractC0015Ad0.a(c4973iS4, gs2);
                if (c9571zd0A.a == 3) {
                    c4705hS3.getClass();
                    return i();
                }
                if (!c9571zd0A.a()) {
                    c2713a11 = C2713a11.a;
                    context = c4705hS3.a;
                    c4437gS2.R = c4705hS3;
                    c4437gS2.S = gs2;
                    c4437gS2.T = c4973iS4;
                    c4437gS2.a0 = 3;
                    if (c2713a11.c(context, c4437gS2) == xu4) {
                        return xu4;
                    }
                    c4705hS4 = c4705hS3;
                    c4973iS8 = c4973iS4;
                    gs3 = gs2;
                    c4437gS2.R = null;
                    c4437gS2.S = null;
                    c4437gS2.T = null;
                    c4437gS2.a0 = 4;
                    objN = c4705hS4.m(gs3, c4973iS8, c4437gS2);
                    if (objN == xu4) {
                        return xu4;
                    }
                    return objN;
                }
                if (!c9571zd0A.b) {
                    c4437gS2.R = null;
                    c4437gS2.S = null;
                    c4437gS2.a0 = 5;
                    objN = c4705hS3.n(gs2, c4973iS4, "cod", c4437gS2);
                    if (objN == xu4) {
                        return xu4;
                    }
                    return objN;
                }
                sb = new StringBuilder("Site: ");
                sb.append(gs2.b());
                sb.append("\nButton: \"");
                strA = c4973iS4.a();
                zO = AbstractC8011tn2.o(strA);
                i2 = c4973iS4.a;
                if (zO) {
                    strA = AbstractC6494o8.j("#", i2);
                }
                sb.append(C7191qj1.H(strA));
                sb.append("\"\n");
                arrayListA = gs2.a(c4973iS4);
                arrayList = new ArrayList();
                arrayList2 = new ArrayList();
                while (r18.hasNext()) {
                    strA2 = c4973iS10.a();
                    str4 = str11;
                    if (AbstractC8011tn2.o(strA2)) {
                        strA2 = "#" + c4973iS10.a;
                    }
                    strH = C7191qj1.H(strA2);
                    iC = AbstractC0094Ax.C(c4973iS10.c());
                    String str110 = str13;
                    if (iC != 1) {
                        xu3 = xu4;
                        z4 = c4973iS10.o;
                        c4973iS7 = c4973iS4;
                        if (iC != 2) {
                            z5 = c4973iS10.m;
                            str6 = c4973iS10.l;
                            if (z5) {
                                C9030xc0 c9030xc9 = C9030xc0.a;
                                if (C9030xc0.b(c4973iS10, arrayListA) != null) {
                                    arrayList.add(strH + ": aapne bhara");
                                } else if (C9030xc0.c(c4973iS10)) {
                                    arrayList.add(strH + ": bhara hua (chhupa)");
                                } else {
                                    arrayList.add(strH + ": " + C7191qj1.H(AbstractC5868ln2.p0(80, str6)));
                                }
                            } else {
                                C9030xc0 c9030xc10 = C9030xc0.a;
                                if (C9030xc0.b(c4973iS10, arrayListA) != null) {
                                    arrayList.add(strH + ": aapne bhara");
                                } else if (C9030xc0.c(c4973iS10)) {
                                    arrayList.add(strH + ": bhara hua (chhupa)");
                                } else {
                                    arrayList.add(strH + ": " + C7191qj1.H(AbstractC5868ln2.p0(80, str6)));
                                }
                            }
                        } else if (c4973iS10.e()) {
                            str5 = (String) AbstractC6552oM.L(c4973iS10.x, c4973iS10.w);
                            if (str5 == null) {
                                str5 = str4;
                            }
                            arrayList.add(strH + ": " + C7191qj1.H(AbstractC5868ln2.p0(80, str5)));
                        } else if (z4) {
                            arrayList2.add(strH);
                        }
                    } else {
                        xu3 = xu4;
                        c4973iS7 = c4973iS4;
                        if (AbstractC2894ag3.b(c4973iS10.n, Boolean.TRUE)) {
                            arrayList.add("[x] " + strH);
                        }
                    }
                    c4973iS4 = c4973iS7;
                    str11 = str4;
                    str12 = str12;
                    str13 = str110;
                    xu4 = xu3;
                }
                xu = xu4;
                str = str11;
                str2 = str12;
                str3 = str13;
                c4973iS5 = c4973iS4;
                sb.append("Bhara hua:");
                if (arrayList.isEmpty()) {
                    sb.append(" kuch nahi");
                } else {
                    while (r0.hasNext()) {
                        sb.append("\n- ");
                        sb.append(str15);
                    }
                }
                if (!arrayList2.isEmpty()) {
                    sb.append("\nKhaali (zaroori): ");
                    sb.append(AbstractC6552oM.Q(arrayList2, ", ", null, null, null, 62));
                }
                string = sb.toString();
                StringBuilder sbL6 = AbstractC1329Mu.l("web:", i2, gs2.b(), "#", "@");
                sbL6.append(gs2.c);
                string2 = sbL6.toString();
                if (z3) {
                    K42 k47 = K42.a;
                    c4437gS2.R = c4705hS3;
                    c4437gS2.S = gs2;
                    c4437gS2.T = c4973iS5;
                    c4437gS2.U = string;
                    c4437gS2.V = string2;
                    c4437gS2.W = z3;
                    c4437gS2.a0 = 6;
                    enumC = K42.a.c(string2, string, "web_submit", 1500L, (24 & 16) != 0, c4437gS2);
                    xu2 = xu;
                    if (enumC == xu2) {
                        return xu2;
                    }
                    c4973iS6 = c4973iS5;
                    objN = enumC;
                    f42 = (F42) objN;
                } else {
                    xu2 = xu;
                    c4973iS6 = c4973iS5;
                    f42 = null;
                }
                if (f42 == F42.O) {
                    C2713a11.d.i(null);
                    c4437gS2.R = null;
                    c4437gS2.S = null;
                    c4437gS2.T = null;
                    c4437gS2.U = null;
                    c4437gS2.V = null;
                    c4437gS2.a0 = 7;
                    objN = c4705hS3.n(gs2, c4973iS6, "confirmed", c4437gS2);
                    if (objN == xu2) {
                        return xu2;
                    }
                    return objN;
                }
                if (f42 == F42.P) {
                    return AbstractC0094Ax.r(str3, str2, K42.q(K42.a, string2, string), true);
                }
                str7 = str2;
                str8 = str3;
                if (f42 == F42.Q) {
                    i3 = 1;
                } else {
                    i3 = 0;
                }
                if (i3 == 0) {
                    z6 = false;
                    K42.o(K42.a, string2, string, false, 12);
                } else {
                    z6 = false;
                }
                c2713a12 = C2713a11.a;
                context2 = c4705hS3.a;
                c4437gS2.R = gs2;
                c4437gS2.S = c4973iS6;
                c4437gS2.T = string;
                c4437gS2.U = null;
                c4437gS2.V = null;
                c4437gS2.W = z3;
                c4437gS2.X = i3;
                c4437gS2.a0 = 8;
                if (c2713a12.c(context2, c4437gS2) == xu2) {
                    return xu2;
                }
                str9 = string;
                c4973iS9 = c4973iS6;
                gs4 = gs2;
                C2544Yl2 c2544Yl7 = C2713a11.d;
                strA3 = c4973iS9.a();
                zO2 = AbstractC8011tn2.o(strA3);
                i4 = c4973iS9.a;
                if (zO2) {
                    strA3 = AbstractC6494o8.j("#", i4);
                }
                E01 e06 = new E01(strA3);
                c2544Yl7.getClass();
                c2544Yl7.j(null, e06);
                File file6 = AbstractC3806e6.a;
                String strB6 = gs4.b();
                if (i3 != 0) {
                    z6 = true;
                }
                StringBuilder sbK6 = AbstractC0094Ax.k("WEB submit #", i4, " host=", strB6, " STAGED confirmed_arg=");
                sbK6.append(z3);
                sbK6.append(" waiting=");
                sbK6.append(z6);
                AbstractC3806e6.c(sbK6.toString());
                if (i3 != 0) {
                    str10 = " (User ne abhi kuch bola nahi hai - pehle unki haan suno.)";
                } else if (z3) {
                    str10 = " (Page badal gaya ya ye pehli call thi - is preview pe nayi haan chahiye.)";
                } else {
                    str10 = str;
                }
                return AbstractC0094Ax.r(str8, str7, AbstractC1258Mc0.j("CONFIRM_REQUIRED - abhi kuch dabaya NAHI hai. Ye hoga:\n\n", str9, "\n\nYe user ko sunao (PROTECTED aur password ki value kabhi mat bolna) aur poochho \"daba dun?\". Saaf 'haan' ke baad wahi tool dobara call karo - same id ke saath aur confirmed=true.", str10), true);
            case 3:
                c4973iS8 = (C4973iS2) c4437gS2.T;
                gs3 = (GS2) c4437gS2.S;
                c4705hS4 = (C4705hS2) c4437gS2.R;
                Gg3.i(objN);
                c4437gS2.R = null;
                c4437gS2.S = null;
                c4437gS2.T = null;
                c4437gS2.a0 = 4;
                objN = c4705hS4.m(gs3, c4973iS8, c4437gS2);
                if (objN == xu4) {
                    return xu4;
                }
                return objN;
            case 4:
                Gg3.i(objN);
                return objN;
            case 5:
                Gg3.i(objN);
                return objN;
            case 6:
                z3 = c4437gS2.W;
                string2 = c4437gS2.V;
                String str20 = c4437gS2.U;
                c4973iS6 = (C4973iS2) c4437gS2.T;
                gs2 = (GS2) c4437gS2.S;
                C4705hS2 c4705hS5 = (C4705hS2) c4437gS2.R;
                Gg3.i(objN);
                str = "";
                str2 = "message";
                str3 = "success";
                string = str20;
                c4705hS3 = c4705hS5;
                xu2 = xu4;
                f42 = (F42) objN;
                if (f42 == F42.O) {
                    C2713a11.d.i(null);
                    c4437gS2.R = null;
                    c4437gS2.S = null;
                    c4437gS2.T = null;
                    c4437gS2.U = null;
                    c4437gS2.V = null;
                    c4437gS2.a0 = 7;
                    objN = c4705hS3.n(gs2, c4973iS6, "confirmed", c4437gS2);
                    if (objN == xu2) {
                        return xu2;
                    }
                    return objN;
                }
                if (f42 == F42.P) {
                    return AbstractC0094Ax.r(str3, str2, K42.q(K42.a, string2, string), true);
                }
                str7 = str2;
                str8 = str3;
                if (f42 == F42.Q) {
                    i3 = 1;
                } else {
                    i3 = 0;
                }
                if (i3 == 0) {
                    z6 = false;
                    K42.o(K42.a, string2, string, false, 12);
                } else {
                    z6 = false;
                }
                c2713a12 = C2713a11.a;
                context2 = c4705hS3.a;
                c4437gS2.R = gs2;
                c4437gS2.S = c4973iS6;
                c4437gS2.T = string;
                c4437gS2.U = null;
                c4437gS2.V = null;
                c4437gS2.W = z3;
                c4437gS2.X = i3;
                c4437gS2.a0 = 8;
                if (c2713a12.c(context2, c4437gS2) == xu2) {
                    return xu2;
                }
                str9 = string;
                c4973iS9 = c4973iS6;
                gs4 = gs2;
                C2544Yl2 c2544Yl8 = C2713a11.d;
                strA3 = c4973iS9.a();
                zO2 = AbstractC8011tn2.o(strA3);
                i4 = c4973iS9.a;
                if (zO2) {
                    strA3 = AbstractC6494o8.j("#", i4);
                }
                E01 e07 = new E01(strA3);
                c2544Yl8.getClass();
                c2544Yl8.j(null, e07);
                File file7 = AbstractC3806e6.a;
                String strB7 = gs4.b();
                if (i3 != 0) {
                    z6 = true;
                }
                StringBuilder sbK7 = AbstractC0094Ax.k("WEB submit #", i4, " host=", strB7, " STAGED confirmed_arg=");
                sbK7.append(z3);
                sbK7.append(" waiting=");
                sbK7.append(z6);
                AbstractC3806e6.c(sbK7.toString());
                if (i3 != 0) {
                    str10 = " (User ne abhi kuch bola nahi hai - pehle unki haan suno.)";
                } else if (z3) {
                    str10 = " (Page badal gaya ya ye pehli call thi - is preview pe nayi haan chahiye.)";
                } else {
                    str10 = str;
                }
                return AbstractC0094Ax.r(str8, str7, AbstractC1258Mc0.j("CONFIRM_REQUIRED - abhi kuch dabaya NAHI hai. Ye hoga:\n\n", str9, "\n\nYe user ko sunao (PROTECTED aur password ki value kabhi mat bolna) aur poochho \"daba dun?\". Saaf 'haan' ke baad wahi tool dobara call karo - same id ke saath aur confirmed=true.", str10), true);
            case 7:
                Gg3.i(objN);
                return objN;
            case 8:
                int i6 = c4437gS2.X;
                z3 = c4437gS2.W;
                str9 = (String) c4437gS2.T;
                c4973iS9 = (C4973iS2) c4437gS2.S;
                gs4 = (GS2) c4437gS2.R;
                Gg3.i(objN);
                i3 = i6;
                str = "";
                str7 = "message";
                z6 = false;
                str8 = "success";
                C2544Yl2 c2544Yl9 = C2713a11.d;
                strA3 = c4973iS9.a();
                zO2 = AbstractC8011tn2.o(strA3);
                i4 = c4973iS9.a;
                if (zO2) {
                    strA3 = AbstractC6494o8.j("#", i4);
                }
                E01 e08 = new E01(strA3);
                c2544Yl9.getClass();
                c2544Yl9.j(null, e08);
                File file8 = AbstractC3806e6.a;
                String strB8 = gs4.b();
                if (i3 != 0) {
                    z6 = true;
                }
                StringBuilder sbK8 = AbstractC0094Ax.k("WEB submit #", i4, " host=", strB8, " STAGED confirmed_arg=");
                sbK8.append(z3);
                sbK8.append(" waiting=");
                sbK8.append(z6);
                AbstractC3806e6.c(sbK8.toString());
                if (i3 != 0) {
                    str10 = " (User ne abhi kuch bola nahi hai - pehle unki haan suno.)";
                } else if (z3) {
                    str10 = " (Page badal gaya ya ye pehli call thi - is preview pe nayi haan chahiye.)";
                } else {
                    str10 = str;
                }
                return AbstractC0094Ax.r(str8, str7, AbstractC1258Mc0.j("CONFIRM_REQUIRED - abhi kuch dabaya NAHI hai. Ye hoga:\n\n", str9, "\n\nYe user ko sunao (PROTECTED aur password ki value kabhi mat bolna) aur poochho \"daba dun?\". Saaf 'haan' ke baad wahi tool dobara call karo - same id ke saath aur confirmed=true.", str10), true);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
