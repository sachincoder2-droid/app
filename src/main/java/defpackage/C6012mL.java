package defpackage;

import java.text.SimpleDateFormat;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: mL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6012mL extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ ML Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6012mL(ML ml, int i) {
        super(1);
        this.P = i;
        this.Q = ml;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        String string;
        ML ml = this.Q;
        switch (this.P) {
            case 0:
                C3064bK c3064bK = (C3064bK) obj;
                StringBuilder sb = new StringBuilder("- ");
                sb.append(c3064bK.b);
                sb.append(" (");
                sb.append(c3064bK.d);
                sb.append(") — banaya ");
                SimpleDateFormat simpleDateFormat = ML.i;
                ml.getClass();
                long j = c3064bK.f;
                sb.append(ML.f(j));
                long j2 = c3064bK.g;
                if (j2 - j > 60000) {
                    sb.append(", last change ");
                    sb.append(ML.f(j2));
                }
                List list = c3064bK.l;
                if (list.size() > 1) {
                    sb.append(", ");
                    sb.append(list.size());
                    sb.append(" baar kaam hua");
                }
                String str = c3064bK.i;
                if (!AbstractC8011tn2.o(str)) {
                    sb.append(", GitHub: ");
                    sb.append(str);
                }
                String str2 = c3064bK.k;
                if (!AbstractC8011tn2.o(str2)) {
                    sb.append(", online: ");
                    sb.append(str2);
                }
                return sb.toString();
            default:
                JSONObject jSONObject = (JSONObject) obj;
                long jOptLong = jSONObject.optLong("created");
                ml.getClass();
                String strF = ML.f(jOptLong);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                if (jSONObjectOptJSONObject == null || (string = jSONObjectOptJSONObject.toString()) == null) {
                    string = "{}";
                }
                return AbstractC1258Mc0.j("- ", strF, ": ", AbstractC5868ln2.p0(400, string));
        }
    }
}
