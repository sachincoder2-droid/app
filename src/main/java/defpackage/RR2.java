package defpackage;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class RR2 extends TR2 {
    public final JSONObject a;

    public RR2(JSONObject jSONObject) {
        this.a = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RR2) && AbstractC2894ag3.b(this.a, ((RR2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "No(answer=" + this.a + ")";
    }
}
