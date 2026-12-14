package defpackage;

import android.content.Context;
import android.net.Uri;
import com.getmaya.android.automation.MayaAccessibilityService;
import com.getmaya.android.automation.MayaNotificationListener;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: sU2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7658sU2 implements InterfaceC3035bC2 {
    public static final C3520d20 o = new C3520d20();
    public static final C3639dU p = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.b));
    public static final C1704Qj2 q = new C1704Qj2(3);
    public static final C1704Qj2 r = new C1704Qj2(3);
    public final Context a;
    public final ET2 b;
    public final ET2 c;
    public final QT2 d;
    public final QT2 e;
    public final C9304yd1 f;
    public final LS1 g;
    public final C9261yT1 h;
    public final ZS1 i;
    public final CQ1 j;
    public final HashMap k;
    public final List l;
    public final ZS1 m;
    public final String n;

    public C7658sU2(Context context, C2240Vn2 c2240Vn2) {
        this.a = context;
        ET2 et2 = new ET2(context);
        this.b = et2;
        ET2 et3 = new ET2(context);
        et3.b = true;
        this.c = et3;
        this.d = new QT2(context, et2);
        this.e = new QT2(context, et3);
        this.f = new C9304yd1(context);
        this.g = new LS1(c2240Vn2);
        this.h = C9261yT1.f.o(context);
        this.i = new ZS1(0);
        this.j = new CQ1(2);
        this.k = new HashMap();
        this.l = AbstractC6820pM.i("whatsapp_send_message", "whatsapp_write_message", "whatsapp_read_messages", "whatsapp_call", "whatsapp_send_file", "send_screenshot", "whatsapp_delete_message");
        this.m = new ZS1(2);
        this.n = "Delete abhi-abhi ho chuka hai (user ki 'haan' pe) - dobara kuch delete NAHI kiya, aur dobara mat poochho.";
    }

    /* JADX WARN: Code duplicated, block: B:103:0x02da  */
    /* JADX WARN: Code duplicated, block: B:106:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:108:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:111:0x030e  */
    /* JADX WARN: Code duplicated, block: B:114:0x0317  */
    /* JADX WARN: Code duplicated, block: B:116:0x0326  */
    /* JADX WARN: Code duplicated, block: B:125:0x032c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:135:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x012a  */
    /* JADX WARN: Code duplicated, block: B:30:0x012d  */
    /* JADX WARN: Code duplicated, block: B:33:0x014c  */
    /* JADX WARN: Code duplicated, block: B:36:0x015f  */
    /* JADX WARN: Code duplicated, block: B:37:0x016c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0170  */
    /* JADX WARN: Code duplicated, block: B:41:0x017f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0182  */
    /* JADX WARN: Code duplicated, block: B:45:0x0185  */
    /* JADX WARN: Code duplicated, block: B:46:0x0188  */
    /* JADX WARN: Code duplicated, block: B:47:0x018b  */
    /* JADX WARN: Code duplicated, block: B:48:0x018e  */
    /* JADX WARN: Code duplicated, block: B:51:0x019a  */
    /* JADX WARN: Code duplicated, block: B:53:0x019d  */
    /* JADX WARN: Code duplicated, block: B:55:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:57:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:61:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:62:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:64:0x01be  */
    /* JADX WARN: Code duplicated, block: B:68:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:71:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:74:0x0212  */
    /* JADX WARN: Code duplicated, block: B:75:0x021b  */
    /* JADX WARN: Code duplicated, block: B:78:0x0224  */
    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    /* JADX WARN: Code duplicated, block: B:81:0x022b  */
    /* JADX WARN: Code duplicated, block: B:82:0x022e  */
    /* JADX WARN: Code duplicated, block: B:85:0x0249  */
    /* JADX WARN: Code duplicated, block: B:88:0x027c  */
    /* JADX WARN: Code duplicated, block: B:91:0x0285  */
    /* JADX WARN: Code duplicated, block: B:93:0x028c  */
    /* JADX WARN: Code duplicated, block: B:95:0x0292  */
    /* JADX WARN: Code duplicated, block: B:97:0x029a  */
    /* JADX WARN: Code duplicated, block: B:99:0x029f  */
    public static final Object d(C7658sU2 c7658sU2, String str, String str2, String str3, boolean z, boolean z2, boolean z3, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        WT2 wt2;
        String str4;
        C7658sU2 c7658sU3;
        boolean z4;
        String str5;
        String str6;
        boolean z5;
        boolean zBooleanValue;
        C8868x02 c8868x02;
        Uri uriB;
        boolean z6;
        Object objA;
        String str7;
        C7658sU2 c7658sU4;
        String str8;
        String str9;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        Object objH;
        Uri uri;
        C7658sU2 c7658sU5;
        String str10;
        String str11;
        String str12;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        AbstractC8332v02 abstractC8332v02;
        int iC;
        String strF;
        int iC2;
        JSONObject jSONObjectR;
        C9036xd1 c9036xd1;
        Uri uri2;
        String lastPathSegment;
        String strConcat;
        String str13;
        String str14;
        boolean z15;
        Object objN;
        C9036xd1 c9036xd2;
        JSONObject jSONObject;
        String str15;
        C7658sU2 c7658sU6;
        String strM;
        String str16;
        String str17;
        C7658sU2 c7658sU7;
        JSONObject jSONObject2;
        JSONObject jSONObjectR2;
        String str18;
        String str19;
        C7658sU2 c7658sU8;
        String str20;
        JSONObject jSONObject3;
        C1704Qj2 c1704Qj2;
        boolean z16 = z;
        c7658sU2.getClass();
        if (interfaceC4174fU instanceof WT2) {
            wt2 = (WT2) interfaceC4174fU;
            int i = wt2.e0;
            if ((i & Integer.MIN_VALUE) != 0) {
                wt2.e0 = i - Integer.MIN_VALUE;
            } else {
                wt2 = new WT2(c7658sU2, interfaceC4174fU);
            }
        } else {
            wt2 = new WT2(c7658sU2, interfaceC4174fU);
        }
        Object objO = wt2.c0;
        XU xu = XU.O;
        String str21 = "needs_permission";
        switch (wt2.e0) {
            case 0:
                Gg3.i(objO);
                wt2.R = c7658sU2;
                wt2.S = str;
                wt2.T = str2;
                str4 = str3;
                wt2.U = str4;
                wt2.Y = z16;
                wt2.Z = z2;
                wt2.a0 = z3;
                wt2.e0 = 1;
                Object objP = c7658sU2.p(wt2, str2, z16);
                if (objP == xu) {
                    return xu;
                }
                c7658sU3 = c7658sU2;
                z4 = z3;
                str5 = str;
                objO = objP;
                str6 = str2;
                z5 = z2;
                zBooleanValue = ((Boolean) objO).booleanValue();
                c8868x02 = C8868x02.a;
                if (zBooleanValue || !z5) {
                    uriB = null;
                } else {
                    c7658sU3.getClass();
                    uriB = (Uri) C1704Qj2.b(r, str6);
                    if (uriB == null) {
                        uriB = C8868x02.b();
                    }
                }
                if (uriB == null) {
                    Context context = c7658sU3.a;
                    wt2.R = c7658sU3;
                    wt2.S = str5;
                    wt2.T = str6;
                    wt2.U = str4;
                    wt2.Y = z16;
                    wt2.Z = z5;
                    wt2.a0 = z4;
                    wt2.b0 = zBooleanValue;
                    z6 = z4;
                    wt2.e0 = 2;
                    objA = c8868x02.a(context, wt2);
                    if (objA == xu) {
                        return xu;
                    }
                    str7 = str5;
                    c7658sU4 = c7658sU3;
                    str8 = str6;
                    str9 = str4;
                    z7 = z16;
                    z8 = z5;
                    z9 = z6;
                    objO = objA;
                    z10 = zBooleanValue;
                    abstractC8332v02 = (AbstractC8332v02) objO;
                    if (!(abstractC8332v02 instanceof C8064u02)) {
                        if (!(abstractC8332v02 instanceof C7796t02)) {
                            throw new C6288nN();
                        }
                        c7658sU4.i.b(str7);
                        C7796t02 c7796t02 = (C7796t02) abstractC8332v02;
                        iC = AbstractC0094Ax.C(c7796t02.a);
                        if (iC == 0) {
                            strF = C3775e.f();
                        } else if (iC == 1) {
                            strF = "Is phone pe screenshot support nahi (Android version purana hai).";
                        } else if (iC != 3) {
                            strF = "Screenshot le nahi paayi — dobara try karo.";
                        } else {
                            strF = "Gallery/files ki permission OFF hai (Maya app ki Settings → Advanced → Permissions → 'Gallery aur files' → Allow karo), phir bhej dungi.";
                        }
                        iC2 = AbstractC0094Ax.C(c7796t02.a);
                        if (iC2 != 0) {
                            if (iC2 == 1) {
                                str21 = "blocked_by_os";
                            } else if (iC2 != 3) {
                                str21 = "error";
                            }
                        }
                        jSONObjectR = AbstractC0094Ax.r("success", "message", strF, false);
                        if (AbstractC8011tn2.o(str21)) {
                            return jSONObjectR;
                        }
                        jSONObjectR.put("_reason", str21);
                        return jSONObjectR;
                    }
                    uriB = ((C8064u02) abstractC8332v02).a;
                    zBooleanValue = z10;
                    z4 = z9;
                    z5 = z8;
                    z16 = z7;
                    str4 = str9;
                    str6 = str8;
                    c7658sU3 = c7658sU4;
                    str5 = str7;
                }
                ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
                XT2 xt2 = new XT2(c7658sU3, uriB, null);
                wt2.R = c7658sU3;
                wt2.S = str5;
                wt2.T = str6;
                wt2.U = str4;
                wt2.V = uriB;
                wt2.Y = z16;
                wt2.Z = z5;
                wt2.a0 = z4;
                wt2.b0 = zBooleanValue;
                wt2.e0 = 3;
                objH = AbstractC5030if3.h(executorC8203uX, xt2, wt2);
                if (objH == xu) {
                    return xu;
                }
                uri = uriB;
                c7658sU5 = c7658sU3;
                str10 = str5;
                str11 = str6;
                str12 = str4;
                z11 = z16;
                z12 = z5;
                z13 = z4;
                z14 = zBooleanValue;
                objO = objH;
                c9036xd1 = (C9036xd1) objO;
                if (c9036xd1 == null) {
                    c7658sU5.i.b(str10);
                    jSONObject = new JSONObject();
                    jSONObject.put("success", false);
                    jSONObject.put("message", "Screenshot le liya par usko bhejne ke liye access nahi mila.");
                    if (AbstractC8011tn2.o(str21)) {
                        return jSONObject;
                    }
                    jSONObject.put("_reason", "needs_permission");
                    return jSONObject;
                }
                uri2 = c9036xd1.b;
                lastPathSegment = uri2.getLastPathSegment();
                if (lastPathSegment != null) {
                    uri2 = lastPathSegment;
                }
                if (AbstractC8011tn2.o(str12)) {
                    strConcat = "";
                } else {
                    strConcat = "\ncaption: ".concat(str12);
                }
                str13 = "success";
                str14 = "screenshot: " + uri2 + strConcat;
                if (z14) {
                    wt2.R = c7658sU5;
                    wt2.S = str10;
                    wt2.T = str11;
                    wt2.U = str12;
                    wt2.V = uri;
                    wt2.W = c9036xd1;
                    wt2.X = str14;
                    wt2.Y = z11;
                    wt2.Z = z12;
                    wt2.a0 = z13;
                    wt2.b0 = z14;
                    wt2.e0 = 4;
                    objN = c7658sU5.n(wt2, str11, str14, "Ye screenshot jayega", "send_screenshot", z12);
                    if (objN == xu) {
                        return xu;
                    }
                    c9036xd2 = c9036xd1;
                    objO = objN;
                    jSONObject2 = (JSONObject) objO;
                    if (jSONObject2 != null) {
                        c7658sU5.i.b(str10);
                        if (z12 || K42.f(str11, str14)) {
                            C1704Qj2.e(r, str11, uri);
                        }
                        return jSONObject2;
                    }
                    z15 = z13;
                    c9036xd1 = c9036xd2;
                } else {
                    z15 = z13;
                }
                str15 = str10;
                c7658sU6 = c7658sU5;
                c7658sU6.getClass();
                strM = m();
                ET2 et2F = c7658sU6.f(z15);
                Uri uri3 = c9036xd1.b;
                wt2.R = c7658sU6;
                wt2.S = str15;
                wt2.T = str11;
                wt2.U = str14;
                wt2.V = strM;
                wt2.W = c7658sU6;
                wt2.X = null;
                wt2.Y = z14;
                wt2.e0 = 5;
                objO = et2F.O(str11, uri3, c9036xd1.d, str12, z11, wt2);
                if (objO == xu) {
                    return xu;
                }
                str16 = str14;
                str17 = strM;
                c7658sU7 = c7658sU6;
                c7658sU6.getClass();
                jSONObjectR2 = r((TS2) objO);
                str18 = str13;
                if (jSONObjectR2.optBoolean(str18)) {
                    wt2.R = c7658sU7;
                    wt2.S = str11;
                    wt2.T = str16;
                    wt2.U = jSONObjectR2;
                    wt2.V = null;
                    wt2.W = null;
                    wt2.Y = z14;
                    wt2.e0 = 6;
                    if (c7658sU7.o(str17, wt2) == xu) {
                        return xu;
                    }
                    str19 = str16;
                    c7658sU8 = c7658sU7;
                    str20 = str11;
                    str16 = str19;
                    c7658sU7 = c7658sU8;
                    str11 = str20;
                } else {
                    c7658sU7.i.b(str15);
                }
                jSONObject3 = jSONObjectR2;
                if (!z14) {
                    return jSONObject3;
                }
                K42 k42 = K42.a;
                K42.n(str11, str16, jSONObject3.optBoolean(str18));
                if (!jSONObject3.optBoolean(str18)) {
                    return jSONObject3;
                }
                c7658sU7.getClass();
                c1704Qj2 = r;
                synchronized (c1704Qj2) {
                    ((LinkedHashMap) c1704Qj2.P).remove(C1704Qj2.d(str11));
                }
                return jSONObject3;
            case 1:
                z4 = wt2.a0;
                z5 = wt2.Z;
                z16 = wt2.Y;
                str4 = (String) wt2.U;
                str6 = wt2.T;
                str5 = wt2.S;
                c7658sU3 = wt2.R;
                Gg3.i(objO);
                zBooleanValue = ((Boolean) objO).booleanValue();
                c8868x02 = C8868x02.a;
                if (zBooleanValue) {
                    uriB = null;
                } else {
                    uriB = null;
                }
                if (uriB == null) {
                    Context context2 = c7658sU3.a;
                    wt2.R = c7658sU3;
                    wt2.S = str5;
                    wt2.T = str6;
                    wt2.U = str4;
                    wt2.Y = z16;
                    wt2.Z = z5;
                    wt2.a0 = z4;
                    wt2.b0 = zBooleanValue;
                    z6 = z4;
                    wt2.e0 = 2;
                    objA = c8868x02.a(context2, wt2);
                    if (objA == xu) {
                        return xu;
                    }
                    str7 = str5;
                    c7658sU4 = c7658sU3;
                    str8 = str6;
                    str9 = str4;
                    z7 = z16;
                    z8 = z5;
                    z9 = z6;
                    objO = objA;
                    z10 = zBooleanValue;
                    abstractC8332v02 = (AbstractC8332v02) objO;
                    if (!(abstractC8332v02 instanceof C8064u02)) {
                        if (!(abstractC8332v02 instanceof C7796t02)) {
                            throw new C6288nN();
                        }
                        c7658sU4.i.b(str7);
                        C7796t02 c7796t03 = (C7796t02) abstractC8332v02;
                        iC = AbstractC0094Ax.C(c7796t03.a);
                        if (iC == 0) {
                            strF = C3775e.f();
                        } else if (iC == 1) {
                            strF = "Is phone pe screenshot support nahi (Android version purana hai).";
                        } else if (iC != 3) {
                            strF = "Screenshot le nahi paayi — dobara try karo.";
                        } else {
                            strF = "Gallery/files ki permission OFF hai (Maya app ki Settings → Advanced → Permissions → 'Gallery aur files' → Allow karo), phir bhej dungi.";
                        }
                        iC2 = AbstractC0094Ax.C(c7796t03.a);
                        if (iC2 != 0) {
                            if (iC2 == 1) {
                                str21 = "blocked_by_os";
                            } else if (iC2 != 3) {
                                str21 = "error";
                            }
                        }
                        jSONObjectR = AbstractC0094Ax.r("success", "message", strF, false);
                        if (AbstractC8011tn2.o(str21)) {
                            return jSONObjectR;
                        }
                        jSONObjectR.put("_reason", str21);
                        return jSONObjectR;
                    }
                    uriB = ((C8064u02) abstractC8332v02).a;
                    zBooleanValue = z10;
                    z4 = z9;
                    z5 = z8;
                    z16 = z7;
                    str4 = str9;
                    str6 = str8;
                    c7658sU3 = c7658sU4;
                    str5 = str7;
                }
                ExecutorC8203uX executorC8203uX2 = AbstractC5651l00.b;
                XT2 xt3 = new XT2(c7658sU3, uriB, null);
                wt2.R = c7658sU3;
                wt2.S = str5;
                wt2.T = str6;
                wt2.U = str4;
                wt2.V = uriB;
                wt2.Y = z16;
                wt2.Z = z5;
                wt2.a0 = z4;
                wt2.b0 = zBooleanValue;
                wt2.e0 = 3;
                objH = AbstractC5030if3.h(executorC8203uX2, xt3, wt2);
                if (objH == xu) {
                    return xu;
                }
                uri = uriB;
                c7658sU5 = c7658sU3;
                str10 = str5;
                str11 = str6;
                str12 = str4;
                z11 = z16;
                z12 = z5;
                z13 = z4;
                z14 = zBooleanValue;
                objO = objH;
                c9036xd1 = (C9036xd1) objO;
                if (c9036xd1 == null) {
                    c7658sU5.i.b(str10);
                    jSONObject = new JSONObject();
                    jSONObject.put("success", false);
                    jSONObject.put("message", "Screenshot le liya par usko bhejne ke liye access nahi mila.");
                    if (AbstractC8011tn2.o(str21)) {
                        return jSONObject;
                    }
                    jSONObject.put("_reason", "needs_permission");
                    return jSONObject;
                }
                uri2 = c9036xd1.b;
                lastPathSegment = uri2.getLastPathSegment();
                if (lastPathSegment != null) {
                    uri2 = lastPathSegment;
                }
                if (AbstractC8011tn2.o(str12)) {
                    strConcat = "";
                } else {
                    strConcat = "\ncaption: ".concat(str12);
                }
                str13 = "success";
                str14 = "screenshot: " + uri2 + strConcat;
                if (z14) {
                    wt2.R = c7658sU5;
                    wt2.S = str10;
                    wt2.T = str11;
                    wt2.U = str12;
                    wt2.V = uri;
                    wt2.W = c9036xd1;
                    wt2.X = str14;
                    wt2.Y = z11;
                    wt2.Z = z12;
                    wt2.a0 = z13;
                    wt2.b0 = z14;
                    wt2.e0 = 4;
                    objN = c7658sU5.n(wt2, str11, str14, "Ye screenshot jayega", "send_screenshot", z12);
                    if (objN == xu) {
                        return xu;
                    }
                    c9036xd2 = c9036xd1;
                    objO = objN;
                    jSONObject2 = (JSONObject) objO;
                    if (jSONObject2 != null) {
                        c7658sU5.i.b(str10);
                        if (z12) {
                            C1704Qj2.e(r, str11, uri);
                        } else {
                            C1704Qj2.e(r, str11, uri);
                        }
                        return jSONObject2;
                    }
                    z15 = z13;
                    c9036xd1 = c9036xd2;
                } else {
                    z15 = z13;
                }
                str15 = str10;
                c7658sU6 = c7658sU5;
                c7658sU6.getClass();
                strM = m();
                ET2 et2F2 = c7658sU6.f(z15);
                Uri uri4 = c9036xd1.b;
                wt2.R = c7658sU6;
                wt2.S = str15;
                wt2.T = str11;
                wt2.U = str14;
                wt2.V = strM;
                wt2.W = c7658sU6;
                wt2.X = null;
                wt2.Y = z14;
                wt2.e0 = 5;
                objO = et2F2.O(str11, uri4, c9036xd1.d, str12, z11, wt2);
                if (objO == xu) {
                    return xu;
                }
                str16 = str14;
                str17 = strM;
                c7658sU7 = c7658sU6;
                c7658sU6.getClass();
                jSONObjectR2 = r((TS2) objO);
                str18 = str13;
                if (jSONObjectR2.optBoolean(str18)) {
                    c7658sU7.i.b(str15);
                } else {
                    wt2.R = c7658sU7;
                    wt2.S = str11;
                    wt2.T = str16;
                    wt2.U = jSONObjectR2;
                    wt2.V = null;
                    wt2.W = null;
                    wt2.Y = z14;
                    wt2.e0 = 6;
                    if (c7658sU7.o(str17, wt2) == xu) {
                        return xu;
                    }
                    str19 = str16;
                    c7658sU8 = c7658sU7;
                    str20 = str11;
                    str16 = str19;
                    c7658sU7 = c7658sU8;
                    str11 = str20;
                }
                jSONObject3 = jSONObjectR2;
                if (!z14) {
                    return jSONObject3;
                }
                K42 k43 = K42.a;
                K42.n(str11, str16, jSONObject3.optBoolean(str18));
                if (!jSONObject3.optBoolean(str18)) {
                    return jSONObject3;
                }
                c7658sU7.getClass();
                c1704Qj2 = r;
                synchronized (c1704Qj2) {
                    ((LinkedHashMap) c1704Qj2.P).remove(C1704Qj2.d(str11));
                    return jSONObject3;
                }
            case 2:
                z10 = wt2.b0;
                z9 = wt2.a0;
                z8 = wt2.Z;
                z7 = wt2.Y;
                str9 = (String) wt2.U;
                str8 = wt2.T;
                str7 = wt2.S;
                c7658sU4 = wt2.R;
                Gg3.i(objO);
                abstractC8332v02 = (AbstractC8332v02) objO;
                if (!(abstractC8332v02 instanceof C8064u02)) {
                    if (!(abstractC8332v02 instanceof C7796t02)) {
                        throw new C6288nN();
                    }
                    c7658sU4.i.b(str7);
                    C7796t02 c7796t04 = (C7796t02) abstractC8332v02;
                    iC = AbstractC0094Ax.C(c7796t04.a);
                    if (iC == 0) {
                        strF = C3775e.f();
                    } else if (iC == 1) {
                        strF = "Is phone pe screenshot support nahi (Android version purana hai).";
                    } else if (iC != 3) {
                        strF = "Screenshot le nahi paayi — dobara try karo.";
                    } else {
                        strF = "Gallery/files ki permission OFF hai (Maya app ki Settings → Advanced → Permissions → 'Gallery aur files' → Allow karo), phir bhej dungi.";
                    }
                    iC2 = AbstractC0094Ax.C(c7796t04.a);
                    if (iC2 != 0) {
                        if (iC2 == 1) {
                            str21 = "blocked_by_os";
                        } else if (iC2 != 3) {
                            str21 = "error";
                        }
                    }
                    jSONObjectR = AbstractC0094Ax.r("success", "message", strF, false);
                    if (AbstractC8011tn2.o(str21)) {
                        return jSONObjectR;
                    }
                    jSONObjectR.put("_reason", str21);
                    return jSONObjectR;
                }
                uriB = ((C8064u02) abstractC8332v02).a;
                zBooleanValue = z10;
                z4 = z9;
                z5 = z8;
                z16 = z7;
                str4 = str9;
                str6 = str8;
                c7658sU3 = c7658sU4;
                str5 = str7;
                ExecutorC8203uX executorC8203uX3 = AbstractC5651l00.b;
                XT2 xt4 = new XT2(c7658sU3, uriB, null);
                wt2.R = c7658sU3;
                wt2.S = str5;
                wt2.T = str6;
                wt2.U = str4;
                wt2.V = uriB;
                wt2.Y = z16;
                wt2.Z = z5;
                wt2.a0 = z4;
                wt2.b0 = zBooleanValue;
                wt2.e0 = 3;
                objH = AbstractC5030if3.h(executorC8203uX3, xt4, wt2);
                if (objH == xu) {
                    return xu;
                }
                uri = uriB;
                c7658sU5 = c7658sU3;
                str10 = str5;
                str11 = str6;
                str12 = str4;
                z11 = z16;
                z12 = z5;
                z13 = z4;
                z14 = zBooleanValue;
                objO = objH;
                c9036xd1 = (C9036xd1) objO;
                if (c9036xd1 == null) {
                    c7658sU5.i.b(str10);
                    jSONObject = new JSONObject();
                    jSONObject.put("success", false);
                    jSONObject.put("message", "Screenshot le liya par usko bhejne ke liye access nahi mila.");
                    if (AbstractC8011tn2.o(str21)) {
                        return jSONObject;
                    }
                    jSONObject.put("_reason", "needs_permission");
                    return jSONObject;
                }
                uri2 = c9036xd1.b;
                lastPathSegment = uri2.getLastPathSegment();
                if (lastPathSegment != null) {
                    uri2 = lastPathSegment;
                }
                if (AbstractC8011tn2.o(str12)) {
                    strConcat = "";
                } else {
                    strConcat = "\ncaption: ".concat(str12);
                }
                str13 = "success";
                str14 = "screenshot: " + uri2 + strConcat;
                if (z14) {
                    wt2.R = c7658sU5;
                    wt2.S = str10;
                    wt2.T = str11;
                    wt2.U = str12;
                    wt2.V = uri;
                    wt2.W = c9036xd1;
                    wt2.X = str14;
                    wt2.Y = z11;
                    wt2.Z = z12;
                    wt2.a0 = z13;
                    wt2.b0 = z14;
                    wt2.e0 = 4;
                    objN = c7658sU5.n(wt2, str11, str14, "Ye screenshot jayega", "send_screenshot", z12);
                    if (objN == xu) {
                        return xu;
                    }
                    c9036xd2 = c9036xd1;
                    objO = objN;
                    jSONObject2 = (JSONObject) objO;
                    if (jSONObject2 != null) {
                        c7658sU5.i.b(str10);
                        if (z12) {
                            C1704Qj2.e(r, str11, uri);
                        } else {
                            C1704Qj2.e(r, str11, uri);
                        }
                        return jSONObject2;
                    }
                    z15 = z13;
                    c9036xd1 = c9036xd2;
                } else {
                    z15 = z13;
                }
                str15 = str10;
                c7658sU6 = c7658sU5;
                c7658sU6.getClass();
                strM = m();
                ET2 et2F3 = c7658sU6.f(z15);
                Uri uri5 = c9036xd1.b;
                wt2.R = c7658sU6;
                wt2.S = str15;
                wt2.T = str11;
                wt2.U = str14;
                wt2.V = strM;
                wt2.W = c7658sU6;
                wt2.X = null;
                wt2.Y = z14;
                wt2.e0 = 5;
                objO = et2F3.O(str11, uri5, c9036xd1.d, str12, z11, wt2);
                if (objO == xu) {
                    return xu;
                }
                str16 = str14;
                str17 = strM;
                c7658sU7 = c7658sU6;
                c7658sU6.getClass();
                jSONObjectR2 = r((TS2) objO);
                str18 = str13;
                if (jSONObjectR2.optBoolean(str18)) {
                    c7658sU7.i.b(str15);
                } else {
                    wt2.R = c7658sU7;
                    wt2.S = str11;
                    wt2.T = str16;
                    wt2.U = jSONObjectR2;
                    wt2.V = null;
                    wt2.W = null;
                    wt2.Y = z14;
                    wt2.e0 = 6;
                    if (c7658sU7.o(str17, wt2) == xu) {
                        return xu;
                    }
                    str19 = str16;
                    c7658sU8 = c7658sU7;
                    str20 = str11;
                    str16 = str19;
                    c7658sU7 = c7658sU8;
                    str11 = str20;
                }
                jSONObject3 = jSONObjectR2;
                if (!z14) {
                    return jSONObject3;
                }
                K42 k44 = K42.a;
                K42.n(str11, str16, jSONObject3.optBoolean(str18));
                if (!jSONObject3.optBoolean(str18)) {
                    return jSONObject3;
                }
                c7658sU7.getClass();
                c1704Qj2 = r;
                synchronized (c1704Qj2) {
                    ((LinkedHashMap) c1704Qj2.P).remove(C1704Qj2.d(str11));
                    return jSONObject3;
                }
            case 3:
                z14 = wt2.b0;
                z13 = wt2.a0;
                z12 = wt2.Z;
                z11 = wt2.Y;
                Uri uri6 = (Uri) wt2.V;
                String str22 = (String) wt2.U;
                String str23 = wt2.T;
                String str24 = wt2.S;
                C7658sU2 c7658sU9 = wt2.R;
                Gg3.i(objO);
                uri = uri6;
                str11 = str23;
                c7658sU5 = c7658sU9;
                str12 = str22;
                str10 = str24;
                c9036xd1 = (C9036xd1) objO;
                if (c9036xd1 == null) {
                    c7658sU5.i.b(str10);
                    jSONObject = new JSONObject();
                    jSONObject.put("success", false);
                    jSONObject.put("message", "Screenshot le liya par usko bhejne ke liye access nahi mila.");
                    if (AbstractC8011tn2.o(str21)) {
                        return jSONObject;
                    }
                    jSONObject.put("_reason", "needs_permission");
                    return jSONObject;
                }
                uri2 = c9036xd1.b;
                lastPathSegment = uri2.getLastPathSegment();
                if (lastPathSegment != null) {
                    uri2 = lastPathSegment;
                }
                if (AbstractC8011tn2.o(str12)) {
                    strConcat = "";
                } else {
                    strConcat = "\ncaption: ".concat(str12);
                }
                str13 = "success";
                str14 = "screenshot: " + uri2 + strConcat;
                if (z14) {
                    wt2.R = c7658sU5;
                    wt2.S = str10;
                    wt2.T = str11;
                    wt2.U = str12;
                    wt2.V = uri;
                    wt2.W = c9036xd1;
                    wt2.X = str14;
                    wt2.Y = z11;
                    wt2.Z = z12;
                    wt2.a0 = z13;
                    wt2.b0 = z14;
                    wt2.e0 = 4;
                    objN = c7658sU5.n(wt2, str11, str14, "Ye screenshot jayega", "send_screenshot", z12);
                    if (objN == xu) {
                        return xu;
                    }
                    c9036xd2 = c9036xd1;
                    objO = objN;
                    jSONObject2 = (JSONObject) objO;
                    if (jSONObject2 != null) {
                        c7658sU5.i.b(str10);
                        if (z12) {
                            C1704Qj2.e(r, str11, uri);
                        } else {
                            C1704Qj2.e(r, str11, uri);
                        }
                        return jSONObject2;
                    }
                    z15 = z13;
                    c9036xd1 = c9036xd2;
                } else {
                    z15 = z13;
                }
                str15 = str10;
                c7658sU6 = c7658sU5;
                c7658sU6.getClass();
                strM = m();
                ET2 et2F4 = c7658sU6.f(z15);
                Uri uri7 = c9036xd1.b;
                wt2.R = c7658sU6;
                wt2.S = str15;
                wt2.T = str11;
                wt2.U = str14;
                wt2.V = strM;
                wt2.W = c7658sU6;
                wt2.X = null;
                wt2.Y = z14;
                wt2.e0 = 5;
                objO = et2F4.O(str11, uri7, c9036xd1.d, str12, z11, wt2);
                if (objO == xu) {
                    return xu;
                }
                str16 = str14;
                str17 = strM;
                c7658sU7 = c7658sU6;
                c7658sU6.getClass();
                jSONObjectR2 = r((TS2) objO);
                str18 = str13;
                if (jSONObjectR2.optBoolean(str18)) {
                    c7658sU7.i.b(str15);
                } else {
                    wt2.R = c7658sU7;
                    wt2.S = str11;
                    wt2.T = str16;
                    wt2.U = jSONObjectR2;
                    wt2.V = null;
                    wt2.W = null;
                    wt2.Y = z14;
                    wt2.e0 = 6;
                    if (c7658sU7.o(str17, wt2) == xu) {
                        return xu;
                    }
                    str19 = str16;
                    c7658sU8 = c7658sU7;
                    str20 = str11;
                    str16 = str19;
                    c7658sU7 = c7658sU8;
                    str11 = str20;
                }
                jSONObject3 = jSONObjectR2;
                if (!z14) {
                    return jSONObject3;
                }
                K42 k45 = K42.a;
                K42.n(str11, str16, jSONObject3.optBoolean(str18));
                if (!jSONObject3.optBoolean(str18)) {
                    return jSONObject3;
                }
                c7658sU7.getClass();
                c1704Qj2 = r;
                synchronized (c1704Qj2) {
                    ((LinkedHashMap) c1704Qj2.P).remove(C1704Qj2.d(str11));
                    return jSONObject3;
                }
            case 4:
                z14 = wt2.b0;
                z13 = wt2.a0;
                z12 = wt2.Z;
                z11 = wt2.Y;
                str14 = wt2.X;
                c9036xd2 = (C9036xd1) wt2.W;
                uri = (Uri) wt2.V;
                str12 = (String) wt2.U;
                str11 = wt2.T;
                str10 = wt2.S;
                c7658sU5 = wt2.R;
                Gg3.i(objO);
                str13 = "success";
                jSONObject2 = (JSONObject) objO;
                if (jSONObject2 != null) {
                    c7658sU5.i.b(str10);
                    if (z12) {
                        C1704Qj2.e(r, str11, uri);
                    } else {
                        C1704Qj2.e(r, str11, uri);
                    }
                    return jSONObject2;
                }
                z15 = z13;
                c9036xd1 = c9036xd2;
                str15 = str10;
                c7658sU6 = c7658sU5;
                c7658sU6.getClass();
                strM = m();
                ET2 et2F5 = c7658sU6.f(z15);
                Uri uri8 = c9036xd1.b;
                wt2.R = c7658sU6;
                wt2.S = str15;
                wt2.T = str11;
                wt2.U = str14;
                wt2.V = strM;
                wt2.W = c7658sU6;
                wt2.X = null;
                wt2.Y = z14;
                wt2.e0 = 5;
                objO = et2F5.O(str11, uri8, c9036xd1.d, str12, z11, wt2);
                if (objO == xu) {
                    return xu;
                }
                str16 = str14;
                str17 = strM;
                c7658sU7 = c7658sU6;
                c7658sU6.getClass();
                jSONObjectR2 = r((TS2) objO);
                str18 = str13;
                if (jSONObjectR2.optBoolean(str18)) {
                    c7658sU7.i.b(str15);
                } else {
                    wt2.R = c7658sU7;
                    wt2.S = str11;
                    wt2.T = str16;
                    wt2.U = jSONObjectR2;
                    wt2.V = null;
                    wt2.W = null;
                    wt2.Y = z14;
                    wt2.e0 = 6;
                    if (c7658sU7.o(str17, wt2) == xu) {
                        return xu;
                    }
                    str19 = str16;
                    c7658sU8 = c7658sU7;
                    str20 = str11;
                    str16 = str19;
                    c7658sU7 = c7658sU8;
                    str11 = str20;
                }
                jSONObject3 = jSONObjectR2;
                if (!z14) {
                    return jSONObject3;
                }
                K42 k46 = K42.a;
                K42.n(str11, str16, jSONObject3.optBoolean(str18));
                if (!jSONObject3.optBoolean(str18)) {
                    return jSONObject3;
                }
                c7658sU7.getClass();
                c1704Qj2 = r;
                synchronized (c1704Qj2) {
                    ((LinkedHashMap) c1704Qj2.P).remove(C1704Qj2.d(str11));
                    return jSONObject3;
                }
            case 5:
                z14 = wt2.Y;
                c7658sU6 = (C7658sU2) wt2.W;
                str17 = (String) wt2.V;
                str16 = (String) wt2.U;
                String str25 = wt2.T;
                str15 = wt2.S;
                c7658sU7 = wt2.R;
                Gg3.i(objO);
                str11 = str25;
                str13 = "success";
                c7658sU6.getClass();
                jSONObjectR2 = r((TS2) objO);
                str18 = str13;
                if (jSONObjectR2.optBoolean(str18)) {
                    c7658sU7.i.b(str15);
                } else {
                    wt2.R = c7658sU7;
                    wt2.S = str11;
                    wt2.T = str16;
                    wt2.U = jSONObjectR2;
                    wt2.V = null;
                    wt2.W = null;
                    wt2.Y = z14;
                    wt2.e0 = 6;
                    if (c7658sU7.o(str17, wt2) == xu) {
                        return xu;
                    }
                    str19 = str16;
                    c7658sU8 = c7658sU7;
                    str20 = str11;
                    str16 = str19;
                    c7658sU7 = c7658sU8;
                    str11 = str20;
                }
                jSONObject3 = jSONObjectR2;
                if (!z14) {
                    return jSONObject3;
                }
                K42 k47 = K42.a;
                K42.n(str11, str16, jSONObject3.optBoolean(str18));
                if (!jSONObject3.optBoolean(str18)) {
                    return jSONObject3;
                }
                c7658sU7.getClass();
                c1704Qj2 = r;
                synchronized (c1704Qj2) {
                    ((LinkedHashMap) c1704Qj2.P).remove(C1704Qj2.d(str11));
                    return jSONObject3;
                }
            case 6:
                z14 = wt2.Y;
                jSONObjectR2 = (JSONObject) wt2.U;
                str19 = wt2.T;
                str20 = wt2.S;
                c7658sU8 = wt2.R;
                Gg3.i(objO);
                str18 = "success";
                str16 = str19;
                c7658sU7 = c7658sU8;
                str11 = str20;
                jSONObject3 = jSONObjectR2;
                if (!z14) {
                    return jSONObject3;
                }
                K42 k48 = K42.a;
                K42.n(str11, str16, jSONObject3.optBoolean(str18));
                if (!jSONObject3.optBoolean(str18)) {
                    return jSONObject3;
                }
                c7658sU7.getClass();
                c1704Qj2 = r;
                synchronized (c1704Qj2) {
                    ((LinkedHashMap) c1704Qj2.P).remove(C1704Qj2.d(str11));
                    return jSONObject3;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:31:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:32:0x00da  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:39:0x0106  */
    /* JADX WARN: Code duplicated, block: B:45:0x013b  */
    /* JADX WARN: Code duplicated, block: B:48:0x014a  */
    /* JADX WARN: Code duplicated, block: B:49:0x014e  */
    /* JADX WARN: Code duplicated, block: B:52:0x0172  */
    /* JADX WARN: Code duplicated, block: B:55:0x0185  */
    /* JADX WARN: Code duplicated, block: B:64:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public static final Object e(C7658sU2 c7658sU2, String str, String str2, boolean z, C5778lT1 c5778lT1, boolean z2, boolean z3, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C5515kU2 c5515kU2;
        boolean z4;
        C7658sU2 c7658sU3;
        boolean z5;
        String str3;
        boolean z6;
        String str4;
        C5778lT1 c5778lT2;
        String str5;
        JSONObject jSONObjectR;
        String strM;
        Object objQ;
        String str6;
        C7658sU2 c7658sU4;
        C7658sU2 c7658sU5;
        JSONObject jSONObjectR2;
        JSONObject jSONObjectR3;
        if (interfaceC4174fU instanceof C5515kU2) {
            c5515kU2 = (C5515kU2) interfaceC4174fU;
            int i = c5515kU2.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                c5515kU2.a0 = i - Integer.MIN_VALUE;
            } else {
                c5515kU2 = new C5515kU2(c7658sU2, interfaceC4174fU);
            }
        } else {
            c5515kU2 = new C5515kU2(c7658sU2, interfaceC4174fU);
        }
        Object obj = c5515kU2.Y;
        XU xu = XU.O;
        int i2 = c5515kU2.a0;
        if (i2 == 0) {
            Gg3.i(obj);
            if (c5778lT1 != null) {
                P42 p42 = P42.a;
                c5515kU2.R = c7658sU2;
                c5515kU2.S = str;
                c5515kU2.T = str2;
                c5515kU2.U = c5778lT1;
                c5515kU2.V = z;
                c5515kU2.W = z2;
                c5515kU2.X = z3;
                c5515kU2.a0 = 1;
                Object objH = P42.a.h("wa_text", c5778lT1.b, System.currentTimeMillis(), c5515kU2);
                if (objH == xu) {
                    return xu;
                }
                c5778lT2 = c5778lT1;
                z4 = z2;
                c7658sU3 = c7658sU2;
                z5 = z3;
                str3 = str2;
                z6 = z;
                str4 = str;
                obj = objH;
                if (!((Boolean) obj).booleanValue()) {
                    jSONObjectR = AbstractC0094Ax.r("success", "message", "User ke kehne pe rok diya — reply bheja NAHI gaya.", false);
                    if (AbstractC8011tn2.o("nothing_to_do")) {
                        return jSONObjectR;
                    }
                    jSONObjectR.put("_reason", "nothing_to_do");
                    return jSONObjectR;
                }
                InterfaceC0139Bi0 interfaceC0139Bi0 = MayaNotificationListener.O;
                if (C7324rE0.G(c7658sU3.a, c5778lT2.a, str3) != null) {
                    if (c5778lT2.c) {
                        str5 = "GROUP";
                    } else {
                        str5 = "ki chat";
                    }
                    return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.j(new StringBuilder("'"), c5778lT2.b, "' ", str5, " me bhej diya — notification reply se, WhatsApp khola nahi. User ko yahi naam batao."), true);
                }
                P42 p43 = P42.a;
                c5515kU2.R = c7658sU3;
                c5515kU2.S = str4;
                c5515kU2.T = str3;
                c5515kU2.U = null;
                c5515kU2.V = z6;
                c5515kU2.W = z4;
                c5515kU2.X = z5;
                c5515kU2.a0 = 2;
                P42.l(c5515kU2);
                if (UG2.a == xu) {
                    return xu;
                }
            } else {
                z4 = z2;
                c7658sU3 = c7658sU2;
                z5 = z3;
                str3 = str2;
                z6 = z;
                str4 = str;
            }
            if (!AbstractC4510gi3.j(c7658sU3.a)) {
                jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Phone lock hai aur is chat ka koi notification bhi nahi mila, isliye message nahi bhej payi — bheja NAHI hai. Phone unlock karke bolo, ya us chat ka message aane do to main seedhe notification se reply kar dungi.", false);
                if (AbstractC8011tn2.o("needs_input")) {
                    return jSONObjectR2;
                }
                jSONObjectR2.put("_reason", "needs_input");
                return jSONObjectR2;
            }
            strM = m();
            ET2 et2F = c7658sU3.f(z4);
            c5515kU2.R = c7658sU3;
            c5515kU2.S = strM;
            c5515kU2.T = c7658sU3;
            c5515kU2.a0 = 3;
            objQ = et2F.Q(str4, str3, z6, z5, c5515kU2);
            if (objQ == xu) {
                return xu;
            }
            str6 = strM;
            c7658sU4 = c7658sU3;
            obj = objQ;
            c7658sU5 = c7658sU4;
            c7658sU5.getClass();
            jSONObjectR3 = r((TS2) obj);
            if (jSONObjectR3.optBoolean("success")) {
                c5515kU2.R = jSONObjectR3;
                c5515kU2.S = null;
                c5515kU2.T = null;
                c5515kU2.a0 = 4;
                if (c7658sU4.o(str6, c5515kU2) == xu) {
                    return xu;
                }
            }
        } else if (i2 == 1) {
            z5 = c5515kU2.X;
            z4 = c5515kU2.W;
            z6 = c5515kU2.V;
            c5778lT2 = c5515kU2.U;
            str3 = (String) c5515kU2.T;
            str4 = c5515kU2.S;
            c7658sU3 = (C7658sU2) c5515kU2.R;
            Gg3.i(obj);
            if (!((Boolean) obj).booleanValue()) {
                jSONObjectR = AbstractC0094Ax.r("success", "message", "User ke kehne pe rok diya — reply bheja NAHI gaya.", false);
                if (AbstractC8011tn2.o("nothing_to_do")) {
                    return jSONObjectR;
                }
                jSONObjectR.put("_reason", "nothing_to_do");
                return jSONObjectR;
            }
            InterfaceC0139Bi0 interfaceC0139Bi1 = MayaNotificationListener.O;
            if (C7324rE0.G(c7658sU3.a, c5778lT2.a, str3) != null) {
                if (c5778lT2.c) {
                    str5 = "GROUP";
                } else {
                    str5 = "ki chat";
                }
                return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.j(new StringBuilder("'"), c5778lT2.b, "' ", str5, " me bhej diya — notification reply se, WhatsApp khola nahi. User ko yahi naam batao."), true);
            }
            P42 p44 = P42.a;
            c5515kU2.R = c7658sU3;
            c5515kU2.S = str4;
            c5515kU2.T = str3;
            c5515kU2.U = null;
            c5515kU2.V = z6;
            c5515kU2.W = z4;
            c5515kU2.X = z5;
            c5515kU2.a0 = 2;
            P42.l(c5515kU2);
            if (UG2.a == xu) {
                return xu;
            }
            if (!AbstractC4510gi3.j(c7658sU3.a)) {
                jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Phone lock hai aur is chat ka koi notification bhi nahi mila, isliye message nahi bhej payi — bheja NAHI hai. Phone unlock karke bolo, ya us chat ka message aane do to main seedhe notification se reply kar dungi.", false);
                if (AbstractC8011tn2.o("needs_input")) {
                    return jSONObjectR2;
                }
                jSONObjectR2.put("_reason", "needs_input");
                return jSONObjectR2;
            }
            strM = m();
            ET2 et2F2 = c7658sU3.f(z4);
            c5515kU2.R = c7658sU3;
            c5515kU2.S = strM;
            c5515kU2.T = c7658sU3;
            c5515kU2.a0 = 3;
            objQ = et2F2.Q(str4, str3, z6, z5, c5515kU2);
            if (objQ == xu) {
                return xu;
            }
            str6 = strM;
            c7658sU4 = c7658sU3;
            obj = objQ;
            c7658sU5 = c7658sU4;
            c7658sU5.getClass();
            jSONObjectR3 = r((TS2) obj);
            if (jSONObjectR3.optBoolean("success")) {
                c5515kU2.R = jSONObjectR3;
                c5515kU2.S = null;
                c5515kU2.T = null;
                c5515kU2.a0 = 4;
                if (c7658sU4.o(str6, c5515kU2) == xu) {
                    return xu;
                }
            }
        } else if (i2 == 2) {
            z5 = c5515kU2.X;
            z4 = c5515kU2.W;
            z6 = c5515kU2.V;
            String str7 = (String) c5515kU2.T;
            String str8 = c5515kU2.S;
            C7658sU2 c7658sU6 = (C7658sU2) c5515kU2.R;
            Gg3.i(obj);
            str3 = str7;
            str4 = str8;
            c7658sU3 = c7658sU6;
            if (!AbstractC4510gi3.j(c7658sU3.a)) {
                jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Phone lock hai aur is chat ka koi notification bhi nahi mila, isliye message nahi bhej payi — bheja NAHI hai. Phone unlock karke bolo, ya us chat ka message aane do to main seedhe notification se reply kar dungi.", false);
                if (AbstractC8011tn2.o("needs_input")) {
                    return jSONObjectR2;
                }
                jSONObjectR2.put("_reason", "needs_input");
                return jSONObjectR2;
            }
            strM = m();
            ET2 et2F3 = c7658sU3.f(z4);
            c5515kU2.R = c7658sU3;
            c5515kU2.S = strM;
            c5515kU2.T = c7658sU3;
            c5515kU2.a0 = 3;
            objQ = et2F3.Q(str4, str3, z6, z5, c5515kU2);
            if (objQ == xu) {
                return xu;
            }
            str6 = strM;
            c7658sU4 = c7658sU3;
            obj = objQ;
            c7658sU5 = c7658sU4;
            c7658sU5.getClass();
            jSONObjectR3 = r((TS2) obj);
            if (jSONObjectR3.optBoolean("success")) {
                c5515kU2.R = jSONObjectR3;
                c5515kU2.S = null;
                c5515kU2.T = null;
                c5515kU2.a0 = 4;
                if (c7658sU4.o(str6, c5515kU2) == xu) {
                    return xu;
                }
            }
        } else if (i2 == 3) {
            c7658sU5 = (C7658sU2) c5515kU2.T;
            str6 = c5515kU2.S;
            c7658sU4 = (C7658sU2) c5515kU2.R;
            Gg3.i(obj);
            c7658sU5.getClass();
            jSONObjectR3 = r((TS2) obj);
            if (jSONObjectR3.optBoolean("success")) {
                c5515kU2.R = jSONObjectR3;
                c5515kU2.S = null;
                c5515kU2.T = null;
                c5515kU2.a0 = 4;
                if (c7658sU4.o(str6, c5515kU2) == xu) {
                    return xu;
                }
            }
        } else {
            if (i2 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jSONObjectR3 = (JSONObject) c5515kU2.R;
            Gg3.i(obj);
        }
        return jSONObjectR3;
    }

    public static JSONObject j(String str, S10 s10, boolean z, Boolean bool) {
        String strF;
        if (s10 instanceof Q10) {
            ((Q10) s10).getClass();
            return k(str, false, false);
        }
        if (!(s10 instanceof R10)) {
            throw new C6288nN();
        }
        if (bool == null) {
            strF = AbstractC6079mb1.e("DRAFT_READY (bheja NAHI hai) — '", str, "' ke liye ye message likha hai:");
        } else {
            strF = AbstractC6079mb1.f("DRAFT_READY (bheja NAHI hai) — ye wahi ek draft hai jo '", str, "' ke liye isi request ki pehli call ne likha; dobara NAHI likha gaya", bool.booleanValue() ? "" : " (is call ke naye shabdon se bhi nahi)", ". Ise ek hi baar sunao:");
        }
        StringBuilder sbC = AbstractC2868ab2.c(strF, "\n\n", ((R10) s10).a, "\n\nYe user ko sunao aur unke jawab ka intezaar karo. ", "'haan/bhej do' ke baad `whatsapp_send_message` call karo isi text ke saath".concat(z ? " (group hai — is_group=true aur confirmed=true)." : "."));
        sbC.append(" Ye tool dobara sirf tab chalao jab user khud message me badlav maange.");
        return AbstractC0094Ax.r("success", "message", sbC.toString(), true).put("_reason", "staged");
    }

    public static JSONObject k(String str, boolean z, boolean z2) throws JSONException {
        String strE;
        if (z2) {
            strE = AbstractC6079mb1.e("Helper model abhi-abhi '", str, "' ka draft nahi likh paaya tha, isliye dobara try NAHI kiya. ");
        } else {
            strE = z ? "Helper model 30 second me draft nahi de paaya. " : "Helper model se draft nahi aaya (rate-limit ya key nahi hai). ";
        }
        JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(strE, "Ye tool dobara mat chalao. Tum khud 2-4 line ka saaf, professional message likho, user ko sunao, aur unki 'haan' ke baad `whatsapp_send_message` me wahi text bhejo."), false);
        if (!AbstractC8011tn2.o("unreachable")) {
            jSONObjectR.put("_reason", "unreachable");
        }
        return jSONObjectR;
    }

    public static JSONObject l(int i) throws JSONException {
        String str;
        String str2;
        String str3;
        File file = AbstractC3806e6.a;
        if (i == 1) {
            str = "ACCESS_OFF";
        } else if (i == 2) {
            str = "NOT_CONNECTED";
        } else {
            if (i != 3) {
                throw null;
            }
            str = "PREVIEW_HIDDEN";
        }
        AbstractC3806e6.c("WA read empty why=".concat(str.toLowerCase(Locale.ROOT)));
        int iC = AbstractC0094Ax.C(i);
        if (iC == 0) {
            str2 = "Notification access OFF hai, isliye WhatsApp ke naye message padh nahi sakti — kuch padha NAHI. User se kaho app ki Permissions screen se Notification access ON kar dein.";
        } else if (iC == 1) {
            str2 = "Notification access ON hai par Android ne Maya ka listener joda nahi (Xiaomi/Oppo/Vivo/Realme ke battery saver me aksar) — naye message padh NAHI paayi. User se kaho Permissions > Notification access > Repair karein, Maya ko battery optimisation se bahar rakhein, autostart allow karein, phir phone ek baar restart karein.";
        } else {
            if (iC != 2) {
                throw new C6288nN();
            }
            str2 = "WhatsApp ke notification bina text ke aa rahe hain (message preview chhupa hai) — message padh NAHI paayi. User se kaho WhatsApp > Settings > Notifications me 'Show preview' ON karein (aur Android me 'Show sensitive content').";
        }
        JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", str2, false);
        if (i == 1) {
            str3 = "needs_permission";
        } else if (i == 2) {
            str3 = "blocked_by_os";
        } else {
            if (i != 3) {
                throw null;
            }
            str3 = "blocked_by_policy";
        }
        if (!AbstractC8011tn2.o(str3)) {
            jSONObjectR.put("_reason", str3);
        }
        return jSONObjectR;
    }

    public static String m() {
        Object nu1;
        try {
            C3775e c3775e = C3775e.a;
            MayaAccessibilityService mayaAccessibilityService = MayaAccessibilityService.V;
            MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.V;
            nu1 = mayaAccessibilityService2 != null ? mayaAccessibilityService2.k() : null;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return (String) (nu1 instanceof NU1 ? null : nu1);
    }

    public static boolean q(String str) {
        String lowerCase = AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT);
        return lowerCase.length() == 0 || lowerCase.equals("latest") || lowerCase.equals("recent") || AbstractC5868ln2.x(lowerCase, "screenshot", false) || AbstractC5868ln2.x(lowerCase, "screen shot", false) || AbstractC5868ln2.x(lowerCase, "abhi", false) || AbstractC5868ln2.x(lowerCase, "just", false);
    }

    public static JSONObject r(TS2 ts2) throws JSONException {
        String str;
        if (ts2 instanceof SS2) {
            return AbstractC0094Ax.r("success", "message", ((SS2) ts2).a, true);
        }
        if (!(ts2 instanceof RS2)) {
            throw new C6288nN();
        }
        RS2 rs2 = (RS2) ts2;
        String str2 = rs2.a;
        if (rs2.d) {
            str = "ambiguous";
        } else if (rs2.b) {
            str = "needs_input";
        } else {
            String str3 = rs2.e;
            if (str3 == null || AbstractC8011tn2.o(str3)) {
                str = rs2.c ? "not_found" : "error";
            } else {
                str = str3;
            }
        }
        JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", str2, false);
        if (!AbstractC8011tn2.o(str)) {
            jSONObjectR.put("_reason", str);
        }
        return jSONObjectR;
    }

    public static String t(KT2 kt2, String str) {
        int iC = AbstractC0094Ax.C(kt2.a);
        String str2 = kt2.b;
        switch (iC) {
            case 0:
                return str2;
            case 1:
                return "WhatsApp install nahi hai.";
            case 2:
                return "Phone lock hai — message delete karne ke liye screen chhoona padta hai. Phone unlock kar do, phir bolo.";
            case 3:
                return AbstractC1258Mc0.j("'", str, "' ki chat khul nahi payi: ", str2);
            case 4:
                return "Chat to khul gayi par koi message padh nahi payi — screen pe shayad kuch aur aa gaya. Ek baar dobara bolo.";
            case 5:
                return "Aisa koi message nahi mila — thoda upar tak dekh liya. Message ke exact shabd batao, ya bolo \"last message delete karo\".";
            case 6:
                return "Wo message tumne nahi, saamne wale ne bheja tha — use sabke liye delete karne ki ijazat WhatsApp deta hi nahi. Sirf tumhare phone se hata sakti hoon, bolo to kar dun?";
            case 7:
                return "Pakka nahi kar payi ki wo message tumne bheja tha ya unhone — aur pakka kiye bina main delete nahi karti. Message ke shabd batao, ya khud us message pe der tak daba ke dekh lo.";
            case 8:
                return "Itne saare ek saath nahi — 20 tak hi.";
            case 9:
                return AbstractC6079mb1.e("Message select nahi ho paya (", str2, ") — kuch delete nahi hua, chat waisi hi hai. Dobara try karun?");
            case 10:
                return "WhatsApp ka delete wala box nahi aaya — kuch delete nahi hua. Dobara try karun?";
            case 11:
                return "Ab WhatsApp 'delete for everyone' de hi nahi raha — wo message purana ho gaya, us ka time nikal gaya. Isliye maine kuch nahi kiya: sirf tumhare phone se hataane ka matlab hai unke phone pe wo abhi bhi padha ja sakta hai. Bolo to sirf tumhare phone se hata dun (scope='me')?";
            case 12:
                return "Delete pe tap to kiya par confirm nahi kar payi ki message sach me gaya — WhatsApp khol ke ek baar dekh lo. Jhooth nahi bolungi ki ho gaya.";
            default:
                throw new C6288nN();
        }
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        return this.l;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 9491. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @Override // defpackage.InterfaceC3035bC2
    public final java.lang.Object b(java.lang.String r29, org.json.JSONObject r30, defpackage.InterfaceC4174fU r31) {
        /*
            Method dump skipped, instruction units count: 949
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C7658sU2.b(java.lang.String, org.json.JSONObject, fU):java.lang.Object");
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List c() {
        return AbstractC6820pM.i(C7854tC2.a("whatsapp_send_message"), C7854tC2.a("whatsapp_write_message"), C7854tC2.a("whatsapp_read_messages"), C7854tC2.a("whatsapp_call"), C7854tC2.a("whatsapp_send_file"), C7854tC2.a("send_screenshot"), C7854tC2.a("whatsapp_delete_message"));
    }

    public final ET2 f(boolean z) {
        return z ? this.c : this.b;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0015  */
    public final Object g(String str, long j, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        VT2 vt2;
        String strF;
        if (interfaceC4174fU instanceof VT2) {
            vt2 = (VT2) interfaceC4174fU;
            int i = vt2.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                vt2.U = i - Integer.MIN_VALUE;
            } else {
                vt2 = new VT2(this, interfaceC4174fU);
            }
        } else {
            vt2 = new VT2(this, interfaceC4174fU);
        }
        VT2 vt3 = vt2;
        Object objO = vt3.S;
        XU xu = XU.O;
        int i2 = vt3.U;
        if (i2 == 0) {
            Gg3.i(objO);
            FC1 fc1 = new FC1(1, null, str);
            C5779lT2 c5779lT2 = C5779lT2.W;
            vt3.R = str;
            vt3.U = 1;
            objO = Ki3.e0.O("whatsapp_call", j, fc1, c5779lT2, (496 & 16) != 0 ? C8823wp2.l0 : null, C8823wp2.m0, Ki3.f0, 1500L, QF2.W, vt3);
            if (objO == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = vt3.R;
            Gg3.i(objO);
        }
        C5911ly1 c5911ly1 = (C5911ly1) objO;
        EnumC5856lk2 enumC5856lk2 = (EnumC5856lk2) c5911ly1.O;
        String str2 = (String) c5911ly1.P;
        if (str2 == null) {
            str2 = "";
        }
        String strP0 = AbstractC5868ln2.p0(60, str2);
        int iOrdinal = enumC5856lk2.ordinal();
        if (iOrdinal != 0 && iOrdinal != 1) {
            if (iOrdinal == 2) {
                strF = AbstractC6079mb1.f("Call NAHI kiya — Boss ne '", str, "' ka naam nahi liya, wo PC / dusri Maya ki baat kar rahe hain (suna: \"", strP0, "\"). PC wali Maya se Boss ki baat = call_my_pc; dono Maya aapas me baat karein (duet) = duet_call_pc. Pakka na ho to Boss se poochho kya karna hai.");
            } else if (iOrdinal == 3) {
                strF = AbstractC6079mb1.f("Call NAHI kiya — Boss ne '", str, "' ka naam nahi liya, na call ki koi baat ki (suna: \"", strP0, "\"). Pehle unse poochho kisko call karna hai.");
            } else if (iOrdinal != 4) {
                throw new C6288nN();
            }
            File file = AbstractC3806e6.a;
            AbstractC3806e6.c("WHATSAPP call refused why=".concat(enumC5856lk2.name().toLowerCase(Locale.ROOT)));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("success", false);
            jSONObject.put("message", strF);
            if (!AbstractC8011tn2.o("needs_input")) {
                jSONObject.put("_reason", "needs_input");
            }
            return jSONObject.put("_words_gate", true);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(JSONObject jSONObject, boolean z, InterfaceC4174fU interfaceC4174fU) {
        YT2 yt2;
        String str;
        if (interfaceC4174fU instanceof YT2) {
            yt2 = (YT2) interfaceC4174fU;
            int i = yt2.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                yt2.U = i - Integer.MIN_VALUE;
            } else {
                yt2 = new YT2(this, interfaceC4174fU);
            }
        } else {
            yt2 = new YT2(this, interfaceC4174fU);
        }
        Object obj = yt2.S;
        XU xu = XU.O;
        int i2 = yt2.U;
        if (i2 == 0) {
            String strI = AbstractC7896tN0.i(obj, jSONObject, "name");
            if (!jSONObject.optBoolean("current_chat", false) && strI.length() > 0) {
                return strI;
            }
            if (!jSONObject.optBoolean("current_chat", false)) {
                if (strI.length() == 0) {
                    return null;
                }
                return strI;
            }
            ET2 et2F = f(z);
            yt2.R = strI;
            yt2.U = 1;
            Object objF = et2F.f(yt2);
            if (objF == xu) {
                return xu;
            }
            obj = objF;
            str = strI;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = yt2.R;
            Gg3.i(obj);
        }
        String str2 = (String) obj;
        if (str2 == null) {
            return str.length() != 0 ? str : null;
        }
        return str2;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0251 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:102:0x0252  */
    /* JADX WARN: Code duplicated, block: B:133:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:135:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:137:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:47:0x0126  */
    /* JADX WARN: Code duplicated, block: B:48:0x0134  */
    /* JADX WARN: Code duplicated, block: B:50:0x0138  */
    /* JADX WARN: Code duplicated, block: B:51:0x014a  */
    /* JADX WARN: Code duplicated, block: B:53:0x014e  */
    /* JADX WARN: Code duplicated, block: B:55:0x015a  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code duplicated, block: B:93:0x0225 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x0227  */
    /* JADX WARN: Code duplicated, block: B:96:0x022a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x022c  */
    /* JADX WARN: Code duplicated, block: B:98:0x022e  */
    public final Object i(JSONObject jSONObject, boolean z, InterfaceC4174fU interfaceC4174fU) {
        ZT2 zt2;
        QT2 qt2;
        int i;
        String strJ;
        boolean zOptBoolean;
        String strConcat;
        String str;
        List list;
        int i2;
        List list2;
        String str2;
        int i3;
        String str3;
        C7658sU2 c7658sU2;
        C7658sU2 c7658sU3;
        String str4;
        String str5;
        String str6;
        LT2 lt2;
        int iOrdinal;
        boolean z2;
        C7658sU2 c7658sU4;
        String str7;
        Object objD;
        String str8;
        String str9;
        String str10;
        String str11;
        C7658sU2 c7658sU5;
        if (interfaceC4174fU instanceof ZT2) {
            zt2 = (ZT2) interfaceC4174fU;
            int i4 = zt2.e0;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                zt2.e0 = i4 - Integer.MIN_VALUE;
            } else {
                zt2 = new ZT2(this, interfaceC4174fU);
            }
        } else {
            zt2 = new ZT2(this, interfaceC4174fU);
        }
        ZT2 zt3 = zt2;
        Object obj = zt3.c0;
        XU xu = XU.O;
        int i5 = zt3.e0;
        boolean z3 = false;
        if (i5 == 0) {
            Gg3.i(obj);
            qt2 = z ? this.e : this.d;
            String strJ2 = AbstractC0094Ax.j("name", jSONObject);
            if (strJ2.length() == 0) {
                return AbstractC0094Ax.r("success", "message", "Kis chat me se delete karna hai — naam batao?", false);
            }
            int iOptInt = jSONObject.optInt("count", 1);
            i = iOptInt < 1 ? 1 : iOptInt;
            strJ = AbstractC0094Ax.j("contains", jSONObject);
            zOptBoolean = jSONObject.optBoolean("is_group", false);
            boolean z4 = !AbstractC8011tn2.n(AbstractC5868ln2.s0(jSONObject.optString("scope")).toString(), "me");
            boolean zOptBoolean2 = jSONObject.optBoolean("confirmed", false);
            strConcat = "delete:".concat(strJ2);
            if (i > 20) {
                return AbstractC0094Ax.r("success", "message", "Ek baar me 20 se zyada message delete nahi karti — itne taps me galat message ja sakta hai. Thode-thode karke bolo.", false);
            }
            str = z4 ? "sabke liye (dono taraf se)" : "sirf tumhare phone se";
            if (!zOptBoolean2) {
                zt3.R = this;
                zt3.S = strJ2;
                zt3.T = strConcat;
                zt3.U = str;
                zt3.e0 = 1;
                Object objK = qt2.k(strJ2, zOptBoolean, i, strJ, z4, zt3);
                if (objK == xu) {
                    return xu;
                }
                c7658sU3 = this;
                str4 = strJ2;
                str5 = strConcat;
                str6 = str;
                obj = objK;
                lt2 = (LT2) obj;
                if (lt2 instanceof JT2) {
                    return c7658sU3.x(str5, (ArrayList) ((JT2) lt2).a, str4, str6, "");
                }
                if (lt2 instanceof KT2) {
                    c7658sU3.getClass();
                    return AbstractC0094Ax.r("success", "message", t((KT2) lt2, str4), false);
                }
                if (lt2 instanceof IT2) {
                    return AbstractC0094Ax.r("success", "message", "Delete ho gaya.", true);
                }
                throw new C6288nN();
            }
            synchronized (this.k) {
                list = (List) this.k.get(strConcat);
            }
            if (list == null) {
                K42 k42 = K42.a;
                long jCurrentTimeMillis = System.currentTimeMillis();
                synchronized (K42.b) {
                    try {
                        K42.m(jCurrentTimeMillis);
                        String strK = K42.k(strConcat);
                        Collection<H42> collectionValues = K42.c.values();
                        if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                            for (H42 h42 : collectionValues) {
                                if (AbstractC2894ag3.b(h42.b, strK) && AbstractC2894ag3.b(h42.d, Boolean.TRUE)) {
                                    z3 = true;
                                    break;
                                }
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return z3 ? AbstractC0094Ax.r("success", "message", this.n, true) : AbstractC0094Ax.r("success", "message", "CONFIRM_REQUIRED — maine pehle kuch dikhaya hi nahi tha, isliye kuch delete nahi kiya. Bina confirmed ke ye tool dobara call karo: main exact message padh ke sunaungi, phir 'haan' ke baad delete karungi.", true).put("_reason", "staged");
            }
            String strQ = AbstractC6552oM.Q(list, "\n", null, null, null, 62);
            K42 k43 = K42.a;
            zt3.R = this;
            zt3.S = qt2;
            zt3.T = strJ2;
            zt3.U = strJ;
            zt3.V = strConcat;
            zt3.W = str;
            zt3.X = list;
            zt3.Y = strQ;
            zt3.Z = i;
            zt3.b0 = zOptBoolean;
            zt3.a0 = z4 ? 1 : 0;
            i2 = 2;
            zt3.e0 = 2;
            Enum enumC = K42.a.c(strConcat, strQ, "whatsapp_delete_message", 1500L, (24 & 16) != 0, zt3);
            if (enumC == xu) {
                return xu;
            }
            list2 = list;
            str2 = strQ;
            i3 = z4 ? 1 : 0;
            str3 = strJ2;
            obj = enumC;
            c7658sU2 = this;
            iOrdinal = ((F42) obj).ordinal();
            if (iOrdinal != 1) {
                return AbstractC0094Ax.r("success", "message", K42.q(K42.a, strConcat, str2), true);
            }
            if (iOrdinal != i2) {
                return AbstractC0094Ax.r("success", "message", "CONFIRM_REQUIRED — abhi kuch delete NAHI kiya: preview ke baad user ki koi nayi baat mere paas abhi tak nahi pahunchi. Preview dobara mat padho; unke saaf 'haan' ke baad hi isi ke saath confirmed=true dobara call karo.", true).put("_reason", "staged");
            }
            if (iOrdinal != 3) {
                return AbstractC0094Ax.r("success", "message", "CONFIRM_REQUIRED — confirmation purani ho gayi, isliye kuch delete nahi kiya. Bina confirmed ke dobara call karo, main abhi ka message padh ke sunaungi.", true).put("_reason", "staged");
            }
            if (i3 != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            zt3.R = c7658sU2;
            zt3.S = str3;
            zt3.T = strConcat;
            zt3.U = str;
            zt3.V = str2;
            zt3.W = null;
            zt3.X = null;
            zt3.Y = null;
            zt3.Z = i3;
            zt3.e0 = 3;
            c7658sU4 = c7658sU2;
            boolean z5 = z2;
            str7 = str3;
            objD = qt2.d(str3, zOptBoolean, i, strJ, z5, list2, zt3);
            if (objD == xu) {
                return xu;
            }
            str8 = str7;
            obj = objD;
            str9 = str2;
            str10 = strConcat;
            str11 = str;
            c7658sU5 = c7658sU4;
        } else {
            if (i5 == 1) {
                String str12 = zt3.U;
                String str13 = zt3.T;
                String str14 = (String) zt3.S;
                C7658sU2 c7658sU6 = zt3.R;
                Gg3.i(obj);
                str6 = str12;
                str4 = str14;
                c7658sU3 = c7658sU6;
                str5 = str13;
                lt2 = (LT2) obj;
                if (lt2 instanceof JT2) {
                    return c7658sU3.x(str5, (ArrayList) ((JT2) lt2).a, str4, str6, "");
                }
                if (lt2 instanceof KT2) {
                    c7658sU3.getClass();
                    return AbstractC0094Ax.r("success", "message", t((KT2) lt2, str4), false);
                }
                if (lt2 instanceof IT2) {
                    return AbstractC0094Ax.r("success", "message", "Delete ho gaya.", true);
                }
                throw new C6288nN();
            }
            if (i5 == 2) {
                i3 = zt3.a0;
                boolean z6 = zt3.b0;
                i = zt3.Z;
                String str15 = zt3.Y;
                List list3 = zt3.X;
                String str16 = zt3.W;
                String str17 = zt3.V;
                String str18 = zt3.U;
                String str19 = zt3.T;
                QT2 qt3 = (QT2) zt3.S;
                C7658sU2 c7658sU7 = zt3.R;
                Gg3.i(obj);
                str2 = str15;
                list2 = list3;
                c7658sU2 = c7658sU7;
                strConcat = str17;
                strJ = str18;
                i2 = 2;
                str = str16;
                str3 = str19;
                zOptBoolean = z6;
                qt2 = qt3;
                iOrdinal = ((F42) obj).ordinal();
                if (iOrdinal != 1) {
                    return AbstractC0094Ax.r("success", "message", K42.q(K42.a, strConcat, str2), true);
                }
                if (iOrdinal != i2) {
                    return AbstractC0094Ax.r("success", "message", "CONFIRM_REQUIRED — abhi kuch delete NAHI kiya: preview ke baad user ki koi nayi baat mere paas abhi tak nahi pahunchi. Preview dobara mat padho; unke saaf 'haan' ke baad hi isi ke saath confirmed=true dobara call karo.", true).put("_reason", "staged");
                }
                if (iOrdinal != 3) {
                    return AbstractC0094Ax.r("success", "message", "CONFIRM_REQUIRED — confirmation purani ho gayi, isliye kuch delete nahi kiya. Bina confirmed ke dobara call karo, main abhi ka message padh ke sunaungi.", true).put("_reason", "staged");
                }
                if (i3 != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zt3.R = c7658sU2;
                zt3.S = str3;
                zt3.T = strConcat;
                zt3.U = str;
                zt3.V = str2;
                zt3.W = null;
                zt3.X = null;
                zt3.Y = null;
                zt3.Z = i3;
                zt3.e0 = 3;
                c7658sU4 = c7658sU2;
                boolean z7 = z2;
                str7 = str3;
                objD = qt2.d(str3, zOptBoolean, i, strJ, z7, list2, zt3);
                if (objD == xu) {
                    return xu;
                }
                str8 = str7;
                obj = objD;
                str9 = str2;
                str10 = strConcat;
                str11 = str;
                c7658sU5 = c7658sU4;
            } else {
                if (i5 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i3 = zt3.Z;
                str9 = zt3.V;
                String str20 = zt3.U;
                str10 = zt3.T;
                String str21 = (String) zt3.S;
                C7658sU2 c7658sU8 = zt3.R;
                Gg3.i(obj);
                str11 = str20;
                c7658sU5 = c7658sU8;
                str8 = str21;
            }
        }
        LT2 lt3 = (LT2) obj;
        if (lt3 instanceof IT2) {
            synchronized (c7658sU5.k) {
                c7658sU5.k.remove(str10);
            }
            K42 k44 = K42.a;
            K42.n(str10, str9, true);
            return AbstractC0094Ax.r("success", "message", NK.h(AbstractC1329Mu.l("Delete kar diya — '", ((IT2) lt3).a.size(), str8, "' ki chat se ", " message "), i3 != 0 ? "sabke liye hata diye" : "tumhare phone se hata diye", ". Check bhi kar liya hai ki wo ab chat me nahi hai."), true);
        }
        if (lt3 instanceof JT2) {
            return c7658sU5.x(str10, (ArrayList) ((JT2) lt3).a, str8, str11, "Beech me chat me kuch naya aa gaya, isliye maine kuch delete NAHI kiya. ");
        }
        if (!(lt3 instanceof KT2)) {
            throw new C6288nN();
        }
        synchronized (c7658sU5.k) {
            c7658sU5.k.remove(str10);
        }
        K42 k45 = K42.a;
        K42.n(str10, str9, false);
        return AbstractC0094Ax.r("success", "message", t((KT2) lt3, str8), false);
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n(InterfaceC4174fU interfaceC4174fU, String str, String str2, String str3, String str4, boolean z) throws JSONException {
        C3107bU2 c3107bU2;
        C7658sU2 c7658sU2;
        String str5;
        int iIntValue;
        if (interfaceC4174fU instanceof C3107bU2) {
            c3107bU2 = (C3107bU2) interfaceC4174fU;
            int i = c3107bU2.Y;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3107bU2.Y = i - Integer.MIN_VALUE;
            } else {
                c3107bU2 = new C3107bU2(this, interfaceC4174fU);
            }
        } else {
            c3107bU2 = new C3107bU2(this, interfaceC4174fU);
        }
        Object objC = c3107bU2.W;
        Object obj = XU.O;
        int i2 = c3107bU2.Y;
        if (i2 == 0) {
            Gg3.i(objC);
            if (z) {
                K42 k42 = K42.a;
                c3107bU2.R = this;
                c3107bU2.S = str;
                c3107bU2.T = str2;
                c3107bU2.U = str3;
                c3107bU2.V = z;
                c3107bU2.Y = 1;
                objC = K42.a.c(str, str2, str4, 1500L, (24 & 16) != 0, c3107bU2);
                if (objC == obj) {
                    return obj;
                }
                c7658sU2 = this;
            }
            K42.o(K42.a, str, str2, true, 4);
            if (z) {
                str5 = "(confirmed=true aaya tha, par user ne ye exact text pehle suna hi nahi — ya to pehli call thi, ya text badal gaya, ya preview purana ho gaya — isliye rok diya.)";
            } else {
                str5 = "";
            }
            return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.i(str2, "\n\nYe user ko sunao aur poochho \"bhej dun?\". Saaf 'haan' ke baad wahi tool dobara call karo — same text ke saath aur confirmed=true. ", str5, AbstractC0094Ax.n("CONFIRM_REQUIRED — '", str, "' ek GROUP hai, isliye maine abhi kuch bheja NAHI hai. ", str3, ":\n\n")), true).put("_reason", "staged");
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        z = c3107bU2.V;
        str3 = c3107bU2.U;
        str2 = c3107bU2.T;
        str = c3107bU2.S;
        c7658sU2 = c3107bU2.R;
        Gg3.i(objC);
        int iOrdinal = ((F42) objC).ordinal();
        if (iOrdinal == 0) {
            AbstractC3806e6.c("WA gate confirm opened");
            return null;
        }
        if (iOrdinal == 1) {
            AbstractC3806e6.c("WA gate confirm used");
            return AbstractC0094Ax.r("success", "message", K42.q(K42.a, str, str2), true);
        }
        if (iOrdinal != 2) {
            if (iOrdinal == 3) {
                AbstractC3806e6.c("WA gate confirm not-staged");
            }
            K42.o(K42.a, str, str2, true, 4);
            if (z) {
                str5 = "(confirmed=true aaya tha, par user ne ye exact text pehle suna hi nahi — ya to pehli call thi, ya text badal gaya, ya preview purana ho gaya — isliye rok diya.)";
            } else {
                str5 = "";
            }
            return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.i(str2, "\n\nYe user ko sunao aur poochho \"bhej dun?\". Saaf 'haan' ke baad wahi tool dobara call karo — same text ke saath aur confirmed=true. ", str5, AbstractC0094Ax.n("CONFIRM_REQUIRED — '", str, "' ek GROUP hai, isliye maine abhi kuch bheja NAHI hai. ", str3, ":\n\n")), true).put("_reason", "staged");
        }
        ZS1 zs1 = c7658sU2.m;
        K42 k43 = K42.a;
        String strH = K42.h(str, str2);
        long j = C4133fJ2.b.get();
        synchronized (zs1) {
            try {
                if (j != zs1.a) {
                    zs1.b.clear();
                    zs1.a = j;
                }
                Integer num = (Integer) zs1.b.get(strH);
                if (num == null) {
                    num = 0;
                }
                iIntValue = num.intValue() + 1;
                zs1.b.put(strH, Integer.valueOf(iIntValue));
            } catch (Throwable th) {
                throw th;
            }
        }
        File file = AbstractC3806e6.a;
        AbstractC3806e6.c("WA gate confirm early n=" + iIntValue);
        return AbstractC0094Ax.r("success", "message", AbstractC1258Mc0.j("CONFIRM_REQUIRED — '", str, "' GROUP me abhi kuch bheja NAHI: preview ke baad user ki koi nayi baat abhi tak mere paas nahi pahunchi. Preview dobara mat padho. ", iIntValue <= 1 ? "Agar user ne saaf 'haan' bol diya hai to isi text ke saath ek hi baar aur confirmed=true call karo; nahi bola to unke jawab ka intezaar karo." : "Ab dobara call mat karo: user ke jawab ka intezaar karo, unke 'haan' ke baad hi confirmed=true."), true);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object o(String str, InterfaceC4174fU interfaceC4174fU) {
        C3374cU2 c3374cU2;
        if (interfaceC4174fU instanceof C3374cU2) {
            c3374cU2 = (C3374cU2) interfaceC4174fU;
            int i = c3374cU2.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3374cU2.T = i - Integer.MIN_VALUE;
            } else {
                c3374cU2 = new C3374cU2(this, interfaceC4174fU);
            }
        } else {
            c3374cU2 = new C3374cU2(this, interfaceC4174fU);
        }
        Object obj = c3374cU2.R;
        XU xu = XU.O;
        int i2 = c3374cU2.T;
        UG2 ug2 = UG2.a;
        if (i2 == 0) {
            Gg3.i(obj);
            if (str != null && AbstractC8011tn2.u(str, "com.whatsapp", false)) {
                return ug2;
            }
            c3374cU2.getClass();
            c3374cU2.T = 1;
            if (R03.b(1500L, c3374cU2) == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        try {
            C3775e c3775e = C3775e.a;
            MayaAccessibilityService mayaAccessibilityService = MayaAccessibilityService.V;
            MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.V;
            if (mayaAccessibilityService2 != null) {
                mayaAccessibilityService2.performGlobalAction(2);
            }
        } catch (Throwable unused) {
        }
        return ug2;
    }

    public final Object p(InterfaceC4174fU interfaceC4174fU, String str, boolean z) {
        return !z ? AbstractC5030if3.h(AbstractC5651l00.b, new C3642dU2(this, str, null), interfaceC4174fU) : Boolean.TRUE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object s(InterfaceC4174fU interfaceC4174fU, String str, boolean z) throws JSONException {
        C3909eU2 c3909eU2;
        C7658sU2 c7658sU2;
        List listM0;
        if (interfaceC4174fU instanceof C3909eU2) {
            c3909eU2 = (C3909eU2) interfaceC4174fU;
            int i = c3909eU2.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3909eU2.U = i - Integer.MIN_VALUE;
            } else {
                c3909eU2 = new C3909eU2(this, interfaceC4174fU);
            }
        } else {
            c3909eU2 = new C3909eU2(this, interfaceC4174fU);
        }
        Object objH = c3909eU2.S;
        XU xu = XU.O;
        int i2 = c3909eU2.U;
        if (i2 == 0) {
            Gg3.i(objH);
            InterfaceC0139Bi0 interfaceC0139Bi0 = MayaNotificationListener.O;
            C7324rE0.t(this.a);
            int i3 = 0;
            if (AbstractC8011tn2.o(str)) {
                if (!C7324rE0.z(this.a)) {
                    return l(1);
                }
                C8791wi c8791wi = MayaNotificationListener.U;
                synchronized (c8791wi) {
                    listM0 = AbstractC6552oM.m0(10, c8791wi);
                }
                if (listM0.isEmpty()) {
                    boolean zA = C7324rE0.A(this.a);
                    boolean z2 = MayaNotificationListener.a0 && MayaNotificationListener.Z != null;
                    boolean z3 = MayaNotificationListener.b0 > 0 && System.currentTimeMillis() - MayaNotificationListener.b0 <= 21600000;
                    if (!zA) {
                        i3 = 1;
                    } else if (!z2) {
                        i3 = 2;
                    } else if (z3) {
                        i3 = 3;
                    }
                    if (i3 != 0) {
                        return l(i3);
                    }
                }
                return AbstractC0094Ax.r("success", "message", C7324rE0.u(listM0), true);
            }
            List listD = C7324rE0.D(10, str);
            if (!listD.isEmpty()) {
                return AbstractC0094Ax.r("success", "message", C7324rE0.u(listD), true);
            }
            if (!AbstractC4510gi3.j(this.a)) {
                AbstractC3806e6.c("WA read locked cached=0");
                JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "Phone lock hai aur notification me '" + str + "' ka koi naya message nahi hai, isliye chat khol ke padh nahi payi — kuch padha NAHI. User se kaho phone unlock karke bolein.", false);
                if (!AbstractC8011tn2.o("needs_input")) {
                    jSONObjectR.put("_reason", "needs_input");
                }
                return jSONObjectR;
            }
            ET2 et2F = f(z);
            c3909eU2.R = this;
            c3909eU2.U = 1;
            objH = et2F.H(str, c3909eU2);
            if (objH == xu) {
                return xu;
            }
            c7658sU2 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c7658sU2 = c3909eU2.R;
            Gg3.i(objH);
        }
        c7658sU2.getClass();
        return r((TS2) objH);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:102:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:104:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:108:0x0319 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:56:0x017e  */
    /* JADX WARN: Code duplicated, block: B:59:0x0192  */
    /* JADX WARN: Code duplicated, block: B:61:0x0196  */
    /* JADX WARN: Code duplicated, block: B:74:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:76:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:80:0x0220  */
    /* JADX WARN: Code duplicated, block: B:82:0x0228  */
    /* JADX WARN: Code duplicated, block: B:85:0x0241 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:86:0x0242  */
    /* JADX WARN: Code duplicated, block: B:89:0x0258  */
    /* JADX WARN: Code duplicated, block: B:8:0x0022  */
    /* JADX WARN: Code duplicated, block: B:93:0x0263  */
    /* JADX WARN: Code duplicated, block: B:96:0x0272  */
    /* JADX WARN: Code duplicated, block: B:98:0x02a0 A[RETURN] */
    public final Object u(String str, String str2, String str3, String str4, String str5, boolean z, boolean z2, boolean z3, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C4177fU2 c4177fU2;
        C1704Qj2 c1704Qj2;
        Uri uri;
        C1704Qj2 c1704Qj3;
        String str6;
        Object objH;
        C7658sU2 c7658sU2;
        C7658sU2 c7658sU3;
        String str7;
        C9036xd1 c9036xd1;
        JSONObject jSONObjectR;
        Object objP;
        boolean z4;
        boolean z5;
        boolean z6;
        C7658sU2 c7658sU4;
        String str8;
        String str9;
        C9036xd1 c9036xd2;
        C9036xd1 c9036xd3;
        JSONObject jSONObjectR2;
        boolean zBooleanValue;
        String lastPathSegment;
        String strE;
        JSONObject jSONObject;
        String str10 = str;
        String str11 = str5;
        boolean z7 = z;
        boolean z8 = z2;
        boolean z9 = z3;
        if (interfaceC4174fU instanceof C4177fU2) {
            c4177fU2 = (C4177fU2) interfaceC4174fU;
            int i = c4177fU2.c0;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4177fU2.c0 = i - Integer.MIN_VALUE;
            } else {
                c4177fU2 = new C4177fU2(this, interfaceC4174fU);
            }
        } else {
            c4177fU2 = new C4177fU2(this, interfaceC4174fU);
        }
        C4177fU2 c4177fU3 = c4177fU2;
        Object objN = c4177fU3.a0;
        XU xu = XU.O;
        int i2 = c4177fU3.c0;
        C1704Qj2 c1704Qj4 = q;
        if (i2 == 0) {
            Gg3.i(objN);
            if (!this.f.d()) {
                JSONObject jSONObjectR3 = AbstractC0094Ax.r("success", "message", "Gallery/files ki permission OFF hai (Maya app ki Settings → Advanced → Permissions → 'Gallery aur files' → Allow karo), phir bhej dungi 🥺.", false);
                if (!AbstractC8011tn2.o("needs_permission")) {
                    jSONObjectR3.put("_reason", "needs_permission");
                }
                return jSONObjectR3;
            }
            String string = AbstractC5868ln2.s0(str2).toString();
            if (string.length() == 0) {
                string = AbstractC5868ln2.s0(str3).toString();
                if (!AbstractC6089md1.c(string)) {
                    string = null;
                }
                if (string == null) {
                    string = "";
                }
            }
            if (string.length() <= 0) {
                if (z8 && q(str3)) {
                    c1704Qj2 = c1704Qj4;
                    uri = (Uri) C1704Qj2.b(c1704Qj2, str10);
                } else {
                    c1704Qj2 = c1704Qj4;
                    uri = null;
                }
                ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
                c1704Qj3 = c1704Qj2;
                C4981iU2 c4981iU2 = new C4981iU2(uri, this, str3, str4, null);
                c4177fU3.R = this;
                c4177fU3.S = str10;
                str6 = str3;
                c4177fU3.T = str6;
                c4177fU3.U = str11;
                c4177fU3.W = z7;
                c4177fU3.X = z8;
                c4177fU3.Y = z9;
                c4177fU3.c0 = 2;
                objH = AbstractC5030if3.h(executorC8203uX, c4981iU2, c4177fU3);
                if (objH == xu) {
                    return xu;
                }
                c7658sU2 = this;
                c9036xd3 = (C9036xd1) objH;
                if (c9036xd3 == null) {
                    if (AbstractC8011tn2.o(str6)) {
                        str6 = "recent";
                    }
                    jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Bhejne ke liye '" + ((Object) str6) + "' jaisa kuch nahi mila — kuch bheja NAHI.", false);
                    if (!AbstractC8011tn2.o(r15)) {
                        jSONObjectR2.put("_reason", "not_found");
                    }
                    return jSONObjectR2;
                }
                c9036xd1 = c9036xd3;
                c7658sU3 = c7658sU2;
                c4177fU3.R = c7658sU3;
                c4177fU3.S = str10;
                c4177fU3.T = str11;
                c4177fU3.U = c9036xd1;
                c4177fU3.W = z7;
                c4177fU3.X = z8;
                c4177fU3.Y = z9;
                c4177fU3.c0 = 3;
                objP = c7658sU3.p(c4177fU3, str10, z7);
                if (objP == xu) {
                    return xu;
                }
                z4 = z7;
                z5 = z8;
                z6 = z9;
                c7658sU4 = c7658sU3;
                str8 = str10;
                str9 = str11;
                c9036xd2 = c9036xd1;
                objN = objP;
                zBooleanValue = ((Boolean) objN).booleanValue();
                lastPathSegment = c9036xd2.b.getLastPathSegment();
                if (lastPathSegment == null) {
                    lastPathSegment = c9036xd2.d;
                }
                strE = AbstractC6079mb1.e("file: ", lastPathSegment, AbstractC8011tn2.o(str9) ? "" : "\ncaption: ".concat(str9));
                if (zBooleanValue) {
                    c4177fU3.R = c7658sU4;
                    c4177fU3.S = str8;
                    c4177fU3.T = str9;
                    c4177fU3.U = c9036xd2;
                    c4177fU3.V = strE;
                    c4177fU3.W = z4;
                    c4177fU3.X = z5;
                    c4177fU3.Y = z6;
                    c4177fU3.Z = zBooleanValue;
                    c4177fU3.c0 = 4;
                    objN = c7658sU4.n(c4177fU3, str8, strE, "Ye file jayegi", "whatsapp_send_file", z5);
                    if (objN == xu) {
                        return xu;
                    }
                    jSONObject = (JSONObject) objN;
                    if (jSONObject != null) {
                        if (z5) {
                            c7658sU4.getClass();
                            C1704Qj2.e(c1704Qj3, str8, c9036xd2.b);
                        } else {
                            c7658sU4.getClass();
                            C1704Qj2.e(c1704Qj3, str8, c9036xd2.b);
                        }
                        return jSONObject;
                    }
                }
                String str12 = str8;
                String strJ = AbstractC1258Mc0.j("file\u0001", AbstractC5868ln2.s0(str12).toString().toLowerCase(Locale.ROOT), "\u0001", AbstractC5868ln2.s0(c9036xd2.b.toString()).toString());
                CQ1 cq1 = c7658sU4.j;
                C4445gU2 c4445gU2 = new C4445gU2(c7658sU4, strJ, str12, z6, c9036xd2, str9, z4, zBooleanValue, strE, null);
                c4177fU3.R = null;
                c4177fU3.S = null;
                c4177fU3.T = null;
                c4177fU3.U = null;
                c4177fU3.V = null;
                c4177fU3.c0 = 5;
                objN = c7658sU4.w(cq1, strJ, "file", c4445gU2, c4177fU3);
                if (objN == xu) {
                    return xu;
                }
            } else {
                if (AbstractC6089md1.b(string)) {
                    JSONObject jSONObjectR4 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Ye file Termux ke private folder me hai (", string, ") — wahan se na main utha sakti hoon na WhatsApp. Pehle termux_run se use phone ki storage me copy karo (jaise: cp <file> /sdcard/Maya/), phir us naye path ke saath ye tool dobara call karo. Abhi kuch bheja NAHI."), false);
                    if (!AbstractC8011tn2.o("blocked_by_os")) {
                        jSONObjectR4.put("_reason", "blocked_by_os");
                    }
                    return jSONObjectR4;
                }
                ExecutorC8203uX executorC8203uX2 = AbstractC5651l00.b;
                C4713hU2 c4713hU2 = new C4713hU2(this, string, null);
                c4177fU3.R = this;
                c4177fU3.S = str10;
                c4177fU3.T = str11;
                c4177fU3.U = string;
                c4177fU3.W = z7;
                c4177fU3.X = z8;
                c4177fU3.Y = z9;
                c4177fU3.c0 = 1;
                Object objH2 = AbstractC5030if3.h(executorC8203uX2, c4713hU2, c4177fU3);
                if (objH2 == xu) {
                    return xu;
                }
                c7658sU3 = this;
                str7 = string;
                objN = objH2;
                c9036xd1 = (C9036xd1) objN;
                if (c9036xd1 == null) {
                    jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Is path pe koi file nahi mili: ", str7, " — kuch bheja NAHI. Path ek baar check karo (find_files se, ya Termux me ls se), ya file ka naam query me do."), false);
                    if (!AbstractC8011tn2.o("not_found")) {
                        jSONObjectR.put("_reason", "not_found");
                    }
                    return jSONObjectR;
                }
                c1704Qj3 = c1704Qj4;
                c4177fU3.R = c7658sU3;
                c4177fU3.S = str10;
                c4177fU3.T = str11;
                c4177fU3.U = c9036xd1;
                c4177fU3.W = z7;
                c4177fU3.X = z8;
                c4177fU3.Y = z9;
                c4177fU3.c0 = 3;
                objP = c7658sU3.p(c4177fU3, str10, z7);
                if (objP == xu) {
                    return xu;
                }
                z4 = z7;
                z5 = z8;
                z6 = z9;
                c7658sU4 = c7658sU3;
                str8 = str10;
                str9 = str11;
                c9036xd2 = c9036xd1;
                objN = objP;
                zBooleanValue = ((Boolean) objN).booleanValue();
                lastPathSegment = c9036xd2.b.getLastPathSegment();
                if (lastPathSegment == null) {
                    lastPathSegment = c9036xd2.d;
                }
                strE = AbstractC6079mb1.e("file: ", lastPathSegment, AbstractC8011tn2.o(str9) ? "" : "\ncaption: ".concat(str9));
                if (zBooleanValue) {
                    c4177fU3.R = c7658sU4;
                    c4177fU3.S = str8;
                    c4177fU3.T = str9;
                    c4177fU3.U = c9036xd2;
                    c4177fU3.V = strE;
                    c4177fU3.W = z4;
                    c4177fU3.X = z5;
                    c4177fU3.Y = z6;
                    c4177fU3.Z = zBooleanValue;
                    c4177fU3.c0 = 4;
                    objN = c7658sU4.n(c4177fU3, str8, strE, "Ye file jayegi", "whatsapp_send_file", z5);
                    if (objN == xu) {
                        return xu;
                    }
                    jSONObject = (JSONObject) objN;
                    if (jSONObject != null) {
                        if (z5) {
                            c7658sU4.getClass();
                            C1704Qj2.e(c1704Qj3, str8, c9036xd2.b);
                        } else {
                            c7658sU4.getClass();
                            C1704Qj2.e(c1704Qj3, str8, c9036xd2.b);
                        }
                        return jSONObject;
                    }
                }
                String str13 = str8;
                String strJ2 = AbstractC1258Mc0.j("file\u0001", AbstractC5868ln2.s0(str13).toString().toLowerCase(Locale.ROOT), "\u0001", AbstractC5868ln2.s0(c9036xd2.b.toString()).toString());
                CQ1 cq2 = c7658sU4.j;
                C4445gU2 c4445gU3 = new C4445gU2(c7658sU4, strJ2, str13, z6, c9036xd2, str9, z4, zBooleanValue, strE, null);
                c4177fU3.R = null;
                c4177fU3.S = null;
                c4177fU3.T = null;
                c4177fU3.U = null;
                c4177fU3.V = null;
                c4177fU3.c0 = 5;
                objN = c7658sU4.w(cq2, strJ2, "file", c4445gU3, c4177fU3);
                if (objN == xu) {
                    return xu;
                }
            }
        } else if (i2 == 1) {
            boolean z10 = c4177fU3.Y;
            boolean z11 = c4177fU3.X;
            boolean z12 = c4177fU3.W;
            String str14 = (String) c4177fU3.U;
            String str15 = c4177fU3.T;
            String str16 = c4177fU3.S;
            C7658sU2 c7658sU5 = c4177fU3.R;
            Gg3.i(objN);
            z9 = z10;
            str7 = str14;
            str11 = str15;
            z7 = z12;
            str10 = str16;
            z8 = z11;
            c7658sU3 = c7658sU5;
            c9036xd1 = (C9036xd1) objN;
            if (c9036xd1 == null) {
                jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Is path pe koi file nahi mili: ", str7, " — kuch bheja NAHI. Path ek baar check karo (find_files se, ya Termux me ls se), ya file ka naam query me do."), false);
                if (!AbstractC8011tn2.o("not_found")) {
                    jSONObjectR.put("_reason", "not_found");
                }
                return jSONObjectR;
            }
            c1704Qj3 = c1704Qj4;
            c4177fU3.R = c7658sU3;
            c4177fU3.S = str10;
            c4177fU3.T = str11;
            c4177fU3.U = c9036xd1;
            c4177fU3.W = z7;
            c4177fU3.X = z8;
            c4177fU3.Y = z9;
            c4177fU3.c0 = 3;
            objP = c7658sU3.p(c4177fU3, str10, z7);
            if (objP == xu) {
                return xu;
            }
            z4 = z7;
            z5 = z8;
            z6 = z9;
            c7658sU4 = c7658sU3;
            str8 = str10;
            str9 = str11;
            c9036xd2 = c9036xd1;
            objN = objP;
            zBooleanValue = ((Boolean) objN).booleanValue();
            lastPathSegment = c9036xd2.b.getLastPathSegment();
            if (lastPathSegment == null) {
                lastPathSegment = c9036xd2.d;
            }
            strE = AbstractC6079mb1.e("file: ", lastPathSegment, AbstractC8011tn2.o(str9) ? "" : "\ncaption: ".concat(str9));
            if (zBooleanValue) {
                c4177fU3.R = c7658sU4;
                c4177fU3.S = str8;
                c4177fU3.T = str9;
                c4177fU3.U = c9036xd2;
                c4177fU3.V = strE;
                c4177fU3.W = z4;
                c4177fU3.X = z5;
                c4177fU3.Y = z6;
                c4177fU3.Z = zBooleanValue;
                c4177fU3.c0 = 4;
                objN = c7658sU4.n(c4177fU3, str8, strE, "Ye file jayegi", "whatsapp_send_file", z5);
                if (objN == xu) {
                    return xu;
                }
                jSONObject = (JSONObject) objN;
                if (jSONObject != null) {
                    if (z5) {
                        c7658sU4.getClass();
                        C1704Qj2.e(c1704Qj3, str8, c9036xd2.b);
                    } else {
                        c7658sU4.getClass();
                        C1704Qj2.e(c1704Qj3, str8, c9036xd2.b);
                    }
                    return jSONObject;
                }
            }
            String str17 = str8;
            String strJ3 = AbstractC1258Mc0.j("file\u0001", AbstractC5868ln2.s0(str17).toString().toLowerCase(Locale.ROOT), "\u0001", AbstractC5868ln2.s0(c9036xd2.b.toString()).toString());
            CQ1 cq3 = c7658sU4.j;
            C4445gU2 c4445gU4 = new C4445gU2(c7658sU4, strJ3, str17, z6, c9036xd2, str9, z4, zBooleanValue, strE, null);
            c4177fU3.R = null;
            c4177fU3.S = null;
            c4177fU3.T = null;
            c4177fU3.U = null;
            c4177fU3.V = null;
            c4177fU3.c0 = 5;
            objN = c7658sU4.w(cq3, strJ3, "file", c4445gU4, c4177fU3);
            if (objN == xu) {
                return xu;
            }
        } else if (i2 == 2) {
            boolean z13 = c4177fU3.Y;
            boolean z14 = c4177fU3.X;
            boolean z15 = c4177fU3.W;
            String str18 = (String) c4177fU3.U;
            String str19 = c4177fU3.T;
            str10 = c4177fU3.S;
            C7658sU2 c7658sU6 = c4177fU3.R;
            Gg3.i(objN);
            c7658sU2 = c7658sU6;
            str11 = str18;
            c1704Qj3 = c1704Qj4;
            z9 = z13;
            objH = objN;
            str6 = str19;
            z8 = z14;
            z7 = z15;
            c9036xd3 = (C9036xd1) objH;
            if (c9036xd3 == null) {
                if (AbstractC8011tn2.o(str6)) {
                    str6 = "recent";
                }
                jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Bhejne ke liye '" + ((Object) str6) + "' jaisa kuch nahi mila — kuch bheja NAHI.", false);
                if (!AbstractC8011tn2.o(r15)) {
                    jSONObjectR2.put("_reason", "not_found");
                }
                return jSONObjectR2;
            }
            c9036xd1 = c9036xd3;
            c7658sU3 = c7658sU2;
            c4177fU3.R = c7658sU3;
            c4177fU3.S = str10;
            c4177fU3.T = str11;
            c4177fU3.U = c9036xd1;
            c4177fU3.W = z7;
            c4177fU3.X = z8;
            c4177fU3.Y = z9;
            c4177fU3.c0 = 3;
            objP = c7658sU3.p(c4177fU3, str10, z7);
            if (objP == xu) {
                return xu;
            }
            z4 = z7;
            z5 = z8;
            z6 = z9;
            c7658sU4 = c7658sU3;
            str8 = str10;
            str9 = str11;
            c9036xd2 = c9036xd1;
            objN = objP;
            zBooleanValue = ((Boolean) objN).booleanValue();
            lastPathSegment = c9036xd2.b.getLastPathSegment();
            if (lastPathSegment == null) {
                lastPathSegment = c9036xd2.d;
            }
            strE = AbstractC6079mb1.e("file: ", lastPathSegment, AbstractC8011tn2.o(str9) ? "" : "\ncaption: ".concat(str9));
            if (zBooleanValue) {
                c4177fU3.R = c7658sU4;
                c4177fU3.S = str8;
                c4177fU3.T = str9;
                c4177fU3.U = c9036xd2;
                c4177fU3.V = strE;
                c4177fU3.W = z4;
                c4177fU3.X = z5;
                c4177fU3.Y = z6;
                c4177fU3.Z = zBooleanValue;
                c4177fU3.c0 = 4;
                objN = c7658sU4.n(c4177fU3, str8, strE, "Ye file jayegi", "whatsapp_send_file", z5);
                if (objN == xu) {
                    return xu;
                }
                jSONObject = (JSONObject) objN;
                if (jSONObject != null) {
                    if (z5) {
                        c7658sU4.getClass();
                        C1704Qj2.e(c1704Qj3, str8, c9036xd2.b);
                    } else {
                        c7658sU4.getClass();
                        C1704Qj2.e(c1704Qj3, str8, c9036xd2.b);
                    }
                    return jSONObject;
                }
            }
            String str110 = str8;
            String strJ4 = AbstractC1258Mc0.j("file\u0001", AbstractC5868ln2.s0(str110).toString().toLowerCase(Locale.ROOT), "\u0001", AbstractC5868ln2.s0(c9036xd2.b.toString()).toString());
            CQ1 cq4 = c7658sU4.j;
            C4445gU2 c4445gU5 = new C4445gU2(c7658sU4, strJ4, str110, z6, c9036xd2, str9, z4, zBooleanValue, strE, null);
            c4177fU3.R = null;
            c4177fU3.S = null;
            c4177fU3.T = null;
            c4177fU3.U = null;
            c4177fU3.V = null;
            c4177fU3.c0 = 5;
            objN = c7658sU4.w(cq4, strJ4, "file", c4445gU5, c4177fU3);
            if (objN == xu) {
                return xu;
            }
        } else if (i2 == 3) {
            boolean z16 = c4177fU3.Y;
            boolean z17 = c4177fU3.X;
            boolean z18 = c4177fU3.W;
            C9036xd1 c9036xd4 = (C9036xd1) c4177fU3.U;
            String str20 = c4177fU3.T;
            String str21 = c4177fU3.S;
            C7658sU2 c7658sU7 = c4177fU3.R;
            Gg3.i(objN);
            c9036xd2 = c9036xd4;
            c7658sU4 = c7658sU7;
            c1704Qj3 = c1704Qj4;
            z4 = z18;
            str8 = str21;
            z5 = z17;
            str9 = str20;
            z6 = z16;
            zBooleanValue = ((Boolean) objN).booleanValue();
            lastPathSegment = c9036xd2.b.getLastPathSegment();
            if (lastPathSegment == null) {
                lastPathSegment = c9036xd2.d;
            }
            strE = AbstractC6079mb1.e("file: ", lastPathSegment, AbstractC8011tn2.o(str9) ? "" : "\ncaption: ".concat(str9));
            if (zBooleanValue) {
                c4177fU3.R = c7658sU4;
                c4177fU3.S = str8;
                c4177fU3.T = str9;
                c4177fU3.U = c9036xd2;
                c4177fU3.V = strE;
                c4177fU3.W = z4;
                c4177fU3.X = z5;
                c4177fU3.Y = z6;
                c4177fU3.Z = zBooleanValue;
                c4177fU3.c0 = 4;
                objN = c7658sU4.n(c4177fU3, str8, strE, "Ye file jayegi", "whatsapp_send_file", z5);
                if (objN == xu) {
                    return xu;
                }
                jSONObject = (JSONObject) objN;
                if (jSONObject != null) {
                    if (z5) {
                        c7658sU4.getClass();
                        C1704Qj2.e(c1704Qj3, str8, c9036xd2.b);
                    } else {
                        c7658sU4.getClass();
                        C1704Qj2.e(c1704Qj3, str8, c9036xd2.b);
                    }
                    return jSONObject;
                }
            }
            String str111 = str8;
            String strJ5 = AbstractC1258Mc0.j("file\u0001", AbstractC5868ln2.s0(str111).toString().toLowerCase(Locale.ROOT), "\u0001", AbstractC5868ln2.s0(c9036xd2.b.toString()).toString());
            CQ1 cq5 = c7658sU4.j;
            C4445gU2 c4445gU6 = new C4445gU2(c7658sU4, strJ5, str111, z6, c9036xd2, str9, z4, zBooleanValue, strE, null);
            c4177fU3.R = null;
            c4177fU3.S = null;
            c4177fU3.T = null;
            c4177fU3.U = null;
            c4177fU3.V = null;
            c4177fU3.c0 = 5;
            objN = c7658sU4.w(cq5, strJ5, "file", c4445gU6, c4177fU3);
            if (objN == xu) {
                return xu;
            }
        } else if (i2 == 4) {
            zBooleanValue = c4177fU3.Z;
            z6 = c4177fU3.Y;
            z5 = c4177fU3.X;
            z4 = c4177fU3.W;
            strE = c4177fU3.V;
            c9036xd2 = (C9036xd1) c4177fU3.U;
            str9 = c4177fU3.T;
            str8 = c4177fU3.S;
            c7658sU4 = c4177fU3.R;
            Gg3.i(objN);
            c1704Qj3 = c1704Qj4;
            jSONObject = (JSONObject) objN;
            if (jSONObject != null) {
                if (z5 || K42.f(str8, strE)) {
                    c7658sU4.getClass();
                    C1704Qj2.e(c1704Qj3, str8, c9036xd2.b);
                }
                return jSONObject;
            }
            String str112 = str8;
            String strJ6 = AbstractC1258Mc0.j("file\u0001", AbstractC5868ln2.s0(str112).toString().toLowerCase(Locale.ROOT), "\u0001", AbstractC5868ln2.s0(c9036xd2.b.toString()).toString());
            CQ1 cq6 = c7658sU4.j;
            C4445gU2 c4445gU7 = new C4445gU2(c7658sU4, strJ6, str112, z6, c9036xd2, str9, z4, zBooleanValue, strE, null);
            c4177fU3.R = null;
            c4177fU3.S = null;
            c4177fU3.T = null;
            c4177fU3.U = null;
            c4177fU3.V = null;
            c4177fU3.c0 = 5;
            objN = c7658sU4.w(cq6, strJ6, "file", c4445gU7, c4177fU3);
            if (objN == xu) {
                return xu;
            }
        } else {
            if (i2 != 5) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objN);
        }
        return objN;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x011b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x011c  */
    /* JADX WARN: Code duplicated, block: B:48:0x0147  */
    /* JADX WARN: Code duplicated, block: B:51:0x0174 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:52:0x0175  */
    /* JADX WARN: Code duplicated, block: B:55:0x017d  */
    /* JADX WARN: Code duplicated, block: B:57:0x0188  */
    /* JADX WARN: Code duplicated, block: B:61:0x019f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:64:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    public final Object v(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C5247jU2 c5247jU2;
        C5778lT1 c5778lT1S;
        boolean z5;
        boolean z6;
        String str3;
        C5778lT1 c5778lT1;
        String str4;
        C7658sU2 c7658sU2;
        C5778lT1 c5778lT2;
        boolean z7;
        boolean z8;
        int i;
        boolean z9;
        String str5;
        C7658sU2 c7658sU3;
        C5778lT1 c5778lT3;
        boolean z10;
        boolean z11;
        String str6;
        String str7;
        String strA;
        String str8;
        String str9;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        int i2;
        Object objJ;
        boolean z12 = z;
        boolean z13 = z3;
        if (interfaceC4174fU instanceof C5247jU2) {
            c5247jU2 = (C5247jU2) interfaceC4174fU;
            int i3 = c5247jU2.c0;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c5247jU2.c0 = i3 - Integer.MIN_VALUE;
            } else {
                c5247jU2 = new C5247jU2(this, interfaceC4174fU);
            }
        } else {
            c5247jU2 = new C5247jU2(this, interfaceC4174fU);
        }
        Object objW = c5247jU2.a0;
        XU xu = XU.O;
        int i4 = c5247jU2.c0;
        if (i4 != 0) {
            if (i4 == 1) {
                boolean z14 = c5247jU2.Y;
                boolean z15 = c5247jU2.X;
                boolean z16 = c5247jU2.W;
                boolean z17 = c5247jU2.V;
                C5778lT1 c5778lT4 = c5247jU2.U;
                str4 = (String) c5247jU2.T;
                str3 = c5247jU2.S;
                C7658sU2 c7658sU4 = (C7658sU2) c5247jU2.R;
                Gg3.i(objW);
                z6 = z14;
                c5778lT1 = c5778lT4;
                z13 = z15;
                z12 = z17;
                c7658sU2 = c7658sU4;
                z5 = z16;
            } else {
                if (i4 == 2) {
                    i = c5247jU2.Z;
                    z11 = c5247jU2.X;
                    z13 = c5247jU2.W;
                    z10 = c5247jU2.V;
                    c5778lT3 = c5247jU2.U;
                    str6 = (String) c5247jU2.T;
                    str7 = c5247jU2.S;
                    c7658sU3 = (C7658sU2) c5247jU2.R;
                    Gg3.i(objW);
                    jSONObject = (JSONObject) objW;
                    if (jSONObject != null) {
                        return jSONObject;
                    }
                    z9 = z11;
                    z8 = z13;
                    z7 = z10;
                    c5778lT2 = c5778lT3;
                    str5 = str7;
                    str4 = str6;
                    c5247jU2.R = str5;
                    c5247jU2.S = str4;
                    c5247jU2.T = null;
                    c5247jU2.U = null;
                    c5247jU2.Z = i;
                    c5247jU2.c0 = 3;
                    c7658sU3.getClass();
                    strA = AbstractC8517vg3.a(str5, str4);
                    if (z8) {
                        strA = AbstractC3708dj.j(strA, "\u0001app");
                    }
                    objW = c7658sU3.w(c7658sU3.j, strA, "message", new C5783lU2(c7658sU3, strA, str5, str4, z7, c5778lT2, z9, z8, null), c5247jU2);
                    if (objW == xu) {
                        return xu;
                    }
                    str8 = str5;
                    str9 = str4;
                    jSONObject2 = (JSONObject) objW;
                    if (i != 0) {
                        K42 k42 = K42.a;
                        K42.n(str8, str9, jSONObject2.optBoolean("success"));
                    }
                    if (i != 0) {
                        P42 p42 = P42.a;
                        c5247jU2.R = str8;
                        c5247jU2.S = str9;
                        c5247jU2.T = jSONObject2;
                        i2 = 4;
                        c5247jU2.c0 = 4;
                        objJ = P42.j(c5247jU2);
                        if (objJ == xu) {
                            return xu;
                        }
                    }
                    return jSONObject2;
                }
                if (i4 == 3) {
                    i = c5247jU2.Z;
                    str9 = c5247jU2.S;
                    str8 = (String) c5247jU2.R;
                    Gg3.i(objW);
                    jSONObject2 = (JSONObject) objW;
                    if (i != 0) {
                        K42 k43 = K42.a;
                        K42.n(str8, str9, jSONObject2.optBoolean("success"));
                    }
                    if (i != 0 && !jSONObject2.optBoolean("success")) {
                        P42 p43 = P42.a;
                        c5247jU2.R = str8;
                        c5247jU2.S = str9;
                        c5247jU2.T = jSONObject2;
                        i2 = 4;
                        c5247jU2.c0 = 4;
                        objJ = P42.j(c5247jU2);
                        if (objJ == xu) {
                            return xu;
                        }
                    }
                    return jSONObject2;
                }
                if (i4 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                JSONObject jSONObject3 = (JSONObject) c5247jU2.T;
                str9 = c5247jU2.S;
                str8 = (String) c5247jU2.R;
                Gg3.i(objW);
                objJ = objW;
                jSONObject2 = jSONObject3;
                i2 = 4;
            }
            if (!((Boolean) objJ).booleanValue()) {
                K42.o(K42.a, str8, str9, true, i2);
            }
            return jSONObject2;
        }
        Gg3.i(objW);
        if (z13) {
            c5778lT1S = null;
        } else {
            InterfaceC0139Bi0 interfaceC0139Bi0 = MayaNotificationListener.O;
            c5778lT1S = C7324rE0.s(str);
        }
        c5247jU2.R = this;
        c5247jU2.S = str;
        c5247jU2.T = str2;
        c5247jU2.U = c5778lT1S;
        c5247jU2.V = z12;
        z5 = z2;
        c5247jU2.W = z5;
        c5247jU2.X = z13;
        z6 = z4;
        c5247jU2.Y = z6;
        c5247jU2.c0 = 1;
        Object objP = p(c5247jU2, str, z12);
        if (objP == xu) {
            return xu;
        }
        str3 = str;
        c5778lT1 = c5778lT1S;
        objW = objP;
        str4 = str2;
        c7658sU2 = this;
        int i5 = (((Boolean) objW).booleanValue() || (c5778lT1 != null && c5778lT1.c)) ? 1 : 0;
        if (i5 != 0) {
            c5247jU2.R = c7658sU2;
            c5247jU2.S = str3;
            c5247jU2.T = str4;
            c5247jU2.U = c5778lT1;
            c5247jU2.V = z12;
            c5247jU2.W = z13;
            c5247jU2.X = z6;
            c5247jU2.Z = i5;
            c5247jU2.c0 = 2;
            Object objN = c7658sU2.n(c5247jU2, str3, str4, "Ye message jayega", "whatsapp_send_message", z5);
            if (objN == xu) {
                return xu;
            }
            c5778lT3 = c5778lT1;
            i = i5;
            objW = objN;
            C7658sU2 c7658sU5 = c7658sU2;
            z10 = z12;
            z11 = z6;
            str6 = str4;
            str7 = str3;
            c7658sU3 = c7658sU5;
            jSONObject = (JSONObject) objW;
            if (jSONObject != null) {
                return jSONObject;
            }
            z9 = z11;
            z8 = z13;
            z7 = z10;
            c5778lT2 = c5778lT3;
            str5 = str7;
            str4 = str6;
        } else {
            c5778lT2 = c5778lT1;
            z7 = z12;
            z8 = z13;
            i = i5;
            z9 = z6;
            str5 = str3;
            c7658sU3 = c7658sU2;
        }
        c5247jU2.R = str5;
        c5247jU2.S = str4;
        c5247jU2.T = null;
        c5247jU2.U = null;
        c5247jU2.Z = i;
        c5247jU2.c0 = 3;
        c7658sU3.getClass();
        strA = AbstractC8517vg3.a(str5, str4);
        if (z8) {
            strA = AbstractC3708dj.j(strA, "\u0001app");
        }
        objW = c7658sU3.w(c7658sU3.j, strA, "message", new C5783lU2(c7658sU3, strA, str5, str4, z7, c5778lT2, z9, z8, null), c5247jU2);
        if (objW == xu) {
            return xu;
        }
        str8 = str5;
        str9 = str4;
        jSONObject2 = (JSONObject) objW;
        if (i != 0) {
            K42 k44 = K42.a;
            K42.n(str8, str9, jSONObject2.optBoolean("success"));
        }
        if (i != 0) {
            P42 p44 = P42.a;
            c5247jU2.R = str8;
            c5247jU2.S = str9;
            c5247jU2.T = jSONObject2;
            i2 = 4;
            c5247jU2.c0 = 4;
            objJ = P42.j(c5247jU2);
            if (objJ == xu) {
                return xu;
            }
            if (!((Boolean) objJ).booleanValue()) {
                K42.o(K42.a, str8, str9, true, i2);
            }
        }
        return jSONObject2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object w(CQ1 cq1, String str, String str2, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C6319nU2 c6319nU2;
        int i;
        Object objB;
        if (interfaceC4174fU instanceof C6319nU2) {
            c6319nU2 = (C6319nU2) interfaceC4174fU;
            int i2 = c6319nU2.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c6319nU2.W = i2 - Integer.MIN_VALUE;
            } else {
                c6319nU2 = new C6319nU2(this, interfaceC4174fU);
            }
        } else {
            c6319nU2 = new C6319nU2(this, interfaceC4174fU);
        }
        Object obj = c6319nU2.U;
        XU xu = XU.O;
        int i3 = c6319nU2.W;
        if (i3 == 0) {
            Gg3.i(obj);
            i = cq1.d;
            c6319nU2.R = cq1;
            c6319nU2.S = str2;
            c6319nU2.T = i;
            c6319nU2.W = 1;
            objB = cq1.b(str, interfaceC0139Bi0, c6319nU2);
            if (objB == xu) {
                return xu;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i4 = c6319nU2.T;
            str2 = c6319nU2.S;
            CQ1 cq2 = c6319nU2.R;
            Gg3.i(obj);
            i = i4;
            cq1 = cq2;
            objB = obj;
        }
        JSONObject jSONObject = (JSONObject) objB;
        if (cq1.d != i) {
            File file = AbstractC3806e6.a;
            AbstractC3806e6.c("WHATSAPP " + str2 + " repeat answered by the call in flight ok=" + jSONObject.optBoolean("success"));
        }
        return jSONObject;
    }

    public final JSONObject x(String str, ArrayList arrayList, String str2, String str3, String str4) {
        synchronized (this.k) {
            this.k.put(str, arrayList);
        }
        int i = 0;
        K42.o(K42.a, str, AbstractC6552oM.Q(arrayList, "\n", null, null, null, 62), false, 12);
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
        for (Object obj : arrayList) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC6820pM.q();
                throw null;
            }
            arrayList2.add(i2 + ". \"" + ((String) obj) + "\"");
            i = i2;
        }
        String strQ = AbstractC6552oM.Q(arrayList2, "\n", null, null, null, 62);
        int size = arrayList.size();
        StringBuilder sb = new StringBuilder();
        sb.append(str4);
        sb.append("CONFIRM_REQUIRED — abhi kuch delete NAHI kiya. '");
        sb.append(str2);
        sb.append("' ki chat me se ye ");
        sb.append(size);
        AbstractC0707Gu0.p(sb, " message delete honge (", str3, "):\n\n", strQ);
        sb.append("\n\nYe user ko padh ke sunao aur poochho \"ye delete kar dun?\". Saaf 'haan' ke baad wahi tool same arguments ke saath dobara call karo, confirmed=true daal ke. Delete wapas nahi aata, isliye bina poochhe kabhi mat karna.");
        return AbstractC0094Ax.r("success", "message", sb.toString(), true).put("_reason", "staged");
    }

    /* JADX WARN: Code duplicated, block: B:139:0x0107 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0139 A[Catch: all -> 0x0160, TRY_LEAVE, TryCatch #0 {all -> 0x0160, blocks: (B:35:0x0107, B:37:0x0139, B:43:0x0162, B:45:0x016c, B:49:0x0175, B:52:0x017d, B:54:0x0185, B:57:0x0190, B:60:0x0196, B:62:0x01ac, B:65:0x01b8), top: B:139:0x0107 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x0162 A[Catch: all -> 0x0160, TRY_ENTER, TryCatch #0 {all -> 0x0160, blocks: (B:35:0x0107, B:37:0x0139, B:43:0x0162, B:45:0x016c, B:49:0x0175, B:52:0x017d, B:54:0x0185, B:57:0x0190, B:60:0x0196, B:62:0x01ac, B:65:0x01b8), top: B:139:0x0107 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x016c A[Catch: all -> 0x0160, TryCatch #0 {all -> 0x0160, blocks: (B:35:0x0107, B:37:0x0139, B:43:0x0162, B:45:0x016c, B:49:0x0175, B:52:0x017d, B:54:0x0185, B:57:0x0190, B:60:0x0196, B:62:0x01ac, B:65:0x01b8), top: B:139:0x0107 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0172  */
    /* JADX WARN: Code duplicated, block: B:48:0x0174  */
    /* JADX WARN: Code duplicated, block: B:51:0x017b  */
    /* JADX WARN: Code duplicated, block: B:52:0x017d A[Catch: all -> 0x0160, TryCatch #0 {all -> 0x0160, blocks: (B:35:0x0107, B:37:0x0139, B:43:0x0162, B:45:0x016c, B:49:0x0175, B:52:0x017d, B:54:0x0185, B:57:0x0190, B:60:0x0196, B:62:0x01ac, B:65:0x01b8), top: B:139:0x0107 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0190 A[Catch: all -> 0x0160, TRY_ENTER, TryCatch #0 {all -> 0x0160, blocks: (B:35:0x0107, B:37:0x0139, B:43:0x0162, B:45:0x016c, B:49:0x0175, B:52:0x017d, B:54:0x0185, B:57:0x0190, B:60:0x0196, B:62:0x01ac, B:65:0x01b8), top: B:139:0x0107 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0194 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:65:0x01b8 A[Catch: all -> 0x0160, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0160, blocks: (B:35:0x0107, B:37:0x0139, B:43:0x0162, B:45:0x016c, B:49:0x0175, B:52:0x017d, B:54:0x0185, B:57:0x0190, B:60:0x0196, B:62:0x01ac, B:65:0x01b8), top: B:139:0x0107 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:74:0x0211 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:75:0x0212  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:80:0x0227  */
    /* JADX WARN: Code duplicated, block: B:82:0x022f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:82:0x022f -> B:83:0x0232). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:94:0x0298 -> B:100:0x02c7). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:98:0x02b8 -> B:99:0x02be). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object y(org.json.JSONObject r27, defpackage.InterfaceC4174fU r28) {
        /*
            Method dump skipped, instruction units count: 936
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C7658sU2.y(org.json.JSONObject, fU):java.lang.Object");
    }
}
