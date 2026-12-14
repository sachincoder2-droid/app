package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class FX0 extends AbstractC1743Qt1 {
    public final String c;
    public final String d;

    public FX0(String str, String str2) {
        this.c = str;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FX0)) {
            return false;
        }
        FX0 fx0 = (FX0) obj;
        return AbstractC2894ag3.b(this.c, fx0.c) && AbstractC2894ag3.b(this.d, fx0.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + (this.c.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Matched(game=");
        sb.append(this.c);
        sb.append(", room=");
        return NK.h(sb, this.d, ")");
    }
}
