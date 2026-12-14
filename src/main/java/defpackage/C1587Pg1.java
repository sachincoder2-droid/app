package defpackage;

import java.util.Locale;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: renamed from: Pg1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1587Pg1 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ JSONObject Q;
    public final /* synthetic */ Set R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1587Pg1(JSONObject jSONObject, Set set, int i) {
        super(1);
        this.P = i;
        this.Q = jSONObject;
        this.R = set;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        String strOptString;
        String strOptString2;
        switch (this.P) {
            case 0:
                String str = (String) obj;
                JSONObject jSONObjectOptJSONObject = this.Q.optJSONObject(str);
                String lowerCase = (jSONObjectOptJSONObject == null || (strOptString = jSONObjectOptJSONObject.optString("type")) == null) ? "string" : strOptString.toLowerCase(Locale.ROOT);
                return this.R.contains(str) ? NK.g(str, ":", lowerCase) : AbstractC7055qD2.k(str, ":", lowerCase, "?");
            default:
                String str2 = (String) obj;
                JSONObject jSONObjectOptJSONObject2 = this.Q.optJSONObject(str2);
                String lowerCase2 = (jSONObjectOptJSONObject2 == null || (strOptString2 = jSONObjectOptJSONObject2.optString("type")) == null) ? "string" : strOptString2.toLowerCase(Locale.ROOT);
                return this.R.contains(str2) ? NK.g(str2, ":", lowerCase2) : AbstractC7055qD2.k(str2, ":", lowerCase2, "?");
        }
    }
}
