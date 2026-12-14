package defpackage;

import androidx.compose.ui.graphics.a;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class O93 {
    public static final InterfaceC3170bi1 a(InterfaceC3170bi1 interfaceC3170bi1, float f) {
        return f == 1.0f ? interfaceC3170bi1 : a.b(interfaceC3170bi1, 0.0f, 0.0f, f, 0.0f, 0.0f, null, true, 126971);
    }

    public static EnumC2901ai0 b(int i, String str) {
        JSONObject jSONObject;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject3;
        EnumC2901ai0 enumC2901ai0 = EnumC2901ai0.P;
        if (i == 0) {
            return EnumC2901ai0.W;
        }
        if (200 > i || i >= 300) {
            LQ1 lq1 = EnumC6297nP0.O;
            int iOrdinal = AbstractC2734a52.a(i, str).ordinal();
            if (iOrdinal == 0) {
                return EnumC2901ai0.V;
            }
            if (iOrdinal == 1) {
                return EnumC2901ai0.U;
            }
            if (iOrdinal != 2 && iOrdinal != 3) {
                EnumC2901ai0 enumC2901ai1 = EnumC2901ai0.R;
                if (iOrdinal == 4) {
                    return L93.d(i, str) == 3 ? EnumC2901ai0.T : enumC2901ai1;
                }
                if (iOrdinal == 5) {
                    return EnumC2901ai0.S;
                }
                if (iOrdinal != 11) {
                    return enumC2901ai1;
                }
            }
            return EnumC2901ai0.Q;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(str);
            JSONObject jSONObjectOptJSONObject4 = jSONObject2.optJSONObject("error");
            boolean zB = false;
            if (jSONObjectOptJSONObject4 != null) {
                int iOptInt = jSONObjectOptJSONObject4.optInt("code", 0);
                if (300 > iOptInt || iOptInt >= 600) {
                    iOptInt = 500;
                }
                return b(iOptInt, jSONObjectOptJSONObject4.toString());
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("choices");
            JSONObject jSONObjectOptJSONObject5 = (jSONArrayOptJSONArray2 == null || (jSONObjectOptJSONObject = jSONArrayOptJSONArray2.optJSONObject(0)) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("message")) == null || (jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("tool_calls")) == null || (jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(0)) == null) ? null : jSONObjectOptJSONObject3.optJSONObject("function");
            if (jSONObjectOptJSONObject5 != null && AbstractC2894ag3.b(jSONObjectOptJSONObject5.optString("name"), "set_torch")) {
                Object objOpt = jSONObjectOptJSONObject5.opt("arguments");
                if (objOpt instanceof JSONObject) {
                    jSONObject = (JSONObject) objOpt;
                } else if (objOpt instanceof String) {
                    try {
                        jSONObject = new JSONObject((String) objOpt);
                    } catch (Exception unused) {
                    }
                }
                zB = AbstractC2894ag3.b(jSONObject.opt("on"), Boolean.TRUE);
            }
            return zB ? EnumC2901ai0.O : enumC2901ai0;
        } catch (Exception unused2) {
            return enumC2901ai0;
        }
    }

    public static final int c(float f, int i, int i2) {
        float fH = AbstractC9316yf3.h(f, 0.0f, 1.0f);
        int i3 = (i >> 16) & 255;
        int i4 = (i >> 8) & 255;
        int i5 = i & 255;
        return ((int) ((((i2 & 255) - i5) * fH) + i5)) | (-16777216) | (((int) (((((i2 >> 16) & 255) - i3) * fH) + i3)) << 16) | (((int) (((((i2 >> 8) & 255) - i4) * fH) + i4)) << 8);
    }
}
