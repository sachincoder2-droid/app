package defpackage;

import org.json.JSONObject;

/* JADX INFO: renamed from: iR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4966iR {
    public final int a;
    public final JSONObject b;

    public C4966iR(int i, JSONObject jSONObject) {
        this.a = i;
        this.b = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4966iR)) {
            return false;
        }
        C4966iR c4966iR = (C4966iR) obj;
        return this.a == c4966iR.a && AbstractC2894ag3.b(this.b, c4966iR.b);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        JSONObject jSONObject = this.b;
        return iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode());
    }

    public final String toString() {
        return "FormAnswer(code=" + this.a + ", json=" + this.b + ")";
    }
}
