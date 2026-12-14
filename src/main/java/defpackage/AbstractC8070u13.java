package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: u13, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8070u13 {
    public static volatile EnumC7097qO0 b;
    public static final EnumC7097qO0 a = EnumC7097qO0.S;
    public static final EnumC7097qO0 c = EnumC7097qO0.PATIENT;

    public static String a(String str, String str2) {
        int length;
        int iK;
        int iK2 = AbstractC5868ln2.K(str, '>', 0, false, 6);
        if (iK2 >= 0) {
            str = str.substring(0, iK2);
        }
        String strE = AbstractC6079mb1.e(" ", str2, "=\"");
        int iL = AbstractC5868ln2.L(str, strE, 0, false, 6);
        return (iL >= 0 && (iK = AbstractC5868ln2.K(str, '\"', (length = strE.length() + iL), false, 4)) >= 0) ? c(str.substring(length, iK)) : "";
    }

    public static LJ2 b(String str) {
        JSONObject jSONObject = new JSONObject(str);
        int i = 0;
        if (jSONObject.optInt("schema", 0) < 3) {
            throw new IllegalArgumentException("not a v3 memory file".toString());
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("card");
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(next);
                if (jSONObjectOptJSONObject2 != null) {
                    ArrayList arrayList = new ArrayList();
                    JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("history");
                    if (jSONArrayOptJSONArray != null) {
                        int length = jSONArrayOptJSONArray.length();
                        int i2 = i;
                        while (i2 < length) {
                            JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(i2);
                            if (jSONObjectOptJSONObject3 != null) {
                                arrayList.add(new DL1(jSONObjectOptJSONObject3.optString("value"), jSONObjectOptJSONObject3.optString("source"), jSONObjectOptJSONObject3.optLong("at")));
                            }
                            i2++;
                            jSONObjectOptJSONObject = jSONObjectOptJSONObject;
                            jSONObject = jSONObject;
                            linkedHashMap = linkedHashMap;
                        }
                    }
                    jSONObject = jSONObject;
                    LinkedHashMap linkedHashMap2 = linkedHashMap;
                    jSONObjectOptJSONObject = jSONObjectOptJSONObject;
                    String strOptString = jSONObjectOptJSONObject2.optString("value");
                    if (strOptString.length() > 0) {
                        linkedHashMap2.put(next, new CL1(next, strOptString, jSONObjectOptJSONObject2.optString("source"), jSONObjectOptJSONObject2.optString("ref"), jSONObjectOptJSONObject2.optLong("at"), arrayList));
                        linkedHashMap = linkedHashMap2;
                    } else {
                        linkedHashMap = linkedHashMap2;
                    }
                    i = 0;
                }
            }
        }
        JSONObject jSONObject2 = jSONObject;
        LinkedHashMap linkedHashMap3 = linkedHashMap;
        ArrayList arrayList2 = new ArrayList();
        JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("docs");
        if (jSONArrayOptJSONArray2 != null) {
            int length2 = jSONArrayOptJSONArray2.length();
            for (int i3 = 0; i3 < length2; i3++) {
                JSONObject jSONObjectOptJSONObject4 = jSONArrayOptJSONArray2.optJSONObject(i3);
                if (jSONObjectOptJSONObject4 != null) {
                    arrayList2.add(new JJ2(jSONObjectOptJSONObject4.optLong("id"), jSONObjectOptJSONObject4.optString("name"), jSONObjectOptJSONObject4.optString("mime"), jSONObjectOptJSONObject4.optString("file"), jSONObjectOptJSONObject4.optLong("addedAt"), jSONObjectOptJSONObject4.optInt("chars"), jSONObjectOptJSONObject4.optString("about"), jSONObjectOptJSONObject4.optInt("fields")));
                }
            }
        }
        ArrayList arrayList3 = new ArrayList();
        JSONArray jSONArrayOptJSONArray3 = jSONObject2.optJSONArray("chunks");
        if (jSONArrayOptJSONArray3 != null) {
            int length3 = jSONArrayOptJSONArray3.length();
            for (int i4 = 0; i4 < length3; i4++) {
                JSONObject jSONObjectOptJSONObject5 = jSONArrayOptJSONArray3.optJSONObject(i4);
                if (jSONObjectOptJSONObject5 != null) {
                    arrayList3.add(new IJ2(jSONObjectOptJSONObject5.optInt("ord"), jSONObjectOptJSONObject5.optLong("id"), jSONObjectOptJSONObject5.optLong("docId"), jSONObjectOptJSONObject5.optString("text")));
                }
            }
        }
        ArrayList arrayList4 = new ArrayList();
        JSONArray jSONArrayOptJSONArray4 = jSONObject2.optJSONArray("episodes");
        if (jSONArrayOptJSONArray4 != null) {
            int length4 = jSONArrayOptJSONArray4.length();
            for (int i5 = 0; i5 < length4; i5++) {
                JSONObject jSONObjectOptJSONObject6 = jSONArrayOptJSONArray4.optJSONObject(i5);
                if (jSONObjectOptJSONObject6 != null) {
                    arrayList4.add(new KJ2(jSONObjectOptJSONObject6.optLong("id"), jSONObjectOptJSONObject6.optLong("at"), jSONObjectOptJSONObject6.optString("summary")));
                }
            }
        }
        JSONObject jSONObjectOptJSONObject7 = jSONObject2.optJSONObject("epoch");
        return new LJ2(new BL1(linkedHashMap3), arrayList2, arrayList3, arrayList4, jSONObjectOptJSONObject7 != null ? new C6286nM1(jSONObjectOptJSONObject7.optLong("builtAt"), jSONObjectOptJSONObject7.optString("cardHead"), jSONObjectOptJSONObject7.optString("docsHead"), d("docIds", jSONObjectOptJSONObject7), d("baseIds", jSONObjectOptJSONObject7)) : null, jSONObject2.optLong("reconciledAt"));
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00ab  */
    public static String c(String str) {
        String str2;
        String str3;
        Integer numJ;
        if (!AbstractC5868ln2.y(str, '&')) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str.length());
        int i = 0;
        while (i < str.length()) {
            char cCharAt = str.charAt(i);
            if (cCharAt != '&') {
                sb.append(cCharAt);
            } else {
                int iK = AbstractC5868ln2.K(str, ';', i, false, 4);
                if (iK < 0 || iK - i > 10) {
                    sb.append(cCharAt);
                } else {
                    i++;
                    String strSubstring = str.substring(i, iK);
                    if (strSubstring.equals("amp")) {
                        str3 = "&";
                    } else if (strSubstring.equals("lt")) {
                        str3 = "<";
                    } else if (strSubstring.equals("gt")) {
                        str3 = ">";
                    } else if (strSubstring.equals("quot")) {
                        str3 = "\"";
                    } else if (strSubstring.equals("apos")) {
                        str3 = "'";
                    } else if (AbstractC8011tn2.u(strSubstring, "#x", false) || AbstractC8011tn2.u(strSubstring, "#X", false)) {
                        Integer numJ2 = AbstractC7743sn2.j(16, strSubstring.substring(2));
                        if (numJ2 != null) {
                            str2 = new String(Character.toChars(numJ2.intValue()));
                            str3 = str2;
                        } else {
                            str3 = null;
                        }
                    } else if (!AbstractC8011tn2.u(strSubstring, "#", false) || (numJ = AbstractC7743sn2.j(10, strSubstring.substring(1))) == null) {
                        str3 = null;
                    } else {
                        str2 = new String(Character.toChars(numJ.intValue()));
                        str3 = str2;
                    }
                    if (str3 == null) {
                        sb.append(cCharAt);
                    } else {
                        sb.append(str3);
                        i = iK + 1;
                    }
                }
            }
            i++;
        }
        return sb.toString();
    }

    public static final List d(String str, JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
        if (jSONArrayOptJSONArray == null) {
            return Q50.O;
        }
        ZB0 zb0O = AbstractC9316yf3.o(0, jSONArrayOptJSONArray.length());
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(zb0O, 10));
        Iterator it = zb0O.iterator();
        while (((YB0) it).Q) {
            arrayList.add(Long.valueOf(jSONArrayOptJSONArray.optLong(((TB0) it).a())));
        }
        return arrayList;
    }

    public static ArrayList e(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        String strConcat = "<".concat(str2);
        String strE = AbstractC6079mb1.e("</", str2, ">");
        int length = 0;
        while (true) {
            int iL = AbstractC5868ln2.L(str, strConcat, length, false, 4);
            if (iL < 0) {
                break;
            }
            int length2 = strConcat.length() + iL;
            Character chH = AbstractC5868ln2.H(length2, str);
            if ((chH != null && chH.charValue() == ' ') || ((chH != null && chH.charValue() == '>') || ((chH != null && chH.charValue() == '/') || ((chH != null && chH.charValue() == '\n') || ((chH != null && chH.charValue() == '\t') || (chH != null && chH.charValue() == '\r')))))) {
                int iK = AbstractC5868ln2.K(str, '>', length2, false, 4);
                if (iK >= 0) {
                    if (str.charAt(iK - 1) != '/') {
                        int iL2 = AbstractC5868ln2.L(str, strE, iK + 1, false, 4);
                        if (iL2 < 0) {
                            break;
                        }
                        arrayList.add(str.substring(iL, strE.length() + iL2));
                        length = strE.length() + iL2;
                    } else {
                        int i = iK + 1;
                        arrayList.add(str.substring(iL, i));
                        length = i;
                    }
                } else {
                    break;
                }
            } else {
                length = length2;
            }
        }
        return arrayList;
    }

    public static String f(LJ2 lj2, long j) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("schema", 3).put("savedAt", j).put("reconciledAt", lj2.f);
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : lj2.a.a.entrySet()) {
            String str = (String) entry.getKey();
            CL1 cl1 = (CL1) entry.getValue();
            JSONArray jSONArray = new JSONArray();
            for (DL1 dl1 : cl1.f) {
                jSONArray.put(new JSONObject().put("value", dl1.a).put("source", dl1.b).put("at", dl1.c));
            }
            jSONObject.put(str, new JSONObject().put("value", cl1.b).put("source", cl1.c).put("ref", cl1.d).put("at", cl1.e).put("history", jSONArray));
        }
        jSONObjectPut.put("card", jSONObject);
        JSONArray jSONArray2 = new JSONArray();
        for (JJ2 jj2 : lj2.b) {
            jSONArray2.put(new JSONObject().put("id", jj2.a).put("name", jj2.b).put("mime", jj2.c).put("file", jj2.d).put("addedAt", jj2.e).put("chars", jj2.f).put("about", jj2.g).put("fields", jj2.h));
        }
        jSONObjectPut.put("docs", jSONArray2);
        JSONArray jSONArray3 = new JSONArray();
        for (IJ2 ij2 : lj2.c) {
            jSONArray3.put(new JSONObject().put("id", ij2.a).put("docId", ij2.b).put("ord", ij2.c).put("text", ij2.d));
        }
        jSONObjectPut.put("chunks", jSONArray3);
        JSONArray jSONArray4 = new JSONArray();
        for (KJ2 kj2 : lj2.d) {
            jSONArray4.put(new JSONObject().put("id", kj2.a).put("at", kj2.b).put("summary", kj2.c));
        }
        jSONObjectPut.put("episodes", jSONArray4);
        C6286nM1 c6286nM1 = lj2.e;
        if (c6286nM1 != null) {
            JSONObject jSONObjectPut2 = new JSONObject().put("builtAt", c6286nM1.a).put("cardHead", c6286nM1.b).put("docsHead", c6286nM1.c);
            JSONArray jSONArray5 = new JSONArray();
            Iterator it = c6286nM1.d.iterator();
            while (it.hasNext()) {
                jSONArray5.put(((Number) it.next()).longValue());
            }
            JSONObject jSONObjectPut3 = jSONObjectPut2.put("docIds", jSONArray5);
            JSONArray jSONArray6 = new JSONArray();
            Iterator it2 = c6286nM1.e.iterator();
            while (it2.hasNext()) {
                jSONArray6.put(((Number) it2.next()).longValue());
            }
            jSONObjectPut.put("epoch", jSONObjectPut3.put("baseIds", jSONArray6));
        }
        return jSONObjectPut.toString();
    }

    public static String g(String str) {
        int iO;
        int iK = AbstractC5868ln2.K(str, '>', 0, false, 6);
        return (iK < 0 || str.charAt(iK + (-1)) == '/' || (iO = AbstractC5868ln2.O(6, str, "</", false)) <= iK) ? "" : str.substring(iK + 1, iO);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:28:0x0055 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0057 A[ORIG_RETURN, RETURN] */
    public static int h(String str) {
        switch (str.toLowerCase(Locale.ROOT)) {
            case "md":
            case "csv":
                return 4;
            case "pdf":
                return 5;
            case "txt":
                return 4;
            case "docx":
                return 1;
            case "pptx":
                return 3;
            case "xlsx":
                return 2;
            default:
                return 6;
        }
    }

    public static int i(String str) {
        String strJ0 = AbstractC5868ln2.j0(str, '/', str);
        StringBuilder sb = new StringBuilder();
        int length = strJ0.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = strJ0.charAt(i);
            if (Character.isDigit(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        Integer numJ = AbstractC7743sn2.j(10, sb.toString());
        return numJ != null ? numJ.intValue() : Reader.READ_DONE;
    }

    public static String j(String str, String str2) {
        return AbstractC6552oM.Q(e(str, str2), "", null, null, C5120j10.Q, 30);
    }
}
