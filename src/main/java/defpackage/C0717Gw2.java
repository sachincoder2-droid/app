package defpackage;

/* JADX INFO: renamed from: Gw2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0717Gw2 {
    public final C3208br2 A;
    public final int B;
    public final int a;
    public final String b;
    public final IO0 c;
    public final String d;
    public final String e;
    public final boolean f;
    public final C7787sy2 g;
    public volatile boolean h;
    public final long i;
    public final long j;
    public final C6029mP0 l;
    public volatile Integer m;
    public volatile Long n;
    public volatile long p;
    public volatile boolean q;
    public volatile Long r;
    public volatile int s;
    public volatile boolean t;
    public volatile int u;
    public volatile long v;
    public volatile boolean w;
    public final String x;
    public C1003Jq0 y;
    public final C3208br2 z;
    public final C7511rw2 k = new C7511rw2();
    public volatile int C = 1;
    public volatile EnumC0925Iw2 o = EnumC0925Iw2.O;

    public C0717Gw2(int i, String str, IO0 io0, String str2, String str3, int i2, String str4, boolean z, C7787sy2 c7787sy2, boolean z2, long j) {
        this.a = i;
        this.b = str;
        this.c = io0;
        this.d = str3;
        this.B = i2;
        this.e = str4;
        this.f = z;
        this.g = c7787sy2;
        this.h = z2;
        this.i = j;
        this.j = c7787sy2.d;
        this.l = new C6029mP0(str, z);
        IO0 io1 = IO0.UBUNTU;
        String str5 = io0 == io1 ? "ubuntu" : "termux";
        if (io0 == io1 || AbstractC8011tn2.o(str2) || str2.equals("/data/data/com.termux/files/home")) {
            str2 = "~";
        } else if (AbstractC8011tn2.u(str2, "/data/data/com.termux/files/home".concat("/"), false)) {
            str2 = "~/".concat(AbstractC5868ln2.X("/data/data/com.termux/files/home".concat("/"), str2));
        }
        this.x = AbstractC6079mb1.f("maya@", str5, ":", str2, " $");
        this.z = new C3208br2(new C0613Fw2(this, 1));
        this.A = new C3208br2(new C0613Fw2(this, 0));
    }

    public final boolean a() {
        return this.C == 1 || this.C == 2;
    }

    public final boolean b() {
        return this.C == 1 && this.h;
    }
}
