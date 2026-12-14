package defpackage;

/* JADX INFO: renamed from: ym, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9344ym {
    public final int a = 0;
    public final C0377Dp2 b;

    public C9344ym(C0377Dp2 c0377Dp2) {
        if (c0377Dp2 == null) {
            throw new NullPointerException("Null surfaceOutput");
        }
        this.b = c0377Dp2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C9344ym)) {
            return false;
        }
        C9344ym c9344ym = (C9344ym) obj;
        return this.a == c9344ym.a && this.b.equals(c9344ym.b);
    }

    public final int hashCode() {
        return ((this.a ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    public final String toString() {
        return "Event{eventCode=" + this.a + ", surfaceOutput=" + this.b + "}";
    }
}
