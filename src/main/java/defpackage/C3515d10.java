package defpackage;

/* JADX INFO: renamed from: d10, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3515d10 extends AbstractC4318g10 {
    public final String c;

    public C3515d10(String str) {
        super(false, "needs_input");
        this.c = str;
    }

    @Override // defpackage.AbstractC4318g10
    public final String a() {
        return NK.h(new StringBuilder("'"), this.c, "' khula par uska text main padh nahi paayi (file kharab hai ya kisi aur app ne aise save ki hai). Kuch nahi badla. Boss se poochho: poori baat bata dein to create_document se naya bana doon?");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3515d10) && AbstractC2894ag3.b(this.c, ((C3515d10) obj).c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Unreadable(fileName="), this.c, ")");
    }
}
