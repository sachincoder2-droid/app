package defpackage;

/* JADX INFO: renamed from: wN0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8700wN0 implements UU2 {
    public final UU2 a;
    public final int b;

    public C8700wN0(UU2 uu2, int i) {
        this.a = uu2;
        this.b = i;
    }

    @Override // defpackage.UU2
    public final int a(GY gy) {
        if ((this.b & 32) != 0) {
            return this.a.a(gy);
        }
        return 0;
    }

    @Override // defpackage.UU2
    public final int b(GY gy) {
        if ((this.b & 16) != 0) {
            return this.a.b(gy);
        }
        return 0;
    }

    @Override // defpackage.UU2
    public final int c(GY gy, EnumC8144uI0 enumC8144uI0) {
        if (((enumC8144uI0 == EnumC8144uI0.O ? 4 : 1) & this.b) != 0) {
            return this.a.c(gy, enumC8144uI0);
        }
        return 0;
    }

    @Override // defpackage.UU2
    public final int d(GY gy, EnumC8144uI0 enumC8144uI0) {
        if (((enumC8144uI0 == EnumC8144uI0.O ? 8 : 2) & this.b) != 0) {
            return this.a.d(gy, enumC8144uI0);
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8700wN0)) {
            return false;
        }
        C8700wN0 c8700wN0 = (C8700wN0) obj;
        if (AbstractC2894ag3.b(this.a, c8700wN0.a)) {
            if (this.b == c8700wN0.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(");
        sb.append(this.a);
        sb.append(" only ");
        StringBuilder sb2 = new StringBuilder("WindowInsetsSides(");
        StringBuilder sb3 = new StringBuilder();
        int i = this.b;
        int i2 = Eg3.b;
        if ((i & i2) == i2) {
            Eg3.h(sb3, "Start");
        }
        int i3 = Eg3.d;
        if ((i & i3) == i3) {
            Eg3.h(sb3, "Left");
        }
        if ((i & 16) == 16) {
            Eg3.h(sb3, "Top");
        }
        int i4 = Eg3.c;
        if ((i & i4) == i4) {
            Eg3.h(sb3, "End");
        }
        int i5 = Eg3.e;
        if ((i & i5) == i5) {
            Eg3.h(sb3, "Right");
        }
        if ((i & 32) == 32) {
            Eg3.h(sb3, "Bottom");
        }
        sb2.append(sb3.toString());
        sb2.append(')');
        sb.append((Object) sb2.toString());
        sb.append(')');
        return sb.toString();
    }
}
