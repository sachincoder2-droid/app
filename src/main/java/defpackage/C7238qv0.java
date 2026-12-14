package defpackage;

/* JADX INFO: renamed from: qv0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7238qv0 {
    public final String a;
    public final boolean b;
    public final InterfaceC4013es1 c;
    public final InterfaceC1635Ps1 d;
    public final long e;
    public final InterfaceC8830wr1 f;
    public final EnumC0616Fx1 g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final boolean k;
    public final boolean l;
    public final EnumC7505rv0 m;
    public final boolean n;

    public C7238qv0(String str, boolean z, InterfaceC4013es1 interfaceC4013es1, InterfaceC1635Ps1 interfaceC1635Ps1, long j, InterfaceC8830wr1 interfaceC8830wr1, EnumC0616Fx1 enumC0616Fx1, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, EnumC7505rv0 enumC7505rv0, boolean z7) {
        this.a = str;
        this.b = z;
        this.c = interfaceC4013es1;
        this.d = interfaceC1635Ps1;
        this.e = j;
        this.f = interfaceC8830wr1;
        this.g = enumC0616Fx1;
        this.h = z2;
        this.i = z3;
        this.j = z4;
        this.k = z5;
        this.l = z6;
        this.m = enumC7505rv0;
        this.n = z7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7238qv0)) {
            return false;
        }
        C7238qv0 c7238qv0 = (C7238qv0) obj;
        return AbstractC2894ag3.b(this.a, c7238qv0.a) && this.b == c7238qv0.b && AbstractC2894ag3.b(this.c, c7238qv0.c) && AbstractC2894ag3.b(this.d, c7238qv0.d) && this.e == c7238qv0.e && AbstractC2894ag3.b(this.f, c7238qv0.f) && this.g == c7238qv0.g && this.h == c7238qv0.h && this.i == c7238qv0.i && this.j == c7238qv0.j && this.k == c7238qv0.k && this.l == c7238qv0.l && this.m == c7238qv0.m && this.n == c7238qv0.n;
    }

    public final int hashCode() {
        int i = AbstractC7055qD2.i(this.a.hashCode() * 31, 31, this.b);
        InterfaceC4013es1 interfaceC4013es1 = this.c;
        int iB = PU1.b(this.e, (this.d.hashCode() + ((i + (interfaceC4013es1 == null ? 0 : interfaceC4013es1.hashCode())) * 31)) * 31, 31);
        InterfaceC8830wr1 interfaceC8830wr1 = this.f;
        return Boolean.hashCode(this.n) + ((this.m.hashCode() + AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC7055qD2.i((this.g.hashCode() + ((iB + (interfaceC8830wr1 != null ? interfaceC8830wr1.hashCode() : 0)) * 31)) * 31, 31, this.h), 31, this.i), 31, this.j), 31, this.k), 31, this.l)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Facts(storedVoice=");
        sb.append(this.a);
        sb.append(", tierAllows=");
        sb.append(this.b);
        sb.append(", support=");
        sb.append(this.c);
        sb.append(", pack=");
        sb.append(this.d);
        sb.append(", packBytes=");
        sb.append(this.e);
        sb.append(", speed=");
        sb.append(this.f);
        sb.append(", key=");
        sb.append(this.g);
        sb.append(", hasServerKey=");
        sb.append(this.h);
        sb.append(", ownPack=");
        sb.append(this.i);
        sb.append(", earlier=");
        sb.append(this.j);
        sb.append(", updateOffered=");
        sb.append(this.k);
        sb.append(", announceAllows=");
        sb.append(this.l);
        sb.append(", planVoice=");
        sb.append(this.m);
        sb.append(", lateAnnounces=");
        return PU1.e(sb, this.n, ")");
    }
}
