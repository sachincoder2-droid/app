package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class Z00 extends AbstractC4318g10 {
    public final String c;

    public Z00(String str) {
        super(false, "error");
        this.c = str;
    }

    @Override // defpackage.AbstractC4318g10
    public final String a() {
        return NK.h(new StringBuilder("Is phone pe document badalne ka tareeka abhi load nahi hua (app band karke dobara kholo). '"), this.c, "' waisa hi hai. Boss poora naya text bolein to content me bhejo, main seedha likh dungi.");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Z00) && AbstractC2894ag3.b(this.c, ((Z00) obj).c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("NoWriter(fileName="), this.c, ")");
    }
}
