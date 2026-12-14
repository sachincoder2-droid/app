package defpackage;

import android.content.Context;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public abstract class J93 {
    public static EnumC1798Rh0 a(WL0 wl0) {
        if (wl0 instanceof ML0 ? true : wl0 instanceof TL0) {
            return EnumC1798Rh0.O;
        }
        if (wl0 instanceof PL0) {
            return EnumC1798Rh0.P;
        }
        if (wl0 instanceof SL0) {
            return EnumC1798Rh0.Q;
        }
        if (wl0 instanceof NL0) {
            return EnumC1798Rh0.R;
        }
        if (wl0 instanceof OL0) {
            return EnumC1798Rh0.S;
        }
        if (wl0 instanceof RL0 ? true : wl0 instanceof QL0) {
            return EnumC1798Rh0.T;
        }
        if (wl0 instanceof VL0) {
            return EnumC1798Rh0.U;
        }
        if (wl0 instanceof UL0) {
            return EnumC1798Rh0.V;
        }
        throw new C6288nN();
    }

    public static final boolean b(Context context) {
        Object nu1;
        Object nu2;
        int i = Build.VERSION.SDK_INT;
        try {
            nu1 = Boolean.valueOf(AbstractC6384ni3.d(context));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Boolean.TRUE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        boolean zBooleanValue = ((Boolean) nu1).booleanValue();
        try {
            nu2 = Boolean.valueOf(Ke3.c(context).b());
        } catch (Throwable th2) {
            nu2 = new NU1(th2);
        }
        Object obj2 = Boolean.TRUE;
        if (nu2 instanceof NU1) {
            nu2 = obj2;
        }
        return i >= 33 && !zBooleanValue && ((Boolean) nu2).booleanValue();
    }

    public static final boolean c(Context context) {
        Object nu1;
        Object nu2;
        try {
            nu1 = Boolean.valueOf(AbstractC6384ni3.d(context));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Boolean.TRUE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        if (!((Boolean) nu1).booleanValue()) {
            try {
                nu2 = Boolean.valueOf(Ke3.c(context).b());
            } catch (Throwable th2) {
                nu2 = new NU1(th2);
            }
            Object obj2 = Boolean.TRUE;
            if (nu2 instanceof NU1) {
                nu2 = obj2;
            }
            if (((Boolean) nu2).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static boolean d(Long l, Long l2) {
        return l != null && Math.abs(l.longValue() - l2.longValue()) < 60000;
    }
}
