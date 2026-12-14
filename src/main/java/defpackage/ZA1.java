package defpackage;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class ZA1 extends AbstractC2762aB1 {
    public final JSONObject a;

    public ZA1(JSONObject jSONObject) {
        this.a = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ZA1) && AbstractC2894ag3.b(this.a, ((ZA1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Refused(answer=" + this.a + ")";
    }
}
