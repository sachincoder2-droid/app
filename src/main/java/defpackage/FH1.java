package defpackage;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class FH1 extends AbstractC4480gc3 {
    public final int b;
    public final String c;
    public final String d;
    public final String e;
    public JSONObject f;

    public FH1(int i, String str, String str2, String str3) {
        this.b = i;
        this.c = str;
        this.d = str2;
        this.e = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FH1)) {
            return false;
        }
        FH1 fh1 = (FH1) obj;
        return this.b == fh1.b && AbstractC2894ag3.b(this.c, fh1.c) && AbstractC2894ag3.b(this.d, fh1.d) && AbstractC2894ag3.b(this.e, fh1.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + AbstractC9355yo2.d(AbstractC9355yo2.d(Integer.hashCode(this.b) * 31, this.c, 31), this.d, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Err(id=");
        sb.append(this.b);
        sb.append(", code=");
        sb.append(this.c);
        sb.append(", msg=");
        sb.append(this.d);
        sb.append(", reason=");
        return NK.h(sb, this.e, ")");
    }
}
