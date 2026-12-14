package defpackage;

/* JADX INFO: renamed from: Xv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2477Xv extends AbstractC2957aw {
    public final Object a;
    public final String b;
    public final String c;
    public final String d;

    public C2477Xv(Object obj, String str, String str2, String str3) {
        this.a = obj;
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2477Xv)) {
            return false;
        }
        C2477Xv c2477Xv = (C2477Xv) obj;
        return AbstractC2894ag3.b(this.a, c2477Xv.a) && AbstractC2894ag3.b(this.b, c2477Xv.b) && AbstractC2894ag3.b(this.c, c2477Xv.c) && AbstractC2894ag3.b(this.d, c2477Xv.d);
    }

    public final int hashCode() {
        Object obj = this.a;
        return this.d.hashCode() + AbstractC9355yo2.d(AbstractC9355yo2.d((obj == null ? 0 : obj.hashCode()) * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SendInvite(to=");
        sb.append(this.a);
        sb.append(", platform=");
        sb.append(this.b);
        sb.append(", callId=");
        sb.append(this.c);
        sb.append(", mode=");
        return NK.h(sb, this.d, ")");
    }
}
