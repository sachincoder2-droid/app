package defpackage;

import android.graphics.Shader;
import android.os.Build;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class Aa3 {
    public static C6986pz0 a;

    public static String a(JSONObject jSONObject) {
        String str;
        Iterator it = AbstractC6820pM.i(AbstractC6820pM.i("interaction", "output_audio", "data"), AbstractC6820pM.i("output_audio", "data"), AbstractC6820pM.i("outputAudio", "data")).iterator();
        loop0: while (true) {
            str = null;
            if (!it.hasNext()) {
                break;
            }
            List<String> list = (List) it.next();
            JSONObject jSONObjectOptJSONObject = jSONObject;
            int i = 0;
            for (String str2 : list) {
                int i2 = i + 1;
                if (i == AbstractC6820pM.f(list)) {
                    String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString(str2) : null;
                    if (strOptString == null) {
                        strOptString = "";
                    }
                    if (strOptString.length() > 0) {
                        str = strOptString;
                        break loop0;
                    }
                } else {
                    jSONObjectOptJSONObject = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONObject(str2) : null;
                }
                i = i2;
            }
        }
        return str == null ? d(0, jSONObject) : str;
    }

    public static String b(C1745Qu c1745Qu) {
        StringBuilder sb = new StringBuilder(c1745Qu.size());
        for (int i = 0; i < c1745Qu.size(); i++) {
            byte bD = c1745Qu.d(i);
            if (bD == 34) {
                sb.append("\\\"");
            } else if (bD == 39) {
                sb.append("\\'");
            } else if (bD != 92) {
                switch (bD) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case TYPE_UINT32_VALUE:
                        sb.append("\\r");
                        break;
                    default:
                        if (bD < 32 || bD > 126) {
                            sb.append('\\');
                            sb.append((char) (((bD >>> 6) & 3) + 48));
                            sb.append((char) (((bD >>> 3) & 7) + 48));
                            sb.append((char) ((bD & 7) + 48));
                        } else {
                            sb.append((char) bD);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0025  */
    public static int c(JSONObject jSONObject) {
        String strE;
        int iL;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("interaction");
        Integer num = null;
        if (jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("output_audio")) == null || (strE = jSONObjectOptJSONObject.optString("mime_type")) == null) {
            strE = e(0, jSONObject);
        } else {
            if (strE.length() <= 0) {
                strE = null;
            }
            if (strE == null) {
                strE = e(0, jSONObject);
            }
        }
        if (strE == null || (iL = AbstractC5868ln2.L(strE, "rate=", 0, true, 2)) < 0) {
            return 24000;
        }
        String strSubstring = strE.substring(iL + 5);
        int length = strSubstring.length();
        for (int i = 0; i < length; i++) {
            if (!Character.isDigit(strSubstring.charAt(i))) {
                strSubstring = strSubstring.substring(0, i);
                break;
            }
        }
        Integer numJ = AbstractC7743sn2.j(10, strSubstring);
        if (numJ == null) {
            return 24000;
        }
        int iIntValue = numJ.intValue();
        if (8000 <= iIntValue && iIntValue < 48001) {
            num = numJ;
        }
        if (num != null) {
            return num.intValue();
        }
        return 24000;
    }

    public static String d(int i, Object obj) {
        if (i > 8) {
            return null;
        }
        if (obj instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) obj;
            String strOptString = jSONObject.optString("mime_type");
            if (strOptString.length() == 0) {
                strOptString = jSONObject.optString("mimeType");
            }
            String strOptString2 = jSONObject.optString("data");
            if (strOptString2.length() > 0 && (strOptString.length() == 0 || AbstractC8011tn2.u(strOptString, "audio", false))) {
                return strOptString2;
            }
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String strD = d(i + 1, jSONObject.opt(itKeys.next()));
                if (strD != null) {
                    return strD;
                }
            }
        } else if (obj instanceof JSONArray) {
            JSONArray jSONArray = (JSONArray) obj;
            int length = jSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                String strD2 = d(i + 1, jSONArray.opt(i2));
                if (strD2 != null) {
                    return strD2;
                }
            }
        }
        return null;
    }

    public static String e(int i, Object obj) {
        if (i > 8) {
            return null;
        }
        if (obj instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) obj;
            String strOptString = jSONObject.optString("mime_type");
            if (strOptString.length() == 0) {
                strOptString = jSONObject.optString("mimeType");
            }
            if (AbstractC8011tn2.u(strOptString, "audio", false)) {
                return strOptString;
            }
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String strE = e(i + 1, jSONObject.opt(itKeys.next()));
                if (strE != null) {
                    return strE;
                }
            }
        } else if (obj instanceof JSONArray) {
            JSONArray jSONArray = (JSONArray) obj;
            int length = jSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                String strE2 = e(i + 1, jSONArray.opt(i2));
                if (strE2 != null) {
                    return strE2;
                }
            }
        }
        return null;
    }

    public static final Shader.TileMode f(int i) {
        if (AbstractC6349nb3.b(i, 0)) {
            return Shader.TileMode.CLAMP;
        }
        if (AbstractC6349nb3.b(i, 1)) {
            return Shader.TileMode.REPEAT;
        }
        if (AbstractC6349nb3.b(i, 2)) {
            return Shader.TileMode.MIRROR;
        }
        if (AbstractC6349nb3.b(i, 3) && Build.VERSION.SDK_INT >= 31) {
            return IB2.a.b();
        }
        return Shader.TileMode.CLAMP;
    }
}
