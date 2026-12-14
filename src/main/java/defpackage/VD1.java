package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import java.io.File;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Base64;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class VD1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C0772Hk1 S;
    public String T;
    public CD1 U;
    public Context V;
    public int W;
    public /* synthetic */ Object X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ CD1 Z;
    public final /* synthetic */ Context a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VD1(String str, CD1 cd1, Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.Y = str;
        this.Z = cd1;
        this.a0 = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((VD1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        VD1 vd1 = new VD1(this.Y, this.Z, this.a0, interfaceC4174fU);
        vd1.X = obj;
        return vd1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C0772Hk1 c0772Hk1;
        String str;
        CD1 cd1;
        Context context;
        Object nu1;
        XU xu = XU.O;
        int i = this.W;
        if (i == 0) {
            Gg3.i(obj);
            WU wu = (WU) this.X;
            c0772Hk1 = WD1.a;
            this.X = wu;
            this.S = c0772Hk1;
            str = this.Y;
            this.T = str;
            cd1 = this.Z;
            this.U = cd1;
            Context context2 = this.a0;
            this.V = context2;
            this.W = 1;
            if (c0772Hk1.d(this, null) == xu) {
                return xu;
            }
            context = context2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            context = this.V;
            cd1 = this.U;
            str = this.T;
            c0772Hk1 = this.S;
            Gg3.i(obj);
        }
        try {
            try {
                C0772Hk1 c0772Hk2 = WD1.a;
                O2 o2A = WD1.a();
                char[] charArray = str.toCharArray();
                try {
                    byte[] bArr = new byte[16];
                    new SecureRandom().nextBytes(bArr);
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    byte[] bArrU = AbstractC7956tb3.u(charArray, bArr, 20000);
                    Arrays.fill(bArrU, 0, bArrU.length, (byte) 0);
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                    int iJ = jElapsedRealtime2 <= 0 ? 1000000 : (int) AbstractC9316yf3.j((((long) 20000) * 250) / jElapsedRealtime2, 100000L, 1000000L);
                    SharedPreferences.Editor editorPutString = WD1.d(context).edit().putString("pin_record", new JSONObject().put("v", 1).put("salt", Base64.getEncoder().encodeToString(bArr)).put("it", iJ).put("ver", Base64.getEncoder().encodeToString(AbstractC7956tb3.x(charArray, bArr, iJ, o2A))).put("kind", cd1.O).put("len", cd1 == CD1.DIGITS ? charArray.length : 0).toString());
                    List list = AbstractC3309cE1.a;
                    boolean zCommit = editorPutString.putString("pin_waits", new JSONObject().put("f", 0).put("w", 0L).put("sw", 0L).put("se", 0L).put("b", 0L).toString()).commit();
                    AbstractC0450Ei.u(charArray);
                    nu1 = Boolean.valueOf(zCommit);
                } catch (Throwable th) {
                    AbstractC0450Ei.u(charArray);
                    throw th;
                }
            } catch (Throwable th2) {
                c0772Hk1.f(null);
                throw th2;
            }
        } catch (Throwable th3) {
            nu1 = new NU1(th3);
        }
        Throwable thA = OU1.a(nu1);
        if (thA != null) {
            File file = AbstractC3806e6.a;
            AbstractC3806e6.c("APPLOCK pin set failed ".concat(thA.getClass().getSimpleName()));
        }
        Boolean bool = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = bool;
        }
        Boolean bool2 = (Boolean) nu1;
        c0772Hk1.f(null);
        return bool2;
    }
}
