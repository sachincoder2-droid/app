package defpackage;

/* JADX INFO: renamed from: Ow1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1547Ow1 {
    public final int a;
    public final EnumC2866ab0 b;
    public final boolean c;
    public final float d;
    public final String e;

    public C1547Ow1(int i, EnumC2866ab0 enumC2866ab0, boolean z, float f, String str) {
        this.a = i;
        this.b = enumC2866ab0;
        this.c = z;
        this.d = f;
        this.e = str;
    }

    public final boolean a() {
        EnumC2866ab0 enumC2866ab0 = this.b;
        return (enumC2866ab0 == null || enumC2866ab0 == EnumC2866ab0.R || this.c || (enumC2866ab0 != EnumC2866ab0.Q && enumC2866ab0 != EnumC2866ab0.O)) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1547Ow1)) {
            return false;
        }
        C1547Ow1 c1547Ow1 = (C1547Ow1) obj;
        return this.a == c1547Ow1.a && this.b == c1547Ow1.b && this.c == c1547Ow1.c && Float.compare(this.d, c1547Ow1.d) == 0 && AbstractC2894ag3.b(this.e, c1547Ow1.e);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        EnumC2866ab0 enumC2866ab0 = this.b;
        return this.e.hashCode() + AbstractC1258Mc0.g(this.d, AbstractC7055qD2.i((iHashCode + (enumC2866ab0 == null ? 0 : enumC2866ab0.hashCode())) * 31, 31, this.c), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Frame(faces=");
        sb.append(this.a);
        sb.append(", kind=");
        sb.append(this.b);
        sb.append(", owner=");
        sb.append(this.c);
        sb.append(", yaw=");
        sb.append(this.d);
        sb.append(", who=");
        return NK.h(sb, this.e, ")");
    }
}
