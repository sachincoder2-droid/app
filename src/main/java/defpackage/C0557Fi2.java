package defpackage;

import org.json.JSONObject;

/* JADX INFO: renamed from: Fi2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0557Fi2 {
    public final boolean a;
    public final JSONObject b;

    public C0557Fi2(JSONObject jSONObject, boolean z) {
        this.a = z;
        this.b = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0557Fi2)) {
            return false;
        }
        C0557Fi2 c0557Fi2 = (C0557Fi2) obj;
        return this.a == c0557Fi2.a && AbstractC2894ag3.b(this.b, c0557Fi2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Refused(invited=" + this.a + ", result=" + this.b + ")";
    }
}
