package defpackage;

/* JADX INFO: renamed from: Gd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0638Gd {
    public final Object a;
    public final int b;
    public int c;
    public final String d;

    public /* synthetic */ C0638Gd(Object obj, int i, int i2, int i3) {
        this(obj, i, (i3 & 4) != 0 ? Integer.MIN_VALUE : i2, "");
    }

    public final C0846Id a(int i) {
        int i2 = this.c;
        if (i2 != Integer.MIN_VALUE) {
            i = i2;
        }
        if (i == Integer.MIN_VALUE) {
            throw new IllegalStateException("Item.end should be set first".toString());
        }
        return new C0846Id(this.a, this.b, i, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0638Gd)) {
            return false;
        }
        C0638Gd c0638Gd = (C0638Gd) obj;
        return AbstractC2894ag3.b(this.a, c0638Gd.a) && this.b == c0638Gd.b && this.c == c0638Gd.c && AbstractC2894ag3.b(this.d, c0638Gd.d);
    }

    public final int hashCode() {
        Object obj = this.a;
        return this.d.hashCode() + AbstractC0707Gu0.q(this.c, AbstractC0707Gu0.q(this.b, (obj == null ? 0 : obj.hashCode()) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MutableRange(item=");
        sb.append(this.a);
        sb.append(", start=");
        sb.append(this.b);
        sb.append(", end=");
        sb.append(this.c);
        sb.append(", tag=");
        return AbstractC6079mb1.g(sb, this.d, ')');
    }

    public C0638Gd(Object obj, int i, int i2, String str) {
        this.a = obj;
        this.b = i;
        this.c = i2;
        this.d = str;
    }
}
