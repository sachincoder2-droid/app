package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: renamed from: yx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC9388yx implements Runnable {
    public final /* synthetic */ int O;
    public final /* synthetic */ C0406Dx P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ C6750p52 R;
    public final /* synthetic */ QI2 S;

    public /* synthetic */ RunnableC9388yx(C0406Dx c0406Dx, String str, C6750p52 c6750p52, QI2 qi2, int i) {
        this.O = i;
        this.P = c0406Dx;
        this.Q = str;
        this.R = c6750p52;
        this.S = qi2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.O) {
            case 0:
                C0406Dx c0406Dx = this.P;
                String str = this.Q;
                C6750p52 c6750p52 = this.R;
                QI2 qi2 = this.S;
                c0406Dx.getClass();
                c0406Dx.toString();
                c0406Dx.O.g(str, c6750p52, qi2);
                c0406Dx.o();
                c0406Dx.B();
                c0406Dx.I();
                if (c0406Dx.n0 == 4) {
                    c0406Dx.y();
                }
                break;
            case 1:
                C0406Dx c0406Dx2 = this.P;
                c0406Dx2.getClass();
                c0406Dx2.toString();
                c0406Dx2.O.g(this.Q, this.R, this.S);
                c0406Dx2.I();
                break;
            default:
                C0406Dx c0406Dx3 = this.P;
                c0406Dx3.getClass();
                c0406Dx3.toString();
                C5050ik c5050ik = c0406Dx3.O;
                LinkedHashMap linkedHashMap = c5050ik.a;
                String str2 = this.Q;
                OI2 oi2 = (OI2) linkedHashMap.get(str2);
                C6750p52 c6750p53 = this.R;
                QI2 qi3 = this.S;
                if (oi2 == null) {
                    oi2 = new OI2(c6750p53, qi3);
                    linkedHashMap.put(str2, oi2);
                }
                oi2.d = true;
                c5050ik.g(str2, c6750p53, qi3);
                c0406Dx3.I();
                break;
        }
    }
}
