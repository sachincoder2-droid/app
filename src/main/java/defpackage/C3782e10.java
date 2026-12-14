package defpackage;

/* JADX INFO: renamed from: e10, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3782e10 extends AbstractC4318g10 {
    public final String c;
    public final String d;

    public C3782e10(String str, String str2) {
        super(false, "error");
        this.c = str;
        this.d = str2;
    }

    @Override // defpackage.AbstractC4318g10
    public final String a() {
        return AbstractC1329Mu.j(new StringBuilder("'"), this.c, "' me naya version likh nahi paayi (", AbstractC5868ln2.p0(120, this.d), "). Purana document jaisa tha waisa hi hai, kuch nahi badla.");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3782e10)) {
            return false;
        }
        C3782e10 c3782e10 = (C3782e10) obj;
        return AbstractC2894ag3.b(this.c, c3782e10.c) && AbstractC2894ag3.b(this.d, c3782e10.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + (this.c.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WriteFailed(fileName=");
        sb.append(this.c);
        sb.append(", error=");
        return NK.h(sb, this.d, ")");
    }
}
