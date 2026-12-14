package defpackage;

/* JADX INFO: renamed from: km, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5593km {
    public final Integer a;

    public C5593km(Integer num) {
        this.a = num;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C5593km)) {
            return false;
        }
        C5593km c5593km = (C5593km) obj;
        Integer num = this.a;
        if (num == null) {
            return c5593km.a == null;
        }
        return num.equals(c5593km.a);
    }

    public final int hashCode() {
        Integer num = this.a;
        return (num == null ? 0 : num.hashCode()) ^ 1000003;
    }

    public final String toString() {
        return "ProductData{productId=" + this.a + "}";
    }
}
