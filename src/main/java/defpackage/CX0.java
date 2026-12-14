package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class CX0 extends AbstractC1743Qt1 {
    public final String c;
    public final AbstractC8517vg3 d;
    public final Integer e;

    public CX0(String str, AbstractC8517vg3 abstractC8517vg3, Integer num) {
        this.c = str;
        this.d = abstractC8517vg3;
        this.e = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CX0)) {
            return false;
        }
        CX0 cx0 = (CX0) obj;
        return AbstractC2894ag3.b(this.c, cx0.c) && AbstractC2894ag3.b(this.d, cx0.d) && AbstractC2894ag3.b(this.e, cx0.e);
    }

    public final int hashCode() {
        int iHashCode = (this.d.hashCode() + (this.c.hashCode() * 31)) * 31;
        Integer num = this.e;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "Answer(game=" + this.c + ", reply=" + this.d + ", size=" + this.e + ")";
    }
}
