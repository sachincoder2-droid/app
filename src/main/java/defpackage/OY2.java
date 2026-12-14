package defpackage;

import android.content.Context;
import android.os.Handler;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class OY2 extends JY2 implements InterfaceC0259Cm0, InterfaceC0363Dm0 {
    public static final C9550zY2 i = QY2.a;
    public final Context b;
    public final Handler c;
    public final C9550zY2 d;
    public final Set e;
    public final IN f;
    public C8754wa2 g;
    public QJ h;

    public OY2(Context context, Handler handler, IN in) {
        super("com.google.android.gms.signin.internal.ISignInCallbacks", 0);
        this.b = context;
        this.c = handler;
        this.f = in;
        this.e = (Set) in.b;
        this.d = i;
    }

    @Override // defpackage.InterfaceC0259Cm0
    public final void a(int i2) {
        QJ qj = this.h;
        EY2 ey2 = (EY2) ((C0467Em0) qj.T).j.get((C9307ye) qj.Q);
        if (ey2 != null) {
            if (ey2.i) {
                ey2.q(new VQ(17));
            } else {
                ey2.a(i2);
            }
        }
    }

    @Override // defpackage.InterfaceC0363Dm0
    public final void b(VQ vq) {
        this.h.f(vq);
    }

    @Override // defpackage.InterfaceC0259Cm0
    public final void c() {
        this.g.x(this);
    }
}
