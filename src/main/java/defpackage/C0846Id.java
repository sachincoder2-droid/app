package defpackage;

/* JADX INFO: renamed from: Id, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0846Id {
    public final Object a;
    public final int b;
    public final int c;
    public final String d;

    public C0846Id(Object obj, int i, int i2, String str) {
        this.a = obj;
        this.b = i;
        this.c = i2;
        this.d = str;
        if (i > i2) {
            throw new IllegalArgumentException("Reversed range is not supported".toString());
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0846Id)) {
            return false;
        }
        C0846Id c0846Id = (C0846Id) obj;
        return AbstractC2894ag3.b(this.a, c0846Id.a) && this.b == c0846Id.b && this.c == c0846Id.c && AbstractC2894ag3.b(this.d, c0846Id.d);
    }

    public final int hashCode() {
        Object obj = this.a;
        return this.d.hashCode() + AbstractC0707Gu0.q(this.c, AbstractC0707Gu0.q(this.b, (obj == null ? 0 : obj.hashCode()) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Range(item=");
        sb.append(this.a);
        sb.append(", start=");
        sb.append(this.b);
        sb.append(", end=");
        sb.append(this.c);
        sb.append(", tag=");
        return AbstractC6079mb1.g(sb, this.d, ')');
    }

    public C0846Id(Object obj, int i, int i2) {
        this(obj, i, i2, "");
    }
}
