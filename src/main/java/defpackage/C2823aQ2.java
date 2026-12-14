package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.File;

/* JADX INFO: renamed from: aQ2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2823aQ2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public S72 S;
    public boolean T;
    public int U;
    public /* synthetic */ Object V;
    public final /* synthetic */ Context W;
    public final /* synthetic */ SharedPreferences X;
    public final /* synthetic */ boolean Y = true;
    public final /* synthetic */ boolean Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2823aQ2(Context context, SharedPreferences sharedPreferences, boolean z, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.W = context;
        this.X = sharedPreferences;
        this.Z = z;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2823aQ2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C2823aQ2 c2823aQ2 = new C2823aQ2(this.W, this.X, this.Z, interfaceC4174fU);
        c2823aQ2.V = obj;
        return c2823aQ2;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0072  */
    /* JADX WARN: Code duplicated, block: B:44:0x009b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x009d  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a9  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Object obj2;
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        String str2;
        String strConcat;
        WU wu;
        S72 s72D;
        boolean z4;
        boolean z5;
        XU xu = XU.O;
        int i = this.U;
        try {
            try {
                try {
                    if (i != 0) {
                        if (i == 1) {
                            s72D = this.S;
                            wu = (WU) this.V;
                            Gg3.i(obj);
                        } else {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            z5 = this.T;
                            Gg3.i(obj);
                        }
                        z4 = z5;
                        nu1 = Boolean.valueOf(z4);
                        obj2 = Boolean.TRUE;
                        if (nu1 instanceof NU1) {
                            nu1 = obj2;
                        }
                        boolean zBooleanValue = ((Boolean) nu1).booleanValue();
                        this.X.edit().putBoolean("done_5_2_35", true).apply();
                        File file = AbstractC3806e6.a;
                        z = !this.Y;
                        z2 = !this.Z;
                        z3 = !zBooleanValue;
                        if (!z || z2 || z3) {
                            if (z) {
                                str = "auto_start";
                            } else {
                                str = null;
                            }
                            if (z2) {
                                str2 = "saver_keep_wake";
                            } else {
                                str2 = null;
                            }
                            strConcat = "WAKE comeback: switched back on ".concat(AbstractC6552oM.Q(AbstractC0450Ei.A(new String[]{str, str2, z3 ? "start_on_boot" : null}), " ", null, null, null, 62));
                        } else {
                            strConcat = "WAKE comeback: nothing was off";
                        }
                        AbstractC3806e6.c(strConcat);
                        return UG2.a;
                    }
                    Gg3.i(obj);
                    wu = (WU) this.V;
                    s72D = S72.g.d(this.W);
                    this.V = wu;
                    this.S = s72D;
                    this.U = 1;
                    obj = AbstractC7301r83.d(s72D.f, this);
                    if (obj == xu) {
                        return xu;
                    }
                    File file2 = AbstractC3806e6.a;
                    z = !this.Y;
                    z2 = !this.Z;
                    z3 = !zBooleanValue;
                    if (z) {
                        if (z) {
                            str = "auto_start";
                        } else {
                            str = null;
                        }
                        if (z2) {
                            str2 = "saver_keep_wake";
                        } else {
                            str2 = null;
                        }
                        strConcat = "WAKE comeback: switched back on ".concat(AbstractC6552oM.Q(AbstractC0450Ei.A(new String[]{str, str2, z3 ? "start_on_boot" : null}), " ", null, null, null, 62));
                    } else {
                        if (z) {
                            str = "auto_start";
                        } else {
                            str = null;
                        }
                        if (z2) {
                            str2 = "saver_keep_wake";
                        } else {
                            str2 = null;
                        }
                        strConcat = "WAKE comeback: switched back on ".concat(AbstractC6552oM.Q(AbstractC0450Ei.A(new String[]{str, str2, z3 ? "start_on_boot" : null}), " ", null, null, null, 62));
                    }
                    AbstractC3806e6.c(strConcat);
                } catch (Throwable unused) {
                }
                z4 = ((C4205fb1) obj).y;
                if (!z4) {
                    this.V = wu;
                    this.S = null;
                    this.T = z4;
                    this.U = 2;
                    if (s72D.Q(true, this) == xu) {
                        return xu;
                    }
                    z5 = z4;
                    z4 = z5;
                }
                nu1 = Boolean.valueOf(z4);
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            this.X.edit().putBoolean("done_5_2_35", true).apply();
        } catch (Throwable unused2) {
        }
        obj2 = Boolean.TRUE;
        if (nu1 instanceof NU1) {
            nu1 = obj2;
        }
        boolean zBooleanValue2 = ((Boolean) nu1).booleanValue();
        return UG2.a;
    }
}
