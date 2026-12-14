package defpackage;

/* JADX INFO: renamed from: oA0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6505oA0 extends AbstractC8780wf3 {
    public final int a;
    public final String b;

    public C6505oA0(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6505oA0)) {
            return false;
        }
        C6505oA0 c6505oA0 = (C6505oA0) obj;
        return this.a == c6505oA0.a && AbstractC2894ag3.b(this.b, c6505oA0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HttpError(status=");
        sb.append(this.a);
        sb.append(", body=");
        return NK.h(sb, this.b, ")");
    }
}
