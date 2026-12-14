package defpackage;

/* JADX INFO: renamed from: m5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5943m5 extends AbstractC6479o5 {
    public final XS a;
    public final String b;

    public C5943m5(XS xs) {
        this.a = xs;
        this.b = "i" + xs.a;
    }

    @Override // defpackage.AbstractC6479o5
    public final String a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5943m5) && AbstractC2894ag3.b(this.a, ((C5943m5) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Entry(item=" + this.a + ")";
    }
}
