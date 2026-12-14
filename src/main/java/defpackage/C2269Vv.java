package defpackage;

/* JADX INFO: renamed from: Vv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2269Vv extends AbstractC2957aw {
    public final Object a;
    public final String b;
    public final String c;
    public final String d;

    public C2269Vv(Object obj, String str, String str2, String str3) {
        this.a = obj;
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2269Vv)) {
            return false;
        }
        C2269Vv c2269Vv = (C2269Vv) obj;
        return AbstractC2894ag3.b(this.a, c2269Vv.a) && AbstractC2894ag3.b(this.b, c2269Vv.b) && AbstractC2894ag3.b(this.c, c2269Vv.c) && AbstractC2894ag3.b(this.d, c2269Vv.d);
    }

    public final int hashCode() {
        Object obj = this.a;
        return this.d.hashCode() + AbstractC9355yo2.d(AbstractC9355yo2.d((obj == null ? 0 : obj.hashCode()) * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SendEnd(to=");
        sb.append(this.a);
        sb.append(", platform=");
        sb.append(this.b);
        sb.append(", callId=");
        sb.append(this.c);
        sb.append(", reason=");
        return NK.h(sb, this.d, ")");
    }
}
