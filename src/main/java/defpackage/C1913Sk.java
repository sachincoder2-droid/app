package defpackage;

import java.util.Comparator;
import org.json.JSONObject;

/* JADX INFO: renamed from: Sk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1913Sk implements Comparator {
    public final /* synthetic */ int a;
    public final /* synthetic */ JSONObject b;

    public /* synthetic */ C1913Sk(int i, JSONObject jSONObject) {
        this.a = i;
        this.b = jSONObject;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                JSONObject jSONObject = this.b;
                return B52.c(Long.valueOf(jSONObject.optLong((String) obj, 0L)), Long.valueOf(jSONObject.optLong((String) obj2, 0L)));
            case 1:
                JSONObject jSONObject2 = this.b;
                JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject((String) obj);
                Long lValueOf = Long.valueOf(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optLong("at") : 0L);
                JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject((String) obj2);
                return B52.c(lValueOf, Long.valueOf(jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optLong("at") : 0L));
            default:
                JSONObject jSONObject3 = this.b;
                return B52.c(Long.valueOf(jSONObject3.optLong((String) obj2)), Long.valueOf(jSONObject3.optLong((String) obj)));
        }
    }
}
