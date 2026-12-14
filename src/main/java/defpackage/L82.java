package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class L82 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ GA0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L82(Context context, GA0 ga0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = ga0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((L82) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new L82(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        boolean zBooleanValue;
        XU xu = XU.O;
        switch (this.S) {
            case 0:
                Gg3.i(obj);
                Context applicationContext = this.T.getApplicationContext();
                S72 s72D = S72.g.d(applicationContext);
                int iOrdinal = this.U.ordinal();
                boolean z = true;
                C0636Gc1 c0636Gc1 = s72D.f;
                switch (iOrdinal) {
                    case 0:
                        this.S = 1;
                        obj = AbstractC7301r83.d(c0636Gc1, this);
                        if (obj == xu) {
                            return xu;
                        }
                        zBooleanValue = ((C4205fb1) obj).k;
                        return Boolean.valueOf(zBooleanValue);
                    case 1:
                        C0402Dw c0402Dw = C0402Dw.a;
                        zBooleanValue = C0402Dw.h(applicationContext);
                        return Boolean.valueOf(zBooleanValue);
                    case 2:
                        C0402Dw c0402Dw2 = C0402Dw.a;
                        zBooleanValue = C0402Dw.f(applicationContext);
                        return Boolean.valueOf(zBooleanValue);
                    case 3:
                        try {
                            z = applicationContext.getApplicationContext().getSharedPreferences("maya_update_prefs", 0).getBoolean("auto_download", true);
                            break;
                        } catch (Exception unused) {
                        }
                        zBooleanValue = z;
                        return Boolean.valueOf(zBooleanValue);
                    case 4:
                        C4428gQ1 c4428gQ1 = C4428gQ1.a;
                        zBooleanValue = C4428gQ1.c(applicationContext);
                        return Boolean.valueOf(zBooleanValue);
                    case 5:
                        zBooleanValue = applicationContext.getApplicationContext().getSharedPreferences("maya_message_alerts", 0).getBoolean("announce_whatsapp", true);
                        return Boolean.valueOf(zBooleanValue);
                    case 6:
                        this.S = 2;
                        obj = AbstractC7301r83.d(c0636Gc1, this);
                        if (obj == xu) {
                            return xu;
                        }
                        zBooleanValue = ((C4205fb1) obj).K;
                        return Boolean.valueOf(zBooleanValue);
                    case 7:
                        this.S = 3;
                        obj = AbstractC7301r83.d(c0636Gc1, this);
                        if (obj == xu) {
                            return xu;
                        }
                        zBooleanValue = ((C4205fb1) obj).Z;
                        return Boolean.valueOf(zBooleanValue);
                    case 8:
                        this.S = 4;
                        obj = AbstractC7301r83.d(c0636Gc1, this);
                        if (obj == xu) {
                            return xu;
                        }
                        zBooleanValue = ((C4205fb1) obj).x;
                        return Boolean.valueOf(zBooleanValue);
                    case 9:
                        this.S = 5;
                        obj = AbstractC7301r83.d(c0636Gc1, this);
                        if (obj == xu) {
                            return xu;
                        }
                        zBooleanValue = ((C4205fb1) obj).y;
                        return Boolean.valueOf(zBooleanValue);
                    case 10:
                        AbstractC8319ux2.b(applicationContext);
                        zBooleanValue = ((Boolean) AbstractC8319ux2.c.getValue()).booleanValue();
                        return Boolean.valueOf(zBooleanValue);
                    case 11:
                        this.S = 6;
                        obj = AbstractC7301r83.d(c0636Gc1, this);
                        if (obj == xu) {
                            return xu;
                        }
                        zBooleanValue = ((C4205fb1) obj).d0;
                        return Boolean.valueOf(zBooleanValue);
                    case 12:
                        this.S = 7;
                        obj = AbstractC7301r83.d(c0636Gc1, this);
                        if (obj == xu) {
                            return xu;
                        }
                        zBooleanValue = ((C4205fb1) obj).g0;
                        return Boolean.valueOf(zBooleanValue);
                    case TYPE_UINT32_VALUE:
                        try {
                            nu1 = Boolean.valueOf(applicationContext.getApplicationContext().getSharedPreferences("maya_bt_voice", 0).getBoolean("use_bt_mic", true));
                            break;
                        } catch (Throwable th) {
                            nu1 = new NU1(th);
                        }
                        Object obj2 = Boolean.TRUE;
                        if (nu1 instanceof NU1) {
                            nu1 = obj2;
                        }
                        zBooleanValue = ((Boolean) nu1).booleanValue();
                        return Boolean.valueOf(zBooleanValue);
                    default:
                        throw new C6288nN();
                }
            case 1:
                Gg3.i(obj);
                zBooleanValue = ((C4205fb1) obj).k;
                return Boolean.valueOf(zBooleanValue);
            case 2:
                Gg3.i(obj);
                zBooleanValue = ((C4205fb1) obj).K;
                return Boolean.valueOf(zBooleanValue);
            case 3:
                Gg3.i(obj);
                zBooleanValue = ((C4205fb1) obj).Z;
                return Boolean.valueOf(zBooleanValue);
            case 4:
                Gg3.i(obj);
                zBooleanValue = ((C4205fb1) obj).x;
                return Boolean.valueOf(zBooleanValue);
            case 5:
                Gg3.i(obj);
                zBooleanValue = ((C4205fb1) obj).y;
                return Boolean.valueOf(zBooleanValue);
            case 6:
                Gg3.i(obj);
                zBooleanValue = ((C4205fb1) obj).d0;
                return Boolean.valueOf(zBooleanValue);
            case 7:
                Gg3.i(obj);
                zBooleanValue = ((C4205fb1) obj).g0;
                return Boolean.valueOf(zBooleanValue);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
