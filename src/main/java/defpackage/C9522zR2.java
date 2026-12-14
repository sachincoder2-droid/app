package defpackage;

/* JADX INFO: renamed from: zR2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9522zR2 {
    public final int a;
    public final int b;
    public final String c;
    public final int d;
    public final Integer e;

    public C9522zR2(int i, int i2, String str, int i3, Integer num) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = i3;
        this.e = num;
    }

    public static C9522zR2 a(C9522zR2 c9522zR2, int i, int i2, String str, int i3, Integer num, int i4) {
        if ((i4 & 1) != 0) {
            i = c9522zR2.a;
        }
        int i5 = i;
        if ((i4 & 2) != 0) {
            i2 = c9522zR2.b;
        }
        int i6 = i2;
        if ((i4 & 4) != 0) {
            str = c9522zR2.c;
        }
        String str2 = str;
        if ((i4 & 8) != 0) {
            i3 = c9522zR2.d;
        }
        int i7 = i3;
        if ((i4 & 16) != 0) {
            num = c9522zR2.e;
        }
        c9522zR2.getClass();
        return new C9522zR2(i5, i6, str2, i7, num);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9522zR2)) {
            return false;
        }
        C9522zR2 c9522zR2 = (C9522zR2) obj;
        return this.a == c9522zR2.a && this.b == c9522zR2.b && AbstractC2894ag3.b(this.c, c9522zR2.c) && this.d == c9522zR2.d && AbstractC2894ag3.b(this.e, c9522zR2.e);
    }

    public final int hashCode() {
        int iQ = AbstractC0707Gu0.q(this.d, AbstractC9355yo2.d(AbstractC0707Gu0.q(this.b, Integer.hashCode(this.a) * 31, 31), this.c, 31), 31);
        Integer num = this.e;
        return iQ + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "Ui(status=" + this.a + ", alerts=" + this.b + ", last=" + this.c + ", faces=" + this.d + ", problem=" + this.e + ")";
    }
}
