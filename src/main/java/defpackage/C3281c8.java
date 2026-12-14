package defpackage;

/* JADX INFO: renamed from: c8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3281c8 extends E93 {
    public final C3816e8 b;

    public C3281c8(C3816e8 c3816e8) {
        this.b = c3816e8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3281c8) && AbstractC2894ag3.b(this.b, ((C3281c8) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "Ok(rules=" + this.b + ")";
    }
}
