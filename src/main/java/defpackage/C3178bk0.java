package defpackage;

/* JADX INFO: renamed from: bk0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3178bk0 extends AbstractC4248fk0 {
    public final String f;

    public C3178bk0(String str) {
        super(EnumC4642hD.Y);
        this.f = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3178bk0) && AbstractC2894ag3.b(this.f, ((C3178bk0) obj).f);
    }

    public final int hashCode() {
        return this.f.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Safety(reason="), this.f, ")");
    }
}
