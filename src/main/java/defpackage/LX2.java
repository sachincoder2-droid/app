package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class LX2 extends MX2 {
    public final String a;

    public LX2(String str) {
        this.a = str;
    }

    @Override // defpackage.MX2
    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LX2) {
            return AbstractC2894ag3.b(this.a, ((LX2) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        String str = this.a;
        return EnumC6357nd1.O.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return "Playing(title=" + this.a + ", ad=" + EnumC6357nd1.O + ")";
    }
}
