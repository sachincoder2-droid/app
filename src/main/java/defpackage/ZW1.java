package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ZW1 {
    public float a = 0.0f;
    public boolean b = true;
    public AbstractC6726p03 c = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZW1)) {
            return false;
        }
        ZW1 zw1 = (ZW1) obj;
        return Float.compare(this.a, zw1.a) == 0 && this.b == zw1.b && AbstractC2894ag3.b(this.c, zw1.c) && AbstractC2894ag3.b(null, null);
    }

    public final int hashCode() {
        int i = AbstractC7055qD2.i(Float.hashCode(this.a) * 31, 31, this.b);
        AbstractC6726p03 abstractC6726p03 = this.c;
        return (i + (abstractC6726p03 == null ? 0 : abstractC6726p03.hashCode())) * 31;
    }

    public final String toString() {
        return "RowColumnParentData(weight=" + this.a + ", fill=" + this.b + ", crossAxisAlignment=" + this.c + ", flowLayoutData=null)";
    }
}
