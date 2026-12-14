package defpackage;

import org.json.JSONObject;

/* JADX INFO: renamed from: hd0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4750hd0 extends AbstractC5018id0 {
    public final JSONObject a;

    public C4750hd0(JSONObject jSONObject) {
        this.a = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4750hd0) && AbstractC2894ag3.b(this.a, ((C4750hd0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Refused(answer=" + this.a + ")";
    }
}
