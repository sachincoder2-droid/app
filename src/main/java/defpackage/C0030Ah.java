package defpackage;

import android.content.Intent;
import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: Ah, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0030Ah extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C8322uy1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0030Ah(int i, C8322uy1 c8322uy1) {
        super(1);
        this.P = i;
        this.Q = c8322uy1;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        Intent intent;
        int i = 1;
        switch (this.P) {
            case 0:
                ((Boolean) obj).getClass();
                AbstractC6494o8.o(1, this.Q);
                return UG2.a;
            case 1:
                ((Boolean) obj).getClass();
                AbstractC6494o8.o(1, this.Q);
                return UG2.a;
            case 2:
                AbstractC6494o8.o(1, this.Q);
                return UG2.a;
            case 3:
                int iIntValue = ((Number) obj).intValue();
                C8322uy1 c8322uy1 = this.Q;
                int i2 = iIntValue * 25;
                return new C0554Fi(new Integer[]{Integer.valueOf(c8322uy1.h() + i2), Integer.valueOf(c8322uy1.h() - i2)}, 0);
            case 4:
                AbstractC3167bh3.a = new C8250uh(5, this.Q);
                return new C2501Yb(i);
            case 5:
                this.Q.i(((Number) obj).intValue());
                return UG2.a;
            case 6:
                this.Q.i(((Number) IP0.a.get(((Number) obj).intValue())).intValue());
                return UG2.a;
            case 7:
                C8322uy1 c8322uy2 = this.Q;
                Za3.f(c8322uy2.h() + 1, c8322uy2);
                return UG2.a;
            case 8:
                G2 g2 = (G2) obj;
                if (g2.O == -1 && (intent = g2.P) != null) {
                    GD0 gd0 = MayaForegroundService.T5;
                    MayaForegroundService.D7 = intent;
                }
                Za3.f(this.Q.h() + 1, this.Q);
                return UG2.a;
            case 9:
                this.Q.i(((Number) obj).intValue());
                return UG2.a;
            case 10:
                this.Q.i(((Number) obj).intValue());
                return UG2.a;
            case 11:
                this.Q.i((int) ((Number) obj).floatValue());
                return UG2.a;
            default:
                this.Q.i((int) ((Number) obj).floatValue());
                return UG2.a;
        }
    }
}
