package defpackage;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class IH1 extends AbstractC4480gc3 {
    public final int b;
    public final JSONObject c;

    public IH1(int i, JSONObject jSONObject) {
        this.b = i;
        this.c = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IH1)) {
            return false;
        }
        IH1 ih1 = (IH1) obj;
        return this.b == ih1.b && AbstractC2894ag3.b(this.c, ih1.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + (Integer.hashCode(this.b) * 31);
    }

    public final String toString() {
        return "Ok(id=" + this.b + ", body=" + this.c + ")";
    }
}
