package defpackage;

/* JADX INFO: renamed from: zv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9648zv extends Df3 {
    public final String b;
    public final C9112xv c;

    public C9648zv(String str, C9112xv c9112xv) {
        this.b = str;
        this.c = c9112xv;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9648zv)) {
            return false;
        }
        C9648zv c9648zv = (C9648zv) obj;
        return AbstractC2894ag3.b(this.b, c9648zv.b) && AbstractC2894ag3.b(this.c, c9648zv.c);
    }

    public final int hashCode() {
        String str = this.b;
        return this.c.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return "Forward(number=" + this.b + ", seen=" + this.c + ")";
    }
}
