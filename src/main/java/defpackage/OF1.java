package defpackage;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class OF1 extends SF1 {
    public final String a;
    public final String b;
    public final String c;
    public final JSONObject d;

    public OF1(String str, String str2, String str3, JSONObject jSONObject) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OF1)) {
            return false;
        }
        OF1 of1 = (OF1) obj;
        return AbstractC2894ag3.b(this.a, of1.a) && AbstractC2894ag3.b(this.b, of1.b) && AbstractC2894ag3.b(this.c, of1.c) && AbstractC2894ag3.b(this.d, of1.d);
    }

    public final int hashCode() {
        int iD = AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31);
        JSONObject jSONObject = this.d;
        return iD + (jSONObject == null ? 0 : jSONObject.hashCode());
    }

    public final String toString() {
        return "Err(code=" + this.a + ", msg=" + this.b + ", reason=" + this.c + ", frame=" + this.d + ")";
    }

    public /* synthetic */ OF1(String str) {
        this(str, "", "", null);
    }
}
