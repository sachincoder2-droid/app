package defpackage;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class QF1 extends SF1 {
    public final JSONObject a;

    public QF1(JSONObject jSONObject) {
        this.a = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof QF1) && AbstractC2894ag3.b(this.a, ((QF1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Ok(body=" + this.a + ")";
    }
}
