package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class X00 extends AbstractC4318g10 {
    public final String c;

    public X00(String str) {
        super(false, "needs_input");
        this.c = str;
    }

    @Override // defpackage.AbstractC4318g10
    public final String a() {
        return NK.h(new StringBuilder("'"), this.c, "' me kya badalna hai? Boss se unke shabdon me poochho, phir instructions me wahi bhejo. Kuch nahi badla.");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof X00) && AbstractC2894ag3.b(this.c, ((X00) obj).c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("NeedsInstructions(fileName="), this.c, ")");
    }
}
