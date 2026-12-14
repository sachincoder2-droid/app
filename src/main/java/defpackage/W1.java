package defpackage;

import android.content.SharedPreferences;
import android.os.Build;
import android.provider.Settings;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class W1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ C5124j2 T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W1(C5124j2 c5124j2, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c5124j2;
        this.U = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((W1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        W1 w1 = new W1(this.T, this.U, interfaceC4174fU);
        w1.S = obj;
        return w1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        Object nu1;
        Object obj2 = UG2.a;
        Gg3.i(obj);
        C5124j2 c5124j2 = this.T;
        C8289uq0 c8289uq0 = C5124j2.f;
        String string = c5124j2.h().getString("access", null);
        if (string == null) {
            return new OU1(new NU1(new PN0(9)));
        }
        JSONObject jSONObject = new JSONObject();
        C5124j2 c5124j3 = this.T;
        String str = this.U;
        jSONObject.put("platform", "android");
        c5124j3.getClass();
        jSONObject.put("device_name", Build.MANUFACTURER + " " + Build.MODEL);
        String string2 = Settings.Secure.getString(c5124j3.a.getContentResolver(), "android_id");
        if (string2 == null) {
            string2 = "unknown";
        }
        jSONObject.put("device_id", string2);
        if (str != null && !AbstractC8011tn2.o(str)) {
            jSONObject.put("license_key", str);
        }
        C5124j2 c5124j4 = this.T;
        C5911ly1 c5911ly1L = c5124j4.l("/auth/link-device", string, c5124j4.e(), jSONObject);
        int iIntValue = ((Number) c5911ly1L.O).intValue();
        Object obj3 = c5911ly1L.P;
        if (iIntValue == 401) {
            String strO = this.T.o();
            if (strO == null) {
                return new OU1(new NU1(new PN0(9)));
            }
            C5124j2 c5124j5 = this.T;
            C5911ly1 c5911ly1L2 = c5124j5.l("/auth/link-device", strO, c5124j5.e(), jSONObject);
            iIntValue = ((Number) c5911ly1L2.O).intValue();
            obj3 = c5911ly1L2.P;
        }
        if (((JSONObject) obj3) == null) {
            this.T.getClass();
            return new OU1(C5124j2.f(iIntValue, false));
        }
        C5124j2 c5124j6 = this.T;
        try {
            String string3 = ((JSONObject) obj3).getString("access");
            long j = ((JSONObject) obj3).getJSONObject("device").getLong("id");
            SharedPreferences.Editor editorEdit = c5124j6.h().edit();
            editorEdit.putString("access", string3);
            String strOptString = ((JSONObject) obj3).optString("refresh");
            String str2 = AbstractC8011tn2.o(strOptString) ^ true ? strOptString : null;
            if (str2 != null) {
                editorEdit.putString("refresh", str2);
            }
            editorEdit.putLong("device_row_id", j);
            editorEdit.putString("base_url", c5124j6.e());
            editorEdit.apply();
            nu1 = obj2;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (!(!(nu1 instanceof NU1))) {
            return new OU1(new NU1(new PN0(7)));
        }
        this.T.d = false;
        C5124j2 c5124j7 = this.T;
        c5124j7.getClass();
        try {
            InterfaceC0035Ai0 interfaceC0035Ai0 = c5124j7.e;
            if (interfaceC0035Ai0 != null) {
                interfaceC0035Ai0.a();
            }
        } catch (Throwable unused) {
        }
        return new OU1(obj2);
    }
}
