package defpackage;

/* JADX INFO: renamed from: Uv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2165Uv extends AbstractC2957aw {
    public final Object a;
    public final String b;
    public final String c;

    public C2165Uv(Object obj, String str, String str2) {
        this.a = obj;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2165Uv)) {
            return false;
        }
        C2165Uv c2165Uv = (C2165Uv) obj;
        return AbstractC2894ag3.b(this.a, c2165Uv.a) && AbstractC2894ag3.b(this.b, c2165Uv.b) && AbstractC2894ag3.b(this.c, c2165Uv.c);
    }

    public final int hashCode() {
        Object obj = this.a;
        return this.c.hashCode() + AbstractC9355yo2.d((obj == null ? 0 : obj.hashCode()) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SendAccept(to=");
        sb.append(this.a);
        sb.append(", callId=");
        sb.append(this.b);
        sb.append(", mode=");
        return NK.h(sb, this.c, ")");
    }
}
