package defpackage;

import android.os.Environment;
import java.io.File;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.UUID;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: o30, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6470o30 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ String T;
    public final /* synthetic */ C7006q30 U;
    public final /* synthetic */ String V;
    public final /* synthetic */ JSONObject W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6470o30(String str, C7006q30 c7006q30, String str2, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = str;
        this.U = c7006q30;
        this.V = str2;
        this.W = jSONObject;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6470o30) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6470o30(this.T, this.U, this.V, this.W, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:236:0x05dd  */
    /* JADX WARN: Code duplicated, block: B:238:0x05e3  */
    /* JADX WARN: Code duplicated, block: B:241:0x05f6  */
    /* JADX WARN: Code duplicated, block: B:242:0x05fb  */
    /* JADX WARN: Code duplicated, block: B:244:0x0601  */
    /* JADX WARN: Code duplicated, block: B:247:0x0616  */
    /* JADX WARN: Code duplicated, block: B:248:0x061b  */
    /* JADX WARN: Code duplicated, block: B:250:0x0621  */
    /* JADX WARN: Code duplicated, block: B:252:0x0627  */
    /* JADX WARN: Code duplicated, block: B:316:0x0787  */
    /* JADX WARN: Code duplicated, block: B:317:0x0789  */
    /* JADX WARN: Code duplicated, block: B:320:0x078e  */
    /* JADX WARN: Code duplicated, block: B:321:0x0799  */
    /* JADX WARN: Code duplicated, block: B:325:0x07c9  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v13 */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        String str;
        String str2;
        Object objD;
        JSONObject jSONObjectR;
        Object nu1;
        Object nu2;
        Object nu3;
        String str3;
        String str4;
        String str5;
        EI2 ei2;
        String str6;
        Object nu4;
        String str7;
        JSONObject jSONObject;
        Object obj2;
        Object obj3;
        JSONObject jSONObject2;
        Throwable th;
        C6026mO1 c6026mO1;
        Throwable th2;
        Object obj4;
        String str8;
        Object nu5;
        C6026mO1 c6026mO2;
        String str9;
        Object nu6;
        C6026mO1 c6026mO3;
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            String str10 = this.T;
            int iHashCode = str10.hashCode();
            String str11 = "id";
            Object obj5 = "application/vnd.google-apps.folder";
            String str12 = this.V;
            C7006q30 c7006q30 = this.U;
            String str13 = "; charset=utf-8";
            JSONObject jSONObject3 = this.W;
            switch (iHashCode) {
                case -1922875400:
                    str = "message";
                    str2 = "success";
                    if (str10.equals("drive_trash_file")) {
                        String string = jSONObject3.getString("file_id");
                        C0432Ed1 c0432Ed1 = C7006q30.d;
                        c7006q30.getClass();
                        JSONObject jSONObjectI = c7006q30.i("PATCH", AbstractC1258Mc0.j("https://www.googleapis.com/drive/v3/files/", C7006q30.f(string), "?fields=", C7006q30.f("name")), str12, new JSONObject().put("trashed", true));
                        return jSONObjectI == null ? C7006q30.h(string) : AbstractC0094Ax.r(str2, str, AbstractC6079mb1.e("'", jSONObjectI.optString("name"), "' trash me daal diya — Drive ke Bin se 30 din tak wapas mil sakti hai."), true);
                    }
                    return AbstractC0094Ax.r(str2, str, "Unknown tool: ".concat(str10), false);
                case -1804898769:
                    str = "message";
                    str2 = "success";
                    if (str10.equals("drive_share_link")) {
                        String string2 = jSONObject3.getString("file_id");
                        boolean zOptBoolean = jSONObject3.optBoolean("confirmed", false);
                        this.S = 1;
                        objD = C7006q30.d(c7006q30, str12, string2, zOptBoolean, this);
                        if (objD == xu) {
                            return xu;
                        }
                    }
                    return AbstractC0094Ax.r(str2, str, "Unknown tool: ".concat(str10), false);
                case -1412983012:
                    str = "message";
                    str2 = "success";
                    if (str10.equals("drive_create_folder")) {
                        String string3 = jSONObject3.getString("name");
                        String strOptString = jSONObject3.optString("parent_id");
                        C0432Ed1 c0432Ed2 = C7006q30.d;
                        c7006q30.getClass();
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("name", string3);
                        jSONObject4.put("mimeType", obj5);
                        if (!AbstractC8011tn2.o(strOptString)) {
                            jSONObject4.put("parents", new JSONArray().put(strOptString));
                        }
                        JSONObject jSONObjectI2 = c7006q30.i("POST", "https://www.googleapis.com/drive/v3/files?fields=".concat(C7006q30.f("id,name,webViewLink")), str12, jSONObject4);
                        jSONObjectR = jSONObjectI2 == null ? AbstractC0094Ax.r(str2, str, "Folder nahi ban paya.", false) : AbstractC0094Ax.r(str2, str, AbstractC1258Mc0.j("Folder '", string3, "' ban gaya ✅ — id: ", jSONObjectI2.optString(str11)), true);
                        return jSONObjectR;
                    }
                    return AbstractC0094Ax.r(str2, str, "Unknown tool: ".concat(str10), false);
                case 547041733:
                    str = "message";
                    if (str10.equals("drive_upload_file")) {
                        String string4 = jSONObject3.getString("path");
                        String strOptString2 = jSONObject3.optString("name");
                        String strOptString3 = jSONObject3.optString("folder_id");
                        C0432Ed1 c0432Ed3 = C7006q30.d;
                        c7006q30.getClass();
                        File file = new File(string4);
                        try {
                            nu1 = file.getCanonicalPath();
                        } catch (Throwable th3) {
                            nu1 = new NU1(th3);
                        }
                        if (nu1 instanceof NU1) {
                            nu1 = string4;
                        }
                        String str14 = (String) nu1;
                        String str15 = str13;
                        C3348cO0 c3348cO0 = new C3348cO0();
                        try {
                            nu2 = Environment.getExternalStorageDirectory().getCanonicalPath();
                        } catch (Throwable th4) {
                            nu2 = new NU1(th4);
                        }
                        if (nu2 instanceof NU1) {
                            nu2 = null;
                        }
                        String str16 = (String) nu2;
                        if (str16 != null) {
                            c3348cO0.add(str16);
                        }
                        c3348cO0.add("/storage");
                        try {
                            File externalFilesDir = c7006q30.a.getExternalFilesDir(null);
                            nu3 = externalFilesDir != null ? externalFilesDir.getCanonicalPath() : null;
                            break;
                        } catch (Throwable th5) {
                            nu3 = new NU1(th5);
                        }
                        if (nu3 instanceof NU1) {
                            nu3 = null;
                        }
                        String str17 = (String) nu3;
                        if (str17 != null) {
                            c3348cO0.add(str17);
                        }
                        C3348cO0 c3348cO0C = AbstractC6820pM.c(c3348cO0);
                        String string5 = AbstractC5868ln2.s0(str14).toString();
                        Object obj6 = "/";
                        boolean zU = AbstractC8011tn2.u(string5, "/", false);
                        EI2 ei3 = EI2.b;
                        EI2 ei4 = EI2.c;
                        EI2 ei5 = EI2.a;
                        if (zU) {
                            str3 = "name";
                            str4 = strOptString3;
                            str5 = strOptString2;
                            List listD0 = AbstractC5868ln2.d0(string5, new char[]{'/'}, 0, 6);
                            if (!listD0.isEmpty()) {
                                Iterator it = listD0.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (AbstractC2894ag3.b((String) it.next(), "..")) {
                                        }
                                    }
                                }
                            }
                            if (c3348cO0C.isEmpty()) {
                                ei2 = ei4;
                                str6 = str5;
                            } else {
                                ?? r8 = 0;
                                ListIterator listIterator = c3348cO0C.listIterator(0);
                                while (true) {
                                    C2042Tq0 c2042Tq0 = (C2042Tq0) listIterator;
                                    if (c2042Tq0.hasNext()) {
                                        String str18 = (String) c2042Tq0.next();
                                        ListIterator listIterator2 = listIterator;
                                        char[] cArr = new char[1];
                                        cArr[r8] = '/';
                                        String strV0 = AbstractC5868ln2.v0(str18, cArr);
                                        if (strV0.length() <= 0 || !(string5.equals(strV0) || AbstractC8011tn2.u(string5, strV0.concat("/"), r8))) {
                                            listIterator = listIterator2;
                                            r8 = 0;
                                        } else {
                                            ei2 = ei5;
                                            str6 = str5;
                                        }
                                    } else {
                                        ei2 = ei4;
                                        str6 = str5;
                                    }
                                }
                            }
                            if (ei2.equals(ei5)) {
                                if (file.exists() || !file.isFile()) {
                                    jSONObjectR = AbstractC0094Ax.r("success", str, AbstractC6079mb1.e("'", string4, "' pe koi file nahi hai."), false);
                                    if (!AbstractC8011tn2.o("not_found")) {
                                        jSONObjectR.put("_reason", "not_found");
                                    }
                                } else {
                                    JSONObject jSONObject5 = new JSONObject();
                                    String str19 = str3;
                                    jSONObject5.put(str19, AbstractC8011tn2.o(str6) ? file.getName() : str6);
                                    if (!AbstractC8011tn2.o(str4)) {
                                        jSONObject5.put("parents", new JSONArray().put(str4));
                                    }
                                    try {
                                        String string6 = UUID.randomUUID().toString();
                                        C1849Ru c1849Ru = new C1849Ru(string6.getBytes(SD.a));
                                        c1849Ru.Q = string6;
                                        C0432Ed1 c0432Ed4 = C9602zj1.e;
                                        ArrayList arrayList = new ArrayList();
                                        C0432Ed1 c0432Ed5 = C7006q30.e;
                                        try {
                                            if (!AbstractC2894ag3.b(c0432Ed5.b, "multipart")) {
                                                throw new IllegalArgumentException(("multipart != " + c0432Ed5).toString());
                                            }
                                            String string7 = jSONObject5.toString();
                                            C0432Ed1 c0432Ed1D = C7006q30.d;
                                            Charset charset = SD.a;
                                            if (c0432Ed1D != null) {
                                                Charset charsetA = c0432Ed1D.a(null);
                                                if (charsetA == null) {
                                                    Pattern pattern = C0432Ed1.d;
                                                    c0432Ed1D = AbstractC2983b13.d(c0432Ed1D + str15);
                                                } else {
                                                    charset = charsetA;
                                                }
                                            }
                                            byte[] bytes = string7.getBytes(charset);
                                            int length = bytes.length;
                                            obj6 = jSONObject5;
                                            str6 = str19;
                                            str15 = "success";
                                            try {
                                                AbstractC5471kJ2.c(bytes.length, 0, length);
                                                try {
                                                    arrayList.add(new C9334yj1(null, new NT1(c0432Ed1D, length, bytes, 0)));
                                                    Pattern pattern2 = C0432Ed1.d;
                                                    try {
                                                        arrayList.add(new C9334yj1(null, new MT1(AbstractC2983b13.b("application/octet-stream"), file)));
                                                        if (!(!arrayList.isEmpty())) {
                                                            throw new IllegalStateException("Multipart body must have at least one part.".toString());
                                                        }
                                                        C9602zj1 c9602zj1 = new C9602zj1(c1849Ru, c0432Ed5, AbstractC5471kJ2.x(arrayList));
                                                        C4273fq1 c4273fq1 = c7006q30.b;
                                                        KT1 kt1E = C7006q30.e("https://www.googleapis.com/upload/drive/v3/files?uploadType=multipart&fields=id,name,webViewLink", str12);
                                                        kt1E.d("POST", c9602zj1);
                                                        GU1 gu1F = c4273fq1.b(kt1E.a()).f();
                                                        try {
                                                            if (gu1F.c() && (c6026mO1 = gu1F.U) != null) {
                                                                try {
                                                                    nu4 = new JSONObject(c6026mO1.y());
                                                                    th2 = null;
                                                                } catch (Throwable th6) {
                                                                    th = th6;
                                                                    str19 = null;
                                                                    try {
                                                                        throw th;
                                                                    } catch (Throwable th7) {
                                                                        AbstractC8254uh3.a(gu1F, th);
                                                                        throw th7;
                                                                    }
                                                                }
                                                            } else {
                                                                th2 = null;
                                                                nu4 = null;
                                                            }
                                                            AbstractC8254uh3.a(gu1F, th2);
                                                            obj2 = th2;
                                                            jSONObject = obj6;
                                                            str7 = str6;
                                                            if (nu4 instanceof NU1) {
                                                                obj3 = obj2;
                                                            } else {
                                                                obj3 = nu4;
                                                            }
                                                            jSONObject2 = (JSONObject) obj3;
                                                            if (jSONObject2 == null) {
                                                                jSONObjectR = AbstractC0094Ax.r(str15, str, "Upload fail ho gaya.", false);
                                                            } else {
                                                                jSONObjectR = AbstractC0094Ax.r(str15, str, NK.g(jSONObject.optString(str7), " Drive pe upload ho gaya ✅\n", jSONObject2.optString("webViewLink")), true);
                                                            }
                                                        } catch (Throwable th8) {
                                                            str19 = null;
                                                            th = th8;
                                                        }
                                                    } catch (Throwable th9) {
                                                        th = th9;
                                                        str19 = null;
                                                        nu4 = new NU1(th);
                                                        obj2 = str19;
                                                        jSONObject = obj6;
                                                        str7 = str6;
                                                    }
                                                } catch (Throwable th10) {
                                                    th = th10;
                                                    str19 = null;
                                                }
                                            } catch (Throwable th11) {
                                                th = th11;
                                                str19 = null;
                                                nu4 = new NU1(th);
                                                obj2 = str19;
                                                jSONObject = obj6;
                                                str7 = str6;
                                                if (nu4 instanceof NU1) {
                                                    obj3 = obj2;
                                                } else {
                                                    obj3 = nu4;
                                                }
                                                jSONObject2 = (JSONObject) obj3;
                                                if (jSONObject2 == null) {
                                                    jSONObjectR = AbstractC0094Ax.r(str15, str, "Upload fail ho gaya.", false);
                                                } else {
                                                    jSONObjectR = AbstractC0094Ax.r(str15, str, NK.g(jSONObject.optString(str7), " Drive pe upload ho gaya ✅\n", jSONObject2.optString("webViewLink")), true);
                                                }
                                                return jSONObjectR;
                                            }
                                        } catch (Throwable th12) {
                                            th = th12;
                                        }
                                    } catch (Throwable th13) {
                                        th = th13;
                                        obj6 = jSONObject5;
                                        str6 = str19;
                                        str15 = "success";
                                    }
                                }
                            } else if (ei2.equals(ei3)) {
                                jSONObjectR = AbstractC0094Ax.r("success", str, AbstractC6079mb1.e("'", string4, "' poora (absolute) path nahi lag raha — /storage/emulated/0/... jaisa path do."), false);
                                if (!AbstractC8011tn2.o("needs_input")) {
                                    jSONObjectR.put("_reason", "needs_input");
                                }
                            } else if (ei2.equals(ei4)) {
                                jSONObjectR = AbstractC0094Ax.r("success", str, AbstractC6079mb1.e("'", string4, "' phone ke private/system data me hai — wahan se file upload nahi karungi. Sirf shared storage (Downloads, DCIM, Documents, Pictures) ya Maya ke exports wali files bhej sakti hoon."), false);
                                if (!AbstractC8011tn2.o("blocked_by_policy")) {
                                    jSONObjectR.put("_reason", "blocked_by_policy");
                                }
                            } else if (file.exists()) {
                                jSONObjectR = AbstractC0094Ax.r("success", str, AbstractC6079mb1.e("'", string4, "' pe koi file nahi hai."), false);
                                if (!AbstractC8011tn2.o("not_found")) {
                                    jSONObjectR.put("_reason", "not_found");
                                }
                            } else {
                                jSONObjectR = AbstractC0094Ax.r("success", str, AbstractC6079mb1.e("'", string4, "' pe koi file nahi hai."), false);
                                if (!AbstractC8011tn2.o("not_found")) {
                                    jSONObjectR.put("_reason", "not_found");
                                }
                            }
                            return jSONObjectR;
                        }
                        str3 = "name";
                        str5 = strOptString2;
                        str4 = strOptString3;
                        ei2 = ei3;
                        str6 = str5;
                        if (ei2.equals(ei5)) {
                            if (file.exists()) {
                                jSONObjectR = AbstractC0094Ax.r("success", str, AbstractC6079mb1.e("'", string4, "' pe koi file nahi hai."), false);
                                if (!AbstractC8011tn2.o("not_found")) {
                                    jSONObjectR.put("_reason", "not_found");
                                }
                            } else {
                                jSONObjectR = AbstractC0094Ax.r("success", str, AbstractC6079mb1.e("'", string4, "' pe koi file nahi hai."), false);
                                if (!AbstractC8011tn2.o("not_found")) {
                                    jSONObjectR.put("_reason", "not_found");
                                }
                            }
                        } else if (ei2.equals(ei3)) {
                            jSONObjectR = AbstractC0094Ax.r("success", str, AbstractC6079mb1.e("'", string4, "' poora (absolute) path nahi lag raha — /storage/emulated/0/... jaisa path do."), false);
                            if (!AbstractC8011tn2.o("needs_input")) {
                                jSONObjectR.put("_reason", "needs_input");
                            }
                        } else if (ei2.equals(ei4)) {
                            jSONObjectR = AbstractC0094Ax.r("success", str, AbstractC6079mb1.e("'", string4, "' phone ke private/system data me hai — wahan se file upload nahi karungi. Sirf shared storage (Downloads, DCIM, Documents, Pictures) ya Maya ke exports wali files bhej sakti hoon."), false);
                            if (!AbstractC8011tn2.o("blocked_by_policy")) {
                                jSONObjectR.put("_reason", "blocked_by_policy");
                            }
                        } else if (file.exists()) {
                            jSONObjectR = AbstractC0094Ax.r("success", str, AbstractC6079mb1.e("'", string4, "' pe koi file nahi hai."), false);
                            if (!AbstractC8011tn2.o("not_found")) {
                                jSONObjectR.put("_reason", "not_found");
                            }
                        } else {
                            jSONObjectR = AbstractC0094Ax.r("success", str, AbstractC6079mb1.e("'", string4, "' pe koi file nahi hai."), false);
                            if (!AbstractC8011tn2.o("not_found")) {
                                jSONObjectR.put("_reason", "not_found");
                            }
                        }
                        return jSONObjectR;
                    }
                    str2 = "success";
                    return AbstractC0094Ax.r(str2, str, "Unknown tool: ".concat(str10), false);
                case 678666603:
                    str = "message";
                    if (str10.equals("drive_list_files")) {
                        String strOptString4 = jSONObject3.optString("query");
                        String strOptString5 = jSONObject3.optString("folder_id");
                        C0432Ed1 c0432Ed6 = C7006q30.d;
                        c7006q30.getClass();
                        ArrayList arrayListK = AbstractC6820pM.k("trashed = false");
                        if (!AbstractC8011tn2.o(strOptString4)) {
                            arrayListK.add("name contains '" + AbstractC8011tn2.r(strOptString4, "'", "\\'", false) + "'");
                        }
                        if (!AbstractC8011tn2.o(strOptString5)) {
                            arrayListK.add("'" + AbstractC8011tn2.r(strOptString5, "'", "\\'", false) + "' in parents");
                        }
                        JSONObject jSONObjectG = c7006q30.g("https://www.googleapis.com/drive/v3/files?".concat(AbstractC6552oM.Q(AbstractC6820pM.i("q=".concat(C7006q30.f(AbstractC6552oM.Q(arrayListK, " and ", null, null, null, 62))), "fields=".concat(C7006q30.f("files(id,name,mimeType,modifiedTime,webViewLink)")), "orderBy=".concat(C7006q30.f("modifiedTime desc")), "pageSize=50"), "&", null, null, null, 62)), str12);
                        if (jSONObjectG == null) {
                            jSONObjectR = AbstractC0094Ax.r("success", str, "Drive se jawab nahi aaya.", false);
                        } else {
                            JSONArray jSONArrayOptJSONArray = jSONObjectG.optJSONArray("files");
                            if (jSONArrayOptJSONArray == null) {
                                jSONArrayOptJSONArray = new JSONArray();
                            }
                            if (jSONArrayOptJSONArray.length() == 0) {
                                jSONObjectR = AbstractC0094Ax.r("success", str, AbstractC8011tn2.o(strOptString4) ? "Abhi meri pahunch me koi file nahi hai. Settings → Connectors → Google Drive me 'Pick more files' se files chuno, tabhi main unhe dekh paungi." : AbstractC6079mb1.e("'", strOptString4, "' meri pahunch wali files me nahi mili. Ho sakta hai woh file tumne mujhe di hi na ho — Connectors se pick kar do."), false);
                            } else {
                                C3348cO0 c3348cO1 = new C3348cO0();
                                int length2 = jSONArrayOptJSONArray.length();
                                int i2 = 0;
                                while (i2 < length2) {
                                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i2);
                                    if (jSONObjectOptJSONObject == null) {
                                        str11 = str11;
                                        obj4 = obj5;
                                    } else {
                                        String strOptString6 = jSONObjectOptJSONObject.optString("name");
                                        String strOptString7 = jSONObjectOptJSONObject.optString("mimeType");
                                        int iHashCode2 = strOptString7.hashCode();
                                        if (iHashCode2 == -2035614749) {
                                            obj4 = obj5;
                                            str8 = !strOptString7.equals("application/vnd.google-apps.spreadsheet") ? "" : " [sheet]";
                                        } else if (iHashCode2 == -1184200201) {
                                            obj4 = obj5;
                                            if (strOptString7.equals(obj4)) {
                                                str8 = " [folder]";
                                            }
                                        } else if (iHashCode2 == 717553764 && strOptString7.equals("application/vnd.google-apps.document")) {
                                            str8 = " [doc]";
                                            obj4 = obj5;
                                        } else {
                                            obj4 = obj5;
                                        }
                                        c3348cO1.add(strOptString6 + str8 + " — id: " + jSONObjectOptJSONObject.optString(str11));
                                    }
                                    i2++;
                                    str11 = str11;
                                    obj5 = obj4;
                                }
                                jSONObjectR = AbstractC0094Ax.r("success", str, "Drive files:\n".concat(AbstractC6552oM.Q(AbstractC6820pM.c(c3348cO1), "\n", null, null, null, 62)), true);
                            }
                        }
                        return jSONObjectR;
                    }
                    str2 = "success";
                    return AbstractC0094Ax.r(str2, str, "Unknown tool: ".concat(str10), false);
                case 825266704:
                    str = "message";
                    if (str10.equals("drive_read_file")) {
                        String string8 = jSONObject3.getString("file_id");
                        C0432Ed1 c0432Ed7 = C7006q30.d;
                        c7006q30.getClass();
                        JSONObject jSONObjectG2 = c7006q30.g(AbstractC1258Mc0.j("https://www.googleapis.com/drive/v3/files/", C7006q30.f(string8), "?fields=", C7006q30.f("name,mimeType")), str12);
                        if (jSONObjectG2 == null) {
                            jSONObjectR = C7006q30.h(string8);
                        } else {
                            String strOptString8 = jSONObjectG2.optString("mimeType");
                            try {
                                GU1 gu1F2 = c7006q30.b.b(C7006q30.e(AbstractC8011tn2.u(strOptString8, "application/vnd.google-apps", false) ? AbstractC1258Mc0.j("https://www.googleapis.com/drive/v3/files/", C7006q30.f(string8), "/export?mimeType=", C7006q30.f(AbstractC8011tn2.l(strOptString8, ".spreadsheet", false) ? "text/csv" : "text/plain")) : AbstractC6079mb1.e("https://www.googleapis.com/drive/v3/files/", C7006q30.f(string8), "?alt=media"), str12).a()).f();
                                try {
                                    nu5 = (gu1F2.c() && (c6026mO2 = gu1F2.U) != null) ? c6026mO2.y() : null;
                                    AbstractC8254uh3.a(gu1F2, null);
                                    String str20 = (String) (nu5 instanceof NU1 ? null : nu5);
                                    jSONObjectR = str20 == null ? AbstractC0094Ax.r("success", str, AbstractC6079mb1.e("'", jSONObjectG2.optString("name"), "' padhi nahi ja saki — shayad binary file hai."), false) : AbstractC0094Ax.r("success", str, NK.g(jSONObjectG2.optString("name"), ":\n\n", AbstractC5868ln2.p0(20000, str20)), true);
                                    break;
                                } catch (Throwable th14) {
                                    try {
                                        throw th14;
                                    } catch (Throwable th15) {
                                        AbstractC8254uh3.a(gu1F2, th14);
                                        throw th15;
                                    }
                                }
                            } catch (Throwable th16) {
                                nu5 = new NU1(th16);
                            }
                        }
                        return jSONObjectR;
                    }
                    str2 = "success";
                    return AbstractC0094Ax.r(str2, str, "Unknown tool: ".concat(str10), false);
                case 1352841546:
                    if (str10.equals("drive_create_doc")) {
                        String string9 = jSONObject3.getString("name");
                        String string10 = jSONObject3.getString("content");
                        String strOptString9 = jSONObject3.optString("folder_id");
                        String str21 = "multipart";
                        boolean zOptBoolean2 = jSONObject3.optBoolean("as_google_doc", true);
                        C0432Ed1 c0432Ed8 = C7006q30.d;
                        c7006q30.getClass();
                        if (AbstractC8011tn2.o(string10)) {
                            jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", string9, "' ke liye 'content' khaali aaya — khaali document nahi banaungi. Poora text bhejo (multi-line ho to run_tool me text_arg='content' + text)."), false);
                            if (!AbstractC8011tn2.o("needs_input")) {
                                jSONObjectR.put("_reason", "needs_input");
                            }
                        } else {
                            JSONObject jSONObjectJ = AbstractC6079mb1.j("name", string9);
                            if (zOptBoolean2) {
                                jSONObjectJ.put("mimeType", "application/vnd.google-apps.document");
                            }
                            if (!AbstractC8011tn2.o(strOptString9)) {
                                jSONObjectJ.put("parents", new JSONArray().put(strOptString9));
                            }
                            Charset charset2 = SD.a;
                            byte[] bytes2 = string10.getBytes(charset2);
                            try {
                                String string11 = UUID.randomUUID().toString();
                                C1849Ru c1849Ru2 = new C1849Ru(string11.getBytes(SD.a));
                                c1849Ru2.Q = string11;
                                C0432Ed1 c0432Ed9 = C9602zj1.e;
                                ArrayList arrayList2 = new ArrayList();
                                C0432Ed1 c0432Ed10 = C7006q30.e;
                                try {
                                    if (!AbstractC2894ag3.b(c0432Ed10.b, str21)) {
                                        throw new IllegalArgumentException(("multipart != " + c0432Ed10).toString());
                                    }
                                    String string12 = jSONObjectJ.toString();
                                    C0432Ed1 c0432Ed1D2 = C7006q30.d;
                                    if (c0432Ed1D2 != null) {
                                        Pattern pattern3 = C0432Ed1.d;
                                        Charset charsetA2 = c0432Ed1D2.a(null);
                                        if (charsetA2 == null) {
                                            c0432Ed1D2 = AbstractC2983b13.d(c0432Ed1D2 + str13);
                                        } else {
                                            charset2 = charsetA2;
                                        }
                                    }
                                    byte[] bytes3 = string12.getBytes(charset2);
                                    int length3 = bytes3.length;
                                    str13 = "'";
                                    str21 = "message";
                                    long j = 0;
                                    str9 = string9;
                                    AbstractC5471kJ2.c(bytes3.length, j, length3);
                                    arrayList2.add(new C9334yj1(null, new NT1(c0432Ed1D2, length3, bytes3, 0)));
                                    Pattern pattern4 = C0432Ed1.d;
                                    C0432Ed1 c0432Ed1B = AbstractC2983b13.b("text/plain");
                                    int length4 = bytes2.length;
                                    AbstractC5471kJ2.c(bytes2.length, j, length4);
                                    arrayList2.add(new C9334yj1(null, new NT1(c0432Ed1B, length4, bytes2, 0)));
                                    if (!(!arrayList2.isEmpty())) {
                                        throw new IllegalStateException("Multipart body must have at least one part.".toString());
                                    }
                                    C9602zj1 c9602zj2 = new C9602zj1(c1849Ru2, c0432Ed10, AbstractC5471kJ2.x(arrayList2));
                                    C4273fq1 c4273fq2 = c7006q30.b;
                                    KT1 kt1E2 = C7006q30.e("https://www.googleapis.com/upload/drive/v3/files?uploadType=multipart&fields=id,name,webViewLink", str12);
                                    kt1E2.d("POST", c9602zj2);
                                    GU1 gu1F3 = c4273fq2.b(kt1E2.a()).f();
                                    try {
                                        nu6 = (gu1F3.c() && (c6026mO3 = gu1F3.U) != null) ? new JSONObject(c6026mO3.y()) : null;
                                        AbstractC8254uh3.a(gu1F3, null);
                                        break;
                                    } catch (Throwable th17) {
                                        try {
                                            throw th17;
                                        } catch (Throwable th18) {
                                            AbstractC8254uh3.a(gu1F3, th17);
                                            throw th18;
                                        }
                                    }
                                } catch (Throwable th19) {
                                    th = th19;
                                    nu6 = new NU1(th);
                                }
                            } catch (Throwable th20) {
                                th = th20;
                                str9 = string9;
                                str21 = "message";
                                str13 = "'";
                            }
                            JSONObject jSONObject6 = (JSONObject) (nu6 instanceof NU1 ? null : nu6);
                            jSONObjectR = jSONObject6 == null ? AbstractC0094Ax.r("success", str21, "Drive pe file nahi ban paayi.", false) : AbstractC0094Ax.r("success", str21, AbstractC1258Mc0.j(str13, str9, "' Drive pe save ho gaya ✅\n", jSONObject6.optString("webViewLink")), true);
                        }
                        return jSONObjectR;
                    }
                default:
                    str = "message";
                    str2 = "success";
                    return AbstractC0094Ax.r(str2, str, "Unknown tool: ".concat(str10), false);
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
            objD = obj;
        }
        return (JSONObject) objD;
    }
}
