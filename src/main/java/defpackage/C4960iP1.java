package defpackage;

import android.content.Context;
import com.getmaya.android.R;
import java.nio.charset.Charset;
import java.security.MessageDigest;

/* JADX INFO: renamed from: iP1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4960iP1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ WU X;
    public final /* synthetic */ InterfaceC6123mk1 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;
    public final /* synthetic */ InterfaceC6123mk1 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4960iP1(Context context, Context context2, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, WU wu, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = context2;
        this.V = interfaceC6123mk1;
        this.W = interfaceC6123mk2;
        this.X = wu;
        this.Y = interfaceC6123mk3;
        this.Z = interfaceC6123mk4;
        this.a0 = interfaceC6123mk5;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4960iP1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4960iP1(this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        boolean zIsEqual;
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C4692hP1 c4692hP1 = new C4692hP1(this.U, null);
            this.S = 1;
            obj = AbstractC5030if3.h(executorC8203uX, c4692hP1, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        Kf3.f(this.V, false);
        String str = (String) this.W.getValue();
        String strA = Jf3.a((String) obj);
        if (strA.length() == 0) {
            zIsEqual = false;
        } else {
            String strA2 = Jf3.a(str);
            Charset charset = SD.a;
            zIsEqual = MessageDigest.isEqual(strA2.getBytes(charset), strA.getBytes(charset));
        }
        if (zIsEqual) {
            Kf3.h(this.X, this.Y, this.Z, this.U, this.a0, "licence");
        } else {
            this.Z.setValue(AbstractC8765wc3.h(this.T, R.string.settings_safety_applock_rec_licence_wrong, new Object[0]));
        }
        return UG2.a;
    }
}
