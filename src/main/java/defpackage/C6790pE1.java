package defpackage;

import android.location.Location;
import android.net.Uri;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: pE1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6790pE1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ AV0 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ Location U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6790pE1(AV0 av0, String str, Location location, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = av0;
        this.T = str;
        this.U = location;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6790pE1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6790pE1(this.S, this.T, this.U, interfaceC4174fU);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:37:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f5  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        int i;
        Gg3.i(obj);
        Location location = this.U;
        double latitude = location.getLatitude();
        double longitude = location.getLongitude();
        AV0 av0 = this.S;
        av0.getClass();
        String str = "https://maps.googleapis.com/maps/api/place/textsearch/json?query=" + Uri.encode(this.T) + "&location=" + latitude + "," + longitude + "&radius=3000&key=" + ((String) av0.d);
        KT1 kt1 = new KT1();
        kt1.f(str);
        NY nyB = AbstractC7163qd3.b((C4273fq1) av0.e, kt1.a());
        boolean zA = nyB.A();
        Integer num = (Integer) nyB.P;
        if (!zA) {
            return new C5450kE1(H53.f(4, nyB.z(), null, num != null ? num.intValue() : 0, null, false, 52));
        }
        try {
            String str2 = (String) nyB.Q;
            if (str2 == null) {
                str2 = "";
            }
            nu1 = new JSONObject(str2);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        JSONObject jSONObject = (JSONObject) nu1;
        if (jSONObject == null) {
            return new C5450kE1("Maps ka jawab samajh nahi aaya.");
        }
        switch (AbstractC0094Ax.j("status", jSONObject).toUpperCase(Locale.ROOT)) {
            case "REQUEST_DENIED":
                i = 2;
                break;
            case "INVALID_REQUEST":
                i = 6;
                break;
            case "ZERO_RESULTS":
            case "OK":
                i = 0;
                break;
            case "NOT_FOUND":
                i = 4;
                break;
            case "OVER_QUERY_LIMIT":
                i = 5;
                break;
            default:
                i = 8;
                break;
        }
        if (i != 0) {
            jSONObject.optString("error_message");
            return new C5450kE1(H53.f(4, i, null, num != null ? num.intValue() : 0, jSONObject.optString("error_message"), false, 36));
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("results");
        C5986mE1 c5986mE1 = C5986mE1.a;
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
            return c5986mE1;
        }
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        for (int i3 = 0; i3 < jSONArrayOptJSONArray.length() && i2 < 5; i3++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i3);
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString("name");
                double dOptDouble = jSONObjectOptJSONObject.optDouble("rating", Double.NaN);
                String strOptString2 = jSONObjectOptJSONObject.optString("formatted_address");
                if (AbstractC8011tn2.o(strOptString2)) {
                    strOptString2 = jSONObjectOptJSONObject.optString("vicinity");
                }
                String str3 = Double.isNaN(dOptDouble) ? "" : " ⭐" + dOptDouble;
                sb.append("• ");
                sb.append(strOptString);
                sb.append(str3);
                if (!AbstractC8011tn2.o(strOptString2)) {
                    sb.append(" — ");
                    sb.append(strOptString2);
                }
                sb.append("\n");
                i2++;
            }
        }
        String strL = AbstractC6494o8.l(sb);
        return AbstractC8011tn2.o(strL) ? c5986mE1 : new C5718lE1(strL);
    }
}
