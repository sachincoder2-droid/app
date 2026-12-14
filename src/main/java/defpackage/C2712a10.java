package defpackage;

/* JADX INFO: renamed from: a10, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2712a10 extends AbstractC4318g10 {
    public final String c;
    public final boolean d;

    public C2712a10(String str, boolean z) {
        super(false, "needs_input");
        this.c = str;
        this.d = z;
    }

    @Override // defpackage.AbstractC4318g10
    public final String a() {
        boolean z = this.d;
        String str = this.c;
        return z ? AbstractC6079mb1.e("'", str, "' ek PDF hai: main uska text padh nahi sakti, isliye usme badlav nahi ho sakta. Kuch nahi badla. Boss se poochho: details bata dein to create_document se naya document bana doon?") : AbstractC6079mb1.e("'", str, "' aisi file hai jise main badal nahi sakti (sirf Word, Excel, PowerPoint aur text file). Kuch nahi badla. Boss se poochho: details bata dein to create_document se naya bana doon?");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2712a10)) {
            return false;
        }
        C2712a10 c2712a10 = (C2712a10) obj;
        return AbstractC2894ag3.b(this.c, c2712a10.c) && this.d == c2712a10.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + (this.c.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NotEditable(fileName=");
        sb.append(this.c);
        sb.append(", pdf=");
        return PU1.e(sb, this.d, ")");
    }
}
