package defpackage;

/* JADX INFO: renamed from: gu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4555gu extends AbstractC6101mf3 {
    public final EnumC3751du a;
    public final String b;

    public C4555gu(EnumC3751du enumC3751du, String str) {
        this.a = enumC3751du;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4555gu)) {
            return false;
        }
        C4555gu c4555gu = (C4555gu) obj;
        return this.a == c4555gu.a && AbstractC2894ag3.b(this.b, c4555gu.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NothingToRemove(field=");
        sb.append(this.a);
        sb.append(", value=");
        return NK.h(sb, this.b, ")");
    }
}
