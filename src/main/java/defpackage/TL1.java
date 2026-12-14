package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class TL1 {
    public static final TL1 d = new TL1(0.0f, new C7875tI(0.0f, 0.0f), 0);
    public final float a;
    public final C7875tI b;
    public final int c;

    public TL1(float f, C7875tI c7875tI, int i) {
        this.a = f;
        this.b = c7875tI;
        this.c = i;
        if (!(!Float.isNaN(f))) {
            throw new IllegalArgumentException("current must not be NaN".toString());
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TL1)) {
            return false;
        }
        TL1 tl1 = (TL1) obj;
        return this.a == tl1.a && AbstractC2894ag3.b(this.b, tl1.b) && this.c == tl1.c;
    }

    public final int hashCode() {
        return ((this.b.hashCode() + (Float.hashCode(this.a) * 31)) * 31) + this.c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProgressBarRangeInfo(current=");
        sb.append(this.a);
        sb.append(", range=");
        sb.append(this.b);
        sb.append(", steps=");
        return AbstractC3708dj.k(sb, this.c, ')');
    }
}
