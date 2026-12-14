package defpackage;

/* JADX INFO: renamed from: gR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4430gR {
    public static final C1495Oj1 a;

    static {
        C4448gV1 c4448gV1 = GM.c;
        int i = c4448gV1.c;
        C3092bR c3092bR = new C3092bR(c4448gV1, c4448gV1, 1);
        C7219qq1 c7219qq1 = GM.t;
        int i2 = c7219qq1.c << 6;
        int i3 = c4448gV1.c;
        int i4 = i2 | i3;
        C3627dR c3627dR = new C3627dR(c4448gV1, c7219qq1, 0);
        int i5 = (i3 << 6) | c7219qq1.c;
        C3627dR c3627dR2 = new C3627dR(c7219qq1, c4448gV1, 0);
        C1495Oj1 c1495Oj1 = VB0.a;
        C1495Oj1 c1495Oj2 = new C1495Oj1();
        c1495Oj2.i(i | (i << 6), c3092bR);
        c1495Oj2.i(i4, c3627dR);
        c1495Oj2.i(i5, c3627dR2);
        a = c1495Oj2;
    }
}
