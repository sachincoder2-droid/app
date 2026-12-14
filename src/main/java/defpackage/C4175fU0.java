package defpackage;

import org.json.JSONObject;

/* JADX INFO: renamed from: fU0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4175fU0 {
    public final String a;
    public final JSONObject b;

    public C4175fU0(String str, JSONObject jSONObject) {
        this.a = str;
        this.b = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4175fU0)) {
            return false;
        }
        C4175fU0 c4175fU0 = (C4175fU0) obj;
        return AbstractC2894ag3.b(this.a, c4175fU0.a) && AbstractC2894ag3.b(this.b, c4175fU0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "MacroStep(tool=" + this.a + ", args=" + this.b + ")";
    }
}
